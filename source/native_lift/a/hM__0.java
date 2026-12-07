package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hM  (readable: KnockbackDisplacement)
// module: Knockback Displacement
public class hM extends xC {

    private bZ w; // La/bZ;
    private ri r; // La/ri;
    private ri d; // La/ri;
    private bZ j; // La/bZ;
    private ri F; // La/ri;
    private ri c; // La/ri;
    private bZ N; // La/bZ;
    private ri q; // La/ri;
    private bE f; // La/bE;
    private bN R; // La/bN;
    private ri D; // La/ri;
    private bN I; // La/bN;
    private AQ l; // La/AQ;
    private float E; // F
    private float V; // F
    private SI z; // La/SI;
    private int U; // I
    private boolean M; // Z
    private boolean k; // Z
    private double a; // D
    private boolean G; // Z
    private nI O; // La/nI;
    private static long b; // J
    private static String g; // Ljava/lang/String;
    private static long[] h; // [J
    private static ConcurrentMap n; // Ljava/util/concurrent/ConcurrentMap;
    private static Map o; // Ljava/util/Map;
    private static Object[] p; // [Ljava/lang/Object;
    private static String[] s; // [Ljava/lang/String;

    public hM() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a5486a0  (()V)
    // lift confidence: low
    public void W() {
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v34;
            long v38;
            long v40;
            long v47;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v75;
            long v76;

        if (self == 0) {
            // goto LABEL_43;
        }
        super.W();
        if (((int)(NativeSupport.raw(44124, v75))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v76 = v38.findStatic();
            return;
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v38;
            v64[1] = "P";
            v64[2] = v62;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(env, 44124, v70);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (v22 == 0) {
            // goto LABEL_43;
        }
        v22.x(self);
        return;
        v28 = Long.valueOf(hM.b ^ 0x67C99265BA20);
        // [invalid target] hM.b ^ 0x67C99265BA20[0] = /*value unresolved*/ null;
        self.E(hM.b ^ 0x67C99265BA20);
        v34 = Long.valueOf(hM.b ^ 0x19FF6069AF8C);
        // [invalid target] hM.b ^ 0x19FF6069AF8C[0] = /*value unresolved*/ null;
        self.V(hM.b ^ 0x19FF6069AF8C);
        return;
        // goto LABEL_43;
    }

    // native EA: 0x46ef3a5496e0  ((La/JL;)V)
    // lift confidence: low
    public void O(JL arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v29;
            long v31;
            long v33;
            long v40;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v67;
            long v68;
            long v74;
            long v75;
            long v79;
            long v82;
            long v83;
            long v89;
            long v90;
            long v94;
            long v98;
            long v99;
            long v101;
            byte v103;
            long v109;
            byte v111;
            long v113;
            long v115;
            long v118;
            long v124;
            long v125;
            long v129;
            long v131;
            long v132;
            long v134;
            long v135;
            long v137;
            long v139;
            long v144;
            long v145;
            long v149;
            long v151;
            long v153;
            long v160;
            long v165;
            long v174;
            long v176;
            long v182;
            long v186;
            long v187;
            long v193;
            long v195;
            long v201;
            long v203;
            long v204;
            long v209;
            long v213;
            long v215;
            long v221;
            long v223;
            long v224;
            long v228;
            long v234;
            long v235;
            long v240;
            long v241;
            long v243;
            long v246;
            long v250;
            long v252;
            long v258;
            long v259;
            long v264;
            long v266;
            long v269;
            long v270;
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
            long v325;
            long v326;
            long v330;
            long v338;
            long v339;
            long v343;
            long v347;
            long v351;
            long v356;
            long v358;
            long v360;
            long v367;
            long v372;
            long v375;
            long v383;
            long v385;
            long v391;
            long v393;
            long v400;
            long v402;
            long v408;
            long v410;
            long v415;
            long v420;
            long v423;
            long v425;
            long v431;
            long v435;
            long v440;
            long v441;
            long v445;
            long v447;
            long v449;
            long v456;
            long v461;
            long v470;
            long v472;
            long v478;
            long v480;
            long v482;
            long v483;
            long v486;
            long v487;
            long v494;
            long v498;
            long v503;
            long v504;
            long v508;
            long v510;
            long v513;
            long v516;
            long v522;
            long v528;
            long v529;
            long v535;
            long v536;
            long v540;
            byte v541;
            long v543;
            long v544;
            long v545;
            long v551;
            long v553;
            long v556;
            long v560;
            long v562;
            long v568;
            long v569;
            long v574;
            long v576;
            long v579;
            long v581;
            long v587;
            long v590;
            long v592;
            long v599;
            long v604;
            long v613;
            long v615;
            long v622;
            long v624;
            long v628;
            long v634;
            long v636;
            long v644;
            long v645;
            Object[] v646 = new Object[7];
            long v647;
            long v648;
            long v651;

        v9 = hM.b ^ 0x81B0BAA4F10;
        if (((int)(NativeSupport.raw(44125, v644))) == 0) {
            v31 = Object.lookup();
            return;
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v40 = MethodType.methodType();
            v31.findStatic();
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v31;
            v59[1] = "P";
            v59[2] = v57;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 44125, v65);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v645 = v21.intValue();
        if (v645 != 0) {
            // label LABEL_19:
            if ((self instanceof zC) == 0) {
                // goto LABEL_96;
            }
            v645 = (int)(self.S());
            if (NativeSupport.hasException()) {
                v27 = NativeSupport.exceptionOccurred();
                v29 = env;
                if ((NativeSupport.raw(a1, v27, Pl.class)) == 0) {
                    // goto LABEL_105;
                }
                // goto LABEL_131;
                // goto LABEL_449;
            }
            if (v645 != 0) {
                if (((int)v645) == 0) {
                    return;
                }
            } else {
                if (((int)v645) == 0) {
                    return;
                }
                if (((int)(NativeSupport.raw(44135, v644))) == 0) {
                    v358 = Object.lookup();
                    return;
                    v360 = new Class[3];
                    v360[0] = MethodHandles.Lookup.class;
                    v360[1] = String.class;
                    v360[2] = MethodType.class;
                    v367 = MethodType.methodType();
                    return;
                    v358.findStatic();
                    return;
                    v372 = new Class[3];
                    v375 = env;
                    NativeSupport.raw(a1, v372, 0, Object.class);
                    v372[1] = Long.TYPE;
                    v372[2] = Long.TYPE;
                    v383 = MethodType.methodType();
                    v385 = new Object[3];
                    v385[0] = v358;
                    v385[1] = "\u00fc";
                    v385[2] = v383;
                    v644 = InternalUtil.invokeMethodHandle();
                    v644 = InternalUtil.spreadOf();
                    v391 = NewGlobalRef(v644);
                    v644 = sub_46EF4360ED20(a1, 44135, v391);
                }
                v320 = new Object[3];
                v320[0] = arg0;
                v325 = Long.valueOf();
                v320[1] = v325;
                v326 = Long.valueOf();
                v320[2] = v326;
                v330 = InternalUtil.invokeSpread();
                if (self == 0) {
                    // goto LABEL_439;
                }
                v646 = v646;
                if (self == 0) {
                    // goto LABEL_439;
                }
                return;
                v647 = 4;
                v338 = Integer.valueOf(2);
                if (2 == 0) {
                    // goto LABEL_439;
                }
                2[0] = /*value unresolved*/ null;
                v339 = (int)(self.n());
                v343 = Boolean.valueOf(v339);
                if (((int)(self.n())) == 0) {
                    // goto LABEL_439;
                }
        // [invalid target] (int)(self.n())[0] = /*value unresolved*/ null;
                v347 = Double.valueOf(self.J());
                self.J()[0] = /*value unresolved*/ null;
                v351 = Long.valueOf(self.J());
                self.J()[0] = /*value unresolved*/ null;
                if (v330 == 0) {
                    // goto LABEL_439;
                }
                v330[0] = /*value unresolved*/ null;
                if (self == 0) {
                    // label LABEL_405:
                    // label LABEL_97:
                    return;
                }
                v645 = self.t(v330);
                return;
            }
            if (((int)(NativeSupport.raw(44136, v644))) != 0) {
                // label LABEL_202:
                v223 = env;
                v224 = NativeSupport.raw(a1, 4, Object.class, 0);
                v224[0] = arg0;
                v228 = Boolean.valueOf();
                v224[1] = v228;
                v234 = Long.valueOf();
                v224[2] = v234;
                v235 = Long.valueOf();
                v224[3] = v235;
                InternalUtil.invokeSpread();
                v240 = env;
                if (NativeSupport.hasException()) {
                    v241 = NativeSupport.raw(a1);
                    // goto LABEL_392;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return;
                }
                // goto LABEL_334;
                // goto LABEL_391;
            }
            // label LABEL_334:
            v241 = NativeSupport.exceptionOccurred();
            // goto LABEL_392;
            v223 = env;
            v393 = NativeSupport.raw(a1, 3, Class.class, 0);
            v223 = env;
            NativeSupport.raw(a1, v393, 0, MethodHandles.Lookup.class);
            v223 = env;
            NativeSupport.raw(a1, v393, 1, String.class);
            v223 = env;
            NativeSupport.raw(a1, v393, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_334;
            }
            v400 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_334;
            }
            // goto LABEL_334;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_334;
            }
            v402 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v356.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (Void.class == 0) {
                    // goto LABEL_334;
                }
                v408 = env;
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v223 = env;
                if (Class.class == 0) {
                    // goto LABEL_391;
                }
                v410 = NativeSupport.raw(a1, 4, Class.class, 0);
                v223 = env;
                if (Object.class == 0) {
                    // goto LABEL_391;
                }
                NativeSupport.raw(a1, v410, 0, Object.class);
                if (Boolean.class == 0) {
                    // goto LABEL_334;
                }
                v408 = env;
                v415 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v410[1] = v415;
                if (Long.class == 0) {
                    // goto LABEL_334;
                }
                v408 = env;
                v420 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v410[2] = v420;
                v410[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_334;
                }
                v423 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v223 = env;
                v425 = NativeSupport.raw(a1, 3, Object.class, 0, v410, v400);
                v425[0] = v356;
                v425[1] = "\u00fc";
                v425[2] = v423;
                v644 = InternalUtil.invokeMethodHandle();
                v644 = InternalUtil.spreadOf();
                v431 = NewGlobalRef(v644);
                v644 = sub_46EF4360ED20(a1, 44136, v431);
                // goto LABEL_202;
                // goto LABEL_334;
                // goto LABEL_391;
                v241 = NativeSupport.raw(a1);
            } else {
                v241 = NativeSupport.raw(a1);
            }
            // label LABEL_392:
            v137 = env;
            if ((NativeSupport.raw(a1, v241, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(44137, v644))) == 0) {
                    v447 = Object.lookup();
                    return;
                    v449 = new Class[3];
                    v449[0] = MethodHandles.Lookup.class;
                    v449[1] = String.class;
                    v449[2] = MethodType.class;
                    v456 = MethodType.methodType();
                    return;
                    v447.findStatic();
                    return;
                    v461 = new Class[3];
                    v461[0] = Object.class;
                    v461[1] = Long.TYPE;
                    v461[2] = Long.TYPE;
                    v470 = MethodType.methodType();
                    v472 = new Object[3];
                    v472[0] = v447;
                    v472[1] = "P";
                    v472[2] = v470;
                    v644 = InternalUtil.invokeMethodHandle();
                    v644 = InternalUtil.spreadOf();
                    v478 = NewGlobalRef(v644);
                    v644 = sub_46EF4360ED20(a1, 44137, v478);
                }
                v435 = new Object[3];
                v435[0] = v241;
                v440 = Long.valueOf();
                v435[1] = v440;
                v441 = Long.valueOf();
                v435[2] = v441;
                v445 = InternalUtil.invokeSpread();
                if (v445 == 0) {
                    // goto LABEL_405;
                }
                // goto LABEL_256;
            }
            // label LABEL_408:
            v284 = env;
            // goto LABEL_409;
            // label LABEL_407:
            NativeSupport.raw(a1);
            // goto LABEL_408;
            // label LABEL_391:
            v241 = NativeSupport.raw(a1);
            // goto LABEL_392;
            v134 = env;
            if (NullPointerException.class == 0) {
                v135 = NativeSupport.raw(a1);
                // goto LABEL_129;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v135 = NativeSupport.exceptionOccurred();
            // label LABEL_129:
            v137 = env;
            if (Pl.class == 0) {
                // goto LABEL_407;
            }
            if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
                // goto LABEL_408;
            }
            // label LABEL_131:
            if (((int)(NativeSupport.raw(44133, v644))) != 0) {
                // goto LABEL_132;
            }
            v151 = Object.lookup();
            return;
            v153 = new Class[3];
            v153[0] = MethodHandles.Lookup.class;
            v153[1] = String.class;
            v153[2] = MethodType.class;
            v160 = MethodType.methodType();
            return;
            v151.findStatic();
            return;
            v165 = new Class[3];
            v165[0] = Object.class;
            v165[1] = Long.TYPE;
            v165[2] = Long.TYPE;
            v174 = MethodType.methodType();
            v176 = new Object[3];
            v176[0] = v151;
            v176[1] = "P";
            v176[2] = v174;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v644);
            // goto LABEL_171;
            v27 = NativeSupport.exceptionOccurred();
            v113 = env;
            if ((NativeSupport.raw(a1, v27, Pl.class)) == 0) {
                // goto LABEL_105;
            }
            // goto LABEL_131;
            // label LABEL_577:
            NativeSupport.raw(a1);
            // goto LABEL_105;
        }
        if (((int)(NativeSupport.raw(44126, v644))) != 0) {
            // label LABEL_56:
            v67 = env;
            if (Object.class == 0) {
                v27 = NativeSupport.raw(a1);
                v115 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_408;
                }
                if ((NativeSupport.raw(a1, v27, Pl.class)) == 0) {
                    if ((v27 instanceof Pl) == 0) {
                        // goto LABEL_408;
                    }
                    // goto LABEL_244;
                }
                // goto LABEL_108;
            }
            v68 = NativeSupport.raw(a1, 3, Object.class, 0);
            v68[0] = v135;
            if (Long.class == 0) {
                // goto LABEL_98;
            }
            if (Long.class == 0) {
                // goto LABEL_98;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_98;
            }
            v74 = Long.valueOf();
            v68[1] = v74;
            v75 = Long.valueOf();
            v68[2] = v75;
            if (InternalUtil.class == 0) {
                // goto LABEL_98;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_98;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_98;
            }
            v79 = InternalUtil.invokeSpread();
            v645 = (int)(v79.booleanValue());
            if (((int)v645) == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(44128, v644))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_446;
                }
                if (lookup == 0) {
                    // goto LABEL_446;
                }
                v482 = Object.lookup();
                // goto LABEL_446;
                v486 = env;
                if (Class.class == 0) {
                    // goto LABEL_469;
                }
                v487 = NativeSupport.raw(a1, 3, Class.class, 0);
                v486 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_469;
                }
                NativeSupport.raw(a1, v487, 0, MethodHandles.Lookup.class);
                v486 = env;
                if (String.class == 0) {
                    // goto LABEL_469;
                }
                NativeSupport.raw(a1, v487, 1, String.class);
                v486 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_469;
                }
                NativeSupport.raw(a1, v487, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_446;
                }
                v494 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_446;
                }
                if (hM.class == 0) {
                    // goto LABEL_446;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_446;
                }
                v498 = env;
                if (self.findStatic == 0) {
                    v483 = NativeSupport.raw(a1);
                    // goto LABEL_447;
                }
                v634 = NativeSupport.raw(a1, aBxes);
                v648 = v482.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_446;
                }
                if (Object.class == 0) {
                    // goto LABEL_446;
                }
                v486 = env;
                if (Class.class == 0) {
                    // goto LABEL_469;
                }
                v503 = NativeSupport.raw(a1, 3, Class.class, 0, v634, v494, MethodHandles.Lookup.class, v644);
                v504 = env;
                NativeSupport.raw(a1, v503, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_446;
                }
                v508 = env;
                if (Long.TYPE == 0) {
                    v483 = NativeSupport.raw(a1);
                    // goto LABEL_447;
                }
                v510 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v503[1] = v510;
                v503[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_446;
                }
                v513 = MethodType.methodType();
                v486 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_469:
                    v483 = NativeSupport.raw(a1);
                    // goto LABEL_447;
                }
                v545 = NativeSupport.raw(a1, 3, Object.class, 0, v503);
                v545[0] = v482;
                v545[1] = "\u00fc";
                v545[2] = v513;
                if (InternalUtil.class == 0) {
                    // goto LABEL_446;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_446;
                }
                v644 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_446;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_446;
                }
                v644 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_446;
                }
                v551 = NewGlobalRef(v644);
                v644 = sub_46EF4360ED20(a1, 44128, v551);
            }
            v82 = env;
            v83 = NativeSupport.raw(a1, 3, Object.class, 0);
            v83[0] = arg0;
            v89 = Long.valueOf();
            v83[1] = v89;
            v90 = Long.valueOf();
            v83[2] = v90;
            v94 = InternalUtil.invokeSpread();
            if ((v94 == 0) || ((v94 instanceof zC) == 0)) {
                return;
            }
            // goto LABEL_19;
            v27 = NativeSupport.exceptionOccurred();
            v109 = env;
            if ((NativeSupport.raw(a1, v27, Pl.class)) == 0) {
                v541 = v27 instanceof Pl;
                // label LABEL_546:
                if (v541 == 0) {
                    // goto LABEL_105;
                }
                // goto LABEL_548;
            }
            if (((int)(NativeSupport.raw(44130, v644))) != 0) {
                // label LABEL_490:
                v528 = env;
                v529 = NativeSupport.raw(a1, 3, Object.class, 0, v83);
                v529[0] = v27;
                v535 = Long.valueOf();
                v529[1] = v535;
                v536 = Long.valueOf();
                v529[2] = v536;
                v540 = InternalUtil.invokeSpread();
                if (v540 != 0) {
                    Throw();
                } else {
                    v622 = env;
                    if (NullPointerException.class == 0) {
                        v544 = NativeSupport.raw(a1);
                        // goto LABEL_544;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_509;
                // goto LABEL_543;
            }
            // label LABEL_509:
            v544 = NativeSupport.exceptionOccurred();
            // label LABEL_544:
            v113 = env;
            if (Pl.class == 0) {
                // goto LABEL_577;
            }
            v541 = NativeSupport.raw(a1, v544, Pl.class);
            // goto LABEL_546;
            v528 = env;
            if (Class.class == 0) {
                // goto LABEL_543;
            }
            v553 = NativeSupport.raw(a1, 3, Class.class, 0);
            v528 = env;
            // label LABEL_543:
            v544 = NativeSupport.raw(a1);
            // goto LABEL_544;
            NativeSupport.raw(a1, v553, 2, v556);
            if (methodType == 0) {
                // goto LABEL_509;
            }
            v560 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_509;
            }
            // goto LABEL_509;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_509;
            }
            v562 = env;
            if (self.findStatic == 0) {
                v544 = NativeSupport.raw(a1);
                // goto LABEL_544;
            }
            v636 = NativeSupport.raw(a1, aBxes);
            v543.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_509;
            }
            v568 = env;
            v569 = NativeSupport.raw(a1, 3, Class.class, 0, v636, v560, MethodHandles.Lookup.class);
            v568 = env;
            NativeSupport.raw(a1, v569, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_541;
            }
            v574 = env;
            if (Long.TYPE == 0) {
                v587 = NativeSupport.raw(a1);
                // goto LABEL_584;
            }
            v576 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v569[1] = v576;
            v569[2] = Long.TYPE;
            // label LABEL_541:
            // goto LABEL_584;
            v568 = env;
            v581 = NativeSupport.raw(a1, 3, Object.class, 0, v569);
            v581[0] = v543;
            v581[1] = "P";
            v581[2] = v579;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v624 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 44130, v624);
            // goto LABEL_490;
            // goto LABEL_541;
            v587 = NativeSupport.raw(a1);
            // label LABEL_584:
            if ((v587 instanceof Pl) != 0) {
                // label LABEL_548:
                if (((int)(NativeSupport.raw(44132, v644))) != 0) {
                    // label LABEL_132:
                    v139 = new Object[3];
                    v139[0] = v587;
                    v144 = Long.valueOf();
                    v139[1] = v144;
                    v145 = Long.valueOf();
                    v139[2] = v145;
                    v149 = InternalUtil.invokeSpread();
                    if (v149 != 0) {
                        Throw();
                        return;
                    }
                    // label LABEL_439:
                    // label LABEL_96:
                    // goto LABEL_97;
                }
                v590 = Object.lookup();
                return;
                v592 = new Class[3];
                v592[0] = MethodHandles.Lookup.class;
                v592[1] = String.class;
                v592[2] = MethodType.class;
                v599 = MethodType.methodType();
                return;
                v590.findStatic();
                return;
                v604 = new Class[3];
                v604[0] = Object.class;
                v604[1] = Long.TYPE;
                v604[2] = Long.TYPE;
                v613 = MethodType.methodType();
                v615 = new Object[3];
                v615[0] = v590;
                v615[1] = "P";
                v615[2] = v613;
                v644 = InternalUtil.invokeMethodHandle();
                v644 = InternalUtil.spreadOf();
                v182 = NewGlobalRef(v644);
                // label LABEL_171:
                v644 = sub_46EF4360ED20(a1, 44132, v182);
                // goto LABEL_132;
            }
            // label LABEL_586:
            Throw(v587);
            return;
            // goto LABEL_542;
            // label LABEL_503:
            NativeSupport.raw(a1);
            // label LABEL_504:
            // goto LABEL_105;
            // goto LABEL_446;
            // goto LABEL_125;
            // label LABEL_446:
            v483 = NativeSupport.exceptionOccurred();
            // label LABEL_447:
            v29 = env;
            if (Pl.class == 0) {
                // label LABEL_449:
                NativeSupport.raw(a1);
                // goto LABEL_105;
            }
            v103 = NativeSupport.raw(a1, v483, Pl.class);
            // goto LABEL_93;
            // label LABEL_125:
            v132 = NativeSupport.exceptionOccurred();
            // label LABEL_241:
            v113 = env;
            if (Pl.class == 0) {
                // goto LABEL_577;
            }
            v111 = NativeSupport.raw(a1, v132, Pl.class);
            // goto LABEL_243;
            // goto LABEL_240;
            // goto LABEL_89;
            // label LABEL_98:
            v27 = NativeSupport.exceptionOccurred();
            v109 = env;
            if (Pl.class == 0) {
                // goto LABEL_503;
            }
            if ((NativeSupport.raw(a1, v27, Pl.class)) == 0) {
                v111 = v27 instanceof Pl;
                // label LABEL_243:
                if (v111 == 0) {
                    // goto LABEL_105;
                }
                // label LABEL_244:
                // goto LABEL_245;
            }
            // label LABEL_108:
            if (((int)(NativeSupport.raw(44127, v644))) != 0) {
                // goto LABEL_109;
            }
            if (Object.class == 0) {
                // goto LABEL_125;
            }
            if (lookup == 0) {
                // goto LABEL_125;
            }
            v131 = Object.lookup();
            // goto LABEL_125;
            v82 = env;
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v243 = NativeSupport.raw(a1, 3, Class.class, 0);
            v82 = env;
            // label LABEL_240:
            v132 = NativeSupport.raw(a1);
            // goto LABEL_241;
            NativeSupport.raw(a1, v243, 2, v246);
            if (methodType == 0) {
                // goto LABEL_125;
            }
            v250 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            // goto LABEL_125;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_125;
            }
            v252 = env;
            if (self.findStatic == 0) {
                v132 = NativeSupport.raw(a1);
                // goto LABEL_241;
            }
            v628 = NativeSupport.raw(a1, aBxes);
            v131.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (Pl.class == 0) {
                // label LABEL_542:
                v27 = NativeSupport.exceptionOccurred();
                // goto LABEL_504;
            }
            v258 = env;
            v259 = NativeSupport.raw(a1, 3, Class.class, 0, v628, v250, MethodHandles.Lookup.class);
            v258 = env;
            NativeSupport.raw(a1, v259, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_239;
            }
            v264 = env;
            if (Long.TYPE == 0) {
                v270 = NativeSupport.raw(a1);
                // goto LABEL_483;
            }
            v266 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v259[1] = v266;
            v259[2] = Long.TYPE;
            // label LABEL_239:
            // label LABEL_483:
            if ((v270 instanceof Pl) == 0) {
                // goto LABEL_586;
            }
            // label LABEL_245:
            if (((int)(NativeSupport.raw(44129, v644))) == 0) {
                v287 = Object.lookup();
                return;
                v289 = new Class[3];
                v289[0] = MethodHandles.Lookup.class;
                v289[1] = String.class;
                v289[2] = MethodType.class;
                v296 = MethodType.methodType();
                return;
                v287.findStatic();
                return;
                v301 = new Class[3];
                v301[0] = Object.class;
                v301[1] = Long.TYPE;
                v301[2] = Long.TYPE;
                v310 = MethodType.methodType();
                v312 = new Object[3];
                v312[0] = v287;
                v312[1] = "P";
                v312[2] = v310;
                v644 = InternalUtil.invokeMethodHandle();
                v644 = InternalUtil.spreadOf();
                v318 = NewGlobalRef(v644);
                v644 = sub_46EF4360ED20(a1, 44129, v318);
            }
            v273 = new Object[3];
            v273[0] = v270;
            v278 = Long.valueOf();
            v273[1] = v278;
            v279 = Long.valueOf();
            v273[2] = v279;
            v283 = InternalUtil.invokeSpread();
            if (v283 == 0) {
                // goto LABEL_439;
            }
            // label LABEL_256:
            v284 = env;
            // label LABEL_409:
            NativeSupport.raw(a1);
            return;
            v258 = env;
            v516 = NativeSupport.raw(a1, 3, Object.class, 0, v259);
            v516[0] = v131;
            v516[1] = "P";
            v516[2] = v269;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v522 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 44127, v522);
            // label LABEL_109:
            v82 = env;
            v118 = NativeSupport.raw(a1, 3, Object.class, 0);
            v118[0] = v283;
            v124 = Long.valueOf();
            v118[1] = v124;
            v125 = Long.valueOf();
            v118[2] = v125;
            v129 = InternalUtil.invokeSpread();
            if (v129 != 0) {
                Throw();
            } else {
                v480 = env;
                if (NullPointerException.class == 0) {
                    v132 = NativeSupport.raw(a1);
                    // goto LABEL_241;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_125;
            // goto LABEL_240;
            // goto LABEL_239;
            v270 = NativeSupport.raw(a1);
            // goto LABEL_483;
            // label LABEL_89:
            v99 = NativeSupport.exceptionOccurred();
            // goto LABEL_90;
        }
        if (Object.class == 0) {
            // goto LABEL_89;
        }
        if (lookup == 0) {
            // goto LABEL_89;
        }
        v98 = Object.lookup();
        // goto LABEL_89;
        v186 = env;
        if (Class.class == 0) {
            // goto LABEL_219;
        }
        v187 = NativeSupport.raw(a1, 3, Class.class, 0);
        v186 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v187, 0, MethodHandles.Lookup.class);
        v186 = env;
        if (String.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v187, 1, String.class);
        v186 = env;
        if (MethodType.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v187, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_89;
        }
        v193 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        // goto LABEL_89;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_89;
        }
        v195 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v98.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (Boolean.class == 0) {
                // goto LABEL_89;
            }
            v201 = env;
            v651 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v186 = env;
            // label LABEL_219:
            v99 = NativeSupport.raw(a1);
            // goto LABEL_90;
            NativeSupport.raw(a1, v203, 0, v204);
            if (Long.class == 0) {
                // goto LABEL_89;
            }
            v201 = env;
            v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v203[1] = v209;
            v203[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_89;
            }
            v213 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v186 = env;
            v215 = NativeSupport.raw(a1, 3, Object.class, 0, v203, v193);
            v215[0] = v98;
            v215[1] = "\u00fc";
            v215[2] = v213;
            if (InternalUtil.class == 0) {
                // goto LABEL_89;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_89;
            }
            v644 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_89;
            }
            v644 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v221 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 44126, v221);
            // goto LABEL_56;
            // goto LABEL_219;
            v99 = NativeSupport.raw(a1);
        } else {
            v99 = NativeSupport.raw(a1);
        }
        // label LABEL_90:
        v101 = env;
        if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
            v103 = v99 instanceof Pl;
            // label LABEL_93:
            if (v103 == 0) {
                // goto LABEL_105;
            }
            // goto LABEL_244;
        }
        // goto LABEL_108;
    }

    // native EA: 0x46ef3a550830  ((La/Yr;)V)
    // lift confidence: low
    public void B(Yr arg0) {
            long v28;
            long v29;

        v28.m256i_i64[1] = 0x304900000000;
        v28.m256i_i64[0] = hM.b ^ 0x2A58DDF6C85B;
        v28.m256i_i64[2] = new Object[2];
        if (v28.m256i_i64[2] != 0) {
            *(v28.m256i_u64[2]) = *(v28.m256i_u64[1]);
            v28.m256i_i64[1] = v28.m256i_i64[3];
            v28.m256i_i64[2] = v28.m256i_i64[3];
            v28.m256i_i64[3] = v28.m256i_i64[2];
            v28.m256i_i64[3] = Boolean.valueOf(v28.m256i_u64[3]);
            v29 = 1;
            v28.m256i_i64[3] = v29;
            if (v28.m256i_i64[2] == 0) {
                // goto LABEL_30;
            }
            v28.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v28.m256i_u64[1]) = *v28.m256i_i8;
            v28.m256i_i64[0] = v28.m256i_i64[2];
            *(v28.m256i_u64[2]) = *(v28.m256i_u64[1]);
            v28.m256i_i64[1] = v28.m256i_i64[3];
            v28.m256i_i64[2] = Long.valueOf(v28.m256i_u64[2]);
            v28.m256i_i32[6] = 0;
            v28.m256i_i64[2] = v28.m256i_i64[3];
            v28.m256i_i64[3] = v28.m256i_i64[2];
            v28.m256i_i64[1][0] = /*value unresolved*/ null;
            if (self == 0) {
                // label LABEL_30:
                return;
            }
            self.s(v28);
            v28.m256i_i64[0] = hM.b ^ 0x19FF6069AF8C;
            v28.m256i_i32[2] = 1;
            v28.m256i_i64[1] = new Object[v28.m256i_u32[2]];
            if (v28.m256i_i64[1] != 0) {
                *(v28.m256i_u64[1]) = *v28.m256i_i8;
                v28.m256i_i64[0] = v28.m256i_i64[2];
                *(v28.m256i_u64[2]) = *(v28.m256i_u64[1]);
                v28.m256i_i64[1] = v28.m256i_i64[3];
                v28.m256i_i64[2] = Long.valueOf(v28.m256i_u64[2]);
                v28.m256i_i32[6] = 0;
                v28.m256i_i64[2] = v28.m256i_i64[3];
                v28.m256i_i64[3] = v28.m256i_i64[2];
                v28.m256i_i64[1][0] = /*value unresolved*/ null;
                self.V(v28);
                return;
                // goto LABEL_30;
            }
        }
    }

    // native EA: 0x46ef3a550e10  ((La/YF;)V)
    // lift confidence: low
    public void G(YF arg0) {
            long v10;
            long v12;
            long v13;
            long v19;
            long v20;
            long v24;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v44;
            long v50;
            long v51;
            long v55;
            long v57;
            long v63;
            long v64;
            long v68;
            long v70;
            long v72;
            long v73;
            long v79;
            long v81;
            long v87;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v114;
            long v115;
            long v119;
            long v122;
            long v124;
            long v130;
            long v135;
            long v141;
            long v144;
            long v146;
            long v152;
            long v154;
            long v160;
            long v161;
            long v165;
            long v167;
            long v169;
            long v175;
            long v177;
            long v183;
            long v186;
            long v194;
            long v197;
            long v199;
            long v205;
            long v207;
            long v211;
            long v217;
            long v218;
            long v222;
            long v229;
            long v234;
            long v238;
            long v242;
            long v247;
            long v249;
            long v256;
            long v264;
            long v269;
            long v274;
            long v277;
            long v279;
            long v285;
            long v287;
            long v291;
            long v297;
            long v298;
            long v303;
            long v304;
            long v306;
            long v307;
            long v309;
            long v312;
            long v316;
            long v317;
            long v320;
            long v324;
            long v329;
            long v330;
            long v334;
            long v335;
            long v338;
            long v340;
            long v347;
            long v352;
            long v361;
            long v363;
            long v369;
            long v375;
            long v380;
            long v382;
            long v383;
            long v388;
            long v392;
            long v394;
            long v400;
            long v403;
            long v404;
            long v408;
            long v415;
            long v420;
            long v425;
            long v429;
            long v431;
            long v437;
            long v439;
            long v441;
            long v448;
            long v453;
            long v459;
            long v462;
            long v464;
            long v470;
            long v472;
            long v474;
            long v481;
            long v487;
            long v493;
            long v496;
            long v498;
            long v504;
            long v509;
            long v511;
            long v518;
            long v523;
            long v532;
            long v534;
            long v543;
            long v547;
            long v549;
            long v550;
            long v556;
            long v557;
            Object[] v558 = new Object[7];
            long v559;
            long v561;
            long v562;

        v10 = hM.b ^ 0x711C9AA91760;
        if (((int)(NativeSupport.raw(44139, v556))) != 0) {
            // label LABEL_5:
            v12 = env;
            v13 = NativeSupport.raw(a1, 3, Object.class, 0);
            v13[0] = self;
            v19 = Long.valueOf();
            v13[1] = v19;
            v20 = Long.valueOf();
            v13[2] = v20;
            v24 = InternalUtil.invokeSpread();
            v557 = (int)(v24.booleanValue());
            if (((int)v557) == 0) {
                return;
            }
            v557 = F2.K();
            if (v557 == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(44144, v556))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_354;
                }
                if (lookup == 0) {
                    // goto LABEL_354;
                }
                v403 = Object.lookup();
                // goto LABEL_354;
                v72 = env;
                if (Class.class == 0) {
                    // goto LABEL_439;
                }
                v408 = NativeSupport.raw(a1, 3, Class.class, 0);
                v72 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, v408, 0, MethodHandles.Lookup.class);
                v72 = env;
                if (String.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, v408, 1, String.class);
                v72 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, v408, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_354;
                }
                v415 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                // goto LABEL_354;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_354;
                }
                v81 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_440;
                }
                v547 = NativeSupport.raw(a1, aBxes);
                v403.findStatic();
                // goto LABEL_354;
                v72 = env;
                if (Class.class == 0) {
                    // goto LABEL_439;
                }
                v420 = NativeSupport.raw(a1, 3, Class.class, 0, v547, v415, MethodHandles.Lookup.class, v556);
                v72 = env;
                if (Object.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, v420, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_354;
                }
                v87 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_441;
                }
                v425 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v420[1] = v425;
                v420[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_354;
                }
                v429 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                v72 = env;
                if (Object.class == 0) {
                    // goto LABEL_439;
                }
                v431 = NativeSupport.raw(a1, 3, Object.class, 0, v420);
                v431[0] = v403;
                v431[1] = "\u00fc";
                v431[2] = v429;
                if (InternalUtil.class == 0) {
                    // goto LABEL_354;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_354;
                }
                v556 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_354;
                }
                v556 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                v437 = NewGlobalRef(v556);
                v556 = sub_46EF4360ED20(a1, 44144, v437);
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            v31 = NativeSupport.raw(a1, 3, Object.class, 0);
            v31[0] = v557;
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_447;
            }
            v37 = Long.valueOf();
            v31[1] = v37;
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            v38 = Long.valueOf();
            v31[2] = v38;
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_447;
            }
            v42 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (((int)(NativeSupport.raw(44145, v556))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_354;
                }
                if (lookup == 0) {
                    // goto LABEL_354;
                }
                v439 = Object.lookup();
                // goto LABEL_354;
                v72 = env;
                if (Class.class == 0) {
                    // goto LABEL_439;
                }
                v441 = NativeSupport.raw(a1, 3, Class.class, 0);
                v72 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, v441, 0, MethodHandles.Lookup.class);
                v72 = env;
                if (String.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, v441, 1, String.class);
                v72 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, v441, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_354;
                }
                v448 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                // goto LABEL_354;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_354;
                }
                v81 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_440;
                }
                v549 = NativeSupport.raw(a1, aBxes);
                v561 = v439.findStatic();
                // goto LABEL_354;
                v72 = env;
                if (Class.class == 0) {
                    // goto LABEL_439;
                }
                v453 = NativeSupport.raw(a1, 2, Class.class, 0, v549, v448, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_354;
                }
                v87 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_441;
                }
                v459 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v453[0] = v459;
                v453[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_354;
                }
                v462 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                v72 = env;
                if (Object.class == 0) {
                    // goto LABEL_439;
                }
                v464 = NativeSupport.raw(a1, 3, Object.class, 0, v453);
                v464[0] = v439;
                v464[1] = "r";
                v464[2] = v462;
                if (InternalUtil.class == 0) {
                    // goto LABEL_354;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_354;
                }
                v556 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_354;
                }
                v556 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                v470 = NewGlobalRef(v556);
                v556 = sub_46EF4360ED20(a1, 44145, v470);
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            v44 = NativeSupport.raw(a1, 2, Object.class, 0, v31);
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_447;
            }
            v50 = Long.valueOf();
            v44[0] = v50;
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            v51 = Long.valueOf();
            v44[1] = v51;
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_447;
            }
            v55 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (((int)(NativeSupport.raw(44148, v556))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_354;
                }
                if (lookup == 0) {
                    // goto LABEL_354;
                }
                v472 = Object.lookup();
                // goto LABEL_354;
                v72 = env;
                if (Class.class == 0) {
                    // goto LABEL_439;
                }
                v474 = NativeSupport.raw(a1, 3, Class.class, 0);
                v72 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, v474, 0, MethodHandles.Lookup.class);
                v72 = env;
                if (String.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, v474, 1, String.class);
                v72 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, v474, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_354;
                }
                v481 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                // goto LABEL_354;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_354;
                }
                v81 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_440;
                }
                v550 = NativeSupport.raw(a1, aBxes);
                v561 = v472.findStatic();
                // goto LABEL_354;
                v72 = env;
                if (Class.class == 0) {
                    // goto LABEL_439;
                }
                v487 = NativeSupport.raw(a1, 3, Class.class, 0, v550, v481, MethodHandles.Lookup.class);
                v72 = env;
                if (Object.class == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, v487, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_354;
                }
                v87 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_441;
                }
                v493 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v487[1] = v493;
                v487[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_354;
                }
                v496 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                v72 = env;
                if (Object.class == 0) {
                    // goto LABEL_439;
                }
                v498 = NativeSupport.raw(a1, 3, Object.class, 0, v487);
                v498[0] = v472;
                v498[1] = "\u00fc";
                v498[2] = v496;
                if (InternalUtil.class == 0) {
                    // goto LABEL_354;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_354;
                }
                v556 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_354;
                }
                v556 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                v504 = NewGlobalRef(v556);
                v556 = sub_46EF4360ED20(a1, 44148, v504);
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            v57 = NativeSupport.raw(a1, 3, Object.class, 0, v44);
            v57[0] = v55;
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_447;
            }
            v63 = Long.valueOf();
            v57[1] = v63;
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            v64 = Long.valueOf();
            v57[2] = v64;
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_447;
            }
            v68 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (((int)(NativeSupport.raw(44149, v556))) != 0) {
                // goto LABEL_89;
            }
            if (Object.class == 0) {
                // goto LABEL_354;
            }
            if (lookup == 0) {
                // goto LABEL_354;
            }
            v70 = Object.lookup();
            // goto LABEL_354;
            v72 = env;
            if (Class.class == 0) {
                // goto LABEL_439;
            }
            v73 = NativeSupport.raw(a1, 3, Class.class, 0);
            v72 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            v72 = env;
            if (String.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v73, 1, String.class);
            v72 = env;
            if (MethodType.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v73, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_354;
            }
            v79 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            // goto LABEL_354;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_354;
            }
            v81 = env;
            if (self.findStatic == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, aBxes);
            v561 = v70.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (Double.class == 0) {
                // goto LABEL_354;
            }
            v87 = env;
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v72 = env;
            if (Class.class == 0) {
                // goto LABEL_439;
            }
            v89 = NativeSupport.raw(a1, 3, Class.class, 0);
            v72 = env;
            if (Object.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v89, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_354;
            }
            v87 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_441;
            }
            v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v89[1] = v95;
            v89[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_354;
            }
            v98 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            v72 = env;
            if (Object.class == 0) {
                // goto LABEL_439;
            }
            v100 = NativeSupport.raw(a1, 3, Object.class, 0, v89, v79);
            v100[0] = v70;
            v100[1] = "\u00fc";
            v100[2] = v98;
            if (InternalUtil.class == 0) {
                // goto LABEL_354;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_354;
            }
            v556 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_354;
            }
            v556 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            v106 = NewGlobalRef(v556);
            v556 = sub_46EF4360ED20(a1, 44149, v106);
            // label LABEL_89:
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            v108 = NativeSupport.raw(a1, 3, Object.class, 0, v57);
            v108[0] = v68;
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_447;
            }
            v114 = Long.valueOf();
            v108[1] = v114;
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            v115 = Long.valueOf();
            v108[2] = v115;
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_447;
            }
            v119 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (Double.class == 0) {
                // goto LABEL_447;
            }
            if (self.doubleValue == 0) {
                // goto LABEL_447;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            if (((int)(NativeSupport.raw(44151, v556))) != 0) {
                // goto LABEL_131;
            }
            if (Object.class == 0) {
                // goto LABEL_447;
            }
            if (lookup == 0) {
                // goto LABEL_354;
            }
            v122 = Object.lookup();
            // goto LABEL_354;
            v72 = env;
            if (Class.class == 0) {
                // goto LABEL_439;
            }
            v124 = NativeSupport.raw(a1, 3, Class.class, 0);
            v72 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v124, 0, MethodHandles.Lookup.class);
            v72 = env;
            if (String.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v124, 1, String.class);
            v72 = env;
            if (MethodType.class == 0) {
                // goto LABEL_439;
            }
            NativeSupport.raw(a1, v124, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_354;
            }
            v130 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_354;
            }
            // goto LABEL_354;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_354;
            }
            v81 = env;
            v543 = NativeSupport.raw(a1, aBxes);
            v562 = v122.findStatic();
            // goto LABEL_354;
            v72 = env;
            v135 = NativeSupport.raw(a1, 3, Class.class, 0, v543, v130, MethodHandles.Lookup.class);
            v72 = env;
            NativeSupport.raw(a1, v135, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_354;
            }
            v87 = env;
            v141 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v135[1] = v141;
            v135[2] = Long.TYPE;
            v144 = MethodType.methodType();
            v72 = env;
            v146 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
            v146[0] = v122;
            v146[1] = "\u00fc";
            v146[2] = v144;
            v556 = InternalUtil.invokeMethodHandle();
            v556 = InternalUtil.spreadOf();
            v152 = NewGlobalRef(v556);
            v556 = sub_46EF4360ED20(a1, 44151, v152);
            // label LABEL_131:
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            v154 = NativeSupport.raw(a1, 3, Object.class, 0);
            v154[0] = v557;
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_447;
            }
            v160 = Long.valueOf();
            v154[1] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            v161 = Long.valueOf();
            v154[2] = v161;
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_447;
            }
            v165 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            if (((int)(NativeSupport.raw(44155, v556))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_447;
                }
                if (lookup == 0) {
                    // goto LABEL_447;
                }
                v167 = Object.lookup();
                // goto LABEL_447;
                v30 = env;
                if (Class.class == 0) {
                    // goto LABEL_358;
                }
                v169 = NativeSupport.raw(a1, 3, Class.class, 0);
                v30 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_358;
                }
                NativeSupport.raw(a1, v169, 0, MethodHandles.Lookup.class);
                v30 = env;
                if (String.class == 0) {
                    // goto LABEL_358;
                }
                NativeSupport.raw(a1, v169, 1, String.class);
                v30 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_358;
                }
                NativeSupport.raw(a1, v169, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_447;
                }
                v175 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_447;
                }
                // goto LABEL_447;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_447;
                }
                v177 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_445;
                }
                NativeSupport.raw(a1, aBxes);
                v562 = v167.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_447;
                }
                if (Double.class == 0) {
                    // goto LABEL_447;
                }
                v183 = env;
                if (Double.TYPE == 0) {
                    // goto LABEL_444;
                }
                NativeSupport.raw(a1, Double.class, Double.TYPE);
                v30 = env;
                if (Class.class == 0) {
                    // goto LABEL_358;
                }
                v186 = NativeSupport.raw(a1, 4, Class.class, 0);
                v186[0] = Double.TYPE;
                v30 = env;
                if (Object.class == 0) {
                    // goto LABEL_358;
                }
                NativeSupport.raw(a1, v186, 1, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_447;
                }
                v183 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_444;
                }
                v194 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v186[2] = v194;
                v186[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_447;
                }
                v197 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_447;
                }
                v30 = env;
                if (Object.class == 0) {
                    // goto LABEL_358;
                }
                v199 = NativeSupport.raw(a1, 3, Object.class, 0, v186, v175);
                v199[0] = v167;
                v199[1] = "P";
                v199[2] = v197;
                if (InternalUtil.class == 0) {
                    // goto LABEL_447;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_447;
                }
                v556 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_447;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_447;
                }
                v556 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_447;
                }
                v205 = NewGlobalRef(v556);
                v556 = sub_46EF4360ED20(a1, 44155, v205);
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            v207 = NativeSupport.raw(a1, 4, Object.class, 0, v154);
            if (Double.class == 0) {
                // goto LABEL_447;
            }
            if (Double.class == 0) {
                // goto LABEL_447;
            }
            if (Double.valueOf == 0) {
                // goto LABEL_447;
            }
            v211 = Double.valueOf();
            v207[0] = v211;
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            v207[1] = v165;
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_447;
            }
            v217 = Long.valueOf();
            v207[2] = v217;
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            v218 = Long.valueOf();
            v207[3] = v218;
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_447;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_447;
            }
            v222 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            if (Double.class == 0) {
                // goto LABEL_447;
            }
            if (self.doubleValue == 0) {
                // goto LABEL_447;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            if (Object.class == 0) {
                // goto LABEL_447;
            }
            // goto LABEL_447;
            if (Integer.class == 0) {
                // goto LABEL_447;
            }
            if (Integer.class == 0) {
                // goto LABEL_447;
            }
            v30 = env;
            if (Integer.valueOf == 0) {
                // goto LABEL_358;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_447;
            }
            v559 = 4;
            v229 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+6);
            if (1 != 0) {
                1[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_447;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_447;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_447;
                }
                v30 = env;
                if (Boolean.valueOf == 0) {
                    // goto LABEL_358;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_447;
                }
                v234 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+5);
                if (0 != 0) {
                    0[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_447;
                    }
                    if (Double.class == 0) {
                        // goto LABEL_447;
                    }
                    if (Double.class == 0) {
                        // goto LABEL_447;
                    }
                    v30 = env;
                    if (Double.valueOf == 0) {
                        // goto LABEL_358;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_447;
                    }
                    v238 = NativeSupport.raw(a1, Double.class, Double.valueOf, stack+4);
                    v222.doubleValue()[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_447;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_447;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_447;
                    }
                    v30 = env;
                    if (Long.valueOf == 0) {
                        // goto LABEL_358;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_447;
                    }
                    v242 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                    v222.doubleValue()[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_447;
                    }
                    if (v42 != 0) {
                        v42[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        if (hM.class == 0) {
                            // goto LABEL_447;
                        }
                        if (self.t == 0) {
                            // goto LABEL_447;
                        }
                        v557 = self.t(v42);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        if (((int)v557) == 0) {
                            return;
                        }
                        if (((int)(NativeSupport.raw(44158, v556))) != 0) {
                            // label LABEL_252:
                            v30 = env;
                            v287 = NativeSupport.raw(a1, 4, Object.class, 0);
                            v287[0] = arg0;
                            v291 = Boolean.valueOf();
                            v287[1] = v291;
                            v297 = Long.valueOf();
                            v287[2] = v297;
                            v298 = Long.valueOf();
                            v287[3] = v298;
                            InternalUtil.invokeSpread();
                            v303 = env;
                            if (NativeSupport.hasException()) {
                                v304 = NativeSupport.raw(a1);
                                // goto LABEL_448;
                            }
                            if ((NativeSupport.raw(a1)) == 0) {
                                return;
                            }
                            // goto LABEL_447;
                            // label LABEL_358:
                            v304 = NativeSupport.raw(a1);
                            // goto LABEL_448;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_447;
                        }
                        if (lookup == 0) {
                            // goto LABEL_447;
                        }
                        v247 = Object.lookup();
                        // goto LABEL_447;
                        v30 = env;
                        if (Class.class == 0) {
                            // goto LABEL_358;
                        }
                        v249 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v30 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_358;
                        }
                        NativeSupport.raw(a1, v249, 0, MethodHandles.Lookup.class);
                        v30 = env;
                        if (String.class == 0) {
                            // goto LABEL_358;
                        }
                        NativeSupport.raw(a1, v249, 1, String.class);
                        v30 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_358;
                        }
                        NativeSupport.raw(a1, v249, 2, MethodType.class);
                        // label LABEL_447:
                        v304 = NativeSupport.exceptionOccurred();
                        // label LABEL_448:
                        v320 = env;
                        if ((NativeSupport.raw(a1, v304, Pl.class)) != 0) {
                            // goto LABEL_451;
                        }
                        // goto LABEL_481;
                        // goto LABEL_480;
                        v177 = env;
                        NativeSupport.raw(a1, aBxes);
                        v247.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_447;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_447;
                        }
                        v183 = env;
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v30 = env;
                        if (Class.class == 0) {
                            // goto LABEL_358;
                        }
                        v264 = NativeSupport.raw(a1, 4, Class.class, 0);
                        v30 = env;
                        if (Object.class == 0) {
                            // goto LABEL_358;
                        }
                        NativeSupport.raw(a1, v264, 0, Object.class);
                        if (Boolean.class == 0) {
                            // goto LABEL_447;
                        }
                        v183 = env;
                        v269 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v264[1] = v269;
                        if (Long.class == 0) {
                            // goto LABEL_447;
                        }
                        v183 = env;
                        v274 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v264[2] = v274;
                        v264[3] = Long.TYPE;
                        v277 = MethodType.class.method();
                        v30 = env;
                        if (Object.class == 0) {
                            // goto LABEL_358;
                        }
                        v279 = NativeSupport.raw(a1, 3, Object.class, 0, v264, v256);
                        v279[0] = v247;
                        v279[1] = "\u00fc";
                        v279[2] = v277;
                        v556 = InternalUtil.invokeMethodHandle();
                        v556 = InternalUtil.spreadOf();
                        v285 = NewGlobalRef(v556);
                        v556 = sub_46EF4360ED20(a1, 44158, v285);
                        // goto LABEL_252;
                        // goto LABEL_447;
                        // label LABEL_444:
                        v304 = NativeSupport.raw(a1);
                        // goto LABEL_448;
                        // label LABEL_445:
                        v304 = NativeSupport.raw(a1);
                        // goto LABEL_448;
                    }
                }
            }
            v183 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_447;
            // goto LABEL_444;
            // goto LABEL_354;
            // goto LABEL_439;
            // label LABEL_354:
            v404 = NativeSupport.exceptionOccurred();
            // goto LABEL_355;
            // goto LABEL_441;
            // label LABEL_439:
            v404 = NativeSupport.raw(a1);
            // goto LABEL_355;
            // label LABEL_440:
            v404 = NativeSupport.raw(a1);
            // goto LABEL_355;
            // label LABEL_441:
            v404 = NativeSupport.raw(a1);
            // label LABEL_355:
            v320 = env;
            if ((NativeSupport.raw(a1, v404, Pl.class)) != 0) {
                // label LABEL_451:
                if (((int)(NativeSupport.raw(44161, v556))) != 0) {
                    // goto LABEL_287;
                }
                v509 = Object.lookup();
                return;
                v511 = new Class[3];
                v511[0] = MethodHandles.Lookup.class;
                v511[1] = String.class;
                v511[2] = MethodType.class;
                v518 = MethodType.methodType();
                return;
                v509.findStatic();
                return;
                v523 = new Class[3];
                v523[0] = Object.class;
                v523[1] = Long.TYPE;
                v523[2] = Long.TYPE;
                v532 = MethodType.methodType();
                v534 = new Object[3];
                v534[0] = v509;
                v534[1] = "P";
                v534[2] = v532;
                v556 = InternalUtil.invokeMethodHandle();
                v556 = InternalUtil.spreadOf();
                v369 = NewGlobalRef(v556);
                // goto LABEL_326;
            }
            // label LABEL_481:
            v335 = env;
            // goto LABEL_482;
            // label LABEL_480:
            NativeSupport.raw(a1);
            // goto LABEL_481;
            // goto LABEL_278;
            // goto LABEL_270;
            // goto LABEL_282;
        }
        // label LABEL_270:
        v307 = NativeSupport.exceptionOccurred();
        // label LABEL_283:
        v320 = env;
        if (Pl.class == 0) {
            // goto LABEL_480;
        }
        if ((NativeSupport.raw(a1, v307, Pl.class)) == 0) {
            // goto LABEL_481;
        }
        // goto LABEL_286;
        v12 = env;
        if (Class.class == 0) {
            // goto LABEL_282;
        }
        v309 = NativeSupport.raw(a1, 3, Class.class, 0);
        v12 = env;
        // label LABEL_282:
        v307 = NativeSupport.raw(a1);
        // goto LABEL_283;
        NativeSupport.raw(a1, v309, 2, v312);
        v316 = Object.methodType();
        v375 = env;
        if (self.findStatic == 0) {
            v317 = NativeSupport.raw(a1);
            // goto LABEL_279;
        }
        NativeSupport.raw(a1, aBxes);
        v306.findStatic();
        v380 = env;
        v562 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v382 = env;
        if (Class.class == 0) {
            // goto LABEL_350;
        }
        v383 = NativeSupport.raw(a1, 3, Class.class, 0);
        v382 = env;
        if (Object.class == 0) {
            // goto LABEL_350;
        }
        NativeSupport.raw(a1, v383, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_278;
        }
        v380 = env;
        v388 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v383[1] = v388;
        v383[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_278;
        }
        v392 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        v382 = env;
        v394 = NativeSupport.raw(a1, 3, Object.class, 0, v383, v316);
        v394[0] = v306;
        v394[1] = "\u00fc";
        v394[2] = v392;
        v556 = InternalUtil.invokeMethodHandle();
        v556 = InternalUtil.spreadOf();
        v400 = NewGlobalRef(v556);
        v556 = sub_46EF4360ED20(a1, 44139, v400);
        // goto LABEL_5;
        // goto LABEL_278;
        // label LABEL_350:
        v317 = NativeSupport.raw(a1);
        // goto LABEL_279;
        v317 = NativeSupport.raw(a1);
        // goto LABEL_279;
        // label LABEL_278:
        v317 = NativeSupport.exceptionOccurred();
        // label LABEL_279:
        v320 = env;
        if (Pl.class == 0) {
            // goto LABEL_480;
        }
        if ((NativeSupport.raw(a1, v317, Pl.class)) == 0) {
            // goto LABEL_481;
        }
        // label LABEL_286:
        if (((int)(NativeSupport.raw(44142, v556))) == 0) {
            v338 = Object.lookup();
            return;
            v340 = new Class[3];
            v340[0] = MethodHandles.Lookup.class;
            v340[1] = String.class;
            v340[2] = MethodType.class;
            v347 = MethodType.methodType();
            return;
            v338.findStatic();
            return;
            v352 = new Class[3];
            v352[0] = Object.class;
            v352[1] = Long.TYPE;
            v352[2] = Long.TYPE;
            v361 = MethodType.methodType();
            v363 = new Object[3];
            v363[0] = v338;
            v363[1] = "P";
            v363[2] = v361;
            v556 = InternalUtil.invokeMethodHandle();
            v556 = InternalUtil.spreadOf();
            v369 = NewGlobalRef(v556);
            // label LABEL_326:
            v556 = sub_46EF4360ED20(a1, 44142, v369);
        }
        // label LABEL_287:
        v324 = new Object[3];
        v324[0] = v317;
        v329 = Long.valueOf();
        v324[1] = v329;
        v330 = Long.valueOf();
        v324[2] = v330;
        v334 = InternalUtil.invokeSpread();
        if (v334 != 0) {
            v335 = env;
            // label LABEL_482:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef3a557320  ((La/Y4;)V)
    // lift confidence: low
    public void w(Y4 arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            long v24;
            long v30;
            long v31;
            long v35;
            long v37;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v53;
            long v59;
            long v60;
            long v64;
            long v66;
            long v72;
            long v73;
            long v77;
            long v82;
            long v84;
            long v86;
            long v88;
            long v95;
            long v103;
            long v111;
            long v113;
            long v119;
            long v121;
            long v122;
            long v123;
            long v125;
            long v128;
            long v129;
            long v135;
            long v136;
            long v140;
            long v141;
            long v143;
            long v145;
            long v147;
            long v148;
            byte v149;
            long v153;
            long v155;
            long v156;
            long v162;
            long v163;
            long v167;
            long v169;
            long v170;
            long v173;
            long v174;
            long v181;
            long v183;
            long v189;
            long v191;
            long v192;
            long v197;
            long v200;
            long v202;
            long v208;
            long v209;
            long v212;
            long v217;
            long v218;
            long v222;
            long v224;
            long v226;
            long v233;
            long v238;
            long v247;
            long v249;
            long v255;
            long v257;
            long v260;
            long v264;
            long v266;
            long v272;
            long v273;
            long v278;
            long v280;
            long v283;
            long v284;
            long v287;
            long v292;
            long v293;
            long v297;
            long v299;
            long v301;
            long v308;
            long v313;
            long v322;
            long v324;
            long v330;
            long v332;
            long v337;
            long v338;
            long v342;
            long v344;
            boolean v345;
            long v349;
            long v350;
            long v356;
            long v357;
            long v361;
            long v364;
            long v366;
            long v372;
            long v374;
            long v378;
            long v382;
            long v384;
            long v390;
            long v393;
            long v395;
            long v401;
            long v403;
            long v409;
            long v410;
            long v416;
            long v417;
            long v421;
            long v423;
            long v424;
            long v431;
            long v433;
            long v439;
            long v440;
            long v445;
            long v447;
            long v450;
            long v451;
            long v453;
            long v454;
            long v462;
            long v464;
            long v471;
            long v476;
            long v482;
            long v485;
            long v487;
            long v493;
            long v495;
            long v502;
            long v504;
            long v508;
            long v512;
            long v515;
            long v518;
            long v520;
            long v526;
            long v529;
            long v531;
            long v534;
            long v539;
            long v540;
            long v544;
            long v553;
            long v555;
            long v562;
            long v567;
            long v575;
            long v577;
            long v583;
            long v585;
            long v590;
            long v591;
            long v595;
            long v597;
            long v599;
            long v606;
            long v611;
            long v616;
            long v620;
            long v622;
            long v628;
            long v629;
            long v631;
            byte v634;
            long v637;
            long v643;
            long v649;
            long v650;
            long v656;
            long v657;
            long v661;
            long v663;
            long v664;
            byte v665;
            long v667;
            long v673;
            long v676;
            long v678;
            long v684;
            long v689;
            long v692;
            long v700;
            long v702;
            long v708;
            long v710;
            long v717;
            long v719;
            long v725;
            long v726;
            long v731;
            long v733;
            long v736;
            long v737;
            long v739;
            long v741;
            long v746;
            long v747;
            long v751;
            long v753;
            long v755;
            long v762;
            long v767;
            long v776;
            long v778;
            long v784;
            long v786;
            long v787;
            long v791;
            long v793;
            long v799;
            long v807;
            long v813;
            long v816;
            long v818;
            long v824;
            long v826;
            long v828;
            long v835;
            long v841;
            long v847;
            long v850;
            long v852;
            long v858;
            long v861;
            long v867;
            long v871;
            long v873;
            long v880;
            long v885;
            long v894;
            long v896;
            long v902;
            long v904;
            long v909;
            long v910;
            long v914;
            long v918;
            long v922;
            long v923;
            long v926;
            long v928;
            long v932;
            long v936;
            long v941;
            long v942;
            long v943;
            long v945;
            long v946;
            long v947;
            long v948;

        v7 = hM.b ^ 0x62E51FAAF4C2;
        v943.m256i_i64[1] = 0x52C8DCF4EE2;
        v943.m256i_i64[0] = v7;
        if (((int)(NativeSupport.raw(44146, v941))) == 0) {
            v86 = Object.lookup();
            return;
            v88 = new Class[3];
            v88[0] = MethodHandles.Lookup.class;
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v95 = MethodType.methodType();
            v86.findStatic();
            v103 = new Class[2];
            v103[0] = Long.TYPE;
            v103[1] = Long.TYPE;
            v111 = MethodType.methodType();
            v113 = new Object[3];
            v113[0] = v86;
            v113[1] = "P";
            v113[2] = v111;
            v941 = InternalUtil.invokeMethodHandle();
            v941 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v941);
            v941 = sub_46EF4360ED20(a1, 44146, v119);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v942 = v19.intValue();
        v943.m256i_i32[0] = v942;
        v947 = v942;
        if (v942 != 0) {
            v943.m256i_i64[0] = 0x92C6C67C2ECB5F6F;
            v943.m256i_i64[1] = v7;
            if (((int)(NativeSupport.raw(44147, v941))) != 0) {
                // label LABEL_19:
                v23 = env;
                if (Object.class == 0) {
                    v123 = NativeSupport.raw(a1);
                    v125 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_596;
                    }
                    if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                        if ((v123 instanceof Pl) == 0) {
                            // goto LABEL_873;
                        }
                        // label LABEL_271:
                        // goto LABEL_272;
                    }
                    // goto LABEL_121;
                }
                v24 = NativeSupport.raw(a1, 3, Object.class, 0);
                v24[0] = v123;
                v30 = Long.valueOf();
                v24[1] = v30;
                v31 = Long.valueOf();
                v24[2] = v31;
                v35 = InternalUtil.invokeSpread();
                v942 = (int)(v35.booleanValue());
                if (((int)v942) == 0) {
                    return;
                }
                // goto LABEL_34;
                // goto LABEL_118;
            }
            // label LABEL_118:
            v122 = NativeSupport.exceptionOccurred();
            // goto LABEL_119;
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v174 = NativeSupport.raw(a1, 3, Class.class, 0);
            v173 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v174, 0, MethodHandles.Lookup.class);
            v173 = env;
            if (String.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v174, 1, String.class);
            v173 = env;
            if (MethodType.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v174, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_118;
            }
            v181 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            // goto LABEL_118;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_118;
            }
            v183 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v121.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_118;
                }
                v189 = env;
                v946 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v173 = env;
                // label LABEL_247:
                v122 = NativeSupport.raw(a1);
                // goto LABEL_119;
                NativeSupport.raw(a1, v191, 0, v192);
                if (Long.class == 0) {
                    // goto LABEL_118;
                }
                v189 = env;
                v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v191[1] = v197;
                v191[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_118;
                }
                v200 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                v173 = env;
                v202 = NativeSupport.raw(a1, 3, Object.class, 0, v191, v181);
                v202[0] = v121;
                v202[1] = "\u00fc";
                v202[2] = v200;
                v941 = InternalUtil.invokeMethodHandle();
                v941 = InternalUtil.spreadOf();
                v208 = NewGlobalRef(v941);
                v941 = sub_46EF4360ED20(a1, 44147, v208);
                // goto LABEL_19;
                // goto LABEL_118;
                // goto LABEL_247;
                v122 = NativeSupport.raw(a1);
            } else {
                v122 = NativeSupport.raw(a1);
            }
            // label LABEL_119:
            v125 = env;
            if (Pl.class == 0) {
                // goto LABEL_596;
            }
            if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
                v149 = v122 instanceof Pl;
                // label LABEL_270:
                if (v149 == 0) {
                    // goto LABEL_873;
                }
                // goto LABEL_271;
            }
            // label LABEL_121:
            v943.m256i_i64[0] = 0x92C04860F04F6100;
            v943.m256i_i64[1] = v7;
            if (((int)(NativeSupport.raw(44150, v941))) != 0) {
                // goto LABEL_122;
            }
            // label LABEL_144:
            v148 = NativeSupport.exceptionOccurred();
            // label LABEL_268:
            v145 = env;
            if (Pl.class == 0) {
                // goto LABEL_872;
            }
            v149 = NativeSupport.raw(a1, v148, Pl.class);
            // goto LABEL_270;
            v128 = env;
            if (Class.class == 0) {
                // goto LABEL_267;
            }
            v257 = NativeSupport.raw(a1, 3, Class.class, 0);
            v128 = env;
            // label LABEL_267:
            v148 = NativeSupport.raw(a1);
            // goto LABEL_268;
            NativeSupport.raw(a1, v257, 2, v260);
            if (methodType == 0) {
                // goto LABEL_144;
            }
            v264 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            // goto LABEL_144;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_144;
            }
            v266 = env;
            if (self.findStatic == 0) {
                v148 = NativeSupport.raw(a1);
                // goto LABEL_268;
            }
            v918 = NativeSupport.raw(a1, aBxes);
            v147.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            if (Pl.class == 0) {
                // label LABEL_496:
                v123 = NativeSupport.exceptionOccurred();
                // label LABEL_597:
                // goto LABEL_873;
            }
            v272 = env;
            v273 = NativeSupport.raw(a1, 3, Class.class, 0, v918, v264, MethodHandles.Lookup.class);
            v272 = env;
            NativeSupport.raw(a1, v273, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_266;
            }
            v278 = env;
            if (Long.TYPE == 0) {
                v284 = NativeSupport.raw(a1);
                // goto LABEL_610;
            }
            v280 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v273[1] = v280;
            v273[2] = Long.TYPE;
            // label LABEL_266:
            // label LABEL_610:
            if ((v284 instanceof Pl) == 0) {
                // goto LABEL_612;
            }
            // label LABEL_272:
            v943.m256i_i64[0] = 0x92C04860F04F6100;
            v943.m256i_i64[1] = v7;
            if (((int)(NativeSupport.raw(44152, v941))) == 0) {
                v299 = Object.lookup();
                return;
                v301 = new Class[3];
                v301[0] = MethodHandles.Lookup.class;
                v301[1] = String.class;
                v301[2] = MethodType.class;
                v308 = MethodType.methodType();
                return;
                v299.findStatic();
                return;
                v313 = new Class[3];
                v313[0] = Object.class;
                v313[1] = Long.TYPE;
                v313[2] = Long.TYPE;
                v322 = MethodType.methodType();
                v324 = new Object[3];
                v324[0] = v299;
                v324[1] = "P";
                v324[2] = v322;
                v941 = InternalUtil.invokeMethodHandle();
                v941 = InternalUtil.spreadOf();
                v330 = NewGlobalRef(v941);
                v941 = sub_46EF4360ED20(a1, 44152, v330);
            }
            v287 = new Object[3];
            v287[0] = v284;
            v292 = Long.valueOf();
            v287[1] = v292;
            v293 = Long.valueOf();
            v287[2] = v293;
            v297 = InternalUtil.invokeSpread();
            // goto LABEL_282;
            v272 = env;
            v637 = NativeSupport.raw(a1, 3, Object.class, 0, v273);
            v637[0] = v147;
            v637[1] = "P";
            v637[2] = v283;
            v941 = InternalUtil.invokeMethodHandle();
            v941 = InternalUtil.spreadOf();
            v643 = NewGlobalRef(v941);
            v941 = sub_46EF4360ED20(a1, 44150, v643);
            // label LABEL_122:
            v128 = env;
            v129 = NativeSupport.raw(a1, 3, Object.class, 0);
            v129[0] = v297;
            v135 = Long.valueOf();
            v129[1] = v135;
            v136 = Long.valueOf();
            v129[2] = v136;
            v140 = InternalUtil.invokeSpread();
            if (v140 != 0) {
                Throw();
            } else {
                v529 = env;
                if (NullPointerException.class == 0) {
                    v148 = NativeSupport.raw(a1);
                    // goto LABEL_268;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_144;
            // goto LABEL_267;
            // goto LABEL_266;
            v284 = NativeSupport.raw(a1);
            // goto LABEL_610;
        }
        // label LABEL_34:
        if (self == 0) {
            v143 = env;
            if (NullPointerException.class == 0) {
                v141 = NativeSupport.raw(a1);
                // goto LABEL_151;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
        }
        v141 = NativeSupport.exceptionOccurred();
        // label LABEL_151:
        v153 = env;
        if (Pl.class == 0) {
            // goto LABEL_217;
        }
        if ((NativeSupport.raw(a1, v141, Pl.class)) == 0) {
            // goto LABEL_873;
        }
        // label LABEL_153:
        v943.m256i_i64[0] = 0x92C04860F04F6100;
        v943.m256i_i64[1] = v7;
        if (((int)(NativeSupport.raw(44153, v941))) != 0) {
            // label LABEL_154:
            v155 = env;
            if (Object.class != 0) {
                v156 = NativeSupport.raw(a1, 3, Object.class, 0);
                v156[0] = v141;
                v162 = Long.valueOf();
                v156[1] = v162;
                if (NativeSupport.hasException()) {
                    // goto LABEL_170;
                }
                v163 = Long.valueOf();
                v156[2] = v163;
                if (NativeSupport.hasException()) {
                    // goto LABEL_170;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_170;
                }
                v167 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_170;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_170;
                }
                if (v167 != 0) {
                    Throw();
                    // label LABEL_170:
                    v170 = NativeSupport.exceptionOccurred();
                    // goto LABEL_171;
                }
                v531 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_170;
                v170 = NativeSupport.raw(a1);
                // label LABEL_171:
                v153 = env;
                if ((NativeSupport.raw(a1, v170, Pl.class)) == 0) {
                    // goto LABEL_873;
                }
                // label LABEL_173:
                // goto LABEL_205;
                // label LABEL_217:
                NativeSupport.raw(a1);
                // goto LABEL_873;
                v209 = NativeSupport.exceptionOccurred();
            } else {
                v209 = NativeSupport.raw(a1);
            }
            v153 = env;
            if (Pl.class == 0) {
                // goto LABEL_217;
            }
            if ((NativeSupport.raw(a1, v209, Pl.class)) == 0) {
                // goto LABEL_873;
            }
            // label LABEL_205:
            v943.m256i_i64[0] = 0x92C04860F04F6100;
            v943.m256i_i64[1] = v7;
            if (((int)(NativeSupport.raw(44162, v941))) == 0) {
                v224 = Object.lookup();
                return;
                v226 = new Class[3];
                v226[0] = MethodHandles.Lookup.class;
                v226[1] = String.class;
                v226[2] = MethodType.class;
                v233 = MethodType.methodType();
                return;
                v224.findStatic();
                return;
                v238 = new Class[3];
                v238[0] = Object.class;
                v238[1] = Long.TYPE;
                v238[2] = Long.TYPE;
                v247 = MethodType.methodType();
                v249 = new Object[3];
                v249[0] = v224;
                v249[1] = "P";
                v249[2] = v247;
                v941 = InternalUtil.invokeMethodHandle();
                v941 = InternalUtil.spreadOf();
                v255 = NewGlobalRef(v941);
                v941 = sub_46EF4360ED20(a1, 44162, v255);
            }
            v212 = new Object[3];
            v212[0] = v209;
            v217 = Long.valueOf();
            v212[1] = v217;
            v218 = Long.valueOf();
            v212[2] = v218;
            v222 = InternalUtil.invokeSpread();
            if (v222 == 0) {
                // goto LABEL_488;
            }
            // label LABEL_709:
            Throw();
            return;
        }
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        if (lookup == 0) {
            // goto LABEL_170;
        }
        v169 = Object.lookup();
        // goto LABEL_170;
        v423 = env;
        v424 = NativeSupport.raw(a1, 3, Class.class, 0);
        v423 = env;
        NativeSupport.raw(a1, v424, 0, MethodHandles.Lookup.class);
        v423 = env;
        NativeSupport.raw(a1, v424, 1, String.class);
        v423 = env;
        NativeSupport.raw(a1, v424, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_170;
        }
        v431 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        // goto LABEL_170;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_170;
        }
        v433 = env;
        if (self.findStatic == 0) {
            v170 = NativeSupport.raw(a1);
            // goto LABEL_171;
        }
        v923 = NativeSupport.raw(a1, aBxes);
        v169.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (Pl.class == 0) {
            v123 = NativeSupport.exceptionOccurred();
            // goto LABEL_873;
        }
        v439 = env;
        v440 = NativeSupport.raw(a1, 3, Class.class, 0, v923, v431, MethodHandles.Lookup.class, v941);
        v439 = env;
        NativeSupport.raw(a1, v440, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_416;
        }
        v445 = env;
        if (Long.TYPE == 0) {
            v451 = NativeSupport.raw(a1);
            // goto LABEL_644;
        }
        v447 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v440[1] = v447;
        v440[2] = Long.TYPE;
        // label LABEL_416:
        // label LABEL_644:
        if ((v451 instanceof Pl) == 0) {
            // goto LABEL_612;
        }
        // goto LABEL_205;
        v439 = env;
        v667 = NativeSupport.raw(a1, 3, Object.class, 0, v440);
        v667[0] = v169;
        v667[1] = "P";
        v667[2] = v450;
        v941 = InternalUtil.invokeMethodHandle();
        v941 = InternalUtil.spreadOf();
        v673 = NewGlobalRef(v941);
        v941 = sub_46EF4360ED20(a1, 44153, v673);
        // goto LABEL_154;
        // goto LABEL_416;
        v451 = NativeSupport.raw(a1);
        // goto LABEL_644;
        v170 = NativeSupport.raw(a1);
        // goto LABEL_171;
        v942 = NativeSupport.getField(v451, v37);
        if (NativeSupport.hasException()) {
            // label LABEL_138:
            v123 = NativeSupport.exceptionOccurred();
            v145 = env;
            if (Pl.class == 0) {
                // goto LABEL_872;
            }
            if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                // goto LABEL_873;
            }
            // goto LABEL_153;
        }
        if (((int)v947) == 0) {
            // goto LABEL_312;
        }
        if (((int)v942) == 0) {
            return;
        }
        v943.m256i_i64[0] = v7;
        if (((int)(NativeSupport.raw(44154, v941))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_420;
            }
            if (lookup == 0) {
                // goto LABEL_420;
            }
            v453 = Object.lookup();
            // goto LABEL_420;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_805;
            }
            v495 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_805;
            }
            NativeSupport.raw(a1, v495, 0, MethodHandles.Lookup.class);
            v39 = env;
            if (String.class == 0) {
                // goto LABEL_805;
            }
            NativeSupport.raw(a1, v495, 1, String.class);
            v39 = env;
            if (MethodType.class == 0) {
                // goto LABEL_805;
            }
            NativeSupport.raw(a1, v495, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_420;
            }
            v502 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            // goto LABEL_420;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_420;
            }
            v504 = env;
            if (self.findStatic == 0) {
                // goto LABEL_809;
            }
            v926 = NativeSupport.raw(a1, aBxes);
            v946 = v453.findStatic();
            // goto LABEL_420;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_805;
            }
            v508 = NativeSupport.raw(a1, 2, Class.class, 0, v926, v502, MethodHandles.Lookup.class, v941);
            if (Long.class == 0) {
                // goto LABEL_420;
            }
            v512 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_810;
            }
            v515 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v508[0] = v515;
            v508[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_420;
            }
            v518 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_805;
            }
            v520 = NativeSupport.raw(a1, 3, Object.class, 0, v508);
            v520[0] = v453;
            v520[1] = "r";
            v520[2] = v518;
            if (InternalUtil.class == 0) {
                // goto LABEL_420;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_420;
            }
            v941 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_420;
            }
            v941 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            v526 = NewGlobalRef(v941);
            v941 = sub_46EF4360ED20(a1, 44154, v526);
        }
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_805;
        }
        v40 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_420;
        }
        v46 = Long.valueOf();
        v40[0] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        v47 = Long.valueOf();
        v40[1] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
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
        v51 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        v943.m256i_i64[0] = 0x92C4131E911CFB6F;
        v943.m256i_i64[1] = v7;
        if (((int)(NativeSupport.raw(44156, v941))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_420;
            }
            if (lookup == 0) {
                // goto LABEL_420;
            }
            v597 = Object.lookup();
            // goto LABEL_420;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_805;
            }
            v599 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_805;
            }
            NativeSupport.raw(a1, v599, 0, MethodHandles.Lookup.class);
            v39 = env;
            if (String.class == 0) {
                // goto LABEL_805;
            }
            NativeSupport.raw(a1, v599, 1, String.class);
            v39 = env;
            if (MethodType.class == 0) {
                // goto LABEL_805;
            }
            NativeSupport.raw(a1, v599, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_420;
            }
            v606 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            // goto LABEL_420;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_420;
            }
            v504 = env;
            if (self.findStatic == 0) {
                // goto LABEL_809;
            }
            v928 = NativeSupport.raw(a1, aBxes);
            v597.findStatic();
            // goto LABEL_420;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_805;
            }
            v611 = NativeSupport.raw(a1, 3, Class.class, 0, v928, v606, MethodHandles.Lookup.class);
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_805;
            }
            NativeSupport.raw(a1, v611, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_420;
            }
            v512 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_810;
            }
            v616 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v611[1] = v616;
            v611[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_420;
            }
            v620 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_805;
            }
            v622 = NativeSupport.raw(a1, 3, Object.class, 0, v611);
            v622[0] = v597;
            v622[1] = "\u00fc";
            v622[2] = v620;
            if (InternalUtil.class == 0) {
                // goto LABEL_420;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_420;
            }
            v941 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_420;
            }
            v941 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            v628 = NewGlobalRef(v941);
            v941 = sub_46EF4360ED20(a1, 44156, v628);
        }
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_805;
        }
        v53 = NativeSupport.raw(a1, 3, Object.class, 0, v40);
        v53[0] = v51;
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_420;
        }
        v59 = Long.valueOf();
        v53[1] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        v60 = Long.valueOf();
        v53[2] = v60;
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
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
        v64 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        v943.m256i_i64[0] = 0x92CDD1FBB06203B1;
        v943.m256i_i64[1] = v7;
        if (((int)(NativeSupport.raw(44157, v941))) != 0) {
            // goto LABEL_65;
        }
        if (Object.class == 0) {
            // goto LABEL_420;
        }
        if (lookup == 0) {
            // goto LABEL_420;
        }
        v826 = Object.lookup();
        // goto LABEL_420;
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_805;
        }
        v828 = NativeSupport.raw(a1, 3, Class.class, 0);
        v39 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_805;
        }
        NativeSupport.raw(a1, v828, 0, MethodHandles.Lookup.class);
        v39 = env;
        if (String.class == 0) {
            // goto LABEL_805;
        }
        NativeSupport.raw(a1, v828, 1, String.class);
        v39 = env;
        if (MethodType.class == 0) {
            // goto LABEL_805;
        }
        NativeSupport.raw(a1, v828, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_420;
        }
        v835 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        // goto LABEL_420;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_420;
        }
        v504 = env;
        if (self.findStatic == 0) {
            // label LABEL_809:
            v454 = NativeSupport.raw(a1);
            // goto LABEL_806;
        }
        v936 = NativeSupport.raw(a1, aBxes);
        v946 = v826.findStatic();
        // goto LABEL_420;
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_805;
        }
        v841 = NativeSupport.raw(a1, 3, Class.class, 0, v936, v835, MethodHandles.Lookup.class);
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_805;
        }
        NativeSupport.raw(a1, v841, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        v512 = env;
        if (Long.TYPE == 0) {
            // label LABEL_810:
            v454 = NativeSupport.raw(a1);
            // goto LABEL_806;
        }
        v847 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v841[1] = v847;
        v841[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_420;
        }
        v850 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_805;
        }
        v852 = NativeSupport.raw(a1, 3, Object.class, 0, v841);
        v852[0] = v826;
        v852[1] = "\u00fc";
        v852[2] = v850;
        if (InternalUtil.class == 0) {
            // goto LABEL_420;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_420;
        }
        v941 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_420;
        }
        v941 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        v858 = NewGlobalRef(v941);
        v941 = sub_46EF4360ED20(a1, 44157, v858);
        // label LABEL_65:
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_805;
        }
        v66 = NativeSupport.raw(a1, 3, Object.class, 0, v53);
        v66[0] = v64;
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_420;
        }
        v72 = Long.valueOf();
        v66[1] = v72;
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        v73 = Long.valueOf();
        v66[2] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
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
        v77 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (CFi.class == 0) {
            // goto LABEL_420;
        }
        if (CFi.class == 0) {
            // goto LABEL_420;
        }
        v39 = env;
        if (CFi.t == 0) {
            // label LABEL_805:
            v454 = NativeSupport.raw(a1);
            // goto LABEL_806;
        }
        v942 = NativeSupport.raw(a1, CFi.class, CFi.t, v77);
        if (NativeSupport.hasException()) {
            // label LABEL_420:
            v454 = NativeSupport.exceptionOccurred();
            // label LABEL_806:
            v145 = env;
            if (Pl.class == 0) {
                // goto LABEL_872;
            }
            if ((NativeSupport.raw(a1, v454, Pl.class)) == 0) {
                // goto LABEL_873;
            }
            // goto LABEL_173;
        }
        if (((int)v942) != 0) {
            // goto LABEL_313;
        }
        v943.m256i_i32[0] = v947;
        if (self == 0) {
            v82 = env;
            if (NullPointerException.class == 0) {
                v84 = NativeSupport.raw(a1);
                // label LABEL_831:
                v145 = env;
                if ((NativeSupport.raw(a1, v84, Pl.class)) != 0) {
                    v943.m256i_i64[0] = 0x92C04860F04F6100;
                    v943.m256i_i64[1] = v7;
                    if (((int)(NativeSupport.raw(44170, v941))) == 0) {
                        v871 = Object.lookup();
                        return;
                        v873 = new Class[3];
                        v873[0] = MethodHandles.Lookup.class;
                        v873[1] = String.class;
                        v873[2] = MethodType.class;
                        v880 = MethodType.methodType();
                        return;
                        v871.findStatic();
                        return;
                        v885 = new Class[3];
                        v885[0] = Object.class;
                        v885[1] = Long.TYPE;
                        v885[2] = Long.TYPE;
                        v894 = MethodType.methodType();
                        v896 = new Object[3];
                        v896[0] = v871;
                        v896[1] = "P";
                        v896[2] = v894;
                        v941 = InternalUtil.invokeMethodHandle();
                        v941 = InternalUtil.spreadOf();
                        v902 = NewGlobalRef(v941);
                        v941 = sub_46EF4360ED20(a1, 44170, v902);
                    }
                    v904 = new Object[3];
                    v904[0] = v84;
                    v909 = Long.valueOf();
                    v904[1] = v909;
                    v910 = Long.valueOf();
                    v904[2] = v910;
                    v914 = InternalUtil.invokeSpread();
                    // label LABEL_282:
                    if (v914 != 0) {
                        // goto LABEL_709;
                    }
                    // label LABEL_813:
                    return;
                }
                // label LABEL_873:
                Throw(v84);
                return;
                // label LABEL_872:
                NativeSupport.raw(a1);
                // goto LABEL_873;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
        }
        // label LABEL_87:
        v84 = NativeSupport.exceptionOccurred();
        // goto LABEL_831;
        // label LABEL_312:
        if (((int)v914) == 0) {
            v943.m256i_i64[0] = hM.b ^ 0x67C99265BA20;
            v943.m256i_i32[2] = 1;
            v943.m256i_i64[1] = new Object[v943.m256i_u32[2]];
            if (v943.m256i_i64[1] == 0) {
                return;
            }
            *(v943.m256i_u64[1]) = *v943.m256i_i8;
            v943.m256i_i64[0] = v943.m256i_i64[2];
            *(v943.m256i_u64[2]) = *(v943.m256i_u64[1]);
            v943.m256i_i64[1] = v943.m256i_i64[3];
            v943.m256i_i64[2] = Long.valueOf(v943.m256i_u64[2]);
            v943.m256i_i32[6] = 0;
            v943.m256i_i64[2] = v943.m256i_i64[3];
            v943.m256i_i64[3] = v943.m256i_i64[2];
            v943.m256i_i64[1][0] = /*value unresolved*/ null;
            // goto LABEL_429;
        }
        // label LABEL_313:
        v943.m256i_i64[0] = v7;
        if (((int)(NativeSupport.raw(44172, v941))) == 0) {
            v462 = Object.lookup();
            return;
            v464 = new Class[3];
            v464[0] = MethodHandles.Lookup.class;
            v464[1] = String.class;
            v464[2] = MethodType.class;
            v471 = MethodType.methodType();
            return;
            v948 = v462.findStatic();
            return;
            v476 = new Class[2];
            v482 = GetStaticObjectField(Long.class);
            v476[0] = v482;
            v476[1] = Long.TYPE;
            v485 = MethodType.methodType();
            v487 = new Object[3];
            v487[0] = v462;
            v487[1] = "P";
            v487[2] = v485;
            v941 = InternalUtil.invokeMethodHandle();
            v941 = InternalUtil.spreadOf();
            v493 = NewGlobalRef(v941);
            v941 = sub_46EF4360ED20(a1, 44172, v493);
        }
        v332 = new Object[2];
        v337 = Long.valueOf();
        v332[0] = v337;
        v338 = Long.valueOf();
        v332[1] = v338;
        v342 = InternalUtil.invokeSpread();
        v943.m256i_i32[0] = v947;
        if (((int)v947) == 0) {
            // goto LABEL_500;
        }
        if (self == 0) {
            v631 = env;
            if (NullPointerException.class == 0) {
                v629 = NativeSupport.raw(a1);
                // label LABEL_614:
                v125 = env;
                if ((NativeSupport.raw(a1, v629, Pl.class)) == 0) {
                    v665 = v629 instanceof Pl;
                    // goto LABEL_696;
                }
                // label LABEL_616:
                v943.m256i_i64[0] = 0x92C04860F04F6100;
                v943.m256i_i64[1] = v7;
                if (((int)(NativeSupport.raw(44174, v941))) != 0) {
                    // goto LABEL_617;
                }
                if (Object.class == 0) {
                    // goto LABEL_634;
                }
                if (lookup == 0) {
                    // goto LABEL_634;
                }
                v663 = Object.lookup();
                // goto LABEL_634;
                v649 = env;
                if (Class.class == 0) {
                    // goto LABEL_693;
                }
                v710 = NativeSupport.raw(a1, 3, Class.class, 0);
                v649 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_693;
                }
                NativeSupport.raw(a1, v710, 0, MethodHandles.Lookup.class);
                v649 = env;
                if (String.class == 0) {
                    // goto LABEL_693;
                }
                NativeSupport.raw(a1, v710, 1, String.class);
                v649 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_693;
                }
                NativeSupport.raw(a1, v710, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_634;
                }
                v717 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_634;
                }
                // goto LABEL_634;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_634;
                }
                v719 = env;
                if (self.findStatic == 0) {
                    v664 = NativeSupport.raw(a1);
                    // goto LABEL_694;
                }
                v932 = NativeSupport.raw(a1, aBxes);
                v663.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_634;
                }
                v725 = env;
                v726 = NativeSupport.raw(a1, 3, Class.class, 0, v932, v717, MethodHandles.Lookup.class);
                v725 = env;
                NativeSupport.raw(a1, v726, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_692:
                    v737 = NativeSupport.exceptionOccurred();
                    // goto LABEL_825;
                }
                v731 = env;
                if (Long.TYPE == 0) {
                    v737 = NativeSupport.raw(a1);
                    // goto LABEL_825;
                }
                v733 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v726[1] = v733;
                v726[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_692;
                }
                v736 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_692;
                }
                v725 = env;
                v861 = NativeSupport.raw(a1, 3, Object.class, 0, v726);
                v861[0] = v663;
                v861[1] = "P";
                v861[2] = v736;
                v941 = InternalUtil.invokeMethodHandle();
                v941 = InternalUtil.spreadOf();
                v867 = NewGlobalRef(v941);
                v941 = sub_46EF4360ED20(a1, 44174, v867);
                // label LABEL_617:
                v649 = env;
                v650 = NativeSupport.raw(a1, 3, Object.class, 0, v332);
                v650[0] = v629;
                if (Long.class == 0) {
                    // goto LABEL_634;
                }
                if (Long.class == 0) {
                    // goto LABEL_634;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_634;
                }
                v656 = Long.valueOf();
                v650[1] = v656;
                if (NativeSupport.hasException()) {
                    // goto LABEL_634;
                }
                v657 = Long.valueOf();
                v650[2] = v657;
                if (NativeSupport.hasException()) {
                    // goto LABEL_634;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_634;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_634;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_634;
                }
                v661 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_634;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_634;
                }
                if (v661 != 0) {
                    Throw();
                    // label LABEL_634:
                    v664 = NativeSupport.exceptionOccurred();
                    // label LABEL_694:
                    v739 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_873;
                    }
                    v665 = NativeSupport.raw(a1, v664, Pl.class);
                    // label LABEL_696:
                    if (v665 == 0) {
                        // goto LABEL_873;
                    }
                    // label LABEL_697:
                    // goto LABEL_698;
                }
                // goto LABEL_745;
                // label LABEL_693:
                v664 = NativeSupport.raw(a1);
                // goto LABEL_694;
                // goto LABEL_692;
                v737 = NativeSupport.raw(a1);
                // label LABEL_825:
                if ((v737 instanceof Pl) != 0) {
                    // label LABEL_698:
                    v943.m256i_i64[0] = 0x92C04860F04F6100;
                    v943.m256i_i64[1] = v7;
                    if (((int)(NativeSupport.raw(44188, v941))) == 0) {
                        v753 = Object.lookup();
                        return;
                        v755 = new Class[3];
                        v755[0] = MethodHandles.Lookup.class;
                        v755[1] = String.class;
                        v755[2] = MethodType.class;
                        v762 = MethodType.methodType();
                        return;
                        v753.findStatic();
                        return;
                        v767 = new Class[3];
                        v767[0] = Object.class;
                        v767[1] = Long.TYPE;
                        v767[2] = Long.TYPE;
                        v776 = MethodType.methodType();
                        v778 = new Object[3];
                        v778[0] = v753;
                        v778[1] = "P";
                        v778[2] = v776;
                        v941 = InternalUtil.invokeMethodHandle();
                        v941 = InternalUtil.spreadOf();
                        v784 = NewGlobalRef(v941);
                        v941 = sub_46EF4360ED20(a1, 44188, v784);
                    }
                    v741 = new Object[3];
                    v741[0] = v737;
                    v746 = Long.valueOf();
                    v741[1] = v746;
                    v747 = Long.valueOf();
                    v741[2] = v747;
                    v751 = InternalUtil.invokeSpread();
                    if (v751 == 0) {
                        // goto LABEL_813;
                    }
                    // goto LABEL_709;
                }
                // label LABEL_612:
                Throw(v737);
                return;
                // goto LABEL_496;
                // label LABEL_596:
                NativeSupport.raw(a1);
                // goto LABEL_597;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_591:
                v123 = NativeSupport.exceptionOccurred();
                v125 = env;
                if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                    v634 = v123 instanceof Pl;
                    // label LABEL_594:
                    if (v634 == 0) {
                        // goto LABEL_873;
                    }
                    // goto LABEL_697;
                }
                // goto LABEL_616;
                // goto LABEL_596;
            }
        }
        v629 = NativeSupport.exceptionOccurred();
        // goto LABEL_614;
        v942 = NativeSupport.getField(v751, v344);
        if (NativeSupport.hasException()) {
            // goto LABEL_591;
        }
        v345 = ((int)v942) == 0;
        if (!v345) {
            if (self == 0) {
                v786 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_747;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_742;
                }
            }
            if (hM.class == 0) {
                // goto LABEL_634;
            }
            if (self.V == 0) {
                // goto LABEL_634;
            }
            v942 = self.V;
            if (NativeSupport.hasException()) {
                // goto LABEL_742;
            }
            v943.m256i_i64[0] = v342;
            if (ER.class == 0) {
                // goto LABEL_634;
            }
            if (self.y == 0) {
                // goto LABEL_634;
            }
            if (v943.m256i_i64[0] != 0) {
                v943.m256i_i64[0] = v943.m256i_i64[0].y();
                if (NativeSupport.hasException()) {
                    // goto LABEL_742;
                }
                v943.m256i_i64[1] = 0x92C64EED39F36E55;
                v943.m256i_i64[2] = v7;
                if (((int)(NativeSupport.raw(44178, v941))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_742;
                    }
                    if (lookup == 0) {
                        // goto LABEL_742;
                    }
                    v791 = Object.lookup();
                    // goto LABEL_742;
                    v349 = env;
                    if (Class.class == 0) {
                        // goto LABEL_811;
                    }
                    v793 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v349 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_811;
                    }
                    NativeSupport.raw(a1, v793, 0, MethodHandles.Lookup.class);
                    v349 = env;
                    if (String.class == 0) {
                        // goto LABEL_811;
                    }
                    NativeSupport.raw(a1, v793, 1, String.class);
                    v349 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_811;
                    }
                    NativeSupport.raw(a1, v793, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_742;
                    }
                    v799 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_742;
                    }
                    // goto LABEL_742;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_742;
                    }
                    v374 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_828;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v947 = v791.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_742;
                    }
                    if (Float.class == 0) {
                        // goto LABEL_742;
                    }
                    v382 = env;
                    if (Float.TYPE == 0) {
                        // goto LABEL_829;
                    }
                    NativeSupport.raw(a1, Float.class, Float.TYPE);
                    v349 = env;
                    if (Class.class == 0) {
                        // goto LABEL_811;
                    }
                    v807 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v349 = env;
                    if (Object.class == 0) {
                        // goto LABEL_811;
                    }
                    NativeSupport.raw(a1, v807, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_742;
                    }
                    v382 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_829;
                    }
                    v813 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v807[1] = v813;
                    v807[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_742;
                    }
                    v816 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_742;
                    }
                    v349 = env;
                    if (Object.class == 0) {
                        // goto LABEL_811;
                    }
                    v818 = NativeSupport.raw(a1, 3, Object.class, 0, v807, v799);
                    v818[0] = v791;
                    v818[1] = "\u00fc";
                    v818[2] = v816;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_742;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_742;
                    }
                    v941 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_742;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_742;
                    }
                    v941 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_742;
                    }
                    v824 = NewGlobalRef(v941);
                    v941 = sub_46EF4360ED20(a1, 44178, v824);
                }
                v349 = env;
                if (Object.class == 0) {
                    // goto LABEL_811;
                }
                v350 = NativeSupport.raw(a1, 3, Object.class, 0);
                v350[0] = v943.m256i_i64[0];
                if (Long.class == 0) {
                    // goto LABEL_742;
                }
                if (Long.class == 0) {
                    // goto LABEL_742;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_742;
                }
                v356 = Long.valueOf();
                v350[1] = v356;
                if (NativeSupport.hasException()) {
                    // goto LABEL_742;
                }
                v357 = Long.valueOf();
                v350[2] = v357;
                if (NativeSupport.hasException()) {
                    // goto LABEL_742;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_742;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_742;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_742;
                }
                v361 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_742;
                }
                if (Float.class == 0) {
                    // goto LABEL_742;
                }
                if (self.floatValue == 0) {
                    // goto LABEL_742;
                }
                v943.m256i_i32[0] = v361.floatValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_742;
                }
                v943.m256i_i64[1] = 0x92D84CD4EF9B0303;
                v943.m256i_i64[2] = v7;
                if (((int)(NativeSupport.raw(44187, v941))) != 0) {
                    // goto LABEL_381;
                }
                if (Object.class == 0) {
                    // goto LABEL_742;
                }
                if (lookup == 0) {
                    // goto LABEL_742;
                }
                v364 = Object.lookup();
                // goto LABEL_742;
                v349 = env;
                if (Class.class == 0) {
                    // goto LABEL_811;
                }
                v366 = NativeSupport.raw(a1, 3, Class.class, 0);
                v349 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_811;
                }
                NativeSupport.raw(a1, v366, 0, MethodHandles.Lookup.class);
                v349 = env;
                if (String.class == 0) {
                    // goto LABEL_811;
                }
                NativeSupport.raw(a1, v366, 1, String.class);
                v349 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_811;
                }
                NativeSupport.raw(a1, v366, 2, MethodType.class);
                // label LABEL_742:
                v787 = NativeSupport.exceptionOccurred();
                // label LABEL_743:
                v145 = env;
                if (Pl.class == 0) {
                    // goto LABEL_872;
                }
                v634 = NativeSupport.raw(a1, v787, Pl.class);
                // goto LABEL_594;
                v374 = env;
                v922 = NativeSupport.raw(a1, aBxes);
                v948 = v364.findStatic();
                // goto LABEL_742;
                v349 = env;
                if (Class.class == 0) {
                    // goto LABEL_811;
                }
                v378 = NativeSupport.raw(a1, 4, Class.class, 0, v922, v372, MethodType.class);
                if (Float.class == 0) {
                    // goto LABEL_742;
                }
                v382 = env;
                v384 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                v378[0] = v384;
                v378[1] = Float.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_742;
                }
                v382 = env;
                v390 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v378[2] = v390;
                v378[3] = Long.TYPE;
                v393 = MethodType.class.method();
                v349 = env;
                if (Object.class == 0) {
                    // goto LABEL_811;
                }
                v395 = NativeSupport.raw(a1, 3, Object.class, 0, v378);
                v395[0] = v364;
                v395[1] = "P";
                v395[2] = v393;
                v941 = InternalUtil.invokeMethodHandle();
                v941 = InternalUtil.spreadOf();
                v401 = NewGlobalRef(v941);
                v941 = sub_46EF4360ED20(a1, 44187, v401);
                // label LABEL_381:
                v349 = env;
                v403 = NativeSupport.raw(a1, 4, Object.class, 0);
                v409 = Float.valueOf();
                v403[0] = v409;
                v410 = Float.valueOf();
                v403[1] = v410;
                v416 = Long.valueOf();
                v403[2] = v416;
                v417 = Long.valueOf();
                v403[3] = v417;
                v421 = InternalUtil.invokeSpread();
                // label LABEL_517:
                v943.m256i_i64[0] = self;
                v943.m256i_i64[1] = v421;
                v943.m256i_i64[2] = DC.d;
                v943.m256i_i64[3] = 0x92D936822F03216C;
                if (((int)(NativeSupport.raw(44191, v941))) == 0) {
                    v553 = Object.lookup();
                    return;
                    v555 = new Class[3];
                    v555[0] = MethodHandles.Lookup.class;
                    v555[1] = String.class;
                    v555[2] = MethodType.class;
                    v562 = MethodType.methodType();
                    return;
                    v945 = v553.findStatic();
                    return;
                    v567 = new Class[2];
                    v567[0] = Long.TYPE;
                    v567[1] = Long.TYPE;
                    v575 = MethodType.methodType();
                    v577 = new Object[3];
                    v577[0] = v553;
                    v577[1] = "r";
                    v577[2] = v575;
                    v941 = InternalUtil.invokeMethodHandle();
                    v941 = InternalUtil.spreadOf();
                    v583 = NewGlobalRef(v941);
                    v941 = sub_46EF4360ED20(a1, 44191, v583);
                }
                v585 = new Object[2];
                v590 = Long.valueOf();
                v585[0] = v590;
                v591 = Long.valueOf();
                v585[1] = v591;
                v595 = InternalUtil.invokeSpread();
                v943.m256i_i64[3] = v595;
                // label LABEL_429:
                if (v342 != 0) {
                    v342.s(v943);
                    return;
                }
                // label LABEL_488:
                // goto LABEL_813;
                // goto LABEL_742;
                // label LABEL_811:
                v787 = NativeSupport.raw(a1);
                // goto LABEL_743;
                // goto LABEL_742;
                // label LABEL_829:
                v787 = NativeSupport.raw(a1);
                // goto LABEL_743;
                // label LABEL_828:
                v787 = NativeSupport.raw(a1);
                // goto LABEL_743;
            }
            // label LABEL_745:
            v786 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_634;
            // label LABEL_747:
            v664 = NativeSupport.raw(a1);
            // goto LABEL_694;
        }
        // label LABEL_500:
        v943.m256i_i64[0] = 0x92C0DFE6DDA20C2B;
        v943.m256i_i64[1] = v945;
        if (((int)(NativeSupport.raw(44190, v941))) == 0) {
            v676 = Object.lookup();
            return;
            v678 = new Class[3];
            v678[0] = MethodHandles.Lookup.class;
            v678[1] = String.class;
            v678[2] = MethodType.class;
            v684 = MethodType.methodType();
            return;
            v676.findStatic();
            return;
            v689 = new Class[3];
            v692 = env;
            NativeSupport.raw(a1, v689, 0, Object.class);
            v689[1] = Long.TYPE;
            v689[2] = Long.TYPE;
            v700 = MethodType.methodType();
            v702 = new Object[3];
            v702[0] = v676;
            v702[1] = "\u00fc";
            v702[2] = v700;
            v941 = InternalUtil.invokeMethodHandle();
            v941 = InternalUtil.spreadOf();
            v708 = NewGlobalRef(v941);
            v941 = sub_46EF4360ED20(a1, 44190, v708);
        }
        v534 = new Object[3];
        v534[0] = v342.z;
        v539 = Long.valueOf();
        v534[1] = v539;
        v540 = Long.valueOf();
        v534[2] = v540;
        v544 = InternalUtil.invokeSpread();
        v942 = TU.S(v544);
        // goto LABEL_517;
    }

    // native EA: 0x46ef3a561d80  ((La/Y5;)V)
    // lift confidence: low
    public void M(Y5 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v38;
            long v40;
            long v42;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v75;
            long v76;
            long v80;
            int v86;
            long v89;
            int v93;
            long v97;
            long v101;
            long v102;
            long v103;
            long v105;
            long v107;
            long v108;
            long v110;
            long v112;
            long v114;
            long v117;
            long v118;
            long v124;
            long v125;
            long v129;
            long v131;
            long v132;
            byte v133;
            long v135;
            long v137;
            long v138;
            long v144;
            long v145;
            long v149;
            long v151;
            long v152;
            long v154;
            long v155;
            long v162;
            long v164;
            long v170;
            long v172;
            long v173;
            long v178;
            long v182;
            long v184;
            long v190;
            long v192;
            long v195;
            long v199;
            long v201;
            long v207;
            long v208;
            long v213;
            long v215;
            long v218;
            long v219;
            long v222;
            long v227;
            long v228;
            long v232;
            long v234;
            long v236;
            long v243;
            long v248;
            long v257;
            long v259;
            long v265;
            long v269;
            long v272;
            long v276;
            long v278;
            long v283;
            long v284;
            long v289;
            long v291;
            long v294;
            long v295;
            long v298;
            long v299;
            long v305;
            long v306;
            long v310;
            long v312;
            long v313;
            long v315;
            long v320;
            long v321;
            long v325;
            long v327;
            long v332;
            long v333;
            long v337;
            long v339;
            long v344;
            long v345;
            long v349;
            long v354;
            long v355;
            long v358;
            long v363;
            long v364;
            long v368;
            long v371;
            long v376;
            long v377;
            long v381;
            long v384;
            long v389;
            long v390;
            long v394;
            long v398;
            long v400;
            long v406;
            long v412;
            long v425;
            long v427;
            long v433;
            long v435;
            long v439;
            long v444;
            long v445;
            long v449;
            long v454;
            long v456;
            long v462;
            long v468;
            long v477;
            long v479;
            long v485;
            long v487;
            long v492;
            long v493;
            long v497;
            long v499;
            long v501;
            long v502;
            long v508;
            long v510;
            long v515;
            long v520;
            long v522;
            long v525;
            long v527;
            long v533;
            long v535;
            long v541;
            long v542;
            long v546;
            long v551;
            long v557;
            long v562;
            long v567;
            long v570;
            long v572;
            long v578;
            long v580;
            long v586;
            long v587;
            long v591;
            long v593;
            long v595;
            long v598;
            long v601;
            long v607;
            long v613;
            long v616;
            long v618;
            long v624;
            long v626;
            long v632;
            long v633;
            long v637;
            long v643;
            long v645;
            long v646;
            long v653;
            long v655;
            long v657;
            long v664;
            long v670;
            long v676;
            long v679;
            long v681;
            long v687;
            long v689;
            long v691;
            long v698;
            long v704;
            long v710;
            long v713;
            long v715;
            long v721;
            long v723;
            long v726;
            long v730;
            long v732;
            long v738;
            long v739;
            long v744;
            long v746;
            long v749;
            long v750;
            long v753;
            long v754;
            long v760;
            long v761;
            long v765;
            long v767;
            long v768;
            long v770;
            long v777;
            long v779;
            long v785;
            long v786;
            long v791;
            long v793;
            long v796;
            long v797;
            long v800;
            long v802;
            long v809;
            long v814;
            long v823;
            long v825;
            long v835;
            long v836;
            long v838;
            long v842;
            long v846;
            long v847;
            long v853;
            long v854;
            long v858;
            long v860;
            long v861;
            byte v862;
            long v864;
            long v866;
            long v868;
            long v871;
            long v876;
            long v882;
            long v885;
            long v893;
            long v895;
            long v899;
            long v902;
            long v905;
            long v910;
            long v913;
            long v918;
            long v920;
            long v922;
            long v926;
            long v928;
            long v930;
            long v933;
            long v937;
            long v939;
            long v945;
            long v946;
            long v951;
            long v953;
            long v956;
            long v957;
            long v960;
            long v962;
            long v969;
            long v974;
            long v983;
            long v985;
            long v992;
            long v998;
            long v1002;
            long v1008;
            long v1011;
            long v1017;
            long v1020;
            long v1026;
            long v1029;
            long v1031;
            long v1034;
            long v1039;
            long v1045;
            long v1054;
            long v1056;
            long v1060;
            long v1062;
            long v1064;
            long v1066;
            long v1069;
            long v1074;
            long v1080;
            long v1090;
            long v1092;
            long v1096;
            long v1098;
            long v1104;
            long v1106;
            long v1107;
            long v1110;
            long v1112;
            long v1119;
            long v1124;
            long v1133;
            long v1135;
            long v1141;
            long v1143;
            long v1148;
            long v1149;
            long v1153;
            long v1157;
            long v1159;
            long v1166;
            long v1171;
            long v1180;
            long v1182;
            long v1188;
            long v1190;
            long v1195;
            long v1196;
            long v1200;
            long v1203;
            long v1206;
            long v1214;
            long v1215;
            long v1218;
            long v1221;
            long v1223;
            long v1230;
            long v1241;
            long v1242;
            Object[] v1243 = new Object[5];
            long v1244;
            long v1245;
            long v1246;
            long v1248;

        v8 = hM.b ^ 0x27EF981C010B;
        if (((int)(NativeSupport.raw(44159, v1241))) == 0) {
            v40 = Object.lookup();
            return;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "P";
            v68[2] = v66;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44159, v74);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v1242 = v20.intValue();
        v1246 = v1242;
        if (v1242 == 0) {
            // goto LABEL_67;
        }
        if (((int)(NativeSupport.raw(44160, v1241))) != 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_111;
        }
        if (lookup == 0) {
            // goto LABEL_111;
        }
        v101 = Object.lookup();
        // goto LABEL_111;
        v154 = env;
        if (Class.class == 0) {
            // goto LABEL_193;
        }
        v155 = NativeSupport.raw(a1, 3, Class.class, 0);
        v154 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_193;
        }
        NativeSupport.raw(a1, v155, 0, MethodHandles.Lookup.class);
        v154 = env;
        if (String.class == 0) {
            // goto LABEL_193;
        }
        NativeSupport.raw(a1, v155, 1, String.class);
        v154 = env;
        if (MethodType.class == 0) {
            // goto LABEL_193;
        }
        NativeSupport.raw(a1, v155, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_111;
        }
        v162 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        // goto LABEL_111;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_111;
        }
        v164 = env;
        if (self.findStatic == 0) {
            v102 = NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        NativeSupport.raw(a1, aBxes);
        v101.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (Boolean.class == 0) {
            // goto LABEL_111;
        }
        v170 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_795;
        }
        v1245 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v154 = env;
        // label LABEL_193:
        v102 = NativeSupport.raw(a1);
        // goto LABEL_112;
        NativeSupport.raw(a1, v172, 0, v173);
        if (Long.class == 0) {
            // goto LABEL_111;
        }
        v170 = env;
        if (Long.TYPE == 0) {
            // label LABEL_795:
            v102 = NativeSupport.raw(a1);
            // label LABEL_112:
            v105 = env;
            if (Pl.class == 0) {
                // goto LABEL_803;
            }
            if ((NativeSupport.raw(a1, v102, Pl.class)) == 0) {
                if ((v102 instanceof Pl) == 0) {
                    // goto LABEL_1160;
                }
                // goto LABEL_217;
            }
            // goto LABEL_126;
        }
        v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v172[1] = v178;
        v172[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_111;
        }
        v182 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v154 = env;
        if (Object.class == 0) {
            // goto LABEL_193;
        }
        v184 = NativeSupport.raw(a1, 3, Object.class, 0, v172, v162);
        v184[0] = v101;
        v184[1] = "\u00fc";
        v184[2] = v182;
        if (InternalUtil.class == 0) {
            // goto LABEL_111;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_111;
        }
        v1241 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_111;
        }
        v1241 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v190 = NewGlobalRef(v1241);
        v1241 = sub_46EF4360ED20(a1, 44160, v190);
        // label LABEL_19:
        v24 = env;
        if (Object.class == 0) {
            v108 = NativeSupport.raw(a1);
            // label LABEL_124:
            v114 = env;
            if (Pl.class == 0) {
                // goto LABEL_825;
            }
            if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                v133 = v108 instanceof Pl;
                // label LABEL_216:
                if (v133 == 0) {
                    // goto LABEL_1160;
                }
                // label LABEL_217:
                // label LABEL_218:
                if (((int)(NativeSupport.raw(44171, v1241))) != 0) {
                    // label LABEL_219:
                    v222 = new Object[3];
                    v222[0] = v108;
                    v227 = Long.valueOf();
                    v222[1] = v227;
                    v228 = Long.valueOf();
                    v222[2] = v228;
                    v232 = InternalUtil.invokeSpread();
                    if (v232 == 0) {
                        // goto LABEL_1162;
                    }
                    // label LABEL_1158:
                    Throw();
                    return;
                }
                v234 = Object.lookup();
                return;
                v236 = new Class[3];
                v236[0] = MethodHandles.Lookup.class;
                v236[1] = String.class;
                v236[2] = MethodType.class;
                v243 = MethodType.methodType();
                return;
                v234.findStatic();
                return;
                v248 = new Class[3];
                v248[0] = Object.class;
                v248[1] = Long.TYPE;
                v248[2] = Long.TYPE;
                v257 = MethodType.methodType();
                v259 = new Object[3];
                v259[0] = v234;
                v259[1] = "P";
                v259[2] = v257;
                v1241 = InternalUtil.invokeMethodHandle();
                v1241 = InternalUtil.spreadOf();
                v265 = NewGlobalRef(v1241);
                // label LABEL_258:
                v1241 = sub_46EF4360ED20(a1, 44171, v265);
                // goto LABEL_219;
            }
            // label LABEL_126:
            if (((int)(NativeSupport.raw(44168, v1241))) != 0) {
                // goto LABEL_127;
            }
            // label LABEL_143:
            v132 = NativeSupport.exceptionOccurred();
            // label LABEL_214:
            v135 = env;
            if (Pl.class == 0) {
                // goto LABEL_1110;
            }
            v133 = NativeSupport.raw(a1, v132, Pl.class);
            // goto LABEL_216;
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_213;
            }
            v192 = NativeSupport.raw(a1, 3, Class.class, 0);
            v117 = env;
            // label LABEL_213:
            v132 = NativeSupport.raw(a1);
            // goto LABEL_214;
            NativeSupport.raw(a1, v192, 2, v195);
            if (methodType == 0) {
                // goto LABEL_143;
            }
            v199 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            // goto LABEL_143;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_143;
            }
            v201 = env;
            if (self.findStatic == 0) {
                v132 = NativeSupport.raw(a1);
                // goto LABEL_214;
            }
            v1203 = NativeSupport.raw(a1, aBxes);
            v131.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (Pl.class == 0) {
                // goto LABEL_912;
            }
            v207 = env;
            v208 = NativeSupport.raw(a1, 3, Class.class, 0, v1203, v199, MethodHandles.Lookup.class);
            v207 = env;
            NativeSupport.raw(a1, v208, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_212;
            }
            v213 = env;
            if (Long.TYPE == 0) {
                v219 = NativeSupport.raw(a1);
                // goto LABEL_957;
            }
            v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v208[1] = v215;
            v208[2] = Long.TYPE;
            // label LABEL_212:
            // label LABEL_957:
            if ((v219 instanceof Pl) == 0) {
                // goto LABEL_1062;
            }
            // goto LABEL_218;
            v207 = env;
            v992 = NativeSupport.raw(a1, 3, Object.class, 0, v208);
            v992[0] = v131;
            v992[1] = "P";
            v992[2] = v218;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v998 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44168, v998);
            // label LABEL_127:
            v117 = env;
            v118 = NativeSupport.raw(a1, 3, Object.class, 0);
            v118[0] = v219;
            v124 = Long.valueOf();
            v118[1] = v124;
            v125 = Long.valueOf();
            v118[2] = v125;
            v129 = InternalUtil.invokeSpread();
            if (v129 != 0) {
                Throw();
            } else {
                v835 = env;
                if (NullPointerException.class == 0) {
                    v132 = NativeSupport.raw(a1);
                    // goto LABEL_214;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_143;
            // goto LABEL_213;
            // goto LABEL_212;
            v219 = NativeSupport.raw(a1);
            // goto LABEL_957;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = v129;
        if (Long.class == 0) {
            // goto LABEL_117;
        }
        if (Long.class == 0) {
            // goto LABEL_117;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_117;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_117;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_117;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_117;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_111:
            v102 = NativeSupport.exceptionOccurred();
            // goto LABEL_112;
        }
        // label LABEL_117:
        v108 = NativeSupport.exceptionOccurred();
        // goto LABEL_124;
        v1242 = (int)(v36.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (((int)v1242) == 0) {
            return;
        }
        if (self == 0) {
            v838 = env;
            if (NullPointerException.class == 0) {
                v836 = NativeSupport.raw(a1);
                // label LABEL_809:
                v114 = env;
                if ((NativeSupport.raw(a1, v836, Pl.class)) == 0) {
                    v862 = v836 instanceof Pl;
                    // label LABEL_916:
                    if (v862 == 0) {
                        // goto LABEL_1160;
                    }
                    // label LABEL_917:
                    // label LABEL_918:
                    if (((int)(NativeSupport.raw(44176, v1241))) != 0) {
                        // goto LABEL_219;
                    }
                    v960 = Object.lookup();
                    return;
                    v962 = new Class[3];
                    v962[0] = MethodHandles.Lookup.class;
                    v962[1] = String.class;
                    v962[2] = MethodType.class;
                    v969 = MethodType.methodType();
                    return;
                    v960.findStatic();
                    return;
                    v974 = new Class[3];
                    v974[0] = Object.class;
                    v974[1] = Long.TYPE;
                    v974[2] = Long.TYPE;
                    v983 = MethodType.methodType();
                    v985 = new Object[3];
                    v985[0] = v960;
                    v985[1] = "P";
                    v985[2] = v983;
                    v1241 = InternalUtil.invokeMethodHandle();
                    v1241 = InternalUtil.spreadOf();
                    v265 = NewGlobalRef(v1241);
                    // goto LABEL_258;
                }
                // label LABEL_811:
                if (((int)(NativeSupport.raw(44173, v1241))) != 0) {
                    // goto LABEL_812;
                }
                // label LABEL_830:
                v861 = NativeSupport.exceptionOccurred();
                // label LABEL_914:
                v135 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1110;
                }
                v862 = NativeSupport.raw(a1, v861, Pl.class);
                // goto LABEL_916;
                v846 = env;
                if (Class.class == 0) {
                    // goto LABEL_913;
                }
                v930 = NativeSupport.raw(a1, 3, Class.class, 0);
                v846 = env;
                // label LABEL_913:
                v861 = NativeSupport.raw(a1);
                // goto LABEL_914;
                NativeSupport.raw(a1, v930, 2, v933);
                if (methodType == 0) {
                    // goto LABEL_830;
                }
                v937 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_830;
                }
                // goto LABEL_830;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_830;
                }
                v939 = env;
                if (self.findStatic == 0) {
                    v861 = NativeSupport.raw(a1);
                    // goto LABEL_914;
                }
                v1230 = NativeSupport.raw(a1, aBxes);
                v860.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_830;
                }
                if (Pl.class == 0) {
                    // goto LABEL_912;
                }
                v945 = env;
                v946 = NativeSupport.raw(a1, 3, Class.class, 0, v1230, v937, MethodHandles.Lookup.class, v1241);
                v945 = env;
                NativeSupport.raw(a1, v946, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_911;
                }
                v951 = env;
                if (Long.TYPE == 0) {
                    v957 = NativeSupport.raw(a1);
                    // goto LABEL_1060;
                }
                v953 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v946[1] = v953;
                v946[2] = Long.TYPE;
                // label LABEL_911:
                // label LABEL_1060:
                if ((v957 instanceof Pl) == 0) {
                    // goto LABEL_1062;
                }
                // goto LABEL_918;
                v945 = env;
                v1098 = NativeSupport.raw(a1, 3, Object.class, 0, v946);
                v1098[0] = v860;
                v1098[1] = "P";
                v1098[2] = v956;
                v1241 = InternalUtil.invokeMethodHandle();
                v1241 = InternalUtil.spreadOf();
                v1104 = NewGlobalRef(v1241);
                v1241 = sub_46EF4360ED20(a1, 44173, v1104);
                // label LABEL_812:
                v846 = env;
                v847 = NativeSupport.raw(a1, 3, Object.class, 0);
                v847[0] = v957;
                v853 = Long.valueOf();
                v847[1] = v853;
                v854 = Long.valueOf();
                v847[2] = v854;
                v858 = InternalUtil.invokeSpread();
                if (v858 != 0) {
                    Throw();
                } else {
                    v1062 = env;
                    if (NullPointerException.class == 0) {
                        v861 = NativeSupport.raw(a1);
                        // goto LABEL_914;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_830;
                // goto LABEL_913;
                // goto LABEL_911;
                v957 = NativeSupport.raw(a1);
                // goto LABEL_1060;
                // label LABEL_825:
                NativeSupport.raw(a1);
                // label LABEL_826:
                // goto LABEL_1160;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_799:
                v103 = NativeSupport.exceptionOccurred();
                v105 = env;
                if (Pl.class == 0) {
                    // goto LABEL_803;
                }
                if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
                    if ((v103 instanceof Pl) == 0) {
                        // goto LABEL_1160;
                    }
                    // goto LABEL_917;
                }
                // goto LABEL_811;
            }
        }
        v836 = NativeSupport.exceptionOccurred();
        // goto LABEL_809;
        v1242 = NativeSupport.getField(v858, v38);
        if (NativeSupport.hasException()) {
            // goto LABEL_799;
        }
        if (((int)v1242) == 0) {
            return;
        }
        // label LABEL_67:
        if (self == 0) {
            v110 = env;
            if (NullPointerException.class == 0) {
                v107 = NativeSupport.raw(a1);
                // goto LABEL_146;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
        }
        v107 = NativeSupport.exceptionOccurred();
        // label LABEL_146:
        v135 = env;
        if (Pl.class == 0) {
            // goto LABEL_1110;
        }
        if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
            // goto LABEL_1160;
        }
        // goto LABEL_148;
        v1242 = NativeSupport.getField(self, v75);
        if (NativeSupport.hasException()) {
            // label LABEL_120:
            v103 = NativeSupport.exceptionOccurred();
            v112 = env;
            if (Pl.class == 0) {
                // goto LABEL_1159;
            }
            if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
                // goto LABEL_1160;
            }
            // label LABEL_148:
            if (((int)(NativeSupport.raw(44177, v1241))) != 0) {
                // goto LABEL_149;
            }
            // label LABEL_165:
            v152 = NativeSupport.exceptionOccurred();
            // label LABEL_279:
            v135 = env;
            if (Pl.class == 0) {
                // goto LABEL_1110;
            }
            if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                // goto LABEL_1160;
            }
            // goto LABEL_282;
            v137 = env;
            if (Class.class == 0) {
                // goto LABEL_278;
            }
            v269 = NativeSupport.raw(a1, 3, Class.class, 0);
            v137 = env;
            // label LABEL_278:
            v152 = NativeSupport.raw(a1);
            // goto LABEL_279;
            NativeSupport.raw(a1, v269, 2, v272);
            if (methodType == 0) {
                // goto LABEL_165;
            }
            v276 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            // goto LABEL_165;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_165;
            }
            v278 = env;
            if (self.findStatic == 0) {
                v152 = NativeSupport.raw(a1);
                // goto LABEL_279;
            }
            v1206 = NativeSupport.raw(a1, aBxes);
            v151.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (Pl.class == 0) {
                // goto LABEL_912;
            }
            v283 = env;
            v284 = NativeSupport.raw(a1, 3, Class.class, 0, v1206, v276, MethodHandles.Lookup.class, v1241);
            v283 = env;
            NativeSupport.raw(a1, v284, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_277;
            }
            v289 = env;
            if (Long.TYPE == 0) {
                v295 = NativeSupport.raw(a1);
                // goto LABEL_967;
            }
            v291 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v284[1] = v291;
            v284[2] = Long.TYPE;
            // label LABEL_277:
            // label LABEL_967:
            if ((v295 instanceof Pl) == 0) {
                // goto LABEL_1062;
            }
            // label LABEL_282:
            if (((int)(NativeSupport.raw(44179, v1241))) != 0) {
                // goto LABEL_283;
            }
            // label LABEL_299:
            v313 = NativeSupport.exceptionOccurred();
            // label LABEL_708:
            v135 = env;
            if (Pl.class == 0) {
                // goto LABEL_1110;
            }
            if ((NativeSupport.raw(a1, v313, Pl.class)) == 0) {
                // goto LABEL_1160;
            }
            // goto LABEL_710;
            v298 = env;
            if (Class.class == 0) {
                // goto LABEL_707;
            }
            v723 = NativeSupport.raw(a1, 3, Class.class, 0);
            v298 = env;
            // label LABEL_707:
            v313 = NativeSupport.raw(a1);
            // goto LABEL_708;
            NativeSupport.raw(a1, v723, 2, v726);
            if (methodType == 0) {
                // goto LABEL_299;
            }
            v730 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            // goto LABEL_299;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_299;
            }
            v732 = env;
            if (self.findStatic == 0) {
                v313 = NativeSupport.raw(a1);
                // goto LABEL_708;
            }
            v1221 = NativeSupport.raw(a1, aBxes);
            v312.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_299;
            }
            v738 = env;
            v739 = NativeSupport.raw(a1, 3, Class.class, 0, v1221, v730, MethodHandles.Lookup.class);
            v738 = env;
            NativeSupport.raw(a1, v739, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_706;
            }
            v744 = env;
            if (Long.TYPE == 0) {
                v750 = NativeSupport.raw(a1);
                // goto LABEL_979;
            }
            v746 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v739[1] = v746;
            v739[2] = Long.TYPE;
            // label LABEL_706:
            // label LABEL_979:
            if ((v750 instanceof Pl) == 0) {
                // goto LABEL_1062;
            }
            // label LABEL_711:
            if (((int)(NativeSupport.raw(44219, v1241))) != 0) {
                // goto LABEL_712;
            }
            if (Object.class == 0) {
                // goto LABEL_728;
            }
            if (lookup == 0) {
                // goto LABEL_728;
            }
            v767 = Object.lookup();
            // goto LABEL_728;
            v753 = env;
            if (Class.class == 0) {
                // goto LABEL_748;
            }
            v770 = NativeSupport.raw(a1, 3, Class.class, 0);
            v753 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_748;
            }
            NativeSupport.raw(a1, v770, 0, MethodHandles.Lookup.class);
            v753 = env;
            if (String.class == 0) {
                // goto LABEL_748;
            }
            NativeSupport.raw(a1, v770, 1, String.class);
            v753 = env;
            if (MethodType.class == 0) {
                // goto LABEL_748;
            }
            NativeSupport.raw(a1, v770, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_728;
            }
            v777 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_728;
            }
            // goto LABEL_728;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_728;
            }
            v779 = env;
            if (self.findStatic == 0) {
                v768 = NativeSupport.raw(a1);
                // goto LABEL_749;
            }
            v1223 = NativeSupport.raw(a1, aBxes);
            v767.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_728;
            }
            v785 = env;
            v786 = NativeSupport.raw(a1, 3, Class.class, 0, v1223, v777, MethodHandles.Lookup.class);
            v785 = env;
            NativeSupport.raw(a1, v786, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_747:
                v797 = NativeSupport.exceptionOccurred();
                // goto LABEL_991;
            }
            v791 = env;
            if (Long.TYPE == 0) {
                v797 = NativeSupport.raw(a1);
                // goto LABEL_991;
            }
            v793 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v786[1] = v793;
            v786[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_747;
            }
            v796 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_747;
            }
            v785 = env;
            v1020 = NativeSupport.raw(a1, 3, Object.class, 0, v786);
            v1020[0] = v767;
            v1020[1] = "P";
            v1020[2] = v796;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v1026 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44219, v1026);
            // label LABEL_712:
            v753 = env;
            v754 = NativeSupport.raw(a1, 3, Object.class, 0);
            v754[0] = v750;
            if (Long.class == 0) {
                // goto LABEL_728;
            }
            if (Long.class == 0) {
                // goto LABEL_728;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_728;
            }
            v760 = Long.valueOf();
            v754[1] = v760;
            if (NativeSupport.hasException()) {
                // goto LABEL_728;
            }
            v761 = Long.valueOf();
            v754[2] = v761;
            if (NativeSupport.hasException()) {
                // goto LABEL_728;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_728;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_728;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_728;
            }
            v765 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_728;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_728;
            }
            if (v765 != 0) {
                Throw();
                // label LABEL_728:
                v768 = NativeSupport.exceptionOccurred();
                // goto LABEL_749;
            }
            v928 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_728;
            v768 = NativeSupport.raw(a1);
            // label LABEL_749:
            v135 = env;
            if ((NativeSupport.raw(a1, v768, Pl.class)) == 0) {
                // goto LABEL_1160;
            }
            // label LABEL_751:
            // label LABEL_752:
            if (((int)(NativeSupport.raw(44221, v1241))) != 0) {
                // goto LABEL_219;
            }
            v800 = Object.lookup();
            return;
            v802 = new Class[3];
            v802[0] = MethodHandles.Lookup.class;
            v802[1] = String.class;
            v802[2] = MethodType.class;
            v809 = MethodType.methodType();
            return;
            v800.findStatic();
            return;
            v814 = new Class[3];
            v814[0] = Object.class;
            v814[1] = Long.TYPE;
            v814[2] = Long.TYPE;
            v823 = MethodType.methodType();
            v825 = new Object[3];
            v825[0] = v800;
            v825[1] = "P";
            v825[2] = v823;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v265 = NewGlobalRef(v1241);
            // goto LABEL_258;
            // label LABEL_1110:
            NativeSupport.raw(a1);
            // goto LABEL_1160;
            // label LABEL_748:
            v768 = NativeSupport.raw(a1);
            // goto LABEL_749;
            // goto LABEL_747;
            v797 = NativeSupport.raw(a1);
            // label LABEL_991:
            if ((v797 instanceof Pl) != 0) {
                // goto LABEL_752;
            }
            // label LABEL_1062:
            Throw(v797);
            return;
            // goto LABEL_912;
            v738 = env;
            v1011 = NativeSupport.raw(a1, 3, Object.class, 0, v739);
            v1011[0] = v312;
            v1011[1] = "P";
            v1011[2] = v749;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v1017 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44179, v1017);
            // label LABEL_283:
            v298 = env;
            v299 = NativeSupport.raw(a1, 3, Object.class, 0);
            v299[0] = v797;
            v305 = Long.valueOf();
            v299[1] = v305;
            v306 = Long.valueOf();
            v299[2] = v306;
            v310 = InternalUtil.invokeSpread();
            if (v310 != 0) {
                Throw();
            } else {
                v864 = env;
                if (NullPointerException.class == 0) {
                    v313 = NativeSupport.raw(a1);
                    // goto LABEL_708;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_299;
            // goto LABEL_707;
            // goto LABEL_706;
            v750 = NativeSupport.raw(a1);
            // goto LABEL_979;
            // label LABEL_912:
            v103 = NativeSupport.exceptionOccurred();
            // goto LABEL_826;
            v283 = env;
            v1002 = NativeSupport.raw(a1, 3, Object.class, 0, v284);
            v1002[0] = v151;
            v1002[1] = "P";
            v1002[2] = v294;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v1008 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44177, v1008);
            // label LABEL_149:
            v137 = env;
            v138 = NativeSupport.raw(a1, 3, Object.class, 0);
            v138[0] = v310;
            v144 = Long.valueOf();
            v138[1] = v144;
            v145 = Long.valueOf();
            v138[2] = v145;
            v149 = InternalUtil.invokeSpread();
            if (v149 != 0) {
                Throw();
            } else {
                v842 = env;
                if (NullPointerException.class == 0) {
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_279;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_165;
            // goto LABEL_278;
            // goto LABEL_277;
            v295 = NativeSupport.raw(a1);
            // goto LABEL_967;
        }
        v76 = hM.b ^ 0x67C99265BA20;
        if (Pl.class == 0) {
            // goto LABEL_343;
        }
        if (((int)v149) > 0) {
            if (self == 0) {
                v645 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_787;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_619;
                }
            }
            if (hM.class == 0) {
                // goto LABEL_619;
            }
            if (self.U == 0) {
                // goto LABEL_619;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_619;
            }
            --LODWORD(v1243[0]);
            v80 = (int)self.U;
            if (self == 0) {
                v645 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_787;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_619;
                }
                v80 = (int)self.U;
            }
            self.U = v80;
            if (NativeSupport.hasException()) {
                // goto LABEL_619;
            }
            // label LABEL_80:
            v1242 = self.k;
            if (((int)v1242) == 0) {
                return;
            }
            return;
            v86 = hM.b ^ 0x2E7322F2F127;
            v86[0] = /*value unresolved*/ null;
            return;
            v89 = self.J(hM.b ^ 0x2E7322F2F127);
            v93 = self.J(hM.b ^ 0x2E7322F2F127);
        // [invalid target] if ((self.J(hM.b ^ 0x2E7322F2F127)) != 0) {
                v93[0] = /*value unresolved*/ null;
                v97 = Long.valueOf(self.J(hM.b ^ 0x2E7322F2F127));
        // [invalid target] self.J(hM.b ^ 0x2E7322F2F127)[0] = /*value unresolved*/ null;
                // goto LABEL_107;
            }
            // label LABEL_1162:
            return;
            // goto LABEL_619;
            v645 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_80;
            // label LABEL_619:
            v646 = NativeSupport.exceptionOccurred();
            // goto LABEL_620;
            // label LABEL_787:
            v646 = NativeSupport.raw(a1);
            // label LABEL_620:
            v105 = env;
            if ((NativeSupport.raw(a1, v646, Pl.class)) == 0) {
                if ((v646 instanceof Pl) == 0) {
                    // goto LABEL_1160;
                }
                // goto LABEL_751;
            }
            // label LABEL_710:
            // goto LABEL_711;
            // label LABEL_803:
            NativeSupport.raw(a1);
            // label LABEL_1160:
            Throw(v646);
            return;
        }
        if (((int)(NativeSupport.raw(44222, v1241))) == 0) {
            v655 = Object.lookup();
            return;
            v657 = new Class[3];
            v657[0] = MethodHandles.Lookup.class;
            v657[1] = String.class;
            v657[2] = MethodType.class;
            v664 = MethodType.methodType();
            v1245 = v655.findStatic();
            return;
            v670 = new Class[2];
            v676 = GetStaticObjectField(Long.class);
            v670[0] = v676;
            v670[1] = Long.TYPE;
            v679 = MethodType.methodType();
            v681 = new Object[3];
            v681[0] = v655;
            v681[1] = "r";
            v681[2] = v679;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v687 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44222, v687);
        }
        v315 = new Object[2];
        v320 = Long.valueOf();
        v315[0] = v320;
        v321 = Long.valueOf();
        v315[1] = v321;
        v325 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44223, v1241))) == 0) {
            v866 = Object.lookup();
            return;
            v868 = new Class[3];
            v871 = env;
            NativeSupport.raw(a1, v868, 0, MethodHandles.Lookup.class);
            v868[1] = String.class;
            v868[2] = MethodType.class;
            v876 = MethodType.methodType();
            v866.findStatic();
            return;
            v882 = new Class[3];
            v885 = env;
            NativeSupport.raw(a1, v882, 0, Object.class);
            v882[1] = Long.TYPE;
            v882[2] = Long.TYPE;
            v893 = MethodType.methodType();
            v895 = new Object[3];
            v895[0] = v866;
            v895[1] = "\u00fc";
            v895[2] = v893;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v899 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44223, v899);
        }
        v327 = new Object[3];
        v327[0] = v325;
        v332 = Long.valueOf();
        v327[1] = v332;
        v333 = Long.valueOf();
        v327[2] = v333;
        v337 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44224, v1241))) == 0) {
            v1029 = Object.lookup();
            return;
            v1031 = new Class[3];
            v1034 = env;
            NativeSupport.raw(a1, v1031, 0, MethodHandles.Lookup.class);
            v1031[1] = String.class;
            v1031[2] = MethodType.class;
            v1039 = MethodType.methodType();
            v1244 = v1029.findStatic();
            v1045 = new Class[3];
            v1045[0] = Object.class;
            v1045[1] = Long.TYPE;
            v1045[2] = Long.TYPE;
            v1054 = MethodType.methodType();
            v1056 = new Object[3];
            v1056[0] = v1029;
            v1056[1] = "\u00fc";
            v1056[2] = v1054;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v1060 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44224, v1060);
        }
        v339 = new Object[3];
        v339[0] = v337;
        v344 = Long.valueOf();
        v339[1] = v344;
        v345 = Long.valueOf();
        v339[2] = v345;
        v349 = InternalUtil.invokeSpread();
        v1242 = CFi.t(v349);
        if (((int)v1242) != 0) {
            // goto LABEL_344;
        }
        if (self == 0) {
            v354 = env;
            if (NullPointerException.class == 0) {
                v1107 = NativeSupport.raw(a1);
                // label LABEL_1067:
                v135 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1110;
                }
                if ((NativeSupport.raw(a1, v1107, Pl.class)) == 0) {
                    // goto LABEL_1160;
                }
                // label LABEL_1069:
                if (((int)(NativeSupport.raw(44228, v1241))) == 0) {
                    v1110 = Object.lookup();
                    return;
                    v1112 = new Class[3];
                    v1112[0] = MethodHandles.Lookup.class;
                    v1112[1] = String.class;
                    v1112[2] = MethodType.class;
                    v1119 = MethodType.methodType();
                    return;
                    v1110.findStatic();
                    return;
                    v1124 = new Class[3];
                    v1124[0] = Object.class;
                    v1124[1] = Long.TYPE;
                    v1124[2] = Long.TYPE;
                    v1133 = MethodType.methodType();
                    v1135 = new Object[3];
                    v1135[0] = v1110;
                    v1135[1] = "P";
                    v1135[2] = v1133;
                    v1241 = InternalUtil.invokeMethodHandle();
                    v1241 = InternalUtil.spreadOf();
                    v1141 = NewGlobalRef(v1241);
                    v1241 = sub_46EF4360ED20(a1, 44228, v1141);
                }
                v1143 = new Object[3];
                v1143[0] = v1107;
                v1148 = Long.valueOf();
                v1143[1] = v1148;
                v1149 = Long.valueOf();
                v1143[2] = v1149;
                v1153 = InternalUtil.invokeSpread();
                if (v1153 != 0) {
                    // goto LABEL_1158;
                }
                // label LABEL_1108:
                // goto LABEL_1162;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
        }
        v1107 = NativeSupport.exceptionOccurred();
        // goto LABEL_1067;
        v1242 = NativeSupport.getField(v1153, v355);
        if (NativeSupport.hasException()) {
            // label LABEL_340:
            v103 = NativeSupport.exceptionOccurred();
            v112 = env;
            if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
                // goto LABEL_1160;
            }
            // goto LABEL_1069;
            // label LABEL_1159:
            NativeSupport.raw(a1);
            // goto LABEL_1160;
        }
        // label LABEL_343:
        if (((int)v1242) == 0) {
            return;
            v653 = Long.valueOf(v76);
            v76[0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_1108;
            }
            // goto LABEL_107;
        }
        // label LABEL_344:
        if (((int)(NativeSupport.raw(44229, v1241))) == 0) {
            v689 = Object.lookup();
            return;
            v691 = new Class[3];
            v691[0] = MethodHandles.Lookup.class;
            v691[1] = String.class;
            v691[2] = MethodType.class;
            v698 = MethodType.methodType();
            v1245 = v689.findStatic();
            return;
            v704 = new Class[2];
            v710 = GetStaticObjectField(Long.class);
            v704[0] = v710;
            v704[1] = Long.TYPE;
            v713 = MethodType.methodType();
            v715 = new Object[3];
            v715[0] = v689;
            v715[1] = "P";
            v715[2] = v713;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v721 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44229, v721);
        }
        v358 = new Object[2];
        v363 = Long.valueOf();
        v358[0] = v363;
        v364 = Long.valueOf();
        v358[1] = v364;
        v368 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44230, v1241))) == 0) {
            v1245 = Object.lookup();
            return;
            v902 = new Class[3];
            v905 = env;
            NativeSupport.raw(a1, v902, 0, MethodHandles.Lookup.class);
            v902[1] = String.class;
            v902[2] = MethodType.class;
            v910 = MethodType.methodType();
            return;
            v1248 = v1245.findStatic();
            return;
            v913 = new Class[2];
            v913[0] = Long.TYPE;
            v918 = env;
            NativeSupport.raw(a1, v913, 1, Long.TYPE);
            v920 = MethodType.methodType();
            v922 = new Object[3];
            v922[0] = v1245;
            v922[1] = "P";
            v922[2] = v920;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v926 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44230, v926);
        }
        v371 = new Object[2];
        v376 = Long.valueOf();
        v371[0] = v376;
        v377 = Long.valueOf();
        v371[1] = v377;
        v381 = InternalUtil.invokeSpread();
        if (v368 == 0) {
            // goto LABEL_1108;
        }
        if (((int)(NativeSupport.raw(44231, v1241))) == 0) {
            v1064 = Object.lookup();
            return;
            v1066 = new Class[3];
            v1069 = env;
            NativeSupport.raw(a1, v1066, 0, MethodHandles.Lookup.class);
            v1066[1] = String.class;
            v1066[2] = MethodType.class;
            v1074 = MethodType.methodType();
            v1244 = v1064.findStatic();
            v1080 = new Class[4];
            v1080[0] = Object.class;
            v1080[1] = Object.class;
            v1080[2] = Long.TYPE;
            v1080[3] = Long.TYPE;
            v1090 = MethodType.methodType();
            v1092 = new Object[3];
            v1092[0] = v1064;
            v1092[1] = "\u00fc";
            v1092[2] = v1090;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v1096 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44231, v1096);
        }
        v384 = new Object[4];
        v384[0] = v381;
        v384[1] = v368.y();
        v389 = Long.valueOf();
        v384[2] = v389;
        v390 = Long.valueOf();
        v384[3] = v390;
        v394 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44232, v1241))) == 0) {
            v398 = Object.lookup();
            return;
            v400 = new Class[3];
            v400[0] = MethodHandles.Lookup.class;
            v400[1] = String.class;
            v400[2] = MethodType.class;
            v406 = MethodType.methodType();
            return;
            v1245 = v398.findStatic();
            return;
            v412 = new Class[4];
            v412[0] = Object.class;
            v412[1] = Double.TYPE;
            v412[2] = Long.TYPE;
            v412[3] = Long.TYPE;
            v425 = MethodType.methodType();
            v427 = new Object[3];
            v427[0] = v398;
            v427[1] = "\u00fc";
            v427[2] = v425;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v433 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44232, v433);
        }
        v435 = new Object[4];
        v435[0] = v394;
        v439 = Double.valueOf();
        v435[1] = v439;
        v444 = Long.valueOf();
        v435[2] = v444;
        v445 = Long.valueOf();
        v435[3] = v445;
        v449 = InternalUtil.invokeSpread();
        if (v449 == 0) {
            // goto LABEL_1108;
        }
        v1242 = v449.A(self.G);
        if (((int)(NativeSupport.raw(44233, v1241))) == 0) {
            v454 = Object.lookup();
            return;
            v456 = new Class[3];
            v456[0] = MethodHandles.Lookup.class;
            v456[1] = String.class;
            v456[2] = MethodType.class;
            v462 = MethodType.methodType();
            return;
            v1245 = v454.findStatic();
            return;
            v468 = new Class[3];
            v468[0] = Object.class;
            v468[1] = Long.TYPE;
            v468[2] = Long.TYPE;
            v477 = MethodType.methodType();
            v479 = new Object[3];
            v479[0] = v454;
            v479[1] = "\u00fc";
            v479[2] = v477;
            v1241 = InternalUtil.invokeMethodHandle();
            v1241 = InternalUtil.spreadOf();
            v485 = NewGlobalRef(v1241);
            v1241 = sub_46EF4360ED20(a1, 44233, v485);
        }
        v487 = new Object[3];
        v487[0] = v1242;
        v492 = Long.valueOf();
        v487[1] = v492;
        v493 = Long.valueOf();
        v487[2] = v493;
        v497 = InternalUtil.invokeSpread();
        if ((Pl.class == 0) || (v497 != 0)) {
            if (((int)(NativeSupport.raw(44235, v1241))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_1115;
                }
                if (lookup == 0) {
                    // goto LABEL_1115;
                }
                v499 = Object.lookup();
                // goto LABEL_1115;
                v501 = env;
                if (Class.class == 0) {
                    // goto LABEL_1063;
                }
                v502 = NativeSupport.raw(a1, 3, Class.class, 0);
                v501 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1063;
                }
                NativeSupport.raw(a1, v502, 0, MethodHandles.Lookup.class);
                v501 = env;
                if (String.class == 0) {
                    // goto LABEL_1063;
                }
                NativeSupport.raw(a1, v502, 1, String.class);
                v501 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_1063;
                }
                NativeSupport.raw(a1, v502, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_1115;
                }
                v508 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                // goto LABEL_1115;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1115;
                }
                v510 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_1064;
                }
                v1214 = NativeSupport.raw(a1, aBxes);
                v1246 = v499.findStatic();
                // goto LABEL_1115;
                v501 = env;
                if (Class.class == 0) {
                    // goto LABEL_1063;
                }
                v515 = NativeSupport.raw(a1, 3, Class.class, 0, v1214, v508, MethodHandles.Lookup.class);
                v501 = env;
                if (Object.class == 0) {
                    // goto LABEL_1063;
                }
                NativeSupport.raw(a1, v515, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_1115;
                }
                v520 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_1116;
                }
                v522 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v515[1] = v522;
                v515[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_1115;
                }
                v525 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                v501 = env;
                if (Object.class == 0) {
                    // goto LABEL_1063;
                }
                v527 = NativeSupport.raw(a1, 3, Object.class, 0, v515);
                v527[0] = v499;
                v527[1] = "\u00fc";
                v527[2] = v525;
                if (InternalUtil.class == 0) {
                    // goto LABEL_1115;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_1115;
                }
                v1241 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_1115;
                }
                v1241 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                v533 = NewGlobalRef(v1241);
                v1241 = sub_46EF4360ED20(a1, 44235, v533);
            }
            v501 = env;
            if (Object.class == 0) {
                // goto LABEL_1063;
            }
            v535 = NativeSupport.raw(a1, 3, Object.class, 0, v487);
            v535[0] = v497;
            if (Long.class == 0) {
                // goto LABEL_1115;
            }
            if (Long.class == 0) {
                // goto LABEL_1115;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_1115;
            }
            v541 = Long.valueOf();
            v535[1] = v541;
            if (NativeSupport.hasException()) {
                // goto LABEL_1115;
            }
            v542 = Long.valueOf();
            v535[2] = v542;
            if (NativeSupport.hasException()) {
                // goto LABEL_1115;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1115;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_1115;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_1115;
            }
            v546 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_1115;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_1115;
            }
            if (self == 0) {
                v520 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_1116;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
            }
            if (hM.class == 0) {
                // goto LABEL_1115;
            }
            if (self.z == 0) {
                // goto LABEL_1115;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_1115;
            }
            if (v546 == self.z) {
                if (((int)(NativeSupport.raw(44236, v1241))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_1115;
                    }
                    if (lookup == 0) {
                        // goto LABEL_1115;
                    }
                    v1246 = Object.lookup();
                    // goto LABEL_1115;
                    v501 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1063;
                    }
                    v551 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v501 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1063;
                    }
                    NativeSupport.raw(a1, v551, 0, MethodHandles.Lookup.class);
                    v501 = env;
                    if (String.class == 0) {
                        // goto LABEL_1063;
                    }
                    NativeSupport.raw(a1, v551, 1, String.class);
                    v501 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_1063;
                    }
                    NativeSupport.raw(a1, v551, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_1115;
                    }
                    v557 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1115;
                    }
                    // goto LABEL_1115;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1115;
                    }
                    v510 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_1064;
                    }
                    v1215 = NativeSupport.raw(a1, aBxes);
                    v1246 = v1246.findStatic();
                    // goto LABEL_1115;
                    v501 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1063;
                    }
                    v562 = NativeSupport.raw(a1, 2, Class.class, 0, v1215, v557, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        // goto LABEL_1115;
                    }
                    v520 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_1116;
                    }
                    v567 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v562[0] = v567;
                    v562[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_1115;
                    }
                    v570 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1115;
                    }
                    v501 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1063;
                    }
                    v572 = NativeSupport.raw(a1, 3, Object.class, 0, v562);
                    v572[0] = v1246;
                    v572[1] = "P";
                    v572[2] = v570;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1115;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_1115;
                    }
                    v1241 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1115;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_1115;
                    }
                    v1241 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1115;
                    }
                    v578 = NewGlobalRef(v1241);
                    v1241 = sub_46EF4360ED20(a1, 44236, v578);
                }
                v501 = env;
                if (Object.class == 0) {
                    // goto LABEL_1063;
                }
                v580 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_1115;
                }
                if (Long.class == 0) {
                    // goto LABEL_1115;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_1115;
                }
                v586 = Long.valueOf();
                v580[0] = v586;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                v587 = Long.valueOf();
                v580[1] = v587;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_1115;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_1115;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_1115;
                }
                v591 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                if (((int)(NativeSupport.raw(44237, v1241))) != 0) {
                    // goto LABEL_592;
                }
                if (Object.class == 0) {
                    // goto LABEL_1115;
                }
                if (lookup == 0) {
                    // goto LABEL_1115;
                }
                v593 = Object.lookup();
                // goto LABEL_1115;
                v501 = env;
                if (Class.class == 0) {
                    // goto LABEL_1063;
                }
                v595 = NativeSupport.raw(a1, 3, Class.class, 0);
                v501 = env;
                // label LABEL_1063:
                v1106 = NativeSupport.raw(a1);
                // label LABEL_1117:
                v112 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1159;
                }
                if ((NativeSupport.raw(a1, v1106, Pl.class)) == 0) {
                    // goto LABEL_1160;
                }
                if (((int)(NativeSupport.raw(44238, v1241))) == 0) {
                    v1157 = Object.lookup();
                    return;
                    v1159 = new Class[3];
                    v1159[0] = MethodHandles.Lookup.class;
                    v1159[1] = String.class;
                    v1159[2] = MethodType.class;
                    v1166 = MethodType.methodType();
                    return;
                    v1157.findStatic();
                    return;
                    v1171 = new Class[3];
                    v1171[0] = Object.class;
                    v1171[1] = Long.TYPE;
                    v1171[2] = Long.TYPE;
                    v1180 = MethodType.methodType();
                    v1182 = new Object[3];
                    v1182[0] = v1157;
                    v1182[1] = "P";
                    v1182[2] = v1180;
                    v1241 = InternalUtil.invokeMethodHandle();
                    v1241 = InternalUtil.spreadOf();
                    v1188 = NewGlobalRef(v1241);
                    v1241 = sub_46EF4360ED20(a1, 44238, v1188);
                }
                v1190 = new Object[3];
                v1190[0] = v1106;
                v1195 = Long.valueOf();
                v1190[1] = v1195;
                v1196 = Long.valueOf();
                v1190[2] = v1196;
                v1200 = InternalUtil.invokeSpread();
                if (v1200 != 0) {
                    // goto LABEL_1158;
                }
                // label LABEL_1161:
                // goto LABEL_1162;
                NativeSupport.raw(a1, v595, 2, v598);
                if (methodType == 0) {
                    // goto LABEL_1115;
                }
                v601 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                // goto LABEL_1115;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1115;
                }
                v510 = env;
                v1218 = NativeSupport.raw(a1, aBxes);
                v1246 = v593.findStatic();
                // goto LABEL_1115;
                v501 = env;
                if (Class.class == 0) {
                    // goto LABEL_1063;
                }
                v607 = NativeSupport.raw(a1, 3, Class.class, 0, v1218, v601, MethodHandles.Lookup.class);
                v501 = env;
                if (Object.class == 0) {
                    // goto LABEL_1063;
                }
                NativeSupport.raw(a1, v607, 0, Object.class);
                v520 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_1116;
                }
                v613 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v607[1] = v613;
                v607[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_1115;
                }
                v616 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                v501 = env;
                v618 = NativeSupport.raw(a1, 3, Object.class, 0, v607);
                v618[0] = v593;
                v618[1] = "\u00fc";
                v618[2] = v616;
                if (InternalUtil.class == 0) {
                    // goto LABEL_1115;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_1115;
                }
                v1241 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_1115;
                }
                v1241 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                v624 = NewGlobalRef(v1241);
                v1241 = sub_46EF4360ED20(a1, 44237, v624);
                // label LABEL_592:
                v501 = env;
                v626 = NativeSupport.raw(a1, 3, Object.class, 0, v580);
                v626[0] = 0x67090D6A77F994C9;
                if (Long.class == 0) {
                    // goto LABEL_1115;
                }
                if (Long.class == 0) {
                    // goto LABEL_1115;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_1115;
                }
                v632 = Long.valueOf();
                v626[1] = v632;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                v633 = Long.valueOf();
                v626[2] = v633;
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_1115;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_1115;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_1115;
                }
                v637 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_1115;
                }
                if (L1.class == 0) {
                    // goto LABEL_1115;
                }
                if (self.P == 0) {
                    // goto LABEL_1115;
                }
                if (v1200 != 0) {
                    v1242 = v1200.P(v637, 0);
                    // goto LABEL_607;
                    // goto LABEL_1115;
                }
                v520 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_1115;
                // label LABEL_1116:
                v1106 = NativeSupport.raw(a1);
                // goto LABEL_1117;
                // goto LABEL_1063;
                // goto LABEL_1063;
                // label LABEL_1115:
                v1106 = NativeSupport.exceptionOccurred();
                // goto LABEL_1117;
                // label LABEL_1064:
                v1106 = NativeSupport.raw(a1);
                // goto LABEL_1117;
            }
        }
        // label LABEL_607:
        return;
        v643 = Long.valueOf(v76);
        v76[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_1161;
        }
        // label LABEL_107:
        self.E(v76);
    }

    // native EA: 0x46ef3a5702d0  ((La/YW;)V)
    // lift confidence: low
    public void X(YW arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            byte v55;
            long v62;
            long v68;
            long v70;
            long v77;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v104;
            long v105;
            long v106;
            long v108;
            long v109;
            long v111;
            long v113;
            long v118;
            long v119;
            long v123;
            long v125;
            long v127;
            long v134;
            long v139;
            long v148;
            long v150;
            long v156;
            long v160;
            long v161;
            long v168;
            long v170;
            long v176;
            long v178;
            long v184;
            long v188;
            long v190;
            long v196;
            long v199;
            long v200;
            long v206;
            long v207;
            long v209;
            long v211;
            long v214;
            long v215;
            long v218;
            long v219;
            long v221;
            long v222;
            long v225;
            long v227;
            long v234;
            long v239;
            long v248;
            long v250;
            long v258;
            long v260;
            long v267;
            long v272;
            long v281;
            long v283;
            long v290;
            long v291;
            long v298;
            long v300;
            long v306;
            long v308;
            long v314;
            long v318;
            long v320;
            long v326;
            long v328;
            long v329;
            long v336;
            long v338;
            long v344;
            long v346;
            long v352;
            long v356;
            long v358;
            long v364;
            long v367;
            long v368;
            long v371;
            long v372;
            long v378;
            long v379;
            long v383;
            long v385;
            long v388;
            long v390;
            long v397;
            long v402;
            long v411;
            long v413;
            long v420;
            byte v422;
            long v425;
            long v426;
            long v432;
            long v433;
            long v437;
            long v440;
            long v443;
            long v445;
            long v446;
            long v452;
            long v454;
            long v460;
            long v465;
            long v468;
            long v471;
            long v477;
            long v479;
            long v485;
            long v486;
            long v490;
            long v492;
            long v499;
            long v501;
            long v507;
            long v508;
            long v513;
            long v515;
            long v518;
            long v520;
            long v526;
            long v527;
            long v529;
            long v531;
            long v537;
            long v538;
            long v541;
            long v546;
            long v547;
            long v551;
            long v553;
            long v555;
            long v562;
            long v567;
            long v576;
            long v578;
            long v584;
            long v586;
            long v592;
            long v594;
            long v600;
            long v602;
            long v608;
            long v611;
            long v613;
            long v619;
            long v620;
            long v624;
            long v627;
            long v633;
            long v634;
            long v638;
            long v640;
            long v641;
            long v643;
            long v650;
            long v657;
            long v658;
            long v663;
            long v665;
            long v668;
            long v670;
            long v676;
            long v679;
            long v684;
            long v685;
            long v689;
            long v691;
            long v693;
            long v700;
            long v705;
            long v714;
            long v716;
            long v722;
            long v725;
            long v728;
            long v737;
            long v739;
            long v742;
            long v752;
            long v753;
            long v756;
            long v757;

        v9 = hM.b ^ 0x43557CDB148B;
        if (((int)(NativeSupport.raw(44164, v752))) == 0) {
            v68 = Object.lookup();
            return;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v68.findStatic();
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v68;
            v96[1] = "P";
            v96[2] = v94;
            v752 = InternalUtil.invokeMethodHandle();
            v752 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v752);
            v752 = sub_46EF4360ED20(a1, 44164, v102);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v753 = v21.intValue();
        v757 = v753;
        if (((int)(NativeSupport.raw(44165, v752))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_111;
        }
        if (lookup == 0) {
            // goto LABEL_111;
        }
        v104 = Object.lookup();
        // goto LABEL_111;
        v160 = env;
        if (Class.class == 0) {
            // goto LABEL_186;
        }
        v161 = NativeSupport.raw(a1, 3, Class.class, 0);
        v160 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_186;
        }
        NativeSupport.raw(a1, v161, 0, MethodHandles.Lookup.class);
        v160 = env;
        if (String.class == 0) {
            // goto LABEL_186;
        }
        NativeSupport.raw(a1, v161, 1, String.class);
        v160 = env;
        if (MethodType.class == 0) {
            // goto LABEL_186;
        }
        NativeSupport.raw(a1, v161, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_111;
        }
        v168 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        // goto LABEL_111;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_111;
        }
        v170 = env;
        if (self.findStatic == 0) {
            v105 = NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        NativeSupport.raw(a1, aBxes);
        v104.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (Boolean.class == 0) {
            // goto LABEL_111;
        }
        v176 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_206;
        }
        v756 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v160 = env;
        if (Class.class == 0) {
            // goto LABEL_186;
        }
        v178 = NativeSupport.raw(a1, 3, Class.class, 0);
        v160 = env;
        if (Object.class == 0) {
            // goto LABEL_186;
        }
        NativeSupport.raw(a1, v178, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_111;
        }
        v176 = env;
        if (Long.TYPE == 0) {
            // label LABEL_206:
            v105 = NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        v184 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v178[1] = v184;
        v178[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_111;
        }
        v188 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v160 = env;
        if (Object.class == 0) {
            // label LABEL_186:
            v105 = NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        v190 = NativeSupport.raw(a1, 3, Object.class, 0, v178, v168);
        v190[0] = v104;
        v190[1] = "\u00fc";
        v190[2] = v188;
        if (InternalUtil.class == 0) {
            // goto LABEL_111;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_111;
        }
        v752 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_111;
        }
        v752 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v196 = NewGlobalRef(v752);
        v752 = sub_46EF4360ED20(a1, 44165, v196);
        // label LABEL_18:
        v24 = env;
        if (Object.class == 0) {
            v109 = NativeSupport.raw(a1);
            // goto LABEL_117;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = self;
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_115;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_115;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_115;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_115;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_111:
            v105 = NativeSupport.exceptionOccurred();
            // label LABEL_112:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_658;
            }
            if ((NativeSupport.raw(a1, v105, Pl.class)) == 0) {
                // goto LABEL_413;
            }
            // goto LABEL_119;
        }
        // label LABEL_115:
        v109 = NativeSupport.exceptionOccurred();
        // label LABEL_117:
        v111 = env;
        if (Pl.class == 0) {
            // goto LABEL_412;
        }
        if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
            // goto LABEL_413;
        }
        // label LABEL_119:
        if (((int)(NativeSupport.raw(44167, v752))) != 0) {
            // label LABEL_120:
            v113 = new Object[3];
            v113[0] = v109;
            v118 = Long.valueOf();
            v113[1] = v118;
            v119 = Long.valueOf();
            v113[2] = v119;
            v123 = InternalUtil.invokeSpread();
            if (v123 == 0) {
                // goto LABEL_189;
            }
            // goto LABEL_130;
        }
        v125 = Object.lookup();
        return;
        v127 = new Class[3];
        v127[0] = MethodHandles.Lookup.class;
        v127[1] = String.class;
        v127[2] = MethodType.class;
        v134 = MethodType.methodType();
        return;
        v125.findStatic();
        return;
        v139 = new Class[3];
        v139[0] = Object.class;
        v139[1] = Long.TYPE;
        v139[2] = Long.TYPE;
        v148 = MethodType.methodType();
        v150 = new Object[3];
        v150[0] = v125;
        v150[1] = "P";
        v150[2] = v148;
        v752 = InternalUtil.invokeMethodHandle();
        v752 = InternalUtil.spreadOf();
        v156 = NewGlobalRef(v752);
        // label LABEL_159:
        v752 = sub_46EF4360ED20(a1, 44167, v156);
        // goto LABEL_120;
        v753 = (int)(v36.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (((int)v757) == 0) {
            if (((int)v753) == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(44169, v752))) != 0) {
                // goto LABEL_192;
            }
            if (Object.class == 0) {
                // goto LABEL_217;
            }
            if (lookup == 0) {
                // goto LABEL_217;
            }
            v218 = Object.lookup();
            // goto LABEL_217;
            v328 = env;
            v329 = NativeSupport.raw(a1, 3, Class.class, 0);
            v328 = env;
            NativeSupport.raw(a1, v329, 0, MethodHandles.Lookup.class);
            v328 = env;
            NativeSupport.raw(a1, v329, 1, String.class);
            v328 = env;
            NativeSupport.raw(a1, v329, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_217;
            }
            v336 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            // goto LABEL_217;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_217;
            }
            v338 = env;
            if (self.findStatic == 0) {
                v219 = NativeSupport.raw(a1);
                // goto LABEL_218;
            }
            NativeSupport.raw(a1, aBxes);
            v218.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            if (Boolean.class == 0) {
                // goto LABEL_217;
            }
            v344 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_350;
            }
            v756 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v328 = env;
            if (Class.class == 0) {
                // goto LABEL_340;
            }
            v346 = NativeSupport.raw(a1, 3, Class.class, 0);
            v328 = env;
            if (Object.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v346, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_217;
            }
            v344 = env;
            if (Long.TYPE == 0) {
                // label LABEL_350:
                v219 = NativeSupport.raw(a1);
                // goto LABEL_218;
            }
            v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v346[1] = v352;
            v346[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_217;
            }
            v356 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            v328 = env;
            v358 = NativeSupport.raw(a1, 3, Object.class, 0, v346, v336);
            v358[0] = v218;
            v358[1] = "\u00fc";
            v358[2] = v356;
            if (InternalUtil.class == 0) {
                // goto LABEL_217;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_217;
            }
            v752 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_217;
            }
            v752 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            v364 = NewGlobalRef(v752);
            v752 = sub_46EF4360ED20(a1, 44169, v364);
            // label LABEL_192:
            v199 = env;
            if (Object.class == 0) {
                v222 = NativeSupport.raw(a1);
                // goto LABEL_256;
            }
            v200 = NativeSupport.raw(a1, 3, Object.class, 0);
            v200[0] = arg0;
            if (Long.class == 0) {
                // goto LABEL_222;
            }
            if (Long.class == 0) {
                // goto LABEL_222;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_222;
            }
            v206 = Long.valueOf();
            v200[1] = v206;
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            v207 = Long.valueOf();
            v200[2] = v207;
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            // label LABEL_222:
            v222 = NativeSupport.exceptionOccurred();
            // label LABEL_256:
            v111 = env;
            if (Pl.class == 0) {
                // goto LABEL_412;
            }
            if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
                // goto LABEL_413;
            }
            // label LABEL_258:
            if (((int)(NativeSupport.raw(44175, v752))) != 0) {
                // goto LABEL_120;
            }
            v258 = Object.lookup();
            return;
            v260 = new Class[3];
            v260[0] = MethodHandles.Lookup.class;
            v260[1] = String.class;
            v260[2] = MethodType.class;
            v267 = MethodType.methodType();
            return;
            v258.findStatic();
            return;
            v272 = new Class[3];
            v272[0] = Object.class;
            v272[1] = Long.TYPE;
            v272[2] = Long.TYPE;
            v281 = MethodType.methodType();
            v283 = new Object[3];
            v283[0] = v258;
            v283[1] = "P";
            v283[2] = v281;
            v752 = InternalUtil.invokeMethodHandle();
            v752 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v752);
            // goto LABEL_159;
            v211 = v209.method();
            v753 = (int)(v211.booleanValue());
            // goto LABEL_32;
            // goto LABEL_217;
            // goto LABEL_222;
            // label LABEL_217:
            v219 = NativeSupport.exceptionOccurred();
            // label LABEL_218:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_658;
            }
            if ((NativeSupport.raw(a1, v219, Pl.class)) == 0) {
                // goto LABEL_413;
            }
            // goto LABEL_258;
            // label LABEL_340:
            v219 = NativeSupport.raw(a1);
            // goto LABEL_218;
        }
        // label LABEL_32:
        if (((int)v753) != 0) {
            return;
        }
        if (((int)(NativeSupport.raw(44180, v752))) != 0) {
            // goto LABEL_34;
        }
        if (Object.class == 0) {
            // goto LABEL_210;
        }
        if (lookup == 0) {
            // goto LABEL_210;
        }
        v214 = Object.lookup();
        // goto LABEL_210;
        v290 = env;
        if (Class.class == 0) {
            // goto LABEL_339;
        }
        v291 = NativeSupport.raw(a1, 3, Class.class, 0);
        v290 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, v291, 0, MethodHandles.Lookup.class);
        v290 = env;
        if (String.class == 0) {
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, v291, 1, String.class);
        v290 = env;
        if (MethodType.class == 0) {
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, v291, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_210;
        }
        v298 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        // goto LABEL_210;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_210;
        }
        v300 = env;
        if (self.findStatic == 0) {
            v215 = NativeSupport.raw(a1);
            // goto LABEL_211;
        }
        NativeSupport.raw(a1, aBxes);
        v214.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (Boolean.class == 0) {
            // goto LABEL_210;
        }
        v306 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_349;
        }
        v756 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v290 = env;
        if (Class.class == 0) {
            // goto LABEL_339;
        }
        v308 = NativeSupport.raw(a1, 3, Class.class, 0);
        v290 = env;
        if (Object.class == 0) {
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, v308, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_210;
        }
        v306 = env;
        if (Long.TYPE == 0) {
            // label LABEL_349:
            v215 = NativeSupport.raw(a1);
            // goto LABEL_211;
        }
        v314 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v308[1] = v314;
        v308[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_210;
        }
        v318 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        v290 = env;
        if (Object.class == 0) {
            // label LABEL_339:
            v215 = NativeSupport.raw(a1);
            // goto LABEL_211;
        }
        v320 = NativeSupport.raw(a1, 3, Object.class, 0, v308, v298);
        v320[0] = v214;
        v320[1] = "\u00fc";
        v320[2] = v318;
        if (InternalUtil.class == 0) {
            // goto LABEL_210;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_210;
        }
        v752 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_210;
        }
        v752 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        v326 = NewGlobalRef(v752);
        v752 = sub_46EF4360ED20(a1, 44180, v326);
        // label LABEL_34:
        v39 = env;
        if (Object.class == 0) {
            v221 = NativeSupport.raw(a1);
            // goto LABEL_224;
        }
        v40 = NativeSupport.raw(a1, 3, Object.class, 0);
        v40[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_221;
        }
        if (Long.class == 0) {
            // goto LABEL_221;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_221;
        }
        v46 = Long.valueOf();
        v40[1] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        v47 = Long.valueOf();
        v40[2] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_221;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_221;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_221;
        }
        v51 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_210:
            v215 = NativeSupport.exceptionOccurred();
            // label LABEL_211:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_658;
            }
            if ((NativeSupport.raw(a1, v215, Pl.class)) == 0) {
                // goto LABEL_413;
            }
            // goto LABEL_226;
        }
        // label LABEL_221:
        v221 = NativeSupport.exceptionOccurred();
        // label LABEL_224:
        v111 = env;
        if (Pl.class == 0) {
            // goto LABEL_412;
        }
        if ((NativeSupport.raw(a1, v221, Pl.class)) == 0) {
            // goto LABEL_413;
        }
        // label LABEL_226:
        if (((int)(NativeSupport.raw(44181, v752))) != 0) {
            // goto LABEL_120;
        }
        v225 = Object.lookup();
        return;
        v227 = new Class[3];
        v227[0] = MethodHandles.Lookup.class;
        v227[1] = String.class;
        v227[2] = MethodType.class;
        v234 = MethodType.methodType();
        return;
        v225.findStatic();
        return;
        v239 = new Class[3];
        v239[0] = Object.class;
        v239[1] = Long.TYPE;
        v239[2] = Long.TYPE;
        v248 = MethodType.methodType();
        v250 = new Object[3];
        v250[0] = v225;
        v250[1] = "P";
        v250[2] = v248;
        v752 = InternalUtil.invokeMethodHandle();
        v752 = InternalUtil.spreadOf();
        v156 = NewGlobalRef(v752);
        // goto LABEL_159;
        v753 = (int)(v51.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (((int)v757) != 0) {
            // goto LABEL_48;
        }
        if (((int)v753) == 0) {
            return;
        }
        // goto LABEL_345;
        v385 = env;
        if (NullPointerException.class == 0) {
            v106 = NativeSupport.raw(a1);
            v111 = env;
            if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
                // goto LABEL_413;
            }
            // label LABEL_374:
            if (((int)(NativeSupport.raw(44182, v752))) != 0) {
                // goto LABEL_120;
            }
            v388 = Object.lookup();
            return;
            v390 = new Class[3];
            v390[0] = MethodHandles.Lookup.class;
            v390[1] = String.class;
            v390[2] = MethodType.class;
            v397 = MethodType.methodType();
            return;
            v388.findStatic();
            return;
            v402 = new Class[3];
            v402[0] = Object.class;
            v402[1] = Long.TYPE;
            v402[2] = Long.TYPE;
            v411 = MethodType.methodType();
            v413 = new Object[3];
            v413[0] = v388;
            v413[1] = "P";
            v413[2] = v411;
            v752 = InternalUtil.invokeMethodHandle();
            v752 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v752);
            // goto LABEL_159;
            // label LABEL_412:
            NativeSupport.raw(a1);
            // goto LABEL_413;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_372:
            v106 = NativeSupport.exceptionOccurred();
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_658;
            }
            if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
                // goto LABEL_413;
            }
            // goto LABEL_374;
        }
        // label LABEL_345:
        if (hM.class == 0) {
            // goto LABEL_372;
        }
        if (self.M == 0) {
            // goto LABEL_372;
        }
        v753 = v106.M;
        if (NativeSupport.hasException()) {
            // goto LABEL_372;
        }
        // label LABEL_48:
        if (((int)v753) == 0) {
            return;
        }
        if (self == 0) {
            v367 = env;
            if (NullPointerException.class == 0) {
                v368 = NativeSupport.raw(a1);
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_353;
            }
        }
        // label LABEL_353:
        v368 = NativeSupport.exceptionOccurred();
        // label LABEL_354:
        v108 = env;
        if (Pl.class == 0) {
            // goto LABEL_658;
        }
        if ((NativeSupport.raw(a1, v368, Pl.class)) == 0) {
            // goto LABEL_413;
        }
        // goto LABEL_356;
        if (((int)v757) != 0) {
            // goto LABEL_54;
        }
        if (((int)(NativeSupport.raw(44183, v752))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_582;
            }
            if (lookup == 0) {
                // goto LABEL_582;
            }
            v529 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_503;
            }
            // goto LABEL_582;
            v425 = env;
            if (Class.class == 0) {
                // goto LABEL_583;
            }
            v586 = NativeSupport.raw(a1, 3, Class.class, 0);
            v425 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_583;
            }
            NativeSupport.raw(a1, v586, 0, MethodHandles.Lookup.class);
            v425 = env;
            if (String.class == 0) {
                // goto LABEL_583;
            }
            NativeSupport.raw(a1, v586, 1, String.class);
            v425 = env;
            if (MethodType.class == 0) {
                // goto LABEL_583;
            }
            NativeSupport.raw(a1, v586, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // label LABEL_582:
                v620 = NativeSupport.exceptionOccurred();
                // goto LABEL_584;
            }
            v592 = MethodType.methodType();
            // goto LABEL_582;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_582;
            }
            v594 = env;
            if (self.findStatic == 0) {
                v620 = NativeSupport.raw(a1);
                // goto LABEL_584;
            }
            NativeSupport.raw(a1, aBxes);
            v757 = v529.findStatic();
            if (Boolean.class == 0) {
                // goto LABEL_582;
            }
            v600 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v425 = env;
            if (Class.class == 0) {
                // goto LABEL_583;
            }
            v602 = NativeSupport.raw(a1, 3, Class.class, 0);
            v425 = env;
            if (Object.class == 0) {
                // goto LABEL_583;
            }
            NativeSupport.raw(a1, v602, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_582;
            }
            v600 = env;
            v608 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v602[1] = v608;
            v602[2] = Long.TYPE;
            v611 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_503;
            }
            v425 = env;
            if (Object.class == 0) {
                // goto LABEL_583;
            }
            v613 = NativeSupport.raw(a1, 3, Object.class, 0, v602, v592);
            v613[0] = v529;
            v613[1] = "\u00fc";
            v613[2] = v611;
            if (InternalUtil.class == 0) {
                // goto LABEL_582;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_582;
            }
            v752 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_503;
            }
            v752 = InternalUtil.spreadOf();
            v619 = NewGlobalRef(v752);
            v752 = sub_46EF4360ED20(a1, 44183, v619);
            // goto LABEL_415;
            // goto LABEL_503;
            // goto LABEL_582;
            v620 = NativeSupport.raw(a1);
            // label LABEL_584:
            v531 = env;
            if ((NativeSupport.raw(a1, v620, Pl.class)) == 0) {
                v422 = v620 instanceof Pl;
                // label LABEL_587:
                if (v422 == 0) {
                    // goto LABEL_413;
                }
                // label LABEL_597:
                // goto LABEL_598;
            }
            // goto LABEL_356;
            // label LABEL_589:
            NativeSupport.raw(a1);
            // label LABEL_590:
            // goto LABEL_413;
            // label LABEL_503:
            v106 = NativeSupport.exceptionOccurred();
            v531 = env;
            if (Pl.class == 0) {
                // goto LABEL_589;
            }
            if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
                if ((v106 instanceof Pl) == 0) {
                    // goto LABEL_413;
                }
                // goto LABEL_597;
            }
            // label LABEL_356:
            if (((int)(NativeSupport.raw(44184, v752))) != 0) {
                // goto LABEL_357;
            }
            if (Object.class == 0) {
                // goto LABEL_594;
            }
            if (lookup == 0) {
                // goto LABEL_594;
            }
            v420 = Object.lookup();
            if (NativeSupport.hasException()) {
                // label LABEL_406:
                v106 = NativeSupport.exceptionOccurred();
                v108 = env;
                if (Pl.class == 0) {
                    // goto LABEL_658;
                }
                v422 = NativeSupport.raw(a1, v106, Pl.class);
                // goto LABEL_587;
            }
            // goto LABEL_594;
            v371 = env;
            if (Class.class == 0) {
                // goto LABEL_499;
            }
            v492 = NativeSupport.raw(a1, 3, Class.class, 0);
            v371 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v492, 0, MethodHandles.Lookup.class);
            v371 = env;
            if (String.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v492, 1, String.class);
            v371 = env;
            if (MethodType.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v492, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // label LABEL_594:
                v527 = NativeSupport.exceptionOccurred();
                // goto LABEL_595;
            }
            v499 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            // goto LABEL_594;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_594;
            }
            v501 = env;
            if (self.findStatic == 0) {
                v527 = NativeSupport.raw(a1);
                // goto LABEL_595;
            }
            v739 = NativeSupport.raw(a1, aBxes);
            v420.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_594;
            }
            if (Pl.class == 0) {
                // label LABEL_701:
                v106 = NativeSupport.exceptionOccurred();
                // goto LABEL_590;
            }
            v507 = env;
            v508 = NativeSupport.raw(a1, 3, Class.class, 0, v739, v499, MethodHandles.Lookup.class);
            v507 = env;
            NativeSupport.raw(a1, v508, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_498;
            }
            v513 = env;
            if (Long.TYPE == 0) {
                v526 = NativeSupport.raw(a1);
                // goto LABEL_692;
            }
            v515 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v508[1] = v515;
            v508[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_498;
            }
            v518 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            v507 = env;
            v520 = NativeSupport.raw(a1, 3, Object.class, 0, v508);
            v520[0] = v420;
            v520[1] = "P";
            v520[2] = v518;
            v752 = InternalUtil.invokeMethodHandle();
            v752 = InternalUtil.spreadOf();
            v725 = NewGlobalRef(v752);
            v752 = sub_46EF4360ED20(a1, 44184, v725);
            // label LABEL_357:
            v371 = env;
            v372 = NativeSupport.raw(a1, 3, Object.class, 0);
            v372[0] = v106;
            v378 = Long.valueOf();
            v372[1] = v378;
            v379 = Long.valueOf();
            v372[2] = v379;
            v383 = InternalUtil.invokeSpread();
            if (v383 != 0) {
                Throw();
            } else {
                v624 = env;
                if (NullPointerException.class == 0) {
                    v527 = NativeSupport.raw(a1);
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_594;
            // label LABEL_499:
            v527 = NativeSupport.raw(a1);
            // label LABEL_595:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_658;
            }
            if ((NativeSupport.raw(a1, v527, Pl.class)) == 0) {
                // goto LABEL_413;
            }
            // goto LABEL_597;
            // label LABEL_498:
            v526 = NativeSupport.exceptionOccurred();
            // label LABEL_692:
            if ((v526 instanceof Pl) == 0) {
                // goto LABEL_708;
            }
            // label LABEL_598:
            if (((int)(NativeSupport.raw(44185, v752))) != 0) {
                // label LABEL_599:
                v445 = env;
                if (Object.class == 0) {
                    // goto LABEL_641;
                }
                v627 = NativeSupport.raw(a1, 3, Object.class, 0);
                v627[0] = v526;
                if (Long.class == 0) {
                    // goto LABEL_615;
                }
                if (Long.class == 0) {
                    // goto LABEL_615;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_615;
                }
                v633 = Long.valueOf();
                v627[1] = v633;
                if (NativeSupport.hasException()) {
                    // goto LABEL_615;
                }
                v634 = Long.valueOf();
                v627[2] = v634;
                if (NativeSupport.hasException()) {
                    // goto LABEL_615;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_615;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_615;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_615;
                }
                v638 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_615;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_615;
                }
                if (v638 != 0) {
                    Throw();
                    // goto LABEL_615;
                }
                v440 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_615;
                // goto LABEL_700;
            }
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            if (lookup == 0) {
                // goto LABEL_615;
            }
            v640 = Object.lookup();
            // goto LABEL_615;
            v445 = env;
            if (Class.class == 0) {
                // goto LABEL_641;
            }
            v643 = NativeSupport.raw(a1, 3, Class.class, 0);
            v445 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_641;
            }
            NativeSupport.raw(a1, v643, 0, MethodHandles.Lookup.class);
            v445 = env;
            if (String.class == 0) {
                // goto LABEL_641;
            }
            NativeSupport.raw(a1, v643, 1, String.class);
            v445 = env;
            if (MethodType.class == 0) {
                // goto LABEL_641;
            }
            NativeSupport.raw(a1, v643, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_615;
            }
            v650 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            v454 = env;
            if (self.findStatic == 0) {
                // goto LABEL_689;
            }
            v742 = NativeSupport.raw(a1, aBxes);
            v640.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            v657 = env;
            v658 = NativeSupport.raw(a1, 3, Class.class, 0, v742, v650, MethodHandles.Lookup.class);
            v657 = env;
            NativeSupport.raw(a1, v658, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_640;
            }
            v663 = env;
            if (Long.TYPE == 0) {
                v676 = NativeSupport.raw(a1);
                // label LABEL_703:
                if ((v676 instanceof Pl) != 0) {
                    // goto LABEL_646;
                }
                // label LABEL_708:
                Throw(v676);
                return;
            }
            v665 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v658[1] = v665;
            v658[2] = Long.TYPE;
            // label LABEL_640:
            // goto LABEL_703;
            v657 = env;
            v670 = NativeSupport.raw(a1, 3, Object.class, 0, v658);
            v670[0] = v640;
            v670[1] = "P";
            v670[2] = v668;
            v752 = InternalUtil.invokeMethodHandle();
            v752 = InternalUtil.spreadOf();
            v728 = NewGlobalRef(v752);
            v752 = sub_46EF4360ED20(a1, 44185, v728);
            // goto LABEL_599;
            // goto LABEL_640;
            v676 = NativeSupport.raw(a1);
            // goto LABEL_703;
            // goto LABEL_701;
            v526 = NativeSupport.raw(a1);
            // goto LABEL_692;
        }
        // label LABEL_415:
        v425 = env;
        if (Object.class == 0) {
            // label LABEL_583:
            v620 = NativeSupport.raw(a1);
            // goto LABEL_584;
        }
        v426 = NativeSupport.raw(a1, 3, Object.class, 0);
        v426[0] = v676;
        if (Long.class == 0) {
            // goto LABEL_582;
        }
        if (Long.class == 0) {
            // goto LABEL_582;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_582;
        }
        v432 = Long.valueOf();
        v426[1] = v432;
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        v433 = Long.valueOf();
        v426[2] = v433;
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_582;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_582;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_582;
        }
        v437 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (Boolean.class == 0) {
            // goto LABEL_582;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_582;
        }
        v753 = (int)(v437.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (((int)v753) == 0) {
            return;
        }
        if (self == 0) {
            v440 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_700:
                v641 = NativeSupport.raw(a1);
                // goto LABEL_643;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
        }
        if (hM.class == 0) {
            // goto LABEL_615;
        }
        if (self.l == 0) {
            // goto LABEL_615;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (((int)(NativeSupport.raw(44186, v752))) != 0) {
            // goto LABEL_462;
        }
        if (Object.class == 0) {
            // goto LABEL_615;
        }
        if (lookup == 0) {
            // goto LABEL_615;
        }
        v443 = Object.lookup();
        // goto LABEL_615;
        v445 = env;
        if (Class.class == 0) {
            // goto LABEL_641;
        }
        v446 = NativeSupport.raw(a1, 3, Class.class, 0);
        v445 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_641;
        }
        NativeSupport.raw(a1, v446, 0, MethodHandles.Lookup.class);
        v445 = env;
        if (String.class == 0) {
            // goto LABEL_641;
        }
        NativeSupport.raw(a1, v446, 1, String.class);
        v445 = env;
        if (MethodType.class == 0) {
            // goto LABEL_641;
        }
        NativeSupport.raw(a1, v446, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_615;
        }
        v452 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        // goto LABEL_615;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_615;
        }
        v454 = env;
        if (self.findStatic == 0) {
            // label LABEL_689:
            v641 = NativeSupport.raw(a1);
            // goto LABEL_643;
        }
        v737 = NativeSupport.raw(a1, aBxes);
        v757 = v443.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (Object.class == 0) {
            // goto LABEL_615;
        }
        v445 = env;
        if (Class.class == 0) {
            // goto LABEL_641;
        }
        v460 = NativeSupport.raw(a1, 3, Class.class, 0, v737, v452, MethodHandles.Lookup.class, v752);
        v460[0] = Object.class;
        if (Long.class == 0) {
            // label LABEL_615:
            v641 = NativeSupport.exceptionOccurred();
            // label LABEL_643:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_658;
            }
            if ((NativeSupport.raw(a1, v641, Pl.class)) == 0) {
                // goto LABEL_413;
            }
            // label LABEL_646:
            if (((int)(NativeSupport.raw(44189, v752))) == 0) {
                v691 = Object.lookup();
                return;
                v693 = new Class[3];
                v693[0] = MethodHandles.Lookup.class;
                v693[1] = String.class;
                v693[2] = MethodType.class;
                v700 = MethodType.methodType();
                return;
                v691.findStatic();
                return;
                v705 = new Class[3];
                v705[0] = Object.class;
                v705[1] = Long.TYPE;
                v705[2] = Long.TYPE;
                v714 = MethodType.methodType();
                v716 = new Object[3];
                v716[0] = v691;
                v716[1] = "P";
                v716[2] = v714;
                v752 = InternalUtil.invokeMethodHandle();
                v752 = InternalUtil.spreadOf();
                v722 = NewGlobalRef(v752);
                v752 = sub_46EF4360ED20(a1, 44189, v722);
            }
            v679 = new Object[3];
            v679[0] = v641;
            v684 = Long.valueOf();
            v679[1] = v684;
            v685 = Long.valueOf();
            v679[2] = v685;
            v689 = InternalUtil.invokeSpread();
            if (v689 == 0) {
                // goto LABEL_189;
            }
            // goto LABEL_130;
        }
        v440 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_700;
        }
        v465 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v460[1] = v465;
        v460[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_615;
        }
        v468 = MethodType.methodType();
        v445 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_642:
            v641 = NativeSupport.raw(a1);
            // goto LABEL_643;
        }
        v471 = NativeSupport.raw(a1, 3, Object.class, 0, v460);
        v471[0] = v443;
        v471[1] = "\u00fc";
        v471[2] = v468;
        if (InternalUtil.class == 0) {
            // goto LABEL_615;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_615;
        }
        v752 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_615;
        }
        v752 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v477 = NewGlobalRef(v752);
        v752 = sub_46EF4360ED20(a1, 44186, v477);
        // label LABEL_462:
        v445 = env;
        if (Object.class == 0) {
            // label LABEL_641:
            // goto LABEL_642;
        }
        v479 = NativeSupport.raw(a1, 3, Object.class, 0);
        v479[0] = v689;
        if (Long.class == 0) {
            // goto LABEL_615;
        }
        if (Long.class == 0) {
            // goto LABEL_615;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_615;
        }
        v485 = Long.valueOf();
        v479[1] = v485;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v486 = Long.valueOf();
        v479[2] = v486;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_615;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_615;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_615;
        }
        v490 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        // label LABEL_54:
        if (Boolean.class == 0) {
            // goto LABEL_511;
        }
        v55 = v490 instanceof Boolean;
        if (v55 == 0) {
            // label LABEL_509:
            v537 = env;
            if (ClassCastException.class == 0) {
                v538 = NativeSupport.raw(a1);
                // label LABEL_512:
                v108 = env;
                if ((NativeSupport.raw(a1, v538, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(44192, v752))) == 0) {
                        v553 = Object.lookup();
                        return;
                        v555 = new Class[3];
                        v555[0] = MethodHandles.Lookup.class;
                        v555[1] = String.class;
                        v555[2] = MethodType.class;
                        v562 = MethodType.methodType();
                        return;
                        v553.findStatic();
                        return;
                        v567 = new Class[3];
                        v567[0] = Object.class;
                        v567[1] = Long.TYPE;
                        v567[2] = Long.TYPE;
                        v576 = MethodType.methodType();
                        v578 = new Object[3];
                        v578[0] = v553;
                        v578[1] = "P";
                        v578[2] = v576;
                        v752 = InternalUtil.invokeMethodHandle();
                        v752 = InternalUtil.spreadOf();
                        v584 = NewGlobalRef(v752);
                        v752 = sub_46EF4360ED20(a1, 44192, v584);
                    }
                    v541 = new Object[3];
                    v541[0] = v538;
                    v546 = Long.valueOf();
                    v541[1] = v546;
                    v547 = Long.valueOf();
                    v541[2] = v547;
                    v551 = InternalUtil.invokeSpread();
                    if (v551 == 0) {
                        // goto LABEL_525;
                    }
                    // label LABEL_130:
                    Throw();
                    return;
                }
                // label LABEL_413:
                Throw(v538);
                return;
                // label LABEL_658:
                NativeSupport.raw(a1);
                // goto LABEL_413;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_511:
            v538 = NativeSupport.exceptionOccurred();
            // goto LABEL_512;
        }
        if (Boolean.class == 0) {
            // goto LABEL_511;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_511;
        }
        if (v551 == 0) {
            // goto LABEL_509;
        }
        v753 = (int)(v551.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_511;
        }
        if (((int)v753) == 0) {
            return;
        }
        return;
        v62 = Long.valueOf(hM.b ^ 0x574CD96C4DEC);
        // [invalid target] hM.b ^ 0x574CD96C4DEC[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_525;
        }
        self.u(hM.b ^ 0x574CD96C4DEC);
        if (self.O != 0) {
            v753 = self.O.h(arg0);
            return;
        }
        // label LABEL_525:
        // label LABEL_189:
    }

    // native EA: 0x46ef3a578ac0  ((La/Yh;)V)
    // lift confidence: low
    public void R(Yh arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v40;
            long v45;
            long v46;
            long v50;
            long v53;
            long v55;
            long v56;
            long v58;
            long v60;
            long v62;
            long v69;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v96;
            long v97;
            long v99;
            long v101;
            long v103;
            long v108;
            long v109;
            long v113;
            long v114;
            long v117;
            long v119;
            long v126;
            long v131;
            long v140;
            long v142;
            long v148;
            long v152;
            long v153;
            long v159;
            long v161;
            long v167;
            long v169;
            long v175;
            long v179;
            long v181;
            long v187;
            long v190;
            long v192;
            long v198;
            long v203;
            long v206;
            long v214;
            long v216;
            long v222;
            long v223;
            long v225;
            long v227;
            long v232;
            long v233;
            long v237;
            long v241;
            long v243;
            long v246;
            byte v248;
            long v250;
            long v252;
            long v259;
            long v264;
            long v273;
            long v275;
            long v281;
            long v282;
            long v284;
            long v287;
            long v288;
            long v290;
            long v294;
            long v295;
            long v299;
            long v301;
            long v302;
            byte v304;
            long v307;
            long v308;
            long v314;
            long v315;
            long v319;
            long v322;
            long v324;
            long v325;
            long v331;
            long v333;
            long v337;
            long v341;
            long v343;
            long v346;
            long v348;
            long v354;
            long v356;
            long v357;
            long v363;
            long v364;
            long v368;
            long v370;
            long v372;
            long v378;
            long v383;
            long v389;
            long v392;
            long v394;
            long v400;
            long v402;
            long v403;
            long v409;
            long v410;
            long v414;
            long v416;
            long v418;
            long v424;
            long v429;
            long v435;
            long v438;
            long v440;
            long v446;
            long v448;
            long v454;
            long v455;
            long v459;
            long v461;
            long v463;
            long v466;
            long v469;
            long v474;
            long v479;
            long v482;
            long v484;
            long v490;
            long v492;
            long v498;
            long v499;
            long v503;
            long v504;
            long v505;
            long v506;
            long v509;
            long v511;
            long v518;
            long v523;
            long v532;
            long v534;
            long v541;
            long v542;
            long v545;
            long v546;
            long v549;
            long v553;
            long v555;
            long v561;
            long v562;
            long v567;
            long v569;
            long v572;
            long v574;
            long v580;
            long v583;
            long v588;
            long v589;
            long v593;
            long v595;
            long v597;
            long v604;
            long v609;
            long v618;
            long v620;
            long v626;
            long v628;
            long v630;
            long v631;
            long v638;
            long v640;
            long v647;
            long v649;
            long v655;
            long v658;
            long v660;
            long v666;
            long v669;
            long v674;
            long v675;
            long v679;
            long v680;
            long v683;
            long v686;
            long v688;
            long v689;
            long v696;
            long v698;
            long v702;
            long v707;
            long v709;
            long v712;
            long v714;
            long v720;
            long v722;
            long v723;
            long v729;
            long v730;
            long v734;
            long v735;
            long v738;
            long v740;
            long v742;
            long v749;
            long v754;
            long v763;
            long v765;
            long v771;
            long v774;
            long v777;
            long v779;
            long v786;
            long v788;
            long v792;
            long v798;
            long v801;
            long v803;
            long v809;
            long v811;
            long v817;
            long v818;
            long v822;
            long v827;
            long v829;
            long v833;
            long v835;
            long v842;
            long v847;
            long v856;
            long v858;
            long v864;
            long v866;
            long v871;
            long v872;
            long v876;
            long v883;
            long v885;
            long v887;
            long v889;
            long v892;
            long v895;
            long v897;
            long v904;
            long v905;
            Object[] v906 = new Object[4];
            long v907;
            long v909;

        v9 = hM.b ^ 0x17454C2AC5B1;
        if (((int)(NativeSupport.raw(44193, v904))) == 0) {
            v60 = Object.lookup();
            return;
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v69 = MethodType.methodType();
            v60.findStatic();
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v60;
            v88[1] = "P";
            v88[2] = v86;
            v904 = InternalUtil.invokeMethodHandle();
            v904 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v904);
            v904 = sub_46EF4360ED20(a1, 44193, v94);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v905 = v21.intValue();
        if (((int)(NativeSupport.raw(44194, v904))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_80;
        }
        if (lookup == 0) {
            // goto LABEL_80;
        }
        v96 = Object.lookup();
        // goto LABEL_80;
        v152 = env;
        if (Class.class == 0) {
            // goto LABEL_155;
        }
        v153 = NativeSupport.raw(a1, 3, Class.class, 0);
        v152 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_155;
        }
        NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
        v152 = env;
        if (String.class == 0) {
            // goto LABEL_155;
        }
        NativeSupport.raw(a1, v153, 1, String.class);
        v152 = env;
        if (MethodType.class == 0) {
            // goto LABEL_155;
        }
        NativeSupport.raw(a1, v153, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_80;
        }
        v159 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        // goto LABEL_80;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_80;
        }
        v161 = env;
        if (self.findStatic == 0) {
            v97 = NativeSupport.raw(a1);
            // goto LABEL_81;
        }
        NativeSupport.raw(a1, aBxes);
        v96.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (Boolean.class == 0) {
            // goto LABEL_80;
        }
        v167 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_187;
        }
        v909 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v152 = env;
        if (Class.class == 0) {
            // goto LABEL_155;
        }
        v169 = NativeSupport.raw(a1, 3, Class.class, 0);
        v152 = env;
        if (Object.class == 0) {
            // goto LABEL_155;
        }
        NativeSupport.raw(a1, v169, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        v167 = env;
        if (Long.TYPE == 0) {
            // label LABEL_187:
            v97 = NativeSupport.raw(a1);
            // goto LABEL_81;
        }
        v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v169[1] = v175;
        v169[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_80;
        }
        v179 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v152 = env;
        if (Object.class == 0) {
            // label LABEL_155:
            v97 = NativeSupport.raw(a1);
            // goto LABEL_81;
        }
        v181 = NativeSupport.raw(a1, 3, Object.class, 0, v169, v159);
        v181[0] = v96;
        v181[1] = "\u00fc";
        v181[2] = v179;
        if (InternalUtil.class == 0) {
            // goto LABEL_80;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_80;
        }
        v904 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_80;
        }
        v904 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v187 = NewGlobalRef(v904);
        v904 = sub_46EF4360ED20(a1, 44194, v187);
        // label LABEL_18:
        v25 = env;
        if (Object.class == 0) {
            v99 = NativeSupport.raw(a1);
            // goto LABEL_86;
        }
        v26 = NativeSupport.raw(a1, 3, Object.class, 0);
        v26[0] = self;
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_84;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v33 = Long.valueOf();
        v26[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_84;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_80:
            v97 = NativeSupport.exceptionOccurred();
            // label LABEL_81:
            v58 = env;
            if (Pl.class == 0) {
                // goto LABEL_712;
            }
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                // goto LABEL_628;
            }
            // label LABEL_88:
            if (((int)(NativeSupport.raw(44196, v904))) != 0) {
                // label LABEL_89:
                v103 = new Object[3];
                v103[0] = v97;
                v108 = Long.valueOf();
                v103[1] = v108;
                v109 = Long.valueOf();
                v103[2] = v109;
                v113 = InternalUtil.invokeSpread();
                if (v113 == 0) {
                    // goto LABEL_823;
                }
                // goto LABEL_99;
            }
            v117 = Object.lookup();
            return;
            v119 = new Class[3];
            v119[0] = MethodHandles.Lookup.class;
            v119[1] = String.class;
            v119[2] = MethodType.class;
            v126 = MethodType.methodType();
            return;
            v117.findStatic();
            return;
            v131 = new Class[3];
            v131[0] = Object.class;
            v131[1] = Long.TYPE;
            v131[2] = Long.TYPE;
            v140 = MethodType.methodType();
            v142 = new Object[3];
            v142[0] = v117;
            v142[1] = "P";
            v142[2] = v140;
            v904 = InternalUtil.invokeMethodHandle();
            v904 = InternalUtil.spreadOf();
            v148 = NewGlobalRef(v904);
            // label LABEL_128:
            v904 = sub_46EF4360ED20(a1, 44196, v148);
            // goto LABEL_89;
        }
        // label LABEL_84:
        v99 = NativeSupport.exceptionOccurred();
        // label LABEL_86:
        v101 = env;
        if (Pl.class == 0) {
            // goto LABEL_824;
        }
        if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
            // goto LABEL_825;
        }
        // goto LABEL_88;
        v905 = (int)(v37.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (((int)v905) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(44197, v904))) == 0) {
            v190 = Object.lookup();
            return;
            v192 = new Class[3];
            v192[0] = MethodHandles.Lookup.class;
            v192[1] = String.class;
            v192[2] = MethodType.class;
            v198 = MethodType.methodType();
            return;
            v190.findStatic();
            return;
            v203 = new Class[3];
            v206 = env;
            NativeSupport.raw(a1, v203, 0, Object.class);
            v203[1] = Long.TYPE;
            v203[2] = Long.TYPE;
            v214 = MethodType.methodType();
            v216 = new Object[3];
            v216[0] = v190;
            v216[1] = "\u00fc";
            v216[2] = v214;
            v904 = InternalUtil.invokeMethodHandle();
            v904 = InternalUtil.spreadOf();
            v222 = NewGlobalRef(v904);
            v904 = sub_46EF4360ED20(a1, 44197, v222);
        }
        v40 = new Object[3];
        v40[0] = arg0;
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        v50 = InternalUtil.invokeSpread();
        if (v905 != 0) {
            // goto LABEL_43;
        }
        if (LD.class == 0) {
            v56 = NativeSupport.exceptionOccurred();
            v246 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_825;
            }
            if ((NativeSupport.raw(a1, v56, Pl.class)) == 0) {
                v248 = v56 instanceof Pl;
                // label LABEL_459:
                if (v248 == 0) {
                    // goto LABEL_825;
                }
                // goto LABEL_460;
            }
            // goto LABEL_249;
        }
        if (LD.class == 0) {
            v282 = NativeSupport.exceptionOccurred();
            // label LABEL_247:
            v284 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            if ((NativeSupport.raw(a1, v282, Pl.class)) == 0) {
                v304 = v282 instanceof Pl;
                // label LABEL_452:
                if (v304 == 0) {
                    // goto LABEL_628;
                }
                // label LABEL_460:
                // label LABEL_461:
                if (((int)(NativeSupport.raw(44199, v904))) != 0) {
                    // goto LABEL_89;
                }
                v509 = Object.lookup();
                return;
                v511 = new Class[3];
                v511[0] = MethodHandles.Lookup.class;
                v511[1] = String.class;
                v511[2] = MethodType.class;
                v518 = MethodType.methodType();
                return;
                v509.findStatic();
                return;
                v523 = new Class[3];
                v523[0] = Object.class;
                v523[1] = Long.TYPE;
                v523[2] = Long.TYPE;
                v532 = MethodType.methodType();
                v534 = new Object[3];
                v534[0] = v509;
                v534[1] = "P";
                v534[2] = v532;
                v904 = InternalUtil.invokeMethodHandle();
                v904 = InternalUtil.spreadOf();
                v148 = NewGlobalRef(v904);
                // goto LABEL_128;
            }
            // label LABEL_249:
            if (((int)(NativeSupport.raw(44198, v904))) != 0) {
                // label LABEL_250:
                v287 = env;
                if (Object.class == 0) {
                    v505 = NativeSupport.raw(a1);
                    // goto LABEL_457;
                }
                v288 = NativeSupport.raw(a1, 3, Object.class, 0, v40);
                v288[0] = v282;
                // label LABEL_454:
                v505 = NativeSupport.exceptionOccurred();
                // label LABEL_457:
                v101 = env;
                if (Pl.class == 0) {
                    // goto LABEL_824;
                }
                v248 = NativeSupport.raw(a1, v505, Pl.class);
                // goto LABEL_459;
                v294 = v290.method();
                v288[1] = v294;
                v295 = InternalUtil.class.method();
                v288[2] = v295;
                v299 = InternalUtil.invokeSpread();
                if (v299 != 0) {
                    Throw();
                } else {
                    v683 = env;
                    if (NullPointerException.class == 0) {
                        v302 = NativeSupport.raw(a1);
                        // goto LABEL_267;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_266;
                // goto LABEL_454;
                // label LABEL_266:
                v302 = NativeSupport.exceptionOccurred();
                // label LABEL_267:
                v225 = env;
                if (Pl.class == 0) {
                    // goto LABEL_627;
                }
                v304 = NativeSupport.raw(a1, v302, Pl.class);
                // goto LABEL_452;
            }
            if (Object.class == 0) {
                // goto LABEL_266;
            }
            if (lookup == 0) {
                // goto LABEL_266;
            }
            v301 = Object.lookup();
            // goto LABEL_266;
            v545 = env;
            if (Class.class == 0) {
                // goto LABEL_565;
            }
            v546 = NativeSupport.raw(a1, 3, Class.class, 0);
            v545 = env;
            // label LABEL_565:
            v302 = NativeSupport.raw(a1);
            // goto LABEL_267;
            NativeSupport.raw(a1, v546, 2, v549);
            if (methodType == 0) {
                // goto LABEL_266;
            }
            v553 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            // goto LABEL_266;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_266;
            }
            v555 = env;
            if (self.findStatic == 0) {
                v302 = NativeSupport.raw(a1);
                // goto LABEL_267;
            }
            v892 = NativeSupport.raw(a1, aBxes);
            v301.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            v561 = env;
            v562 = NativeSupport.raw(a1, 3, Class.class, 0, v892, v553, MethodHandles.Lookup.class);
            v561 = env;
            NativeSupport.raw(a1, v562, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_522;
            }
            v567 = env;
            if (Long.TYPE == 0) {
                v580 = NativeSupport.raw(a1);
                // goto LABEL_672;
            }
            v569 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v562[1] = v569;
            v562[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_522;
            }
            v572 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            v561 = env;
            v574 = NativeSupport.raw(a1, 3, Object.class, 0, v562);
            v574[0] = v301;
            v574[1] = "P";
            v574[2] = v572;
            v904 = InternalUtil.invokeMethodHandle();
            v904 = InternalUtil.spreadOf();
            v738 = NewGlobalRef(v904);
            v904 = sub_46EF4360ED20(a1, 44198, v738);
            // goto LABEL_250;
            // label LABEL_522:
            v580 = NativeSupport.exceptionOccurred();
            // label LABEL_672:
            if ((v580 instanceof Pl) == 0) {
                Throw(v580);
                return;
            }
            // goto LABEL_461;
            v580 = NativeSupport.raw(a1);
            // goto LABEL_672;
            v56 = NativeSupport.exceptionOccurred();
            // label LABEL_270:
            // goto LABEL_628;
        }
        v241 = env;
        if (InternalUtil.z == 0) {
            v282 = NativeSupport.raw(a1);
            // goto LABEL_247;
        }
        if (NativeSupport.hasException()) {
            v56 = NativeSupport.exceptionOccurred();
            v243 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_628;
            }
            if ((NativeSupport.raw(a1, v56, Pl.class)) == 0) {
                if ((v56 instanceof Pl) == 0) {
                    // goto LABEL_628;
                }
                // goto LABEL_460;
            }
            // goto LABEL_249;
        }
        if (v580 == NativeSupport.raw(a1, LD.class, InternalUtil.z)) {
            // goto LABEL_273;
        }
        // label LABEL_43:
        v223 = NativeSupport.exceptionOccurred();
        // goto LABEL_189;
        v55 = env;
        if (InternalUtil.c == 0) {
            v223 = NativeSupport.raw(a1);
            // label LABEL_189:
            v225 = env;
            if ((NativeSupport.raw(a1, v223, Pl.class)) != 0) {
                // label LABEL_191:
                if (((int)(NativeSupport.raw(44200, v904))) == 0) {
                    v250 = Object.lookup();
                    return;
                    v252 = new Class[3];
                    v252[0] = MethodHandles.Lookup.class;
                    v252[1] = String.class;
                    v252[2] = MethodType.class;
                    v259 = MethodType.methodType();
                    return;
                    v250.findStatic();
                    return;
                    v264 = new Class[3];
                    v264[0] = Object.class;
                    v264[1] = Long.TYPE;
                    v264[2] = Long.TYPE;
                    v273 = MethodType.methodType();
                    v275 = new Object[3];
                    v275[0] = v250;
                    v275[1] = "P";
                    v275[2] = v273;
                    v904 = InternalUtil.invokeMethodHandle();
                    v904 = InternalUtil.spreadOf();
                    v281 = NewGlobalRef(v904);
                    v904 = sub_46EF4360ED20(a1, 44200, v281);
                }
                v227 = new Object[3];
                v227[0] = v223;
                v232 = Long.valueOf();
                v227[1] = v232;
                v233 = Long.valueOf();
                v227[2] = v233;
                v237 = InternalUtil.invokeSpread();
                // goto LABEL_201;
            }
            // label LABEL_628:
            Throw(v223);
            return;
            // label LABEL_627:
            NativeSupport.raw(a1);
            // goto LABEL_628;
        }
        if (NativeSupport.hasException()) {
            v56 = NativeSupport.exceptionOccurred();
            v58 = env;
            if ((NativeSupport.raw(a1, v56, Pl.class)) == 0) {
                // goto LABEL_628;
            }
            // goto LABEL_191;
            // label LABEL_712:
            NativeSupport.raw(a1);
            // goto LABEL_628;
        }
        if (v237 != NativeSupport.raw(a1, v53, InternalUtil.c)) {
            return;
        }
        // label LABEL_273:
        if (self == 0) {
            v541 = env;
            if (NullPointerException.class == 0) {
                v506 = NativeSupport.raw(a1);
                // goto LABEL_524;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
        }
        if (hM.class == 0) {
            // goto LABEL_455;
        }
        if (self.q == 0) {
            // goto LABEL_455;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        if (((int)(NativeSupport.raw(44203, v904))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_492;
            }
            if (lookup == 0) {
                // goto LABEL_492;
            }
            v628 = Object.lookup();
            // goto LABEL_492;
            v630 = env;
            v631 = NativeSupport.raw(a1, 3, Class.class, 0);
            v630 = env;
            NativeSupport.raw(a1, v631, 0, MethodHandles.Lookup.class);
            v630 = env;
            NativeSupport.raw(a1, v631, 1, String.class);
            v630 = env;
            NativeSupport.raw(a1, v631, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_492;
            }
            v638 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            // goto LABEL_492;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_492;
            }
            v640 = env;
            if (self.findStatic == 0) {
                v542 = NativeSupport.raw(a1);
                // goto LABEL_493;
            }
            NativeSupport.raw(a1, aBxes);
            v907 = v628.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            if (Boolean.class == 0) {
                // goto LABEL_492;
            }
            v647 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_676;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v630 = env;
            if (Class.class == 0) {
                // goto LABEL_614;
            }
            v649 = NativeSupport.raw(a1, 3, Class.class, 0);
            v630 = env;
            if (Object.class == 0) {
                // goto LABEL_614;
            }
            NativeSupport.raw(a1, v649, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_492;
            }
            v647 = env;
            if (Long.TYPE == 0) {
                // label LABEL_676:
                v542 = NativeSupport.raw(a1);
                // goto LABEL_493;
            }
            v655 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v649[1] = v655;
            v649[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_492;
            }
            v658 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            v630 = env;
            v660 = NativeSupport.raw(a1, 3, Object.class, 0, v649, v638);
            v660[0] = v628;
            v660[1] = "\u00fc";
            v660[2] = v658;
            if (InternalUtil.class == 0) {
                // goto LABEL_492;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_492;
            }
            v904 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_492;
            }
            v904 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            v666 = NewGlobalRef(v904);
            v904 = sub_46EF4360ED20(a1, 44203, v666);
            // goto LABEL_278;
            // label LABEL_614:
            v542 = NativeSupport.raw(a1);
            // goto LABEL_493;
        }
        // label LABEL_278:
        v307 = env;
        v308 = NativeSupport.raw(a1, 3, Object.class, 0);
        v308[0] = self.q;
        v314 = Long.valueOf();
        v308[1] = v314;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v315 = Long.valueOf();
        v308[2] = v315;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v319 = InternalUtil.invokeSpread();
        v905 = (int)(v319.booleanValue());
        if (((int)v905) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(44207, v904))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_450;
            }
            if (lookup == 0) {
                // goto LABEL_450;
            }
            v322 = Object.lookup();
            // goto LABEL_450;
            v324 = env;
            if (Class.class == 0) {
                // goto LABEL_596;
            }
            v325 = NativeSupport.raw(a1, 3, Class.class, 0);
            v324 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_596;
            }
            NativeSupport.raw(a1, v325, 0, MethodHandles.Lookup.class);
            v324 = env;
            if (String.class == 0) {
                // goto LABEL_596;
            }
            NativeSupport.raw(a1, v325, 1, String.class);
            v324 = env;
            if (MethodType.class == 0) {
                // goto LABEL_596;
            }
            NativeSupport.raw(a1, v325, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_450;
            }
            v331 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            // goto LABEL_450;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_450;
            }
            v333 = env;
            if (self.findStatic == 0) {
                // goto LABEL_617;
            }
            v883 = NativeSupport.raw(a1, aBxes);
            v907 = v322.findStatic();
            // goto LABEL_450;
            v324 = env;
            if (Class.class == 0) {
                // goto LABEL_596;
            }
            v337 = NativeSupport.raw(a1, 2, Class.class, 0, v883, v331, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_450;
            }
            v341 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_618;
            }
            v343 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v337[0] = v343;
            v337[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_450;
            }
            v346 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            v324 = env;
            if (Object.class == 0) {
                // goto LABEL_596;
            }
            v348 = NativeSupport.raw(a1, 3, Object.class, 0, v337);
            v348[0] = v322;
            v348[1] = "P";
            v348[2] = v346;
            if (InternalUtil.class == 0) {
                // goto LABEL_450;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_450;
            }
            v904 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_450;
            }
            v904 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            v354 = NewGlobalRef(v904);
            v904 = sub_46EF4360ED20(a1, 44207, v354);
        }
        v356 = env;
        v357 = NativeSupport.raw(a1, 2, Object.class, 0);
        v363 = Long.valueOf();
        v357[0] = v363;
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        v364 = Long.valueOf();
        v357[1] = v364;
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        v368 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        if (((int)(NativeSupport.raw(44208, v904))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_450;
            }
            if (lookup == 0) {
                // goto LABEL_450;
            }
            v370 = Object.lookup();
            // goto LABEL_450;
            v324 = env;
            if (Class.class == 0) {
                // goto LABEL_596;
            }
            v372 = NativeSupport.raw(a1, 3, Class.class, 0);
            v324 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_596;
            }
            NativeSupport.raw(a1, v372, 0, MethodHandles.Lookup.class);
            v324 = env;
            if (String.class == 0) {
                // goto LABEL_596;
            }
            NativeSupport.raw(a1, v372, 1, String.class);
            v324 = env;
            if (MethodType.class == 0) {
                // goto LABEL_596;
            }
            NativeSupport.raw(a1, v372, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_450;
            }
            v378 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            // goto LABEL_450;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_450;
            }
            v333 = env;
            if (self.findStatic == 0) {
                // goto LABEL_617;
            }
            v885 = NativeSupport.raw(a1, aBxes);
            v907 = v370.findStatic();
            // goto LABEL_450;
            v324 = env;
            if (Class.class == 0) {
                // goto LABEL_596;
            }
            v383 = NativeSupport.raw(a1, 3, Class.class, 0, v885, v378, MethodHandles.Lookup.class);
            v324 = env;
            if (Object.class == 0) {
                // goto LABEL_596;
            }
            NativeSupport.raw(a1, v383, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_450;
            }
            v341 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_618;
            }
            v389 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v383[1] = v389;
            v383[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_450;
            }
            v392 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            v324 = env;
            if (Object.class == 0) {
                // goto LABEL_596;
            }
            v394 = NativeSupport.raw(a1, 3, Object.class, 0, v383);
            v394[0] = v370;
            v394[1] = "\u00fc";
            v394[2] = v392;
            if (InternalUtil.class == 0) {
                // goto LABEL_450;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_450;
            }
            v904 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_450;
            }
            v904 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            v400 = NewGlobalRef(v904);
            v904 = sub_46EF4360ED20(a1, 44208, v400);
        }
        v402 = env;
        if (Object.class == 0) {
            // goto LABEL_619;
        }
        v403 = NativeSupport.raw(a1, 3, Object.class, 0, v357);
        v403[0] = v368;
        v409 = Long.valueOf();
        v403[1] = v409;
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        v410 = Long.valueOf();
        v403[2] = v410;
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        v414 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        if (((int)(NativeSupport.raw(44210, v904))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_450;
            }
            if (lookup == 0) {
                // goto LABEL_450;
            }
            v416 = Object.lookup();
            // goto LABEL_450;
            v324 = env;
            if (Class.class == 0) {
                // goto LABEL_596;
            }
            v418 = NativeSupport.raw(a1, 3, Class.class, 0);
            v324 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_596;
            }
            NativeSupport.raw(a1, v418, 0, MethodHandles.Lookup.class);
            v324 = env;
            if (String.class == 0) {
                // goto LABEL_596;
            }
            NativeSupport.raw(a1, v418, 1, String.class);
            v324 = env;
            if (MethodType.class == 0) {
                // goto LABEL_596;
            }
            NativeSupport.raw(a1, v418, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_450;
            }
            v424 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            // goto LABEL_450;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_450;
            }
            v333 = env;
            if (self.findStatic == 0) {
                // goto LABEL_617;
            }
            v887 = NativeSupport.raw(a1, aBxes);
            v907 = v416.findStatic();
            // goto LABEL_450;
            v324 = env;
            if (Class.class == 0) {
                // goto LABEL_596;
            }
            v429 = NativeSupport.raw(a1, 3, Class.class, 0, v887, v424, MethodHandles.Lookup.class);
            v324 = env;
            if (Object.class == 0) {
                // goto LABEL_596;
            }
            NativeSupport.raw(a1, v429, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_450;
            }
            v341 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_618;
            }
            v435 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v429[1] = v435;
            v429[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_450;
            }
            v438 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            v324 = env;
            if (Object.class == 0) {
                // goto LABEL_596;
            }
            v440 = NativeSupport.raw(a1, 3, Object.class, 0, v429);
            v440[0] = v416;
            v440[1] = "\u00fc";
            v440[2] = v438;
            if (InternalUtil.class == 0) {
                // goto LABEL_450;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_450;
            }
            v904 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_450;
            }
            v904 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            v446 = NewGlobalRef(v904);
            v904 = sub_46EF4360ED20(a1, 44210, v446);
        }
        v402 = env;
        if (Object.class == 0) {
            // goto LABEL_619;
        }
        v448 = NativeSupport.raw(a1, 3, Object.class, 0, v403);
        v448[0] = v414;
        v454 = Long.valueOf();
        v448[1] = v454;
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        v455 = Long.valueOf();
        v448[2] = v455;
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        v459 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        if (((int)(NativeSupport.raw(44212, v904))) != 0) {
            // goto LABEL_439;
        }
        if (Object.class == 0) {
            // goto LABEL_450;
        }
        if (lookup == 0) {
            // goto LABEL_450;
        }
        v461 = Object.lookup();
        // goto LABEL_450;
        v324 = env;
        if (Class.class == 0) {
            // goto LABEL_596;
        }
        v463 = NativeSupport.raw(a1, 3, Class.class, 0);
        v324 = env;
        // label LABEL_596:
        v504 = NativeSupport.raw(a1);
        // goto LABEL_597;
        NativeSupport.raw(a1, v463, 2, v466);
        if (methodType == 0) {
            // goto LABEL_450;
        }
        v469 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        // goto LABEL_450;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_450;
        }
        v333 = env;
        v889 = NativeSupport.raw(a1, aBxes);
        v907 = v461.findStatic();
        // goto LABEL_450;
        v324 = env;
        if (Class.class == 0) {
            // goto LABEL_596;
        }
        v474 = NativeSupport.raw(a1, 2, Class.class, 0, v889, v469, MethodHandles.Lookup.class);
        v341 = env;
        v479 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v474[0] = v479;
        v474[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_450;
        }
        v482 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        v324 = env;
        v484 = NativeSupport.raw(a1, 3, Object.class, 0, v474);
        v484[0] = v461;
        v484[1] = "r";
        v484[2] = v482;
        if (InternalUtil.class == 0) {
            // goto LABEL_450;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_450;
        }
        v904 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_450;
        }
        v904 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        v490 = NewGlobalRef(v904);
        v904 = sub_46EF4360ED20(a1, 44212, v490);
        // label LABEL_439:
        v402 = env;
        v492 = NativeSupport.raw(a1, 2, Object.class, 0, v448);
        v498 = Long.valueOf();
        v492[0] = v498;
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        v499 = Long.valueOf();
        v492[1] = v499;
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        v503 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        if (v459 != v503) {
            return;
        }
        if (((int)(NativeSupport.raw(44215, v904))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_669;
            }
            if (lookup == 0) {
                // goto LABEL_669;
            }
            v686 = Object.lookup();
            // goto LABEL_669;
            v688 = env;
            if (Class.class == 0) {
                // goto LABEL_708;
            }
            v689 = NativeSupport.raw(a1, 3, Class.class, 0);
            v688 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_708;
            }
            NativeSupport.raw(a1, v689, 0, MethodHandles.Lookup.class);
            v688 = env;
            if (String.class == 0) {
                // goto LABEL_708;
            }
            NativeSupport.raw(a1, v689, 1, String.class);
            v688 = env;
            if (MethodType.class == 0) {
                // goto LABEL_708;
            }
            NativeSupport.raw(a1, v689, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_669;
            }
            v696 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_669;
            }
            // goto LABEL_669;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_669;
            }
            v698 = env;
            if (self.findStatic == 0) {
                v735 = NativeSupport.raw(a1);
                // goto LABEL_709;
            }
            v895 = NativeSupport.raw(a1, aBxes);
            v907 = v686.findStatic();
            // label LABEL_669:
            v735 = NativeSupport.exceptionOccurred();
            // label LABEL_709:
            v58 = env;
            if (Pl.class == 0) {
                // goto LABEL_712;
            }
            if ((NativeSupport.raw(a1, v735, Pl.class)) == 0) {
                // goto LABEL_628;
            }
            // label LABEL_783:
            if (((int)(NativeSupport.raw(44225, v904))) == 0) {
                v833 = Object.lookup();
                return;
                v835 = new Class[3];
                v835[0] = MethodHandles.Lookup.class;
                v835[1] = String.class;
                v835[2] = MethodType.class;
                v842 = MethodType.methodType();
                return;
                v833.findStatic();
                return;
                v847 = new Class[3];
                v847[0] = Object.class;
                v847[1] = Long.TYPE;
                v847[2] = Long.TYPE;
                v856 = MethodType.methodType();
                v858 = new Object[3];
                v858[0] = v833;
                v858[1] = "P";
                v858[2] = v856;
                v904 = InternalUtil.invokeMethodHandle();
                v904 = InternalUtil.spreadOf();
                v864 = NewGlobalRef(v904);
                v904 = sub_46EF4360ED20(a1, 44225, v864);
            }
            v866 = new Object[3];
            v866[0] = v735;
            v871 = Long.valueOf();
            v866[1] = v871;
            v872 = Long.valueOf();
            v866[2] = v872;
            v876 = InternalUtil.invokeSpread();
            if (v876 == 0) {
                // label LABEL_823:
                return;
            }
            // label LABEL_99:
            v114 = env;
            // label LABEL_826:
            NativeSupport.raw(a1);
            return;
            v688 = env;
            if (Class.class == 0) {
                // goto LABEL_708;
            }
            v702 = NativeSupport.raw(a1, 3, Class.class, 0, v895, v696, InternalUtil.class);
            v688 = env;
            if (Object.class == 0) {
                // goto LABEL_708;
            }
            NativeSupport.raw(a1, v702, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_669;
            }
            v707 = env;
            if (Long.TYPE == 0) {
                v735 = NativeSupport.raw(a1);
                // goto LABEL_709;
            }
            v709 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v702[1] = v709;
            v702[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_669;
            }
            v712 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_669;
            }
            v688 = env;
            if (Object.class == 0) {
                // label LABEL_708:
                v735 = NativeSupport.raw(a1);
                // goto LABEL_709;
            }
            v714 = NativeSupport.raw(a1, 3, Object.class, 0, v702);
            v714[0] = v686;
            v714[1] = "\u00fc";
            v714[2] = v712;
            if (InternalUtil.class == 0) {
                // goto LABEL_669;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_669;
            }
            v904 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_669;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_669;
            }
            v904 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_669;
            }
            v720 = NewGlobalRef(v904);
            v904 = sub_46EF4360ED20(a1, 44215, v720);
        }
        v722 = env;
        if (Object.class == 0) {
            // goto LABEL_774;
        }
        v723 = NativeSupport.raw(a1, 3, Object.class, 0, v492);
        v723[0] = v876;
        if (Long.class == 0) {
            // goto LABEL_779;
        }
        if (Long.class == 0) {
            // goto LABEL_779;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_779;
        }
        v729 = Long.valueOf();
        v723[1] = v729;
        if (NativeSupport.hasException()) {
            // goto LABEL_669;
        }
        v730 = Long.valueOf();
        v723[2] = v730;
        if (NativeSupport.hasException()) {
            // goto LABEL_669;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_779;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_779;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_779;
        }
        v734 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_669;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_779;
        }
        // goto LABEL_718;
        v774 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_780;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_718:
        if (hM.class == 0) {
            // goto LABEL_779;
        }
        if (self.f == 0) {
            // goto LABEL_779;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_779;
        }
        if (((int)(NativeSupport.raw(44218, v904))) != 0) {
            // goto LABEL_750;
        }
        if (Object.class == 0) {
            // goto LABEL_779;
        }
        if (lookup == 0) {
            // goto LABEL_779;
        }
        v777 = Object.lookup();
        // goto LABEL_779;
        v722 = env;
        if (Class.class == 0) {
            // goto LABEL_774;
        }
        v779 = NativeSupport.raw(a1, 3, Class.class, 0);
        v722 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_774;
        }
        NativeSupport.raw(a1, v779, 0, MethodHandles.Lookup.class);
        v722 = env;
        if (String.class == 0) {
            // goto LABEL_774;
        }
        NativeSupport.raw(a1, v779, 1, String.class);
        v722 = env;
        if (MethodType.class == 0) {
            // goto LABEL_774;
        }
        NativeSupport.raw(a1, v779, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_779;
        }
        v786 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_779;
        }
        // goto LABEL_779;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_779;
        }
        v788 = env;
        if (self.findStatic == 0) {
            v829 = NativeSupport.raw(a1);
            // goto LABEL_781;
        }
        v897 = NativeSupport.raw(a1, aBxes);
        v907 = v777.findStatic();
        // goto LABEL_779;
        v722 = env;
        if (Class.class == 0) {
            // goto LABEL_774;
        }
        v792 = NativeSupport.raw(a1, 3, Class.class, 0, v897, v786, MethodHandles.Lookup.class);
        v722 = env;
        if (Object.class == 0) {
            // goto LABEL_774;
        }
        NativeSupport.raw(a1, v792, 0, Object.class);
        v774 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_780;
        }
        v798 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v792[1] = v798;
        v792[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_779;
        }
        v801 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_779;
        }
        v722 = env;
        if (Object.class == 0) {
            // goto LABEL_774;
        }
        v803 = NativeSupport.raw(a1, 3, Object.class, 0, v792);
        v803[0] = v777;
        v803[1] = "\u00fc";
        v803[2] = v801;
        if (InternalUtil.class == 0) {
            // goto LABEL_779;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_779;
        }
        v904 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_779;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_779;
        }
        v904 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_779;
        }
        v809 = NewGlobalRef(v904);
        v904 = sub_46EF4360ED20(a1, 44218, v809);
        // label LABEL_750:
        v722 = env;
        v811 = NativeSupport.raw(a1, 3, Object.class, 0);
        v811[0] = self.f;
        if (Long.class == 0) {
            // goto LABEL_779;
        }
        if (Long.class == 0) {
            // goto LABEL_779;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_779;
        }
        v817 = Long.valueOf();
        v811[1] = v817;
        if (NativeSupport.hasException()) {
            // goto LABEL_779;
        }
        v818 = Long.valueOf();
        v811[2] = v818;
        if (NativeSupport.hasException()) {
            // goto LABEL_779;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_779;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_779;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_779;
        }
        v822 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_779;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_779;
        }
        if (v734 != v822) {
            return;
        }
        if (Object.class == 0) {
            // goto LABEL_779;
        }
        // goto LABEL_779;
        if (Long.class == 0) {
            // goto LABEL_779;
        }
        if (Long.class == 0) {
            // goto LABEL_779;
        }
        v722 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_779;
        }
        v827 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hM.b ^ 0x5524D30B8CC[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_779;
        }
        if (hM.class == 0) {
            // goto LABEL_779;
        }
        if (self.i == 0) {
            // goto LABEL_779;
        }
        self.i(hM.b ^ 0x5524D30B8CC);
        return;
        // goto LABEL_779;
        v774 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_779;
        // label LABEL_780:
        v829 = NativeSupport.raw(a1);
        // label LABEL_781:
        v101 = env;
        if ((NativeSupport.raw(a1, v829, Pl.class)) != 0) {
            // goto LABEL_783;
        }
        // label LABEL_825:
        v114 = env;
        // goto LABEL_826;
        // label LABEL_824:
        NativeSupport.raw(a1);
        // goto LABEL_825;
        // label LABEL_774:
        v829 = NativeSupport.raw(a1);
        // goto LABEL_781;
        // label LABEL_779:
        v829 = NativeSupport.exceptionOccurred();
        // goto LABEL_781;
        // goto LABEL_610;
        // label LABEL_619:
        v680 = NativeSupport.raw(a1);
        // goto LABEL_611;
        // goto LABEL_596;
        // label LABEL_618:
        v504 = NativeSupport.raw(a1);
        // goto LABEL_597;
        // label LABEL_450:
        v504 = NativeSupport.exceptionOccurred();
        // label LABEL_597:
        v58 = env;
        if (Pl.class == 0) {
            // goto LABEL_712;
        }
        if ((NativeSupport.raw(a1, v504, Pl.class)) == 0) {
            // goto LABEL_628;
        }
        // goto LABEL_599;
        // label LABEL_617:
        v504 = NativeSupport.raw(a1);
        // goto LABEL_597;
        // label LABEL_610:
        v680 = NativeSupport.exceptionOccurred();
        // label LABEL_611:
        v101 = env;
        if (Pl.class == 0) {
            // goto LABEL_824;
        }
        if ((NativeSupport.raw(a1, v680, Pl.class)) == 0) {
            // goto LABEL_825;
        }
        // label LABEL_599:
        if (((int)(NativeSupport.raw(44214, v904))) == 0) {
            v740 = Object.lookup();
            return;
            v742 = new Class[3];
            v742[0] = MethodHandles.Lookup.class;
            v742[1] = String.class;
            v742[2] = MethodType.class;
            v749 = MethodType.methodType();
            return;
            v740.findStatic();
            return;
            v754 = new Class[3];
            v754[0] = Object.class;
            v754[1] = Long.TYPE;
            v754[2] = Long.TYPE;
            v763 = MethodType.methodType();
            v765 = new Object[3];
            v765[0] = v740;
            v765[1] = "P";
            v765[2] = v763;
            v904 = InternalUtil.invokeMethodHandle();
            v904 = InternalUtil.spreadOf();
            v771 = NewGlobalRef(v904);
            v904 = sub_46EF4360ED20(a1, 44214, v771);
        }
        v669 = new Object[3];
        v669[0] = v680;
        v674 = Long.valueOf();
        v669[1] = v674;
        v675 = Long.valueOf();
        v669[2] = v675;
        v679 = InternalUtil.invokeSpread();
        // goto LABEL_201;
        v56 = NativeSupport.raw(a1);
        v225 = env;
        if ((NativeSupport.raw(a1, v56, Pl.class)) == 0) {
            // goto LABEL_628;
        }
        // goto LABEL_599;
        // goto LABEL_627;
        // goto LABEL_492;
        // goto LABEL_455;
        // label LABEL_492:
        v542 = NativeSupport.exceptionOccurred();
        // label LABEL_493:
        v58 = env;
        if (Pl.class == 0) {
            // goto LABEL_712;
        }
        if ((NativeSupport.raw(a1, v542, Pl.class)) == 0) {
            // goto LABEL_628;
        }
        // goto LABEL_526;
        // label LABEL_455:
        v506 = NativeSupport.exceptionOccurred();
        // goto LABEL_524;
        v506 = NativeSupport.raw(a1);
        // label LABEL_524:
        v225 = env;
        if (Pl.class == 0) {
            // goto LABEL_627;
        }
        if ((NativeSupport.raw(a1, v506, Pl.class)) == 0) {
            // goto LABEL_628;
        }
        // label LABEL_526:
        if (((int)(NativeSupport.raw(44204, v904))) == 0) {
            v595 = Object.lookup();
            return;
            v597 = new Class[3];
            v597[0] = MethodHandles.Lookup.class;
            v597[1] = String.class;
            v597[2] = MethodType.class;
            v604 = MethodType.methodType();
            return;
            v595.findStatic();
            return;
            v609 = new Class[3];
            v609[0] = Object.class;
            v609[1] = Long.TYPE;
            v609[2] = Long.TYPE;
            v618 = MethodType.methodType();
            v620 = new Object[3];
            v620[0] = v595;
            v620[1] = "P";
            v620[2] = v618;
            v904 = InternalUtil.invokeMethodHandle();
            v904 = InternalUtil.spreadOf();
            v626 = NewGlobalRef(v904);
            v904 = sub_46EF4360ED20(a1, 44204, v626);
        }
        v583 = new Object[3];
        v583[0] = v506;
        v588 = Long.valueOf();
        v583[1] = v588;
        v589 = Long.valueOf();
        v583[2] = v589;
        v593 = InternalUtil.invokeSpread();
        // label LABEL_201:
        if (v593 != 0) {
            Throw();
            return;
        }
        // goto LABEL_823;
    }

    // native EA: 0x46ef3a582d50  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private float J(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v29;
            long v30;
            long v32;
            long v33;
            long v38;
            long v39;
            long v43;
            byte v45;
            long v47;
            long v52;
            long v54;
            long v57;
            long v63;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v89;
            long v90;
            long v92;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            long v111;
            long v116;
            long v117;
            long v119;
            long v122;
            byte v126;
            long v128;
            long v130;
            long v136;
            long v138;
            long v145;
            long v151;
            long v155;
            long v157;
            long v163;
            long v165;
            long v172;
            long v174;
            long v179;
            long v180;
            long v181;
            long v185;
            long v187;
            long v191;
            long v192;
            long v194;
            long v197;
            long v203;
            long v204;
            long v208;
            long v209;
            long v213;
            long v215;
            long v222;
            long v227;
            long v230;
            long v238;
            long v240;
            long v246;
            long v247;
            long v250;
            long v251;
            long v253;
            long v255;
            long v261;
            long v262;
            long v263;
            long v267;
            long v288;
            long v289;
            long v295;
            long v299;
            long v301;
            long v302;
            long v305;
            long v308;
            long v312;
            long v317;
            long v319;
            long v325;
            long v328;
            long v330;
            long v336;
            long v425;
            byte v427;
            long v432;
            long v437;
            long v438;
            long v442;
            long v446;
            long v448;
            long v455;
            long v463;
            long v466;
            long v475;
            long v477;
            long v483;
            long v489;
            long v502;
            long v504;
            long v506;

        if (arg0 == 0) {
            // goto LABEL_335;
        }
        if (arg0.length <= 0) {
            // goto LABEL_336;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_336;
        }
        if (arg0[0] == 0) {
            // label LABEL_335:
            // label LABEL_336:
            return 0.0f;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(44195, v502))) == 0) {
            v52 = Object.lookup();
            return 0.0f;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v63 = MethodType.methodType();
            v52.findStatic();
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v52;
            v80[1] = "P";
            v80[2] = v78;
            v502 = InternalUtil.invokeMethodHandle();
            v502 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v502);
            v502 = sub_46EF4360ED20(a1, 44195, v86);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        if (v27 == 0) {
            // goto LABEL_384;
        }
        if (self == 0) {
            v88 = env;
            if (NullPointerException.class == 0) {
                v90 = NativeSupport.raw(a1);
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_372;
                }
                if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                    v122 = env;
                    // goto LABEL_108;
                }
                // label LABEL_83:
                if (((int)(NativeSupport.raw(44202, v502))) != 0) {
                    // goto LABEL_84;
                }
                if (Object.class == 0) {
                    // goto LABEL_166;
                }
                if (lookup == 0) {
                    // goto LABEL_166;
                }
                v116 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                // goto LABEL_166;
                v95 = env;
                if (Class.class == 0) {
                    // goto LABEL_158;
                }
                v165 = NativeSupport.raw(a1, 3, Class.class, 0);
                v95 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_158;
                }
                NativeSupport.raw(a1, v165, 0, MethodHandles.Lookup.class);
                v95 = env;
                if (String.class == 0) {
                    // goto LABEL_158;
                }
                NativeSupport.raw(a1, v165, 1, String.class);
                v95 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_158;
                }
                NativeSupport.raw(a1, v165, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_166;
                }
                v172 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                // goto LABEL_166;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_166;
                }
                v174 = env;
                if (self.findStatic == 0) {
                    v110 = NativeSupport.raw(a1);
                    // goto LABEL_167;
                }
                v489 = NativeSupport.raw(a1, aBxes);
                v116.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                if (Pl.class == 0) {
                    // goto LABEL_319;
                }
                v179 = env;
                NativeSupport.raw(a1, v180, 0, v181);
                v185 = env;
                if (Long.TYPE != 0) {
                    v187 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v180[1] = v187;
                    v180[2] = Long.TYPE;
                    v191 = MethodType.methodType();
                    v288 = env;
                    if (Object.class == 0) {
                        v192 = NativeSupport.raw(a1);
                        // goto LABEL_231;
                    }
                    v289 = NativeSupport.raw(a1, 3, Object.class, 0, v180);
                    v289[0] = v116;
                    v289[1] = "P";
                    v289[2] = v191;
                    v502 = InternalUtil.invokeMethodHandle();
                    v502 = InternalUtil.spreadOf();
                    v295 = NewGlobalRef(v502);
                    v502 = sub_46EF4360ED20(a1, 44202, v295);
                    // label LABEL_84:
                    v95 = env;
                    v96 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v96[0] = v90;
                    v102 = Long.valueOf();
                    v96[1] = v102;
                    v103 = Long.valueOf();
                    v96[2] = v103;
                    v107 = InternalUtil.invokeSpread();
                    v109 = env;
                    if (NativeSupport.hasException()) {
                        v110 = NativeSupport.raw(a1);
                        // label LABEL_167:
                        v119 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_339;
                        }
                        v126 = NativeSupport.raw(a1, v110, Pl.class);
                        // goto LABEL_169;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v107 != 0) {
                            Throw(v107);
                        } else {
                            v194 = env;
                            if (NullPointerException.class == 0) {
                                v110 = NativeSupport.raw(a1);
                                // goto LABEL_167;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_166:
                    v110 = NativeSupport.exceptionOccurred();
                    // goto LABEL_167;
                    // label LABEL_158:
                    v110 = NativeSupport.raw(a1);
                    // goto LABEL_167;
                    v192 = NativeSupport.exceptionOccurred();
                } else {
                    v192 = NativeSupport.raw(a1);
                }
                // label LABEL_231:
                v111 = env;
                // label LABEL_96:
                if ((NativeSupport.raw(a1, v192, Pl.class)) == 0) {
                    // goto LABEL_373;
                }
                // goto LABEL_170;
                v247 = NativeSupport.exceptionOccurred();
                v122 = env;
                // label LABEL_108:
                v126 = NativeSupport.raw(a1, v247, Pl.class);
                // label LABEL_169:
                if (v126 == 0) {
                    // goto LABEL_373;
                }
                // label LABEL_170:
                if (((int)(NativeSupport.raw(44205, v502))) == 0) {
                    v213 = Object.lookup();
                    return 0.0f;
                    v215 = new Class[3];
                    v215[0] = MethodHandles.Lookup.class;
                    v215[1] = String.class;
                    v215[2] = MethodType.class;
                    v222 = MethodType.methodType();
                    return 0.0f;
                    v213.findStatic();
                    return 0.0f;
                    v227 = new Class[3];
                    v230 = env;
                    NativeSupport.raw(a1, v227, 0, Object.class);
                    v227[1] = Long.TYPE;
                    v227[2] = Long.TYPE;
                    v238 = MethodType.methodType();
                    v240 = new Object[3];
                    v240[0] = v213;
                    v240[1] = "P";
                    v240[2] = v238;
                    v502 = InternalUtil.invokeMethodHandle();
                    v502 = InternalUtil.spreadOf();
                    v246 = NewGlobalRef(v502);
                    v502 = sub_46EF4360ED20(a1, 44205, v246);
                }
                v197 = new Object[3];
                v197[0] = v247;
                v203 = Long.valueOf();
                v197[1] = v203;
                v204 = Long.valueOf();
                v197[2] = v204;
                v208 = InternalUtil.invokeSpread();
                if (v208 != 0) {
                    // label LABEL_181:
                    v209 = env;
                    // label LABEL_374:
                    NativeSupport.raw(a1, v208);
                    return 0.0f;
                }
                // goto LABEL_335;
                return 0.0f;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
        }
        if (hM.class == 0) {
            // goto LABEL_80;
        }
        v29 = env;
        if (self.q == 0) {
            // goto LABEL_138;
        }
        v30 = NativeSupport.raw(a1, self, self.q);
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (((int)(NativeSupport.raw(44201, v502))) != 0) {
            // goto LABEL_30;
        }
        if (Object.class == 0) {
            // goto LABEL_80;
        }
        if (lookup == 0) {
            // goto LABEL_80;
        }
        v128 = Object.lookup();
        // goto LABEL_80;
        v32 = env;
        if (Class.class == 0) {
            // goto LABEL_159;
        }
        v130 = NativeSupport.raw(a1, 3, Class.class, 0);
        v32 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_159;
        }
        NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
        v32 = env;
        if (String.class == 0) {
            // goto LABEL_159;
        }
        NativeSupport.raw(a1, v130, 1, String.class);
        v32 = env;
        if (MethodType.class == 0) {
            // goto LABEL_159;
        }
        NativeSupport.raw(a1, v130, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_80;
        }
        v136 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        // goto LABEL_80;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_80;
        }
        v138 = env;
        if (self.findStatic == 0) {
            v89 = NativeSupport.raw(a1);
            // label LABEL_81:
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_372;
            }
            if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                v111 = env;
                // goto LABEL_96;
            }
            // goto LABEL_83;
        }
        NativeSupport.raw(a1, aBxes);
        v128.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (Boolean.class == 0) {
            // goto LABEL_80;
        }
        v29 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_138:
            v89 = NativeSupport.raw(a1);
            // goto LABEL_81;
        }
        v504 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v32 = env;
        if (Class.class == 0) {
            // goto LABEL_159;
        }
        v145 = NativeSupport.raw(a1, 3, Class.class, 0);
        v32 = env;
        if (Object.class == 0) {
            // goto LABEL_159;
        }
        NativeSupport.raw(a1, v145, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_80:
            v89 = NativeSupport.exceptionOccurred();
            // goto LABEL_81;
        }
        v29 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_138;
        }
        v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v145[1] = v151;
        v145[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_80;
        }
        v155 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v32 = env;
        if (Object.class == 0) {
            // goto LABEL_159;
        }
        v157 = NativeSupport.raw(a1, 3, Object.class, 0, v145, v136);
        v157[0] = v128;
        v157[1] = "\u00fc";
        v157[2] = v155;
        if (InternalUtil.class == 0) {
            // goto LABEL_80;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_80;
        }
        v502 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_80;
        }
        v502 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v163 = NewGlobalRef(v502);
        v502 = sub_46EF4360ED20(a1, 44201, v163);
        // label LABEL_30:
        v32 = env;
        if (Object.class == 0) {
            // label LABEL_159:
            v89 = NativeSupport.raw(a1);
            // goto LABEL_81;
        }
        v33 = NativeSupport.raw(a1, 3, Object.class, 0);
        v33[0] = v30;
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_80;
        }
        v38 = Long.valueOf();
        v33[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v39 = Long.valueOf();
        v33[2] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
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
        v43 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (Boolean.class == 0) {
            // goto LABEL_80;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_80;
        }
        v45 = v43.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (v45 != 0) {
            // goto LABEL_45;
            v47 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_45:
            v47 = env;
            NativeSupport.raw(a1, self, self.E);
            return 0.0f;
            // goto LABEL_101;
            // label LABEL_232:
            v117 = NativeSupport.raw(a1);
            // label LABEL_102:
            v119 = env;
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                // goto LABEL_373;
            }
            // goto LABEL_170;
            // goto LABEL_339;
            // label LABEL_101:
            v117 = NativeSupport.exceptionOccurred();
            // goto LABEL_102;
        }
        if (self == 0) {
            v250 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_236;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
        }
        if (hM.class == 0) {
            // goto LABEL_235;
        }
        v250 = env;
        if (self.D == 0) {
            // label LABEL_236:
            v267 = NativeSupport.raw(a1);
            // goto LABEL_237;
        }
        v251 = NativeSupport.raw(a1, self, self.D);
        if (NativeSupport.hasException()) {
            // goto LABEL_235;
        }
        if (((int)(NativeSupport.raw(44206, v502))) != 0) {
            // goto LABEL_219;
        }
        if (Object.class == 0) {
            // goto LABEL_235;
        }
        if (lookup == 0) {
            // goto LABEL_235;
        }
        v299 = Object.lookup();
        // goto LABEL_235;
        v301 = env;
        if (Class.class == 0) {
            // goto LABEL_375;
        }
        v302 = NativeSupport.raw(a1, 3, Class.class, 0);
        v301 = env;
        // label LABEL_375:
        v267 = NativeSupport.raw(a1);
        // goto LABEL_237;
        NativeSupport.raw(a1, MethodType.methodType, 2, v305);
        // label LABEL_235:
        v267 = NativeSupport.exceptionOccurred();
        // goto LABEL_237;
        v312 = env;
        if (self.findStatic == 0) {
            v267 = NativeSupport.raw(a1);
            // label LABEL_237:
            v92 = env;
            if ((NativeSupport.raw(a1, v267, Pl.class)) == 0) {
                if ((v267 instanceof Pl) == 0) {
                    // goto LABEL_373;
                }
                // goto LABEL_324;
            }
            // goto LABEL_239;
            // label LABEL_372:
            NativeSupport.raw(a1);
            // goto LABEL_373;
        }
        NativeSupport.raw(a1, aBxes);
        v504 = v299.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (Boolean.class == 0) {
            // goto LABEL_225;
        }
        v317 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_439;
        }
        v506 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v253 = env;
        if (Class.class == 0) {
            // goto LABEL_368;
        }
        v319 = NativeSupport.raw(a1, 3, Class.class, 0);
        v253 = env;
        if (Object.class == 0) {
            // goto LABEL_368;
        }
        NativeSupport.raw(a1, v319, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_225:
            v263 = NativeSupport.exceptionOccurred();
            // goto LABEL_369;
        }
        v317 = env;
        v325 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v319[1] = v325;
        v319[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_225;
        }
        v328 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v253 = env;
        if (Object.class == 0) {
            // goto LABEL_368;
        }
        v330 = NativeSupport.raw(a1, 3, Object.class, 0, v319, v308);
        v330[0] = v299;
        v330[1] = "\u00fc";
        v330[2] = v328;
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_225;
        }
        v502 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_225;
        }
        v502 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v336 = NewGlobalRef(v502);
        v502 = sub_46EF4360ED20(a1, 44206, v336);
        // label LABEL_219:
        v253 = env;
        if (Object.class == 0) {
            // label LABEL_368:
            v263 = NativeSupport.raw(a1);
            // goto LABEL_369;
        }
        v255 = NativeSupport.raw(a1, 3, Object.class, 0);
        v255[0] = v251;
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_225;
        }
        v261 = Long.valueOf();
        v255[1] = v261;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v262 = Long.valueOf();
        v255[2] = v262;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_225;
        }
        v425 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (Boolean.class == 0) {
            // goto LABEL_225;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_225;
        }
        v427 = v425.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (v427 == 0) {
            return 0.0f;
        }
        // label LABEL_384:
        if (((int)(NativeSupport.raw(44213, v502))) == 0) {
            v446 = Object.lookup();
            return 0.0f;
            v448 = new Class[3];
            v448[0] = MethodHandles.Lookup.class;
            v448[1] = String.class;
            v448[2] = MethodType.class;
            v455 = MethodType.methodType();
            return 0.0f;
            v446.findStatic();
            v463 = new Class[3];
            v466 = env;
            NativeSupport.raw(a1, v463, 0, Object.class);
            v463[1] = Long.TYPE;
            v463[2] = Long.TYPE;
            v475 = MethodType.methodType();
            v477 = new Object[3];
            v477[0] = v446;
            v477[1] = "\u00fc";
            v477[2] = v475;
            v502 = InternalUtil.invokeMethodHandle();
            v502 = InternalUtil.spreadOf();
            v483 = NewGlobalRef(v502);
            v502 = sub_46EF4360ED20(a1, 44213, v483);
        }
        v432 = new Object[3];
        v432[0] = self.I;
        v437 = Long.valueOf();
        v432[1] = v437;
        v438 = Long.valueOf();
        v432[2] = v438;
        v442 = InternalUtil.invokeSpread();
        v442.floatValue();
    }

    // native EA: 0x46ef3a587ff0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void i(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            int v30;
            long v35;
            long v40;
            long v41;
            long v45;
            long v49;
            double v50;
            long v54;
            double v55;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v101;
            long v103;
            long v106;
            long v111;
            long v120;
            long v123;
            long v131;
            long v133;
            long v139;
            long v142;
            double v143;
            long v146;
            long v148;
            long v151;
            long v152;
            long v158;
            long v162;
            long v169;
            long v175;
            long v178;
            long v180;
            long v186;
            long v189;
            long v195;
            long v196;
            long v200;
            long v205;
            long v206;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v219;
            long v220;
            long v226;
            long v227;
            long v231;
            long v233;
            long v234;
            long v236;
            long v238;
            long v239;
            long v245;
            long v246;
            long v250;
            long v252;
            long v253;
            long v255;
            long v257;
            long v258;
            byte v261;
            long v263;
            long v266;
            long v273;
            long v275;
            long v282;
            long v283;
            long v288;
            long v290;
            long v293;
            long v295;
            long v301;
            byte v303;
            long v305;
            long v311;
            long v312;
            long v316;
            long v319;
            long v321;
            long v328;
            long v334;
            long v343;
            long v345;
            long v351;
            long v353;
            long v356;
            long v360;
            long v362;
            long v368;
            long v369;
            long v374;
            long v376;
            long v379;
            long v381;
            long v387;
            long v389;
            long v393;
            long v395;
            long v398;
            long v404;
            long v405;
            long v411;
            long v413;
            long v419;
            long v424;
            long v433;
            long v435;
            long v441;
            long v447;
            long v449;
            long v451;
            long v455;
            long v461;
            long v462;
            long v467;
            long v469;
            long v476;
            long v482;
            long v491;
            long v493;
            long v499;
            long v501;
            long v504;
            long v511;
            long v512;
            long v513;
            long v516;

        if (arg0 == 0) {
            // goto LABEL_70;
        }
        if (arg0.length <= 0) {
            // goto LABEL_70;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_70:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_303:
            return;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(44216, v511))) == 0) {
            v63 = Object.lookup();
            return;
            v65 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v73 = MethodType.methodType();
            v63.findStatic();
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v63;
            v91[1] = "P";
            v91[2] = v89;
            v511 = InternalUtil.invokeMethodHandle();
            v511 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v511);
            v511 = sub_46EF4360ED20(a1, 44216, v97);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ hM.b;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.intValue();
        if (((int)(NativeSupport.raw(44217, v511))) == 0) {
            v101 = Object.lookup();
            return;
            v103 = new Class[3];
            v106 = env;
            NativeSupport.raw(a1, v103, 0, MethodHandles.Lookup.class);
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v111 = MethodType.methodType();
            v101.findStatic();
            v120 = new Class[3];
            v123 = env;
            NativeSupport.raw(a1, v120, 0, Object.class);
            v120[1] = Long.TYPE;
            v120[2] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v101;
            v133[1] = "\u00fc";
            v133[2] = v131;
            v511 = InternalUtil.invokeMethodHandle();
            v511 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v511);
            v511 = sub_46EF4360ED20(a1, 44217, v139);
        }
        v35 = new Object[3];
        v35[0] = self.R;
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        v45.floatValue();
        self.E = arg0;
        if (v30 != 0) {
            // goto LABEL_48;
        }
        if (self == 0) {
            v142 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
        }
        if (hM.class == 0) {
            v213 = NativeSupport.exceptionOccurred();
            // label LABEL_215:
            v211 = env;
            if ((NativeSupport.raw(a1, v213, Pl.class)) == 0) {
                v258 = env;
                // label LABEL_254:
                v261 = NativeSupport.raw(a1, v213, Pl.class);
                // label LABEL_464:
                if (v261 == 0) {
                    // goto LABEL_478;
                }
                // goto LABEL_465;
            }
            // label LABEL_217:
            if (((int)(NativeSupport.raw(44220, v511))) != 0) {
                // goto LABEL_218;
            }
            if (Object.class == 0) {
                // goto LABEL_252;
            }
            if (lookup == 0) {
                // goto LABEL_252;
            }
            v257 = Object.lookup();
            // goto LABEL_252;
            v219 = env;
            if (Class.class == 0) {
                // goto LABEL_361;
            }
            v353 = NativeSupport.raw(a1, 3, Class.class, 0);
            v219 = env;
            // label LABEL_361:
            v234 = NativeSupport.raw(a1);
            // goto LABEL_462;
            NativeSupport.raw(a1, v353, 2, v356);
            if (methodType == 0) {
                // goto LABEL_252;
            }
            v360 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_252;
            }
            // goto LABEL_252;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_252;
            }
            v362 = env;
            if (self.findStatic == 0) {
                v234 = NativeSupport.raw(a1);
                // goto LABEL_462;
            }
            v504 = NativeSupport.raw(a1, aBxes);
            v513 = v257.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_252;
            }
            if (Pl.class == 0) {
                // goto LABEL_445;
            }
            v368 = env;
            v369 = NativeSupport.raw(a1, 3, Class.class, 0, v504, v360);
            v368 = env;
            NativeSupport.raw(a1, v369, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_360;
            }
            v374 = env;
            if (Long.TYPE == 0) {
                v387 = NativeSupport.raw(a1);
                // goto LABEL_455;
            }
            v376 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v369[1] = v376;
            v369[2] = Long.TYPE;
            // label LABEL_360:
            // label LABEL_455:
            v258 = env;
            // goto LABEL_254;
            v368 = env;
            v381 = NativeSupport.raw(a1, 3, Object.class, 0, v369);
            v381[0] = v257;
            v381[1] = "P";
            v381[2] = v379;
            v511 = InternalUtil.invokeMethodHandle();
            v511 = InternalUtil.spreadOf();
            v449 = NewGlobalRef(v511);
            v511 = sub_46EF4360ED20(a1, 44220, v449);
            // label LABEL_218:
            v219 = env;
            v220 = NativeSupport.raw(a1, 3, Object.class, 0);
            v220[0] = v387;
            v226 = Long.valueOf();
            v220[1] = v226;
            v227 = Long.valueOf();
            v220[2] = v227;
            v231 = InternalUtil.invokeSpread();
            v233 = env;
            if (NativeSupport.hasException()) {
                v234 = NativeSupport.raw(a1);
                // label LABEL_462:
                v215 = env;
                if (Pl.class == 0) {
                    // goto LABEL_477;
                }
                v261 = NativeSupport.raw(a1, v234, Pl.class);
                // goto LABEL_464;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v231 != 0) {
                    Throw(v231);
                } else {
                    v146 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_461;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_252:
            v234 = NativeSupport.exceptionOccurred();
            // goto LABEL_462;
            // goto LABEL_361;
            // goto LABEL_360;
            v387 = NativeSupport.raw(a1);
            // goto LABEL_455;
            // label LABEL_248:
            NativeSupport.raw(a1);
            // goto LABEL_478;
        }
        v142 = env;
        v143 = double(a1, self, self.E);
        if (v143 != 0.0) {
            // goto LABEL_48;
        }
        // goto LABEL_143;
        v146 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        // label LABEL_143:
        v146 = env;
        NativeSupport.raw(a1, self, self.E);
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        // label LABEL_147:
        v148 = env;
        if (self.R == 0) {
            // goto LABEL_428;
        }
        v513 = NativeSupport.raw(a1, self, self.R);
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        if (((int)(NativeSupport.raw(44249, v511))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_364;
            }
            if (lookup == 0) {
                // goto LABEL_364;
            }
            v512 = Object.lookup();
            // goto LABEL_364;
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
            v151 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
            v151 = env;
            if (String.class == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, v152, 1, String.class);
            v151 = env;
            if (MethodType.class == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, v152, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_364;
            }
            v158 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (hM.class == 0) {
                // goto LABEL_364;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_364;
            }
            v162 = env;
            if (self.findStatic == 0) {
                v389 = NativeSupport.raw(a1);
                // goto LABEL_365;
            }
            NativeSupport.raw(a1, aBxes);
            v512 = v512.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (Float.class == 0) {
                // goto LABEL_364;
            }
            v148 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_428;
            }
            v516 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v169 = NativeSupport.raw(a1, 3, Class.class, 0);
            v151 = env;
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, v169, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_364;
            }
            v148 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_428;
            }
            v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v169[1] = v175;
            v169[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_364;
            }
            v178 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v151 = env;
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            v180 = NativeSupport.raw(a1, 3, Object.class, 0, v169, v158);
            v180[0] = v512;
            v180[1] = "\u00fc";
            v180[2] = v178;
            if (InternalUtil.class == 0) {
                // goto LABEL_364;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_364;
            }
            v511 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_364;
            }
            v511 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_364;
            }
            v186 = NewGlobalRef(v511);
            v511 = sub_46EF4360ED20(a1, 44249, v186);
        }
        v151 = env;
        v189 = NativeSupport.raw(a1, 3, Object.class, 0);
        v189[0] = v513;
        v195 = Long.valueOf();
        v189[1] = v195;
        v196 = Long.valueOf();
        v189[2] = v196;
        v200 = InternalUtil.invokeSpread();
        v200.floatValue();
        // goto LABEL_195;
        v148 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_428;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_195:
        v148 = env;
        NativeSupport.raw(a1, self, self.E);
        // label LABEL_48:
        if (self == 0) {
            v205 = env;
            if (NullPointerException.class == 0) {
                v207 = NativeSupport.raw(a1);
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_201;
            }
        }
        v49 = env;
        if (self.E == 0) {
            v206 = NativeSupport.raw(a1);
            // goto LABEL_211;
        }
        v50 = double(a1, self, self.E);
        if ((v23 < 0) || (v30 != 0)) {
            // label LABEL_60:
            if (v50 < (-180.0)) {
                self.E = arg0;
            }
            return;
        }
        if (v50 <= 180.0) {
            // goto LABEL_55;
        }
        if (self == 0) {
            v263 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_432;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
        }
        if (hM.class == 0) {
            // goto LABEL_376;
        }
        v263 = env;
        NativeSupport.raw(a1, self, self.E);
        if (NativeSupport.hasException()) {
            // goto LABEL_376;
        }
        // goto LABEL_261;
        v263 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_261:
        self.E = arg0;
        // label LABEL_55:
        // goto LABEL_56;
        v54 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_377;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_56:
        v54 = env;
        v55 = double(a1, self, self.E);
        // goto LABEL_60;
        // goto LABEL_373;
        // label LABEL_377:
        v393 = NativeSupport.raw(a1);
        // label LABEL_378:
        v215 = env;
        if ((NativeSupport.raw(a1, v393, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(44254, v511))) == 0) {
                v411 = Object.lookup();
                return;
                v413 = new Class[3];
                v413[0] = MethodHandles.Lookup.class;
                v413[1] = String.class;
                v413[2] = MethodType.class;
                v419 = MethodType.methodType();
                return;
                v513 = v411.findStatic();
                return;
                v424 = new Class[3];
                v424[0] = Object.class;
                v424[1] = Long.TYPE;
                v424[2] = Long.TYPE;
                v433 = MethodType.methodType();
                v435 = new Object[3];
                v435[0] = v411;
                v435[1] = "P";
                v435[2] = v433;
                v511 = InternalUtil.invokeMethodHandle();
                v511 = InternalUtil.spreadOf();
                v441 = NewGlobalRef(v511);
                v511 = sub_46EF4360ED20(a1, 44254, v441);
            }
            v398 = new Object[3];
            v398[0] = v393;
            v404 = Long.valueOf();
            v398[1] = v404;
            v405 = Long.valueOf();
            v398[2] = v405;
            v316 = InternalUtil.invokeSpread();
            if (v316 == 0) {
                // label LABEL_509:
                return;
            }
            // goto LABEL_446;
        }
        // label LABEL_478:
        Throw(v393);
        return;
        // label LABEL_477:
        NativeSupport.raw(a1);
        // goto LABEL_478;
        // label LABEL_373:
        v393 = NativeSupport.exceptionOccurred();
        // goto LABEL_378;
        // label LABEL_376:
        v395 = NativeSupport.exceptionOccurred();
        // label LABEL_433:
        v215 = env;
        if (Pl.class == 0) {
            // goto LABEL_477;
        }
        if ((NativeSupport.raw(a1, v395, Pl.class)) == 0) {
            // goto LABEL_478;
        }
        // goto LABEL_292;
        // label LABEL_432:
        v395 = NativeSupport.raw(a1);
        // goto LABEL_433;
        // label LABEL_201:
        v206 = NativeSupport.exceptionOccurred();
        // label LABEL_211:
        v215 = env;
        if (Pl.class == 0) {
            // goto LABEL_477;
        }
        if ((NativeSupport.raw(a1, v206, Pl.class)) == 0) {
            // goto LABEL_478;
        }
        // goto LABEL_232;
        v207 = NativeSupport.exceptionOccurred();
        // label LABEL_230:
        v236 = env;
        if (Pl.class == 0) {
            // goto LABEL_306;
        }
        if ((NativeSupport.raw(a1, v207, Pl.class)) == 0) {
            // goto LABEL_478;
        }
        // label LABEL_232:
        if (((int)(NativeSupport.raw(44251, v511))) != 0) {
            // goto LABEL_233;
        }
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        if (lookup == 0) {
            // goto LABEL_247;
        }
        v255 = Object.lookup();
        // goto LABEL_247;
        v238 = env;
        if (Class.class == 0) {
            // goto LABEL_288;
        }
        v266 = NativeSupport.raw(a1, 3, Class.class, 0);
        v238 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_288;
        }
        NativeSupport.raw(a1, v266, 0, MethodHandles.Lookup.class);
        v238 = env;
        if (String.class == 0) {
            // goto LABEL_288;
        }
        NativeSupport.raw(a1, v266, 1, String.class);
        v238 = env;
        if (MethodType.class == 0) {
            // goto LABEL_288;
        }
        NativeSupport.raw(a1, v266, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_247;
        }
        v273 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_247;
        }
        // goto LABEL_247;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_247;
        }
        v275 = env;
        if (self.findStatic == 0) {
            v253 = NativeSupport.raw(a1);
            // goto LABEL_289;
        }
        v501 = NativeSupport.raw(a1, aBxes);
        v513 = v255.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_247:
            v253 = NativeSupport.exceptionOccurred();
            // goto LABEL_289;
        }
        v282 = env;
        v283 = NativeSupport.raw(a1, 3, Class.class, 0, v501, v273);
        v282 = env;
        NativeSupport.raw(a1, v283, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_287;
        }
        v288 = env;
        if (Long.TYPE == 0) {
            v301 = NativeSupport.raw(a1);
            // goto LABEL_449;
        }
        v290 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v283[1] = v290;
        v283[2] = Long.TYPE;
        // label LABEL_287:
        // label LABEL_449:
        v303 = v301 instanceof Pl;
        // label LABEL_291:
        if (v303 == 0) {
            // goto LABEL_478;
        }
        // label LABEL_292:
        if (((int)(NativeSupport.raw(44253, v511))) == 0) {
            v319 = Object.lookup();
            return;
            v321 = new Class[3];
            v321[0] = MethodHandles.Lookup.class;
            v321[1] = String.class;
            v321[2] = MethodType.class;
            v328 = MethodType.methodType();
            return;
            v513 = v319.findStatic();
            return;
            v334 = new Class[3];
            v334[0] = Object.class;
            v334[1] = Long.TYPE;
            v334[2] = Long.TYPE;
            v343 = MethodType.methodType();
            v345 = new Object[3];
            v345[0] = v319;
            v345[1] = "P";
            v345[2] = v343;
            v511 = InternalUtil.invokeMethodHandle();
            v511 = InternalUtil.spreadOf();
            v351 = NewGlobalRef(v511);
            v511 = sub_46EF4360ED20(a1, 44253, v351);
        }
        v305 = new Object[3];
        v305[0] = v301;
        v311 = Long.valueOf();
        v305[1] = v311;
        v312 = Long.valueOf();
        v305[2] = v312;
        v316 = InternalUtil.invokeSpread();
        if (v316 != 0) {
            // goto LABEL_446;
        }
        // goto LABEL_303;
        v282 = env;
        v295 = NativeSupport.raw(a1, 3, Object.class, 0, v283);
        v295[0] = v319;
        v295[1] = "P";
        v295[2] = v293;
        v511 = InternalUtil.invokeMethodHandle();
        v511 = InternalUtil.spreadOf();
        v447 = NewGlobalRef(v511);
        v511 = sub_46EF4360ED20(a1, 44251, v447);
        // label LABEL_233:
        v238 = env;
        v239 = NativeSupport.raw(a1, 3, Object.class, 0);
        v239[0] = v301;
        if (Long.class == 0) {
            // goto LABEL_247;
        }
        if (Long.class == 0) {
            // goto LABEL_247;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_247;
        }
        v245 = Long.valueOf();
        v239[1] = v245;
        if (NativeSupport.hasException()) {
            // goto LABEL_247;
        }
        v246 = Long.valueOf();
        v239[2] = v246;
        if (NativeSupport.hasException()) {
            // goto LABEL_247;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_247;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_247;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_247;
        }
        v250 = InternalUtil.invokeSpread();
        v252 = env;
        if (NativeSupport.hasException()) {
            v253 = NativeSupport.raw(a1);
            // goto LABEL_289;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_247;
        }
        if (v250 != 0) {
            Throw(v250);
            // goto LABEL_247;
        }
        v451 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_247;
        v253 = NativeSupport.raw(a1);
        // label LABEL_289:
        v236 = env;
        v303 = NativeSupport.raw(a1, v253, Pl.class);
        // goto LABEL_291;
        // label LABEL_306:
        NativeSupport.raw(a1);
        // goto LABEL_478;
        // label LABEL_288:
        v253 = NativeSupport.raw(a1);
        // goto LABEL_289;
        // goto LABEL_287;
        v301 = NativeSupport.raw(a1);
        // goto LABEL_449;
        // label LABEL_445:
        v316 = NativeSupport.exceptionOccurred();
        // goto LABEL_446;
        // goto LABEL_364;
        // label LABEL_428:
        v389 = NativeSupport.raw(a1);
        // goto LABEL_365;
        // label LABEL_364:
        v389 = NativeSupport.exceptionOccurred();
        // label LABEL_365:
        v236 = env;
        if (Pl.class == 0) {
            // goto LABEL_306;
        }
        if ((NativeSupport.raw(a1, v389, Pl.class)) == 0) {
            // goto LABEL_478;
        }
        // label LABEL_465:
        if (((int)(NativeSupport.raw(44250, v511))) == 0) {
            v467 = Object.lookup();
            return;
            v469 = new Class[3];
            v469[0] = MethodHandles.Lookup.class;
            v469[1] = String.class;
            v469[2] = MethodType.class;
            v476 = MethodType.methodType();
            return;
            v513 = v467.findStatic();
            return;
            v482 = new Class[3];
            v482[0] = Object.class;
            v482[1] = Long.TYPE;
            v482[2] = Long.TYPE;
            v491 = MethodType.methodType();
            v493 = new Object[3];
            v493[0] = v467;
            v493[1] = "P";
            v493[2] = v491;
            v511 = InternalUtil.invokeMethodHandle();
            v511 = InternalUtil.spreadOf();
            v499 = NewGlobalRef(v511);
            v511 = sub_46EF4360ED20(a1, 44250, v499);
        }
        v455 = new Object[3];
        v455[0] = v389;
        v461 = Long.valueOf();
        v455[1] = v461;
        v462 = Long.valueOf();
        v455[2] = v462;
        v316 = InternalUtil.invokeSpread();
        if (v316 == 0) {
            // goto LABEL_509;
        }
        // label LABEL_446:
        Throw(v316);
        return;
        // label LABEL_440:
        v389 = NativeSupport.raw(a1);
        // goto LABEL_365;
        v146 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_364;
        }
        // goto LABEL_147;
        // goto LABEL_461;
        // goto LABEL_252;
        // label LABEL_461:
        v234 = NativeSupport.raw(a1);
        // goto LABEL_462;
        // label LABEL_205:
        v209 = NativeSupport.exceptionOccurred();
        v211 = env;
        if ((NativeSupport.raw(a1, v209, Pl.class)) == 0) {
            if ((v209 instanceof Pl) == 0) {
                // goto LABEL_478;
            }
            // goto LABEL_465;
        }
        // goto LABEL_217;
        // goto LABEL_248;
        // label LABEL_209:
        v213 = NativeSupport.raw(a1);
        // goto LABEL_215;
    }

    // native EA: 0x46ef3a58da20  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void w(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck
        return arg1;
    }

    // native EA: 0x46ef3a5a1c00  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean c(Object[] arg0) {
            byte v7;
            long v20;
            long v25;
            long v26;
            long v30;
            long v33;
            long v38;
            long v39;
            long v43;
            long v48;
            long v54;
            long v55;
            long v59;
            long v62;
            long v64;
            long v67;
            long v72;
            long v81;
            long v84;
            long v92;
            long v94;
            long v100;
            long v103;
            long v106;
            long v111;
            long v117;
            long v123;
            long v126;
            long v128;
            long v132;
            long v135;
            long v138;
            long v143;
            long v149;
            long v152;
            long v161;
            long v163;
            long v169;
            long v176;
            long v178;
            long v179;

        if (arg0 == 0) {
            // goto LABEL_14;
        }
        if (arg0.length <= 0) {
            // label LABEL_13:
            // goto LABEL_15;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_19:
            // label LABEL_15:
            return false;
        }
        if (arg0[0] == 0) {
            // label LABEL_14:
            // goto LABEL_15;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_13;
        }
        if ((arg0[1] instanceof CP) == 0) {
            // goto LABEL_61;
        }
        if (((int)(NativeSupport.raw(44239, v176))) == 0) {
            v62 = Object.lookup();
            return false;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v72 = MethodType.methodType();
            v62.findStatic();
            v81 = new Class[3];
            v84 = env;
            NativeSupport.raw(a1, v81, 0, Object.class);
            v81[1] = Long.TYPE;
            v81[2] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v62;
            v94[1] = "P";
            v94[2] = v92;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 44239, v100);
        }
        v20 = new Object[3];
        v20[0] = arg0[1];
        v25 = Long.valueOf();
        v20[1] = v25;
        v26 = Long.valueOf();
        v20[2] = v26;
        v30 = InternalUtil.invokeSpread();
        v30.booleanValue();
        if (((int)(NativeSupport.raw(44240, v176))) == 0) {
            v179 = Object.lookup();
            return false;
            v103 = new Class[3];
            v106 = env;
            NativeSupport.raw(a1, v103, 0, MethodHandles.Lookup.class);
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v111 = MethodType.methodType();
            return false;
            v178 = v179.findStatic();
            v117 = new Class[2];
            v123 = GetStaticObjectField(Long.class);
            v117[0] = v123;
            v117[1] = Long.TYPE;
            v126 = MethodType.methodType();
            v128 = new Object[3];
            v128[0] = v179;
            v128[1] = "P";
            v128[2] = v126;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 44240, v132);
        }
        v33 = new Object[2];
        v38 = Long.valueOf();
        v33[0] = v38;
        v39 = Long.valueOf();
        v33[1] = v39;
        v43 = InternalUtil.invokeSpread();
        v43.intValue();
        if (arg0.length <= 2) {
            // goto LABEL_13;
        }
        if ((arg0[2] instanceof CP) == 0) {
            // label LABEL_61:
            // goto LABEL_19;
        }
        if (((int)(NativeSupport.raw(44241, v176))) == 0) {
            v179 = Object.lookup();
            return false;
            v135 = new Class[3];
            v138 = env;
            NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v143 = MethodType.methodType();
            return false;
            v178 = v179.findStatic();
            v149 = new Class[3];
            v152 = env;
            NativeSupport.raw(a1, v149, 0, Object.class);
            v149[1] = Long.TYPE;
            v149[2] = Long.TYPE;
            v161 = MethodType.methodType();
            v163 = new Object[3];
            v163[0] = v179;
            v163[1] = "P";
            v163[2] = v161;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 44241, v169);
        }
        v48 = new Object[3];
        v48[0] = arg0[2];
        v54 = Long.valueOf();
        v48[1] = v54;
        v55 = Long.valueOf();
        v48[2] = v55;
        v59 = InternalUtil.invokeSpread();
        v59.booleanValue();
    }

    // native EA: 0x46ef3a5a3aa0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean t(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetArrayLength, GetObjectArrayElement, IsInstanceOf, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetBooleanField, ExceptionCheck, NewObjectArray, SetObjectArrayElement
        return false;
    }

    // native EA: 0x46ef3a5bd8c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void K(Object[] arg0) {
            byte v10;
            byte v15;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v46;
            long v51;
            long v52;
            long v56;
            long v59;
            long v64;
            long v65;
            long v69;
            long v71;
            long v77;
            long v81;
            long v90;
            long v92;
            long v96;
            long v99;
            long v104;
            long v105;
            long v109;
            long v111;
            long v117;
            long v126;
            long v139;
            long v141;
            long v145;
            long v148;
            long v152;
            long v157;
            long v158;
            long v163;
            long v169;
            long v175;
            long v183;
            long v185;
            long v189;
            long v191;
            long v196;
            long v197;
            long v201;
            long v203;
            long v209;
            long v214;
            long v223;
            long v225;
            long v229;
            long v232;
            long v237;
            long v238;
            long v242;
            long v244;
            long v250;
            long v257;
            long v266;
            long v268;
            long v272;
            long v275;
            long v280;
            long v281;
            long v286;
            long v292;
            long v298;
            long v306;
            long v308;
            long v312;
            long v314;
            long v319;
            long v320;
            long v324;
            long v326;
            long v332;
            long v338;
            long v347;
            long v349;
            long v353;
            long v356;
            long v361;
            long v362;
            long v366;
            long v368;
            long v375;
            long v383;
            long v396;
            long v398;
            long v402;
            long v405;
            long v409;
            long v414;
            long v415;
            long v425;
            long v427;
            long v434;
            long v439;
            long v445;
            long v448;
            long v450;
            long v456;
            long v458;
            long v460;
            long v463;
            long v468;
            long v474;
            long v477;
            long v485;
            long v487;
            long v491;
            long v494;
            long v497;
            long v502;
            long v508;
            long v511;
            long v520;
            long v522;
            long v526;
            long v528;
            long v530;
            long v533;
            long v539;
            long v545;
            long v553;
            long v555;
            long v559;
            long v592;
            long v593;
            long v594;
            long v595;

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
            return;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_377;
        }
        v15 = arg0[0] instanceof Float;
        if (v15 == 0) {
            // goto LABEL_377;
        }
        if (arg0[0] == 0) {
            // label LABEL_377:
            return;
        }
        arg0[0].floatValue();
        if (((int)(NativeSupport.raw(44256, v592))) == 0) {
            v425 = Object.lookup();
            return;
            v427 = new Class[3];
            v427[0] = MethodHandles.Lookup.class;
            v427[1] = String.class;
            v427[2] = MethodType.class;
            v434 = MethodType.methodType();
            v593 = v425.findStatic();
            return;
            v439 = new Class[2];
            v445 = GetStaticObjectField(Long.class);
            v439[0] = v445;
            v439[1] = Long.TYPE;
            v448 = MethodType.methodType();
            v450 = new Object[3];
            v450[0] = v425;
            v450[1] = "r";
            v450[2] = v448;
            v592 = InternalUtil.invokeMethodHandle();
            v592 = InternalUtil.spreadOf();
            v456 = NewGlobalRef(v592);
            v592 = sub_46EF4360ED20(a1, 44256, v456);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44259, v592))) == 0) {
            v458 = Object.lookup();
            return;
            v460 = new Class[3];
            v463 = env;
            NativeSupport.raw(a1, v460, 0, MethodHandles.Lookup.class);
            v460[1] = String.class;
            v460[2] = MethodType.class;
            v468 = MethodType.methodType();
            v458.findStatic();
            return;
            v474 = new Class[3];
            v477 = env;
            NativeSupport.raw(a1, v474, 0, Object.class);
            v474[1] = Long.TYPE;
            v474[2] = Long.TYPE;
            v485 = MethodType.methodType();
            v487 = new Object[3];
            v487[0] = v458;
            v487[1] = "\u00fc";
            v487[2] = v485;
            v592 = InternalUtil.invokeMethodHandle();
            v592 = InternalUtil.spreadOf();
            v491 = NewGlobalRef(v592);
            v592 = sub_46EF4360ED20(a1, 44259, v491);
        }
        v34 = new Object[3];
        v34[0] = v32;
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        v44 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44260, v592))) == 0) {
            v593 = Object.lookup();
            return;
            v494 = new Class[3];
            v497 = env;
            NativeSupport.raw(a1, v494, 0, MethodHandles.Lookup.class);
            v494[1] = String.class;
            v494[2] = MethodType.class;
            v502 = MethodType.methodType();
            return;
            v595 = v593.findStatic();
            v508 = new Class[3];
            v511 = env;
            NativeSupport.raw(a1, v508, 0, Object.class);
            v508[1] = Long.TYPE;
            v508[2] = Long.TYPE;
            v520 = MethodType.methodType();
            v522 = new Object[3];
            v522[0] = v593;
            v522[1] = "\u00fc";
            v522[2] = v520;
            v592 = InternalUtil.invokeMethodHandle();
            v592 = InternalUtil.spreadOf();
            v526 = NewGlobalRef(v592);
            v592 = sub_46EF4360ED20(a1, 44260, v526);
        }
        v46 = new Object[3];
        v46[0] = v44;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        v56.floatValue();
        if (((int)(NativeSupport.raw(44263, v592))) == 0) {
            v528 = Object.lookup();
            return;
            v530 = new Class[3];
            v533 = env;
            NativeSupport.raw(a1, v530, 0, MethodHandles.Lookup.class);
            v530[1] = String.class;
            v530[2] = MethodType.class;
            v539 = MethodType.methodType();
            v593 = v528.findStatic();
            v545 = new Class[2];
            v545[0] = Long.TYPE;
            v545[1] = Long.TYPE;
            v553 = MethodType.methodType();
            v555 = new Object[3];
            v555[0] = v528;
            v555[1] = "r";
            v555[2] = v553;
            v592 = InternalUtil.invokeMethodHandle();
            v592 = InternalUtil.spreadOf();
            v559 = NewGlobalRef(v592);
            v592 = sub_46EF4360ED20(a1, 44263, v559);
        }
        v59 = new Object[2];
        v64 = Long.valueOf();
        v59[0] = v64;
        v65 = Long.valueOf();
        v59[1] = v65;
        v594 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44264, v592))) == 0) {
            v69 = Object.lookup();
            return;
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v77 = MethodType.methodType();
            return;
            v595 = v69.findStatic();
            return;
            v81 = new Class[3];
            v81[0] = Object.class;
            v81[1] = Long.TYPE;
            v81[2] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v69;
            v92[1] = "\u00fc";
            v92[2] = v90;
            v592 = InternalUtil.invokeMethodHandle();
            v592 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v592);
            v592 = sub_46EF4360ED20(a1, 44264, v96);
        }
        v99 = new Object[3];
        v99[0] = v594;
        v104 = Long.valueOf();
        v99[1] = v104;
        v105 = Long.valueOf();
        v99[2] = v105;
        v594 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44266, v592))) == 0) {
            v109 = Object.lookup();
            return;
            v111 = new Class[3];
            v111[0] = MethodHandles.Lookup.class;
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v117 = MethodType.methodType();
            return;
            v595 = v109.findStatic();
            v126 = new Class[4];
            v126[0] = Object.class;
            v126[1] = Float.TYPE;
            v126[2] = Long.TYPE;
            v126[3] = Long.TYPE;
            v139 = MethodType.methodType();
            v141 = new Object[3];
            v141[0] = v109;
            v141[1] = "\u00fc";
            v141[2] = v139;
            v592 = InternalUtil.invokeMethodHandle();
            v592 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v592);
            v592 = sub_46EF4360ED20(a1, 44266, v145);
        }
        v148 = new Object[4];
        v148[0] = v594;
        v152 = Float.valueOf();
        v148[1] = v152;
        v157 = Long.valueOf();
        v148[2] = v157;
        v158 = Long.valueOf();
        v148[3] = v158;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44270, v592))) == 0) {
            v594 = Object.lookup();
            return;
            v163 = new Class[3];
            v163[0] = MethodHandles.Lookup.class;
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v169 = MethodType.methodType();
            return;
            v594 = v594.findStatic();
            return;
            v175 = new Class[2];
            v175[0] = Long.TYPE;
            v175[1] = Long.TYPE;
            v183 = MethodType.methodType();
            v185 = new Object[3];
            v185[0] = v594;
            v185[1] = "r";
            v185[2] = v183;
            v592 = InternalUtil.invokeMethodHandle();
            v592 = InternalUtil.spreadOf();
            v189 = NewGlobalRef(v592);
            v592 = sub_46EF4360ED20(a1, 44270, v189);
        }
        v191 = new Object[2];
        v196 = Long.valueOf();
        v191[0] = v196;
        v197 = Long.valueOf();
        v191[1] = v197;
        v594 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44271, v592))) == 0) {
            v201 = Object.lookup();
            return;
            v203 = new Class[3];
            v203[0] = MethodHandles.Lookup.class;
            v203[1] = String.class;
            v203[2] = MethodType.class;
            v209 = MethodType.methodType();
            return;
            v595 = v201.findStatic();
            return;
            v214 = new Class[3];
            v214[0] = Object.class;
            v214[1] = Long.TYPE;
            v214[2] = Long.TYPE;
            v223 = MethodType.methodType();
            v225 = new Object[3];
            v225[0] = v201;
            v225[1] = "\u00fc";
            v225[2] = v223;
            v592 = InternalUtil.invokeMethodHandle();
            v592 = InternalUtil.spreadOf();
            v229 = NewGlobalRef(v592);
            v592 = sub_46EF4360ED20(a1, 44271, v229);
        }
        v232 = new Object[3];
        v232[0] = v594;
        v237 = Long.valueOf();
        v232[1] = v237;
        v238 = Long.valueOf();
        v232[2] = v238;
        v594 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44273, v592))) == 0) {
            v242 = Object.lookup();
            return;
            v244 = new Class[3];
            v244[0] = MethodHandles.Lookup.class;
            v244[1] = String.class;
            v244[2] = MethodType.class;
            v250 = MethodType.methodType();
            return;
            v595 = v242.findStatic();
            v257 = new Class[3];
            v257[0] = Object.class;
            v257[1] = Long.TYPE;
            v257[2] = Long.TYPE;
            v266 = MethodType.methodType();
            v268 = new Object[3];
            v268[0] = v242;
            v268[1] = "\u00fc";
            v268[2] = v266;
            v592 = InternalUtil.invokeMethodHandle();
            v592 = InternalUtil.spreadOf();
            v272 = NewGlobalRef(v592);
            v592 = sub_46EF4360ED20(a1, 44273, v272);
        }
        v275 = new Object[3];
        v275[0] = v594;
        v280 = Long.valueOf();
        v275[1] = v280;
        v281 = Long.valueOf();
        v275[2] = v281;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44277, v592))) == 0) {
            v594 = Object.lookup();
            return;
            v286 = new Class[3];
            v286[0] = MethodHandles.Lookup.class;
            v286[1] = String.class;
            v286[2] = MethodType.class;
            v292 = MethodType.methodType();
            return;
            v594 = v594.findStatic();
            return;
            v298 = new Class[2];
            v298[0] = Long.TYPE;
            v298[1] = Long.TYPE;
            v306 = MethodType.methodType();
            v308 = new Object[3];
            v308[0] = v594;
            v308[1] = "r";
            v308[2] = v306;
            v592 = InternalUtil.invokeMethodHandle();
            v592 = InternalUtil.spreadOf();
            v312 = NewGlobalRef(v592);
            v592 = sub_46EF4360ED20(a1, 44277, v312);
        }
        v314 = new Object[2];
        v319 = Long.valueOf();
        v314[0] = v319;
        v320 = Long.valueOf();
        v314[1] = v320;
        v594 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44278, v592))) == 0) {
            v324 = Object.lookup();
            return;
            v326 = new Class[3];
            v326[0] = MethodHandles.Lookup.class;
            v326[1] = String.class;
            v326[2] = MethodType.class;
            v332 = MethodType.methodType();
            return;
            v595 = v324.findStatic();
            return;
            v338 = new Class[3];
            v338[0] = Object.class;
            v338[1] = Long.TYPE;
            v338[2] = Long.TYPE;
            v347 = MethodType.methodType();
            v349 = new Object[3];
            v349[0] = v324;
            v349[1] = "\u00fc";
            v349[2] = v347;
            v592 = InternalUtil.invokeMethodHandle();
            v592 = InternalUtil.spreadOf();
            v353 = NewGlobalRef(v592);
            v592 = sub_46EF4360ED20(a1, 44278, v353);
        }
        v356 = new Object[3];
        v356[0] = v594;
        v361 = Long.valueOf();
        v356[1] = v361;
        v362 = Long.valueOf();
        v356[2] = v362;
        v594 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44280, v592))) == 0) {
            v366 = Object.lookup();
            return;
            v368 = new Class[3];
            v368[0] = MethodHandles.Lookup.class;
            v368[1] = String.class;
            v368[2] = MethodType.class;
            v375 = MethodType.methodType();
            return;
            v595 = v366.findStatic();
            v383 = new Class[4];
            v383[0] = Object.class;
            v383[1] = Float.TYPE;
            v383[2] = Long.TYPE;
            v383[3] = Long.TYPE;
            v396 = MethodType.methodType();
            v398 = new Object[3];
            v398[0] = v366;
            v398[1] = "\u00fc";
            v398[2] = v396;
            v592 = InternalUtil.invokeMethodHandle();
            v592 = InternalUtil.spreadOf();
            v402 = NewGlobalRef(v592);
            v592 = sub_46EF4360ED20(a1, 44280, v402);
        }
        v405 = new Object[4];
        v405[0] = v594;
        v409 = Float.valueOf();
        v405[1] = v409;
        v414 = Long.valueOf();
        v405[2] = v414;
        v415 = Long.valueOf();
        v405[3] = v415;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3a5c4280  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void O(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v35;
            long v37;
            long v40;
            long v45;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v72;
            long v74;
            long v75;
            long v81;
            long v82;
            long v86;
            byte v88;
            long v90;
            long v91;
            long v95;
            long v97;
            long v99;
            long v127;
            long v128;
            long v132;
            long v133;
            long v139;
            long v140;
            long v144;
            long v146;
            long v147;
            long v178;
            long v191;
            long v227;
            long v231;
            long v235;
            long v236;
            long v243;
            long v245;
            long v251;
            long v253;
            long v259;
            long v263;
            long v265;
            long v271;
            long v273;
            long v280;
            long v282;
            long v287;
            long v288;
            long v293;
            long v295;
            long v299;
            long v300;
            long v303;
            long v305;
            long v312;
            long v317;
            long v320;
            long v328;
            long v330;
            long v350;
            long v356;
            long v363;
            long v370;
            long v371;

        if (arg0 == 0) {
            // goto LABEL_36;
        }
        if (arg0.length <= 0) {
            // goto LABEL_36;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_36:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_178;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(44282, v371))) == 0) {
            v35 = Object.lookup();
            return;
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v45 = MethodType.methodType();
            v35.findStatic();
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v35;
            v63[1] = "P";
            v63[2] = v61;
            v371 = InternalUtil.invokeMethodHandle();
            v371 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v371);
            v371 = sub_46EF4360ED20(a1, 44282, v69);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        if (v27 != 0) {
            // goto LABEL_25;
        }
        if (self == 0) {
            v71 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_103;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_99:
                v95 = NativeSupport.exceptionOccurred();
                v97 = env;
                if (Pl.class == 0) {
                    // goto LABEL_220;
                }
                if ((NativeSupport.raw(a1, v95, Pl.class)) == 0) {
                    if ((v95 instanceof Pl) == 0) {
                        // goto LABEL_300;
                    }
                    // goto LABEL_166;
                }
                // goto LABEL_107;
            }
        }
        v71 = env;
        if (self.O == 0) {
            // label LABEL_103:
            v99 = NativeSupport.raw(a1);
            // goto LABEL_105;
        }
        v72 = NativeSupport.raw(a1, self, self.O);
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        if (v72 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(44290, v371))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            if (lookup == 0) {
                // goto LABEL_128;
            }
            v127 = Object.lookup();
            // goto LABEL_128;
            v235 = env;
            v236 = NativeSupport.raw(a1, 3, Class.class, 0);
            v235 = env;
            NativeSupport.raw(a1, v236, 0, MethodHandles.Lookup.class);
            v235 = env;
            NativeSupport.raw(a1, v236, 1, String.class);
            v235 = env;
            NativeSupport.raw(a1, v236, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_128;
            }
            v243 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            // goto LABEL_128;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            v245 = env;
            if (self.findStatic == 0) {
                v128 = NativeSupport.raw(a1);
                // goto LABEL_129;
            }
            NativeSupport.raw(a1, aBxes);
            v127.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (Boolean.class == 0) {
                // goto LABEL_128;
            }
            v251 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_317:
                v128 = NativeSupport.raw(a1);
                // label LABEL_129:
                v97 = env;
                if ((NativeSupport.raw(a1, v128, Pl.class)) != 0) {
                    // goto LABEL_131;
                }
                if ((v128 instanceof Pl) == 0) {
                    // goto LABEL_300;
                }
                // goto LABEL_270;
                // goto LABEL_220;
            }
            v370 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v235 = env;
            v253 = NativeSupport.raw(a1, 3, Class.class, 0);
            v235 = env;
            NativeSupport.raw(a1, v253, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_128;
            }
            v251 = env;
            v259 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v253[1] = v259;
            v253[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            v263 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            v235 = env;
            v265 = NativeSupport.raw(a1, 3, Object.class, 0, v253, v243);
            v265[0] = v127;
            v265[1] = "\u00fc";
            v265[2] = v263;
            v371 = InternalUtil.invokeMethodHandle();
            v371 = InternalUtil.spreadOf();
            v271 = NewGlobalRef(v371);
            v371 = sub_46EF4360ED20(a1, 44290, v271);
            // goto LABEL_71;
            // label LABEL_128:
            v128 = NativeSupport.exceptionOccurred();
            // goto LABEL_129;
            // goto LABEL_247;
            // goto LABEL_317;
            // label LABEL_247:
            v128 = NativeSupport.raw(a1);
            // goto LABEL_129;
        }
        // label LABEL_71:
        v74 = env;
        if (Object.class == 0) {
            v95 = NativeSupport.raw(a1);
            v97 = env;
            if ((NativeSupport.raw(a1, v95, Pl.class)) != 0) {
                // label LABEL_131:
                if (((int)(NativeSupport.raw(44296, v371))) != 0) {
                    // goto LABEL_132;
                }
                if (Object.class == 0) {
                    // goto LABEL_213;
                }
                if (lookup == 0) {
                    // goto LABEL_213;
                }
                v231 = Object.lookup();
                // goto LABEL_213;
                v132 = env;
                if (Class.class == 0) {
                    // goto LABEL_267;
                }
                v273 = NativeSupport.raw(a1, 3, Class.class, 0);
                v132 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_267;
                }
                NativeSupport.raw(a1, v273, 0, MethodHandles.Lookup.class);
                v132 = env;
                if (String.class == 0) {
                    // goto LABEL_267;
                }
                NativeSupport.raw(a1, v273, 1, String.class);
                v132 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_267;
                }
                NativeSupport.raw(a1, v273, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_213;
                }
                v280 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_213;
                }
                // goto LABEL_213;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_213;
                }
                v282 = env;
                if (self.findStatic == 0) {
                    v147 = NativeSupport.raw(a1);
                    // goto LABEL_268;
                }
                v363 = NativeSupport.raw(a1, aBxes);
                v231.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_213;
                }
                v287 = env;
                v288 = NativeSupport.raw(a1, 3, Class.class, 0, v363, v280);
                v287 = env;
                NativeSupport.raw(a1, v288, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_266:
                    v300 = NativeSupport.exceptionOccurred();
                    // goto LABEL_340;
                }
                v293 = env;
                if (Long.TYPE == 0) {
                    v300 = NativeSupport.raw(a1);
                    // goto LABEL_340;
                }
                v295 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v288[1] = v295;
                v288[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_266;
                }
                v299 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                v287 = env;
                v350 = NativeSupport.raw(a1, 3, Object.class, 0, v288);
                v350[0] = v231;
                v350[1] = "P";
                v350[2] = v299;
                v371 = InternalUtil.invokeMethodHandle();
                v371 = InternalUtil.spreadOf();
                v356 = NewGlobalRef(v371);
                v371 = sub_46EF4360ED20(a1, 44296, v356);
                // label LABEL_132:
                v132 = env;
                v133 = NativeSupport.raw(a1, 3, Object.class, 0);
                v133[0] = v95;
                if (Long.class == 0) {
                    // goto LABEL_213;
                }
                if (Long.class == 0) {
                    // goto LABEL_213;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_213;
                }
                v139 = Long.valueOf();
                v133[1] = v139;
                if (NativeSupport.hasException()) {
                    // goto LABEL_213;
                }
                v140 = Long.valueOf();
                v133[2] = v140;
                if (NativeSupport.hasException()) {
                    // goto LABEL_213;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_213;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_213;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_213;
                }
                v144 = InternalUtil.invokeSpread();
                v146 = env;
                if (NativeSupport.hasException()) {
                    v147 = NativeSupport.raw(a1);
                    // goto LABEL_268;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_213;
                }
                if (v144 == 0) {
                    // goto LABEL_314;
                }
                Throw(v144);
                // goto LABEL_213;
                // label LABEL_267:
                v147 = NativeSupport.raw(a1);
                // goto LABEL_268;
                // goto LABEL_266;
                v300 = NativeSupport.raw(a1);
                // label LABEL_340:
                if ((v300 instanceof Pl) != 0) {
                    // goto LABEL_270;
                }
                // goto LABEL_300;
                // label LABEL_310:
                v191 = NativeSupport.exceptionOccurred();
                // goto LABEL_177;
            }
            if ((v300 instanceof Pl) == 0) {
                // goto LABEL_300;
            }
            // label LABEL_270:
            if (((int)(NativeSupport.raw(44300, v371))) != 0) {
                // goto LABEL_167;
            }
            v303 = Object.lookup();
            return;
            v305 = new Class[3];
            v305[0] = MethodHandles.Lookup.class;
            v305[1] = String.class;
            v305[2] = MethodType.class;
            v312 = MethodType.methodType();
            return;
            v303.findStatic();
            return;
            v317 = new Class[3];
            v320 = env;
            NativeSupport.raw(a1, v317, 0, Object.class);
            v317[1] = Long.TYPE;
            v317[2] = Long.TYPE;
            v328 = MethodType.methodType();
            v330 = new Object[3];
            v330[0] = v303;
            v330[1] = "P";
            v330[2] = v328;
            v371 = InternalUtil.invokeMethodHandle();
            v371 = InternalUtil.spreadOf();
            v227 = NewGlobalRef(v371);
            // goto LABEL_209;
            // label LABEL_220:
            NativeSupport.raw(a1);
            // goto LABEL_300;
        }
        v75 = NativeSupport.raw(a1, 3, Object.class, 0);
        v75[0] = self;
        if (Long.class == 0) {
            // goto LABEL_128;
        }
        if (Long.class == 0) {
            // goto LABEL_128;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_128;
        }
        v81 = Long.valueOf();
        v75[1] = v81;
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        v82 = Long.valueOf();
        v75[2] = v82;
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
        v86 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (Boolean.class == 0) {
            // goto LABEL_128;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_128;
        }
        v88 = v86.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (v88 == 0) {
            if (self == 0) {
                v90 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_321;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_213;
                }
            }
            v90 = env;
            v91 = NativeSupport.raw(a1, self, self.O);
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            if (nI.class == 0) {
                // goto LABEL_213;
            }
            if (self.j == 0) {
                // goto LABEL_213;
            }
            if (v91 != 0) {
                v91.j();
                return;
                // goto LABEL_213;
            }
            // label LABEL_314:
            v90 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_213;
            // label LABEL_321:
            v147 = NativeSupport.raw(a1);
            // label LABEL_268:
            v178 = env;
            if ((NativeSupport.raw(a1, v147, Pl.class)) != 0) {
                // goto LABEL_270;
            }
            // label LABEL_300:
            Throw(v147);
            return;
            // label LABEL_299:
            NativeSupport.raw(a1);
            // goto LABEL_300;
            // label LABEL_213:
            v147 = NativeSupport.exceptionOccurred();
            // goto LABEL_268;
        }
        // label LABEL_25:
        if (self.O != 0) {
            self.O.D();
            return;
        }
        // goto LABEL_178;
    }

    // native EA: 0x46ef3a5c8010  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void E(Object[] arg0) {
            byte v8;
            long v11;
            long v33;
            long v34;

        if (arg0 == 0) {
            // goto LABEL_30;
        }
        if (arg0.length <= 0) {
            // goto LABEL_30;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_30:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_32;
        }
        v11 = arg0[0].longValue();
        v33.m256i_i64[1] = 0x269200000001;
        v33.m256i_i64[0] = (v11 ^ hM.b) ^ 0x2692477F146F;
        v33.m256i_i64[2] = new Object[2];
        if (v33.m256i_i64[2] == 0) {
            return;
        }
        *(v33.m256i_u64[2]) = *(v33.m256i_u64[1]);
        v33.m256i_i64[1] = v33.m256i_i64[3];
        v33.m256i_i64[2] = v33.m256i_i64[3];
        v33.m256i_i64[3] = v33.m256i_i64[2];
        v33.m256i_i64[3] = Boolean.valueOf(v33.m256i_u64[3]);
        v34 = 1;
        v33.m256i_i64[3] = v34;
        if (v33.m256i_i64[2] == 0) {
            // label LABEL_32:
            return;
        }
        v33.m256i_i64[2][0] = /*value unresolved*/ null;
        *(v33.m256i_u64[1]) = *v33.m256i_i8;
        v33.m256i_i64[0] = v33.m256i_i64[2];
        *(v33.m256i_u64[2]) = *(v33.m256i_u64[1]);
        v33.m256i_i64[1] = v33.m256i_i64[3];
        v33.m256i_i64[2] = Long.valueOf(v33.m256i_u64[2]);
        v33.m256i_i32[6] = 0;
        v33.m256i_i64[2] = v33.m256i_i64[3];
        v33.m256i_i64[3] = v33.m256i_i64[2];
        v33.m256i_i64[1][0] = /*value unresolved*/ null;
        self.s(v33);
        return;
        // goto LABEL_32;
    }

    // native EA: 0x46ef3a5c8580  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void s(Object[] arg0) {
            byte v11;
            int v14;
            byte v18;
            long v21;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v41;
            long v42;
            long v48;
            long v49;
            long v53;
            long v56;
            long v60;
            long v64;
            long v68;
            long v75;
            long v77;
            long v84;
            long v93;
            long v100;
            long v102;
            long v108;
            long v110;
            long v114;
            long v118;
            long v122;
            long v130;
            long v132;
            long v139;
            long v146;
            long v154;
            long v156;
            long v162;
            long v164;
            long v165;
            long v166;
            long v168;
            long v170;
            long v172;
            long v173;
            long v179;
            long v181;
            long v188;
            long v192;
            long v195;
            long v197;
            long v203;
            long v205;
            long v206;
            long v208;
            long v210;
            long v211;
            long v217;
            long v218;
            long v222;
            long v224;
            long v225;
            long v228;
            long v231;
            long v235;
            long v237;
            long v243;
            long v244;
            long v249;
            long v251;
            long v254;
            long v255;
            long v256;
            long v258;
            long v261;
            long v266;
            long v267;
            long v271;
            long v274;
            long v276;
            long v283;
            long v288;
            long v297;
            long v299;
            long v305;
            long v310;
            long v311;
            long v312;
            long v315;
            long v316;
            long v322;
            long v323;
            long v327;
            long v330;
            long v332;
            long v333;
            long v340;
            long v342;
            long v346;
            long v350;
            long v352;
            long v355;
            long v357;
            long v363;
            long v365;
            long v371;
            long v372;
            long v376;
            long v378;
            long v380;
            long v387;
            long v392;
            long v398;
            long v401;
            long v403;
            long v409;
            long v411;
            long v417;
            long v418;
            long v422;
            long v424;
            long v426;
            long v433;
            long v441;
            long v447;
            long v450;
            long v452;
            long v458;
            long v460;
            long v466;
            long v467;
            long v471;
            long v474;
            long v476;
            long v483;
            long v492;
            long v500;
            long v503;
            long v505;
            long v511;
            long v513;
            long v517;
            long v523;
            long v524;
            long v528;
            long v530;
            long v532;
            long v533;
            long v536;
            long v538;
            long v545;
            long v554;
            long v561;
            long v563;
            long v569;
            long v570;
            long v574;
            long v576;
            long v582;
            long v586;
            long v588;
            byte v590;
            long v592;
            long v599;
            long v601;
            long v607;
            long v609;
            long v610;
            long v616;
            long v619;
            long v621;
            long v627;
            long v628;
            long v631;
            long v636;
            long v637;
            long v641;
            long v644;
            long v646;
            long v653;
            long v658;
            long v667;
            long v669;
            long v675;
            long v677;
            long v680;
            long v681;
            long v687;
            long v688;
            long v692;
            long v694;
            long v695;
            byte v696;
            long v699;
            long v702;
            long v706;
            long v708;
            long v714;
            long v715;
            long v720;
            long v722;
            long v725;
            long v727;
            long v733;
            long v736;
            long v740;
            long v742;
            long v749;
            long v758;
            long v765;
            long v767;
            long v773;
            long v775;
            long v779;
            long v783;
            long v787;
            long v792;
            long v795;
            long v800;
            long v801;
            long v805;
            long v807;
            long v809;
            long v816;
            long v821;
            long v830;
            long v832;
            long v838;
            long v840;
            long v842;
            long v844;
            long v845;
            long v846;
            long v849;
            long v851;
            long v854;
            long v866;
            long v867;
            Object[] v868 = new Object[8];
            long v870;
            long v871;
            long v872;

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
            // goto LABEL_260;
        }
        v14 = (int)(arg0[1].booleanValue());
        if (arg0 == 0) {
            // goto LABEL_260;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_261;
        }
        v18 = arg0[0] instanceof Long;
        if (v18 == 0) {
            // goto LABEL_261;
        }
        if (arg0[0] == 0) {
            // label LABEL_260:
            // label LABEL_261:
            return;
        }
        v21 = arg0[0].longValue();
        v25 = hM.b ^ v21;
        if (((int)(NativeSupport.raw(44306, v866))) == 0) {
            v130 = Object.lookup();
            return;
            v132 = new Class[3];
            v132[0] = MethodHandles.Lookup.class;
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v139 = MethodType.methodType();
            v130.findStatic();
            v146 = new Class[2];
            v146[0] = Long.TYPE;
            v146[1] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v130;
            v156[1] = "P";
            v156[2] = v154;
            v866 = InternalUtil.invokeMethodHandle();
            v866 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v866);
            v866 = sub_46EF4360ED20(a1, 44306, v162);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v867 = v37.intValue();
        if (((int)(NativeSupport.raw(44307, v866))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_162;
            }
            if (lookup == 0) {
                // goto LABEL_162;
            }
            v164 = Object.lookup();
            // goto LABEL_162;
            v172 = env;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v173 = NativeSupport.raw(a1, 3, Class.class, 0);
            v172 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v173, 0, MethodHandles.Lookup.class);
            v172 = env;
            if (String.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v173, 1, String.class);
            v172 = env;
            if (MethodType.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v173, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_162;
            }
            v179 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            // goto LABEL_162;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_162;
            }
            v181 = env;
            if (self.findStatic == 0) {
                v165 = NativeSupport.raw(a1);
                // goto LABEL_163;
            }
            v845 = NativeSupport.raw(a1, aBxes);
            v871 = v164.findStatic();
            // goto LABEL_162;
            v172 = env;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v872 = NativeSupport.raw(a1, 2, Class.class, 0, v845, v179, MethodHandles.Lookup.class, v866);
            if (Long.class == 0) {
                // goto LABEL_162;
            }
            v188 = env;
            if (Long.TYPE == 0) {
                v165 = NativeSupport.raw(a1);
                // goto LABEL_163;
            }
            v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v872[0] = v192;
            v872[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_162;
            }
            v195 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v172 = env;
            if (Object.class == 0) {
                // label LABEL_193:
                v165 = NativeSupport.raw(a1);
                // goto LABEL_163;
            }
            v197 = NativeSupport.raw(a1, 3, Object.class, 0, v872);
            v197[0] = v164;
            v197[1] = "P";
            v197[2] = v195;
            // label LABEL_162:
            v165 = NativeSupport.exceptionOccurred();
            // label LABEL_163:
            v168 = env;
            if (Pl.class == 0) {
                // goto LABEL_785;
            }
            if ((NativeSupport.raw(a1, v165, Pl.class)) == 0) {
                // goto LABEL_786;
            }
            // goto LABEL_200;
            v203 = NewGlobalRef(v866);
            v866 = sub_46EF4360ED20(a1, 44307, v203);
        }
        v41 = env;
        if (Object.class == 0) {
            v166 = NativeSupport.raw(a1);
            v170 = env;
            if (Pl.class == 0) {
                // goto LABEL_264;
            }
            if ((NativeSupport.raw(a1, v166, Pl.class)) == 0) {
                // goto LABEL_786;
            }
            // label LABEL_200:
            if (((int)(NativeSupport.raw(44308, v866))) != 0) {
                // goto LABEL_201;
            }
            if (Object.class == 0) {
                // goto LABEL_244;
            }
            if (lookup == 0) {
                // goto LABEL_244;
            }
            v224 = Object.lookup();
            // goto LABEL_244;
            v210 = env;
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v228 = NativeSupport.raw(a1, 3, Class.class, 0);
            v210 = env;
            // label LABEL_240:
            v256 = NativeSupport.raw(a1);
            // goto LABEL_245;
            NativeSupport.raw(a1, v228, 2, v231);
            v235 = Object.methodType();
            v237 = env;
            if (self.findStatic == 0) {
                v225 = NativeSupport.raw(a1);
                // goto LABEL_218;
            }
            v846 = NativeSupport.raw(a1, aBxes);
            v224.findStatic();
            if (Pl.class == 0) {
                // label LABEL_694:
                v166 = NativeSupport.exceptionOccurred();
                // goto LABEL_695;
            }
            v243 = env;
            v244 = NativeSupport.raw(a1, 3, Class.class, 0, v846, v235, MethodHandles.Lookup.class);
            v243 = env;
            NativeSupport.raw(a1, v244, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_239;
            }
            v249 = env;
            if (Long.TYPE == 0) {
                v255 = NativeSupport.raw(a1);
                // goto LABEL_559;
            }
            v251 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v244[1] = v251;
            v244[2] = Long.TYPE;
            // label LABEL_239:
            // label LABEL_559:
            if ((v255 instanceof Pl) == 0) {
                // goto LABEL_830;
            }
            // goto LABEL_248;
            v243 = env;
            v576 = NativeSupport.raw(a1, 3, Object.class, 0, v244);
            v576[0] = v224;
            v576[1] = "P";
            v576[2] = v254;
            v866 = InternalUtil.invokeMethodHandle();
            v866 = InternalUtil.spreadOf();
            v582 = NewGlobalRef(v866);
            v866 = sub_46EF4360ED20(a1, 44308, v582);
            // label LABEL_201:
            v210 = env;
            v211 = NativeSupport.raw(a1, 3, Object.class, 0);
            v211[0] = v255;
            v217 = Long.valueOf();
            v211[1] = v217;
            v218 = Long.valueOf();
            v211[2] = v218;
            v222 = InternalUtil.invokeSpread();
            if (v222 != 0) {
                Throw();
            } else {
                v258 = env;
                if (NullPointerException.class == 0) {
                    v256 = NativeSupport.raw(a1);
                    // label LABEL_245:
                    v170 = env;
                    if ((NativeSupport.raw(a1, v256, Pl.class)) == 0) {
                        // goto LABEL_786;
                    }
                    // label LABEL_247:
                    // label LABEL_248:
                    if (((int)(NativeSupport.raw(44309, v866))) == 0) {
                        v274 = Object.lookup();
                        return;
                        v276 = new Class[3];
                        v276[0] = MethodHandles.Lookup.class;
                        v276[1] = String.class;
                        v276[2] = MethodType.class;
                        v283 = MethodType.methodType();
                        return;
                        v274.findStatic();
                        return;
                        v288 = new Class[3];
                        v288[0] = Object.class;
                        v288[1] = Long.TYPE;
                        v288[2] = Long.TYPE;
                        v297 = MethodType.methodType();
                        v299 = new Object[3];
                        v299[0] = v274;
                        v299[1] = "P";
                        v299[2] = v297;
                        v866 = InternalUtil.invokeMethodHandle();
                        v866 = InternalUtil.spreadOf();
                        v305 = NewGlobalRef(v866);
                        v866 = sub_46EF4360ED20(a1, 44309, v305);
                    }
                    v261 = new Object[3];
                    v261[0] = v256;
                    v266 = Long.valueOf();
                    v261[1] = v266;
                    v267 = Long.valueOf();
                    v261[2] = v267;
                    v271 = InternalUtil.invokeSpread();
                    if (v271 != 0) {
                        // goto LABEL_259;
                    }
                    // goto LABEL_260;
                    // label LABEL_264:
                    NativeSupport.raw(a1);
                    // goto LABEL_786;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_244:
            v256 = NativeSupport.exceptionOccurred();
            // goto LABEL_245;
            // goto LABEL_240;
            // goto LABEL_239;
            v255 = NativeSupport.raw(a1);
            // goto LABEL_559;
            v225 = NativeSupport.exceptionOccurred();
            // label LABEL_218:
            v208 = env;
            if (Pl.class == 0) {
                // goto LABEL_701;
            }
            if ((NativeSupport.raw(a1, v225, Pl.class)) == 0) {
                // goto LABEL_786;
            }
            // goto LABEL_247;
        }
        v42 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_197;
        }
        v48 = Long.valueOf();
        v42[0] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v49 = Long.valueOf();
        v42[1] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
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
        v53 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (ex.class == 0) {
            // goto LABEL_197;
        }
        if (self.O == 0) {
            // goto LABEL_197;
        }
        if (v53 == 0) {
            v205 = env;
            if (NullPointerException.class == 0) {
                v206 = NativeSupport.raw(a1);
                // goto LABEL_198;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_197:
            v206 = NativeSupport.exceptionOccurred();
            // label LABEL_198:
            v208 = env;
            if (Pl.class == 0) {
                // goto LABEL_701;
            }
            if ((NativeSupport.raw(a1, v206, Pl.class)) == 0) {
                // goto LABEL_786;
            }
            // goto LABEL_200;
        }
        v53.O(self);
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (((int)v271) != 0) {
            // goto LABEL_54;
        }
        if (v14 == 0) {
            // goto LABEL_309;
        }
        if (Object.class == 0) {
            // goto LABEL_305;
        }
        // goto LABEL_305;
        if (Long.class == 0) {
            // goto LABEL_305;
        }
        if (Long.class == 0) {
            // goto LABEL_305;
        }
        v310 = env;
        if (Long.valueOf == 0) {
            v312 = NativeSupport.raw(a1);
            // goto LABEL_306;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_305;
        }
        v311 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v25 ^ 0x384DCC67219C[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_305;
        }
        if (hM.class == 0) {
            // goto LABEL_305;
        }
        if (self.O == 0) {
            // goto LABEL_305;
        }
        if (self == 0) {
            v842 = env;
            if (NullPointerException.class == 0) {
                v312 = NativeSupport.raw(a1);
                // goto LABEL_306;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_305;
        }
        self.O(v25 ^ 0x384DCC67219C);
        if (NativeSupport.hasException()) {
            // label LABEL_305:
            v312 = NativeSupport.exceptionOccurred();
            // label LABEL_306:
            v168 = env;
            if (Pl.class == 0) {
                // goto LABEL_785;
            }
            if ((NativeSupport.raw(a1, v312, Pl.class)) == 0) {
                // goto LABEL_786;
            }
            // goto LABEL_247;
        }
        // label LABEL_54:
        if (v867 == 0) {
            // goto LABEL_55;
        }
        // label LABEL_309:
        if (v25 < 0xC700F3DD0434FDEC) {
            // goto LABEL_311;
        }
        if (v867 != 0) {
            // goto LABEL_311;
        }
        if (self == 0) {
            v586 = env;
            if (NullPointerException.class == 0) {
                v574 = NativeSupport.raw(a1);
                // goto LABEL_640;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_564:
                v166 = NativeSupport.exceptionOccurred();
                v588 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_786;
                }
                if ((NativeSupport.raw(a1, v166, Pl.class)) == 0) {
                    v590 = v166 instanceof Pl;
                    // goto LABEL_771;
                }
                // label LABEL_642:
                if (((int)(NativeSupport.raw(44312, v866))) != 0) {
                    // goto LABEL_643;
                }
                // label LABEL_660:
                v695 = NativeSupport.exceptionOccurred();
                // label LABEL_697:
                v208 = env;
                if (Pl.class == 0) {
                    // goto LABEL_701;
                }
                v696 = NativeSupport.raw(a1, v695, Pl.class);
                // goto LABEL_699;
                v680 = env;
                if (Class.class == 0) {
                    // goto LABEL_696;
                }
                v699 = NativeSupport.raw(a1, 3, Class.class, 0);
                v680 = env;
                // label LABEL_696:
                v695 = NativeSupport.raw(a1);
                // goto LABEL_697;
                NativeSupport.raw(a1, v699, 2, v702);
                if (methodType == 0) {
                    // goto LABEL_660;
                }
                v706 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_660;
                }
                // goto LABEL_660;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_660;
                }
                v708 = env;
                if (self.findStatic == 0) {
                    v695 = NativeSupport.raw(a1);
                    // goto LABEL_697;
                }
                v854 = NativeSupport.raw(a1, aBxes);
                v694.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_660;
                }
                v714 = env;
                v715 = NativeSupport.raw(a1, 3, Class.class, 0, v854, v706, MethodHandles.Lookup.class);
                v714 = env;
                NativeSupport.raw(a1, v715, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_693;
                }
                v720 = env;
                if (Long.TYPE == 0) {
                    v733 = NativeSupport.raw(a1);
                    // label LABEL_823:
                    if ((v733 instanceof Pl) != 0) {
                        // goto LABEL_773;
                    }
                    // label LABEL_830:
                    Throw(v733);
                    return;
                }
                v722 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v715[1] = v722;
                v715[2] = Long.TYPE;
                // label LABEL_693:
                // goto LABEL_823;
                v714 = env;
                v727 = NativeSupport.raw(a1, 3, Object.class, 0, v715);
                v727[0] = v694;
                v727[1] = "P";
                v727[2] = v725;
                v866 = InternalUtil.invokeMethodHandle();
                v866 = InternalUtil.spreadOf();
                v844 = NewGlobalRef(v866);
                v866 = sub_46EF4360ED20(a1, 44312, v844);
                // label LABEL_643:
                v680 = env;
                v681 = NativeSupport.raw(a1, 3, Object.class, 0);
                v681[0] = v733;
                v687 = Long.valueOf();
                v681[1] = v687;
                v688 = Long.valueOf();
                v681[2] = v688;
                v692 = InternalUtil.invokeSpread();
                if (v692 != 0) {
                    Throw();
                } else {
                    v840 = env;
                    if (NullPointerException.class == 0) {
                        v695 = NativeSupport.raw(a1);
                        // goto LABEL_697;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_660;
                // goto LABEL_696;
                // goto LABEL_693;
                v733 = NativeSupport.raw(a1);
                // goto LABEL_823;
                // goto LABEL_694;
            }
        }
        v574 = NativeSupport.exceptionOccurred();
        // label LABEL_640:
        v677 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_695:
            // goto LABEL_786;
        }
        if ((NativeSupport.raw(a1, v574, Pl.class)) == 0) {
            v696 = v574 instanceof Pl;
            // label LABEL_699:
            if (v696 == 0) {
                // goto LABEL_786;
            }
            // label LABEL_772:
            // label LABEL_773:
            if (((int)(NativeSupport.raw(44317, v866))) == 0) {
                v807 = Object.lookup();
                return;
                v809 = new Class[3];
                v809[0] = MethodHandles.Lookup.class;
                v809[1] = String.class;
                v809[2] = MethodType.class;
                v816 = MethodType.methodType();
                return;
                v807.findStatic();
                return;
                v821 = new Class[3];
                v821[0] = Object.class;
                v821[1] = Long.TYPE;
                v821[2] = Long.TYPE;
                v830 = MethodType.methodType();
                v832 = new Object[3];
                v832[0] = v807;
                v832[1] = "P";
                v832[2] = v830;
                v866 = InternalUtil.invokeMethodHandle();
                v866 = InternalUtil.spreadOf();
                v838 = NewGlobalRef(v866);
                v866 = sub_46EF4360ED20(a1, 44317, v838);
            }
            v795 = new Object[3];
            v795[0] = v574;
            v800 = Long.valueOf();
            v795[1] = v800;
            v801 = Long.valueOf();
            v795[2] = v801;
            v805 = InternalUtil.invokeSpread();
            if (v805 == 0) {
                // goto LABEL_827;
            }
            // label LABEL_259:
            Throw();
            return;
            return;
        }
        // goto LABEL_642;
        v867 = NativeSupport.getField(v805, v570);
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        if (v867 == 0) {
            // goto LABEL_55;
        }
        if (self == 0) {
            v736 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_815;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_768;
            }
        }
        if (hM.class == 0) {
            // goto LABEL_768;
        }
        if (self.O == 0) {
            // goto LABEL_768;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_768;
        }
        if (nI.class == 0) {
            // goto LABEL_768;
        }
        if (self.j == 0) {
            // goto LABEL_768;
        }
        if (self.O == 0) {
            v736 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_768;
            // label LABEL_815:
            v792 = NativeSupport.raw(a1);
            // label LABEL_769:
            v168 = env;
            v590 = NativeSupport.raw(a1, v792, Pl.class);
            // label LABEL_771:
            if (v590 == 0) {
                // goto LABEL_786;
            }
            // goto LABEL_772;
            // label LABEL_785:
            NativeSupport.raw(a1);
            // goto LABEL_786;
        }
        self.O.j();
        if (NativeSupport.hasException()) {
            // label LABEL_768:
            v792 = NativeSupport.exceptionOccurred();
            // goto LABEL_769;
        }
        // label LABEL_55:
        if (((int)(NativeSupport.raw(44318, v866))) == 0) {
            v536 = Object.lookup();
            return;
            v538 = new Class[3];
            v538[0] = MethodHandles.Lookup.class;
            v538[1] = String.class;
            v538[2] = MethodType.class;
            v545 = MethodType.methodType();
            return;
            v536.findStatic();
            v554 = new Class[2];
            v554[0] = Integer.TYPE;
            v554[1] = Long.TYPE;
            v561 = MethodType.methodType();
            v563 = new Object[3];
            v563[0] = v536;
            v563[1] = "k";
            v563[2] = v561;
            v866 = InternalUtil.invokeMethodHandle();
            v866 = InternalUtil.spreadOf();
            v569 = NewGlobalRef(v866);
            v866 = sub_46EF4360ED20(a1, 44318, v569);
        }
        v56 = new Object[2];
        v60 = Integer.valueOf();
        v56[0] = v60;
        v64 = Long.valueOf();
        v56[1] = v64;
        v68 = InternalUtil.invokeSpread();
        self.M = LOBYTE(v68.intValue());
        self.z = 0;
        if (((int)(NativeSupport.raw(44321, v866))) == 0) {
            v75 = Object.lookup();
            return;
            v77 = new Class[3];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v84 = MethodType.methodType();
            return;
            v75.findStatic();
            v93 = new Class[2];
            v93[0] = Integer.TYPE;
            v93[1] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v75;
            v102[1] = "k";
            v102[2] = v100;
            v866 = InternalUtil.invokeMethodHandle();
            v866 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v866);
            v866 = sub_46EF4360ED20(a1, 44321, v108);
        }
        v110 = new Object[2];
        v114 = Integer.valueOf();
        v110[0] = v114;
        v118 = Long.valueOf();
        v110[1] = v118;
        v122 = InternalUtil.invokeSpread();
        self.U = (int)(v122.intValue());
        // label LABEL_311:
        if (((int)(NativeSupport.raw(44322, v866))) != 0) {
            // goto LABEL_312;
        }
        if (Object.class == 0) {
            // goto LABEL_593;
        }
        if (lookup == 0) {
            // goto LABEL_593;
        }
        v532 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_499;
        }
        // goto LABEL_593;
        v332 = env;
        if (Class.class == 0) {
            // goto LABEL_638;
        }
        v592 = NativeSupport.raw(a1, 3, Class.class, 0);
        v332 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_638;
        }
        NativeSupport.raw(a1, v592, 0, MethodHandles.Lookup.class);
        v332 = env;
        if (String.class == 0) {
            // goto LABEL_638;
        }
        NativeSupport.raw(a1, v592, 1, String.class);
        v332 = env;
        if (MethodType.class == 0) {
            // goto LABEL_638;
        }
        NativeSupport.raw(a1, v592, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_499;
        }
        v599 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_499;
        }
        // goto LABEL_499;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_499;
        }
        v601 = env;
        if (self.findStatic == 0) {
            v533 = NativeSupport.raw(a1);
            // goto LABEL_500;
        }
        NativeSupport.raw(a1, aBxes);
        v870 = v532.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_499;
        }
        if (Boolean.class == 0) {
            // goto LABEL_499;
        }
        v607 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v609 = env;
        if (Class.class == 0) {
            // goto LABEL_708;
        }
        v610 = NativeSupport.raw(a1, 3, Class.class, 0);
        v609 = env;
        if (Object.class == 0) {
            // goto LABEL_708;
        }
        NativeSupport.raw(a1, v610, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_499:
            v533 = NativeSupport.exceptionOccurred();
            // label LABEL_500:
            v208 = env;
            if (Pl.class == 0) {
                // goto LABEL_701;
            }
            if ((NativeSupport.raw(a1, v533, Pl.class)) == 0) {
                // goto LABEL_786;
            }
            // label LABEL_596:
            // goto LABEL_597;
        }
        v607 = env;
        v616 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v610[1] = v616;
        v610[2] = Long.TYPE;
        v619 = MethodType.methodType();
        v609 = env;
        v621 = NativeSupport.raw(a1, 3, Object.class, 0, v610, v599);
        v621[0] = v532;
        v621[1] = "\u00fc";
        v621[2] = v619;
        v866 = InternalUtil.invokeMethodHandle();
        v866 = InternalUtil.spreadOf();
        v627 = NewGlobalRef(v866);
        v866 = sub_46EF4360ED20(a1, 44322, v627);
        // label LABEL_312:
        v315 = env;
        if (Object.class == 0) {
            // goto LABEL_546;
        }
        v316 = NativeSupport.raw(a1, 3, Object.class, 0);
        v316[0] = self;
        if (Long.class == 0) {
            // goto LABEL_495;
        }
        if (Long.class == 0) {
            // goto LABEL_495;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_495;
        }
        v322 = Long.valueOf();
        v316[1] = v322;
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        v323 = Long.valueOf();
        v316[2] = v323;
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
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
        v327 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        if (Boolean.class == 0) {
            // goto LABEL_495;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_495;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        if (((int)((int)(v327.booleanValue()))) == 0) {
            // label LABEL_712:
            v533.a = arg0;
            if (((int)(NativeSupport.raw(44337, v866))) == 0) {
                v740 = Object.lookup();
                return;
                v742 = new Class[3];
                v742[0] = MethodHandles.Lookup.class;
                v742[1] = String.class;
                v742[2] = MethodType.class;
                v749 = MethodType.methodType();
                return;
                v740.findStatic();
                v758 = new Class[2];
                v758[0] = Integer.TYPE;
                v758[1] = Long.TYPE;
                v765 = MethodType.methodType();
                v767 = new Object[3];
                v767[0] = v740;
                v767[1] = "k";
                v767[2] = v765;
                v866 = InternalUtil.invokeMethodHandle();
                v866 = InternalUtil.spreadOf();
                v773 = NewGlobalRef(v866);
                v866 = sub_46EF4360ED20(a1, 44337, v773);
            }
            v775 = new Object[2];
            v779 = Integer.valueOf();
            v775[0] = v779;
            v783 = Long.valueOf();
            v775[1] = v783;
            v787 = InternalUtil.invokeSpread();
            self.G = LOBYTE(v787.intValue());
            return;
        }
        if (((int)(NativeSupport.raw(44325, v866))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_593;
            }
            if (lookup == 0) {
                // goto LABEL_593;
            }
            v330 = Object.lookup();
            // goto LABEL_593;
            v332 = env;
            if (Class.class == 0) {
                // goto LABEL_638;
            }
            v333 = NativeSupport.raw(a1, 3, Class.class, 0);
            v332 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_638;
            }
            NativeSupport.raw(a1, v333, 0, MethodHandles.Lookup.class);
            v332 = env;
            if (String.class == 0) {
                // goto LABEL_638;
            }
            NativeSupport.raw(a1, v333, 1, String.class);
            v332 = env;
            if (MethodType.class == 0) {
                // goto LABEL_638;
            }
            NativeSupport.raw(a1, v333, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_593;
            }
            v340 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            // goto LABEL_593;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_593;
            }
            v342 = env;
            if (self.findStatic == 0) {
                // goto LABEL_707;
            }
            v849 = NativeSupport.raw(a1, aBxes);
            v870 = v330.findStatic();
            // goto LABEL_593;
            v332 = env;
            if (Class.class == 0) {
                // goto LABEL_638;
            }
            v346 = NativeSupport.raw(a1, 2, Class.class, 0, v849, v340, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_593;
            }
            v350 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_706;
            }
            v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v346[0] = v352;
            v346[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_593;
            }
            v355 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            v332 = env;
            if (Object.class == 0) {
                // goto LABEL_638;
            }
            v357 = NativeSupport.raw(a1, 3, Object.class, 0, v346);
            v357[0] = v330;
            v357[1] = "r";
            v357[2] = v355;
            if (InternalUtil.class == 0) {
                // goto LABEL_593;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_593;
            }
            v866 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_593;
            }
            v866 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            v363 = NewGlobalRef(v866);
            v866 = sub_46EF4360ED20(a1, 44325, v363);
        }
        v315 = env;
        if (Object.class == 0) {
            // goto LABEL_546;
        }
        v365 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_495;
        }
        if (Long.class == 0) {
            // goto LABEL_495;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_495;
        }
        v371 = Long.valueOf();
        v365[0] = v371;
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        v372 = Long.valueOf();
        v365[1] = v372;
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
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
        v376 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        if (((int)(NativeSupport.raw(44328, v866))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_593;
            }
            if (lookup == 0) {
                // goto LABEL_593;
            }
            v378 = Object.lookup();
            // goto LABEL_593;
            v332 = env;
            if (Class.class == 0) {
                // goto LABEL_638;
            }
            v380 = NativeSupport.raw(a1, 3, Class.class, 0);
            v332 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_638;
            }
            NativeSupport.raw(a1, v380, 0, MethodHandles.Lookup.class);
            v332 = env;
            if (String.class == 0) {
                // goto LABEL_638;
            }
            NativeSupport.raw(a1, v380, 1, String.class);
            v332 = env;
            if (MethodType.class == 0) {
                // goto LABEL_638;
            }
            NativeSupport.raw(a1, v380, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_593;
            }
            v387 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            // goto LABEL_593;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_593;
            }
            v342 = env;
            if (self.findStatic == 0) {
                // goto LABEL_707;
            }
            v851 = NativeSupport.raw(a1, aBxes);
            v870 = v378.findStatic();
            // goto LABEL_593;
            v332 = env;
            if (Class.class == 0) {
                // goto LABEL_638;
            }
            v392 = NativeSupport.raw(a1, 3, Class.class, 0, v851, v387, MethodHandles.Lookup.class);
            v332 = env;
            if (Object.class == 0) {
                // goto LABEL_638;
            }
            NativeSupport.raw(a1, v392, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_593;
            }
            v350 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_706;
            }
            v398 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v392[1] = v398;
            v392[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_593;
            }
            v401 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            v332 = env;
            if (Object.class == 0) {
                // goto LABEL_638;
            }
            v403 = NativeSupport.raw(a1, 3, Object.class, 0, v392);
            v403[0] = v378;
            v403[1] = "\u00fc";
            v403[2] = v401;
            if (InternalUtil.class == 0) {
                // goto LABEL_593;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_593;
            }
            v866 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_593;
            }
            v866 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            v409 = NewGlobalRef(v866);
            v866 = sub_46EF4360ED20(a1, 44328, v409);
        }
        v315 = env;
        if (Object.class == 0) {
            // goto LABEL_546;
        }
        v411 = NativeSupport.raw(a1, 3, Object.class, 0, v365);
        v411[0] = v376;
        if (Long.class == 0) {
            // goto LABEL_495;
        }
        if (Long.class == 0) {
            // goto LABEL_495;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_495;
        }
        v417 = Long.valueOf();
        v411[1] = v417;
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        v418 = Long.valueOf();
        v411[2] = v418;
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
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
        v422 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        if (((int)(NativeSupport.raw(44330, v866))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_593;
            }
            if (lookup == 0) {
                // goto LABEL_593;
            }
            v424 = Object.lookup();
            // goto LABEL_593;
            v332 = env;
            if (Class.class == 0) {
                // goto LABEL_638;
            }
            v426 = NativeSupport.raw(a1, 3, Class.class, 0);
            v332 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_638;
            }
            NativeSupport.raw(a1, v426, 0, MethodHandles.Lookup.class);
            v332 = env;
            if (String.class == 0) {
                // goto LABEL_638;
            }
            NativeSupport.raw(a1, v426, 1, String.class);
            v332 = env;
            if (MethodType.class == 0) {
                // goto LABEL_638;
            }
            NativeSupport.raw(a1, v426, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_593;
            }
            v433 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            // goto LABEL_593;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_593;
            }
            v342 = env;
            if (self.findStatic == 0) {
                // goto LABEL_707;
            }
            NativeSupport.raw(a1, aBxes);
            v870 = v424.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            if (Double.class == 0) {
                // goto LABEL_593;
            }
            v350 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_706;
            }
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v332 = env;
            if (Class.class == 0) {
                // goto LABEL_638;
            }
            v441 = NativeSupport.raw(a1, 3, Class.class, 0);
            v332 = env;
            if (Object.class == 0) {
                // goto LABEL_638;
            }
            NativeSupport.raw(a1, v441, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_593;
            }
            v350 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_706;
            }
            v447 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v441[1] = v447;
            v441[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_593;
            }
            v450 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            v332 = env;
            if (Object.class == 0) {
                // goto LABEL_638;
            }
            v452 = NativeSupport.raw(a1, 3, Object.class, 0, v441, v433);
            v452[0] = v424;
            v452[1] = "\u00fc";
            v452[2] = v450;
            if (InternalUtil.class == 0) {
                // goto LABEL_593;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_593;
            }
            v866 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_593;
            }
            v866 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_593;
            }
            v458 = NewGlobalRef(v866);
            v866 = sub_46EF4360ED20(a1, 44330, v458);
        }
        v315 = env;
        if (Object.class == 0) {
            // goto LABEL_546;
        }
        v460 = NativeSupport.raw(a1, 3, Object.class, 0, v411);
        v460[0] = v422;
        if (Long.class == 0) {
            // goto LABEL_495;
        }
        if (Long.class == 0) {
            // goto LABEL_495;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_495;
        }
        v466 = Long.valueOf();
        v460[1] = v466;
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        v467 = Long.valueOf();
        v460[2] = v467;
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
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
        v471 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        if (Double.class == 0) {
            // goto LABEL_495;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_495;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        if (((int)(NativeSupport.raw(44333, v866))) != 0) {
            // goto LABEL_478;
        }
        if (Object.class == 0) {
            // goto LABEL_495;
        }
        if (lookup == 0) {
            // goto LABEL_495;
        }
        v474 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        // label LABEL_495:
        v530 = NativeSupport.exceptionOccurred();
        // goto LABEL_547;
        v332 = env;
        if (Class.class == 0) {
            // goto LABEL_638;
        }
        v476 = NativeSupport.raw(a1, 3, Class.class, 0);
        v332 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_638;
        }
        NativeSupport.raw(a1, v476, 0, MethodHandles.Lookup.class);
        v332 = env;
        if (String.class == 0) {
            // goto LABEL_638;
        }
        NativeSupport.raw(a1, v476, 1, String.class);
        v332 = env;
        if (MethodType.class == 0) {
            // goto LABEL_638;
        }
        NativeSupport.raw(a1, v476, 2, MethodType.class);
        // label LABEL_593:
        v628 = NativeSupport.exceptionOccurred();
        // label LABEL_594:
        v208 = env;
        if (Pl.class == 0) {
            // goto LABEL_701;
        }
        if ((NativeSupport.raw(a1, v628, Pl.class)) == 0) {
            // goto LABEL_786;
        }
        // goto LABEL_596;
        v342 = env;
        NativeSupport.raw(a1, aBxes);
        v870 = v474.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_593;
        }
        if (Double.class == 0) {
            // goto LABEL_593;
        }
        v350 = env;
        NativeSupport.raw(a1, Double.class, Double.TYPE);
        v332 = env;
        if (Class.class == 0) {
            // goto LABEL_638;
        }
        v492 = NativeSupport.raw(a1, 4, Class.class, 0);
        v492[0] = Double.TYPE;
        v332 = env;
        if (Object.class == 0) {
            // goto LABEL_638;
        }
        NativeSupport.raw(a1, v492, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_593;
        }
        v350 = env;
        v500 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v492[2] = v500;
        v492[3] = Long.TYPE;
        v503 = MethodType.class.method();
        v332 = env;
        v505 = NativeSupport.raw(a1, 3, Object.class, 0, v492, v483);
        v505[0] = v474;
        v505[1] = "P";
        v505[2] = v503;
        v866 = InternalUtil.invokeMethodHandle();
        v866 = InternalUtil.spreadOf();
        v511 = NewGlobalRef(v866);
        v866 = sub_46EF4360ED20(a1, 44333, v511);
        // label LABEL_478:
        v315 = env;
        v513 = NativeSupport.raw(a1, 4, Object.class, 0);
        if (Double.class == 0) {
            // goto LABEL_495;
        }
        if (Double.class == 0) {
            // goto LABEL_495;
        }
        if (Double.valueOf == 0) {
            // goto LABEL_495;
        }
        v517 = Double.valueOf();
        v513[0] = v517;
        if (NativeSupport.hasException()) {
            // goto LABEL_495;
        }
        v513[1] = 0;
        if (Long.class == 0) {
            // goto LABEL_495;
        }
        if (Long.class == 0) {
            // goto LABEL_495;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_495;
        }
        v523 = Long.valueOf();
        v513[2] = v523;
        if (NativeSupport.hasException()) {
            // goto LABEL_495;
        }
        v524 = Long.valueOf();
        v513[3] = v524;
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
        v528 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_495;
        }
        if (Double.class == 0) {
            // goto LABEL_495;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_495;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_495;
        }
        // goto LABEL_712;
        // label LABEL_546:
        v530 = NativeSupport.raw(a1);
        // label LABEL_547:
        v208 = env;
        if ((NativeSupport.raw(a1, v530, Pl.class)) != 0) {
            // label LABEL_597:
            if (((int)(NativeSupport.raw(44335, v866))) == 0) {
                v644 = Object.lookup();
                return;
                v646 = new Class[3];
                v646[0] = MethodHandles.Lookup.class;
                v646[1] = String.class;
                v646[2] = MethodType.class;
                v653 = MethodType.methodType();
                return;
                v644.findStatic();
                return;
                v658 = new Class[3];
                v658[0] = Object.class;
                v658[1] = Long.TYPE;
                v658[2] = Long.TYPE;
                v667 = MethodType.methodType();
                v669 = new Object[3];
                v669[0] = v644;
                v669[1] = "P";
                v669[2] = v667;
                v866 = InternalUtil.invokeMethodHandle();
                v866 = InternalUtil.spreadOf();
                v675 = NewGlobalRef(v866);
                v866 = sub_46EF4360ED20(a1, 44335, v675);
            }
            v631 = new Object[3];
            v631[0] = v530;
            v636 = Long.valueOf();
            v631[1] = v636;
            v637 = Long.valueOf();
            v631[2] = v637;
            v641 = InternalUtil.invokeSpread();
            if (v641 == 0) {
                // label LABEL_827:
                return;
            }
            // goto LABEL_259;
            return;
        }
        // label LABEL_786:
        Throw(v530);
        return;
        // label LABEL_701:
        NativeSupport.raw(a1);
        // goto LABEL_786;
        // goto LABEL_593;
        // label LABEL_638:
        v628 = NativeSupport.raw(a1);
        // goto LABEL_594;
        // goto LABEL_593;
        // label LABEL_706:
        v628 = NativeSupport.raw(a1);
        // goto LABEL_594;
        // label LABEL_707:
        v628 = NativeSupport.raw(a1);
        // goto LABEL_594;
        // goto LABEL_499;
        // label LABEL_708:
        v533 = NativeSupport.raw(a1);
        // goto LABEL_500;
        // goto LABEL_499;
        v533 = NativeSupport.raw(a1);
        // goto LABEL_500;
    }

    // native EA: 0x46ef3a5d23b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void u(Object[] arg0) {
        Object[] stack = new Object[256];
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v34;
            long v39;
            long v40;
            long v45;
            long v48;
            long v53;
            long v58;
            long v59;
            long v63;
            long v72;
            long v74;
            long v81;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v109;
            long v111;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            long v128;
            long v130;
            long v137;
            long v142;
            long v148;
            long v151;
            long v153;
            long v159;
            byte v160;
            long v162;
            long v163;
            long v167;
            long v170;
            long v174;
            long v176;
            long v181;
            long v182;
            long v187;
            long v189;
            long v192;
            long v193;
            long v195;
            long v197;
            long v198;
            long v204;
            long v205;
            long v209;
            long v211;
            long v212;
            long v214;
            long v215;
            byte v218;
            long v220;
            long v227;
            long v229;
            long v234;
            long v235;
            long v240;
            long v242;
            long v245;
            long v246;
            long v249;
            long v250;
            long v256;
            long v257;
            long v261;
            long v263;
            long v266;
            long v269;
            long v273;
            long v275;
            long v280;
            long v281;
            long v286;
            long v288;
            long v291;
            long v292;
            long v293;
            long v300;
            long v302;
            long v313;
            long v316;
            long v318;
            long v320;
            long v323;
            long v331;
            long v338;
            long v342;
            long v346;
            long v348;
            long v350;
            long v352;
            long v355;
            long v360;
            long v361;
            long v365;
            long v367;
            long v369;
            long v376;
            long v381;
            long v390;
            long v392;
            long v398;
            long v401;
            long v403;
            long v410;
            long v415;
            long v423;
            long v425;
            long v431;
            long v433;
            long v439;
            long v443;
            long v449;
            long v452;
            long v458;
            long v463;
            long v465;
            long v467;
            long v469;
            long v471;
            long v477;
            long v478;
            long v479;
            long v480;
            long v484;
            long v487;
            long v489;

        if (arg0 == 0) {
            // goto LABEL_81;
        }
        if (arg0.length <= 0) {
            // goto LABEL_81;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_81:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_83:
            return;
        }
        v480 = arg0[0].longValue();
        v15 = hM.b ^ v480;
        if (((int)(NativeSupport.raw(44338, v477))) == 0) {
            v72 = Object.lookup();
            return;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            v72.findStatic();
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v72;
            v100[1] = "P";
            v100[2] = v98;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 44338, v106);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v479 = v27.intValue();
        v480 = v479;
        if (v479 == 0) {
            // label LABEL_40:
            if (((int)(NativeSupport.raw(44355, v477))) == 0) {
                v128 = Object.lookup();
                return;
                v130 = new Class[3];
                v130[0] = MethodHandles.Lookup.class;
                v130[1] = String.class;
                v130[2] = MethodType.class;
                v137 = MethodType.methodType();
                return;
                v478 = v128.findStatic();
                return;
                v142 = new Class[2];
                v148 = GetStaticObjectField(Long.class);
                v142[0] = v148;
                v142[1] = Long.TYPE;
                v151 = MethodType.methodType();
                v153 = new Object[3];
                v153[0] = v128;
                v153[1] = "P";
                v153[2] = v151;
                v477 = InternalUtil.invokeMethodHandle();
                v477 = InternalUtil.spreadOf();
                v159 = NewGlobalRef(v477);
                v477 = sub_46EF4360ED20(a1, 44355, v159);
            }
            v34 = new Object[2];
            v39 = Long.valueOf();
            v34[0] = v39;
            v40 = Long.valueOf();
            v34[1] = v40;
            v45 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(44356, v477))) == 0) {
                v478 = Object.lookup();
                v300 = env;
                NativeSupport.raw(a1, Boolean.class);
                v302 = new Class[1];
                v302[0] = Object.class;
                v489 = MethodType.methodType();
                v313 = new Class[1];
                v316 = env;
                NativeSupport.raw(a1, v313, 0);
                v469 = (int)(((int)(v313 >>> 32)) >>> 32);
                v318 = MethodType.methodType();
                v469 = 6;
                v487 = MethodHandleNatives.linkMethodHandleConstant();
                v320 = new Class[1];
                v320[0] = YW.class;
                v484 = MethodType.methodType();
                return;
                v323 = new Class[6];
                v323[0] = MethodHandles.Lookup.class;
                v323[1] = String.class;
                v323[2] = MethodType.class;
                v323[3] = MethodType.class;
                v323[4] = MethodHandle.class;
                v323[5] = MethodType.class;
                v331 = MethodType.methodType();
                v478 = v478.findStatic();
                return;
                v471 = new Class[0];
                v338 = MethodType.methodType();
                v342 = new Object[6];
                v342[0] = v478;
                v342[1] = "test";
                v342[2] = v338;
                v342[3] = v489;
                v342[4] = v487;
                v342[5] = v484;
                v477 = InternalUtil.invokeMethodHandle();
                v477 = InternalUtil.spreadOf();
                v346 = NewGlobalRef(v477);
                v477 = sub_46EF4360ED20(a1, 44356, v346);
            }
            new Object[0];
            v48 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(44359, v477))) == 0) {
                v401 = Object.lookup();
                return;
                v403 = new Class[3];
                v403[0] = MethodHandles.Lookup.class;
                v403[1] = String.class;
                v403[2] = MethodType.class;
                v410 = MethodType.methodType();
                return;
                v401.findStatic();
                return;
                v415 = new Class[2];
                v415[0] = Long.TYPE;
                v415[1] = Long.TYPE;
                v423 = MethodType.methodType();
                v425 = new Object[3];
                v425[0] = v401;
                v425[1] = "r";
                v425[2] = v423;
                v477 = InternalUtil.invokeMethodHandle();
                v477 = InternalUtil.spreadOf();
                v431 = NewGlobalRef(v477);
                v477 = sub_46EF4360ED20(a1, 44359, v431);
            }
            v53 = new Object[2];
            v58 = Long.valueOf();
            v53[0] = v58;
            v59 = Long.valueOf();
            v53[1] = v59;
            v63 = InternalUtil.invokeSpread();
            if (v45 != 0) {
                v480 = v45.u(self, v48, K3.T, stack[3]);
                self.O = v480;
                return;
            }
            // goto LABEL_83;
        }
        // goto LABEL_26;
        v108 = env;
        if (NullPointerException.class == 0) {
            v109 = NativeSupport.raw(a1);
            v111 = env;
            if (Pl.class == 0) {
                // goto LABEL_215;
            }
            if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                if ((v109 instanceof Pl) == 0) {
                    // goto LABEL_354;
                }
                // label LABEL_190:
                // goto LABEL_191;
            }
            // goto LABEL_117;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_26:
        if (v109.O == 0) {
            // label LABEL_39:
            // goto LABEL_40;
        }
        v480 = v479;
        if (self == 0) {
            v214 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_283;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_211:
                v215 = NativeSupport.exceptionOccurred();
                // goto LABEL_212;
            }
        }
        if (hM.class == 0) {
            // goto LABEL_211;
        }
        if (self.O == 0) {
            // goto LABEL_211;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        if (nI.class == 0) {
            // goto LABEL_211;
        }
        if (self.h == 0) {
            // goto LABEL_211;
        }
        if (self.O != 0) {
            v479 = (int)(self.O.h());
            if (((int)v479) == 0) {
                return;
            }
            // goto LABEL_39;
            // goto LABEL_211;
        }
        v214 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_211;
        // label LABEL_283:
        v215 = NativeSupport.raw(a1);
        // label LABEL_212:
        v111 = env;
        if ((NativeSupport.raw(a1, v215, Pl.class)) == 0) {
            v218 = v215 instanceof Pl;
            // goto LABEL_259;
        }
        // label LABEL_239:
        // goto LABEL_240;
        // label LABEL_215:
        NativeSupport.raw(a1);
        // label LABEL_216:
        // goto LABEL_354;
        v109 = NativeSupport.exceptionOccurred();
        v111 = env;
        if (Pl.class == 0) {
            // goto LABEL_215;
        }
        if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
            v160 = v109 instanceof Pl;
            // label LABEL_189:
            if (v160 == 0) {
                // label LABEL_354:
                Throw(v109);
                return;
            }
            // goto LABEL_190;
        }
        // label LABEL_117:
        if (((int)(NativeSupport.raw(44339, v477))) != 0) {
            // goto LABEL_118;
        }
        // label LABEL_162:
        v163 = NativeSupport.exceptionOccurred();
        // label LABEL_187:
        v195 = env;
        if (Pl.class == 0) {
            // goto LABEL_353;
        }
        v160 = NativeSupport.raw(a1, v163, Pl.class);
        // goto LABEL_189;
        v114 = env;
        if (Class.class == 0) {
            // goto LABEL_186;
        }
        v167 = NativeSupport.raw(a1, 3, Class.class, 0);
        v114 = env;
        // label LABEL_186:
        v163 = NativeSupport.raw(a1);
        // goto LABEL_187;
        NativeSupport.raw(a1, v167, 2, v170);
        if (methodType == 0) {
            // goto LABEL_162;
        }
        v174 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        // goto LABEL_162;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_162;
        }
        v176 = env;
        if (self.findStatic == 0) {
            v163 = NativeSupport.raw(a1);
            // goto LABEL_187;
        }
        v463 = NativeSupport.raw(a1, aBxes);
        v162.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (Pl.class == 0) {
            // goto LABEL_330;
        }
        v181 = env;
        if (Class.class == 0) {
            // goto LABEL_423;
        }
        v182 = NativeSupport.raw(a1, 3, Class.class, 0, v463, v174);
        v181 = env;
        if (Object.class == 0) {
            // goto LABEL_423;
        }
        NativeSupport.raw(a1, v182, 0, Object.class);
        v187 = env;
        if (Long.TYPE == 0) {
            v193 = NativeSupport.raw(a1);
            // goto LABEL_424;
        }
        v189 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v182[1] = v189;
        v182[2] = Long.TYPE;
        v192 = Object.methodType();
        v181 = env;
        v433 = NativeSupport.raw(a1, 3, Object.class, 0, v182);
        v433[0] = v162;
        v433[1] = "P";
        v433[2] = v192;
        v477 = InternalUtil.invokeMethodHandle();
        v477 = InternalUtil.spreadOf();
        v439 = NewGlobalRef(v477);
        v477 = sub_46EF4360ED20(a1, 44339, v439);
        // label LABEL_118:
        v114 = env;
        v115 = NativeSupport.raw(a1, 3, Object.class, 0);
        v115[0] = v109;
        v121 = Long.valueOf();
        v115[1] = v121;
        v122 = Long.valueOf();
        v115[2] = v122;
        v126 = InternalUtil.invokeSpread();
        if (v126 != 0) {
            Throw();
        } else {
            v348 = env;
            if (NullPointerException.class == 0) {
                v163 = NativeSupport.raw(a1);
                // goto LABEL_187;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_162;
        // goto LABEL_186;
        // goto LABEL_185;
        // label LABEL_423:
        v193 = NativeSupport.raw(a1);
        // goto LABEL_424;
        // label LABEL_185:
        v193 = NativeSupport.exceptionOccurred();
        // label LABEL_424:
        if ((v193 instanceof Pl) == 0) {
            // goto LABEL_447;
        }
        // label LABEL_191:
        if (((int)(NativeSupport.raw(44342, v477))) != 0) {
            // goto LABEL_192;
        }
        if (Object.class == 0) {
            // goto LABEL_208;
        }
        if (lookup == 0) {
            // goto LABEL_208;
        }
        v211 = Object.lookup();
        // goto LABEL_208;
        v197 = env;
        if (Class.class == 0) {
            // goto LABEL_236;
        }
        v220 = NativeSupport.raw(a1, 3, Class.class, 0);
        v197 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v220, 0, MethodHandles.Lookup.class);
        v197 = env;
        if (String.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v220, 1, String.class);
        v197 = env;
        if (MethodType.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v220, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_208;
        }
        v227 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        // goto LABEL_208;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_208;
        }
        v229 = env;
        if (self.findStatic == 0) {
            v212 = NativeSupport.raw(a1);
            // goto LABEL_237;
        }
        v465 = NativeSupport.raw(a1, aBxes);
        v211.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        if (Pl.class == 0) {
            // label LABEL_330:
            v109 = NativeSupport.exceptionOccurred();
            // goto LABEL_216;
        }
        v234 = env;
        if (Class.class == 0) {
            // goto LABEL_434;
        }
        v235 = NativeSupport.raw(a1, 3, Class.class, 0, v465, v227);
        v234 = env;
        if (Object.class == 0) {
            // goto LABEL_434;
        }
        NativeSupport.raw(a1, v235, 0, Object.class);
        v240 = env;
        if (Long.TYPE == 0) {
            v246 = NativeSupport.raw(a1);
            // goto LABEL_435;
        }
        v242 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v235[1] = v242;
        v235[2] = Long.TYPE;
        v245 = MethodType.methodType();
        v234 = env;
        v443 = NativeSupport.raw(a1, 3, Object.class, 0, v235);
        v443[0] = v211;
        v443[1] = "P";
        v443[2] = v245;
        v477 = InternalUtil.invokeMethodHandle();
        v477 = InternalUtil.spreadOf();
        v449 = NewGlobalRef(v477);
        v477 = sub_46EF4360ED20(a1, 44342, v449);
        // label LABEL_192:
        v197 = env;
        v198 = NativeSupport.raw(a1, 3, Object.class, 0);
        v198[0] = v193;
        if (Long.class == 0) {
            // goto LABEL_208;
        }
        if (Long.class == 0) {
            // goto LABEL_208;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_208;
        }
        v204 = Long.valueOf();
        v198[1] = v204;
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        v205 = Long.valueOf();
        v198[2] = v205;
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_208;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_208;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_208;
        }
        v209 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        if (v209 != 0) {
            Throw();
            // label LABEL_208:
            v212 = NativeSupport.exceptionOccurred();
            // goto LABEL_237;
        }
        v350 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_208;
        v212 = NativeSupport.raw(a1);
        // label LABEL_237:
        v195 = env;
        if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
            // goto LABEL_354;
        }
        // goto LABEL_239;
        // label LABEL_353:
        NativeSupport.raw(a1);
        // goto LABEL_354;
        // label LABEL_236:
        v212 = NativeSupport.raw(a1);
        // goto LABEL_237;
        // goto LABEL_235;
        // label LABEL_434:
        v246 = NativeSupport.raw(a1);
        // goto LABEL_435;
        // label LABEL_235:
        v246 = NativeSupport.exceptionOccurred();
        // label LABEL_435:
        if ((v246 instanceof Pl) == 0) {
            // goto LABEL_447;
        }
        // label LABEL_240:
        if (((int)(NativeSupport.raw(44347, v477))) != 0) {
            // goto LABEL_241;
        }
        if (Object.class == 0) {
            // goto LABEL_337;
        }
        if (lookup == 0) {
            // goto LABEL_337;
        }
        v263 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_257;
        }
        // goto LABEL_337;
        v249 = env;
        if (Class.class == 0) {
            // goto LABEL_280;
        }
        v266 = NativeSupport.raw(a1, 3, Class.class, 0);
        v249 = env;
        // label LABEL_280:
        v293 = NativeSupport.raw(a1);
        // goto LABEL_338;
        NativeSupport.raw(a1, v266, 2, v269);
        if (methodType == 0) {
            // goto LABEL_337;
        }
        v273 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_257;
        }
        // goto LABEL_337;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_337;
        }
        v275 = env;
        if (self.findStatic == 0) {
            v293 = NativeSupport.raw(a1);
            // goto LABEL_338;
        }
        v467 = NativeSupport.raw(a1, aBxes);
        v263.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_257:
            v109 = NativeSupport.exceptionOccurred();
            v195 = env;
            v218 = NativeSupport.raw(a1, v109, Pl.class);
            // label LABEL_259:
            if (v218 == 0) {
                // goto LABEL_354;
            }
            // goto LABEL_340;
            // goto LABEL_353;
        }
        if (Pl.class == 0) {
            // goto LABEL_330;
        }
        v280 = env;
        if (Class.class == 0) {
            // goto LABEL_444;
        }
        v281 = NativeSupport.raw(a1, 3, Class.class, 0, v467, v273);
        v280 = env;
        if (Object.class == 0) {
            // goto LABEL_444;
        }
        NativeSupport.raw(a1, v281, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_279:
            v292 = NativeSupport.exceptionOccurred();
            // goto LABEL_445;
        }
        v286 = env;
        if (Long.TYPE == 0) {
            v292 = NativeSupport.raw(a1);
            // goto LABEL_445;
        }
        v288 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v281[1] = v288;
        v281[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_279;
        }
        v291 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        v280 = env;
        if (Object.class == 0) {
            // label LABEL_444:
            v292 = NativeSupport.raw(a1);
            // label LABEL_445:
            if ((v292 instanceof Pl) != 0) {
                // goto LABEL_341;
            }
            // label LABEL_447:
            Throw(v292);
            return;
        }
        v452 = NativeSupport.raw(a1, 3, Object.class, 0, v281);
        v452[0] = v263;
        v452[1] = "P";
        v452[2] = v291;
        if (InternalUtil.class == 0) {
            // goto LABEL_279;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_279;
        }
        v477 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_279;
        }
        v477 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        v458 = NewGlobalRef(v477);
        v477 = sub_46EF4360ED20(a1, 44347, v458);
        // label LABEL_241:
        v249 = env;
        if (Object.class == 0) {
            // goto LABEL_280;
        }
        v250 = NativeSupport.raw(a1, 3, Object.class, 0);
        v250[0] = v292;
        if (Long.class == 0) {
            // goto LABEL_337;
        }
        if (Long.class == 0) {
            // goto LABEL_337;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_337;
        }
        v256 = Long.valueOf();
        v250[1] = v256;
        if (NativeSupport.hasException()) {
            // goto LABEL_337;
        }
        v257 = Long.valueOf();
        v250[2] = v257;
        if (NativeSupport.hasException()) {
            // goto LABEL_337;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_337;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_337;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_337;
        }
        v261 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_337;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_337;
        }
        if (v261 != 0) {
            Throw();
            // label LABEL_337:
            v293 = NativeSupport.exceptionOccurred();
            // goto LABEL_338;
        }
        v352 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_337;
        v293 = NativeSupport.raw(a1);
        // label LABEL_338:
        v195 = env;
        if (Pl.class == 0) {
            // goto LABEL_353;
        }
        if ((NativeSupport.raw(a1, v293, Pl.class)) == 0) {
            // goto LABEL_354;
        }
        // label LABEL_340:
        // label LABEL_341:
        if (((int)(NativeSupport.raw(44349, v477))) == 0) {
            v367 = Object.lookup();
            return;
            v369 = new Class[3];
            v369[0] = MethodHandles.Lookup.class;
            v369[1] = String.class;
            v369[2] = MethodType.class;
            v376 = MethodType.methodType();
            return;
            v367.findStatic();
            return;
            v381 = new Class[3];
            v381[0] = Object.class;
            v381[1] = Long.TYPE;
            v381[2] = Long.TYPE;
            v390 = MethodType.methodType();
            v392 = new Object[3];
            v392[0] = v367;
            v392[1] = "P";
            v392[2] = v390;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v398 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 44349, v398);
        }
        v355 = new Object[3];
        v355[0] = v293;
        v360 = Long.valueOf();
        v355[1] = v360;
        v361 = Long.valueOf();
        v355[2] = v361;
        v365 = InternalUtil.invokeSpread();
        if (v365 != 0) {
            Throw();
        }
    }

    // native EA: 0x46ef3a5d77a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void V(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v35;
            long v37;
            long v44;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v75;
            long v79;
            long v80;
            long v81;
            long v83;
            long v86;
            long v87;
            long v93;
            long v94;
            long v98;
            byte v99;
            long v101;
            long v102;
            long v104;
            long v106;
            long v111;
            long v112;
            long v116;
            long v119;
            long v121;
            long v128;
            long v133;
            long v142;
            long v144;
            long v150;
            long v152;
            long v159;
            long v161;
            long v166;
            long v167;
            long v172;
            long v174;
            long v177;
            long v178;
            long v182;
            long v188;
            long v193;
            long v197;
            long v198;
            long v199;
            long v200;

        v199 = 0;
        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // goto LABEL_124;
                    }
                    v198 = arg0[0].longValue();
                    v15 = hM.b ^ v198;
                    if (((int)(NativeSupport.raw(44352, v200))) == 0) {
                        v35 = Object.lookup();
                        return;
                        v37 = new Class[3];
                        v37[0] = MethodHandles.Lookup.class;
                        v37[1] = String.class;
                        v37[2] = MethodType.class;
                        v44 = MethodType.methodType();
                        v35.findStatic();
                        v52 = new Class[2];
                        v58 = GetStaticObjectField(Long.class);
                        v52[0] = v58;
                        v52[1] = Long.TYPE;
                        v61 = MethodType.methodType();
                        v63 = new Object[3];
                        v63[0] = v35;
                        v63[1] = "P";
                        v63[2] = v61;
                        v200 = InternalUtil.invokeMethodHandle();
                        v200 = InternalUtil.spreadOf();
                        v69 = NewGlobalRef(v200);
                        v200 = sub_46EF4360ED20(a1, 44352, v69);
                    }
                    v17 = new Object[2];
                    v22 = Long.valueOf();
                    v17[0] = v22;
                    v23 = Long.valueOf();
                    v17[1] = v23;
                    v27 = InternalUtil.invokeSpread();
                    v197 = v27.intValue();
                    v198 = v197;
                    if (v197 != 0) {
                        // goto LABEL_25;
                    }
                    // goto LABEL_62;
                    v79 = env;
                    if (NullPointerException.class == 0) {
                        v80 = NativeSupport.raw(a1);
                        // label LABEL_85:
                        v83 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
                                v99 = v80 instanceof Pl;
                                // label LABEL_110:
                                if (v99 != 0) {
                                    // label LABEL_112:
                                    if (((int)(NativeSupport.raw(44354, v200))) == 0) {
                                        v119 = Object.lookup();
                                        return;
                                        v121 = new Class[3];
                                        v121[0] = MethodHandles.Lookup.class;
                                        v121[1] = String.class;
                                        v121[2] = MethodType.class;
                                        v128 = MethodType.methodType();
                                        return;
                                        v119.findStatic();
                                        return;
                                        v133 = new Class[3];
                                        v133[0] = Object.class;
                                        v133[1] = Long.TYPE;
                                        v133[2] = Long.TYPE;
                                        v142 = MethodType.methodType();
                                        v144 = new Object[3];
                                        v144[0] = v119;
                                        v144[1] = "P";
                                        v144[2] = v142;
                                        v200 = InternalUtil.invokeMethodHandle();
                                        v200 = InternalUtil.spreadOf();
                                        v150 = NewGlobalRef(v200);
                                        v200 = sub_46EF4360ED20(a1, 44354, v150);
                                    }
                                    v106 = new Object[3];
                                    v106[0] = v80;
                                    v111 = Long.valueOf();
                                    v106[1] = v111;
                                    v112 = Long.valueOf();
                                    v106[2] = v112;
                                    v116 = InternalUtil.invokeSpread();
                                    if (v116 != 0) {
                                        Throw();
                                        return;
                                    }
                                    // label LABEL_124:
                                    return;
                                }
                                // label LABEL_128:
                                Throw(v80);
                                return;
                            }
                            if (((int)(NativeSupport.raw(44353, v200))) != 0) {
                                // label LABEL_88:
                                v86 = env;
                                v87 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v87[0] = v80;
                                if (Long.class == 0) {
                                    // goto LABEL_107;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_107;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_107;
                                }
                                v93 = Long.valueOf();
                                v87[1] = v93;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_107;
                                }
                                v94 = Long.valueOf();
                                v87[2] = v94;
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
                                v98 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_107;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_107;
                                }
                                if (v98 == 0) {
                                    // goto LABEL_181;
                                }
                                Throw();
                                // goto LABEL_107;
                                // label LABEL_177:
                                v102 = NativeSupport.raw(a1);
                                // goto LABEL_108;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_107;
                            }
                            if (lookup == 0) {
                                // goto LABEL_107;
                            }
                            v101 = Object.lookup();
                            // goto LABEL_107;
                            v86 = env;
                            if (Class.class == 0) {
                                // goto LABEL_177;
                            }
                            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v86 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_177;
                            }
                            NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
                            v86 = env;
                            if (String.class == 0) {
                                // goto LABEL_177;
                            }
                            NativeSupport.raw(a1, v152, 1, String.class);
                            v86 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_177;
                            }
                            NativeSupport.raw(a1, v152, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_107;
                            }
                            v159 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_107;
                            }
                            // goto LABEL_107;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_107;
                            }
                            v161 = env;
                            if (self.findStatic == 0) {
                                v102 = NativeSupport.raw(a1);
                                // goto LABEL_108;
                            }
                            v193 = NativeSupport.raw(a1, aBxes);
                            v101.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_107;
                            }
                            v166 = env;
                            v167 = NativeSupport.raw(a1, 3, Class.class, 0, v193, v159);
                            v166 = env;
                            NativeSupport.raw(a1, v167, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_176;
                            }
                            v172 = env;
                            if (Long.TYPE == 0) {
                                v178 = NativeSupport.raw(a1);
                                // goto LABEL_195;
                            }
                            v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v167[1] = v174;
                            v167[2] = Long.TYPE;
                            // label LABEL_176:
                            // label LABEL_195:
                            if ((v178 instanceof Pl) == 0) {
                                Throw(v178);
                                return;
                            }
                            // goto LABEL_112;
                            v166 = env;
                            v182 = NativeSupport.raw(a1, 3, Object.class, 0, v167);
                            v182[0] = v101;
                            v182[1] = "P";
                            v182[2] = v177;
                            v200 = InternalUtil.invokeMethodHandle();
                            v200 = InternalUtil.spreadOf();
                            v188 = NewGlobalRef(v200);
                            v200 = sub_46EF4360ED20(a1, 44353, v188);
                            // goto LABEL_88;
                            // goto LABEL_176;
                            v178 = NativeSupport.raw(a1);
                            // goto LABEL_195;
                            v81 = NativeSupport.exceptionOccurred();
                        } else {
                            NativeSupport.raw(a1);
                        }
                        // goto LABEL_128;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_62:
                    if (v178.O == 0) {
                        return;
                    }
                    if (self == 0) {
                        v75 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_183;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // label LABEL_107:
                            v102 = NativeSupport.exceptionOccurred();
                            // label LABEL_108:
                            v104 = env;
                            if (Pl.class == 0) {
                                NativeSupport.raw(a1);
                                // goto LABEL_128;
                            }
                            v99 = NativeSupport.raw(a1, v102, Pl.class);
                            // goto LABEL_110;
                        }
                    }
                    if (hM.class == 0) {
                        // goto LABEL_107;
                    }
                    if (self.O == 0) {
                        // goto LABEL_107;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    if (K3.class == 0) {
                        // goto LABEL_107;
                    }
                    if (K3.class == 0) {
                        // goto LABEL_107;
                    }
                    v75 = env;
                    if (K3.F == 0) {
                        // goto LABEL_183;
                    }
                    v198 = NativeSupport.raw(a1, K3.class, K3.F);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    if (nI.class == 0) {
                        // goto LABEL_107;
                    }
                    if (self.A == 0) {
                        // goto LABEL_107;
                    }
                    if (self.O != 0) {
                        self.O.A(v198);
                        // label LABEL_25:
                        self.O = 0;
                        return;
                        // goto LABEL_107;
                    }
                    // label LABEL_181:
                    v75 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_107;
                    // label LABEL_183:
                    v102 = NativeSupport.raw(a1);
                    // goto LABEL_108;
                    v80 = NativeSupport.exceptionOccurred();
                    // goto LABEL_85;
                }
            }
        }
    }

    // native EA: 0x46ef3a5d9a60  (()La/bZ;)
    // lift confidence: high
    public bZ T() {
            return self.w;
    }

    // native EA: 0x46ef3a5d9b60  (()La/ri;)
    // lift confidence: high
    public ri i() {
            return self.r;
    }

    // native EA: 0x46ef3a5d9c60  (()La/ri;)
    // lift confidence: high
    public ri m() {
            return self.d;
    }

    // native EA: 0x46ef3a5d9d60  (()La/bZ;)
    // lift confidence: high
    public bZ w() {
            return self.j;
    }

    // native EA: 0x46ef3a5d9e60  (()La/ri;)
    // lift confidence: high
    public ri J() {
            return self.F;
    }

    // native EA: 0x46ef3a5d9f60  (()La/ri;)
    // lift confidence: high
    public ri O() {
            return self.c;
    }

    // native EA: 0x46ef3a5da060  (()La/bZ;)
    // lift confidence: high
    public bZ z() {
            return self.N;
    }

    // native EA: 0x46ef3a5da160  (()La/ri;)
    // lift confidence: high
    public ri z() {
            return self.q;
    }

    // native EA: 0x46ef3a5da260  (()La/bE;)
    // lift confidence: high
    public bE H() {
            return self.f;
    }

    // native EA: 0x46ef3a5da360  (()La/bN;)
    // lift confidence: high
    public bN P() {
            return self.R;
    }

    // native EA: 0x46ef3a5da460  (()La/ri;)
    // lift confidence: high
    public ri q() {
            return self.D;
    }

    // native EA: 0x46ef3a5da560  (()La/bN;)
    // lift confidence: high
    public bN V() {
            return self.I;
    }

    // native EA: 0x46ef3a5da660  (()La/AQ;)
    // lift confidence: high
    public AQ c() {
            return self.l;
    }

    // native EA: 0x46ef3a5da760  (()F)
    // lift confidence: high
    public float Z() {
            return self.E;
    }

    // native EA: 0x46ef3a5da870  (()F)
    // lift confidence: high
    public float o() {
            return self.V;
    }

    // native EA: 0x46ef3a5da980  (()La/SI;)
    // lift confidence: high
    public SI p() {
            return self.z;
    }

    // native EA: 0x46ef3a5daa80  (()I)
    // lift confidence: high
    public int I() {
            return self.U;
    }

    // native EA: 0x46ef3a5dab80  (()Z)
    // lift confidence: high
    public boolean M() {
            return (self.M != 0);
    }

    // native EA: 0x46ef3a5dac80  (()Z)
    // lift confidence: high
    public boolean f() {
            return (self.k != 0);
    }

    // native EA: 0x46ef3a5dad80  (()D)
    // lift confidence: high
    public double Q() {
            return self.a;
    }

    // native EA: 0x46ef3a5dae90  (()Z)
    // lift confidence: high
    public boolean Z() {
            return (self.G != 0);
    }

    // native EA: 0x46ef3a5daf90  (()La/nI;)
    // lift confidence: high
    public nI P() {
            return self.O;
    }

    // native EA: 0x46ef3a5db090  ((La/YW;)Z)
    // lift confidence: medium
    private static boolean lambda$ensurePacketSession$0(YW arg0) {
        return false;
    }

    // native EA: 0x46ef3a5db0a0  (()Z)
    // lift confidence: high
    private boolean lambda$queueAttack$0() {
            return (self.M != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a5db1a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3a5db1b0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3a5db940  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x603C;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hM.n == 0) {
            // goto LABEL_206;
        }
        v158 = hM.n.get(v9);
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
        if (hM.h == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hM.h.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hM.h, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hM.h, v40, 2);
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
        if (hM.o == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hM.o.get(v158);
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
            if (((int)(NativeSupport.raw(44366, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 44366, v119);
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
            if (((int)(NativeSupport.raw(44369, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 44369, v125);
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
                        if (((int)(NativeSupport.raw(44375, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4D0068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 44375, v155);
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
            if (hM.class == 0) {
                // goto LABEL_185;
            }
            if (hM.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hM.o == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hM.class, hM.o);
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
        if (hM.n == 0) {
            // goto LABEL_206;
        }
        v158 = hM.n.putIfAbsent(v9);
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

    // native EA: 0x46ef3a5ddc20  ((IJIIJ)I)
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

    // native EA: 0x46ef3a5ddcf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hM.a(v73);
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

    // native EA: 0x46ef3a5de8f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hM.class == 0) {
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
        if (((int)(NativeSupport.raw(44377, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 44377, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(44378, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 44378, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(44379, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 44379, v86);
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

    // native EA: 0x46ef3a5dfb60  ((JJ)I)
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
        if (hM.class == 0) {
            // goto LABEL_138;
        }
        if (hM.s == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hM.s == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hM.s.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hM.s[0] != 0) {
            // goto LABEL_7;
        }
        if (hM.class == 0) {
            // goto LABEL_138;
        }
        if (hM.p == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hM.p == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hM.p.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hM.p[0] != 0) && ((hM.p[0] instanceof String) != 0)) {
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
                    v62 = ((-2) + ((v5 >> 35) & 0x7F)) + ((((-2) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hM.p[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hM.p[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hM.p[0].toCharArray();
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
                        if (hM.class == 0) {
                            break;
                        }
                        if (hM.s == 0) {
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
                        if (hM.s == 0) {
                            // goto LABEL_135;
                        }
                        hM.s[(int)v6] = v50;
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

    // native EA: 0x46ef3a5e0a20  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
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
            long v76;
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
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
            long v364;
            long v366;
            long v368;
            long v370;
            long v372;
            long v374;
            long v376;
            long v378;
            long v380;
            long v382;
            long v384;
            long v386;
            long v388;
            long v390;
            long v392;
            long v394;
            long v396;
            long v398;
            long v400;
            long v402;
            long v404;
            long v406;
            long v408;
            long v410;
            long v412;
            long v414;
            long v416;
            long v418;
            long v420;
            long v422;
            long v424;
            long v426;
            long v428;
            long v430;
            long v432;
            long v434;
            long v436;
            long v438;
            long v440;
            long v442;
            long v444;
            long v446;
            long v448;
            long v450;
            long v452;
            long v454;
            long v456;
            long v458;
            long v460;
            long v462;
            long v464;
            long v466;
            long v468;
            long v470;
            long v472;
            long v474;
            long v476;
            long v478;
            long v480;
            long v482;
            long v484;
            long v486;
            long v488;
            long v490;
            long v492;
            long v494;
            long v496;
            long v498;
            long v500;
            long v502;
            long v504;
            long v506;
            long v508;
            long v510;
            long v512;
            long v514;
            long v515;
            long v516;
            long v517;
            long v518;
            long v519;
            long v520;
            long v521;
            long v522;
            long v523;
            long v524;
            long v525;
            long v526;
            long v527;
            long v528;
            long v529;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            long v535;
            long v536;
            long v537;
            long v538;
            long v539;
            long v540;
            long v541;
            long v542;
            long v543;
            long v544;
            long v545;
            long v546;
            long v547;
            long v548;
            long v549;
            long v550;
            long v551;
            long v552;
            long v553;
            long v554;
            long v555;
            long v556;
            long v557;
            long v558;
            long v559;
            long v560;
            long v561;
            long v562;
            long v563;
            long v564;
            long v565;
            long v566;
            long v567;
            long v568;
            long v569;
            long v570;
            long v571;
            long v572;
            long v573;
            long v574;
            long v575;
            long v576;
            long v577;
            long v578;
            long v579;
            long v580;
            long v581;
            long v582;
            long v583;
            long v584;
            long v585;
            long v586;
            long v587;
            long v588;
            long v589;
            long v590;
            long v591;
            long v592;
            long v593;
            long v594;
            long v595;
            long v596;
            long v597;
            long v598;
            long v599;
            long v600;
            long v601;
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
            long v615;
            long v616;
            long v617;
            long v618;
            long v619;
            long v620;
            long v621;
            long v622;
            long v623;
            long v624;
            long v625;
            long v626;
            long v627;
            long v628;
            long v629;
            long v630;
            long v631;
            Object[] v795 = new Object[3];
            Object[] v798 = new Object[2];
            Object[] v800 = new Object[3];
            Object[] v802 = new Object[4];
            Object[] v804 = new Object[4];
            Object[] v806 = new Object[5];
            Object[] v809 = new Object[5];
            Object[] v812 = new Object[5];
            Object[] v815 = new Object[5];
            Object[] v818 = new Object[5];
            Object[] v821 = new Object[5];
            Object[] v824 = new Object[5];
            Object[] v827 = new Object[5];
            Object[] v830 = new Object[6];
            Object[] v833 = new Object[6];
            Object[] v836 = new Object[5];
            Object[] v838 = new Object[8];
            Object[] v841 = new Object[8];
            Object[] v894 = new Object[8];
            Object[] v927 = new Object[8];
            Object[] v930 = new Object[8];
            Object[] v943 = new Object[8];
            Object[] v946 = new Object[4];
            Object[] v947 = new Object[4];
            Object[] v948 = new Object[4];
            Object[] v949 = new Object[7];
            Object[] v951 = new Object[7];
            Object[] v953 = new Object[6];
            Object[] v955 = new Object[6];
            Object[] v957 = new Object[6];
            Object[] v959 = new Object[8];
            Object[] v961 = new Object[8];
            Object[] v963 = new Object[8];
            Object[] v965 = new Object[8];
            Object[] v967 = new Object[6];
            Object[] v968 = new Object[6];
            Object[] v969 = new Object[6];
            Object[] v970 = new Object[6];
            Object[] v971 = new Object[6];
            Object[] v972 = new Object[6];
            Object[] v973 = new Object[6];
            Object[] v974 = new Object[6];
            Object[] v975 = new Object[6];
            Object[] v976 = new Object[6];
            Object[] v977 = new Object[6];
            Object[] v978 = new Object[6];
            Object[] v979 = new Object[6];
            Object[] v980 = new Object[6];
            Object[] v981 = new Object[6];
            Object[] v982 = new Object[6];
            Object[] v983 = new Object[6];
            Object[] v984 = new Object[6];
            Object[] v985 = new Object[6];
            Object[] v986 = new Object[6];
            Object[] v987 = new Object[6];
            Object[] v988 = new Object[6];
            Object[] v989 = new Object[6];
            Object[] v990 = new Object[6];
            Object[] v991 = new Object[6];
            Object[] v992 = new Object[6];
            Object[] v993 = new Object[6];
            Object[] v994 = new Object[6];
            Object[] v995 = new Object[6];
            Object[] v996 = new Object[6];
            Object[] v997 = new Object[16];
            Object[] v1000 = new Object[11];
            Object[] v1002 = new Object[11];

        if (((int)(NativeSupport.raw(44384, v631))) != 0) {
            if (hM.p != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x6E007B007C0038);
            v631 = v38.intern();
            v40 = NewGlobalRef(v631);
            v631 = sub_46EF4360ED20(env, 44384, v40);
            if (hM.p != 0) {
                // label LABEL_7:
                hM.p[0] = v631;
                hM.p[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(44386, v630))) != 0) {
                    if (hM.s != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v630 = v42.intern();
                    v44 = NewGlobalRef(v630);
                    v630 = sub_46EF4360ED20(env, 44386, v44);
                    if (hM.s != 0) {
                        // label LABEL_17:
                        hM.s[1] = v630;
                        if (((int)(NativeSupport.raw(44387, v629))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x700020002D004A);
                            v629 = v45.intern();
                            v47 = NewGlobalRef(v629);
                            v629 = sub_46EF4360ED20(env, 44387, v47);
                        }
                        hM.p[2] = v629;
                        if (((int)(NativeSupport.raw(44388, v628))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x7F002000030020);
                            v628 = v48.intern();
                            v50 = NewGlobalRef(v628);
                            v628 = sub_46EF4360ED20(env, 44388, v50);
                        }
                        hM.p[3] = v628;
                        hM.p[4] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(44389, v627))) != 0) {
                            if (hM.s != 0) {
                                // goto LABEL_33;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v51 = NativeSupport.newString(stack);
                            v627 = v51.intern();
                            v53 = NewGlobalRef(v627);
                            v627 = sub_46EF4360ED20(env, 44389, v53);
                            if (hM.s != 0) {
                                // label LABEL_33:
                                hM.s[4] = v627;
                                if (((int)(NativeSupport.raw(44390, v626))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x510044001F0015);
                                    v626 = v54.intern();
                                    v56 = NewGlobalRef(v626);
                                    v626 = sub_46EF4360ED20(env, 44390, v56);
                                }
                                hM.p[5] = v626;
                                if (((int)(NativeSupport.raw(44391, v625))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x5B001300680051);
                                    v625 = v57.intern();
                                    v59 = NewGlobalRef(v625);
                                    v625 = sub_46EF4360ED20(env, 44391, v59);
                                }
                                hM.p[6] = v625;
                                if (((int)(NativeSupport.raw(44392, v624))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v60 = NativeSupport.newString(stack);
                                    v624 = v60.intern();
                                    v62 = NewGlobalRef(v624);
                                    v624 = sub_46EF4360ED20(env, 44392, v62);
                                }
                                hM.p[7] = v624;
                                hM.p[8] = Void.TYPE;
                                if (((int)(NativeSupport.raw(44393, v623))) != 0) {
                                    if (hM.s != 0) {
                                        // label LABEL_52:
                                        hM.s[8] = v623;
                                        if (((int)(NativeSupport.raw(44394, v622))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x7C004D00750079);
                                            v622 = v66.intern();
                                            v68 = NewGlobalRef(v622);
                                            v622 = sub_46EF4360ED20(env, 44394, v68);
                                        }
                                        hM.p[9] = v622;
                                        if (((int)(NativeSupport.raw(44395, v621))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x6D002200050076);
                                            v621 = v69.intern();
                                            v71 = NewGlobalRef(v621);
                                            v621 = sub_46EF4360ED20(env, 44395, v71);
                                        }
                                        hM.p[10] = v621;
                                        if (((int)(NativeSupport.raw(44396, v620))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x2600500022002E);
                                            v620 = v72.intern();
                                            v74 = NewGlobalRef(v620);
                                            v620 = sub_46EF4360ED20(env, 44396, v74);
                                        }
                                        hM.p[11] = v620;
                                        if (((int)(NativeSupport.raw(44398, v619))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x5B00430025005F);
                                            v619 = v76.intern();
                                            v78 = NewGlobalRef(v619);
                                            v619 = sub_46EF4360ED20(env, 44398, v78);
                                        }
                                        hM.p[12] = v619;
                                        if (((int)(NativeSupport.raw(44400, v618))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x4F007200300024);
                                            v618 = v80.intern();
                                            v82 = NewGlobalRef(v618);
                                            v618 = sub_46EF4360ED20(env, 44400, v82);
                                        }
                                        hM.p[13] = v618;
                                        if (((int)(NativeSupport.raw(44401, v617))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x4000E0063005F);
                                            v617 = v84.intern();
                                            v86 = NewGlobalRef(v617);
                                            v617 = sub_46EF4360ED20(env, 44401, v86);
                                        }
                                        hM.p[14] = v617;
                                        if (((int)(NativeSupport.raw(44402, v616))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x720061001E006F);
                                            v616 = v88.intern();
                                            v90 = NewGlobalRef(v616);
                                            v616 = sub_46EF4360ED20(env, 44402, v90);
                                        }
                                        hM.p[15] = v616;
                                        hM.p[16] = Double.TYPE;
                                        if (((int)(NativeSupport.raw(44403, v615))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v99 = NativeSupport.newString(stack);
                                            v615 = v99.intern();
                                            v101 = NewGlobalRef(v615);
                                            v615 = sub_46EF4360ED20(env, 44403, v101);
                                        }
                                        if (hM.s != 0) {
                                            hM.s[16] = v615;
                                            if (((int)(NativeSupport.raw(44404, v614))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x7001F004A0027);
                                                v614 = v103.intern();
                                                v105 = NewGlobalRef(v614);
                                                v614 = sub_46EF4360ED20(env, 44404, v105);
                                            }
                                            hM.p[17] = v614;
                                            if (((int)(NativeSupport.raw(44408, v613))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&0x110005003A003A);
                                                v613 = v107.intern();
                                                v109 = NewGlobalRef(v613);
                                                v613 = sub_46EF4360ED20(env, 44408, v109);
                                            }
                                            hM.p[18] = v613;
                                            if (((int)(NativeSupport.raw(44409, v612))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(stack);
                                                v612 = v111.intern();
                                                v113 = NewGlobalRef(v612);
                                                v612 = sub_46EF4360ED20(env, 44409, v113);
                                            }
                                            hM.p[19] = v612;
                                            if (((int)(NativeSupport.raw(44410, v611))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v115 = NativeSupport.newString(&0x580067003A002E);
                                                v611 = v115.intern();
                                                v117 = NewGlobalRef(v611);
                                                v611 = sub_46EF4360ED20(env, 44410, v117);
                                            }
                                            hM.p[20] = v611;
                                            hM.p[21] = Float.TYPE;
                                            if (((int)(NativeSupport.raw(44411, v610))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v126 = NativeSupport.newString(stack);
                                                v610 = v126.intern();
                                                v128 = NewGlobalRef(v610);
                                                v610 = sub_46EF4360ED20(env, 44411, v128);
                                            }
                                            if (hM.s != 0) {
                                                hM.s[21] = v610;
                                                if (((int)(NativeSupport.raw(44412, v609))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(&0x7C001700180048);
                                                    v609 = v130.intern();
                                                    v132 = NewGlobalRef(v609);
                                                    v609 = sub_46EF4360ED20(env, 44412, v132);
                                                }
                                                hM.p[22] = v609;
                                                if (((int)(NativeSupport.raw(44413, v608))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v134 = NativeSupport.newString(&0x77003A0075001E);
                                                    v608 = v134.intern();
                                                    v136 = NewGlobalRef(v608);
                                                    v608 = sub_46EF4360ED20(env, 44413, v136);
                                                }
                                                hM.p[23] = v608;
                                                if (((int)(NativeSupport.raw(44414, v607))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v138 = NativeSupport.newString(&0x57005A005D001C);
                                                    v607 = v138.intern();
                                                    v140 = NewGlobalRef(v607);
                                                    v607 = sub_46EF4360ED20(env, 44414, v140);
                                                }
                                                hM.p[24] = v607;
                                                if (((int)(NativeSupport.raw(44415, v606))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v142 = NativeSupport.newString(&0x3E003C00610039);
                                                    v606 = v142.intern();
                                                    v144 = NewGlobalRef(v606);
                                                    v606 = sub_46EF4360ED20(env, 44415, v144);
                                                }
                                                hM.p[25] = v606;
                                                if (((int)(NativeSupport.raw(44416, v605))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(&0x620011006C0058);
                                                    v605 = v146.intern();
                                                    v148 = NewGlobalRef(v605);
                                                    v605 = sub_46EF4360ED20(env, 44416, v148);
                                                }
                                                hM.p[26] = v605;
                                                if (((int)(NativeSupport.raw(44417, v604))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v150 = NativeSupport.newString(&0x790005006C001D);
                                                    v604 = v150.intern();
                                                    v152 = NewGlobalRef(v604);
                                                    v604 = sub_46EF4360ED20(env, 44417, v152);
                                                }
                                                hM.p[27] = v604;
                                                if (((int)(NativeSupport.raw(44418, v603))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v154 = NativeSupport.newString(&0x2200560015001C);
                                                    v603 = v154.intern();
                                                    v156 = NewGlobalRef(v603);
                                                    v603 = sub_46EF4360ED20(env, 44418, v156);
                                                }
                                                hM.p[28] = v603;
                                                if (((int)(NativeSupport.raw(44419, v602))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v158 = NativeSupport.newString(&0x2D002100520048);
                                                    v602 = v158.intern();
                                                    v160 = NewGlobalRef(v602);
                                                    v602 = sub_46EF4360ED20(env, 44419, v160);
                                                }
                                                hM.p[29] = v602;
                                                if (((int)(NativeSupport.raw(44420, v601))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v162 = NativeSupport.newString(&0x74002600750014);
                                                    v601 = v162.intern();
                                                    v164 = NewGlobalRef(v601);
                                                    v601 = sub_46EF4360ED20(env, 44420, v164);
                                                }
                                                hM.p[30] = v601;
                                                if (((int)(NativeSupport.raw(44421, v600))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v166 = NativeSupport.newString(stack);
                                                    v600 = v166.intern();
                                                    v168 = NewGlobalRef(v600);
                                                    v600 = sub_46EF4360ED20(env, 44421, v168);
                                                }
                                                hM.p[31] = v600;
                                                if (((int)(NativeSupport.raw(44422, v599))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v170 = NativeSupport.newString(&0x12006900420064);
                                                    v599 = v170.intern();
                                                    v172 = NewGlobalRef(v599);
                                                    v599 = sub_46EF4360ED20(env, 44422, v172);
                                                }
                                                hM.p[32] = v599;
                                                if (((int)(NativeSupport.raw(44423, v598))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v174 = NativeSupport.newString(&0x77001D00140055);
                                                    v598 = v174.intern();
                                                    v176 = NewGlobalRef(v598);
                                                    v598 = sub_46EF4360ED20(env, 44423, v176);
                                                }
                                                hM.p[33] = v598;
                                                if (((int)(NativeSupport.raw(44424, v597))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v178 = NativeSupport.newString(&0x80071006B0060);
                                                    v597 = v178.intern();
                                                    v180 = NewGlobalRef(v597);
                                                    v597 = sub_46EF4360ED20(env, 44424, v180);
                                                }
                                                hM.p[34] = v597;
                                                if (((int)(NativeSupport.raw(44425, v596))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v182 = NativeSupport.newString(stack);
                                                    v596 = v182.intern();
                                                    v184 = NewGlobalRef(v596);
                                                    v596 = sub_46EF4360ED20(env, 44425, v184);
                                                }
                                                hM.p[35] = v596;
                                                if (((int)(NativeSupport.raw(44426, v595))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v186 = NativeSupport.newString(&0x1F003B004C0024);
                                                    v595 = v186.intern();
                                                    v188 = NewGlobalRef(v595);
                                                    v595 = sub_46EF4360ED20(env, 44426, v188);
                                                }
                                                hM.p[36] = v595;
                                                if (((int)(NativeSupport.raw(44428, v594))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v190 = NativeSupport.newString(&2818142);
                                                    v594 = v190.intern();
                                                    v192 = NewGlobalRef(v594);
                                                    v594 = sub_46EF4360ED20(env, 44428, v192);
                                                }
                                                hM.p[37] = v594;
                                                if (((int)(NativeSupport.raw(44429, v593))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v194 = NativeSupport.newString(&0x4003700730053);
                                                    v593 = v194.intern();
                                                    v196 = NewGlobalRef(v593);
                                                    v593 = sub_46EF4360ED20(env, 44429, v196);
                                                }
                                                hM.p[38] = v593;
                                                if (((int)(NativeSupport.raw(44430, v592))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v198 = NativeSupport.newString(&0x6F004000250046);
                                                    v592 = v198.intern();
                                                    v200 = NewGlobalRef(v592);
                                                    v592 = sub_46EF4360ED20(env, 44430, v200);
                                                }
                                                hM.p[39] = v592;
                                                if (((int)(NativeSupport.raw(44431, v591))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v202 = NativeSupport.newString(&0x180009002A006B);
                                                    v591 = v202.intern();
                                                    v204 = NewGlobalRef(v591);
                                                    v591 = sub_46EF4360ED20(env, 44431, v204);
                                                }
                                                hM.p[40] = v591;
                                                if (((int)(NativeSupport.raw(44433, v590))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v206 = NativeSupport.newString(&0x680017005D0073);
                                                    v590 = v206.intern();
                                                    v208 = NewGlobalRef(v590);
                                                    v590 = sub_46EF4360ED20(env, 44433, v208);
                                                }
                                                hM.p[41] = v590;
                                                if (((int)(NativeSupport.raw(44434, v589))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v210 = NativeSupport.newString(&0x4700110041002D);
                                                    v589 = v210.intern();
                                                    v212 = NewGlobalRef(v589);
                                                    v589 = sub_46EF4360ED20(env, 44434, v212);
                                                }
                                                hM.p[42] = v589;
                                                if (((int)(NativeSupport.raw(44435, v588))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v214 = NativeSupport.newString(&0x17000900050008);
                                                    v588 = v214.intern();
                                                    v216 = NewGlobalRef(v588);
                                                    v588 = sub_46EF4360ED20(env, 44435, v216);
                                                }
                                                hM.p[43] = v588;
                                                if (((int)(NativeSupport.raw(44436, v587))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v218 = NativeSupport.newString(&0x62005800420005);
                                                    v587 = v218.intern();
                                                    v220 = NewGlobalRef(v587);
                                                    v587 = sub_46EF4360ED20(env, 44436, v220);
                                                }
                                                hM.p[44] = v587;
                                                if (((int)(NativeSupport.raw(44438, v586))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v222 = NativeSupport.newString(&0x2E0076006E001E);
                                                    v586 = v222.intern();
                                                    v224 = NewGlobalRef(v586);
                                                    v586 = sub_46EF4360ED20(env, 44438, v224);
                                                }
                                                hM.p[45] = v586;
                                                if (((int)(NativeSupport.raw(44439, v585))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v226 = NativeSupport.newString(&0x22000E00300052);
                                                    v585 = v226.intern();
                                                    v228 = NewGlobalRef(v585);
                                                    v585 = sub_46EF4360ED20(env, 44439, v228);
                                                }
                                                hM.p[46] = v585;
                                                if (((int)(NativeSupport.raw(44440, v584))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v230 = NativeSupport.newString(&0x3B0008002F004C);
                                                    v584 = v230.intern();
                                                    v232 = NewGlobalRef(v584);
                                                    v584 = sub_46EF4360ED20(env, 44440, v232);
                                                }
                                                hM.p[47] = v584;
                                                if (((int)(NativeSupport.raw(44441, v583))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v234 = NativeSupport.newString(&0x2B0052003F0021);
                                                    v583 = v234.intern();
                                                    v236 = NewGlobalRef(v583);
                                                    v583 = sub_46EF4360ED20(env, 44441, v236);
                                                }
                                                hM.p[48] = v583;
                                                if (((int)(NativeSupport.raw(44442, v582))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v238 = NativeSupport.newString(&0x460070007F0033);
                                                    v582 = v238.intern();
                                                    v240 = NewGlobalRef(v582);
                                                    v582 = sub_46EF4360ED20(env, 44442, v240);
                                                }
                                                hM.p[49] = v582;
                                                if (((int)(NativeSupport.raw(44443, v581))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v242 = NativeSupport.newString(&0x4E001100440027);
                                                    v581 = v242.intern();
                                                    v244 = NewGlobalRef(v581);
                                                    v581 = sub_46EF4360ED20(env, 44443, v244);
                                                }
                                                hM.p[50] = v581;
                                                if (((int)(NativeSupport.raw(44444, v580))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v246 = NativeSupport.newString(stack);
                                                    v580 = v246.intern();
                                                    v248 = NewGlobalRef(v580);
                                                    v580 = sub_46EF4360ED20(env, 44444, v248);
                                                }
                                                hM.p[51] = v580;
                                                if (((int)(NativeSupport.raw(44447, v579))) != 0) {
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
                                                    v250 = NativeSupport.newString(stack);
                                                    v579 = v250.intern();
                                                    v252 = NewGlobalRef(v579);
                                                    v579 = sub_46EF4360ED20(env, 44447, v252);
                                                }
                                                hM.p[52] = v579;
                                                if (((int)(NativeSupport.raw(44452, v578))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v254 = NativeSupport.newString(stack);
                                                    v578 = v254.intern();
                                                    v256 = NewGlobalRef(v578);
                                                    v578 = sub_46EF4360ED20(env, 44452, v256);
                                                }
                                                hM.p[53] = v578;
                                                if (((int)(NativeSupport.raw(44456, v577))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v258 = NativeSupport.newString(stack);
                                                    v577 = v258.intern();
                                                    v260 = NewGlobalRef(v577);
                                                    v577 = sub_46EF4360ED20(env, 44456, v260);
                                                }
                                                hM.p[54] = v577;
                                                if (((int)(NativeSupport.raw(44458, v576))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v262 = NativeSupport.newString(stack);
                                                    v576 = v262.intern();
                                                    v264 = NewGlobalRef(v576);
                                                    v576 = sub_46EF4360ED20(env, 44458, v264);
                                                }
                                                hM.p[55] = v576;
                                                if (((int)(NativeSupport.raw(44460, v575))) != 0) {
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
                                                    v266 = NativeSupport.newString(stack);
                                                    v575 = v266.intern();
                                                    v268 = NewGlobalRef(v575);
                                                    v575 = sub_46EF4360ED20(env, 44460, v268);
                                                }
                                                hM.p[56] = v575;
                                                if (((int)(NativeSupport.raw(44461, v574))) != 0) {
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
                                                    v270 = NativeSupport.newString(stack);
                                                    v574 = v270.intern();
                                                    v272 = NewGlobalRef(v574);
                                                    v574 = sub_46EF4360ED20(env, 44461, v272);
                                                }
                                                hM.p[57] = v574;
                                                if (((int)(NativeSupport.raw(44462, v573))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v274 = NativeSupport.newString(stack);
                                                    v573 = v274.intern();
                                                    v276 = NewGlobalRef(v573);
                                                    v573 = sub_46EF4360ED20(env, 44462, v276);
                                                }
                                                hM.p[58] = v573;
                                                if (((int)(NativeSupport.raw(44463, v572))) != 0) {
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
                                                    v572 = v278.intern();
                                                    v280 = NewGlobalRef(v572);
                                                    v572 = sub_46EF4360ED20(env, 44463, v280);
                                                }
                                                hM.p[59] = v572;
                                                if (((int)(NativeSupport.raw(44480, v571))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v282 = NativeSupport.newString(stack);
                                                    v571 = v282.intern();
                                                    v284 = NewGlobalRef(v571);
                                                    v571 = sub_46EF4360ED20(env, 44480, v284);
                                                }
                                                hM.p[60] = v571;
                                                if (((int)(NativeSupport.raw(44482, v570))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v286 = NativeSupport.newString(stack);
                                                    v570 = v286.intern();
                                                    v288 = NewGlobalRef(v570);
                                                    v570 = sub_46EF4360ED20(env, 44482, v288);
                                                }
                                                hM.p[61] = v570;
                                                if (((int)(NativeSupport.raw(44484, v569))) != 0) {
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
                                                    v290 = NativeSupport.newString(&0x2D0025002D004D);
                                                    v569 = v290.intern();
                                                    v292 = NewGlobalRef(v569);
                                                    v569 = sub_46EF4360ED20(env, 44484, v292);
                                                }
                                                hM.p[62] = v569;
                                                if (((int)(NativeSupport.raw(44487, v568))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v294 = NativeSupport.newString(stack);
                                                    v568 = v294.intern();
                                                    v296 = NewGlobalRef(v568);
                                                    v568 = sub_46EF4360ED20(env, 44487, v296);
                                                }
                                                hM.p[63] = v568;
                                                if (((int)(NativeSupport.raw(44488, v567))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v298 = NativeSupport.newString(stack);
                                                    v567 = v298.intern();
                                                    v300 = NewGlobalRef(v567);
                                                    v567 = sub_46EF4360ED20(env, 44488, v300);
                                                }
                                                hM.p[64] = v567;
                                                if (((int)(NativeSupport.raw(44489, v566))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v302 = NativeSupport.newString(stack);
                                                    v566 = v302.intern();
                                                    v304 = NewGlobalRef(v566);
                                                    v566 = sub_46EF4360ED20(env, 44489, v304);
                                                }
                                                hM.p[65] = v566;
                                                if (((int)(NativeSupport.raw(44490, v565))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v306 = NativeSupport.newString(stack);
                                                    v565 = v306.intern();
                                                    v308 = NewGlobalRef(v565);
                                                    v565 = sub_46EF4360ED20(env, 44490, v308);
                                                }
                                                hM.p[66] = v565;
                                                if (((int)(NativeSupport.raw(44491, v564))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v310 = NativeSupport.newString(stack);
                                                    v564 = v310.intern();
                                                    v312 = NewGlobalRef(v564);
                                                    v564 = sub_46EF4360ED20(env, 44491, v312);
                                                }
                                                hM.p[67] = v564;
                                                if (((int)(NativeSupport.raw(44495, v563))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v314 = NativeSupport.newString(stack);
                                                    v563 = v314.intern();
                                                    v316 = NewGlobalRef(v563);
                                                    v563 = sub_46EF4360ED20(env, 44495, v316);
                                                }
                                                hM.p[68] = v563;
                                                if (((int)(NativeSupport.raw(44496, v562))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v318 = NativeSupport.newString(stack);
                                                    v562 = v318.intern();
                                                    v320 = NewGlobalRef(v562);
                                                    v562 = sub_46EF4360ED20(env, 44496, v320);
                                                }
                                                hM.p[69] = v562;
                                                if (((int)(NativeSupport.raw(44498, v561))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v322 = NativeSupport.newString(stack);
                                                    v561 = v322.intern();
                                                    v324 = NewGlobalRef(v561);
                                                    v561 = sub_46EF4360ED20(env, 44498, v324);
                                                }
                                                hM.p[70] = v561;
                                                if (((int)(NativeSupport.raw(44500, v560))) != 0) {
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
                                                    v326 = NativeSupport.newString(stack);
                                                    v560 = v326.intern();
                                                    v328 = NewGlobalRef(v560);
                                                    v560 = sub_46EF4360ED20(env, 44500, v328);
                                                }
                                                hM.p[71] = v560;
                                                if (((int)(NativeSupport.raw(44506, v559))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v330 = NativeSupport.newString(stack);
                                                    v559 = v330.intern();
                                                    v332 = NewGlobalRef(v559);
                                                    v559 = sub_46EF4360ED20(env, 44506, v332);
                                                }
                                                hM.p[72] = v559;
                                                if (((int)(NativeSupport.raw(44507, v558))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v334 = NativeSupport.newString(stack);
                                                    v558 = v334.intern();
                                                    v336 = NewGlobalRef(v558);
                                                    v558 = sub_46EF4360ED20(env, 44507, v336);
                                                }
                                                hM.p[73] = v558;
                                                if (((int)(NativeSupport.raw(44508, v557))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v338 = NativeSupport.newString(stack);
                                                    v557 = v338.intern();
                                                    v340 = NewGlobalRef(v557);
                                                    v557 = sub_46EF4360ED20(env, 44508, v340);
                                                }
                                                hM.p[74] = v557;
                                                if (((int)(NativeSupport.raw(44509, v556))) != 0) {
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
                                                    v556 = v342.intern();
                                                    v344 = NewGlobalRef(v556);
                                                    v556 = sub_46EF4360ED20(env, 44509, v344);
                                                }
                                                hM.p[75] = v556;
                                                if (((int)(NativeSupport.raw(44510, v555))) != 0) {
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
                                                    v346 = NativeSupport.newString(stack);
                                                    v555 = v346.intern();
                                                    v348 = NewGlobalRef(v555);
                                                    v555 = sub_46EF4360ED20(env, 44510, v348);
                                                }
                                                hM.p[76] = v555;
                                                if (((int)(NativeSupport.raw(44511, v554))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v350 = NativeSupport.newString(stack);
                                                    v554 = v350.intern();
                                                    v352 = NewGlobalRef(v554);
                                                    v554 = sub_46EF4360ED20(env, 44511, v352);
                                                }
                                                hM.p[77] = v554;
                                                if (((int)(NativeSupport.raw(44512, v553))) != 0) {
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
                                                    v354 = NativeSupport.newString(&0x5D0079006A0000);
                                                    v553 = v354.intern();
                                                    v356 = NewGlobalRef(v553);
                                                    v553 = sub_46EF4360ED20(env, 44512, v356);
                                                }
                                                hM.p[78] = v553;
                                                if (((int)(NativeSupport.raw(44513, v552))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v358 = NativeSupport.newString(stack);
                                                    v552 = v358.intern();
                                                    v360 = NewGlobalRef(v552);
                                                    v552 = sub_46EF4360ED20(env, 44513, v360);
                                                }
                                                hM.p[79] = v552;
                                                if (((int)(NativeSupport.raw(44514, v551))) != 0) {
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
                                                    v362 = NativeSupport.newString(&0x40059006A007B);
                                                    v551 = v362.intern();
                                                    v364 = NewGlobalRef(v551);
                                                    v551 = sub_46EF4360ED20(env, 44514, v364);
                                                }
                                                hM.p[80] = v551;
                                                if (((int)(NativeSupport.raw(44515, v550))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v366 = NativeSupport.newString(stack);
                                                    v550 = v366.intern();
                                                    v368 = NewGlobalRef(v550);
                                                    v550 = sub_46EF4360ED20(env, 44515, v368);
                                                }
                                                hM.p[81] = v550;
                                                if (((int)(NativeSupport.raw(44516, v549))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v370 = NativeSupport.newString(stack);
                                                    v549 = v370.intern();
                                                    v372 = NewGlobalRef(v549);
                                                    v549 = sub_46EF4360ED20(env, 44516, v372);
                                                }
                                                hM.p[82] = v549;
                                                if (((int)(NativeSupport.raw(44517, v548))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v374 = NativeSupport.newString(stack);
                                                    v548 = v374.intern();
                                                    v376 = NewGlobalRef(v548);
                                                    v548 = sub_46EF4360ED20(env, 44517, v376);
                                                }
                                                hM.p[83] = v548;
                                                if (((int)(NativeSupport.raw(44518, v547))) != 0) {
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
                                                    v378 = NativeSupport.newString(&0x7F005F00760044);
                                                    v547 = v378.intern();
                                                    v380 = NewGlobalRef(v547);
                                                    v547 = sub_46EF4360ED20(env, 44518, v380);
                                                }
                                                hM.p[84] = v547;
                                                if (((int)(NativeSupport.raw(44519, v546))) != 0) {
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
                                                    v382 = NativeSupport.newString(stack);
                                                    v546 = v382.intern();
                                                    v384 = NewGlobalRef(v546);
                                                    v546 = sub_46EF4360ED20(env, 44519, v384);
                                                }
                                                hM.p[85] = v546;
                                                if (((int)(NativeSupport.raw(44520, v545))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v386 = NativeSupport.newString(stack);
                                                    v545 = v386.intern();
                                                    v388 = NewGlobalRef(v545);
                                                    v545 = sub_46EF4360ED20(env, 44520, v388);
                                                }
                                                hM.p[86] = v545;
                                                if (((int)(NativeSupport.raw(44521, v544))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v390 = NativeSupport.newString(stack);
                                                    v544 = v390.intern();
                                                    v392 = NewGlobalRef(v544);
                                                    v544 = sub_46EF4360ED20(env, 44521, v392);
                                                }
                                                hM.p[87] = v544;
                                                if (((int)(NativeSupport.raw(44523, v543))) != 0) {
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
                                                    v394 = NativeSupport.newString(&0x2A00010058002B);
                                                    v543 = v394.intern();
                                                    v396 = NewGlobalRef(v543);
                                                    v543 = sub_46EF4360ED20(env, 44523, v396);
                                                }
                                                hM.p[88] = v543;
                                                if (((int)(NativeSupport.raw(44529, v542))) != 0) {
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
                                                    v398 = NativeSupport.newString(stack);
                                                    v542 = v398.intern();
                                                    v400 = NewGlobalRef(v542);
                                                    v542 = sub_46EF4360ED20(env, 44529, v400);
                                                }
                                                hM.p[89] = v542;
                                                if (((int)(NativeSupport.raw(44534, v541))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v402 = NativeSupport.newString(stack);
                                                    v541 = v402.intern();
                                                    v404 = NewGlobalRef(v541);
                                                    v541 = sub_46EF4360ED20(env, 44534, v404);
                                                }
                                                hM.p[90] = v541;
                                                if (((int)(NativeSupport.raw(44536, v540))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v406 = NativeSupport.newString(stack);
                                                    v540 = v406.intern();
                                                    v408 = NewGlobalRef(v540);
                                                    v540 = sub_46EF4360ED20(env, 44536, v408);
                                                }
                                                hM.p[91] = v540;
                                                if (((int)(NativeSupport.raw(44537, v539))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v410 = NativeSupport.newString(stack);
                                                    v539 = v410.intern();
                                                    v412 = NewGlobalRef(v539);
                                                    v539 = sub_46EF4360ED20(env, 44537, v412);
                                                }
                                                hM.p[92] = v539;
                                                if (((int)(NativeSupport.raw(44541, v538))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v414 = NativeSupport.newString(stack);
                                                    v538 = v414.intern();
                                                    v416 = NewGlobalRef(v538);
                                                    v538 = sub_46EF4360ED20(env, 44541, v416);
                                                }
                                                hM.p[93] = v538;
                                                if (((int)(NativeSupport.raw(44543, v537))) != 0) {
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
                                                    v418 = NativeSupport.newString(&0x1600160005003A);
                                                    v537 = v418.intern();
                                                    v420 = NewGlobalRef(v537);
                                                    v537 = sub_46EF4360ED20(env, 44543, v420);
                                                }
                                                hM.p[94] = v537;
                                                if (((int)(NativeSupport.raw(44547, v536))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v422 = NativeSupport.newString(stack);
                                                    v536 = v422.intern();
                                                    v424 = NewGlobalRef(v536);
                                                    v536 = sub_46EF4360ED20(env, 44547, v424);
                                                }
                                                hM.p[95] = v536;
                                                if (((int)(NativeSupport.raw(44550, v535))) != 0) {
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
                                                    v426 = NativeSupport.newString(stack);
                                                    v535 = v426.intern();
                                                    v428 = NewGlobalRef(v535);
                                                    v535 = sub_46EF4360ED20(env, 44550, v428);
                                                }
                                                hM.p[96] = v535;
                                                if (((int)(NativeSupport.raw(44552, v534))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v430 = NativeSupport.newString(stack);
                                                    v534 = v430.intern();
                                                    v432 = NewGlobalRef(v534);
                                                    v534 = sub_46EF4360ED20(env, 44552, v432);
                                                }
                                                hM.p[97] = v534;
                                                if (((int)(NativeSupport.raw(44554, v533))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v434 = NativeSupport.newString(stack);
                                                    v533 = v434.intern();
                                                    v436 = NewGlobalRef(v533);
                                                    v533 = sub_46EF4360ED20(env, 44554, v436);
                                                }
                                                hM.p[98] = v533;
                                                if (((int)(NativeSupport.raw(44556, v532))) != 0) {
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
                                                    v438 = NativeSupport.newString(&0x450055001C0012);
                                                    v532 = v438.intern();
                                                    v440 = NewGlobalRef(v532);
                                                    v532 = sub_46EF4360ED20(env, 44556, v440);
                                                }
                                                hM.p[99] = v532;
                                                if (((int)(NativeSupport.raw(44560, v531))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v442 = NativeSupport.newString(stack);
                                                    v531 = v442.intern();
                                                    v444 = NewGlobalRef(v531);
                                                    v531 = sub_46EF4360ED20(env, 44560, v444);
                                                }
                                                hM.p[100] = v531;
                                                if (((int)(NativeSupport.raw(44563, v530))) != 0) {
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
                                                    v446 = NativeSupport.newString(&0x6D006400300074);
                                                    v530 = v446.intern();
                                                    v448 = NewGlobalRef(v530);
                                                    v530 = sub_46EF4360ED20(env, 44563, v448);
                                                }
                                                hM.p[101] = v530;
                                                if (((int)(NativeSupport.raw(44567, v529))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v450 = NativeSupport.newString(stack);
                                                    v529 = v450.intern();
                                                    v452 = NewGlobalRef(v529);
                                                    v529 = sub_46EF4360ED20(env, 44567, v452);
                                                }
                                                hM.p[102] = v529;
                                                if (((int)(NativeSupport.raw(44568, v528))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v454 = NativeSupport.newString(stack);
                                                    v528 = v454.intern();
                                                    v456 = NewGlobalRef(v528);
                                                    v528 = sub_46EF4360ED20(env, 44568, v456);
                                                }
                                                hM.p[103] = v528;
                                                if (((int)(NativeSupport.raw(44569, v527))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v458 = NativeSupport.newString(stack);
                                                    v527 = v458.intern();
                                                    v460 = NewGlobalRef(v527);
                                                    v527 = sub_46EF4360ED20(env, 44569, v460);
                                                }
                                                hM.p[104] = v527;
                                                if (((int)(NativeSupport.raw(44571, v526))) != 0) {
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
                                                    v462 = NativeSupport.newString(stack);
                                                    v526 = v462.intern();
                                                    v464 = NewGlobalRef(v526);
                                                    v526 = sub_46EF4360ED20(env, 44571, v464);
                                                }
                                                hM.p[105] = v526;
                                                if (((int)(NativeSupport.raw(44574, v525))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v466 = NativeSupport.newString(stack);
                                                    v525 = v466.intern();
                                                    v468 = NewGlobalRef(v525);
                                                    v525 = sub_46EF4360ED20(env, 44574, v468);
                                                }
                                                hM.p[106] = v525;
                                                if (((int)(NativeSupport.raw(44579, v524))) != 0) {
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
                                                    v470 = NativeSupport.newString(&0x78007C007B0033);
                                                    v524 = v470.intern();
                                                    v472 = NewGlobalRef(v524);
                                                    v524 = sub_46EF4360ED20(env, 44579, v472);
                                                }
                                                hM.p[107] = v524;
                                                if (((int)(NativeSupport.raw(44580, v523))) != 0) {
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
                                                    v474 = NativeSupport.newString(stack);
                                                    v523 = v474.intern();
                                                    v476 = NewGlobalRef(v523);
                                                    v523 = sub_46EF4360ED20(env, 44580, v476);
                                                }
                                                hM.p[108] = v523;
                                                if (((int)(NativeSupport.raw(44588, v522))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v478 = NativeSupport.newString(stack);
                                                    v522 = v478.intern();
                                                    v480 = NewGlobalRef(v522);
                                                    v522 = sub_46EF4360ED20(env, 44588, v480);
                                                }
                                                hM.p[109] = v522;
                                                if (((int)(NativeSupport.raw(44589, v521))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v482 = NativeSupport.newString(stack);
                                                    v521 = v482.intern();
                                                    v484 = NewGlobalRef(v521);
                                                    v521 = sub_46EF4360ED20(env, 44589, v484);
                                                }
                                                hM.p[110] = v521;
                                                if (((int)(NativeSupport.raw(44591, v520))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v486 = NativeSupport.newString(stack);
                                                    v520 = v486.intern();
                                                    v488 = NewGlobalRef(v520);
                                                    v520 = sub_46EF4360ED20(env, 44591, v488);
                                                }
                                                hM.p[111] = v520;
                                                if (((int)(NativeSupport.raw(44593, v519))) != 0) {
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
                                                    v490 = NativeSupport.newString(stack);
                                                    v519 = v490.intern();
                                                    v492 = NewGlobalRef(v519);
                                                    v519 = sub_46EF4360ED20(env, 44593, v492);
                                                }
                                                hM.p[112] = v519;
                                                if (((int)(NativeSupport.raw(44594, v518))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v494 = NativeSupport.newString(stack);
                                                    v518 = v494.intern();
                                                    v496 = NewGlobalRef(v518);
                                                    v518 = sub_46EF4360ED20(env, 44594, v496);
                                                }
                                                hM.p[113] = v518;
                                                if (((int)(NativeSupport.raw(44596, v517))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v498 = NativeSupport.newString(stack);
                                                    v517 = v498.intern();
                                                    v500 = NewGlobalRef(v517);
                                                    v517 = sub_46EF4360ED20(env, 44596, v500);
                                                }
                                                hM.p[114] = v517;
                                                if (((int)(NativeSupport.raw(44598, v516))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v502 = NativeSupport.newString(stack);
                                                    v516 = v502.intern();
                                                    v504 = NewGlobalRef(v516);
                                                    v516 = sub_46EF4360ED20(env, 44598, v504);
                                                }
                                                hM.p[115] = v516;
                                                if (((int)(NativeSupport.raw(44599, v515))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v506 = NativeSupport.newString(stack);
                                                    v515 = v506.intern();
                                                    v508 = NewGlobalRef(v515);
                                                    v515 = sub_46EF4360ED20(env, 44599, v508);
                                                }
                                                hM.p[116] = v515;
                                                if (((int)(NativeSupport.raw(44601, v514))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v510 = NativeSupport.newString(stack);
                                                    v514 = v510.intern();
                                                    v512 = NewGlobalRef(v514);
                                                    v514 = sub_46EF4360ED20(env, 44601, v512);
                                                }
                                                hM.p[117] = v514;
                                                return;
                                            }
        }
                                        // label LABEL_207:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v623 = v63.intern();
                                    v65 = NewGlobalRef(v623);
                                    v623 = sub_46EF4360ED20(env, 44393, v65);
                                    if (hM.s != 0) {
                                        // goto LABEL_52;
                                    }
                                }
                                // goto LABEL_207;
                            }
                        }
                        // goto LABEL_207;
                    }
                }
                // goto LABEL_207;
            }
        }
        // goto LABEL_207;
    }

    // native EA: 0x46ef3a5ec980  ((JJ)Ljava/lang/Class;)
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

        v53 = hM.a(arg0);
        v54 = v53;
        if (hM.p == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hM.p.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hM.p[0] == 0) || (v15 = hM.p[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hM.p[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hM.class == 0) {
            // goto LABEL_41;
        }
        if (hM.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hM.s == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hM.class, hM.s);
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
        if (hM.class == 0) {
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
        if (hM.class == 0) {
            // goto LABEL_41;
        }
        if (hM.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hM.class, hM.p);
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

    // native EA: 0x46ef3a5ed160  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3a5ed5e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hM.class == 0) {
            // goto LABEL_4;
        }
        if (hM.a == 0) {
            // goto LABEL_4;
        }
        v30 = hM.a(arg0);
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
                if (hM.class == 0) {
                    // goto LABEL_4;
                }
                if (hM.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hM.b(v30);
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

    // native EA: 0x46ef3a5ed9c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hM.class == 0) {
            // goto LABEL_4;
        }
        if (hM.a == 0) {
            // goto LABEL_4;
        }
        v150 = hM.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hM.p == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hM.p == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hM.p.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hM.p[0] != 0) {
            v16 = hM.p[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hM.s == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hM.s == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hM.s.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hM.s[0] != 0) {
                        v150 = hM.s[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hM.s[0] != 0) {
                            v150 = hM.s[0].substring(v151);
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
                            if (hM.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hM.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hM.b(v150);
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
                            if (hM.s[0] != 0) {
                                v150 = hM.s[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hM.s[0] != 0) {
                                    v150 = hM.s[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hM.s[0] != 0) {
                                        v150 = hM.s[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hM.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hM.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hM.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hM.p == 0) {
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
                                                if (hM.p == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hM.p[(int)v151] = v124;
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
                                                        if (hM.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hM.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hM.b(v150);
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
                                            if (hM.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hM.s[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(44474, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 44474, v94);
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
                                                if (((int)(NativeSupport.raw(44475, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 44475, v148);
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
                                            if (hM.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hM.s[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hM.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hM.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hM.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hM.b(&0x1D85CB2A5A3E7);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hM.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hM.class == 0) {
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
        v108 = hM.p[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hM.p[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hM.p[0].getKey();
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

    // native EA: 0x46ef3a5ef9a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3a5f0120  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hM.class == 0) {
            // goto LABEL_4;
        }
        if (hM.a == 0) {
            // goto LABEL_4;
        }
        v37 = hM.a(arg0);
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
                if (hM.class == 0) {
                    // goto LABEL_4;
                }
                if (hM.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hM.b(v37);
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

    // native EA: 0x46ef3a5f0580  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hM.class == 0) {
            // goto LABEL_4;
        }
        if (hM.a == 0) {
            // goto LABEL_4;
        }
        v315 = hM.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hM.p == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hM.p == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hM.p.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hM.p[0] == 0) || (v16 = hM.p[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hM.p[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hM.p[0] != 0) {
                v315 = hM.p[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.s == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.s == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.s.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
        if (hM.class == 0) {
            // goto LABEL_4;
        }
        if (hM.b == 0) {
            // goto LABEL_4;
        }
        v315 = hM.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
                if (hM.class == 0) {
                    // goto LABEL_4;
                }
                if (hM.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hM.b(v315);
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
        if (hM.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hM.a == 0) {
                // goto LABEL_4;
            }
            v315 = hM.a(&AbstractMap.SimpleImmutableEntry.s[0]);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(44481, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 44481, v105);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hM.b(&0x1D85CB2A5A3E7);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.s[0].getInterfaces();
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
                            if (hM.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hM.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hM.b(v315);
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
                        if (hM.p == 0) {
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
                        if (hM.p == 0) {
                            // goto LABEL_289;
                        }
                        hM.p[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(44483, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 44483, v172);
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
                        if (((int)(NativeSupport.raw(44485, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 44485, v197);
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
                        if (hM.p[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hM.p[0].getName();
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
                        if (hM.p[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hM.p[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.s[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.s[0][0];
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
                                if (((int)(NativeSupport.raw(44486, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 44486, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.s[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.s[0].toString();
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
                        if (hM.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hM.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hM.b(&0x1D85CB2A5A3E7);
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
            if (hM.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.p == 0) {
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
        if (Class.p == 0) {
            // goto LABEL_289;
        }
        Class.p[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3a5f3aa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 79)) > 0x23) || (, !(_bittest64(&0x800000021, (int)(v139 - 79))))) {
            if (((int)v139) != 221) {
                if (hM.class == 0) {
                    // goto LABEL_19;
                }
                if (hM.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hM.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hM.class, hM.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hM.p == 0) {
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
                v139 = NativeSupport.raw(a1, hM.class, hM.p);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hM.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hM.class, hM.a, arg4);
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
                                    if (v139 == 80) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 252) {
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
        if (hM.class == 0) {
            // goto LABEL_19;
        }
        if (hM.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hM.class, hM.c, arg4);
        v20 = env;
        if (hM.p == 0) {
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
        v139 = NativeSupport.raw(a1, hM.class, hM.p);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hM.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hM.class, hM.a, arg4);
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
                            case 'O':
                                // [stmt char_literal] 'O'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'r':
                                // [stmt char_literal] 'r'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'T':
                                // [stmt char_literal] 'T'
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
        if (((int)(NativeSupport.raw(44525, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 44525, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(44527, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 44527, v111);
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
        if (((int)(NativeSupport.raw(44528, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 44528, v114);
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

    // native EA: 0x46ef3a5f58b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hM.a(arg0);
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

    // native EA: 0x46ef3a5f5f30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hM.class == 0) {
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
        if (hM.class == 0) {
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
        if (((int)(NativeSupport.raw(44492, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 44492, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(44493, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 44493, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(44494, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 44494, v79);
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
            super.<init>(v86, hM.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a5f70e0  (()V)
    // lift confidence: low
    private static void _8028ccf13a11de99d716d06de036508b() {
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
            long v88;
            long v93;
            long v94;
            long v96;
            long v101;
            long v102;
            long v104;
            long v108;
            long v111;
            int v112;
            long v116;
            int v117;
            long v125;
            long v130;
            long v132;
            long v133;
            long v135;
            long v146;
            long v147;
            long v149;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            int v170;
            int v179;
            int v184;
            int v186;
            int v188;
            long v190;
            int v191;
            long v193;
            int v194;
            long v196;
            int v197;
            long v199;
            int v200;
            int v202;
            int v206;
            long v207;
            int v208;
            long v209;
            int v210;
            long v211;
            int v212;
            long v213;
            int v214;
            long v215;
            int v216;
            long v217;
            int v218;
            long v219;
            int v220;
            long v221;
            int v226;
            long v233;
            long v238;
            long v240;
            long v242;
            long v243;
            long v245;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            int v266;
            int v269;
            long v278;
            long v285;
            long v286;
            long v287;
            long v288;
            long v292;
            long v293;
            long v306;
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
            int v365;
            int v368;
            Object[] v369 = new Object[2];
            Object[] v371 = new Object[2];
            Object[] v373 = new Object[2];
            Object[] v375 = new Object[2];
            Object[] v376 = new Object[4];
            Object[] v378 = new Object[4];
            Object[] v379 = new Object[6];
            Object[] v380 = new Object[129];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v285 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v285 == 0) {
            // goto LABEL_317;
        }
        v285 = v285.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Oy == 0) {
            // goto LABEL_4;
        }
        v285 = odd.Oy(v285);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hM.class == 0) {
            // goto LABEL_4;
        }
        if (hM.b == 0) {
            // goto LABEL_4;
        }
        hM.b = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v285 = 118;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v285 = new Object[(int)v285];
        if (v285 == 0) {
            // goto LABEL_4;
        }
        if (hM.p == 0) {
            // goto LABEL_4;
        }
        hM.p = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v285 = 118;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v285 = new String[(int)v285];
        if (v285 == 0) {
            // goto LABEL_4;
        }
        if (hM.s == 0) {
            // goto LABEL_4;
        }
        hM.s = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hM.a == 0) {
            // goto LABEL_4;
        }
        hM.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hM.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = hM.b ^ 0x2CCA66EB48DF;
        if (((int)(NativeSupport.raw(44497, v318))) != 0) {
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
            v318 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v318);
            v24 = sub_46EF4360ED20(env, 44497, v44);
        }
        v285 = Cipher.getInstance(v24);
        v286 = (int)(((int)(v285 >>> 32)) >>> 32);
        v286 = 2;
        if (((int)(NativeSupport.raw(44499, v317))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v317 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v317);
            v29 = sub_46EF4360ED20(env, 44499, v47);
        }
        v287.m256i_i64[0] = v29;
        v287.m256i_i64[0] = SecretKeyFactory.getInstance(v287);
        v287.m256i_i32[2] = 8;
        v33 = new byte[8];
        v287.m256i_i64[1] = v33;
        if (v33 != 0) {
            v287.m256i_i64[2] = v33;
            v287.m256i_i32[6] = 0;
            v35 = HIBYTE(hM.b);
            v288 = (int)(((int)(v35 >>> 32)) >>> 32);
            v306 = (byte)v35;
            v288 = (byte)v35;
            if ((v287.m256i_i32[6] >= v33.length) || (v287.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v287.m256i_u32[6], 1, v288);
            do {
                v287.m256i_i64[2] = v287.m256i_i64[1];
                v287.m256i_i32[6] = 1;
                v288 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v287.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v52 = v287.m256i_i64[1].length;
                if ((v287.m256i_i32[6] >= v52) || (v287.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                if (0 >= 0xFF) {
                    v368 = *v287.m256i_i8;
                    *v287.m256i_i8 = v368;
                } else {
                    v49 = 0 + 1;
                }
                v287.m256i_i32[4] = ++v39;
                v287.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = new DESKeySpec();
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v287.m256i_u64[2]) = *(v287.m256i_u64[1]);
            v287.m256i_i64[1] = v287.m256i_i64[3];
            v287.m256i_i64[2] = v287.m256i_i64[3];
            v287.m256i_i64[3] = v287.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v287.m256i_i64[0] = v287.m256i_i64[0].generateSecret(v287.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v287.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = v59;
            v287.m256i_i32[6] = 8;
            v287.m256i_i64[3] = new byte[8];
            if (v287.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v285 == 0) {
                // goto LABEL_317;
            }
            v285.init(v286);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(44501, v316))) != 0) {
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
                v316 = v77.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v79 = NewGlobalRef(v316);
                v64 = sub_46EF4360ED20(env, 44501, v79);
            }
            v286 = -1;
            if (((int)(NativeSupport.raw(44502, v315))) != 0) {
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
                v315 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v315);
                v65 = sub_46EF4360ED20(env, 44502, v82);
            }
            v287.m256i_i64[0] = v65;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v64 == 0) {
                // goto LABEL_317;
            }
            v286 = v64.getBytes(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v287.m256i_i64[0] = v286;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v285 == 0) {
                // goto LABEL_317;
            }
            v286 = v285.doFinal(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hM.class == 0) {
                // goto LABEL_4;
            }
            if (hM.a == 0) {
                // goto LABEL_4;
            }
            v286 = hM.a(v286);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v286 == 0) {
                // goto LABEL_317;
            }
            v286 = v286.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v49 == 255) {
            } else {
                v76 = v49 + 1;
            }
            if (hM.class == 0) {
                // goto LABEL_4;
            }
            if (hM.g == 0) {
                // goto LABEL_4;
            }
            hM.g = v286;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v88 = new HashMap();
            if (v88 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v88 == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hM.class == 0) {
                // goto LABEL_4;
            }
            if (hM.o == 0) {
                // goto LABEL_4;
            }
            hM.o = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(44503, v314))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v94 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v314 = v94.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v96 = NewGlobalRef(v314);
                v93 = sub_46EF4360ED20(env, 44503, v96);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v285 = Cipher.getInstance(v93);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v286 = (int)(((int)(v285 >>> 32)) >>> 32);
            v286 = 2;
            if (((int)(NativeSupport.raw(44504, v313))) != 0) {
            } else {
                __rdtsc();
                v102 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v313 = v102.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v104 = NewGlobalRef(v313);
                v101 = sub_46EF4360ED20(env, 44504, v104);
            }
            v287.m256i_i64[0] = v101;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[0] = SecretKeyFactory.getInstance(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v287.m256i_i32[2] = 8;
            v108 = new byte[8];
            v287.m256i_i64[1] = v108;
            if (v108 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = v108;
            v287.m256i_i32[6] = 0;
            v288 = __PAIR64__((int)(v35 >>> 32), v306);
            if ((v287.m256i_i32[6] >= v108.length) || (v287.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_318;
            }
            NativeSupport.setByteArrayRegion(v108, v287.m256i_u32[6], 1, v288);
            do {
                v287.m256i_i64[2] = v287.m256i_i64[1];
                v287.m256i_i32[6] = 1;
                v116 = ((long)(v23 << 8)) >> 56;
                v288 = (int)(((int)(v116 >>> 32)) >>> 32);
                v288 = (byte)v116;
                if (v287.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v117 = v287.m256i_i64[1].length;
                if ((v287.m256i_i32[6] >= v117) || (v287.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                if (v76 >= 0xFF) {
                    v365 = *v287.m256i_i8;
                    *v287.m256i_i8 = v365;
                } else {
                    ++v76;
                }
                v287.m256i_i32[4] = ++v112;
                v287.m256i_i32[6] = 8;
                v111 = 8 + 8;
                v292 = 0;
            } while (v111 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = new DESKeySpec();
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v287.m256i_u64[2]) = *(v287.m256i_u64[1]);
            v287.m256i_i64[1] = v287.m256i_i64[3];
            v287.m256i_i64[2] = v287.m256i_i64[3];
            v287.m256i_i64[3] = v287.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v287.m256i_i64[0] = v287.m256i_i64[0].generateSecret(v287.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v125 = new IvParameterSpec();
            v287.m256i_i64[1] = v125;
            if (v125 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = v125;
            v287.m256i_i32[6] = 8;
            v287.m256i_i64[3] = new byte[8];
            if (v287.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v285 == 0) {
                // goto LABEL_317;
            }
            v285.init(v286);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v285 = 62;
            v130 = new long[62];
            if (v130 == 0) {
                // goto LABEL_4;
            }
            v285 = 0;
            if (((int)(NativeSupport.raw(44505, v312))) != 0) {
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
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v133 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v312 = v133.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v135 = NewGlobalRef(v312);
                v132 = sub_46EF4360ED20(env, 44505, v135);
            }
            v285 = sub_46EF4360F510(env, v132);
            v286 = 0;
            v287.m256i_i32[0] = 8;
            // label LABEL_178:
            v293 = v285;
            v292 = 8;
            if (v132 == 0) {
                // goto LABEL_317;
            }
            v285 = v132.substring(v286);
            if (((int)(NativeSupport.raw(44522, v311))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v147 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v311 = v147.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v149 = NewGlobalRef(v311);
                v146 = sub_46EF4360ED20(env, 44522, v149);
            }
            if (v285 != 0) {
                v285 = v285.getBytes(v146);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v286 = 0;
                v287.m256i_i64[0] = v285;
                v287.m256i_i32[2] = 0;
                if (v285 != 0) {
                    if ((v287.m256i_i32[2] < v285.length) && (v287.m256i_i32[2] >= 0)) {
                        v153 = GetPrimitiveArrayCritical(v285, 0);
                        v287.m256i_i32[0] = *(v153 + v287.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v285, v153, 2);
                        v287.m256i_i64[0] = ((long)v287.m256i_u32[0]) << 56;
                        v287.m256i_i64[1] = v285;
                        v287.m256i_i32[4] = 1;
                        if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                            v155 = GetPrimitiveArrayCritical(v285, 0);
                            v287.m256i_i32[2] = *(v155 + v287.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v285, v155, 2);
                            v287.m256i_i64[2] = 2;
                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 48;
                            v287.m256i_i64[1] = v285;
                            if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                v157 = GetPrimitiveArrayCritical(v285, 0);
                                v287.m256i_i32[2] = *(v157 + v287.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v285, v157, 2);
                                v287.m256i_i64[2] = 3;
                                v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 40;
                                v287.m256i_i64[1] = v285;
                                if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                    v159 = GetPrimitiveArrayCritical(v285, 0);
                                    v287.m256i_i32[2] = *(v159 + v287.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v285, v159, 2);
                                    v287.m256i_i64[2] = 4;
                                    v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 32;
                                    v287.m256i_i64[1] = v285;
                                    if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                        v161 = GetPrimitiveArrayCritical(v285, 0);
                                        v287.m256i_i32[2] = *(v161 + v287.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v285, v161, 2);
                                        v287.m256i_i64[2] = 5;
                                        v287.m256i_i64[0] = (int)(v287.m256i_i32[2] << 24);
                                        v287.m256i_i64[1] = v285;
                                        if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                            v163 = GetPrimitiveArrayCritical(v285, 0);
                                            v287.m256i_i32[2] = *(v163 + v287.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v285, v163, 2);
                                            v287.m256i_i64[2] = 6;
                                            v287.m256i_i64[0] = v287.m256i_u8[8] << 16;
                                            v287.m256i_i64[1] = v285;
                                            if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                                v165 = GetPrimitiveArrayCritical(v285, 0);
                                                v287.m256i_i32[2] = *(v165 + v287.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v285, v165, 2);
                                                v287.m256i_i64[2] = 7;
                                                v287.m256i_i64[0] = (int)(v287.m256i_i16[4] << 8);
                                                v287.m256i_i64[1] = v285;
                                                if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                                    v167 = GetPrimitiveArrayCritical(v285, 0);
                                                    v287.m256i_i32[2] = *(v167 + v287.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v285, v167, 2);
                                                    v287.m256i_i64[0] = v287.m256i_u8[8];
                                                    v287.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                    v287.m256i_i64[0] = v287.m256i_i64[2];
                                                    v287.m256i_i32[2] = 8;
                                                    v169 = new byte[8];
                                                    v287.m256i_i64[1] = v169;
                                                    if (v169 != 0) {
                                                        v170 = 0 + 1;
                                                        while (1) {
                                                            v306 = v292;
                                                            v293 = v293;
                                                            v287.m256i_i64[2] = v169;
                                                            v287.m256i_i32[6] = 0;
                                                            v288 = (int)(SHIBYTE(v287.m256i_i64[1]));
                                                            v184 = jni_558(env);
                                                            if (v287.m256i_i32[6] >= v184) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v169, v287.m256i_u32[6], 1, v288, String.class);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 1;
                                                            v288 = (int)(SBYTE6(v287.m256i_i64[1]));
                                                            v186 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v186) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 2;
                                                            v288 = (int)(SBYTE5(v287.m256i_i64[1]));
                                                            v188 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v188) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 3;
                                                            v190 = (int)(v287.m256i_i64[1] >>> 32);
                                                            v190 = SBYTE4(v287.m256i_i64[1]);
                                                            v191 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v191) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v190);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 4;
                                                            v193 = v287.m256i_i64[1] >> 24;
                                                            v193 = SBYTE3(v287.m256i_i64[1]);
                                                            v194 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v194) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v193);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 5;
                                                            v196 = v287.m256i_i64[1] >> 16;
                                                            v196 = SBYTE2(v287.m256i_i64[1]);
                                                            v197 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v197) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v196);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 6;
                                                            v199 = v287.m256i_i64[1] >> 8;
                                                            v199 = SBYTE1(v287.m256i_i64[1]);
                                                            v200 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v200) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v199);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 7;
                                                            v288 = (int)(((int)(v287.m256i_i64[1] >>> 32)) >>> 32);
                                                            v288 = (byte)v287.m256i_i64[1];
                                                            v202 = v287.m256i_i64[1].length;
                                                            if ((v287.m256i_i32[6] >= v202) || (v287.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                            v287.m256i_i64[1] = v285;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v287.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v287.m256i_i64[1] = v287.m256i_i64[1].doFinal(v287.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v287.m256i_i32[4] = 0;
                                                            if (v287.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v206 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[4] >= v206) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v207 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[2] = *(v207 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v207, 2);
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u32[2]) << 56;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 1;
                                                            v208 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v208) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v209 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v209 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v209, 2);
                                                            v287.m256i_i64[3] = 2;
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 48;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v210 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v210) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v211 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v211 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v211, 2);
                                                            v287.m256i_i64[3] = 3;
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 40;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v212 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v212) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v213 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v213 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v213, 2);
                                                            v287.m256i_i64[3] = 4;
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 32;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v214 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v214) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v215 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v215 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v215, 2);
                                                            v287.m256i_i64[3] = 5;
                                                            v287.m256i_i64[1] = (int)(v287.m256i_i32[4] << 24);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v216 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v216) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v217 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v217 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v217, 2);
                                                            v287.m256i_i64[3] = 6;
                                                            v287.m256i_i64[1] = v287.m256i_u8[16] << 16;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v218 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v218) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v219 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v219 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v219, 2);
                                                            v287.m256i_i64[3] = 7;
                                                            v287.m256i_i64[1] = (int)(v287.m256i_i16[8] << 8);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v220 = v287.m256i_i64[1].length;
                                                            if ((v287.m256i_i32[6] >= v220) || (v287.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v221 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v221 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v221, 2);
                                                            v287.m256i_i64[3] = 255;
                                                            v287.m256i_i64[1] = v287.m256i_u8[16];
                                                            *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                            v287.m256i_i64[0] = v287.m256i_i64[2];
                                                            if (v292 >= 0xFF) {
                                                            } else {
                                                                v226 = v292 + 1;
                                                            }
                                                            if (v287.m256i_i32[2] != 0) {
                                                                if (v130 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v286) >= v130.length) || (((int)v286) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v130, (int)v286, 1, v287.m256i_i64[0], Cipher.class);
                                                                v285 = v306;
                                                                v286 = v293;
                                                                if (((int)v306) < ((int)v293)) {
                                                                    if (v226 == 255) {
                                                                    } else {
                                                                        v266 = v226 + 1;
                                                                    }
                                                                    v286 = v306;
                                                                    v269 = v306 + 8;
                                                                    v287.m256i_i32[0] = v306 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(44524, v310))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v238 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v310 = v238.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v240 = NewGlobalRef(v310);
                                                                    v233 = sub_46EF4360ED20(env, 44524, v240);
                                                                }
                                                                v285 = sub_46EF4360F510(env, v233);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v285 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v233) >= v285.length) || (((int)v233) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v130, (int)v233, 1, v287.m256i_i64[0], String.class);
                                                                v285 = v306;
                                                                v286 = v293;
                                                                if (((int)v306) >= ((int)v293)) {
                                                                    hM.h = v130;
                                                                    v278 = new ConcurrentHashMap();
                                                                    if (v278 != 0) {
                                                                        if (v278 == 0) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        super.<init>();
                                                                        hM.n = v278;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v226 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v226;
                                                            }
                                                            // label LABEL_269:
                                                            v292 = 0;
                                                            v293 = v293;
                                                            v286 = v306;
                                                            v179 = v306 + 8;
                                                            v287.m256i_i32[0] = v179;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v132 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v285 = v132.substring(v286);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(44526, v309))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v243 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v309 = v243.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v245 = NewGlobalRef(v309);
                                                                v242 = sub_46EF4360ED20(env, 44526, v245);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v285 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v285 = v285.getBytes(v242);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v286 = v170;
                                                            v287.m256i_i64[0] = v285;
                                                            v287.m256i_i32[2] = 0;
                                                            if (v285 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            if (v287.m256i_i32[2] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v248 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[0] = *(v248 + v287.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v285, v248, 2);
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u32[0]) << 56;
                                                            v287.m256i_i64[1] = v285;
                                                            v287.m256i_i32[4] = 1;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v250 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v250, 2);
                                                            v287.m256i_i64[2] = 2;
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 48;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v252 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v252, 2);
                                                            v287.m256i_i64[2] = 3;
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 40;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v254 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v254, 2);
                                                            v287.m256i_i64[2] = 4;
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 32;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v256 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v256, 2);
                                                            v287.m256i_i64[2] = 5;
                                                            v287.m256i_i64[0] = (int)(v287.m256i_i32[2] << 24);
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v258 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v258, 2);
                                                            v287.m256i_i64[2] = 6;
                                                            v287.m256i_i64[0] = v287.m256i_u8[8] << 16;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v260 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v260, 2);
                                                            v287.m256i_i64[2] = 7;
                                                            v287.m256i_i64[0] = (int)(v287.m256i_i16[4] << 8);
                                                            v287.m256i_i64[1] = v285;
                                                            if ((v287.m256i_i32[4] >= v285.length) || (v287.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v262 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v262, 2);
                                                            *v287.m256i_i8 = v287.m256i_u8[8] | ((int)v287.m256i_u64[0]);
                                                            *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                            v287.m256i_i64[0] = v287.m256i_i64[2];
                                                            v287.m256i_i32[2] = 8;
                                                            v287.m256i_i64[1] = new byte[8];
                                                            v170 = v170 + 1;
                                                            if (v287.m256i_i64[1] == 0) {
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
