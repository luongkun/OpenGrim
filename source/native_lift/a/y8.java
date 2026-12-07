package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/y8
public class y8 implements dw {

    private static i9 N; // La/i9;
    private M o; // La/M;
    private yV E; // La/yV;
    private List P; // Ljava/util/List;
    private int d; // I
    private boolean c; // Z
    private long f; // J
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] e; // [Ljava/lang/String;

    public y8(yV arg0, List arg1, int arg2, boolean arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42dd3330  ((La/il;La/oH;La/Rq;)La/y8;)
    // lift confidence: low
    public static y8 M(il arg0, oH arg1, Rq arg2) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v32;
            long v36;
            long v37;
            long v41;
            long v43;
            long v49;
            long v50;
            long v55;
            long v56;
            long v58;
            long v60;
            long v67;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v94;
            long v97;
            long v101;
            long v103;
            long v104;
            long v119;
            long v125;
            long v127;
            long v130;
            long v136;
            long v144;
            long v149;
            long v152;
            long v157;
            long v163;
            long v165;
            long v167;
            long v174;
            long v182;
            long v190;
            long v193;
            long v195;
            long v201;
            long v203;
            long v204;
            long v206;
            long v212;
            long v213;
            long v217;
            long v222;
            long v224;
            long v227;
            long v231;
            long v239;
            long v245;
            long v248;
            long v250;
            long v256;
            long v258;
            long v264;
            long v265;
            long v269;
            long v275;
            long v277;
            long v284;
            long v291;
            long v293;
            long v298;
            long v301;
            long v303;
            long v309;
            long v311;
            long v317;
            long v318;
            long v322;
            long v325;
            long v327;
            long v334;
            long v342;
            long v354;
            long v356;
            long v362;
            long v364;
            long v368;
            long v373;
            long v374;
            long v378;
            long v380;
            long v382;
            long v389;
            long v394;
            long v400;
            long v403;
            long v405;
            long v411;
            long v416;
            long v417;
            long v423;
            long v424;
            long v428;
            long v430;
            long v431;
            long v433;
            long v440;
            long v442;
            long v447;
            long v448;
            long v453;
            long v455;
            long v458;
            long v459;
            long v463;
            long v468;
            long v469;
            long v473;
            long v474;
            long v478;
            long v480;
            long v487;
            long v492;
            long v501;
            long v503;
            long v509;
            long v511;
            long v513;
            long v519;
            long v524;
            long v525;
            long v527;
            long v528;
            long v536;
            long v538;
            long v539;
            long v540;
            long v542;
            long v543;
            long v544;
            long v546;
            long v548;
            long v549;
            long v550;
            long v551;
            long v552;

        v11 = y8.a ^ 0x1ED53AEEDAFD;
        if (((int)(NativeSupport.raw(3047, v538))) == 0) {
            v58 = Object.lookup();
            return null;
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
            v86[1] = "Y";
            v86[2] = v84;
            v538 = InternalUtil.invokeMethodHandle();
            v538 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v538);
            v538 = sub_46EF4360ED20(a1, 3047, v92);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v539 = (int)(v23.booleanValue());
        v540 = Objects.requireNonNull(arg0);
        v546 = v539;
        v539 = Objects.requireNonNull(arg1);
        v539 = Objects.requireNonNull(arg2);
        v32 = new ArrayList();
        if (v32 == 0) {
            return null;
        }
        if (v32 == 0) {
            // goto LABEL_406;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(3048, v538))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_76;
            }
            if (lookup == 0) {
                // goto LABEL_76;
            }
            v94 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            if (Void.class == 0) {
                // goto LABEL_76;
            }
            v101 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v103 = env;
            if (Class.class == 0) {
                // goto LABEL_343;
            }
            v104 = NativeSupport.raw(a1, 3, Class.class, 0);
            v103 = env;
            if (wX.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v104, 0, wX.class);
            v103 = env;
            if (CNZ.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v104, 1, CNZ.class);
            v103 = env;
            if (sG.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v104, 2, sG.class);
            if (MethodType.class == 0) {
                // goto LABEL_76;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_76;
            }
            v552 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            if (y8.class == 0) {
                // goto LABEL_76;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_76;
            }
            v101 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_345;
            }
            v549 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v103 = env;
            if (Class.class == 0) {
                // goto LABEL_343;
            }
            v119 = NativeSupport.raw(a1, 4, Class.class, 0);
            v103 = env;
            if (List.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v119, 0, List.class);
            v103 = env;
            if (wX.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v119, 1, wX.class);
            v103 = env;
            if (CNZ.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v119, 2, CNZ.class);
            v103 = env;
            if (sG.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v119, 3, sG.class);
            if (MethodType.class == 0) {
                // goto LABEL_76;
            }
            v524 = (int)(((int)(v119 >>> 32)) >>> 32);
            v125 = MethodType.methodType();
            v127 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_346;
            }
            v536 = NativeSupport.raw(a1, "lambda$received$0");
            v524 = 6;
            v551 = MethodHandleNatives.linkMethodHandleConstant();
            v101 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_345:
                v56 = NativeSupport.raw(a1);
                // goto LABEL_77;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v103 = env;
            if (Class.class == 0) {
                // goto LABEL_343;
            }
            v130 = NativeSupport.raw(a1, 3, Class.class, 0, v524, y8.class, v536, v125);
            v103 = env;
            if (wX.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v130, 0, wX.class);
            v103 = env;
            if (CNZ.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v130, 1, CNZ.class);
            v103 = env;
            if (sG.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v130, 2, sG.class);
            if (MethodType.class == 0) {
                // goto LABEL_76;
            }
            v548 = MethodType.methodType();
            // goto LABEL_76;
            v103 = env;
            if (Class.class == 0) {
                // goto LABEL_343;
            }
            v136 = NativeSupport.raw(a1, 6, Class.class, 0, v130);
            v103 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
            v103 = env;
            if (String.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v136, 1, String.class);
            v103 = env;
            if (MethodType.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v136, 2, MethodType.class);
            v136[3] = MethodType.class;
            v103 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v136, 4, MethodHandle.class);
            v103 = env;
            if (MethodType.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v136, 5, MethodType.class);
            v144 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            // goto LABEL_76;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_76;
            }
            v127 = env;
            if (self.findStatic == 0) {
                // label LABEL_346:
                v56 = NativeSupport.raw(a1);
                // goto LABEL_77;
            }
            v525 = NativeSupport.raw(a1, "metafactory");
            v550 = v94.findStatic();
            // goto LABEL_76;
            v103 = env;
            if (Class.class == 0) {
                // goto LABEL_343;
            }
            v149 = NativeSupport.raw(a1, 1, Class.class, 0, v525, v144);
            v103 = env;
            if (List.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v149, 0, List.class);
            if (MethodType.class == 0) {
                // goto LABEL_76;
            }
            v152 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            v103 = env;
            if (Object.class == 0) {
                // goto LABEL_343;
            }
            v157 = NativeSupport.raw(a1, 6, Object.class, 0, v149);
            v157[0] = v94;
            v157[1] = "N";
            v157[2] = v152;
            v157[3] = v552;
            v157[4] = v551;
            v157[5] = v548;
            if (InternalUtil.class == 0) {
                // goto LABEL_76;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_76;
            }
            v538 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_76;
            }
            v538 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            v163 = NewGlobalRef(v538);
            v538 = sub_46EF4360ED20(a1, 3048, v163);
        }
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_313;
        }
        v37 = NativeSupport.raw(a1, 1, Object.class, 0);
        v37[0] = v32;
        if (InternalUtil.class == 0) {
            // goto LABEL_349;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_349;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_349;
        }
        v41 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (((int)(NativeSupport.raw(3049, v538))) != 0) {
            // goto LABEL_35;
        }
        if (Object.class == 0) {
            // goto LABEL_76;
        }
        if (lookup == 0) {
            // goto LABEL_76;
        }
        v165 = Object.lookup();
        // goto LABEL_76;
        v103 = env;
        if (Class.class == 0) {
            // goto LABEL_343;
        }
        v167 = NativeSupport.raw(a1, 3, Class.class, 0);
        v103 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_343;
        }
        NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
        v103 = env;
        if (String.class == 0) {
            // goto LABEL_343;
        }
        NativeSupport.raw(a1, v167, 1, String.class);
        v103 = env;
        if (MethodType.class == 0) {
            // goto LABEL_343;
        }
        NativeSupport.raw(a1, v167, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_76;
        }
        v174 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        // goto LABEL_76;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_76;
        }
        v127 = env;
        if (self.findStatic == 0) {
            // goto LABEL_346;
        }
        NativeSupport.raw(a1, "a");
        v165.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (Void.class == 0) {
            // goto LABEL_76;
        }
        v101 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_344;
        }
        v548 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v103 = env;
        if (Class.class == 0) {
            // goto LABEL_343;
        }
        v182 = NativeSupport.raw(a1, 4, Class.class, 0);
        v103 = env;
        if (Object.class == 0) {
            // goto LABEL_343;
        }
        NativeSupport.raw(a1, v182, 0, Object.class);
        v182[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_76;
        }
        v101 = env;
        if (Long.TYPE == 0) {
            // label LABEL_344:
            // goto LABEL_345;
        }
        v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v182[2] = v190;
        v182[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_76;
        }
        v193 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v103 = env;
        if (Object.class == 0) {
            // goto LABEL_343;
        }
        v195 = NativeSupport.raw(a1, 3, Object.class, 0, v182, v174);
        v195[0] = v165;
        v195[1] = "\u00d8";
        v195[2] = v193;
        if (InternalUtil.class == 0) {
            // goto LABEL_76;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_76;
        }
        v538 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_76;
        }
        v538 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v201 = NewGlobalRef(v538);
        v538 = sub_46EF4360ED20(a1, 3049, v201);
        // label LABEL_35:
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_313;
        }
        v43 = NativeSupport.raw(a1, 4, Object.class, 0, v37);
        v43[0] = arg2;
        v43[1] = v41;
        if (Long.class == 0) {
            // goto LABEL_349;
        }
        if (Long.class == 0) {
            // goto LABEL_349;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_349;
        }
        v49 = Long.valueOf();
        v43[2] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v50 = Long.valueOf();
        v43[3] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_349;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_349;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_349;
        }
        InternalUtil.invokeSpread();
        v55 = env;
        if (NativeSupport.hasException()) {
            v56 = NativeSupport.raw(a1);
            // label LABEL_77:
            v97 = env;
            if (Pl.class == 0) {
                // goto LABEL_408;
            }
            if ((NativeSupport.raw(a1, v56, Pl.class)) == 0) {
                // goto LABEL_409;
            }
            // label LABEL_353:
            if (((int)(NativeSupport.raw(3053, v538))) != 0) {
                // goto LABEL_354;
            }
            if (Object.class == 0) {
                // goto LABEL_370;
            }
            if (lookup == 0) {
                // goto LABEL_370;
            }
            v430 = Object.lookup();
            // goto LABEL_370;
            v416 = env;
            if (Class.class == 0) {
                // goto LABEL_390;
            }
            v433 = NativeSupport.raw(a1, 3, Class.class, 0);
            v416 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_390;
            }
            NativeSupport.raw(a1, v433, 0, MethodHandles.Lookup.class);
            v416 = env;
            if (String.class == 0) {
                // goto LABEL_390;
            }
            NativeSupport.raw(a1, v433, 1, String.class);
            v416 = env;
            if (MethodType.class == 0) {
                // goto LABEL_390;
            }
            NativeSupport.raw(a1, v433, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_370;
            }
            v440 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_370;
            }
            // goto LABEL_370;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_370;
            }
            v442 = env;
            if (self.findStatic == 0) {
                v431 = NativeSupport.raw(a1);
                // goto LABEL_391;
            }
            v528 = NativeSupport.raw(a1, "a");
            v430.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_370;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_409;
            }
            v447 = env;
            v448 = NativeSupport.raw(a1, 3, Class.class, 0, v528, v440);
            v447 = env;
            NativeSupport.raw(a1, v448, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_389;
            }
            v453 = env;
            if (Long.TYPE == 0) {
                v459 = NativeSupport.raw(a1);
                // goto LABEL_453;
            }
            v455 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v448[1] = v455;
            v448[2] = Long.TYPE;
            // label LABEL_389:
            // label LABEL_453:
            if ((v459 instanceof Pl) == 0) {
                v474 = env;
                // goto LABEL_410;
            }
            // label LABEL_394:
            if (((int)(NativeSupport.raw(3054, v538))) == 0) {
                v478 = Object.lookup();
                return null;
                v480 = new Class[3];
                v480[0] = MethodHandles.Lookup.class;
                v480[1] = String.class;
                v480[2] = MethodType.class;
                v487 = MethodType.methodType();
                return null;
                v478.findStatic();
                return null;
                v492 = new Class[3];
                v492[0] = Object.class;
                v492[1] = Long.TYPE;
                v492[2] = Long.TYPE;
                v501 = MethodType.methodType();
                v503 = new Object[3];
                v503[0] = v478;
                v503[1] = "Y";
                v503[2] = v501;
                v538 = InternalUtil.invokeMethodHandle();
                v538 = InternalUtil.spreadOf();
                v509 = NewGlobalRef(v538);
                v538 = sub_46EF4360ED20(a1, 3054, v509);
            }
            v463 = new Object[3];
            v463[0] = v459;
            v468 = Long.valueOf();
            v463[1] = v468;
            v469 = Long.valueOf();
            v463[2] = v469;
            v473 = InternalUtil.invokeSpread();
            if (v473 != 0) {
                v474 = env;
                // label LABEL_410:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_406:
            return null;
            v447 = env;
            v513 = NativeSupport.raw(a1, 3, Object.class, 0, v448);
            v513[0] = v430;
            v513[1] = "Y";
            v513[2] = v458;
            v538 = InternalUtil.invokeMethodHandle();
            v538 = InternalUtil.spreadOf();
            v519 = NewGlobalRef(v538);
            v538 = sub_46EF4360ED20(a1, 3053, v519);
            // label LABEL_354:
            v416 = env;
            v417 = NativeSupport.raw(a1, 3, Object.class, 0);
            v417[0] = v473;
            if (Long.class == 0) {
                // goto LABEL_370;
            }
            if (Long.class == 0) {
                // goto LABEL_370;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_370;
            }
            v423 = Long.valueOf();
            v417[1] = v423;
            if (NativeSupport.hasException()) {
                // goto LABEL_370;
            }
            v424 = Long.valueOf();
            v417[2] = v424;
            if (NativeSupport.hasException()) {
                // goto LABEL_370;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_370;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_370;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_370;
            }
            v428 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_370;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_370;
            }
            if (v428 != 0) {
                Throw();
                // label LABEL_370:
                v431 = NativeSupport.exceptionOccurred();
                // goto LABEL_391;
            }
            v511 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_370;
            v431 = NativeSupport.raw(a1);
            // label LABEL_391:
            v97 = env;
            if ((NativeSupport.raw(a1, v431, Pl.class)) != 0) {
                // goto LABEL_394;
            }
            // label LABEL_409:
            v474 = env;
            // goto LABEL_410;
            // label LABEL_408:
            NativeSupport.raw(a1);
            // goto LABEL_409;
            // label LABEL_390:
            v431 = NativeSupport.raw(a1);
            // goto LABEL_391;
            // goto LABEL_389;
            v459 = NativeSupport.raw(a1);
            // goto LABEL_453;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_76;
        }
        v203 = env;
        if (y8.class == 0) {
            // goto LABEL_314;
        }
        v204 = NativeSupport.raw(a1, y8.class);
        if (v204 == 0) {
            // label LABEL_349:
            v378 = NativeSupport.exceptionOccurred();
            // goto LABEL_350;
        }
        if (((int)(NativeSupport.raw(3050, v538))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_76;
            }
            if (lookup == 0) {
                // goto LABEL_76;
            }
            v380 = Object.lookup();
            // goto LABEL_76;
            v103 = env;
            if (Class.class == 0) {
                // goto LABEL_343;
            }
            v382 = NativeSupport.raw(a1, 3, Class.class, 0);
            v103 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v382, 0, MethodHandles.Lookup.class);
            v103 = env;
            if (String.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v382, 1, String.class);
            v103 = env;
            if (MethodType.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v382, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_76;
            }
            v389 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            // goto LABEL_76;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_76;
            }
            v127 = env;
            if (self.findStatic == 0) {
                // goto LABEL_346;
            }
            v527 = NativeSupport.raw(a1, "a");
            v548 = v380.findStatic();
            // goto LABEL_76;
            v103 = env;
            if (Class.class == 0) {
                // goto LABEL_343;
            }
            v394 = NativeSupport.raw(a1, 3, Class.class, 0, v527, v389);
            v103 = env;
            if (Object.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, v394, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_76;
            }
            v101 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_344;
            }
            v400 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v394[1] = v400;
            v394[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_76;
            }
            v403 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            v103 = env;
            if (Object.class == 0) {
                // goto LABEL_343;
            }
            v405 = NativeSupport.raw(a1, 3, Object.class, 0, v394);
            v405[0] = v380;
            v405[1] = "Y";
            v405[2] = v403;
            if (InternalUtil.class == 0) {
                // goto LABEL_76;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_76;
            }
            v538 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_76;
            }
            v538 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            v411 = NewGlobalRef(v538);
            v538 = sub_46EF4360ED20(a1, 3050, v411);
        }
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_313;
        }
        v206 = NativeSupport.raw(a1, 3, Object.class, 0, v43);
        v206[0] = arg1;
        if (Long.class == 0) {
            // goto LABEL_349;
        }
        if (Long.class == 0) {
            // goto LABEL_349;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_349;
        }
        v212 = Long.valueOf();
        v206[1] = v212;
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v213 = Long.valueOf();
        v206[2] = v213;
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_349;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_349;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_349;
        }
        v217 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (List.class == 0) {
            // goto LABEL_349;
        }
        if (List.class == 0) {
            // goto LABEL_349;
        }
        v36 = env;
        if (List.copyOf == 0) {
            // goto LABEL_313;
        }
        v542 = NativeSupport.raw(a1, List.class, List.copyOf, v32);
        if (NativeSupport.hasException()) {
            // label LABEL_76:
            v56 = NativeSupport.exceptionOccurred();
            // goto LABEL_77;
        }
        if (((int)(NativeSupport.raw(3051, v538))) != 0) {
            // goto LABEL_208;
        }
        if (Object.class == 0) {
            // goto LABEL_76;
        }
        if (lookup == 0) {
            // goto LABEL_76;
        }
        v222 = Object.lookup();
        // goto LABEL_76;
        v103 = env;
        if (Class.class == 0) {
            // goto LABEL_343;
        }
        v224 = NativeSupport.raw(a1, 3, Class.class, 0);
        v103 = env;
        // label LABEL_343:
        v56 = NativeSupport.raw(a1);
        // goto LABEL_77;
        NativeSupport.raw(a1, v224, 2, v227);
        if (methodType == 0) {
            // goto LABEL_76;
        }
        v231 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        // goto LABEL_76;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_76;
        }
        v127 = env;
        if (self.findStatic == 0) {
            // goto LABEL_346;
        }
        NativeSupport.raw(a1, "a");
        v222.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (Integer.class == 0) {
            // goto LABEL_76;
        }
        v101 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v103 = env;
        if (Class.class == 0) {
            // goto LABEL_343;
        }
        v239 = NativeSupport.raw(a1, 3, Class.class, 0);
        v103 = env;
        if (Object.class == 0) {
            // goto LABEL_343;
        }
        NativeSupport.raw(a1, v239, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_76;
        }
        v101 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_344;
        }
        v245 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v239[1] = v245;
        v239[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_76;
        }
        v248 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v103 = env;
        if (Object.class == 0) {
            // goto LABEL_343;
        }
        v250 = NativeSupport.raw(a1, 3, Object.class, 0, v239, v231);
        v250[0] = v222;
        v250[1] = "\u00d8";
        v250[2] = v248;
        if (InternalUtil.class == 0) {
            // goto LABEL_76;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_76;
        }
        v538 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_76;
        }
        v538 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v256 = NewGlobalRef(v538);
        v538 = sub_46EF4360ED20(a1, 3051, v256);
        // label LABEL_208:
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_313;
        }
        v258 = NativeSupport.raw(a1, 3, Object.class, 0);
        v258[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_349;
        }
        if (Long.class == 0) {
            // goto LABEL_349;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_349;
        }
        v264 = Long.valueOf();
        v258[1] = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v265 = Long.valueOf();
        v258[2] = v265;
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_349;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_349;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_349;
        }
        v269 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (Integer.class == 0) {
            // goto LABEL_349;
        }
        if (self.intValue == 0) {
            // goto LABEL_349;
        }
        v543 = v269.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v544 = 1;
        if (y8.class == 0) {
            // goto LABEL_349;
        }
        if (y8.class == 0) {
            // goto LABEL_349;
        }
        if (self. >= init>) {
            // goto LABEL_349;
        }
        if (v204 == 0) {
            v291 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_349;
        }
        super.<init>(v217);
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        if (((int)(NativeSupport.raw(3052, v538))) != 0) {
            // goto LABEL_255;
        }
        if (Object.class == 0) {
            // goto LABEL_349;
        }
        if (lookup == 0) {
            // goto LABEL_349;
        }
        v275 = Object.lookup();
        // goto LABEL_349;
        v36 = env;
        if (Class.class == 0) {
            // goto LABEL_313;
        }
        v277 = NativeSupport.raw(a1, 3, Class.class, 0);
        v36 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_313;
        }
        NativeSupport.raw(a1, v277, 0, MethodHandles.Lookup.class);
        v36 = env;
        if (String.class == 0) {
            // goto LABEL_313;
        }
        NativeSupport.raw(a1, v277, 1, String.class);
        v36 = env;
        if (MethodType.class == 0) {
            // goto LABEL_313;
        }
        NativeSupport.raw(a1, v277, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_349;
        }
        v284 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        // goto LABEL_349;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_349;
        }
        v203 = env;
        if (self.findStatic == 0) {
            // label LABEL_314:
            v378 = NativeSupport.raw(a1);
            // goto LABEL_350;
        }
        NativeSupport.raw(a1, "a");
        v275.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        if (Boolean.class == 0) {
            // goto LABEL_349;
        }
        v291 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_456:
            v378 = NativeSupport.raw(a1);
            // goto LABEL_350;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v36 = env;
        if (Class.class == 0) {
            // label LABEL_313:
            v378 = NativeSupport.raw(a1);
            // label LABEL_350:
            v97 = env;
            if (Pl.class == 0) {
                // goto LABEL_408;
            }
            if ((NativeSupport.raw(a1, v378, Pl.class)) == 0) {
                // goto LABEL_409;
            }
            // goto LABEL_353;
        }
        v293 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_349;
        }
        v291 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_456;
        }
        v298 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v293[0] = v298;
        v293[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_349;
        }
        v301 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_313;
        }
        v303 = NativeSupport.raw(a1, 3, Object.class, 0, v293, v284);
        v303[0] = v275;
        v303[1] = "Y";
        v303[2] = v301;
        if (InternalUtil.class == 0) {
            // goto LABEL_349;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_349;
        }
        v538 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_349;
        }
        v538 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        v309 = NewGlobalRef(v538);
        v538 = sub_46EF4360ED20(a1, 3052, v309);
        // label LABEL_255:
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_313;
        }
        v311 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_349;
        }
        if (Long.class == 0) {
            // goto LABEL_349;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_349;
        }
        v317 = Long.valueOf();
        v311[0] = v317;
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        v318 = Long.valueOf();
        v311[1] = v318;
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_349;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_349;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_349;
        }
        v322 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        if (Boolean.class == 0) {
            // goto LABEL_349;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_349;
        }
        v540 = (int)(v322.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        if (((int)v540) == 0) {
            return null;
        }
        v540 = Pl.class == 0;
        if (((int)(NativeSupport.raw(3055, v538))) == 0) {
            v325 = Object.lookup();
            return null;
            v327 = new Class[3];
            v327[0] = MethodHandles.Lookup.class;
            v327[1] = String.class;
            v327[2] = MethodType.class;
            v334 = MethodType.methodType();
            return null;
            v325.findStatic();
            v342 = new Class[3];
            v342[0] = Boolean.TYPE;
            v342[1] = Long.TYPE;
            v342[2] = Long.TYPE;
            v354 = MethodType.methodType();
            v356 = new Object[3];
            v356[0] = v325;
            v356[1] = "Y";
            v356[2] = v354;
            v538 = InternalUtil.invokeMethodHandle();
            v538 = InternalUtil.spreadOf();
            v362 = NewGlobalRef(v538);
            v538 = sub_46EF4360ED20(a1, 3055, v362);
        }
        v364 = new Object[3];
        v368 = Boolean.valueOf();
        v364[0] = v368;
        v373 = Long.valueOf();
        v364[1] = v373;
        v374 = Long.valueOf();
        v364[2] = v374;
        InternalUtil.invokeSpread();
    }

    public static y8 k(il arg0, oH arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef42dd9270  (()La/M;)
    // lift confidence: high
    public M y() {
            return self.o;
    }

    // native EA: 0x46ef42dd9370  (()J)
    // lift confidence: high
    public long O() {
            return self.f;
    }

    // native EA: 0x46ef42dd9470  (()La/yV;)
    // lift confidence: high
    public yV d() {
            return self.E;
    }

    // native EA: 0x46ef42dd9570  (()Ljava/util/List;)
    // lift confidence: high
    public List D() {
            return self.P;
    }

    public boolean Q() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef42dd9670  ((La/wX;)Z)
    // lift confidence: medium
    public boolean l(wX arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v29;
            long v30;
            long v34;
            long v37;
            long v43;
            long v44;
            long v49;
            long v50;
            long v54;
            long v57;
            long v60;
            long v68;
            long v75;
            long v78;
            long v87;
            long v89;
            long v95;
            long v98;
            long v101;
            long v106;
            long v112;
            long v115;
            long v124;
            long v126;
            long v130;
            long v133;
            long v136;
            long v141;
            long v147;
            long v150;
            long v166;
            long v168;
            long v172;
            long v180;
            long v181;
            long v183;

        if (((int)(NativeSupport.raw(3056, v180))) == 0) {
            v57 = Object.lookup();
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v68 = MethodType.methodType();
            v57.findStatic();
            v75 = new Class[3];
            v78 = env;
            NativeSupport.raw(a1, v75, 0, Object.class);
            v75[1] = Long.TYPE;
            v75[2] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v57;
            v89[1] = "\u00d8";
            v89[2] = v87;
            v180 = InternalUtil.invokeMethodHandle();
            v180 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v180);
            v180 = sub_46EF4360ED20(a1, 3056, v95);
        }
        v10 = new Object[3];
        v10[0] = arg0;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        v20 = InternalUtil.invokeSpread();
        v20.intValue();
        if (((int)(NativeSupport.raw(3057, v180))) == 0) {
            v183 = Object.lookup();
            return false;
            v98 = new Class[3];
            v101 = env;
            NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v106 = MethodType.methodType();
            return false;
            v181 = v183.findStatic();
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v183;
            v126[1] = "\u00d8";
            v126[2] = v124;
            v180 = InternalUtil.invokeMethodHandle();
            v180 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v180);
            v180 = sub_46EF4360ED20(a1, 3057, v130);
        }
        v23 = new Object[3];
        v23[0] = arg0;
        v29 = Long.valueOf();
        v23[1] = v29;
        v30 = Long.valueOf();
        v23[2] = v30;
        v34 = InternalUtil.invokeSpread();
        v34.intValue();
        if (((int)(NativeSupport.raw(3058, v180))) == 0) {
            v183 = Object.lookup();
            return false;
            v133 = new Class[3];
            v136 = env;
            NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
            v133[1] = String.class;
            v133[2] = MethodType.class;
            v141 = MethodType.methodType();
            return false;
            v181 = v183.findStatic();
            v147 = new Class[5];
            v150 = env;
            NativeSupport.raw(a1, v147, 0, Object.class);
            v147[1] = Integer.TYPE;
            v147[2] = Integer.TYPE;
            v147[3] = Long.TYPE;
            v147[4] = Long.TYPE;
            v166 = MethodType.methodType();
            v168 = new Object[3];
            v168[0] = v183;
            v168[1] = "\u00d8";
            v168[2] = v166;
            v180 = InternalUtil.invokeMethodHandle();
            v180 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v180);
            v180 = sub_46EF4360ED20(a1, 3058, v172);
        }
        v37 = new Object[5];
        v37[0] = self;
        v43 = Integer.valueOf();
        v37[1] = v43;
        v44 = Integer.valueOf();
        v37[2] = v44;
        v49 = Long.valueOf();
        v37[3] = v49;
        v50 = Long.valueOf();
        v37[4] = v50;
        v54 = InternalUtil.invokeSpread();
        v54.booleanValue();
    }

    public i9 G(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public boolean c(int arg0, int arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef42ddb420  (()I)
    // lift confidence: medium
    public int x() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v42;
            long v45;
            long v54;
            long v56;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(3059, v66))) == 0) {
            v25 = Object.lookup();
            return 0;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            return 0;
            v25.findStatic();
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, Object.class);
            v42[1] = Long.TYPE;
            v42[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v25;
            v56[1] = "\u00d8";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 3059, v62);
        }
        v11 = new Object[3];
        v11[0] = self.E;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.intValue();
    }

    // native EA: 0x46ef42ddbee0  (()I)
    // lift confidence: high
    public int Z() {
            return self.d;
    }

    // native EA: 0x46ef42ddbfe0  ((Ljava/util/List;La/wX;La/CNZ;La/sG;)V)
    // lift confidence: low
    private static void lambda$received$0(List arg0, wX arg1, CNZ arg2, sG arg3) {
            long v10;
            long v16;

        v10 = new CJw();
        if (v10 != 0) {
            super.<init>(arg1, arg2, arg3);
            if (arg0 != 0) {
                v16 = arg0.add(v10);
        }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42ddc1a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42ddc1b0  ((JJ)I)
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
        if (y8.class == 0) {
            // goto LABEL_138;
        }
        if (y8.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (y8.e == 0) {
            // goto LABEL_135;
        }
        if (v6 >= y8.e.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (y8.e[0] != 0) {
            // goto LABEL_7;
        }
        if (y8.class == 0) {
            // goto LABEL_138;
        }
        if (y8.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (y8.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= y8.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((y8.b[0] != 0) && ((y8.b[0] instanceof String) != 0)) {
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
                    v62 = ((-49) + ((v5 >> 35) & 0x7F)) + ((((-49) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = y8.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (y8.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = y8.b[0].toCharArray();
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
                        if (y8.class == 0) {
                            break;
                        }
                        if (y8.e == 0) {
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
                        if (y8.e == 0) {
                            // goto LABEL_135;
                        }
                        y8.e[(int)v6] = v50;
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

    // native EA: 0x46ef42ddd1d0  (()V)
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
            long v260;
            long v261;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v276;
            long v277;
            Object[] v352 = new Object[3];
            Object[] v354 = new Object[4];
            Object[] v356 = new Object[4];
            Object[] v358 = new Object[5];
            Object[] v361 = new Object[6];
            Object[] v363 = new Object[6];
            Object[] v375 = new Object[8];
            Object[] v378 = new Object[8];
            Object[] v381 = new Object[8];
            Object[] v384 = new Object[4];
            Object[] v385 = new Object[6];
            Object[] v386 = new Object[8];
            Object[] v388 = new Object[6];
            Object[] v389 = new Object[6];
            Object[] v390 = new Object[6];
            Object[] v391 = new Object[6];
            Object[] v392 = new Object[6];
            Object[] v393 = new Object[6];
            Object[] v394 = new Object[6];
            Object[] v395 = new Object[6];
            Object[] v396 = new Object[6];
            Object[] v397 = new Object[6];
            Object[] v398 = new Object[6];
            Object[] v399 = new Object[6];
            Object[] v400 = new Object[6];
            Object[] v401 = new Object[6];
            Object[] v402 = new Object[6];
            Object[] v403 = new Object[11];
            Object[] v405 = new Object[14];

        if (((int)(NativeSupport.raw(3060, v277))) != 0) {
            if (y8.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x26004E002F0020);
            v277 = v39.intern();
            v41 = NewGlobalRef(v277);
            v277 = sub_46EF4360ED20(env, 3060, v41);
            if (y8.b != 0) {
                // label LABEL_7:
                y8.b[0] = v277;
                if (((int)(NativeSupport.raw(3061, v276))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x8000800530000);
                    v276 = v43.intern();
                    v45 = NewGlobalRef(v276);
                    v276 = sub_46EF4360ED20(env, 3061, v45);
                }
                y8.b[1] = v276;
                y8.b[2] = Void.TYPE;
                if (((int)(NativeSupport.raw(3062, v275))) != 0) {
                    if (y8.e != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v46 = NativeSupport.newString(stack);
                    v275 = v46.intern();
                    v48 = NewGlobalRef(v275);
                    v275 = sub_46EF4360ED20(env, 3062, v48);
                    if (y8.e != 0) {
                        // label LABEL_20:
                        y8.e[2] = v275;
                        if (((int)(NativeSupport.raw(3063, v274))) != 0) {
                        } else {
                            __rdtsc();
                            v49 = NativeSupport.newString(&0x730008007D0060);
                            v274 = v49.intern();
                            v51 = NewGlobalRef(v274);
                            v274 = sub_46EF4360ED20(env, 3063, v51);
                        }
                        y8.b[3] = v274;
                        y8.b[4] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(3064, v273))) != 0) {
                            if (y8.e != 0) {
                                // label LABEL_33:
                                y8.e[4] = v273;
                                if (((int)(NativeSupport.raw(3065, v272))) != 0) {
                                } else {
                                    __rdtsc();
                                    v55 = NativeSupport.newString(&0x5007900230050);
                                    v272 = v55.intern();
                                    v57 = NewGlobalRef(v272);
                                    v272 = sub_46EF4360ED20(env, 3065, v57);
                                }
                                y8.b[5] = v272;
                                if (((int)(NativeSupport.raw(3066, v271))) != 0) {
                                } else {
                                    __rdtsc();
                                    v58 = NativeSupport.newString(&0x49007A00770063);
                                    v271 = v58.intern();
                                    v60 = NewGlobalRef(v271);
                                    v271 = sub_46EF4360ED20(env, 3066, v60);
                                }
                                y8.b[6] = v271;
                                if (((int)(NativeSupport.raw(3067, v270))) != 0) {
                                } else {
                                    __rdtsc();
                                    v61 = NativeSupport.newString(&0x2F005300070071);
                                    v270 = v61.intern();
                                    v63 = NewGlobalRef(v270);
                                    v270 = sub_46EF4360ED20(env, 3067, v63);
                                }
                                y8.b[7] = v270;
                                if (((int)(NativeSupport.raw(3068, v269))) != 0) {
                                } else {
                                    __rdtsc();
                                    v64 = NativeSupport.newString(&0x700350066004E);
                                    v269 = v64.intern();
                                    v66 = NewGlobalRef(v269);
                                    v269 = sub_46EF4360ED20(env, 3068, v66);
                                }
                                y8.b[8] = v269;
                                if (((int)(NativeSupport.raw(3069, v268))) != 0) {
                                } else {
                                    __rdtsc();
                                    v67 = NativeSupport.newString(&0x3006E005E0013);
                                    v268 = v67.intern();
                                    v69 = NewGlobalRef(v268);
                                    v268 = sub_46EF4360ED20(env, 3069, v69);
                                }
                                y8.b[9] = v268;
                                if (((int)(NativeSupport.raw(3070, v267))) != 0) {
                                } else {
                                    __rdtsc();
                                    v70 = NativeSupport.newString(&0x3F00340035000F);
                                    v267 = v70.intern();
                                    v72 = NewGlobalRef(v267);
                                    v267 = sub_46EF4360ED20(env, 3070, v72);
                                }
                                y8.b[10] = v267;
                                y8.b[11] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(3071, v266))) != 0) {
                                    if (y8.e != 0) {
                                        // goto LABEL_61;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    v266 = v73.intern();
                                    v75 = NewGlobalRef(v266);
                                    v266 = sub_46EF4360ED20(env, 3071, v75);
                                    if (y8.e != 0) {
                                        // label LABEL_61:
                                        y8.e[11] = v266;
                                        if (((int)(NativeSupport.raw(3072, v265))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x76004D002C002B);
                                            v265 = v76.intern();
                                            v78 = NewGlobalRef(v265);
                                            v265 = sub_46EF4360ED20(env, 3072, v78);
                                        }
                                        y8.b[12] = v265;
                                        if (((int)(NativeSupport.raw(3073, v264))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x1C001A001C003D);
                                            v264 = v80.intern();
                                            v82 = NewGlobalRef(v264);
                                            v264 = sub_46EF4360ED20(env, 3073, v82);
                                        }
                                        y8.b[13] = v264;
                                        if (((int)(NativeSupport.raw(3074, v263))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x59001C0041004A);
                                            v263 = v84.intern();
                                            v86 = NewGlobalRef(v263);
                                            v263 = sub_46EF4360ED20(env, 3074, v86);
                                        }
                                        y8.b[14] = v263;
                                        if (((int)(NativeSupport.raw(3075, v262))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x6000420045001E);
                                            v262 = v88.intern();
                                            v90 = NewGlobalRef(v262);
                                            v262 = sub_46EF4360ED20(env, 3075, v90);
                                        }
                                        y8.b[15] = v262;
                                        if (((int)(NativeSupport.raw(3076, v261))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x60000100740045);
                                            v261 = v92.intern();
                                            v94 = NewGlobalRef(v261);
                                            v261 = sub_46EF4360ED20(env, 3076, v94);
                                        }
                                        y8.b[16] = v261;
                                        if (((int)(NativeSupport.raw(3077, v260))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v96 = NativeSupport.newString(stack);
                                            v260 = v96.intern();
                                            v98 = NewGlobalRef(v260);
                                            v260 = sub_46EF4360ED20(env, 3077, v98);
                                        }
                                        y8.b[17] = v260;
                                        if (((int)(NativeSupport.raw(3078, v259))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&0x6200110075006A);
                                            v259 = v100.intern();
                                            v102 = NewGlobalRef(v259);
                                            v259 = sub_46EF4360ED20(env, 3078, v102);
                                        }
                                        y8.b[18] = v259;
                                        if (((int)(NativeSupport.raw(3079, v258))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v104 = NativeSupport.newString(&0x39000600660035);
                                            v258 = v104.intern();
                                            v106 = NewGlobalRef(v258);
                                            v258 = sub_46EF4360ED20(env, 3079, v106);
                                        }
                                        y8.b[19] = v258;
                                        if (((int)(NativeSupport.raw(3080, v257))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v108 = NativeSupport.newString(&0x12007A006E0066);
                                            v257 = v108.intern();
                                            v110 = NewGlobalRef(v257);
                                            v257 = sub_46EF4360ED20(env, 3080, v110);
                                        }
                                        y8.b[20] = v257;
                                        if (((int)(NativeSupport.raw(3081, v256))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v112 = NativeSupport.newString(&0x5C0041001A0064);
                                            v256 = v112.intern();
                                            v114 = NewGlobalRef(v256);
                                            v256 = sub_46EF4360ED20(env, 3081, v114);
                                        }
                                        y8.b[21] = v256;
                                        if (((int)(NativeSupport.raw(3082, v255))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v116 = NativeSupport.newString(&0x2F00130069006D);
                                            v255 = v116.intern();
                                            v118 = NewGlobalRef(v255);
                                            v255 = sub_46EF4360ED20(env, 3082, v118);
                                        }
                                        y8.b[22] = v255;
                                        if (((int)(NativeSupport.raw(3083, v254))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v120 = NativeSupport.newString(&7012397);
                                            v254 = v120.intern();
                                            v122 = NewGlobalRef(v254);
                                            v254 = sub_46EF4360ED20(env, 3083, v122);
                                        }
                                        y8.b[23] = v254;
                                        if (((int)(NativeSupport.raw(3084, v253))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v124 = NativeSupport.newString(stack);
                                            v253 = v124.intern();
                                            v126 = NewGlobalRef(v253);
                                            v253 = sub_46EF4360ED20(env, 3084, v126);
                                        }
                                        y8.b[24] = v253;
                                        if (((int)(NativeSupport.raw(3085, v252))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v128 = NativeSupport.newString(stack);
                                            v252 = v128.intern();
                                            v130 = NewGlobalRef(v252);
                                            v252 = sub_46EF4360ED20(env, 3085, v130);
                                        }
                                        y8.b[25] = v252;
                                        if (((int)(NativeSupport.raw(3086, v251))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v132 = NativeSupport.newString(stack);
                                            v251 = v132.intern();
                                            v134 = NewGlobalRef(v251);
                                            v251 = sub_46EF4360ED20(env, 3086, v134);
                                        }
                                        y8.b[26] = v251;
                                        if (((int)(NativeSupport.raw(3087, v250))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v136 = NativeSupport.newString(stack);
                                            v250 = v136.intern();
                                            v138 = NewGlobalRef(v250);
                                            v250 = sub_46EF4360ED20(env, 3087, v138);
                                        }
                                        y8.b[27] = v250;
                                        if (((int)(NativeSupport.raw(3088, v249))) != 0) {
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
                                            v140 = NativeSupport.newString(stack);
                                            v249 = v140.intern();
                                            v142 = NewGlobalRef(v249);
                                            v249 = sub_46EF4360ED20(env, 3088, v142);
                                        }
                                        y8.b[28] = v249;
                                        if (((int)(NativeSupport.raw(3089, v248))) != 0) {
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
                                            v248 = v144.intern();
                                            v146 = NewGlobalRef(v248);
                                            v248 = sub_46EF4360ED20(env, 3089, v146);
                                        }
                                        y8.b[29] = v248;
                                        if (((int)(NativeSupport.raw(3090, v247))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v148 = NativeSupport.newString(stack);
                                            v247 = v148.intern();
                                            v150 = NewGlobalRef(v247);
                                            v247 = sub_46EF4360ED20(env, 3090, v150);
                                        }
                                        y8.b[30] = v247;
                                        if (((int)(NativeSupport.raw(3091, v246))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v152 = NativeSupport.newString(stack);
                                            v246 = v152.intern();
                                            v154 = NewGlobalRef(v246);
                                            v246 = sub_46EF4360ED20(env, 3091, v154);
                                        }
                                        y8.b[31] = v246;
                                        if (((int)(NativeSupport.raw(3092, v245))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v156 = NativeSupport.newString(stack);
                                            v245 = v156.intern();
                                            v158 = NewGlobalRef(v245);
                                            v245 = sub_46EF4360ED20(env, 3092, v158);
                                        }
                                        y8.b[32] = v245;
                                        if (((int)(NativeSupport.raw(3094, v244))) != 0) {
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
                                            v160 = NativeSupport.newString(stack);
                                            v244 = v160.intern();
                                            v162 = NewGlobalRef(v244);
                                            v244 = sub_46EF4360ED20(env, 3094, v162);
                                        }
                                        y8.b[33] = v244;
                                        if (((int)(NativeSupport.raw(3098, v243))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v164 = NativeSupport.newString(stack);
                                            v243 = v164.intern();
                                            v166 = NewGlobalRef(v243);
                                            v243 = sub_46EF4360ED20(env, 3098, v166);
                                        }
                                        y8.b[34] = v243;
                                        if (((int)(NativeSupport.raw(3100, v242))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v168 = NativeSupport.newString(stack);
                                            v242 = v168.intern();
                                            v170 = NewGlobalRef(v242);
                                            v242 = sub_46EF4360ED20(env, 3100, v170);
                                        }
                                        y8.b[35] = v242;
                                        if (((int)(NativeSupport.raw(3104, v241))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v172 = NativeSupport.newString(stack);
                                            v241 = v172.intern();
                                            v174 = NewGlobalRef(v241);
                                            v241 = sub_46EF4360ED20(env, 3104, v174);
                                        }
                                        y8.b[36] = v241;
                                        if (((int)(NativeSupport.raw(3106, v240))) != 0) {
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
                                            v176 = NativeSupport.newString(stack);
                                            v240 = v176.intern();
                                            v178 = NewGlobalRef(v240);
                                            v240 = sub_46EF4360ED20(env, 3106, v178);
                                        }
                                        y8.b[37] = v240;
                                        if (((int)(NativeSupport.raw(3108, v239))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v180 = NativeSupport.newString(stack);
                                            v239 = v180.intern();
                                            v182 = NewGlobalRef(v239);
                                            v239 = sub_46EF4360ED20(env, 3108, v182);
                                        }
                                        y8.b[38] = v239;
                                        if (((int)(NativeSupport.raw(3109, v238))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v184 = NativeSupport.newString(stack);
                                            v238 = v184.intern();
                                            v186 = NewGlobalRef(v238);
                                            v238 = sub_46EF4360ED20(env, 3109, v186);
                                        }
                                        y8.b[39] = v238;
                                        if (((int)(NativeSupport.raw(3111, v237))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v188 = NativeSupport.newString(stack);
                                            v237 = v188.intern();
                                            v190 = NewGlobalRef(v237);
                                            v237 = sub_46EF4360ED20(env, 3111, v190);
                                        }
                                        y8.b[40] = v237;
                                        if (((int)(NativeSupport.raw(3113, v236))) != 0) {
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
                                            v192 = NativeSupport.newString(stack);
                                            v236 = v192.intern();
                                            v194 = NewGlobalRef(v236);
                                            v236 = sub_46EF4360ED20(env, 3113, v194);
                                        }
                                        y8.b[41] = v236;
                                        if (((int)(NativeSupport.raw(3115, v235))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v196 = NativeSupport.newString(stack);
                                            v235 = v196.intern();
                                            v198 = NewGlobalRef(v235);
                                            v235 = sub_46EF4360ED20(env, 3115, v198);
                                        }
                                        y8.b[42] = v235;
                                        if (((int)(NativeSupport.raw(3117, v234))) != 0) {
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
                                            v200 = NativeSupport.newString(stack);
                                            v234 = v200.intern();
                                            v202 = NewGlobalRef(v234);
                                            v234 = sub_46EF4360ED20(env, 3117, v202);
                                        }
                                        y8.b[43] = v234;
                                        if (((int)(NativeSupport.raw(3119, v233))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v204 = NativeSupport.newString(stack);
                                            v233 = v204.intern();
                                            v206 = NewGlobalRef(v233);
                                            v233 = sub_46EF4360ED20(env, 3119, v206);
                                        }
                                        y8.b[44] = v233;
                                        if (((int)(NativeSupport.raw(3121, v232))) != 0) {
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
                                            v208 = NativeSupport.newString(&0x56003F004D0007);
                                            v232 = v208.intern();
                                            v210 = NewGlobalRef(v232);
                                            v232 = sub_46EF4360ED20(env, 3121, v210);
                                        }
                                        y8.b[45] = v232;
                                        if (((int)(NativeSupport.raw(3122, v231))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v212 = NativeSupport.newString(stack);
                                            v231 = v212.intern();
                                            v214 = NewGlobalRef(v231);
                                            v231 = sub_46EF4360ED20(env, 3122, v214);
                                        }
                                        y8.b[46] = v231;
                                        if (((int)(NativeSupport.raw(3123, v230))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v216 = NativeSupport.newString(stack);
                                            v230 = v216.intern();
                                            v218 = NewGlobalRef(v230);
                                            v230 = sub_46EF4360ED20(env, 3123, v218);
                                        }
                                        y8.b[47] = v230;
                                        if (((int)(NativeSupport.raw(3124, v229))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v220 = NativeSupport.newString(stack);
                                            v229 = v220.intern();
                                            v222 = NewGlobalRef(v229);
                                            v229 = sub_46EF4360ED20(env, 3124, v222);
                                        }
                                        y8.b[48] = v229;
                                        if (((int)(NativeSupport.raw(3125, v228))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v224 = NativeSupport.newString(stack);
                                            v228 = v224.intern();
                                            v226 = NewGlobalRef(v228);
                                            v228 = sub_46EF4360ED20(env, 3125, v226);
                                        }
                                        y8.b[49] = v228;
                                        return;
                                    }
                                }
                                // label LABEL_119:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v52 = NativeSupport.newString(stack);
                            v273 = v52.intern();
                            v54 = NewGlobalRef(v273);
                            v273 = sub_46EF4360ED20(env, 3064, v54);
                            if (y8.e != 0) {
                                // goto LABEL_33;
                            }
                        }
                        // goto LABEL_119;
                    }
                }
                // goto LABEL_119;
            }
        }
        // goto LABEL_119;
    }

    // native EA: 0x46ef42de2370  ((JJ)Ljava/lang/Class;)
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

        v53 = y8.a(arg0);
        v54 = v53;
        if (y8.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= y8.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((y8.b[0] == 0) || (v15 = y8.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((y8.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (y8.class == 0) {
            // goto LABEL_41;
        }
        if (y8.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (y8.e == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, y8.class, y8.e);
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
        if (y8.class == 0) {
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
        if (y8.class == 0) {
            // goto LABEL_41;
        }
        if (y8.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, y8.class, y8.b);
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

    // native EA: 0x46ef42de2b50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42de2fd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (y8.class == 0) {
            // goto LABEL_4;
        }
        if (y8.a == 0) {
            // goto LABEL_4;
        }
        v30 = y8.a(arg0);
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
                if (y8.class == 0) {
                    // goto LABEL_4;
                }
                if (y8.b == 0) {
                    // goto LABEL_4;
                }
                v30 = y8.b(v30);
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

    private static Field c(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef42de3810  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42de33b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (y8.class == 0) {
            // goto LABEL_4;
        }
        if (y8.a == 0) {
            // goto LABEL_4;
        }
        v37 = y8.a(arg0);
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
                if (y8.class == 0) {
                    // goto LABEL_4;
                }
                if (y8.b == 0) {
                    // goto LABEL_4;
                }
                v37 = y8.b(v37);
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

    // native EA: 0x46ef42de3f90  ((JJ)Ljava/lang/reflect/Method;)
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

        if (y8.class == 0) {
            // goto LABEL_4;
        }
        if (y8.a == 0) {
            // goto LABEL_4;
        }
        v315 = y8.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (y8.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (y8.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= y8.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((y8.b[0] == 0) || (v16 = y8.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = y8.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (y8.b[0] != 0) {
                v315 = y8.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.e.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
        if (y8.class == 0) {
            // goto LABEL_4;
        }
        if (y8.b == 0) {
            // goto LABEL_4;
        }
        v315 = y8.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
                if (y8.class == 0) {
                    // goto LABEL_4;
                }
                if (y8.b == 0) {
                    // goto LABEL_4;
                }
                v315 = y8.b(v315);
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
        if (y8.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (y8.a == 0) {
                // goto LABEL_4;
            }
            v315 = y8.a(&AbstractMap.SimpleImmutableEntry.e[0]);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(3126, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 3126, v105);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = y8.b(&0x60BBEE1B51621);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.e[0].getInterfaces();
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
                            if (y8.class == 0) {
                                // goto LABEL_4;
                            }
                            if (y8.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = y8.b(v315);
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
                        if (y8.b == 0) {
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
                        if (y8.b == 0) {
                            // goto LABEL_289;
                        }
                        y8.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(3127, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 3127, v172);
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
                        if (((int)(NativeSupport.raw(3128, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 3128, v197);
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
                        if (y8.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = y8.b[0].getName();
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
                        if (y8.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = y8.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.e[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.e[0][0];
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
                                if (((int)(NativeSupport.raw(3129, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 3129, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.e[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.e[0].toString();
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
                        if (y8.class == 0) {
                            // goto LABEL_4;
                        }
                        if (y8.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = y8.b(&0x60BBEE1B51621);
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
            if (y8.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42de74b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 192) {
            if ((((int)v138) != 83) && (((int)v138) != 97)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 204) || (((int)v138) == 193)) {
            // label LABEL_11:
            if (y8.class == 0) {
                // goto LABEL_22;
            }
            if (y8.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (y8.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, y8.class, y8.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (y8.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, y8.class, y8.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (y8.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, y8.class, y8.a, arg4);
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
                        case 204:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 193:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 83:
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
        if (y8.class == 0) {
            // goto LABEL_22;
        }
        if (y8.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, y8.class, y8.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (y8.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, y8.class, y8.b);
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
        if (y8.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, y8.class, y8.a, arg4);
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
                                if (v138 == 89) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 216) {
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
        if (((int)(NativeSupport.raw(3130, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 3130, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(3131, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 3131, v110);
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
        if (((int)(NativeSupport.raw(3132, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 3132, v113);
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

    // native EA: 0x46ef42de92d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = y8.a(arg0);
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

    // native EA: 0x46ef42de9980  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (y8.class == 0) {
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
        if (y8.class == 0) {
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
        if (((int)(NativeSupport.raw(3133, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 3133, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(3134, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 3134, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(3135, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 3135, v79);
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
            super.<init>(v86, y8.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42deab30  (()V)
    // lift confidence: medium
    private static void _c9a7db27289a4ec936ccb9806fd7459e() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v52;
            long v53;
            long v57;
            long v59;
            long v61;
            long v68;
            long v73;
            long v83;
            long v85;
            long v89;
            long v91;
            long v96;
            long v97;
            long v101;
            long v107;
            long v109;
            long v116;
            long v121;
            long v129;
            long v131;
            long v137;
            long v139;
            long v141;
            long v148;
            long v153;
            long v156;
            long v164;
            long v166;
            long v170;
            long v172;
            long v174;
            long v181;
            long v186;
            long v194;
            long v196;
            long v200;
            long v210;
            long v211;
            long v212;

        v212 = Object.lookup();
        if (v212 != 0) {
            v212 = v212.lookupClass();
            v212 = odd.vg(v212);
            y8.a = v212;
            v13 = y8.a ^ 0x2AB1832234AD;
            v212 = (int)(((y8.a ^ 0x2AB1832234AD) >> 32) >>> 32);
            v212 = 50;
            v212 = new Object[(int)v212];
            if (v212 != 0) {
                y8.b = v212;
                v212 = 50;
                v212 = new String[(int)v212];
                if (v212 != 0) {
                    y8.e = v212;
                    y8.a();
                    if (((int)(NativeSupport.raw(3136, v210))) == 0) {
                        v107 = Object.lookup();
                        return;
                        v109 = new Class[3];
                        v109[0] = MethodHandles.Lookup.class;
                        v109[1] = String.class;
                        v109[2] = MethodType.class;
                        v116 = MethodType.methodType();
                        v211 = v107.findStatic();
                        return;
                        v121 = new Class[2];
                        v121[0] = Long.TYPE;
                        v121[1] = Long.TYPE;
                        v129 = MethodType.methodType();
                        v131 = new Object[3];
                        v131[0] = v107;
                        v131[1] = "Y";
                        v131[2] = v129;
                        v210 = InternalUtil.invokeMethodHandle();
                        v210 = InternalUtil.spreadOf();
                        v137 = NewGlobalRef(v210);
                        v210 = sub_46EF4360ED20(a1, 3136, v137);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(3137, v210))) == 0) {
                        v139 = Object.lookup();
                        return;
                        v141 = new Class[3];
                        v141[0] = MethodHandles.Lookup.class;
                        v141[1] = String.class;
                        v141[2] = MethodType.class;
                        v148 = MethodType.methodType();
                        return;
                        v139.findStatic();
                        return;
                        v153 = new Class[3];
                        v156 = env;
                        NativeSupport.raw(a1, v153, 0, Object.class);
                        v153[1] = Long.TYPE;
                        v153[2] = Long.TYPE;
                        v164 = MethodType.methodType();
                        v166 = new Object[3];
                        v166[0] = v139;
                        v166[1] = "\u00d8";
                        v166[2] = v164;
                        v210 = InternalUtil.invokeMethodHandle();
                        v210 = InternalUtil.spreadOf();
                        v170 = NewGlobalRef(v210);
                        v210 = sub_46EF4360ED20(a1, 3137, v170);
                    }
                    v35 = new Object[3];
                    v35[0] = v33;
                    v40 = Long.valueOf();
                    v35[1] = v40;
                    v41 = Long.valueOf();
                    v35[2] = v41;
                    v45 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(3138, v210))) == 0) {
                        v172 = Object.lookup();
                        return;
                        v174 = new Class[3];
                        v174[0] = MethodHandles.Lookup.class;
                        v174[1] = String.class;
                        v174[2] = MethodType.class;
                        v181 = MethodType.methodType();
                        return;
                        v211 = v172.findStatic();
                        return;
                        v186 = new Class[2];
                        v186[0] = Long.TYPE;
                        v186[1] = Long.TYPE;
                        v194 = MethodType.methodType();
                        v196 = new Object[3];
                        v196[0] = v172;
                        v196[1] = "\u00c1";
                        v196[2] = v194;
                        v210 = InternalUtil.invokeMethodHandle();
                        v210 = InternalUtil.spreadOf();
                        v200 = NewGlobalRef(v210);
                        v210 = sub_46EF4360ED20(a1, 3138, v200);
                    }
                    v47 = new Object[2];
                    v52 = Long.valueOf();
                    v47[0] = v52;
                    v53 = Long.valueOf();
                    v47[1] = v53;
                    v57 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(3139, v210))) == 0) {
                        v59 = Object.lookup();
                        return;
                        v61 = new Class[3];
                        v61[0] = MethodHandles.Lookup.class;
                        v61[1] = String.class;
                        v61[2] = MethodType.class;
                        v68 = MethodType.methodType();
                        return;
                        v211 = v59.findStatic();
                        return;
                        v73 = new Class[4];
                        v73[0] = Object.class;
                        v73[1] = Object.class;
                        v73[2] = Long.TYPE;
                        v73[3] = Long.TYPE;
                        v83 = MethodType.methodType();
                        v85 = new Object[3];
                        v85[0] = v59;
                        v85[1] = "\u00d8";
                        v85[2] = v83;
                        v210 = InternalUtil.invokeMethodHandle();
                        v210 = InternalUtil.spreadOf();
                        v89 = NewGlobalRef(v210);
                        v210 = sub_46EF4360ED20(a1, 3139, v89);
                    }
                    v91 = new Object[4];
                    v91[0] = v45;
                    v91[1] = v57;
                    v96 = Long.valueOf();
                    v91[2] = v96;
                    v97 = Long.valueOf();
                    v91[3] = v97;
                    v101 = InternalUtil.invokeSpread();
                    y8.N = v101;
                }
            }
        }
    }

}
