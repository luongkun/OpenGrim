package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/xO  (readable: AutoPotion)
// module: Auto Potion
public class xO extends xC {

    static int h; // I
    static int G; // I
    static long g; // J
    private bZ M; // La/bZ;
    private ri f; // La/ri;
    private ri s; // La/ri;
    private ri F; // La/ri;
    private bZ U; // La/bZ;
    private ri o; // La/ri;
    private ri J; // La/ri;
    private bZ z; // La/bZ;
    private ri X; // La/ri;
    private ri p; // La/ri;
    private bu S; // La/bu;
    private rR E; // La/rR;
    private rR j; // La/rR;
    private rR L; // La/rR;
    private bu Z; // La/bu;
    private rR N; // La/rR;
    private rR d; // La/rR;
    private bZ c; // La/bZ;
    private ri w; // La/ri;
    private ri a; // La/ri;
    private bN I; // La/bN;
    private bN D; // La/bN;
    private bZ O; // La/bZ;
    private ri k; // La/ri;
    private bN A; // La/bN;
    private ri V; // La/ri;
    private bN n; // La/bN;
    private bN q; // La/bN;
    private Map R; // Ljava/util/Map;
    private Map l; // Ljava/util/Map;
    private aZ v; // La/aZ;
    private static long b; // J
    private static String[] r; // [Ljava/lang/String;
    private static ConcurrentMap u; // Ljava/util/concurrent/ConcurrentMap;
    private static Map ab; // Ljava/util/Map;
    private static long[] cb; // [J
    private static ConcurrentMap db; // Ljava/util/concurrent/ConcurrentMap;
    private static Map fb; // Ljava/util/Map;
    private static long[] gb; // [J
    private static ConcurrentMap hb; // Ljava/util/concurrent/ConcurrentMap;
    private static Map ib; // Ljava/util/Map;
    private static Object[] kb; // [Ljava/lang/Object;
    private static String[] lb; // [Ljava/lang/String;

    public xO() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42a01840  (()V)
    // lift confidence: medium
    public void W() {
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v30;
            long v37;
            long v43;
            long v49;
            long v52;
            long v54;
            long v60;
            long v63;
            long v64;

        if (self == 0) {
            // goto LABEL_30;
        }
        super.W();
        if (((int)(NativeSupport.raw(5478, v63))) == 0) {
            v28 = Object.lookup();
            return;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            v64 = v28.findStatic();
            return;
            v43 = new Class[2];
            v49 = GetStaticObjectField(Long.class);
            v43[0] = v49;
            v43[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v28;
            v54[1] = "o";
            v54[2] = v52;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 5478, v60);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (v22 == 0) {
            // label LABEL_30:
            return;
        }
        v22.x(self);
        if (self.l != 0) {
            self.l.clear();
            return;
        }
        // goto LABEL_30;
    }

    // native EA: 0x46ef42a02450  ((La/Y5;)V)
    // lift confidence: low
    public void y(Y5 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetObjectField, ExceptionCheck, NewObjectArray
        return 0;
    }

    // native EA: 0x46ef42a16ff0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void c(Object[] arg0) {
            byte v7;
            byte v14;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v41;
            long v42;
            long v46;
            long v49;
            long v54;
            long v55;
            long v60;
            long v61;
            long v65;
            long v67;
            long v69;
            long v76;
            long v81;
            long v89;
            long v91;
            long v95;
            long v97;
            long v102;
            long v103;
            long v107;
            long v109;
            long v111;
            long v118;
            long v123;
            long v132;
            long v134;
            long v138;
            long v140;
            long v145;
            long v146;
            long v150;
            long v155;
            long v164;
            long v166;
            long v173;
            long v182;
            long v189;
            long v191;
            long v197;
            long v199;
            long v203;
            long v207;
            long v211;
            long v238;
            long v244;
            long v249;
            long v251;
            long v253;
            long v261;
            long v267;
            long v273;
            long v277;
            long v283;
            long v285;
            long v289;
            long v292;
            long v311;
            long v321;
            long v326;
            long v328;
            long v330;
            long v338;
            long v344;
            long v354;
            long v358;
            long v362;
            long v364;
            long v368;
            long v372;
            long v376;
            long v378;
            long v380;
            long v387;
            long v395;
            long v405;
            long v407;
            long v408;
            long v411;
            long v413;
            long v417;
            long v421;
            long v424;
            long v444;
            long v450;
            long v455;
            long v458;
            long v466;
            long v471;
            long v477;
            long v482;
            long v486;
            long v488;
            long v492;
            long v496;
            long v506;
            long v508;
            long v515;
            long v520;
            long v528;
            long v530;
            long v536;
            long v538;
            long v540;
            long v547;
            long v555;
            long v564;
            long v566;
            long v570;
            long v572;
            long v574;
            long v581;
            long v586;
            long v600;
            long v602;
            long v606;
            long v630;
            long v631;
            long v632;
            long v633;
            long v634;
            long v635;
            long v636;
            long v637;
            long v639;
            long v640;
            long v641;
            long v642;
            long v643;

        v634 = 0;
        if (arg0 == 0) {
            // goto LABEL_455;
        }
        if (arg0.length <= 0) {
            // goto LABEL_455;
        }
        v7 = arg0[0] instanceof Float;
        if (v7 == 0) {
            // label LABEL_455:
            return;
        }
        if (arg0[0] == 0) {
            return;
        }
        v633 = arg0[0].floatValue();
        v634 = 1;
        if ((((int)v634) >= arg0.length) || (((int)v634) < 0)) {
            // goto LABEL_573;
        }
        v633 = arg0[v634];
        v14 = v633 instanceof Long;
        if (v14 == 0) {
            // goto LABEL_573;
        }
        if (v633 == 0) {
            // goto LABEL_573;
        }
        v633 = v633.longValue();
        v21 = xO.b ^ v633;
        if (((int)(NativeSupport.raw(5493, v630))) == 0) {
            v506 = Object.lookup();
            return;
            v508 = new Class[3];
            v508[0] = MethodHandles.Lookup.class;
            v508[1] = String.class;
            v508[2] = MethodType.class;
            v515 = MethodType.methodType();
            v506.findStatic();
            return;
            v520 = new Class[2];
            v520[0] = Long.TYPE;
            v520[1] = Long.TYPE;
            v528 = MethodType.methodType();
            v530 = new Object[3];
            v530[0] = v506;
            v530[1] = "o";
            v530[2] = v528;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v536 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(env, 5493, v536);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v33 == 0) {
            // goto LABEL_573;
        }
        v632 = v33.y();
        if (((int)(NativeSupport.raw(5494, v630))) == 0) {
            v538 = Object.lookup();
            return;
            v540 = new Class[3];
            v540[0] = MethodHandles.Lookup.class;
            v540[1] = String.class;
            v540[2] = MethodType.class;
            v547 = MethodType.methodType();
            return;
            v538.findStatic();
            v555 = new Class[3];
            v555[0] = Object.class;
            v555[1] = Long.TYPE;
            v555[2] = Long.TYPE;
            v564 = MethodType.methodType();
            v566 = new Object[3];
            v566[0] = v538;
            v566[1] = "\u00e7";
            v566[2] = v564;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v570 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(env, 5494, v570);
        }
        v36 = new Object[3];
        v36[0] = v632;
        v41 = Long.valueOf();
        v36[1] = v41;
        v42 = Long.valueOf();
        v36[2] = v42;
        v46 = InternalUtil.invokeSpread();
        v632 = v46.floatValue();
        v633 = v633;
        if (((int)(NativeSupport.raw(5495, v630))) == 0) {
            v572 = Object.lookup();
            return;
            v574 = new Class[3];
            v574[0] = MethodHandles.Lookup.class;
            v574[1] = String.class;
            v574[2] = MethodType.class;
            v581 = MethodType.methodType();
            return;
            v572.findStatic();
            v586 = new Class[4];
            v586[0] = Float.TYPE;
            v586[1] = Float.TYPE;
            v586[2] = Long.TYPE;
            v586[3] = Long.TYPE;
            v600 = MethodType.methodType();
            v602 = new Object[3];
            v602[0] = v572;
            v602[1] = "o";
            v602[2] = v600;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v606 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(env, 5495, v606);
        }
        v49 = new Object[4];
        v54 = Float.valueOf();
        v49[0] = v54;
        v55 = Float.valueOf();
        v49[1] = v55;
        v60 = Long.valueOf();
        v49[2] = v60;
        v61 = Long.valueOf();
        v49[3] = v61;
        v65 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(5498, v630))) == 0) {
            v67 = Object.lookup();
            return;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v76 = MethodType.methodType();
            return;
            v640 = v67.findStatic();
            return;
            v81 = new Class[2];
            v81[0] = Long.TYPE;
            v81[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v67;
            v91[1] = "o";
            v91[2] = v89;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(env, 5498, v95);
        }
        v97 = new Object[2];
        v102 = Long.valueOf();
        v97[0] = v102;
        v103 = Long.valueOf();
        v97[1] = v103;
        v107 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(5499, v630))) == 0) {
            v109 = Object.lookup();
            return;
            v111 = new Class[3];
            v111[0] = MethodHandles.Lookup.class;
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v118 = MethodType.methodType();
            return;
            v640 = v109.findStatic();
            return;
            v123 = new Class[3];
            v123[0] = Object.class;
            v123[1] = Long.TYPE;
            v123[2] = Long.TYPE;
            v132 = MethodType.methodType();
            v134 = new Object[3];
            v134[0] = v109;
            v134[1] = "o";
            v134[2] = v132;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v138 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(env, 5499, v138);
        }
        v140 = new Object[3];
        v140[0] = self;
        v145 = Long.valueOf();
        v140[1] = v145;
        v146 = Long.valueOf();
        v140[2] = v146;
        v150 = InternalUtil.invokeSpread();
        v635 = 2;
        v155 = new CEb[2];
        if (v155 == 0) {
            return;
        }
        v637 = 0;
        v155[(int)v637] = CEb.y;
        v637 = 1;
        v155[(int)v637] = CEb.W;
        v634 = tY.A(&CEb.x);
        v635 = 4;
        if (v634 == 0) {
            // goto LABEL_573;
        }
        v634 = v634.f(v635);
        v635 = 8054;
        v636 = v21 ^ 0x37F4B7927FDC35F8;
        if (((int)(NativeSupport.raw(5503, v630))) == 0) {
            v164 = Object.lookup();
            return;
            v166 = new Class[3];
            v166[0] = MethodHandles.Lookup.class;
            v166[1] = String.class;
            v166[2] = MethodType.class;
            v173 = MethodType.methodType();
            return;
            v164.findStatic();
            v182 = new Class[2];
            v182[0] = Integer.TYPE;
            v182[1] = Long.TYPE;
            v189 = MethodType.methodType();
            v191 = new Object[3];
            v191[0] = v164;
            v191[1] = "q";
            v191[2] = v189;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v197 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(env, 5503, v197);
        }
        v199 = new Object[2];
        v203 = Integer.valueOf();
        v199[0] = v203;
        v207 = Long.valueOf();
        v199[1] = v207;
        v211 = InternalUtil.invokeSpread();
        v635 = v211.intValue();
        if (v634 == 0) {
            // goto LABEL_573;
        }
        v634 = v634.J(v635);
        if (DC.d == 0) {
            // goto LABEL_573;
        }
        v635 = DC.d.O(v65);
        if (v634 == 0) {
            // goto LABEL_573;
        }
        v634 = v634.u(v635);
        if (v634 == 0) {
            // goto LABEL_573;
        }
        v634 = v634.Y();
        if (v150 == 0) {
            // goto LABEL_573;
        }
        v633 = v150.A(v634);
        v635 = v21 ^ 0x385D745245E1;
        if (((int)(NativeSupport.raw(5504, v630))) == 0) {
            v640 = Object.lookup();
            new Class[0];
            v631 = MethodType.methodType();
            v238 = new Class[1];
            v238[0] = Long.TYPE;
            v244 = MethodType.methodType();
            v641 = MethodHandleNatives.linkMethodHandleConstant();
            v249 = new Class[0];
            v251 = MethodType.methodType();
            return;
            v253 = new Class[6];
            v253[0] = MethodHandles.Lookup.class;
            v253[1] = String.class;
            v253[2] = MethodType.class;
            v253[3] = MethodType.class;
            v253[4] = MethodHandle.class;
            v253[5] = MethodType.class;
            v261 = MethodType.methodType();
            return;
            v640.findStatic();
            return;
            v267 = new Class[2];
            v267[0] = xO.class;
            v267[1] = Long.TYPE;
            v273 = MethodType.methodType();
            v277 = new Object[6];
            v277[0] = v640;
            v277[1] = "getAsBoolean";
            v277[2] = v273;
            v277[3] = v631;
            v277[4] = v641;
            v277[5] = v251;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v283 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(env, 5504, v283);
        }
        v285 = new Object[2];
        v285[0] = self;
        v289 = Long.valueOf();
        v285[1] = v289;
        v292 = InternalUtil.invokeSpread();
        if (v633 == 0) {
            // goto LABEL_573;
        }
        v633 = v633.V(v292);
        v634 = v633;
        v635 = v21 ^ 0x123F0D5DCD0A;
        if (((int)(NativeSupport.raw(5508, v630))) == 0) {
            v641 = Object.lookup();
            new Class[0];
            v640 = MethodType.methodType();
            v311 = new Class[2];
            v311[0] = Float.TYPE;
            v311[1] = Long.TYPE;
            v321 = MethodType.methodType();
            v643 = MethodHandleNatives.linkMethodHandleConstant();
            v326 = new Class[0];
            v328 = MethodType.methodType();
            return;
            v330 = new Class[6];
            v330[0] = MethodHandles.Lookup.class;
            v330[1] = String.class;
            v330[2] = MethodType.class;
            v330[3] = MethodType.class;
            v330[4] = MethodHandle.class;
            v330[5] = MethodType.class;
            v338 = MethodType.methodType();
            return;
            v641.findStatic();
            return;
            v344 = new Class[2];
            v344[0] = Float.TYPE;
            v344[1] = Long.TYPE;
            v354 = MethodType.methodType();
            v358 = new Object[6];
            v358[0] = v641;
            v358[1] = "getAsBoolean";
            v358[2] = v354;
            v358[3] = v640;
            v358[4] = v643;
            v358[5] = v328;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v362 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(env, 5508, v362);
        }
        v364 = new Object[2];
        v368 = Float.valueOf();
        v364[0] = v368;
        v372 = Long.valueOf();
        v364[1] = v372;
        v376 = InternalUtil.invokeSpread();
        v635 = 27212;
        v636 = v21 ^ 0x4D6041630893FB99;
        if (((int)(NativeSupport.raw(5510, v630))) == 0) {
            v378 = Object.lookup();
            return;
            v380 = new Class[3];
            v380[0] = MethodHandles.Lookup.class;
            v380[1] = String.class;
            v380[2] = MethodType.class;
            v387 = MethodType.methodType();
            return;
            v378.findStatic();
            v395 = new Class[2];
            v395[0] = Integer.TYPE;
            v395[1] = Long.TYPE;
            v405 = MethodType.methodType();
            v407 = new Object[3];
            v407[0] = v378;
            v408 = &aBxes[2];
            v407[1] = v408;
            v407[2] = v405;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v411 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(env, 5510, v411);
        }
        v413 = new Object[2];
        v417 = Integer.valueOf();
        v413[0] = v417;
        v421 = Long.valueOf();
        v413[1] = v421;
        v424 = InternalUtil.invokeSpread();
        v635 = v424.longValue();
        if (v633 == 0) {
            // goto LABEL_573;
        }
        v633 = v633.W(v376);
        v635 = v21 ^ 0x7A16A34E8F52;
        if (((int)(NativeSupport.raw(5512, v630))) == 0) {
            v639 = Object.lookup();
            new Class[0];
            v642 = MethodType.methodType();
            v444 = new Class[1];
            v444[0] = Long.TYPE;
            v450 = MethodType.methodType();
            v640 = MethodHandleNatives.linkMethodHandleConstant();
            v455 = new Class[0];
            v641 = MethodType.methodType();
            return;
            v458 = new Class[6];
            v458[0] = MethodHandles.Lookup.class;
            v458[1] = String.class;
            v458[2] = MethodType.class;
            v458[3] = MethodType.class;
            v458[4] = MethodHandle.class;
            v458[5] = MethodType.class;
            v466 = MethodType.methodType();
            return;
            v639.findStatic();
            return;
            v471 = new Class[2];
            v471[0] = xO.class;
            v471[1] = Long.TYPE;
            v477 = MethodType.methodType();
            v482 = new Object[6];
            v482[0] = v639;
            v482[1] = "getAsBoolean";
            v482[2] = v477;
            v482[3] = v642;
            v482[4] = v640;
            v482[5] = v641;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v486 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(env, 5512, v486);
        }
        v488 = new Object[2];
        v488[0] = self;
        v492 = Long.valueOf();
        v488[1] = v492;
        v496 = InternalUtil.invokeSpread();
        if (v633 == 0) {
            // goto LABEL_573;
        }
        v633 = v633.F(v496);
        if (v633 == 0) {
            // label LABEL_573:
            return;
        }
        v633 = v633.n();
        if (v107 != 0) {
            v632 = v107.b(v633);
            return;
        }
        // goto LABEL_573;
    }

    // native EA: 0x46ef42a1e820  ((J)Z)
    // lift confidence: low
    private boolean c(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v29;
            long v31;
            long v32;
            long v38;
            long v39;
            long v43;
            long v46;
            long v52;
            long v53;
            long v57;
            long v66;
            long v67;
            long v70;
            long v72;
            long v79;
            long v87;
            long v93;
            long v96;
            long v98;
            long v104;
            long v106;
            long v108;
            long v114;
            long v116;
            long v120;
            long v121;
            long v124;
            long v126;
            long v129;
            long v132;
            long v138;
            long v141;
            long v143;
            long v149;
            long v157;
            long v158;
            long v163;
            long v166;
            long v168;
            long v174;
            long v177;
            long v180;
            long v181;
            long v187;
            long v188;
            long v192;
            long v194;
            long v195;
            long v197;
            long v204;
            long v206;
            long v212;
            long v213;
            long v218;
            long v220;
            long v223;
            long v224;
            long v226;
            long v228;
            long v233;
            long v234;
            long v238;
            long v239;
            long v243;
            long v245;
            long v252;
            long v257;
            long v266;
            long v268;
            long v274;
            long v276;
            long v278;
            long v284;
            long v291;
            long v292;
            long v298;
            long v299;
            long v301;
            long v306;
            Object[] v307 = new Object[5];
            long v308;
            long v309;
            long v310;
            long v311;
            long v313;
            long v315;

        v9 = xO.b ^ arg0;
        if (((int)(NativeSupport.raw(5515, v309))) == 0) {
            v70 = Object.lookup();
            return false;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            v70.findStatic();
            v87 = new Class[2];
            v93 = GetStaticObjectField(Long.class);
            v87[0] = v93;
            v87[1] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v70;
            v98[1] = "o";
            v98[2] = v96;
            v309 = InternalUtil.invokeMethodHandle();
            v309 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v309);
            v309 = sub_46EF4360ED20(a1, 5515, v104);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v306 = v21.intValue();
        return false;
        v27 = Long.valueOf(v9 ^ 0x22CB4A84BD12);
        // [invalid target] v9 ^ 0x22CB4A84BD12[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_214;
        }
        v29 = self.N(v9 ^ 0x22CB4A84BD12);
        // [invalid target] if ((self.N(v9 ^ 0x22CB4A84BD12)) == 0) {
            return false;
        }
        v315 = v306;
        if (((int)(NativeSupport.raw(5517, v309))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_103;
            }
            if (lookup == 0) {
                // goto LABEL_103;
            }
            v311 = Object.lookup();
            // goto LABEL_103;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_155;
            }
            v108 = NativeSupport.raw(a1, 3, Class.class, 0);
            v31 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            v31 = env;
            if (String.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v108, 1, String.class);
            v31 = env;
            if (MethodType.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v108, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_103;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            // goto LABEL_103;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_103;
            }
            v116 = env;
            if (self.findStatic == 0) {
                // goto LABEL_245;
            }
            v298 = NativeSupport.raw(a1, "d");
            v313 = v311.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (Object.class == 0) {
                // goto LABEL_103;
            }
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_155;
            }
            v120 = NativeSupport.raw(a1, 3, Class.class, 0, v298, v114);
            v121 = env;
            NativeSupport.raw(a1, v120, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            v124 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_249;
            }
            v126 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v120[1] = v126;
            v120[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_103;
            }
            v129 = MethodType.methodType();
            v31 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            v132 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
            v132[0] = v311;
            v132[1] = "\u00e7";
            v132[2] = v129;
            if (InternalUtil.class == 0) {
                // goto LABEL_103;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_103;
            }
            v309 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_103;
            }
            v309 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            v138 = NewGlobalRef(v309);
            v309 = sub_46EF4360ED20(a1, 5517, v138);
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_155;
        }
        v32 = NativeSupport.raw(a1, 3, Object.class, 0);
        v32[0] = self.N(v9 ^ 0x22CB4A84BD12);
        if (Long.class == 0) {
            // goto LABEL_103;
        }
        if (Long.class == 0) {
            // goto LABEL_103;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_103;
        }
        v38 = Long.valueOf();
        v32[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        v39 = Long.valueOf();
        v32[2] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_103;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_103;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_103;
        }
        v43 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (CN2.class == 0) {
            // goto LABEL_103;
        }
        if ((v43 instanceof CN2) != 0) {
            if (((int)(NativeSupport.raw(5520, v309))) != 0) {
                // goto LABEL_43;
            }
            // label LABEL_103:
            v106 = NativeSupport.exceptionOccurred();
            // goto LABEL_157;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_155;
            }
            v143 = NativeSupport.raw(a1, 3, Class.class, 0);
            v31 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
            v31 = env;
            if (String.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v143, 1, String.class);
            v31 = env;
            if (MethodType.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v143, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_103;
            }
            v149 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (xO.class == 0) {
                // goto LABEL_103;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_103;
            }
            v116 = env;
            v299 = NativeSupport.raw(a1, "d");
            v310 = v141.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (Object.class == 0) {
                // goto LABEL_103;
            }
            v31 = env;
            v157 = NativeSupport.raw(a1, 3, Class.class, 0, v299, v149);
            v158 = env;
            NativeSupport.raw(a1, v157, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            v124 = env;
            v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v157[1] = v163;
            v157[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_103;
            }
            v166 = MethodType.methodType();
            v31 = env;
            v168 = NativeSupport.raw(a1, 3, Object.class, 0, v157);
            v168[0] = v141;
            v168[1] = "\u00e7";
            v168[2] = v166;
            v309 = InternalUtil.invokeMethodHandle();
            v309 = InternalUtil.spreadOf();
            v174 = NewGlobalRef(v309);
            v309 = sub_46EF4360ED20(a1, 5520, v174);
            // label LABEL_43:
            v31 = env;
            v46 = NativeSupport.raw(a1, 3, Object.class, 0, v32);
            v46[0] = v29;
            v52 = Long.valueOf();
            v46[1] = v52;
            v53 = Long.valueOf();
            v46[2] = v53;
            v57 = InternalUtil.invokeSpread();
            if ((v57 instanceof CFZ) == 0) {
                // label LABEL_266:
                v291 = env;
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // goto LABEL_268;
                v292 = NativeSupport.raw(a1);
                // label LABEL_269:
                v177 = env;
                if ((NativeSupport.raw(a1, v292, Pl.class)) == 0) {
                    if ((v292 instanceof Pl) == 0) {
                        // goto LABEL_275;
                    }
                    // goto LABEL_201;
                }
                // label LABEL_159:
                if (((int)(NativeSupport.raw(5526, v309))) != 0) {
                    // goto LABEL_160;
                }
                if (Object.class == 0) {
                    // goto LABEL_178;
                }
                if (lookup == 0) {
                    // goto LABEL_178;
                }
                v194 = Object.lookup();
                // goto LABEL_178;
                v180 = env;
                if (Class.class == 0) {
                    // goto LABEL_198;
                }
                v197 = NativeSupport.raw(a1, 3, Class.class, 0);
                v180 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_198;
                }
                NativeSupport.raw(a1, v197, 0, MethodHandles.Lookup.class);
                v180 = env;
                if (String.class == 0) {
                    // goto LABEL_198;
                }
                NativeSupport.raw(a1, v197, 1, String.class);
                v180 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_198;
                }
                NativeSupport.raw(a1, v197, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_178;
                }
                v204 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_178;
                }
                // goto LABEL_178;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_178;
                }
                v206 = env;
                if (self.findStatic == 0) {
                    v195 = NativeSupport.raw(a1);
                    // goto LABEL_199;
                }
                v301 = NativeSupport.raw(a1, "d");
                v194.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_178;
                }
                v212 = env;
                v213 = NativeSupport.raw(a1, 3, Class.class, 0, v301, v204);
                v212 = env;
                NativeSupport.raw(a1, v213, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_197;
                }
                v218 = env;
                if (Long.TYPE == 0) {
                    v224 = NativeSupport.raw(a1);
                    // goto LABEL_261;
                }
                v220 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v213[1] = v220;
                v213[2] = Long.TYPE;
                // label LABEL_197:
                // label LABEL_261:
                if ((v224 instanceof Pl) == 0) {
                    v239 = env;
                    // goto LABEL_276;
                }
                // goto LABEL_202;
                v212 = env;
                v278 = NativeSupport.raw(a1, 3, Object.class, 0, v213);
                v278[0] = v194;
                v278[1] = "o";
                v278[2] = v223;
                v309 = InternalUtil.invokeMethodHandle();
                v309 = InternalUtil.spreadOf();
                v284 = NewGlobalRef(v309);
                v309 = sub_46EF4360ED20(a1, 5526, v284);
                // label LABEL_160:
                v180 = env;
                v181 = NativeSupport.raw(a1, 3, Object.class, 0);
                v181[0] = v224;
                if (Long.class == 0) {
                    // goto LABEL_178;
                }
                if (Long.class == 0) {
                    // goto LABEL_178;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_178;
                }
                v187 = Long.valueOf();
                v181[1] = v187;
                if (NativeSupport.hasException()) {
                    // goto LABEL_178;
                }
                v188 = Long.valueOf();
                v181[2] = v188;
                if (NativeSupport.hasException()) {
                    // goto LABEL_178;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_178;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_178;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_178;
                }
                v192 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_178;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_178;
                }
                if (v192 != 0) {
                    Throw();
                    // label LABEL_178:
                    v195 = NativeSupport.exceptionOccurred();
                    // goto LABEL_199;
                }
                v276 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_178;
                v195 = NativeSupport.raw(a1);
                // label LABEL_199:
                v226 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v195, Pl.class)) != 0) {
                        // goto LABEL_201;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_275;
                // label LABEL_198:
                v195 = NativeSupport.raw(a1);
                // goto LABEL_199;
                // goto LABEL_197;
                v224 = NativeSupport.raw(a1);
                // goto LABEL_261;
                NativeSupport.exceptionOccurred();
                // label LABEL_274:
                // goto LABEL_275;
                // goto LABEL_273;
            }
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            v308 = 2;
            if (v57 == 0) {
                // label LABEL_265:
                // goto LABEL_266;
            }
            *((v57) + 1)[0] = /*value unresolved*/ null;
            if (v9 != 0) {
                v9[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (Long.class == 0) {
                    // goto LABEL_268;
                }
                if (Long.class == 0) {
                    // goto LABEL_268;
                }
                v66 = env;
                if (Long.valueOf == 0) {
                    v292 = NativeSupport.raw(a1);
                    // goto LABEL_269;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                v67 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                0x8D69245B7E409706[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (xO.class == 0) {
                    // goto LABEL_268;
                }
                if (self.f == 0) {
                    // goto LABEL_268;
                }
                if (v192 != 0) {
                    v306 = v192.f(0x8D69245B7E409706);
                    return false;
                    // goto LABEL_268;
                }
            }
            // goto LABEL_265;
            // label LABEL_268:
            v292 = NativeSupport.exceptionOccurred();
            // goto LABEL_269;
            // goto LABEL_103;
            // goto LABEL_155;
            // goto LABEL_103;
            // label LABEL_156:
            v106 = NativeSupport.raw(a1);
            // goto LABEL_157;
            // goto LABEL_249;
            // label LABEL_155:
            // goto LABEL_156;
            // label LABEL_245:
            v106 = NativeSupport.raw(a1);
            // goto LABEL_157;
        }
        v124 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_103;
        // label LABEL_249:
        v106 = NativeSupport.raw(a1);
        // label LABEL_157:
        v177 = env;
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            if ((v106 instanceof Pl) != 0) {
                // label LABEL_201:
                // label LABEL_202:
                if (((int)(NativeSupport.raw(5529, v309))) == 0) {
                    v243 = Object.lookup();
                    return false;
                    v245 = new Class[3];
                    v245[0] = MethodHandles.Lookup.class;
                    v245[1] = String.class;
                    v245[2] = MethodType.class;
                    v252 = MethodType.methodType();
                    return false;
                    v243.findStatic();
                    return false;
                    v257 = new Class[3];
                    v257[0] = Object.class;
                    v257[1] = Long.TYPE;
                    v257[2] = Long.TYPE;
                    v266 = MethodType.methodType();
                    v268 = new Object[3];
                    v268[0] = v243;
                    v268[1] = "o";
                    v268[2] = v266;
                    v309 = InternalUtil.invokeMethodHandle();
                    v309 = InternalUtil.spreadOf();
                    v274 = NewGlobalRef(v309);
                    v309 = sub_46EF4360ED20(a1, 5529, v274);
                }
                v228 = new Object[3];
                v228[0] = v106;
                v233 = Long.valueOf();
                v228[1] = v233;
                v234 = Long.valueOf();
                v228[2] = v234;
                v238 = InternalUtil.invokeSpread();
                if (v238 != 0) {
                    v239 = env;
                    // label LABEL_276:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_214:
                return false;
            }
            // label LABEL_275:
            v239 = env;
            // goto LABEL_276;
        }
        // goto LABEL_159;
        // label LABEL_273:
        NativeSupport.raw(a1);
        // goto LABEL_274;
    }

    // native EA: 0x46ef42a21e70  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean M(Object[] arg0) {
            byte v11;
            long v21;
            long v26;
            long v27;
            long v30;
            long v33;
            long v38;
            long v53;
            long v55;
            long v60;
            long v64;
            long v67;
            long v72;
            long v73;
            long v77;
            long v80;
            long v85;
            long v86;
            long v92;
            long v97;
            long v98;
            long v101;
            long v105;
            long v111;
            long v122;
            long v131;
            long v133;
            long v137;
            long v139;
            long v143;
            long v148;
            long v149;
            long v153;
            long v155;
            long v156;
            long v158;
            long v162;
            long v163;
            long v169;
            long v173;
            long v179;
            long v181;
            long v187;
            long v190;
            long v192;
            long v198;
            long v200;
            long v202;
            long v208;
            long v209;
            long v213;
            long v215;
            long v216;
            long v218;
            long v220;
            long v223;
            long v228;
            long v235;
            long v241;
            long v244;
            long v246;
            long v250;
            long v253;
            long v256;
            long v261;
            long v264;
            long v267;
            long v275;
            long v277;
            long v281;
            long v284;
            long v290;
            long v297;
            long v300;
            long v309;
            long v311;
            long v315;
            long v316;
            long v319;
            long v321;
            long v323;
            long v325;
            long v332;
            long v336;
            long v345;
            long v347;
            long v353;
            int v356;
            long v358;
            long v361;
            long v363;
            long v364;
            long v367;
            long v370;
            long v372;
            long v378;
            long v380;
            long v386;
            long v389;
            long v391;
            long v397;
            long v399;
            long v401;
            long v407;
            long v408;
            long v410;
            long v412;
            byte v414;
            long v415;
            long v416;
            long v420;
            long v422;
            long v423;
            long v426;
            long v430;
            long v432;
            long v437;
            long v438;
            long v443;
            long v445;
            long v448;
            long v450;
            long v456;
            long v457;
            long v459;
            long v461;
            long v466;
            long v467;
            long v471;
            long v473;
            long v475;
            long v477;
            long v478;
            long v484;
            long v486;
            long v490;
            long v494;
            long v496;
            long v499;
            long v501;
            long v507;
            long v509;
            long v510;
            long v516;
            long v517;
            long v522;
            long v525;
            long v527;
            long v533;
            long v539;
            long v545;
            long v548;
            long v550;
            long v556;
            long v559;
            long v565;
            long v566;
            long v572;
            long v574;
            long v580;
            long v589;
            long v595;
            long v598;
            long v600;
            long v606;
            long v609;
            long v615;
            long v616;
            long v620;
            long v623;
            long v625;
            long v631;
            long v636;
            long v641;
            long v644;
            long v646;
            long v652;
            long v654;
            long v660;
            long v661;
            long v667;
            long v669;
            long v675;
            long v680;
            long v686;
            long v689;
            long v691;
            long v697;
            long v700;
            long v706;
            long v707;
            long v712;
            long v713;
            long v715;
            long v718;
            long v720;
            long v723;
            long v726;
            long v734;
            long v740;
            long v743;
            long v745;
            long v751;
            long v754;
            long v760;
            long v761;
            long v765;
            long v768;
            long v771;
            long v773;
            long v774;
            long v777;
            long v781;
            long v783;
            long v788;
            long v789;
            long v794;
            long v796;
            long v799;
            long v801;
            long v807;
            long v809;
            long v811;
            long v818;
            long v822;
            long v831;
            long v833;
            long v840;
            long v845;
            long v846;
            long v850;
            long v853;
            long v855;
            long v858;
            byte v860;
            long v861;
            long v863;
            long v868;
            long v869;
            long v873;
            long v875;
            long v877;
            long v888;
            long v890;
            long v893;
            long v895;
            long v898;
            long v900;
            long v913;
            long v914;
            long v915;
            long v916;
            long v917;
            long v919;

        if (arg0 == 0) {
            // goto LABEL_753;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_754;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_29:
            // goto LABEL_754;
        }
        if (arg0[1] == 0) {
            // goto LABEL_753;
        }
        arg0[1].intValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_30;
        }
        if (arg0[2] == 0) {
            // label LABEL_753:
            // label LABEL_754:
            return false;
        }
        arg0[2].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // label LABEL_30:
            // goto LABEL_29;
        }
        if (arg0[0] == 0) {
            // goto LABEL_753;
        }
        arg0[0].intValue();
        if (((int)(NativeSupport.raw(5530, v913))) == 0) {
            v916 = Object.lookup();
            return false;
            v30 = new Class[3];
            v33 = env;
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v38 = MethodType.methodType();
            v916.findStatic();
            v915 = new Class[2];
            v915[0] = Long.TYPE;
            v915[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v916;
            v55[1] = "o";
            v55[2] = v53;
            v913 = InternalUtil.invokeMethodHandle();
            v913 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v913);
            v913 = sub_46EF4360ED20(a1, 5530, v60);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v64 = InternalUtil.invokeSpread();
        v917 = v64.intValue();
        if (((int)(NativeSupport.raw(5531, v913))) == 0) {
            v218 = Object.lookup();
            return false;
            v220 = new Class[3];
            v223 = env;
            NativeSupport.raw(a1, v220, 0, MethodHandles.Lookup.class);
            v220[1] = String.class;
            v220[2] = MethodType.class;
            v228 = MethodType.methodType();
            v914 = v218.findStatic();
            v235 = new Class[2];
            v241 = GetStaticObjectField(Long.class);
            v235[0] = v241;
            v235[1] = Long.TYPE;
            v244 = MethodType.methodType();
            v246 = new Object[3];
            v246[0] = v218;
            v246[1] = "V";
            v246[2] = v244;
            v913 = InternalUtil.invokeMethodHandle();
            v913 = InternalUtil.spreadOf();
            v250 = NewGlobalRef(v913);
            v913 = sub_46EF4360ED20(a1, 5531, v250);
        }
        v67 = new Object[2];
        v72 = Long.valueOf();
        v67[0] = v72;
        v73 = Long.valueOf();
        v67[1] = v73;
        v77 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(5534, v913))) == 0) {
            v916 = Object.lookup();
            v253 = new Class[3];
            v256 = env;
            NativeSupport.raw(a1, v253, 0, MethodHandles.Lookup.class);
            v253[1] = String.class;
            v253[2] = MethodType.class;
            v261 = MethodType.methodType();
            v915 = v916.findStatic();
            v264 = new Class[3];
            v267 = env;
            NativeSupport.raw(a1, v264, 0, Object.class);
            v264[1] = Long.TYPE;
            v264[2] = Long.TYPE;
            v275 = MethodType.methodType();
            v277 = new Object[3];
            v277[0] = v916;
            v277[1] = "\u00e7";
            v277[2] = v275;
            v913 = InternalUtil.invokeMethodHandle();
            v913 = InternalUtil.spreadOf();
            v281 = NewGlobalRef(v913);
            v913 = sub_46EF4360ED20(a1, 5534, v281);
        }
        v80 = new Object[3];
        v80[0] = v77;
        v85 = Long.valueOf();
        v80[1] = v85;
        v86 = Long.valueOf();
        v80[2] = v86;
        v916 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(5535, v913))) == 0) {
            v914 = Object.lookup();
            v284 = new Class[3];
            v284[0] = MethodHandles.Lookup.class;
            v284[1] = String.class;
            v284[2] = MethodType.class;
            v290 = MethodType.methodType();
            v915 = v914.findStatic();
            v297 = new Class[3];
            v300 = env;
            NativeSupport.raw(a1, v297, 0, Object.class);
            v297[1] = Long.TYPE;
            v297[2] = Long.TYPE;
            v309 = MethodType.methodType();
            v311 = new Object[3];
            v311[0] = v914;
            v311[1] = "o";
            v311[2] = v309;
            v913 = InternalUtil.invokeMethodHandle();
            v913 = InternalUtil.spreadOf();
            v315 = NewGlobalRef(v913);
            v913 = sub_46EF4360ED20(a1, 5535, v315);
        }
        v92 = new Object[3];
        v92[0] = v916;
        v97 = Long.valueOf();
        v92[1] = v97;
        v98 = Long.valueOf();
        v92[2] = v98;
        v101 = InternalUtil.invokeSpread();
        v101.floatValue();
        if (((int)(NativeSupport.raw(5537, v913))) == 0) {
            v914 = Object.lookup();
            return false;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v111 = MethodType.methodType();
            v914 = v914.findStatic();
            v122 = new Class[3];
            v122[0] = Float.TYPE;
            v122[1] = Long.TYPE;
            v122[2] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v914;
            v133[1] = "o";
            v133[2] = v131;
            v913 = InternalUtil.invokeMethodHandle();
            v913 = InternalUtil.spreadOf();
            v137 = NewGlobalRef(v913);
            v913 = sub_46EF4360ED20(a1, 5537, v137);
        }
        v139 = new Object[3];
        v143 = Float.valueOf();
        v139[0] = v143;
        v148 = Long.valueOf();
        v139[1] = v148;
        v149 = Long.valueOf();
        v139[2] = v149;
        v153 = InternalUtil.invokeSpread();
        v155.m128_f32[0] = v153.floatValue();
        if (self == 0) {
            v158 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_269:
                v316 = NativeSupport.raw(a1);
                // label LABEL_278:
                v321 = env;
                if (Pl.class == 0) {
                    // goto LABEL_801;
                }
                if ((NativeSupport.raw(a1, v316, Pl.class)) != 0) {
                    // goto LABEL_280;
                }
                // goto LABEL_766;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
        }
        if (xO.class == 0) {
            // label LABEL_277:
            v316 = NativeSupport.exceptionOccurred();
            // goto LABEL_278;
        }
        v158 = env;
        if (self.A == 0) {
            // goto LABEL_269;
        }
        v916 = NativeSupport.raw(a1, self, self.A);
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        if (((int)(NativeSupport.raw(5538, v913))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_187;
            }
            if (lookup == 0) {
                // goto LABEL_187;
            }
            v914 = Object.lookup();
            // goto LABEL_187;
            v162 = env;
            v163 = NativeSupport.raw(a1, 3, Class.class, 0);
            v162 = env;
            NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
            v162 = env;
            NativeSupport.raw(a1, v163, 1, String.class);
            v162 = env;
            NativeSupport.raw(a1, v163, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_187;
            }
            v169 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (xO.class == 0) {
                // goto LABEL_187;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_187;
            }
            v173 = env;
            if (self.findStatic == 0) {
                v216 = NativeSupport.raw(a1);
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, "d");
            v914 = v914.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (Float.class == 0) {
                // goto LABEL_187;
            }
            v179 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_271;
            }
            v919 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v162 = env;
            v181 = NativeSupport.raw(a1, 3, Class.class, 0);
            v162 = env;
            NativeSupport.raw(a1, v181, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_187;
            }
            v179 = env;
            v187 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v181[1] = v187;
            v181[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_187;
            }
            v190 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v162 = env;
            v192 = NativeSupport.raw(a1, 3, Object.class, 0, v181, v169);
            v192[0] = v914;
            v192[1] = "\u00e7";
            v192[2] = v190;
            if (InternalUtil.class == 0) {
                // goto LABEL_187;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_187;
            }
            v913 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_187;
            }
            v913 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v198 = NewGlobalRef(v913);
            v913 = sub_46EF4360ED20(a1, 5538, v198);
            // goto LABEL_174;
            // goto LABEL_272;
            // label LABEL_271:
            v216 = NativeSupport.raw(a1);
            // goto LABEL_273;
            // label LABEL_272:
            v216 = NativeSupport.raw(a1);
            // label LABEL_273:
            v319 = env;
            if ((NativeSupport.raw(a1, v216, Pl.class)) == 0) {
                // goto LABEL_760;
            }
            // label LABEL_280:
            if (((int)(NativeSupport.raw(5541, v913))) == 0) {
                v323 = Object.lookup();
                return false;
                v325 = new Class[3];
                v325[0] = MethodHandles.Lookup.class;
                v325[1] = String.class;
                v325[2] = MethodType.class;
                v332 = MethodType.methodType();
                return false;
                v916 = v323.findStatic();
                return false;
                v336 = new Class[3];
                v336[0] = Object.class;
                v336[1] = Long.TYPE;
                v336[2] = Long.TYPE;
                v345 = MethodType.methodType();
                v347 = new Object[3];
                v347[0] = v323;
                v347[1] = "o";
                v347[2] = v345;
                v913 = InternalUtil.invokeMethodHandle();
                v913 = InternalUtil.spreadOf();
                v353 = NewGlobalRef(v913);
                // label LABEL_742:
                v913 = sub_46EF4360ED20(a1, 5541, v353);
                // goto LABEL_743;
            }
            // goto LABEL_743;
            // goto LABEL_405;
        }
        // label LABEL_174:
        v200 = env;
        if (Object.class == 0) {
            v316 = NativeSupport.raw(a1);
            // goto LABEL_278;
        }
        v202 = NativeSupport.raw(a1, 3, Object.class, 0);
        v202[0] = v916;
        if (Long.class == 0) {
            // goto LABEL_277;
        }
        if (Long.class == 0) {
            // goto LABEL_277;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_277;
        }
        v208 = Long.valueOf();
        v202[1] = v208;
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        v209 = Long.valueOf();
        v202[2] = v209;
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_277;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_277;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_277;
        }
        v213 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_187:
            v216 = NativeSupport.exceptionOccurred();
            // goto LABEL_273;
        }
        if (Float.class == 0) {
            // goto LABEL_277;
        }
        if (self.floatValue == 0) {
            // goto LABEL_277;
        }
        v215.m128_i32[0] = v213.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        if (v156.m128_f32[0] <= v215.m128_f32[0]) {
            if (v215.m128_f32[0] <= v156.m128_f32[0]) {
                v356 = (_mm_cvtsi128_si32((long)(_mm_cmpeq_ss(v155, v215)))) & 1;
            }
        }
        v916 = v356;
        if (self == 0) {
            v358 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_362;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
        }
        if (xO.class == 0) {
            // goto LABEL_370;
        }
        v358 = env;
        if (self.V == 0) {
            // label LABEL_362:
            v416 = NativeSupport.raw(a1);
            // goto LABEL_371;
        }
        v914 = NativeSupport.raw(a1, self, self.V);
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (((int)(NativeSupport.raw(5542, v913))) != 0) {
            // goto LABEL_348;
        }
        if (Object.class == 0) {
            // goto LABEL_361;
        }
        if (lookup == 0) {
            // goto LABEL_361;
        }
        v361 = Object.lookup();
        // goto LABEL_361;
        v363 = env;
        if (Class.class == 0) {
            // goto LABEL_365;
        }
        v364 = NativeSupport.raw(a1, 3, Class.class, 0);
        v363 = env;
        // label LABEL_365:
        v415 = NativeSupport.raw(a1);
        // goto LABEL_366;
        NativeSupport.raw(a1, v364, 2, v367);
        if (methodType == 0) {
            // goto LABEL_361;
        }
        v370 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        // goto LABEL_361;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_361;
        }
        v372 = env;
        if (self.findStatic == 0) {
            v415 = NativeSupport.raw(a1);
            // goto LABEL_366;
        }
        NativeSupport.raw(a1, "d");
        v915 = v361.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (Boolean.class == 0) {
            // goto LABEL_361;
        }
        v378 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_364:
            v415 = NativeSupport.raw(a1);
            // goto LABEL_366;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v363 = env;
        if (Class.class == 0) {
            // goto LABEL_365;
        }
        v380 = NativeSupport.raw(a1, 3, Class.class, 0);
        v363 = env;
        if (Object.class == 0) {
            // goto LABEL_365;
        }
        NativeSupport.raw(a1, v380, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_361:
            v415 = NativeSupport.exceptionOccurred();
            // label LABEL_366:
            v319 = env;
            if ((NativeSupport.raw(a1, v415, Pl.class)) == 0) {
                // goto LABEL_760;
            }
            // goto LABEL_373;
        }
        v378 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_364;
        }
        v386 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v380[1] = v386;
        v380[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_361;
        }
        v389 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        v363 = env;
        if (Object.class == 0) {
            // goto LABEL_365;
        }
        v391 = NativeSupport.raw(a1, 3, Object.class, 0, v380, v370);
        v391[0] = v361;
        v391[1] = "\u00e7";
        v391[2] = v389;
        if (InternalUtil.class == 0) {
            // goto LABEL_361;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_361;
        }
        v913 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_361;
        }
        v913 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        v397 = NewGlobalRef(v913);
        v913 = sub_46EF4360ED20(a1, 5542, v397);
        // label LABEL_348:
        v399 = env;
        if (Object.class == 0) {
            v416 = NativeSupport.raw(a1);
            // goto LABEL_371;
        }
        v401 = NativeSupport.raw(a1, 3, Object.class, 0);
        v401[0] = v914;
        if (Long.class == 0) {
            // goto LABEL_370;
        }
        if (Long.class == 0) {
            // goto LABEL_370;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_370;
        }
        v407 = Long.valueOf();
        v401[1] = v407;
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        v408 = Long.valueOf();
        v401[2] = v408;
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        // label LABEL_370:
        v416 = NativeSupport.exceptionOccurred();
        // label LABEL_371:
        v321 = env;
        if (Pl.class == 0) {
            // goto LABEL_801;
        }
        if ((NativeSupport.raw(a1, v416, Pl.class)) != 0) {
            // label LABEL_373:
            if (((int)(NativeSupport.raw(5544, v913))) != 0) {
                // goto LABEL_411;
            }
            if (Object.class == 0) {
                // goto LABEL_763;
            }
            if (lookup == 0) {
                // goto LABEL_763;
            }
            v420 = Object.lookup();
            // goto LABEL_763;
            v422 = env;
            if (Class.class == 0) {
                // goto LABEL_422;
            }
            v423 = NativeSupport.raw(a1, 3, Class.class, 0);
            v422 = env;
            // label LABEL_422:
            v457 = NativeSupport.raw(a1);
            // goto LABEL_764;
            NativeSupport.raw(a1, v423, 2, v426);
            if (methodType == 0) {
                // goto LABEL_763;
            }
            v430 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_763;
            }
            // goto LABEL_763;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_763;
            }
            v432 = env;
            if (self.findStatic == 0) {
                v457 = NativeSupport.raw(a1);
                // goto LABEL_764;
            }
            v888 = NativeSupport.raw(a1, "d");
            v916 = v420.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_763;
            }
            if (Pl.class == 0) {
                // goto LABEL_770;
            }
            v437 = env;
            v438 = NativeSupport.raw(a1, 3, Class.class, 0, v888, v430);
            v437 = env;
            NativeSupport.raw(a1, v438, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_401:
                v456 = NativeSupport.exceptionOccurred();
                // goto LABEL_408;
            }
            v443 = env;
            if (Long.TYPE == 0) {
                v456 = NativeSupport.raw(a1);
                // label LABEL_408:
                if ((v456 instanceof Pl) == 0) {
                    // goto LABEL_766;
                }
                // goto LABEL_683;
            }
            v445 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v438[1] = v445;
            v438[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_401;
            }
            v448 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            v437 = env;
            v450 = NativeSupport.raw(a1, 3, Object.class, 0, v438);
            v450[0] = v420;
            v450[1] = "o";
            v450[2] = v448;
            if (InternalUtil.class == 0) {
                // goto LABEL_401;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_401;
            }
            v913 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_401;
            }
            v913 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            v459 = NewGlobalRef(v913);
            v913 = sub_46EF4360ED20(a1, 5544, v459);
            // label LABEL_411:
            v422 = env;
            v461 = NativeSupport.raw(a1, 3, Object.class, 0);
            v461[0] = v416;
            v466 = Long.valueOf();
            v461[1] = v466;
            v467 = Long.valueOf();
            v461[2] = v467;
            v471 = InternalUtil.invokeSpread();
            v473 = env;
            if (NativeSupport.hasException()) {
                v457 = NativeSupport.raw(a1);
                // goto LABEL_764;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v471 != 0) {
                    Throw(v471);
                } else {
                    v853 = env;
                    if (NullPointerException.class == 0) {
                        v457 = NativeSupport.raw(a1);
                        // label LABEL_764:
                        v321 = env;
                        if ((NativeSupport.raw(a1, v457, Pl.class)) == 0) {
                            // goto LABEL_766;
                        }
                        // label LABEL_683:
                        if (((int)(NativeSupport.raw(5561, v913))) != 0) {
                            // goto LABEL_777;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_795;
                        }
                        if (lookup == 0) {
                            // goto LABEL_795;
                        }
                        v771 = Object.lookup();
                        // goto LABEL_795;
                        v773 = env;
                        if (Class.class == 0) {
                            // goto LABEL_789;
                        }
                        v774 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v773 = env;
                        // label LABEL_789:
                        v858 = NativeSupport.raw(a1);
                        // goto LABEL_797;
                        NativeSupport.raw(a1, v774, 2, v777);
                        if (methodType == 0) {
                            // goto LABEL_795;
                        }
                        v781 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_795;
                        }
                        // goto LABEL_795;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_795;
                        }
                        v783 = env;
                        if (self.findStatic == 0) {
                            v858 = NativeSupport.raw(a1);
                            // goto LABEL_797;
                        }
                        v900 = NativeSupport.raw(a1, "d");
                        v916 = v771.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_795;
                        }
                        v788 = env;
                        v789 = NativeSupport.raw(a1, 3, Class.class, 0, v900, v781);
                        v788 = env;
                        NativeSupport.raw(a1, v789, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_711;
                        }
                        v794 = env;
                        if (Long.TYPE == 0) {
                            v807 = NativeSupport.raw(a1);
                            // goto LABEL_775;
                        }
                        v796 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v789[1] = v796;
                        v789[2] = Long.TYPE;
                        // label LABEL_711:
                        // label LABEL_775:
                        v860 = v807 instanceof Pl;
                        // goto LABEL_799;
                        v788 = env;
                        v801 = NativeSupport.raw(a1, 3, Object.class, 0, v789);
                        v801[0] = v771;
                        v801[1] = "o";
                        v801[2] = v799;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_711;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_711;
                        }
                        v913 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_711;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_711;
                        }
                        v913 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_711;
                        }
                        v861 = NewGlobalRef(v913);
                        v913 = sub_46EF4360ED20(a1, 5561, v861);
                        // label LABEL_777:
                        v773 = env;
                        v863 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v863[0] = v457;
                        v868 = Long.valueOf();
                        v863[1] = v868;
                        v869 = Long.valueOf();
                        v863[2] = v869;
                        v873 = InternalUtil.invokeSpread();
                        v875 = env;
                        if (NativeSupport.hasException()) {
                            v858 = NativeSupport.raw(a1);
                            // goto LABEL_797;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v873 != 0) {
                                Throw(v873);
                            } else {
                                v877 = env;
                                if (NullPointerException.class == 0) {
                                    v858 = NativeSupport.raw(a1);
                                    // label LABEL_797:
                                    v321 = env;
                                    v860 = NativeSupport.raw(a1, v858, Pl.class);
                                    // label LABEL_799:
                                    if (v860 == 0) {
                                        // goto LABEL_766;
                                    }
                                    // goto LABEL_713;
                                    // goto LABEL_801;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // label LABEL_795:
                        v858 = NativeSupport.exceptionOccurred();
                        // goto LABEL_797;
                        // goto LABEL_789;
                        v807 = NativeSupport.raw(a1);
                        // goto LABEL_775;
                        // label LABEL_770:
                        v850 = NativeSupport.exceptionOccurred();
                        // label LABEL_771:
                        v855 = env;
                        // goto LABEL_772;
                        // label LABEL_801:
                        NativeSupport.raw(a1);
                        // goto LABEL_766;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_763:
            v457 = NativeSupport.exceptionOccurred();
            // goto LABEL_764;
            // goto LABEL_422;
            v456 = NativeSupport.raw(a1);
            // goto LABEL_408;
        }
        // label LABEL_766:
        v855 = env;
        // label LABEL_772:
        NativeSupport.raw(a1, v858);
        return false;
        v412 = v410.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (Boolean.class == 0) {
            // goto LABEL_370;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_370;
        }
        v414 = v412.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if ((((int)v457) != 0) || (v414 == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(5547, v913))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_679;
            }
            if (lookup == 0) {
                // goto LABEL_679;
            }
            v475 = Object.lookup();
            // goto LABEL_679;
            v477 = env;
            if (Class.class == 0) {
                // goto LABEL_680;
            }
            v478 = NativeSupport.raw(a1, 3, Class.class, 0);
            v477 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_680;
            }
            NativeSupport.raw(a1, v478, 0, MethodHandles.Lookup.class);
            v477 = env;
            if (String.class == 0) {
                // goto LABEL_680;
            }
            NativeSupport.raw(a1, v478, 1, String.class);
            v477 = env;
            if (MethodType.class == 0) {
                // goto LABEL_680;
            }
            NativeSupport.raw(a1, v478, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_679;
            }
            v484 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            // goto LABEL_679;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_679;
            }
            v486 = env;
            if (self.findStatic == 0) {
                // goto LABEL_758;
            }
            v890 = NativeSupport.raw(a1, "d");
            v917 = v475.findStatic();
            // goto LABEL_679;
            v477 = env;
            if (Class.class == 0) {
                // goto LABEL_680;
            }
            v490 = NativeSupport.raw(a1, 2, Class.class, 0, v890, v484);
            if (Long.class == 0) {
                // goto LABEL_679;
            }
            v494 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_757;
            }
            v496 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v490[0] = v496;
            v490[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_679;
            }
            v499 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            v477 = env;
            if (Object.class == 0) {
                // goto LABEL_680;
            }
            v501 = NativeSupport.raw(a1, 3, Object.class, 0, v490);
            v501[0] = v475;
            v501[1] = "V";
            v501[2] = v499;
            if (InternalUtil.class == 0) {
                // goto LABEL_679;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_679;
            }
            v913 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_679;
            }
            v913 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            v507 = NewGlobalRef(v913);
            v913 = sub_46EF4360ED20(a1, 5547, v507);
        }
        v509 = env;
        if (Object.class != 0) {
            v510 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.valueOf == 0) {
                // goto LABEL_679;
            }
            v516 = Long.valueOf();
            v510[0] = v516;
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            v517 = Long.valueOf();
            v510[1] = v517;
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_679;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_679;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_679;
            }
            v917 = InternalUtil.invokeSpread();
            v522 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_624;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_679;
            }
            if (((int)(NativeSupport.raw(5550, v913))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_679;
                }
                if (lookup == 0) {
                    // goto LABEL_679;
                }
                v525 = Object.lookup();
                // goto LABEL_679;
                v477 = env;
                if (Class.class == 0) {
                    // goto LABEL_680;
                }
                v527 = NativeSupport.raw(a1, 3, Class.class, 0);
                v477 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_680;
                }
                NativeSupport.raw(a1, v527, 0, MethodHandles.Lookup.class);
                v477 = env;
                if (String.class == 0) {
                    // goto LABEL_680;
                }
                NativeSupport.raw(a1, v527, 1, String.class);
                v477 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_680;
                }
                NativeSupport.raw(a1, v527, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_679;
                }
                v533 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                // goto LABEL_679;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_679;
                }
                v486 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_758;
                }
                v893 = NativeSupport.raw(a1, "d");
                v914 = v525.findStatic();
                // goto LABEL_679;
                v477 = env;
                if (Class.class == 0) {
                    // goto LABEL_680;
                }
                v539 = NativeSupport.raw(a1, 3, Class.class, 0, v893, v533);
                v477 = env;
                if (Object.class == 0) {
                    // goto LABEL_680;
                }
                NativeSupport.raw(a1, v539, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_679;
                }
                v494 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_757;
                }
                v545 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v539[1] = v545;
                v539[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_679;
                }
                v548 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                v477 = env;
                if (Object.class == 0) {
                    // goto LABEL_680;
                }
                v550 = NativeSupport.raw(a1, 3, Object.class, 0, v539);
                v550[0] = v525;
                v550[1] = "\u00e7";
                v550[2] = v548;
                if (InternalUtil.class == 0) {
                    // goto LABEL_679;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_679;
                }
                v913 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_679;
                }
                v913 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                v556 = NewGlobalRef(v913);
                v913 = sub_46EF4360ED20(a1, 5550, v556);
            }
            v477 = env;
            if (Object.class == 0) {
                // goto LABEL_680;
            }
            v559 = NativeSupport.raw(a1, 3, Object.class, 0, v510);
            v559[0] = v917;
            if (Long.class == 0) {
                // goto LABEL_679;
            }
            if (Long.class == 0) {
                // goto LABEL_679;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_679;
            }
            v565 = Long.valueOf();
            v559[1] = v565;
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            v566 = Long.valueOf();
            v559[2] = v566;
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_679;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_679;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_679;
            }
            v917 = InternalUtil.invokeSpread();
            v522 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_624;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_679;
            }
            if (((int)(NativeSupport.raw(5552, v913))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_679;
                }
                if (lookup == 0) {
                    // goto LABEL_679;
                }
                v572 = Object.lookup();
                // goto LABEL_679;
                v477 = env;
                if (Class.class == 0) {
                    // goto LABEL_680;
                }
                v574 = NativeSupport.raw(a1, 3, Class.class, 0);
                v477 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_680;
                }
                NativeSupport.raw(a1, v574, 0, MethodHandles.Lookup.class);
                v477 = env;
                if (String.class == 0) {
                    // goto LABEL_680;
                }
                NativeSupport.raw(a1, v574, 1, String.class);
                v477 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_680;
                }
                NativeSupport.raw(a1, v574, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_679;
                }
                v580 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                // goto LABEL_679;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_679;
                }
                v486 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_758;
                }
                NativeSupport.raw(a1, "d");
                v914 = v572.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                if (Float.class == 0) {
                    // goto LABEL_679;
                }
                v494 = env;
                if (Float.TYPE == 0) {
                    // goto LABEL_757;
                }
                NativeSupport.raw(a1, Float.class, Float.TYPE);
                v477 = env;
                if (Class.class == 0) {
                    // goto LABEL_680;
                }
                v589 = NativeSupport.raw(a1, 3, Class.class, 0);
                v477 = env;
                if (Object.class == 0) {
                    // goto LABEL_680;
                }
                NativeSupport.raw(a1, v589, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_679;
                }
                v494 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_757;
                }
                v595 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v589[1] = v595;
                v589[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_679;
                }
                v598 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                v477 = env;
                if (Object.class == 0) {
                    // goto LABEL_680;
                }
                v600 = NativeSupport.raw(a1, 3, Object.class, 0, v589, v580);
                v600[0] = v572;
                v600[1] = "o";
                v600[2] = v598;
                if (InternalUtil.class == 0) {
                    // goto LABEL_679;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_679;
                }
                v913 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_679;
                }
                v913 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                v606 = NewGlobalRef(v913);
                v913 = sub_46EF4360ED20(a1, 5552, v606);
            }
            v477 = env;
            if (Object.class == 0) {
                // goto LABEL_680;
            }
            v609 = NativeSupport.raw(a1, 3, Object.class, 0, v559);
            v609[0] = v917;
            if (Long.class == 0) {
                // goto LABEL_679;
            }
            if (Long.class == 0) {
                // goto LABEL_679;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_679;
            }
            v615 = Long.valueOf();
            v609[1] = v615;
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            v616 = Long.valueOf();
            v609[2] = v616;
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_679;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_679;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_679;
            }
            v620 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            if (Float.class == 0) {
                // goto LABEL_679;
            }
            if (self.floatValue == 0) {
                // goto LABEL_679;
            }
            v620.floatValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            if (((int)(NativeSupport.raw(5554, v913))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_679;
                }
                if (lookup == 0) {
                    // goto LABEL_679;
                }
                v623 = Object.lookup();
                // goto LABEL_679;
                v477 = env;
                if (Class.class == 0) {
                    // goto LABEL_680;
                }
                v625 = NativeSupport.raw(a1, 3, Class.class, 0);
                v477 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_680;
                }
                NativeSupport.raw(a1, v625, 0, MethodHandles.Lookup.class);
                v477 = env;
                if (String.class == 0) {
                    // goto LABEL_680;
                }
                NativeSupport.raw(a1, v625, 1, String.class);
                v477 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_680;
                }
                NativeSupport.raw(a1, v625, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_679;
                }
                v631 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                // goto LABEL_679;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_679;
                }
                v486 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_758;
                }
                v895 = NativeSupport.raw(a1, "d");
                v917 = v623.findStatic();
                // goto LABEL_679;
                v477 = env;
                if (Class.class == 0) {
                    // goto LABEL_680;
                }
                v636 = NativeSupport.raw(a1, 2, Class.class, 0, v895, v631);
                if (Long.class == 0) {
                    // goto LABEL_679;
                }
                v494 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_757;
                }
                v641 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v636[0] = v641;
                v636[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_679;
                }
                v644 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                v477 = env;
                if (Object.class == 0) {
                    // goto LABEL_680;
                }
                v646 = NativeSupport.raw(a1, 3, Object.class, 0, v636);
                v646[0] = v623;
                v646[1] = "V";
                v646[2] = v644;
                if (InternalUtil.class == 0) {
                    // goto LABEL_679;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_679;
                }
                v913 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_679;
                }
                v913 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_679;
                }
                v652 = NewGlobalRef(v913);
                v913 = sub_46EF4360ED20(a1, 5554, v652);
            }
            v477 = env;
            if (Object.class == 0) {
                // goto LABEL_680;
            }
            v654 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_679;
            }
            if (Long.class == 0) {
                // goto LABEL_679;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_679;
            }
            v660 = Long.valueOf();
            v654[0] = v660;
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            v661 = Long.valueOf();
            v654[1] = v661;
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_679;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_679;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_679;
            }
            v917 = InternalUtil.invokeSpread();
            v522 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_624:
                v712 = NativeSupport.raw(a1);
                // goto LABEL_681;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_679;
            }
            if (((int)(NativeSupport.raw(5556, v913))) != 0) {
                // goto LABEL_614;
            }
            if (Object.class == 0) {
                // goto LABEL_679;
            }
            if (lookup == 0) {
                // goto LABEL_679;
            }
            v667 = Object.lookup();
            // goto LABEL_679;
            v477 = env;
            if (Class.class == 0) {
                // goto LABEL_680;
            }
            v669 = NativeSupport.raw(a1, 3, Class.class, 0);
            v477 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_680;
            }
            NativeSupport.raw(a1, v669, 0, MethodHandles.Lookup.class);
            v477 = env;
            if (String.class == 0) {
                // goto LABEL_680;
            }
            NativeSupport.raw(a1, v669, 1, String.class);
            v477 = env;
            if (MethodType.class == 0) {
                // goto LABEL_680;
            }
            NativeSupport.raw(a1, v669, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_679;
            }
            v675 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            // goto LABEL_679;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_679;
            }
            v486 = env;
            if (self.findStatic == 0) {
                // goto LABEL_758;
            }
            v898 = NativeSupport.raw(a1, "d");
            v914 = v667.findStatic();
            // goto LABEL_679;
            v477 = env;
            if (Class.class == 0) {
                // goto LABEL_680;
            }
            v680 = NativeSupport.raw(a1, 3, Class.class, 0, v898, v675);
            v477 = env;
            if (Object.class == 0) {
                // goto LABEL_680;
            }
            NativeSupport.raw(a1, v680, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_679;
            }
            v494 = env;
            v686 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v680[1] = v686;
            v680[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_679;
            }
            v689 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            v477 = env;
            if (Object.class == 0) {
                // goto LABEL_680;
            }
            v691 = NativeSupport.raw(a1, 3, Object.class, 0, v680);
            v691[0] = v667;
            v691[1] = "\u00e7";
            v691[2] = v689;
            if (InternalUtil.class == 0) {
                // goto LABEL_679;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_679;
            }
            v913 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_679;
            }
            v913 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            v697 = NewGlobalRef(v913);
            v913 = sub_46EF4360ED20(a1, 5556, v697);
            // label LABEL_614:
            v477 = env;
            if (Object.class == 0) {
                // goto LABEL_680;
            }
            v700 = NativeSupport.raw(a1, 3, Object.class, 0, v654);
            v700[0] = v917;
            if (Long.class == 0) {
                // goto LABEL_679;
            }
            if (Long.class == 0) {
                // goto LABEL_679;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_679;
            }
            v706 = Long.valueOf();
            v700[1] = v706;
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            v707 = Long.valueOf();
            v700[2] = v707;
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_679;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_679;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_679;
            }
            v917 = InternalUtil.invokeSpread();
            v522 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_624;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_679;
            }
            if (((int)(NativeSupport.raw(5558, v913))) != 0) {
                // label LABEL_666:
                v477 = env;
                v754 = NativeSupport.raw(a1, 3, Object.class, 0, v700);
                v754[0] = v917;
                v760 = Long.valueOf();
                v754[1] = v760;
                v761 = Long.valueOf();
                v754[2] = v761;
                v765 = InternalUtil.invokeSpread();
                v765.floatValue();
                return false;
                // goto LABEL_679;
                // goto LABEL_680;
            }
            // label LABEL_679:
            v712 = NativeSupport.exceptionOccurred();
            // goto LABEL_681;
            v477 = env;
            if (Class.class == 0) {
                // goto LABEL_680;
            }
            v720 = NativeSupport.raw(a1, 3, Class.class, 0);
            v477 = env;
            // label LABEL_680:
            v712 = NativeSupport.raw(a1);
            // goto LABEL_681;
            NativeSupport.raw(a1, v720, 2, v723);
            if (methodType == 0) {
                // goto LABEL_679;
            }
            v726 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            // goto LABEL_679;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_679;
            }
            v486 = env;
            NativeSupport.raw(a1, "d");
            v914 = v718.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            if (Float.class == 0) {
                // goto LABEL_679;
            }
            v494 = env;
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v477 = env;
            if (Class.class == 0) {
                // goto LABEL_680;
            }
            v734 = NativeSupport.raw(a1, 3, Class.class, 0);
            v477 = env;
            if (Object.class == 0) {
                // goto LABEL_680;
            }
            NativeSupport.raw(a1, v734, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_679;
            }
            v494 = env;
            v740 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v734[1] = v740;
            v734[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_679;
            }
            v743 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_679;
            }
            v477 = env;
            v745 = NativeSupport.raw(a1, 3, Object.class, 0, v734, v726);
            v745[0] = v718;
            v745[1] = "o";
            v745[2] = v743;
            v913 = InternalUtil.invokeMethodHandle();
            v913 = InternalUtil.spreadOf();
            v751 = NewGlobalRef(v913);
            v913 = sub_46EF4360ED20(a1, 5558, v751);
            // goto LABEL_666;
            // goto LABEL_679;
            // goto LABEL_680;
            // goto LABEL_757;
            // label LABEL_758:
            v712 = NativeSupport.raw(a1);
            // label LABEL_681:
            v768 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_760;
            }
            if ((NativeSupport.raw(a1, v712, Pl.class)) == 0) {
                if ((v712 instanceof Pl) == 0) {
                    // goto LABEL_760;
                }
                // goto LABEL_713;
            }
            // goto LABEL_683;
            // label LABEL_757:
            v712 = NativeSupport.raw(a1);
            // goto LABEL_681;
            v713 = NativeSupport.exceptionOccurred();
        } else {
            v713 = NativeSupport.raw(a1);
        }
        v715 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_766;
        }
        if ((NativeSupport.raw(a1, v713, Pl.class)) != 0) {
            // goto LABEL_683;
        }
        if ((v713 instanceof Pl) == 0) {
            // goto LABEL_766;
        }
        // label LABEL_713:
        if (((int)(NativeSupport.raw(5562, v913))) == 0) {
            v809 = Object.lookup();
            return false;
            v811 = new Class[3];
            v811[0] = MethodHandles.Lookup.class;
            v811[1] = String.class;
            v811[2] = MethodType.class;
            v818 = MethodType.methodType();
            return false;
            v916 = v809.findStatic();
            return false;
            v822 = new Class[3];
            v822[0] = Object.class;
            v822[1] = Long.TYPE;
            v822[2] = Long.TYPE;
            v831 = MethodType.methodType();
            v833 = new Object[3];
            v833[0] = v809;
            v833[1] = "o";
            v833[2] = v831;
            v913 = InternalUtil.invokeMethodHandle();
            v913 = InternalUtil.spreadOf();
            v353 = NewGlobalRef(v913);
            // goto LABEL_742;
        }
        // label LABEL_743:
        v840 = new Object[3];
        v840[0] = v713;
        v845 = Long.valueOf();
        v840[1] = v845;
        v846 = Long.valueOf();
        v840[2] = v846;
        v850 = InternalUtil.invokeSpread();
        if (v850 == 0) {
            // goto LABEL_753;
        }
        // goto LABEL_771;
    }

    // native EA: 0x46ef42a2bde0  ((J)Z)
    // lift confidence: low
    private boolean D(long arg0) {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v22;
            long v23;
            long v25;
            long v26;
            long v30;
            long v35;
            long v36;
            long v40;
            byte v42;
            long v44;
            long v47;
            long v55;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v85;
            long v88;
            long v91;
            long v95;
            long v101;
            long v106;
            long v110;
            long v114;
            long v116;
            long v122;
            long v223;
            long v304;
            long v305;
            long v307;
            long v309;
            long v313;
            long v319;
            long v320;
            long v324;
            long v327;
            long v329;
            long v331;
            long v337;
            long v339;
            long v346;
            long v351;
            long v356;
            long v360;
            long v362;
            long v368;
            long v370;
            long v385;
            long v386;
            long v387;

        if (((int)(NativeSupport.raw(5533, v385))) == 0) {
            v44 = Object.lookup();
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v55 = MethodType.methodType();
            v44.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v44;
            v73[1] = "o";
            v73[2] = v71;
            v385 = InternalUtil.invokeMethodHandle();
            v385 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v385);
            v385 = sub_46EF4360ED20(a1, 5533, v79);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_103;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
        }
        if (xO.class == 0) {
            // goto LABEL_71;
        }
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.M);
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (((int)(NativeSupport.raw(5731, v385))) != 0) {
            // goto LABEL_22;
        }
        // label LABEL_71:
        v81 = NativeSupport.exceptionOccurred();
        // goto LABEL_104;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_162;
        }
        v85 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        // label LABEL_162:
        v81 = NativeSupport.raw(a1);
        // goto LABEL_104;
        NativeSupport.raw(a1, MethodType.methodType, 2, v88);
        if (methodType == 0) {
            // goto LABEL_71;
        }
        v91 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (xO.class == 0) {
            // goto LABEL_71;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_71;
        }
        v95 = env;
        NativeSupport.raw(a1, "d");
        v83.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (Boolean.class == 0) {
            // goto LABEL_71;
        }
        v22 = env;
        v386 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_162;
        }
        v101 = NativeSupport.raw(a1, 4, Class.class, 0);
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_162;
        }
        NativeSupport.raw(a1, v101, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_71;
        }
        v22 = env;
        v106 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v101[1] = v106;
        if (Long.class == 0) {
            // goto LABEL_71;
        }
        v22 = env;
        v110 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v101[2] = v110;
        v101[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_71;
        }
        v114 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        v25 = env;
        v116 = NativeSupport.raw(a1, 3, Object.class, 0, v101, v91);
        v116[0] = v83;
        v116[1] = "\u00e7";
        v116[2] = v114;
        v385 = InternalUtil.invokeMethodHandle();
        v385 = InternalUtil.spreadOf();
        v122 = NewGlobalRef(v385);
        v385 = sub_46EF4360ED20(a1, 5731, v122);
        // label LABEL_22:
        v25 = env;
        v26 = NativeSupport.raw(a1, 4, Object.class, 0);
        v26[0] = v23;
        v30 = Integer.valueOf();
        v26[1] = v30;
        v35 = Long.valueOf();
        v26[2] = v35;
        v36 = Long.valueOf();
        v26[3] = v36;
        v40 = InternalUtil.invokeSpread();
        v42 = v40.booleanValue();
        if ((v20 == 0) || (v42 != 0)) {
            return false;
        }
        if (self == 0) {
            v304 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_330;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
        }
        if (xO.class == 0) {
            // goto LABEL_298;
        }
        v304 = env;
        v305 = NativeSupport.raw(a1, self, self.M);
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (((int)(NativeSupport.raw(5734, v385))) != 0) {
            // goto LABEL_278;
        }
        // label LABEL_298:
        v327 = NativeSupport.exceptionOccurred();
        // label LABEL_331:
        v370 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_215;
        }
        if ((NativeSupport.raw(a1, v327, Pl.class)) == 0) {
            v223 = env;
            // label LABEL_182:
            if ((NativeSupport.raw(a1, v327, Pl.class)) == 0) {
                // goto LABEL_215;
            }
            // goto LABEL_202;
        }
        // goto LABEL_144;
        v307 = env;
        if (Class.class == 0) {
            // goto LABEL_335;
        }
        v331 = NativeSupport.raw(a1, 3, Class.class, 0);
        v307 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_335;
        }
        NativeSupport.raw(a1, v331, 0, MethodHandles.Lookup.class);
        v307 = env;
        if (String.class == 0) {
            // goto LABEL_335;
        }
        NativeSupport.raw(a1, v331, 1, String.class);
        v307 = env;
        if (MethodType.class == 0) {
            // goto LABEL_335;
        }
        NativeSupport.raw(a1, v331, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_298;
        }
        v337 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        // goto LABEL_298;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_298;
        }
        v339 = env;
        if (self.findStatic == 0) {
            v327 = NativeSupport.raw(a1);
            // goto LABEL_331;
        }
        NativeSupport.raw(a1, "d");
        v329.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (Boolean.class == 0) {
            // goto LABEL_298;
        }
        v304 = env;
        v387 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v307 = env;
        if (Class.class == 0) {
            // goto LABEL_335;
        }
        v346 = NativeSupport.raw(a1, 4, Class.class, 0);
        v307 = env;
        if (Object.class == 0) {
            // goto LABEL_335;
        }
        NativeSupport.raw(a1, v346, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_298;
        }
        v304 = env;
        v351 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v346[1] = v351;
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        v304 = env;
        v356 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v346[2] = v356;
        v346[3] = Long.TYPE;
        v360 = MethodType.methodType();
        v307 = env;
        if (Object.class == 0) {
            // goto LABEL_335;
        }
        v362 = NativeSupport.raw(a1, 3, Object.class, 0, v346, v337);
        v362[0] = v329;
        v362[1] = "\u00e7";
        v362[2] = v360;
        v385 = InternalUtil.invokeMethodHandle();
        v385 = InternalUtil.spreadOf();
        v368 = NewGlobalRef(v385);
        v385 = sub_46EF4360ED20(a1, 5734, v368);
        // label LABEL_278:
        v307 = env;
        v309 = NativeSupport.raw(a1, 4, Object.class, 0);
        v309[0] = v305;
        v313 = Integer.valueOf();
        v309[1] = v313;
        v319 = Long.valueOf();
        v309[2] = v319;
        v320 = Long.valueOf();
        v309[3] = v320;
        v324 = InternalUtil.invokeSpread();
        v324.booleanValue();
        return false;
        // goto LABEL_298;
        // label LABEL_335:
        v327 = NativeSupport.raw(a1);
        // goto LABEL_331;
        // goto LABEL_298;
        // label LABEL_330:
        v327 = NativeSupport.raw(a1);
        // goto LABEL_331;
        // goto LABEL_71;
        // goto LABEL_162;
        // goto LABEL_71;
        // goto LABEL_162;
        // label LABEL_103:
        v81 = NativeSupport.raw(a1);
        // goto LABEL_104;
    }

    // native EA: 0x46ef42a2fd60  ((CII)Z)
    // lift confidence: low
    private boolean l(char arg0, int arg1, int arg2) {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v22;
            long v23;
            long v25;
            long v26;
            long v30;
            long v35;
            long v36;
            long v40;
            byte v42;
            long v44;
            long v47;
            long v53;
            long v55;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v82;
            long v84;
            long v87;
            long v90;
            long v94;
            long v100;
            long v105;
            long v109;
            long v113;
            long v115;
            long v121;
            long v222;
            long v302;
            long v303;
            long v305;
            long v307;
            long v311;
            long v317;
            long v318;
            long v322;
            long v325;
            long v328;
            long v330;
            long v336;
            long v338;
            long v345;
            long v350;
            long v355;
            long v358;
            long v360;
            long v366;
            long v368;
            long v383;
            long v384;
            long v385;

        if (((int)(NativeSupport.raw(5557, v383))) == 0) {
            v44 = Object.lookup();
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v53 = env;
            NativeSupport.raw(a1, v47, 2, MethodType.class);
            v55 = MethodType.methodType();
            v44.findStatic();
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v44;
            v72[1] = "o";
            v72[2] = v70;
            v383 = InternalUtil.invokeMethodHandle();
            v383 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v383);
            v383 = sub_46EF4360ED20(a1, 5557, v78);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_103;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
        }
        if (xO.class == 0) {
            // goto LABEL_71;
        }
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.M);
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (((int)(NativeSupport.raw(5559, v383))) != 0) {
            // goto LABEL_22;
        }
        // label LABEL_71:
        v80 = NativeSupport.exceptionOccurred();
        // goto LABEL_104;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_162;
        }
        v84 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        // label LABEL_162:
        v80 = NativeSupport.raw(a1);
        // goto LABEL_104;
        NativeSupport.raw(a1, MethodType.methodType, 2, v87);
        if (methodType == 0) {
            // goto LABEL_71;
        }
        v90 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (xO.class == 0) {
            // goto LABEL_71;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_71;
        }
        v94 = env;
        NativeSupport.raw(a1, "d");
        v82.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (Boolean.class == 0) {
            // goto LABEL_71;
        }
        v22 = env;
        v384 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_162;
        }
        v100 = NativeSupport.raw(a1, 4, Class.class, 0);
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_162;
        }
        NativeSupport.raw(a1, v100, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_71;
        }
        v22 = env;
        v105 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v100[1] = v105;
        if (Long.class == 0) {
            // goto LABEL_71;
        }
        v22 = env;
        v109 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v100[2] = v109;
        v100[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_71;
        }
        v113 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        v25 = env;
        v115 = NativeSupport.raw(a1, 3, Object.class, 0, v100, v90);
        v115[0] = v82;
        v115[1] = "\u00e7";
        v115[2] = v113;
        v383 = InternalUtil.invokeMethodHandle();
        v383 = InternalUtil.spreadOf();
        v121 = NewGlobalRef(v383);
        v383 = sub_46EF4360ED20(a1, 5559, v121);
        // label LABEL_22:
        v25 = env;
        v26 = NativeSupport.raw(a1, 4, Object.class, 0);
        v26[0] = v23;
        v30 = Integer.valueOf();
        v26[1] = v30;
        v35 = Long.valueOf();
        v26[2] = v35;
        v36 = Long.valueOf();
        v26[3] = v36;
        v40 = InternalUtil.invokeSpread();
        v42 = v40.booleanValue();
        if ((v20 != 0) || (v42 != 0)) {
            return false;
        }
        if (self == 0) {
            v302 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
        }
        if (xO.class == 0) {
            // goto LABEL_296;
        }
        v302 = env;
        v303 = NativeSupport.raw(a1, self, self.M);
        if (NativeSupport.hasException()) {
            // goto LABEL_296;
        }
        if (((int)(NativeSupport.raw(5563, v383))) != 0) {
            // goto LABEL_276;
        }
        // label LABEL_296:
        v325 = NativeSupport.exceptionOccurred();
        // label LABEL_330:
        v368 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_215;
        }
        if ((NativeSupport.raw(a1, v325, Pl.class)) == 0) {
            v222 = env;
            // label LABEL_182:
            if ((NativeSupport.raw(a1, v325, Pl.class)) == 0) {
                // goto LABEL_215;
            }
            // goto LABEL_202;
        }
        // goto LABEL_144;
        v305 = env;
        if (Class.class == 0) {
            // goto LABEL_334;
        }
        v330 = NativeSupport.raw(a1, 3, Class.class, 0);
        v305 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_334;
        }
        NativeSupport.raw(a1, v330, 0, MethodHandles.Lookup.class);
        v305 = env;
        if (String.class == 0) {
            // goto LABEL_334;
        }
        NativeSupport.raw(a1, v330, 1, String.class);
        v305 = env;
        if (MethodType.class == 0) {
            // goto LABEL_334;
        }
        NativeSupport.raw(a1, v330, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_296;
        }
        v336 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_296;
        }
        // goto LABEL_296;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_296;
        }
        v338 = env;
        if (self.findStatic == 0) {
            v325 = NativeSupport.raw(a1);
            // goto LABEL_330;
        }
        NativeSupport.raw(a1, "d");
        v384 = v328.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_296;
        }
        if (Boolean.class == 0) {
            // goto LABEL_296;
        }
        v302 = env;
        v385 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v305 = env;
        if (Class.class == 0) {
            // goto LABEL_334;
        }
        v345 = NativeSupport.raw(a1, 4, Class.class, 0);
        v305 = env;
        if (Object.class == 0) {
            // goto LABEL_334;
        }
        NativeSupport.raw(a1, v345, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_296;
        }
        v302 = env;
        v350 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v345[1] = v350;
        if (Long.class == 0) {
            // goto LABEL_296;
        }
        v302 = env;
        v355 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v345[2] = v355;
        v345[3] = Long.TYPE;
        v358 = MethodType.methodType();
        v305 = env;
        if (Object.class == 0) {
            // goto LABEL_334;
        }
        v360 = NativeSupport.raw(a1, 3, Object.class, 0, v345, v336);
        v360[0] = v328;
        v360[1] = "\u00e7";
        v360[2] = v358;
        v383 = InternalUtil.invokeMethodHandle();
        v383 = InternalUtil.spreadOf();
        v366 = NewGlobalRef(v383);
        v383 = sub_46EF4360ED20(a1, 5563, v366);
        // label LABEL_276:
        v305 = env;
        v307 = NativeSupport.raw(a1, 4, Object.class, 0);
        v307[0] = v303;
        v311 = Integer.valueOf();
        v307[1] = v311;
        v317 = Long.valueOf();
        v307[2] = v317;
        v318 = Long.valueOf();
        v307[3] = v318;
        v322 = InternalUtil.invokeSpread();
        v322.booleanValue();
        return false;
        // goto LABEL_296;
        // label LABEL_334:
        v325 = NativeSupport.raw(a1);
        // goto LABEL_330;
        // goto LABEL_296;
        // label LABEL_329:
        v325 = NativeSupport.raw(a1);
        // goto LABEL_330;
        // goto LABEL_71;
        // goto LABEL_162;
        // goto LABEL_71;
        // goto LABEL_162;
        // label LABEL_103:
        v80 = NativeSupport.raw(a1);
        // goto LABEL_104;
    }

    // native EA: 0x46ef42a33d20  (([Ljava/lang/Object;)La/PT;)
    // lift confidence: low
    private PT N(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, CallBooleanMethodA, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck
        return self;
    }

    // native EA: 0x46ef42a53780  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean n(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetObjectField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement
        return false;
    }

    // native EA: 0x46ef42a67f50  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void d(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            int v34;
            long v47;
            long v54;
            long v57;
            long v58;
            int v60;
            long v66;
            long v67;
            long v73;
            long v74;
            long v78;
            long v80;
            long v82;
            long v83;
            long v90;
            long v92;
            long v96;
            long v101;
            long v103;
            long v106;
            long v108;
            long v114;
            long v116;
            long v122;
            long v123;
            long v127;
            long v129;
            long v131;
            long v138;
            long v147;
            long v148;
            long v154;
            long v157;
            long v159;
            long v165;
            long v167;
            long v173;
            long v174;
            long v178;
            long v182;
            long v184;
            long v191;
            long v195;
            long v200;
            long v203;
            long v205;
            long v211;
            int v212;
            long v218;
            long v220;
            long v221;
            long v228;
            long v230;
            long v237;
            long v239;
            long v240;
            long v245;
            long v248;
            long v250;
            long v256;
            long v258;
            long v264;
            long v265;
            long v269;
            long v272;
            long v283;
            long v284;
            int v286;
            long v291;
            long v293;
            long v296;
            long v301;
            long v308;
            long v314;
            long v317;
            long v319;
            long v325;
            long v327;
            long v329;
            long v332;
            long v333;
            long v335;
            long v338;
            long v339;
            long v345;
            long v346;
            long v350;
            long v352;
            long v353;
            byte v354;
            long v357;
            long v360;
            long v364;
            long v366;
            long v372;
            long v373;
            long v378;
            long v380;
            long v383;
            long v384;
            long v386;
            long v388;
            long v393;
            long v394;
            long v398;
            long v399;
            long v403;
            long v405;
            long v412;
            long v417;
            long v426;
            long v428;
            long v434;
            long v437;
            long v438;
            long v441;
            long v443;
            long v445;
            long v452;
            long v457;
            long v466;
            long v468;
            long v475;
            long v477;
            long v483;
            long v487;
            long v488;
            long v492;
            long v493;
            long v499;
            long v500;
            long v504;
            long v506;
            long v507;
            long v508;
            long v515;
            long v520;
            long v521;
            long v525;
            long v527;
            long v529;
            long v536;
            long v541;
            long v550;
            long v552;
            long v558;
            long v560;
            long v567;
            long v569;
            long v575;
            long v576;
            long v581;
            long v583;
            long v586;
            long v588;
            long v594;
            long v598;
            long v603;
            long v604;
            long v608;
            long v610;
            long v612;
            long v619;
            long v624;
            long v633;
            long v635;
            long v641;
            long v643;
            long v644;
            long v647;
            long v652;
            long v653;
            long v657;
            long v659;
            long v661;
            long v668;
            long v673;
            long v682;
            long v684;
            long v690;
            long v693;
            long v696;
            long v698;
            long v701;
            long v702;
            long v707;
            long v713;
            long v714;
            Object[] v715 = new Object[6];
            long v716;
            long v720;
            long v721;
            long v723;
            long v725;
            long v737;

        if (arg0 == 0) {
            // goto LABEL_415;
        }
        if (arg0.length <= 0) {
            // goto LABEL_416;
        }
        if (Long.class == 0) {
            // goto LABEL_418;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_309:
            // goto LABEL_416;
        }
        if (Long.class == 0) {
            // goto LABEL_418;
        }
        if (self.longValue == 0) {
            // goto LABEL_418;
        }
        if (arg0[0] == 0) {
            // goto LABEL_415;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        v11 = arg0[0].longValue();
        if (xO.class == 0) {
            // goto LABEL_418;
        }
        if (xO.b == 0) {
            // goto LABEL_418;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        v15 = xO.b ^ v11;
        if (((int)(NativeSupport.raw(5644, v713))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            if (lookup == 0) {
                // goto LABEL_418;
            }
            v291 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            // goto LABEL_418;
            if (Class.class == 0) {
                // goto LABEL_418;
            }
            v293 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_418;
            }
            v296 = env;
            NativeSupport.raw(a1, v293, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_418;
            }
            v293[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_418;
            }
            v293[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_418;
            }
            v301 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_418;
            }
            if (self.findStatic == 0) {
                // goto LABEL_418;
            }
            v291.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (Integer.class == 0) {
                // goto LABEL_418;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_418;
            }
            if (Class.class == 0) {
                // goto LABEL_418;
            }
            v308 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_418;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_418;
            }
            v314 = GetStaticObjectField(Long.class);
            v308[0] = v314;
            v308[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_418;
            }
            v317 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            v319 = new Object[3];
            v319[0] = v291;
            v319[1] = "o";
            v319[2] = v317;
            if (InternalUtil.class == 0) {
                // goto LABEL_418;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_418;
            }
            v713 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_418;
            }
            v713 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            v325 = NewGlobalRef(v713);
            v713 = sub_46EF4360ED20(a1, 5644, v325);
        }
        if (Object.class == 0) {
            // goto LABEL_418;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_418;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_418;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_418;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_418;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        if (Integer.class == 0) {
            // goto LABEL_418;
        }
        if (self.intValue == 0) {
            // goto LABEL_418;
        }
        v714 = v27.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        if (v714 == 0) {
            v714 = self.l(HIWORD(v15), (v15 ^ 0xB218439C574) >> 16, ((int)v15) ^ 0xC574);
            if (((int)v714) == 0) {
                // goto LABEL_418;
            }
            // goto LABEL_26;
            // label LABEL_373:
            if (NullPointerException.class == 0) {
                // goto LABEL_418;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            // goto LABEL_26;
            v327 = NativeSupport.exceptionOccurred();
            v329 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_377;
            }
            if ((NativeSupport.raw(a1, v327, Pl.class)) == 0) {
                if ((v327 instanceof Pl) == 0) {
                    // goto LABEL_377;
                }
                // goto LABEL_402;
            }
            // goto LABEL_350;
            v332 = env;
            if (NullPointerException.class == 0) {
                v333 = NativeSupport.raw(a1);
                // label LABEL_348:
                v335 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_365;
                }
                if ((NativeSupport.raw(a1, v333, Pl.class)) == 0) {
                    v354 = v333 instanceof Pl;
                    // label LABEL_401:
                    if (v354 == 0) {
                        // goto LABEL_703;
                    }
                    // label LABEL_402:
                    // goto LABEL_403;
                }
                // label LABEL_350:
                if (((int)(NativeSupport.raw(5646, v713))) != 0) {
                    // goto LABEL_351;
                }
                // label LABEL_369:
                v353 = NativeSupport.exceptionOccurred();
                // label LABEL_399:
                v386 = env;
                if (Pl.class == 0) {
                    // goto LABEL_702;
                }
                v354 = NativeSupport.raw(a1, v353, Pl.class);
                // goto LABEL_401;
                v338 = env;
                if (Class.class == 0) {
                    // goto LABEL_398;
                }
                v357 = NativeSupport.raw(a1, 3, Class.class, 0);
                v338 = env;
                // label LABEL_398:
                v353 = NativeSupport.raw(a1);
                // goto LABEL_399;
                NativeSupport.raw(a1, v357, 2, v360);
                if (methodType == 0) {
                    // goto LABEL_369;
                }
                v364 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
                // goto LABEL_369;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_369;
                }
                v366 = env;
                if (self.findStatic == 0) {
                    v353 = NativeSupport.raw(a1);
                    // goto LABEL_399;
                }
                v702 = NativeSupport.raw(a1, "d");
                v352.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
                if (Pl.class == 0) {
                    // goto LABEL_605;
                }
                v372 = env;
                v373 = NativeSupport.raw(a1, 3, Class.class, 0, v702, v364, MethodHandles.Lookup.class, v713);
                v372 = env;
                NativeSupport.raw(a1, v373, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_397;
                }
                v378 = env;
                if (Long.TYPE == 0) {
                    v384 = NativeSupport.raw(a1);
                    // goto LABEL_504;
                }
                v380 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v373[1] = v380;
                v373[2] = Long.TYPE;
                // label LABEL_397:
                // label LABEL_504:
                if ((v384 instanceof Pl) == 0) {
                    // goto LABEL_715;
                }
                // label LABEL_403:
                if (((int)(NativeSupport.raw(5648, v713))) != 0) {
                    // goto LABEL_404;
                }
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
                v428[1] = "o";
                v428[2] = v426;
                v713 = InternalUtil.invokeMethodHandle();
                v713 = InternalUtil.spreadOf();
                v434 = NewGlobalRef(v713);
                // goto LABEL_449;
                // goto LABEL_418;
                v372 = env;
                v477 = NativeSupport.raw(a1, 3, Object.class, 0, v373);
                v477[0] = v352;
                v477[1] = "o";
                v477[2] = v383;
                v713 = InternalUtil.invokeMethodHandle();
                v713 = InternalUtil.spreadOf();
                v483 = NewGlobalRef(v713);
                v713 = sub_46EF4360ED20(a1, 5646, v483);
                // label LABEL_351:
                v338 = env;
                v339 = NativeSupport.raw(a1, 3, Object.class, 0);
                v339[0] = v384;
                v345 = Long.valueOf();
                v339[1] = v345;
                v346 = Long.valueOf();
                v339[2] = v346;
                v350 = InternalUtil.invokeSpread();
                if (v350 != 0) {
                    Throw();
                } else {
                    v475 = env;
                    if (NullPointerException.class == 0) {
                        v353 = NativeSupport.raw(a1);
                        // goto LABEL_399;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_369;
                // goto LABEL_398;
                // goto LABEL_397;
                v384 = NativeSupport.raw(a1);
                // goto LABEL_504;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v333 = NativeSupport.exceptionOccurred();
            // goto LABEL_348;
        }
        if (self == 0) {
            // goto LABEL_373;
        }
        // label LABEL_26:
        if (xO.class == 0) {
            // goto LABEL_418;
        }
        if (self.R == 0) {
            // goto LABEL_418;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        if (Map.class == 0) {
            // goto LABEL_418;
        }
        if (self.entrySet == 0) {
            // goto LABEL_418;
        }
        if (v350.R == 0) {
            // goto LABEL_415;
        }
        v714 = v350.R.entrySet();
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        if (Set.class == 0) {
            // goto LABEL_418;
        }
        if (self.iterator == 0) {
            // goto LABEL_418;
        }
        if (v714 == 0) {
            // goto LABEL_415;
        }
        v714 = v714.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        if (Iterator.class == 0) {
            // goto LABEL_418;
        }
        v721 = v15 ^ 0x84D4E20ABC5;
        v737 = v15 ^ 0x1415C2682D15;
        v34 = -(v15 != 0);
        if (v15 < 0) {
        }
        if (v15 > 0) {
        }
        // label LABEL_43:
        if (self.hasNext == 0) {
            // goto LABEL_418;
        }
        if (v714 == 0) {
            // goto LABEL_415;
        }
        v714 = (int)(v714.hasNext());
        // goto LABEL_418;
        // label LABEL_48:
        v720 = 0;
        if (Iterator.class == 0) {
            // goto LABEL_418;
        }
        if (self.next == 0) {
            // goto LABEL_418;
        }
        if (v714 == 0) {
            // goto LABEL_415;
        }
        v714 = v714.next();
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        if (Map.Entry.class == 0) {
            // goto LABEL_418;
        }
        if ((v714 instanceof Map.Entry) == 0) {
            // goto LABEL_490;
        }
        if (Map.Entry.class == 0) {
            // goto LABEL_418;
        }
        if (self.getKey == 0) {
            // goto LABEL_418;
        }
        if (v714 == 0) {
            // goto LABEL_415;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        if (CN2.class == 0) {
            // goto LABEL_418;
        }
        if ((v714.getKey() instanceof CN2) == 0) {
            // label LABEL_490:
            // goto LABEL_309;
        }
        v47 = v714.getKey();
        if (Object.class == 0) {
            // goto LABEL_418;
        }
        // goto LABEL_418;
        v716 = 1;
        if (v47 == 0) {
            // goto LABEL_415;
        }
        v47[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        if (Long.class == 0) {
            // goto LABEL_418;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_418;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        v54 = Long.valueOf(v721);
        v721[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        if (xO.class == 0) {
            // goto LABEL_418;
        }
        if (self.G == 0) {
            // goto LABEL_418;
        }
        if (self == 0) {
            // goto LABEL_415;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        v57 = self.G(v721);
        v58 = self.G(v721);
        if (0 >= v15) {
            // goto LABEL_78;
        }
        while (1) {
            if (v57 != 0) {
                // goto LABEL_78;
            }
            v714 = v714;
            if (v15 <= 0) {
                v212 = v720 + 1;
                if (((int)(v720 + 1)) >= 0x100) {
        }
                if (v714 == 0) {
                    // goto LABEL_418;
                }
                // goto LABEL_48;
            }
            if (v714 == 0) {
                v286 = v720 + 1;
                if (((int)(v720 + 1)) >= 0x100) {
                    // goto LABEL_304;
                }
                // label LABEL_305:
                if (Iterator.class == 0) {
                    // goto LABEL_418;
                }
                // goto LABEL_43;
            }
            // label LABEL_78:
            v725 = v720;
            if (((int)(NativeSupport.raw(5652, v713, 0, arg0))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_450;
                }
                if (lookup == 0) {
                    // goto LABEL_450;
                }
                v182 = Object.lookup();
                // goto LABEL_450;
                v82 = env;
                if (Class.class == 0) {
                    // goto LABEL_456;
                }
                v184 = NativeSupport.raw(a1, 3, Class.class, 0);
                v82 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_456;
                }
                NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
                v82 = env;
                if (String.class == 0) {
                    // goto LABEL_456;
                }
                NativeSupport.raw(a1, v184, 1, String.class);
                v82 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_456;
                }
                NativeSupport.raw(a1, v184, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_450;
                }
                v191 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                // goto LABEL_450;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_450;
                }
                v92 = env;
                if (self.findStatic == 0) {
                    // label LABEL_493:
                    v437 = NativeSupport.raw(a1);
                    // goto LABEL_457;
                }
                v701 = NativeSupport.raw(a1, "d");
                v723 = v182.findStatic();
                // goto LABEL_450;
                v82 = env;
                if (Class.class == 0) {
                    // goto LABEL_456;
                }
                v195 = NativeSupport.raw(a1, 2, Class.class, 0, v701, v191, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_450;
                }
                v101 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_494;
                }
                v200 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v195[0] = v200;
                v195[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_450;
                }
                v203 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                v82 = env;
                if (Object.class == 0) {
                    // goto LABEL_456;
                }
                v205 = NativeSupport.raw(a1, 3, Object.class, 0, v195);
                v205[0] = v182;
                v205[1] = "V";
                v205[2] = v203;
                if (InternalUtil.class == 0) {
                    // goto LABEL_450;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_450;
                }
                v713 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_450;
                }
                v713 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                v211 = NewGlobalRef(v713);
                v713 = sub_46EF4360ED20(a1, 5652, v211);
            }
            v66 = env;
            if (Object.class == 0) {
                // goto LABEL_492;
            }
            v67 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_452;
            }
            if (Long.class == 0) {
                // goto LABEL_452;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_452;
            }
            v73 = Long.valueOf();
            v67[0] = v73;
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            v74 = Long.valueOf();
            v67[1] = v74;
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_452;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_452;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_452;
            }
            v78 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (((int)(NativeSupport.raw(5654, v713))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_450;
                }
                if (lookup == 0) {
                    // goto LABEL_450;
                }
                v80 = Object.lookup();
                // goto LABEL_450;
                v82 = env;
                if (Class.class == 0) {
                    // goto LABEL_456;
                }
                v83 = NativeSupport.raw(a1, 3, Class.class, 0);
                v82 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_456;
                }
                NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
                v82 = env;
                if (String.class == 0) {
                    // goto LABEL_456;
                }
                NativeSupport.raw(a1, v83, 1, String.class);
                v82 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_456;
                }
                NativeSupport.raw(a1, v83, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_450;
                }
                v90 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                // goto LABEL_450;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_450;
                }
                v92 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_493;
                }
                v698 = NativeSupport.raw(a1, "d");
                v723 = v80.findStatic();
                // goto LABEL_450;
                v82 = env;
                if (Class.class == 0) {
                    // goto LABEL_456;
                }
                v96 = NativeSupport.raw(a1, 3, Class.class, 0, v698, v90, MethodHandles.Lookup.class, v713);
                v82 = env;
                if (Object.class == 0) {
                    // goto LABEL_456;
                }
                NativeSupport.raw(a1, v96, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_450;
                }
                v101 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_494:
                    v437 = NativeSupport.raw(a1);
                    // label LABEL_457:
                    v441 = env;
                    if ((NativeSupport.raw(a1, v437, Pl.class)) != 0) {
                        // goto LABEL_459;
                    }
                    // goto LABEL_377;
                    // label LABEL_669:
                    NativeSupport.raw(a1);
                    // label LABEL_377:
                    Throw(v437);
                    // goto LABEL_418;
                }
                v103 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v96[1] = v103;
                v96[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_450;
                }
                v106 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                v82 = env;
                if (Object.class == 0) {
                    // goto LABEL_456;
                }
                v108 = NativeSupport.raw(a1, 3, Object.class, 0, v96);
                v108[0] = v80;
                v108[1] = "\u00e7";
                v108[2] = v106;
                if (InternalUtil.class == 0) {
                    // goto LABEL_450;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_450;
                }
                v713 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_450;
                }
                v713 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                v114 = NewGlobalRef(v713);
                v713 = sub_46EF4360ED20(a1, 5654, v114);
            }
            v66 = env;
            if (Object.class == 0) {
                // goto LABEL_492;
            }
            v116 = NativeSupport.raw(a1, 3, Object.class, 0, v67);
            v116[0] = v78;
            if (Long.class == 0) {
                // goto LABEL_452;
            }
            if (Long.class == 0) {
                // goto LABEL_452;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_452;
            }
            v122 = Long.valueOf();
            v116[1] = v122;
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            v123 = Long.valueOf();
            v116[2] = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_452;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_452;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_452;
            }
            v127 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (((int)(NativeSupport.raw(5655, v713))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_450;
                }
                if (lookup == 0) {
                    // goto LABEL_450;
                }
                v129 = Object.lookup();
                // goto LABEL_450;
                v82 = env;
                if (Class.class == 0) {
                    // goto LABEL_456;
                }
                v131 = NativeSupport.raw(a1, 3, Class.class, 0);
                v82 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_456;
                }
                NativeSupport.raw(a1, v131, 0, MethodHandles.Lookup.class);
                v82 = env;
                if (String.class == 0) {
                    // goto LABEL_456;
                }
                NativeSupport.raw(a1, v131, 1, String.class);
                v82 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_456;
                }
                NativeSupport.raw(a1, v131, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_450;
                }
                v138 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                // goto LABEL_450;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_450;
                }
                v92 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_493;
                }
                NativeSupport.raw(a1, "d");
                v723 = v129.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_450;
                }
                v101 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_494;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v82 = env;
                // label LABEL_456:
                v437 = NativeSupport.raw(a1);
                // goto LABEL_457;
                NativeSupport.raw(a1, v147, 0, v148);
                v147[1] = v148;
                if (Long.class == 0) {
                    // goto LABEL_450;
                }
                v101 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_494;
                }
                v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v147[2] = v154;
                v147[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_450;
                }
                v157 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_450;
                }
                v82 = env;
                if (Object.class == 0) {
                    // goto LABEL_456;
                }
                v159 = NativeSupport.raw(a1, 3, Object.class, 0, v147, v138);
                v159[0] = v129;
                v159[1] = "\u00e7";
                v159[2] = v157;
                // label LABEL_450:
                v437 = NativeSupport.exceptionOccurred();
                // goto LABEL_457;
                v165 = NewGlobalRef(v713);
                v713 = sub_46EF4360ED20(a1, 5655, v165);
            }
            v66 = env;
            if (Object.class == 0) {
                // label LABEL_492:
                v438 = NativeSupport.raw(a1);
                // label LABEL_453:
                v386 = env;
                if ((NativeSupport.raw(a1, v438, Pl.class)) == 0) {
                    // goto LABEL_703;
                }
                // label LABEL_459:
                if (((int)(NativeSupport.raw(5659, v713))) != 0) {
                    // goto LABEL_404;
                }
                v443 = Object.lookup();
                v445 = new Class[3];
                v445[0] = MethodHandles.Lookup.class;
                v445[1] = String.class;
                v445[2] = MethodType.class;
                v452 = MethodType.methodType();
                v443.findStatic();
                v457 = new Class[3];
                v457[0] = Object.class;
                v457[1] = Long.TYPE;
                v457[2] = Long.TYPE;
                v466 = MethodType.methodType();
                v468 = new Object[3];
                v468[0] = v443;
                v468[1] = "o";
                v468[2] = v466;
                v713 = InternalUtil.invokeMethodHandle();
                v713 = InternalUtil.spreadOf();
                v434 = NewGlobalRef(v713);
                // label LABEL_449:
                v713 = sub_46EF4360ED20(a1, 5659, v434);
                // label LABEL_404:
                v388 = new Object[3];
                v388[0] = v438;
                v393 = Long.valueOf();
                v388[1] = v393;
                v394 = Long.valueOf();
                v388[2] = v394;
                v398 = InternalUtil.invokeSpread();
                if (v398 != 0) {
                    // goto LABEL_414;
                }
                // label LABEL_415:
                // label LABEL_416:
                // label LABEL_417:
                // goto LABEL_418;
                // label LABEL_702:
                NativeSupport.raw(a1);
                // goto LABEL_703;
            }
            v167 = NativeSupport.raw(a1, 4, Object.class, 0, v116);
            v167[0] = v398;
            v167[1] = 0xF72327BB30E4ED4C;
            if (Long.class == 0) {
                // goto LABEL_452;
            }
            if (Long.class == 0) {
                // goto LABEL_452;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_452;
            }
            v173 = Long.valueOf();
            v167[2] = v173;
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            v174 = Long.valueOf();
            v167[3] = v174;
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_452;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_452;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_452;
            }
            v178 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            // label LABEL_452:
            v438 = NativeSupport.exceptionOccurred();
            // goto LABEL_453;
            v714 = (int)(v178.method());
            if (NativeSupport.hasException()) {
                // goto LABEL_450;
            }
            if (v714 != 0) {
                // label LABEL_175:
                if (((int)v714) != 0) {
                    // goto LABEL_176;
                }
                // goto LABEL_279;
            }
            v714 = self == 0;
            if (v15 > 0) {
                break;
            }
            // label LABEL_265:
            if (((int)v714) == 0) {
                // goto LABEL_176;
            }
            if (v15 <= 0x3D8CC1DB8CA5630B) {
                // goto LABEL_270;
                v272 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_653;
                    }
                    // label LABEL_270:
                    if (xO.class == 0) {
                        // goto LABEL_653;
                    }
                    if (self.l == 0) {
                        // goto LABEL_653;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_653;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_653;
                    }
                    if (self.containsKey == 0) {
                        // goto LABEL_653;
                    }
                    if (self.l != 0) {
                        v714 = self.l.containsKey(v47);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_653;
                        }
                        // goto LABEL_175;
                    }
                    v643 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_653:
                        v644 = NativeSupport.exceptionOccurred();
                    } else {
                        v644 = NativeSupport.raw(a1);
                    }
                    v441 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_669;
                    }
                    if ((NativeSupport.raw(a1, v644, Pl.class)) == 0) {
                        // goto LABEL_377;
                    }
                } else {
                    v327 = NativeSupport.raw(a1);
                    v386 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_702;
                    }
                    if ((NativeSupport.raw(a1, v327, Pl.class)) == 0) {
                        // label LABEL_703:
                        v399 = env;
                        // goto LABEL_704;
                    }
                }
                if (((int)(NativeSupport.raw(5671, v713))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_418;
                    }
                    if (lookup == 0) {
                        // goto LABEL_418;
                    }
                    v659 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    // goto LABEL_418;
                    if (Class.class == 0) {
                        // goto LABEL_418;
                    }
                    v661 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_418;
                    }
                    v661[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_418;
                    }
                    v661[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_418;
                    }
                    v661[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_418;
                    }
                    v668 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    // goto LABEL_418;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_418;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_418;
                    }
                    v659.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    // goto LABEL_418;
                    if (Class.class == 0) {
                        // goto LABEL_418;
                    }
                    v673 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_418;
                    }
                    v673[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_418;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_418;
                    }
                    v673[1] = Long.TYPE;
                    v673[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_418;
                    }
                    v682 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_418;
                    }
                    v684 = new Object[3];
                    v684[0] = v659;
                    v684[1] = "o";
                    v684[2] = v682;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_418;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_418;
                    }
                    v713 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_418;
                    }
                    v713 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    v690 = NewGlobalRef(v713);
                    v713 = sub_46EF4360ED20(a1, 5671, v690);
                }
                if (Object.class == 0) {
                    // goto LABEL_418;
                }
                v647 = new Object[3];
                v647[0] = v327;
                if (Long.class == 0) {
                    // goto LABEL_418;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_418;
                }
                v652 = Long.valueOf();
                v647[1] = v652;
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                v653 = Long.valueOf();
                v647[2] = v653;
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_418;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_418;
                }
                v657 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (v657 == 0) {
                    // goto LABEL_417;
                    // goto LABEL_418;
                }
                // goto LABEL_414;
            }
            // label LABEL_279:
            if (Object.class == 0) {
                // goto LABEL_508;
            }
            // goto LABEL_508;
            if (0 == 0) {
                // goto LABEL_506;
            }
            0[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_508;
            }
            if (v47 == 0) {
                // goto LABEL_506;
            }
            v47[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_508;
            }
            if (Long.class == 0) {
                // goto LABEL_508;
            }
            if (Long.class == 0) {
                // goto LABEL_508;
            }
            v283 = env;
            if (Long.valueOf == 0) {
                v488 = NativeSupport.raw(a1);
                // goto LABEL_509;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_508;
            }
            v284 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            v737[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_508;
            }
            if (xO.class == 0) {
                // goto LABEL_508;
            }
            if (self.f == 0) {
                // goto LABEL_508;
            }
            if (v657 == 0) {
                // label LABEL_506:
                v487 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_508:
                    v488 = NativeSupport.exceptionOccurred();
                } else {
                    v488 = NativeSupport.raw(a1);
                }
                // label LABEL_509:
                v386 = env;
                if (Pl.class == 0) {
                    // goto LABEL_702;
                }
                if ((NativeSupport.raw(a1, v488, Pl.class)) == 0) {
                    // goto LABEL_703;
                }
                if (((int)(NativeSupport.raw(5673, v713))) != 0) {
                    // label LABEL_512:
                    v492 = env;
                    v493 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v493[0] = v488;
                    v499 = Long.valueOf();
                    v493[1] = v499;
                    v500 = Long.valueOf();
                    v493[2] = v500;
                    v504 = InternalUtil.invokeSpread();
                    if (v504 != 0) {
                        Throw();
                        // goto LABEL_528;
                    }
                    v693 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_528;
                    v507 = NativeSupport.raw(a1);
                    // label LABEL_607:
                    v386 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_702;
                    }
                    if ((NativeSupport.raw(a1, v507, Pl.class)) == 0) {
                        // goto LABEL_703;
                    }
                    // label LABEL_610:
                    if (((int)(NativeSupport.raw(5676, v713))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_418;
                        }
                        if (lookup == 0) {
                            // goto LABEL_418;
                        }
                        v610 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_418;
                        }
                        // goto LABEL_418;
                        if (Class.class == 0) {
                            // goto LABEL_418;
                        }
                        v612 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_418;
                        }
                        v612[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_418;
                        }
                        v612[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_418;
                        }
                        v612[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_418;
                        }
                        v619 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_418;
                        }
                        // goto LABEL_418;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_418;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_418;
                        }
                        v610.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_418;
                        }
                        // goto LABEL_418;
                        if (Class.class == 0) {
                            // goto LABEL_418;
                        }
                        v624 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_418;
                        }
                        v624[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_418;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_418;
                        }
                        v624[1] = Long.TYPE;
                        v624[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_418;
                        }
                        v633 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_418;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_418;
                        }
                        v635 = new Object[3];
                        v635[0] = v610;
                        v635[1] = "o";
                        v635[2] = v633;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_418;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_418;
                        }
                        v713 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_418;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_418;
                        }
                        v713 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_418;
                        }
                        v641 = NewGlobalRef(v713);
                        v713 = sub_46EF4360ED20(a1, 5676, v641);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_418;
                    }
                    v598 = new Object[3];
                    v598[0] = v507;
                    if (Long.class == 0) {
                        // goto LABEL_418;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_418;
                    }
                    v603 = Long.valueOf();
                    v598[1] = v603;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    v604 = Long.valueOf();
                    v598[2] = v604;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_418;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_418;
                    }
                    v608 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    if (v608 == 0) {
                        // goto LABEL_417;
                        // goto LABEL_418;
                    }
                    // label LABEL_414:
                    v399 = env;
                    // label LABEL_704:
                    NativeSupport.raw(a1);
                    // goto LABEL_418;
                    // label LABEL_528:
                    v507 = NativeSupport.exceptionOccurred();
                    // goto LABEL_607;
                    // label LABEL_606:
                    v507 = NativeSupport.raw(a1);
                    // goto LABEL_607;
                }
                if (Object.class == 0) {
                    // goto LABEL_528;
                }
                if (lookup == 0) {
                    // goto LABEL_528;
                }
                v506 = Object.lookup();
                // goto LABEL_528;
                v492 = env;
                if (Class.class == 0) {
                    // goto LABEL_606;
                }
                v560 = NativeSupport.raw(a1, 3, Class.class, 0);
                v492 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_606;
                }
                NativeSupport.raw(a1, v560, 0, MethodHandles.Lookup.class);
                v492 = env;
                if (String.class == 0) {
                    // goto LABEL_606;
                }
                NativeSupport.raw(a1, v560, 1, String.class);
                v492 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_606;
                }
                NativeSupport.raw(a1, v560, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_528;
                }
                v567 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_528;
                }
                // goto LABEL_528;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_528;
                }
                v569 = env;
                if (self.findStatic == 0) {
                    v507 = NativeSupport.raw(a1);
                    // goto LABEL_607;
                }
                v707 = NativeSupport.raw(a1, "d");
                v721 = v506.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_528;
                }
                v575 = env;
                if (Class.class == 0) {
                    // goto LABEL_706;
                }
                v576 = NativeSupport.raw(a1, 3, Class.class, 0, v707, v567, MethodHandles.Lookup.class);
                v575 = env;
                if (Object.class == 0) {
                    // goto LABEL_706;
                }
                NativeSupport.raw(a1, v576, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_604;
                }
                v581 = env;
                if (Long.TYPE == 0) {
                    v594 = NativeSupport.raw(a1);
                    // goto LABEL_713;
                }
                v583 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v576[1] = v583;
                v576[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_604;
                }
                v586 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_604;
                }
                v575 = env;
                if (Object.class != 0) {
                    v588 = NativeSupport.raw(a1, 3, Object.class, 0, v576);
                    v588[0] = v506;
                    v588[1] = "o";
                    v588[2] = v586;
                    v713 = InternalUtil.invokeMethodHandle();
                    v713 = InternalUtil.spreadOf();
                    v696 = NewGlobalRef(v713);
                    v713 = sub_46EF4360ED20(a1, 5673, v696);
                    // goto LABEL_512;
                    // label LABEL_604:
                    v594 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_706:
                    v594 = NativeSupport.raw(a1);
                }
                // label LABEL_713:
                if ((v594 instanceof Pl) != 0) {
                    // goto LABEL_610;
                }
                // label LABEL_715:
                v399 = env;
                // goto LABEL_704;
                // label LABEL_605:
                NativeSupport.exceptionOccurred();
                // label LABEL_365:
                // goto LABEL_703;
            }
            v714 = v594.f(0xF72327BB30E4ED4C);
            if (NativeSupport.hasException()) {
                // goto LABEL_508;
            }
            if (1 < 0) {
                if (((int)v714) != 0) {
                    v714 = v714;
                    if (v714 == 0) {
                        // goto LABEL_418;
                    }
                }
                // label LABEL_176:
                v714 = v714;
            }
            if (v714 == 0) {
                v286 = v725 + 1;
                if (((int)(v725 + 1)) < 0x100) {
                    // goto LABEL_305;
                }
                // label LABEL_304:
                // goto LABEL_305;
            }
            v714 = __PAIR64__((int)(v15 >>> 32), 1);
            if (v15 >= 0) {
                // goto LABEL_418;
            }
            v60 = v725 + 1;
            if (((int)(v725 + 1)) >= 0x100) {
        }
        }
        if (((int)v714) == 0) {
            // goto LABEL_176;
        }
        if (Map.Entry.class == 0) {
            // goto LABEL_536;
        }
        if (self.getValue == 0) {
            // goto LABEL_536;
        }
        if (v714 != 0) {
            v714 = v714.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (rR.class == 0) {
                // goto LABEL_536;
            }
            if ((v714 instanceof rR) == 0) {
                // goto LABEL_534;
            }
            if (((int)(NativeSupport.raw(5663, v713))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_536;
                }
                if (lookup == 0) {
                    // goto LABEL_536;
                }
                v218 = Object.lookup();
                // goto LABEL_536;
                v220 = env;
                if (Class.class == 0) {
                    // goto LABEL_529;
                }
                v221 = NativeSupport.raw(a1, 3, Class.class, 0);
                v220 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_529;
                }
                NativeSupport.raw(a1, v221, 0, MethodHandles.Lookup.class);
                v220 = env;
                if (String.class == 0) {
                    // goto LABEL_529;
                }
                NativeSupport.raw(a1, v221, 1, String.class);
                v220 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_529;
                }
                NativeSupport.raw(a1, v221, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_536;
                }
                v228 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                // goto LABEL_536;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_536;
                }
                v230 = env;
                if (self.findStatic == 0) {
                    v508 = NativeSupport.raw(a1);
                    // goto LABEL_537;
                }
                NativeSupport.raw(a1, "d");
                v723 = v218.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_536;
                }
                v237 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_579;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v220 = env;
                // label LABEL_529:
                v508 = NativeSupport.raw(a1);
                // goto LABEL_537;
                NativeSupport.raw(a1, v239, 0, v240);
                if (Long.class == 0) {
                    // goto LABEL_536;
                }
                v237 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_579;
                }
                v245 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v239[1] = v245;
                v239[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_536;
                }
                v248 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                v220 = env;
                if (Object.class == 0) {
                    // goto LABEL_529;
                }
                v250 = NativeSupport.raw(a1, 3, Object.class, 0, v239, v228);
                v250[0] = v218;
                v250[1] = "\u00e7";
                v250[2] = v248;
                if (InternalUtil.class == 0) {
                    // goto LABEL_536;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_536;
                }
                v713 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_536;
                }
                v713 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                v256 = NewGlobalRef(v713);
                v713 = sub_46EF4360ED20(a1, 5663, v256);
            }
            v220 = env;
            if (Object.class == 0) {
                // goto LABEL_529;
            }
            v258 = NativeSupport.raw(a1, 3, Object.class, 0);
            v258[0] = v714;
            if (Long.class == 0) {
                // goto LABEL_536;
            }
            if (Long.class == 0) {
                // goto LABEL_536;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_536;
            }
            v264 = Long.valueOf();
            v258[1] = v264;
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            v265 = Long.valueOf();
            v258[2] = v265;
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_536;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_536;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_536;
            }
            v269 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (Boolean.class == 0) {
                // goto LABEL_536;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_536;
            }
            v714 = (int)(v269.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            // goto LABEL_265;
        }
        // label LABEL_534:
        v237 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_536:
            v508 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_579:
            v508 = NativeSupport.raw(a1);
        }
        // label LABEL_537:
        v441 = env;
        if (Pl.class == 0) {
            // goto LABEL_669;
        }
        if ((NativeSupport.raw(a1, v508, Pl.class)) == 0) {
            // goto LABEL_377;
        }
        if (((int)(NativeSupport.raw(5665, v713))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            if (lookup == 0) {
                // goto LABEL_418;
            }
            v527 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            // goto LABEL_418;
            if (Class.class == 0) {
                // goto LABEL_418;
            }
            v529 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_418;
            }
            v529[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_418;
            }
            v529[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_418;
            }
            v529[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_418;
            }
            v536 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            // goto LABEL_418;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_418;
            }
            if (self.findStatic == 0) {
                // goto LABEL_418;
            }
            v527.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            // goto LABEL_418;
            if (Class.class == 0) {
                // goto LABEL_418;
            }
            v541 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            v541[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_418;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_418;
            }
            v541[1] = Long.TYPE;
            v541[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_418;
            }
            v550 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            v552 = new Object[3];
            v552[0] = v527;
            v552[1] = "o";
            v552[2] = v550;
            if (InternalUtil.class == 0) {
                // goto LABEL_418;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_418;
            }
            v713 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_418;
            }
            v713 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            v558 = NewGlobalRef(v713);
            v713 = sub_46EF4360ED20(a1, 5665, v558);
        }
        v515 = new Object[3];
        v515[0] = v508;
        v520 = Long.valueOf();
        v515[1] = v520;
        v521 = Long.valueOf();
        v515[2] = v521;
        v525 = InternalUtil.invokeSpread();
        if (v525 != 0) {
            Throw();
        } else {
            // goto LABEL_417;
        }
        // label LABEL_418:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42a70630  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean f(Object[] arg0) {
            byte v8;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v37;
            long v42;
            long v43;
            long v47;
            long v56;
            long v58;
            long v65;
            long v72;
            long v80;
            long v82;
            long v88;
            long v91;
            long v92;
            long v98;
            long v99;
            long v103;
            long v105;
            long v110;
            long v111;
            long v115;
            long v122;
            long v123;
            long v129;
            long v130;
            long v134;
            long v135;
            long v138;
            byte v140;
            long v152;
            long v157;
            long v158;
            long v163;
            long v164;
            long v166;
            long v167;
            long v170;
            long v172;
            long v177;
            long v178;
            long v182;
            long v184;
            long v186;
            long v193;
            long v198;
            long v207;
            long v209;
            long v215;
            long v218;
            long v220;
            long v226;
            long v231;
            long v237;
            long v240;
            long v242;
            long v248;
            long v250;
            long v252;
            long v259;
            long v263;
            long v266;
            long v272;
            long v275;
            long v277;
            long v283;
            long v285;
            long v291;
            long v295;
            long v298;
            long v302;
            long v305;
            long v308;
            long v310;
            long v316;
            long v320;
            long v321;
            long v327;
            long v328;
            long v332;
            long v334;
            long v335;
            long v337;
            long v344;
            long v346;
            long v352;
            long v353;
            long v358;
            long v360;
            long v363;
            long v364;
            long v367;
            long v372;
            long v373;
            long v377;
            long v378;
            long v382;
            long v384;
            long v391;
            long v396;
            long v405;
            long v407;
            long v413;
            long v418;
            long v424;
            long v426;
            long v429;
            long v431;
            long v437;
            long v442;
            long v450;
            long v452;
            long v458;
            long v460;
            long v462;
            long v469;
            long v477;
            long v486;
            long v488;
            long v494;
            long v496;
            long v502;
            long v508;
            long v509;
            long v510;
            long v518;
            long v519;
            long v521;
            long v522;
            long v523;

        if (arg0 == 0) {
            // goto LABEL_362;
        }
        if (arg0.length <= 0) {
            // goto LABEL_169;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_54:
            // goto LABEL_363;
        }
        if (arg0[0] == 0) {
            // goto LABEL_362;
        }
        v519 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_362;
        }
        if ((2 >= arg0.length) || (2 < 0)) {
            // label LABEL_169:
            // goto LABEL_363;
        }
        if ((arg0[2] instanceof CFZ) == 0) {
            // goto LABEL_54;
        }
        v19 = xO.b ^ v519;
        if (((int)(NativeSupport.raw(5683, v521))) == 0) {
            v56 = Object.lookup();
            return false;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            v56.findStatic();
            v72 = new Class[2];
            v72[0] = Long.TYPE;
            v72[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v56;
            v82[1] = "o";
            v82[2] = v80;
            v521 = InternalUtil.invokeMethodHandle();
            v521 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v521);
            v521 = sub_46EF4360ED20(a1, 5683, v88);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v518 = v31.intValue();
        v519 = 0;
        if (((int)v518) != 0) {
            // goto LABEL_30;
        }
        if (CFZ.class == 0) {
            // goto LABEL_176;
        }
        if (self.Wq == 0) {
            // goto LABEL_176;
        }
        if (arg0[2] == 0) {
            v166 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_275:
                v167 = NativeSupport.raw(a1);
                // goto LABEL_177;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_176:
            v167 = NativeSupport.exceptionOccurred();
            // goto LABEL_177;
        }
        v518 = arg0[2].Wq();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        2 = v19;
        if (((int)(NativeSupport.raw(5684, v521))) != 0) {
            // goto LABEL_88;
        }
        if (Object.class == 0) {
            // goto LABEL_176;
        }
        if (lookup == 0) {
            // goto LABEL_176;
        }
        v250 = Object.lookup();
        // goto LABEL_176;
        v91 = env;
        if (Class.class == 0) {
            // goto LABEL_325;
        }
        v252 = NativeSupport.raw(a1, 3, Class.class, 0);
        v91 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_325;
        }
        NativeSupport.raw(a1, v252, 0, MethodHandles.Lookup.class);
        v91 = env;
        if (String.class == 0) {
            // goto LABEL_325;
        }
        NativeSupport.raw(a1, v252, 1, String.class);
        v91 = env;
        if (MethodType.class == 0) {
            // goto LABEL_325;
        }
        NativeSupport.raw(a1, v252, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_176;
        }
        v259 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (xO.class == 0) {
            // goto LABEL_176;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_176;
        }
        v263 = env;
        if (self.findStatic == 0) {
            v167 = NativeSupport.raw(a1);
            // label LABEL_177:
            v170 = env;
            if ((NativeSupport.raw(a1, v167, Pl.class)) != 0) {
                2 = v19;
                if (((int)(NativeSupport.raw(5686, v521))) == 0) {
                    v184 = Object.lookup();
                    return false;
                    v186 = new Class[3];
                    v186[0] = MethodHandles.Lookup.class;
                    v186[1] = String.class;
                    v186[2] = MethodType.class;
                    v193 = MethodType.methodType();
                    return false;
                    v184.findStatic();
                    return false;
                    v198 = new Class[3];
                    v198[0] = Object.class;
                    v198[1] = Long.TYPE;
                    v198[2] = Long.TYPE;
                    v207 = MethodType.methodType();
                    v209 = new Object[3];
                    v209[0] = v184;
                    v209[1] = "o";
                    v209[2] = v207;
                    v521 = InternalUtil.invokeMethodHandle();
                    v521 = InternalUtil.spreadOf();
                    v215 = NewGlobalRef(v521);
                    v521 = sub_46EF4360ED20(a1, 5686, v215);
                }
                v172 = new Object[3];
                v172[0] = v167;
                v177 = Long.valueOf();
                v172[1] = v177;
                v178 = Long.valueOf();
                v172[2] = v178;
                v182 = InternalUtil.invokeSpread();
                // label LABEL_360:
                if (v182 != 0) {
                    v378 = env;
                    // label LABEL_368:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_362:
                // label LABEL_363:
                return false;
            }
            // goto LABEL_367;
            // goto LABEL_366;
        }
        v508 = NativeSupport.raw(a1, "d");
        v522 = v250.findStatic();
        // goto LABEL_176;
        v91 = env;
        if (Class.class == 0) {
            // label LABEL_325:
            v167 = NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        v266 = NativeSupport.raw(a1, 2, Class.class, 0, v508, v259);
        if (Long.class == 0) {
            // goto LABEL_176;
        }
        v166 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_275;
        }
        v272 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v266[0] = v272;
        v266[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_176;
        }
        v275 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        v91 = env;
        if (Object.class == 0) {
            // goto LABEL_325;
        }
        v277 = NativeSupport.raw(a1, 3, Object.class, 0, v266);
        v277[0] = v250;
        v277[1] = "V";
        v277[2] = v275;
        if (InternalUtil.class == 0) {
            // goto LABEL_176;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_176;
        }
        v521 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_176;
        }
        v521 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        v283 = NewGlobalRef(v521);
        v521 = sub_46EF4360ED20(a1, 5684, v283);
        // label LABEL_88:
        v91 = env;
        if (Object.class == 0) {
            // goto LABEL_325;
        }
        v92 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_176;
        }
        if (Long.class == 0) {
            // goto LABEL_176;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_176;
        }
        v98 = Long.valueOf();
        v92[0] = v98;
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        v99 = Long.valueOf();
        v92[1] = v99;
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_176;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_176;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_176;
        }
        v103 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (v182 != v103) {
            // goto LABEL_119;
        }
        if (((int)(NativeSupport.raw(5688, v521))) == 0) {
            v429 = Object.lookup();
            return false;
            v431 = new Class[3];
            v431[0] = MethodHandles.Lookup.class;
            v431[1] = String.class;
            v431[2] = MethodType.class;
            v437 = MethodType.methodType();
            return false;
            v523 = v429.findStatic();
            v442 = new Class[2];
            v442[0] = Long.TYPE;
            v442[1] = Long.TYPE;
            v450 = MethodType.methodType();
            v452 = new Object[3];
            v452[0] = v429;
            v452[1] = "o";
            v452[2] = v450;
            v521 = InternalUtil.invokeMethodHandle();
            v521 = InternalUtil.spreadOf();
            v458 = NewGlobalRef(v521);
            v521 = sub_46EF4360ED20(a1, 5688, v458);
        }
        v105 = new Object[2];
        v110 = Long.valueOf();
        v105[0] = v110;
        v111 = Long.valueOf();
        v105[1] = v111;
        v115 = InternalUtil.invokeSpread();
        if (v115 == 0) {
            // goto LABEL_362;
        }
        v518 = v115.W(&Lf.T);
        // label LABEL_30:
        v518 = v518;
        2 = 0xDFA71B4FD9A191F2;
        if (v19 < 0xDFA71B4FD9A191F3) {
            // goto LABEL_32;
        }
        if (v518 == 0) {
            // label LABEL_135:
            v519 = v518;
            // goto LABEL_138;
        }
        // label LABEL_119:
        if (((int)(NativeSupport.raw(5689, v521))) != 0) {
            // goto LABEL_120;
        }
        if (Object.class == 0) {
            // goto LABEL_173;
        }
        if (lookup == 0) {
            // goto LABEL_173;
        }
        v163 = Object.lookup();
        // goto LABEL_173;
        v122 = env;
        if (Class.class == 0) {
            // goto LABEL_300;
        }
        v285 = NativeSupport.raw(a1, 3, Class.class, 0);
        v122 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_300;
        }
        NativeSupport.raw(a1, v285, 0, MethodHandles.Lookup.class);
        v122 = env;
        if (String.class == 0) {
            // goto LABEL_300;
        }
        NativeSupport.raw(a1, v285, 1, String.class);
        v122 = env;
        if (MethodType.class == 0) {
            // goto LABEL_300;
        }
        NativeSupport.raw(a1, v285, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_173;
        }
        v291 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (xO.class == 0) {
            // goto LABEL_173;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_173;
        }
        v295 = env;
        if (self.findStatic == 0) {
            v164 = NativeSupport.raw(a1);
            // goto LABEL_301;
        }
        v509 = NativeSupport.raw(a1, "d");
        v523 = v163.findStatic();
        // goto LABEL_173;
        v122 = env;
        if (Class.class == 0) {
            // goto LABEL_300;
        }
        v298 = NativeSupport.raw(a1, 2, Class.class, 0, v509, v291);
        if (Long.class == 0) {
            // label LABEL_173:
            v164 = NativeSupport.exceptionOccurred();
            // goto LABEL_301;
        }
        v302 = env;
        if (Long.TYPE == 0) {
            v164 = NativeSupport.raw(a1);
            // label LABEL_301:
            v138 = env;
            if ((NativeSupport.raw(a1, v164, Pl.class)) == 0) {
                if ((v164 instanceof Pl) != 0) {
                    // label LABEL_349:
                    // label LABEL_350:
                    2 = v19;
                    if (((int)(NativeSupport.raw(5696, v521))) == 0) {
                        v382 = Object.lookup();
                        return false;
                        v384 = new Class[3];
                        v384[0] = MethodHandles.Lookup.class;
                        v384[1] = String.class;
                        v384[2] = MethodType.class;
                        v391 = MethodType.methodType();
                        return false;
                        v382.findStatic();
                        return false;
                        v396 = new Class[3];
                        v396[0] = Object.class;
                        v396[1] = Long.TYPE;
                        v396[2] = Long.TYPE;
                        v405 = MethodType.methodType();
                        v407 = new Object[3];
                        v407[0] = v382;
                        v407[1] = "o";
                        v407[2] = v405;
                        v521 = InternalUtil.invokeMethodHandle();
                        v521 = InternalUtil.spreadOf();
                        v413 = NewGlobalRef(v521);
                        v521 = sub_46EF4360ED20(a1, 5696, v413);
                    }
                    v367 = new Object[3];
                    v367[0] = v164;
                    v372 = Long.valueOf();
                    v367[1] = v372;
                    v373 = Long.valueOf();
                    v367[2] = v373;
                    v377 = InternalUtil.invokeSpread();
                    // goto LABEL_360;
                }
                // label LABEL_367:
                v378 = env;
                // goto LABEL_368;
            }
            // label LABEL_303:
            2 = v19;
            if (((int)(NativeSupport.raw(5694, v521))) != 0) {
                // goto LABEL_304;
            }
            if (Object.class == 0) {
                // goto LABEL_324;
            }
            if (lookup == 0) {
                // goto LABEL_324;
            }
            v334 = Object.lookup();
            // goto LABEL_324;
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_345;
            }
            v337 = NativeSupport.raw(a1, 3, Class.class, 0);
            v320 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, v337, 0, MethodHandles.Lookup.class);
            v320 = env;
            if (String.class == 0) {
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, v337, 1, String.class);
            v320 = env;
            if (MethodType.class == 0) {
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, v337, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_324;
            }
            v344 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_324;
            }
            // goto LABEL_324;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_324;
            }
            v346 = env;
            if (self.findStatic == 0) {
                v335 = NativeSupport.raw(a1);
                // goto LABEL_346;
            }
            v510 = NativeSupport.raw(a1, "d");
            v334.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_324;
            }
            v352 = env;
            v353 = NativeSupport.raw(a1, 3, Class.class, 0, v510, v344);
            v352 = env;
            NativeSupport.raw(a1, v353, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_344;
            }
            v358 = env;
            if (Long.TYPE == 0) {
                v364 = NativeSupport.raw(a1);
                // goto LABEL_498;
            }
            v360 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v353[1] = v360;
            v353[2] = Long.TYPE;
            // label LABEL_344:
            // label LABEL_498:
            if ((v364 instanceof Pl) == 0) {
                v378 = env;
                // goto LABEL_368;
            }
            // goto LABEL_350;
            v352 = env;
            v496 = NativeSupport.raw(a1, 3, Object.class, 0, v353);
            v496[0] = v334;
            v496[1] = "o";
            v496[2] = v363;
            v521 = InternalUtil.invokeMethodHandle();
            v521 = InternalUtil.spreadOf();
            v502 = NewGlobalRef(v521);
            v521 = sub_46EF4360ED20(a1, 5694, v502);
            // label LABEL_304:
            v320 = env;
            v321 = NativeSupport.raw(a1, 3, Object.class, 0);
            v321[0] = v364;
            if (Long.class == 0) {
                // goto LABEL_324;
            }
            if (Long.class == 0) {
                // goto LABEL_324;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_324;
            }
            v327 = Long.valueOf();
            v321[1] = v327;
            if (NativeSupport.hasException()) {
                // goto LABEL_324;
            }
            v328 = Long.valueOf();
            v321[2] = v328;
            if (NativeSupport.hasException()) {
                // goto LABEL_324;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_324;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_324;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_324;
            }
            v332 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_324;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_324;
            }
            if (v332 != 0) {
                Throw();
                // label LABEL_324:
                v335 = NativeSupport.exceptionOccurred();
                // goto LABEL_346;
            }
            v426 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_324;
            v335 = NativeSupport.raw(a1);
            // label LABEL_346:
            v170 = env;
            v140 = NativeSupport.raw(a1, v335, Pl.class);
            // label LABEL_348:
            if (v140 != 0) {
                // goto LABEL_349;
            }
            // goto LABEL_367;
            // label LABEL_366:
            NativeSupport.raw(a1);
            // goto LABEL_367;
            // label LABEL_345:
            v335 = NativeSupport.raw(a1);
            // goto LABEL_346;
            // goto LABEL_344;
            v364 = NativeSupport.raw(a1);
            // goto LABEL_498;
            NativeSupport.exceptionOccurred();
            // label LABEL_318:
            // goto LABEL_367;
            // label LABEL_317:
            NativeSupport.raw(a1);
            // goto LABEL_318;
        }
        v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v298[0] = v305;
        v298[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_173;
        }
        v308 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v122 = env;
        if (Object.class == 0) {
            // goto LABEL_300;
        }
        v310 = NativeSupport.raw(a1, 3, Object.class, 0, v298);
        v310[0] = v163;
        v310[1] = "o";
        v310[2] = v308;
        if (InternalUtil.class == 0) {
            // goto LABEL_173;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_173;
        }
        v521 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_173;
        }
        v521 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v316 = NewGlobalRef(v521);
        v521 = sub_46EF4360ED20(a1, 5689, v316);
        // label LABEL_120:
        v122 = env;
        if (Object.class == 0) {
            // label LABEL_300:
            v164 = NativeSupport.raw(a1);
            // goto LABEL_301;
        }
        v123 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_173;
        }
        if (Long.class == 0) {
            // goto LABEL_173;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_173;
        }
        v129 = Long.valueOf();
        v123[0] = v129;
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v130 = Long.valueOf();
        v123[1] = v130;
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_173;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_173;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_173;
        }
        v134 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        2 = arg0[2];
        if (CFZ.class == 0) {
            // goto LABEL_131;
        }
        if (self.zB == 0) {
            // goto LABEL_131;
        }
        if (2 == 0) {
            // goto LABEL_419;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        if (CFG.class == 0) {
            // goto LABEL_131;
        }
        if (CFG.class == 0) {
            // goto LABEL_131;
        }
        v418 = env;
        if (CFG.Q == 0) {
            v135 = NativeSupport.raw(a1);
            // goto LABEL_132;
        }
        v519 = NativeSupport.raw(a1, CFG.class, CFG.Q, self);
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        if (NR.class == 0) {
            // goto LABEL_131;
        }
        if (self.w == 0) {
            // goto LABEL_131;
        }
        if (v519 == 0) {
            // goto LABEL_419;
        }
        v519 = v519.w(1);
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        if (self.d == 0) {
            // goto LABEL_131;
        }
        if (v519 == 0) {
            // goto LABEL_419;
        }
        v519 = v519.d();
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        if (jE.class == 0) {
            // goto LABEL_131;
        }
        if (self.W == 0) {
            // goto LABEL_131;
        }
        if (v134 == 0) {
            // label LABEL_419:
            v424 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_131;
            v135 = NativeSupport.raw(a1);
            // label LABEL_132:
            v138 = env;
            if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
                v140 = v135 instanceof Pl;
                // goto LABEL_348;
            }
            // goto LABEL_303;
            // goto LABEL_317;
        }
        v518 = v134.W(v519);
        if (NativeSupport.hasException()) {
            // label LABEL_131:
            v135 = NativeSupport.exceptionOccurred();
            // goto LABEL_132;
        }
        // label LABEL_32:
        1 = 0;
        if (v19 >= 0) {
            if (v518 != 0) {
                return false;
            }
            if (((int)v518) != 0) {
                if (((int)(NativeSupport.raw(5698, v521))) == 0) {
                    v218 = Object.lookup();
                    return false;
                    v220 = new Class[3];
                    v220[0] = MethodHandles.Lookup.class;
                    v220[1] = String.class;
                    v220[2] = MethodType.class;
                    v226 = MethodType.methodType();
                    return false;
                    v522 = v218.findStatic();
                    return false;
                    v231 = new Class[2];
                    v237 = GetStaticObjectField(Long.class);
                    v231[0] = v237;
                    v231[1] = Long.TYPE;
                    v240 = MethodType.methodType();
                    v242 = new Object[3];
                    v242[0] = v218;
                    v242[1] = "o";
                    v242[2] = v240;
                    v521 = InternalUtil.invokeMethodHandle();
                    v521 = InternalUtil.spreadOf();
                    v248 = NewGlobalRef(v521);
                    v521 = sub_46EF4360ED20(a1, 5698, v248);
                }
                v37 = new Object[2];
                v42 = Long.valueOf();
                v37[0] = v42;
                v43 = Long.valueOf();
                v37[1] = v43;
                v47 = InternalUtil.invokeSpread();
                if (v47 == 0) {
                    // goto LABEL_362;
                }
                v518 = v47.W(&Lf.A);
            }
            // goto LABEL_135;
        }
        v519 = v518;
        if (v518 != 0) {
            return false;
        }
        // label LABEL_138:
        if (v518 == 0) {
            return false;
        }
        if (self == 0) {
        }
        if ((1 >= arg0.length) || (1 < 0)) {
            // goto LABEL_169;
        }
        1 = System.currentTimeMillis();
        1 = Long.valueOf(1);
        if (self.l == 0) {
            // goto LABEL_362;
        }
        v518 = self.l.put(arg0[1]);
        1 = v19;
        if (((int)(NativeSupport.raw(5703, v521))) == 0) {
            v460 = Object.lookup();
            return false;
            v462 = new Class[3];
            v462[0] = MethodHandles.Lookup.class;
            v462[1] = String.class;
            v462[2] = MethodType.class;
            v469 = MethodType.methodType();
            return false;
            v460.findStatic();
            v477 = new Class[3];
            v477[0] = Object.class;
            v477[1] = Long.TYPE;
            v477[2] = Long.TYPE;
            v486 = MethodType.methodType();
            v488 = new Object[3];
            v488[0] = v460;
            v488[1] = "\u00e7";
            v488[2] = v486;
            v521 = InternalUtil.invokeMethodHandle();
            v521 = InternalUtil.spreadOf();
            v494 = NewGlobalRef(v521);
            v521 = sub_46EF4360ED20(a1, 5703, v494);
        }
        v152 = new Object[3];
        v152[0] = self.v;
        v157 = Long.valueOf();
        v152[1] = v157;
        v158 = Long.valueOf();
        v152[2] = v158;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42a76480  (([Ljava/lang/Object;)La/CFZ;)
    // lift confidence: low
    private CFZ G(Object[] arg0) {
            byte v12;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v31;
            long v33;
            long v35;
            long v41;
            long v42;
            long v46;
            long v48;
            long v49;
            long v55;
            long v56;
            long v60;
            long v62;
            long v65;
            long v66;
            long v68;
            long v70;
            long v71;
            long v78;
            long v83;
            long v87;
            long v89;
            long v92;
            long v94;
            long v100;
            long v102;
            long v108;
            long v109;
            long v113;
            long v118;
            long v119;
            long v122;
            long v123;
            long v126;
            long v128;
            long v133;
            long v134;
            long v138;
            long v139;
            long v142;
            long v144;
            long v151;
            long v156;
            long v161;
            long v164;
            long v166;
            long v172;
            long v174;
            long v181;
            long v186;
            long v195;
            long v197;
            long v203;
            long v205;
            long v207;
            long v214;
            long v219;
            long v225;
            long v229;
            long v231;
            long v237;
            long v239;
            long v242;
            long v244;
            long v251;
            long v256;
            long v262;
            long v266;
            long v268;
            long v274;
            long v276;
            long v281;
            long v282;
            long v285;
            long v291;
            long v293;
            long v305;
            long v310;
            long v311;
            long v313;
            long v315;
            long v317;
            long v325;
            long v331;
            long v334;
            long v337;
            long v341;
            long v343;
            long v347;
            long v349;
            long v351;
            long v358;
            long v363;
            long v373;
            long v375;
            long v379;
            long v381;
            long v386;
            long v387;
            long v391;
            long v395;
            long v396;
            long v398;
            long v400;
            long v401;
            long v408;
            long v415;
            long v417;
            long v418;
            long v423;
            long v426;
            long v428;
            long v434;
            long v436;
            long v442;
            long v443;
            long v447;
            long v450;
            long v452;
            long v459;
            long v464;
            long v469;
            long v472;
            long v474;
            long v480;
            long v482;
            long v488;
            long v489;
            long v493;
            long v498;
            long v500;
            long v507;
            long v512;
            long v520;
            long v522;
            long v528;
            long v529;
            long v535;
            long v537;
            long v544;
            long v549;
            long v558;
            long v560;
            long v566;
            long v568;
            long v573;
            long v574;
            long v578;
            long v581;
            long v582;
            long v584;
            long v586;
            long v589;
            long v595;
            long v601;
            long v602;
            long v603;
            long v604;
            long v607;
            long v611;
            long v612;

        v604 = 1;
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_519;
        }
        if ((arg0[1] instanceof CN2) == 0) {
            // label LABEL_439:
            // goto LABEL_440;
        }
        v604 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // label LABEL_440:
            // goto LABEL_519;
        }
        if (arg0[0] == 0) {
            // goto LABEL_518;
        }
        v603 = arg0[0].longValue();
        v19 = xO.b ^ v603;
        if (((int)(NativeSupport.raw(5681, v601))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_108;
            }
            if (lookup == 0) {
                // goto LABEL_108;
            }
            v118 = Object.lookup();
            // goto LABEL_108;
            v70 = env;
            if (Class.class == 0) {
                // goto LABEL_246;
            }
            v144 = NativeSupport.raw(a1, 3, Class.class, 0);
            v70 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_246;
            }
            NativeSupport.raw(a1, v144, 0, MethodHandles.Lookup.class);
            v70 = env;
            if (String.class == 0) {
                // goto LABEL_246;
            }
            NativeSupport.raw(a1, v144, 1, String.class);
            v70 = env;
            if (MethodType.class == 0) {
                // goto LABEL_246;
            }
            NativeSupport.raw(a1, v144, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_108;
            }
            v151 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            // goto LABEL_108;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_108;
            }
            v65 = env;
            if (self.findStatic == 0) {
                // goto LABEL_247;
            }
            v582 = NativeSupport.raw(a1, "d");
            v607 = v118.findStatic();
            // goto LABEL_108;
            v70 = env;
            if (Class.class == 0) {
                // goto LABEL_246;
            }
            v156 = NativeSupport.raw(a1, 2, Class.class, 0, v582, v151);
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            v87 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_472;
            }
            v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v156[0] = v161;
            v156[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_108;
            }
            v164 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v70 = env;
            if (Object.class == 0) {
                // goto LABEL_246;
            }
            v166 = NativeSupport.raw(a1, 3, Object.class, 0, v156);
            v166[0] = v118;
            v166[1] = "V";
            v166[2] = v164;
            if (InternalUtil.class == 0) {
                // goto LABEL_108;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_108;
            }
            v601 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_108;
            }
            v601 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v172 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 5681, v172);
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_115;
        }
        v22 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_112;
        }
        v28 = Long.valueOf();
        v22[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v29 = Long.valueOf();
        v22[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        // label LABEL_112:
        v123 = NativeSupport.exceptionOccurred();
        // goto LABEL_116;
        v33 = v31.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (((int)(NativeSupport.raw(5682, v601))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_108;
            }
            if (lookup == 0) {
                // goto LABEL_108;
            }
            v205 = Object.lookup();
            // goto LABEL_108;
            v70 = env;
            if (Class.class == 0) {
                // goto LABEL_246;
            }
            v207 = NativeSupport.raw(a1, 3, Class.class, 0);
            v70 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_246;
            }
            NativeSupport.raw(a1, v207, 0, MethodHandles.Lookup.class);
            v70 = env;
            if (String.class == 0) {
                // goto LABEL_246;
            }
            NativeSupport.raw(a1, v207, 1, String.class);
            v70 = env;
            if (MethodType.class == 0) {
                // goto LABEL_246;
            }
            NativeSupport.raw(a1, v207, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_108;
            }
            v214 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            // goto LABEL_108;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_108;
            }
            v65 = env;
            if (self.findStatic == 0) {
                // goto LABEL_247;
            }
            v584 = NativeSupport.raw(a1, "d");
            v205.findStatic();
            // goto LABEL_108;
            v70 = env;
            if (Class.class == 0) {
                // goto LABEL_246;
            }
            v219 = NativeSupport.raw(a1, 3, Class.class, 0, v584, v214);
            v70 = env;
            if (Object.class == 0) {
                // goto LABEL_246;
            }
            NativeSupport.raw(a1, v219, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            v87 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_472;
            }
            v225 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v219[1] = v225;
            v219[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_108;
            }
            v229 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v70 = env;
            if (Object.class == 0) {
                // goto LABEL_246;
            }
            v231 = NativeSupport.raw(a1, 3, Object.class, 0, v219);
            v231[0] = v205;
            v231[1] = "\u00e7";
            v231[2] = v229;
            if (InternalUtil.class == 0) {
                // goto LABEL_108;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_108;
            }
            v601 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_108;
            }
            v601 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v237 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 5682, v237);
        }
        v21 = env;
        if (Object.class == 0) {
            // label LABEL_115:
            v123 = NativeSupport.raw(a1);
            // label LABEL_116:
            v126 = env;
            if ((NativeSupport.raw(a1, v123, Pl.class)) != 0) {
                // goto LABEL_119;
            }
            // goto LABEL_523;
            // goto LABEL_522;
        }
        v35 = NativeSupport.raw(a1, 3, Object.class, 0, v22);
        v35[0] = v123;
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_112;
        }
        v41 = Long.valueOf();
        v35[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v42 = Long.valueOf();
        v35[2] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_112;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_214;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_214;
        }
        v46 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (((int)(NativeSupport.raw(5685, v601))) != 0) {
            // goto LABEL_41;
        }
        if (Object.class == 0) {
            // goto LABEL_108;
        }
        if (lookup == 0) {
            // goto LABEL_108;
        }
        v242 = Object.lookup();
        // goto LABEL_108;
        v70 = env;
        if (Class.class == 0) {
            // goto LABEL_246;
        }
        v244 = NativeSupport.raw(a1, 3, Class.class, 0);
        v70 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v244, 0, MethodHandles.Lookup.class);
        v70 = env;
        if (String.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v244, 1, String.class);
        v70 = env;
        if (MethodType.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v244, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_108;
        }
        v251 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        // goto LABEL_108;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_108;
        }
        v65 = env;
        if (self.findStatic == 0) {
            // goto LABEL_247;
        }
        v586 = NativeSupport.raw(a1, "d");
        v242.findStatic();
        // goto LABEL_108;
        v70 = env;
        if (Class.class == 0) {
            // goto LABEL_246;
        }
        v256 = NativeSupport.raw(a1, 3, Class.class, 0, v586, v251);
        v70 = env;
        if (Object.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v256, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_108:
            v119 = NativeSupport.exceptionOccurred();
            // goto LABEL_109;
        }
        v87 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_472;
        }
        v262 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v256[1] = v262;
        v256[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_108;
        }
        v266 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v70 = env;
        if (Object.class == 0) {
            // goto LABEL_246;
        }
        v268 = NativeSupport.raw(a1, 3, Object.class, 0, v256);
        v268[0] = v242;
        v268[1] = "\u00e7";
        v268[2] = v266;
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_108;
        }
        v601 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_108;
        }
        v601 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v274 = NewGlobalRef(v601);
        v601 = sub_46EF4360ED20(a1, 5685, v274);
        // label LABEL_41:
        v48 = env;
        if (Object.class == 0) {
            // label LABEL_248:
            v239 = NativeSupport.raw(a1);
            // label LABEL_215:
            v126 = env;
            if ((NativeSupport.raw(a1, v239, Pl.class)) != 0) {
                // goto LABEL_111;
            }
            // goto LABEL_523;
            // label LABEL_522:
            NativeSupport.raw(a1);
            // goto LABEL_523;
        }
        v49 = NativeSupport.raw(a1, 3, Object.class, 0, v35);
        v49[0] = v46;
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_214;
        }
        v55 = Long.valueOf();
        v49[1] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v56 = Long.valueOf();
        v49[2] = v56;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_214;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_214;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_214;
        }
        v60 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        // label LABEL_214:
        v239 = NativeSupport.exceptionOccurred();
        // goto LABEL_215;
        v48 = env;
        if (InternalUtil.h == 0) {
            // goto LABEL_248;
        }
        v602 = NativeSupport.raw(a1, v62, InternalUtil.h, v60);
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (((int)v602) == 0) {
            if (((int)(NativeSupport.raw(5691, v601))) == 0) {
                v498 = Object.lookup();
                return null;
                v500 = new Class[3];
                v500[0] = MethodHandles.Lookup.class;
                v500[1] = String.class;
                v500[2] = MethodType.class;
                v507 = MethodType.methodType();
                return null;
                v607 = v498.findStatic();
                return null;
                v512 = new Class[2];
                v512[0] = Long.TYPE;
                v512[1] = Long.TYPE;
                v520 = MethodType.methodType();
                v522 = new Object[3];
                v522[0] = v498;
                v522[1] = "o";
                v522[2] = v520;
                v601 = InternalUtil.invokeMethodHandle();
                v601 = InternalUtil.spreadOf();
                v528 = NewGlobalRef(v601);
                v601 = sub_46EF4360ED20(a1, 5691, v528);
            }
            v276 = new Object[2];
            v281 = Long.valueOf();
            v276[0] = v281;
            v282 = Long.valueOf();
            v276[1] = v282;
            v285 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(5692, v601))) == 0) {
                v612 = Object.lookup();
                v291 = env;
                NativeSupport.raw(a1, Boolean.class);
                v293 = new Class[1];
                v293[0] = Object.class;
                v611 = MethodType.methodType();
                v305 = new Class[2];
                v305[0] = CN2.class;
                v305[1] = Pg.class;
                v589 = (int)(((int)(v305 >>> 32)) >>> 32);
                v310 = MethodType.methodType();
                v589 = 6;
                v311 = MethodHandleNatives.linkMethodHandleConstant();
                v313 = new Class[1];
                v313[0] = Pg.class;
                v315 = MethodType.methodType();
                return null;
                v317 = new Class[6];
                v317[0] = MethodHandles.Lookup.class;
                v317[1] = String.class;
                v317[2] = MethodType.class;
                v317[3] = MethodType.class;
                v317[4] = MethodHandle.class;
                v317[5] = MethodType.class;
                v325 = MethodType.methodType();
                return null;
                v612.findStatic();
                return null;
                v331 = new Class[1];
                v331[0] = CN2.class;
                v334 = MethodType.methodType();
                v337 = new Object[6];
                v337[0] = v612;
                v337[1] = "test";
                v337[2] = v334;
                v337[3] = v611;
                v337[4] = v311;
                v337[5] = v315;
                v601 = InternalUtil.invokeMethodHandle();
                v601 = InternalUtil.spreadOf();
                v341 = NewGlobalRef(v601);
                v601 = sub_46EF4360ED20(a1, 5692, v341);
            }
            v343 = new Object[1];
            v343[0] = arg0[1];
            v347 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(5693, v601))) == 0) {
                v349 = Object.lookup();
                return null;
                v351 = new Class[3];
                v351[0] = MethodHandles.Lookup.class;
                v351[1] = String.class;
                v351[2] = MethodType.class;
                v358 = MethodType.methodType();
                return null;
                v607 = v349.findStatic();
                return null;
                v363 = new Class[4];
                v363[0] = Object.class;
                v363[1] = Object.class;
                v363[2] = Long.TYPE;
                v363[3] = Long.TYPE;
                v373 = MethodType.methodType();
                v375 = new Object[3];
                v375[0] = v349;
                v375[1] = "\u00e7";
                v375[2] = v373;
                v601 = InternalUtil.invokeMethodHandle();
                v601 = InternalUtil.spreadOf();
                v379 = NewGlobalRef(v601);
                v601 = sub_46EF4360ED20(a1, 5693, v379);
            }
            v381 = new Object[4];
            v381[0] = v285;
            v381[1] = v347;
            v386 = Long.valueOf();
            v381[2] = v386;
            v387 = Long.valueOf();
            v381[3] = v387;
            v391 = InternalUtil.invokeSpread();
            if ((v391 instanceof C01) != 0) {
                if (v391 == 0) {
                    return null;
                }
                v395 = env;
                if (CFZ.class == 0) {
                    // goto LABEL_468;
                }
                v396 = NativeSupport.raw(a1, CFZ.class);
                if (v396 == 0) {
                    // goto LABEL_475;
                }
                if (((int)(NativeSupport.raw(5695, v601))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_475;
                    }
                    if (lookup == 0) {
                        // goto LABEL_475;
                    }
                    v398 = Object.lookup();
                    // goto LABEL_475;
                    v400 = env;
                    if (Class.class == 0) {
                        // goto LABEL_469;
                    }
                    v401 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v400 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_469;
                    }
                    NativeSupport.raw(a1, v401, 0, MethodHandles.Lookup.class);
                    v400 = env;
                    if (String.class == 0) {
                        // goto LABEL_469;
                    }
                    NativeSupport.raw(a1, v401, 1, String.class);
                    v400 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_469;
                    }
                    NativeSupport.raw(a1, v401, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_475;
                    }
                    v408 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    // goto LABEL_475;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_475;
                    }
                    v395 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_468;
                    }
                    NativeSupport.raw(a1, "d");
                    v398.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_475;
                    }
                    v415 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_476;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v400 = env;
                    // label LABEL_469:
                    v529 = NativeSupport.raw(a1);
                    // goto LABEL_477;
                    NativeSupport.raw(a1, v417, 0, v418);
                    if (Long.class == 0) {
                        // goto LABEL_475;
                    }
                    v415 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_476;
                    }
                    v423 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v417[1] = v423;
                    v417[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_475;
                    }
                    v426 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    v400 = env;
                    if (Object.class == 0) {
                        // goto LABEL_469;
                    }
                    v428 = NativeSupport.raw(a1, 3, Object.class, 0, v417, v408);
                    v428[0] = v398;
                    v428[1] = "\u00e7";
                    v428[2] = v426;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_475;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_475;
                    }
                    v601 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_475;
                    }
                    v601 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    v434 = NewGlobalRef(v601);
                    v601 = sub_46EF4360ED20(a1, 5695, v434);
                }
                v400 = env;
                if (Object.class == 0) {
                    // goto LABEL_469;
                }
                v436 = NativeSupport.raw(a1, 3, Object.class, 0, v381);
                v436[0] = v391;
                if (Long.class == 0) {
                    // goto LABEL_475;
                }
                if (Long.class == 0) {
                    // goto LABEL_475;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_475;
                }
                v442 = Long.valueOf();
                v436[1] = v442;
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                v443 = Long.valueOf();
                v436[2] = v443;
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_475;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_475;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_475;
                }
                v447 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                if (Integer.class == 0) {
                    // goto LABEL_475;
                }
                if (self.intValue == 0) {
                    // goto LABEL_475;
                }
                v604 = v447.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                if (((int)(NativeSupport.raw(5697, v601))) != 0) {
                    // label LABEL_422:
                    v400 = env;
                    v482 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_475;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_475;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_475;
                    }
                    v488 = Long.valueOf();
                    v482[0] = v488;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    v489 = Long.valueOf();
                    v482[1] = v489;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_475;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_475;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_475;
                    }
                    v493 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    if (CFZ.class == 0) {
                        // goto LABEL_475;
                    }
                    if (CFZ.class == 0) {
                        // goto LABEL_475;
                    }
                    if (self. >= init>) {
                        // goto LABEL_475;
                    }
                    if (v396 != 0) {
                        super.<init>(v604);
                        return null;
                        // goto LABEL_475;
                    }
                    v415 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_475;
                    // label LABEL_476:
                    v529 = NativeSupport.raw(a1);
                    // label LABEL_477:
                    v126 = env;
                    if ((NativeSupport.raw(a1, v529, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(5700, v601))) == 0) {
                            v535 = Object.lookup();
                            return null;
                            v537 = new Class[3];
                            v537[0] = MethodHandles.Lookup.class;
                            v537[1] = String.class;
                            v537[2] = MethodType.class;
                            v544 = MethodType.methodType();
                            return null;
                            v535.findStatic();
                            return null;
                            v549 = new Class[3];
                            v549[0] = Object.class;
                            v549[1] = Long.TYPE;
                            v549[2] = Long.TYPE;
                            v558 = MethodType.methodType();
                            v560 = new Object[3];
                            v560[0] = v535;
                            v560[1] = "o";
                            v560[2] = v558;
                            v601 = InternalUtil.invokeMethodHandle();
                            v601 = InternalUtil.spreadOf();
                            v566 = NewGlobalRef(v601);
                            v601 = sub_46EF4360ED20(a1, 5700, v566);
                        }
                        v568 = new Object[3];
                        v568[0] = v529;
                        v573 = Long.valueOf();
                        v568[1] = v573;
                        v574 = Long.valueOf();
                        v568[2] = v574;
                        v578 = InternalUtil.invokeSpread();
                        if (v578 != 0) {
                            // label LABEL_130:
                            v139 = env;
                            // label LABEL_524:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // goto LABEL_518;
                    }
                    // label LABEL_523:
                    v139 = env;
                    // goto LABEL_524;
                    // goto LABEL_522;
                    // goto LABEL_469;
                }
                if (Object.class == 0) {
                    // goto LABEL_475;
                }
                if (lookup == 0) {
                    // goto LABEL_475;
                }
                v450 = Object.lookup();
                // goto LABEL_475;
                v400 = env;
                if (Class.class == 0) {
                    // goto LABEL_469;
                }
                v452 = NativeSupport.raw(a1, 3, Class.class, 0);
                v400 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_469;
                }
                NativeSupport.raw(a1, v452, 0, MethodHandles.Lookup.class);
                v400 = env;
                if (String.class == 0) {
                    // goto LABEL_469;
                }
                NativeSupport.raw(a1, v452, 1, String.class);
                v400 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_469;
                }
                NativeSupport.raw(a1, v452, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_475;
                }
                v459 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                // goto LABEL_475;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_475;
                }
                v395 = env;
                v595 = NativeSupport.raw(a1, "d");
                v450.findStatic();
                // goto LABEL_475;
                v400 = env;
                if (Class.class == 0) {
                    // goto LABEL_469;
                }
                v464 = NativeSupport.raw(a1, 2, Class.class, 0, v595, v459);
                v415 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_476;
                }
                v469 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v464[0] = v469;
                v464[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_475;
                }
                v472 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                v400 = env;
                if (Object.class == 0) {
                    // goto LABEL_469;
                }
                v474 = NativeSupport.raw(a1, 3, Object.class, 0, v464);
                v474[0] = v450;
                v474[1] = "V";
                v474[2] = v472;
                if (InternalUtil.class == 0) {
                    // goto LABEL_475;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_475;
                }
                v601 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_475;
                }
                v601 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_475;
                }
                v480 = NewGlobalRef(v601);
                v601 = sub_46EF4360ED20(a1, 5697, v480);
                // goto LABEL_422;
                // label LABEL_475:
                v529 = NativeSupport.exceptionOccurred();
                // goto LABEL_477;
                // label LABEL_468:
                v529 = NativeSupport.raw(a1);
                // goto LABEL_477;
            }
            // goto LABEL_439;
        }
        v65 = env;
        if (CFZ.class == 0) {
            // goto LABEL_247;
        }
        v66 = NativeSupport.raw(a1, CFZ.class);
        if (v66 == 0) {
            // goto LABEL_108;
        }
        v604 = -1;
        if (((int)(NativeSupport.raw(5687, v601))) != 0) {
            // label LABEL_87:
            v70 = env;
            v102 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_108;
            }
            v108 = Long.valueOf();
            v102[0] = v108;
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v109 = Long.valueOf();
            v102[1] = v109;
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
            v113 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (CFZ.class == 0) {
                // goto LABEL_108;
            }
            if (CFZ.class == 0) {
                // goto LABEL_108;
            }
            if (self. >= init>) {
                // goto LABEL_108;
            }
            if (v66 != 0) {
                super.<init>(v604);
                return null;
                // goto LABEL_108;
            }
            v87 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_108;
            // goto LABEL_472;
            // label LABEL_246:
            v119 = NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        if (Object.class == 0) {
            // goto LABEL_108;
        }
        if (lookup == 0) {
            // goto LABEL_108;
        }
        v68 = Object.lookup();
        // goto LABEL_108;
        v70 = env;
        if (Class.class == 0) {
            // goto LABEL_246;
        }
        v71 = NativeSupport.raw(a1, 3, Class.class, 0);
        v70 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
        v70 = env;
        if (String.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v71, 1, String.class);
        v70 = env;
        if (MethodType.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v71, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_108;
        }
        v78 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        // goto LABEL_108;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_108;
        }
        v65 = env;
        if (self.findStatic == 0) {
            // label LABEL_247:
            v119 = NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        v581 = NativeSupport.raw(a1, "d");
        v68.findStatic();
        // goto LABEL_108;
        v70 = env;
        if (Class.class == 0) {
            // goto LABEL_246;
        }
        v83 = NativeSupport.raw(a1, 2, Class.class, 0, v581, v78);
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        v87 = env;
        v89 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v83[0] = v89;
        v83[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_108;
        }
        v92 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v70 = env;
        if (Object.class == 0) {
            // goto LABEL_246;
        }
        v94 = NativeSupport.raw(a1, 3, Object.class, 0, v83);
        v94[0] = v68;
        v94[1] = "V";
        v94[2] = v92;
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_108;
        }
        v601 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_108;
        }
        v601 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v100 = NewGlobalRef(v601);
        v601 = sub_46EF4360ED20(a1, 5687, v100);
        // goto LABEL_87;
        // label LABEL_472:
        v119 = NativeSupport.raw(a1);
        // label LABEL_109:
        v122 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_114;
        }
        if ((NativeSupport.raw(a1, v119, Pl.class)) == 0) {
            // label LABEL_114:
            Throw(v119);
            return null;
        }
        // label LABEL_111:
        // label LABEL_119:
        if (((int)(NativeSupport.raw(5690, v601))) == 0) {
            v142 = Object.lookup();
            return null;
            v174 = new Class[3];
            v174[0] = MethodHandles.Lookup.class;
            v174[1] = String.class;
            v174[2] = MethodType.class;
            v181 = MethodType.methodType();
            return null;
            v142.findStatic();
            return null;
            v186 = new Class[3];
            v186[0] = Object.class;
            v186[1] = Long.TYPE;
            v186[2] = Long.TYPE;
            v195 = MethodType.methodType();
            v197 = new Object[3];
            v197[0] = v142;
            v197[1] = "o";
            v197[2] = v195;
            v601 = InternalUtil.invokeMethodHandle();
            v601 = InternalUtil.spreadOf();
            v203 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 5690, v203);
        }
        v128 = new Object[3];
        v128[0] = v119;
        v133 = Long.valueOf();
        v128[1] = v133;
        v134 = Long.valueOf();
        v128[2] = v134;
        v138 = InternalUtil.invokeSpread();
        if (v138 == 0) {
            // label LABEL_520:
            return null;
        }
        // goto LABEL_130;
    }

    // native EA: 0x46ef42a7cfa0  ((La/CN2;La/Pg;)Z)
    // lift confidence: high
    private static boolean lambda$findPotionSource$0(CN2 arg0, Pg arg1) {
            return (CP8.h(arg1, arg0) != 0);
    }

    // native EA: 0x46ef42a7d050  ((FJ)Z)
    // lift confidence: low
    private static boolean lambda$submitThrow$1(float arg0, long arg1) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v20;
            long v26;
            long v27;
            long v31;
            long v33;
            long v34;
            long v36;
            long v38;
            long v45;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v74;
            long v81;
            long v83;
            long v87;
            long v91;
            long v94;
            long v97;
            long v99;
            long v105;
            long v107;
            long v110;
            long v116;
            long v117;
            long v121;
            long v125;
            long v127;
            long v130;
            long v133;
            long v141;
            long v147;
            long v151;
            long v153;
            long v159;
            long v162;
            long v164;
            long v170;
            long v171;
            long v175;
            long v176;
            long v180;
            long v182;
            long v189;
            long v194;
            long v197;
            long v205;
            long v207;
            long v213;
            long v215;
            long v222;
            long v223;
            long v224;

        if (((int)(NativeSupport.raw(5702, v222))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v36.findStatic();
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v36;
            v64[1] = "o";
            v64[2] = v62;
            v222 = InternalUtil.invokeMethodHandle();
            v222 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v222);
            v222 = sub_46EF4360ED20(a1, 5702, v70);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        v16.intValue();
        if (((int)(NativeSupport.raw(5704, v222))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v72 = Object.lookup();
            // goto LABEL_59;
            v19 = env;
            if (Class.class == 0) {
                // goto LABEL_136;
            }
            v74 = NativeSupport.raw(a1, 3, Class.class, 0);
            v19 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_136;
            }
            NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
            v19 = env;
            if (String.class == 0) {
                // goto LABEL_136;
            }
            NativeSupport.raw(a1, v74, 1, String.class);
            v19 = env;
            if (MethodType.class == 0) {
                // goto LABEL_136;
            }
            NativeSupport.raw(a1, v74, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_59;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            // goto LABEL_59;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v83 = env;
            if (self.findStatic == 0) {
                // goto LABEL_182;
            }
            v215 = NativeSupport.raw(a1, "d");
            v223 = v72.findStatic();
            // goto LABEL_59;
            v19 = env;
            if (Class.class == 0) {
                // goto LABEL_136;
            }
            v87 = NativeSupport.raw(a1, 2, Class.class, 0, v215, v81);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v91 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_185;
            }
            v94 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v87[0] = v94;
            v87[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v19 = env;
            if (Object.class == 0) {
                // goto LABEL_136;
            }
            v99 = NativeSupport.raw(a1, 3, Object.class, 0, v87);
            v99[0] = v72;
            v99[1] = "o";
            v99[2] = v97;
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_59;
            }
            v222 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_59;
            }
            v222 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v105 = NewGlobalRef(v222);
            v222 = sub_46EF4360ED20(a1, 5704, v105);
        }
        v19 = env;
        if (Object.class == 0) {
            // goto LABEL_136;
        }
        v20 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_59;
        }
        v26 = Long.valueOf();
        v20[0] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v27 = Long.valueOf();
        v20[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_59;
        }
        v31 = InternalUtil.invokeSpread();
        v33 = env;
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_137;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_59;
        }
        if (ER.class == 0) {
            // goto LABEL_59;
        }
        if (self.R == 0) {
            // goto LABEL_59;
        }
        if (v31 != 0) {
            v107 = v31.R();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (((int)(NativeSupport.raw(5705, v222))) != 0) {
                // goto LABEL_90;
            }
            // label LABEL_59:
            v34 = NativeSupport.exceptionOccurred();
            // goto LABEL_137;
            v19 = env;
            if (Class.class == 0) {
                // goto LABEL_136;
            }
            v127 = NativeSupport.raw(a1, 3, Class.class, 0);
            v19 = env;
            // label LABEL_136:
            v34 = NativeSupport.raw(a1);
            // goto LABEL_137;
            NativeSupport.raw(a1, v127, 2, v130);
            if (methodType == 0) {
                // goto LABEL_59;
            }
            v133 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            // goto LABEL_59;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v83 = env;
            NativeSupport.raw(a1, "d");
            v125.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (Float.class == 0) {
                // goto LABEL_59;
            }
            v91 = env;
            v224 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v19 = env;
            if (Class.class == 0) {
                // goto LABEL_136;
            }
            v141 = NativeSupport.raw(a1, 3, Class.class, 0);
            v19 = env;
            if (Object.class == 0) {
                // goto LABEL_136;
            }
            NativeSupport.raw(a1, v141, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v91 = env;
            v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v141[1] = v147;
            v141[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v151 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v19 = env;
            v153 = NativeSupport.raw(a1, 3, Object.class, 0, v141, v133);
            v153[0] = v125;
            v153[1] = "\u00e7";
            v153[2] = v151;
            v222 = InternalUtil.invokeMethodHandle();
            v222 = InternalUtil.spreadOf();
            v159 = NewGlobalRef(v222);
            v222 = sub_46EF4360ED20(a1, 5705, v159);
            // label LABEL_90:
            v19 = env;
            v110 = NativeSupport.raw(a1, 3, Object.class, 0);
            v110[0] = v107;
            v116 = Long.valueOf();
            v110[1] = v116;
            v117 = Long.valueOf();
            v110[2] = v117;
            v121 = InternalUtil.invokeSpread();
            v121.floatValue();
            NativeSupport.raw(a1);
            return false;
            // goto LABEL_59;
            // goto LABEL_136;
            // goto LABEL_59;
            // goto LABEL_136;
            // goto LABEL_185;
            // label LABEL_182:
            v34 = NativeSupport.raw(a1);
            // goto LABEL_137;
        }
        v91 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_59;
        // label LABEL_185:
        v34 = NativeSupport.raw(a1);
        // label LABEL_137:
        v162 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v34, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(5707, v222))) == 0) {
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
                    v197 = env;
                    NativeSupport.raw(a1, v194, 0, Object.class);
                    v194[1] = Long.TYPE;
                    v194[2] = Long.TYPE;
                    v205 = MethodType.methodType();
                    v207 = new Object[3];
                    v207[0] = v180;
                    v207[1] = "o";
                    v207[2] = v205;
                    v222 = InternalUtil.invokeMethodHandle();
                    v222 = InternalUtil.spreadOf();
                    v213 = NewGlobalRef(v222);
                    v222 = sub_46EF4360ED20(a1, 5707, v213);
                }
                v164 = new Object[3];
                v164[0] = v34;
                v170 = Long.valueOf();
                v164[1] = v170;
                v171 = Long.valueOf();
                v164[2] = v171;
                v175 = InternalUtil.invokeSpread();
                if (v175 == 0) {
                    return false;
                }
                v176 = env;
                // label LABEL_153:
                NativeSupport.raw(a1, v175);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v176 = env;
        // goto LABEL_153;
    }

    // native EA: 0x46ef42a7f610  ((J)Z)
    // lift confidence: low
    private boolean lambda$submitThrow$0(long arg0) {
            long v9;
            long v10;
            long v15;
            long v16;
            long v17;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v33;
            long v36;
            long v38;
            long v45;
            long v50;
            long v59;
            long v61;
            long v67;
            long v70;
            long v74;
            Object[] v75 = new Object[4];
            Object[] v76 = new Object[9];

        v9 = xO.b ^ arg0;
        v10 = (xO.b ^ arg0) ^ 0x60809D9877A1;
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
        v15 = env;
        if (Long.valueOf != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_11;
            }
            v16 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            v10[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_11;
            }
            if (xO.class == 0) {
                // goto LABEL_11;
            }
            if (self.N == 0) {
                // goto LABEL_11;
            }
            v74 = self.N(v10);
            return false;
            // goto LABEL_11;
            v70 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_11:
            v17 = NativeSupport.exceptionOccurred();
            // goto LABEL_12;
            v17 = NativeSupport.raw(a1);
        } else {
            v17 = NativeSupport.raw(a1);
        }
        // label LABEL_12:
        v20 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_27;
        }
        if ((NativeSupport.raw(a1, v17, Pl.class)) == 0) {
            // label LABEL_27:
            v33 = env;
            // goto LABEL_28;
        }
        if (((int)(NativeSupport.raw(5706, stack))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            return false;
            v36.findStatic();
            return false;
            v50 = new Class[3];
            v50[0] = Object.class;
            v50[1] = Long.TYPE;
            v50[2] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "o";
            v61[2] = v59;
            v67 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v22 = new Object[3];
        v22[0] = v17;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 != 0) {
            v33 = env;
            // label LABEL_28:
            NativeSupport.raw(a1);
            return false;
        }
    }

    // native EA: 0x46ef42a80280  ((JSILjava/util/Map$Entry;)Z)
    // lift confidence: low
    private static boolean lambda$onTick$0(long arg0, short arg1, int arg2, Map.Entry arg3) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v47;
            long v50;
            long v58;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v119;
            long v121;
            byte v122;
            long v135;

        if (((int)(NativeSupport.raw(5708, v135))) == 0) {
            v47 = Object.lookup();
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v47.findStatic();
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v47;
            v76[1] = "o";
            v76[2] = v74;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 5708, v82);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.intValue();
        if (System.class == 0) {
            // goto LABEL_21;
        }
        if (System.class == 0) {
            // goto LABEL_21;
        }
        if (System.currentTimeMillis == 0) {
            // goto LABEL_21;
        }
        System.currentTimeMillis();
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        if (Map.Entry.class == 0) {
            // goto LABEL_21;
        }
        if (self.getValue == 0) {
            // goto LABEL_21;
        }
        v119 = arg3.getValue();
        if (NativeSupport.hasException()) {
            // label LABEL_21:
            v26 = NativeSupport.exceptionOccurred();
            // goto LABEL_22;
        }
        v121 = env;
        v122 = NativeSupport.raw(a1, v119, Long.class);
        if (v122 == 0) {
            // label LABEL_106:
            v121 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_21;
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_21;
        }
        if (self.longValue == 0) {
            // goto LABEL_21;
        }
        if (v119 != 0) {
            v119.longValue();
            return false;
            // goto LABEL_21;
        }
        // goto LABEL_106;
    }

    // native EA: 0x46ef42a817b0  ((J)Ljava/lang/Boolean;)
    // lift confidence: medium
    private Boolean lambda$new$5(long arg0) {
            long v14;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            long v36;
            long v43;
            long v52;
            long v55;
            long v67;
            long v69;
            long v75;
            long v78;
            long v82;
            long v83;
            long v85;

        v83 = 1;
        v85 = arg0 ^ xO.b;
        if (((int)(NativeSupport.raw(5709, v78))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v34.findStatic();
            v52 = new Class[4];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Integer.TYPE;
            v52[2] = Long.TYPE;
            v52[3] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v34;
            v69[1] = "\u00e7";
            v69[2] = v67;
            v78 = InternalUtil.invokeMethodHandle();
            v78 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(a1, 5709, v75);
        }
        v14 = new Object[4];
        v14[0] = self.z;
        v18 = Integer.valueOf();
        v14[1] = v18;
        v23 = Long.valueOf();
        v14[2] = v23;
        v24 = Long.valueOf();
        v14[3] = v24;
        v28 = InternalUtil.invokeSpread();
        v82 = (int)(v28.booleanValue());
        v82 = Boolean.valueOf(v82);
    }

    // native EA: 0x46ef42a82440  ((J)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$new$4(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v42;
            long v45;
            long v53;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v81;
            long v84;
            long v86;
            long v88;
            long v95;
            long v100;
            long v109;
            long v111;
            long v117;
            long v121;
            long v122;
            long v125;
            long v128;
            long v129;
            long v135;
            long v136;
            long v140;
            long v142;
            long v143;
            long v148;
            long v150;
            long v153;
            long v157;
            long v159;
            long v166;
            long v172;
            long v176;
            long v178;
            long v184;
            long v186;
            long v189;
            long v193;
            long v195;
            long v200;
            long v201;
            long v206;
            long v208;
            long v211;
            long v212;
            long v215;
            long v220;
            long v221;
            long v225;
            long v226;
            long v229;
            long v231;
            long v238;
            long v243;
            long v252;
            long v254;
            long v262;
            long v264;
            long v270;
            long v276;
            long v282;
            long v283;
            long v284;
            long v286;

        v9 = xO.b ^ arg0;
        if (((int)(NativeSupport.raw(5711, v282))) == 0) {
            v42 = Object.lookup();
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v42.findStatic();
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v42;
            v72[1] = "o";
            v72[2] = v70;
            v282 = InternalUtil.invokeMethodHandle();
            v282 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v282);
            v282 = sub_46EF4360ED20(a1, 5711, v78);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v283 = v21.intValue();
        v284 = v283;
        if (v283 == 0) {
            // goto LABEL_24;
        }
        v284 = v9 ^ 0x1B0AB2685A31;
        if (xO.class == 0) {
            // goto LABEL_108;
        }
        if (self.D == 0) {
            // goto LABEL_108;
        }
        v283 = self.D(v284);
        if (((int)v283) == 0) {
            // goto LABEL_134;
        }
        // label LABEL_24:
        if (self == 0) {
            v80 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
        }
        if (xO.class == 0) {
            // goto LABEL_74;
        }
        if (self.d == 0) {
            // goto LABEL_74;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (((int)(NativeSupport.raw(5716, v282))) != 0) {
            // goto LABEL_29;
        }
        // label LABEL_74:
        v81 = NativeSupport.exceptionOccurred();
        // goto LABEL_75;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_235;
        }
        v150 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        // label LABEL_235:
        v81 = NativeSupport.raw(a1);
        // goto LABEL_75;
        NativeSupport.raw(a1, v150, 2, v153);
        if (methodType == 0) {
            // goto LABEL_74;
        }
        v157 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        // goto LABEL_74;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_74;
        }
        v159 = env;
        if (self.findStatic == 0) {
            v81 = NativeSupport.raw(a1);
            // label LABEL_75:
            v84 = env;
            if ((NativeSupport.raw(a1, v81, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(5719, v282))) == 0) {
                    v86 = Object.lookup();
                    return null;
                    v88 = new Class[3];
                    v88[0] = MethodHandles.Lookup.class;
                    v88[1] = String.class;
                    v88[2] = MethodType.class;
                    v95 = MethodType.methodType();
                    return null;
                    v86.findStatic();
                    return null;
                    v100 = new Class[3];
                    v100[0] = Object.class;
                    v100[1] = Long.TYPE;
                    v100[2] = Long.TYPE;
                    v109 = MethodType.methodType();
                    v111 = new Object[3];
                    v111[0] = v86;
                    v111[1] = "o";
                    v111[2] = v109;
                    v282 = InternalUtil.invokeMethodHandle();
                    v282 = InternalUtil.spreadOf();
                    v117 = NewGlobalRef(v282);
                    // label LABEL_234:
                    v282 = sub_46EF4360ED20(a1, 5719, v117);
                    // goto LABEL_192;
                }
                // goto LABEL_192;
            }
            // label LABEL_204:
            v226 = env;
            // goto LABEL_205;
            // label LABEL_203:
            NativeSupport.raw(a1);
            // goto LABEL_204;
        }
        NativeSupport.raw(a1, "d");
        v148.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (Boolean.class == 0) {
            // goto LABEL_74;
        }
        v80 = env;
        v286 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_235;
        }
        v166 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_235;
        }
        NativeSupport.raw(a1, v166, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_74;
        }
        v80 = env;
        v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v166[1] = v172;
        v166[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_74;
        }
        v176 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        v27 = env;
        v178 = NativeSupport.raw(a1, 3, Object.class, 0, v166, v157);
        v178[0] = v148;
        v178[1] = "\u00e7";
        v178[2] = v176;
        v282 = InternalUtil.invokeMethodHandle();
        v282 = InternalUtil.spreadOf();
        v184 = NewGlobalRef(v282);
        v282 = sub_46EF4360ED20(a1, 5716, v184);
        // label LABEL_29:
        v27 = env;
        v28 = NativeSupport.raw(a1, 3, Object.class, 0);
        v28[0] = v81;
        v34 = Long.valueOf();
        v28[1] = v34;
        v35 = Long.valueOf();
        v28[2] = v35;
        v39 = InternalUtil.invokeSpread();
        v283 = (int)(v39.booleanValue());
        v284 = v283;
        if (v283 != 0) {
            if (((int)v283) != 0) {
                v283 = 1;
                // goto LABEL_135;
            }
            // label LABEL_134:
            v283 = 0;
        }
        // label LABEL_135:
        v283 = Boolean.valueOf(v283);
        return null;
        // goto LABEL_74;
        // goto LABEL_235;
        // goto LABEL_74;
        // goto LABEL_235;
        // label LABEL_167:
        v81 = NativeSupport.raw(a1);
        // goto LABEL_75;
        // goto LABEL_108;
        v121 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_108:
        v122 = NativeSupport.exceptionOccurred();
        // goto LABEL_109;
        v122 = NativeSupport.raw(a1);
        // label LABEL_109:
        v125 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_126:
            // goto LABEL_204;
        }
        if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
            if ((v122 instanceof Pl) == 0) {
                // goto LABEL_204;
            }
            // label LABEL_190:
            // goto LABEL_191;
        }
        if (((int)(NativeSupport.raw(5713, v282))) != 0) {
            // label LABEL_112:
            v128 = env;
            v129 = NativeSupport.raw(a1, 3, Object.class, 0);
            v129[0] = v122;
            v135 = Long.valueOf();
            v129[1] = v135;
            v136 = Long.valueOf();
            v129[2] = v136;
            v140 = InternalUtil.invokeSpread();
            if (v140 != 0) {
                Throw();
            } else {
                v262 = env;
                if (NullPointerException.class == 0) {
                    v143 = NativeSupport.raw(a1);
                    // goto LABEL_188;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_132;
            // goto LABEL_187;
        }
        // label LABEL_132:
        v143 = NativeSupport.exceptionOccurred();
        // label LABEL_188:
        v84 = env;
        if (Pl.class == 0) {
            // goto LABEL_203;
        }
        if ((NativeSupport.raw(a1, v143, Pl.class)) == 0) {
            // goto LABEL_204;
        }
        // goto LABEL_190;
        v128 = env;
        if (Class.class == 0) {
            // goto LABEL_187;
        }
        v186 = NativeSupport.raw(a1, 3, Class.class, 0);
        v128 = env;
        // label LABEL_187:
        v143 = NativeSupport.raw(a1);
        // goto LABEL_188;
        NativeSupport.raw(a1, v186, 2, v189);
        if (methodType == 0) {
            // goto LABEL_132;
        }
        v193 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        // goto LABEL_132;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_132;
        }
        v195 = env;
        if (self.findStatic == 0) {
            v143 = NativeSupport.raw(a1);
            // goto LABEL_188;
        }
        v276 = NativeSupport.raw(a1, "d");
        v142.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_126;
        }
        v200 = env;
        if (Class.class == 0) {
            // goto LABEL_252;
        }
        v201 = NativeSupport.raw(a1, 3, Class.class, 0, v276, v193, MethodHandles.Lookup.class, v282);
        v200 = env;
        if (Object.class == 0) {
            // goto LABEL_252;
        }
        NativeSupport.raw(a1, v201, 0, Object.class);
        v206 = env;
        if (Long.TYPE == 0) {
            v212 = NativeSupport.raw(a1);
            // goto LABEL_253;
        }
        v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v201[1] = v208;
        v201[2] = Long.TYPE;
        v211 = Object.methodType();
        v200 = env;
        v264 = NativeSupport.raw(a1, 3, Object.class, 0, v201);
        v264[0] = v142;
        v264[1] = "o";
        v264[2] = v211;
        v282 = InternalUtil.invokeMethodHandle();
        v282 = InternalUtil.spreadOf();
        v270 = NewGlobalRef(v282);
        v282 = sub_46EF4360ED20(a1, 5713, v270);
        // goto LABEL_112;
        // goto LABEL_186;
        // label LABEL_252:
        v212 = NativeSupport.raw(a1);
        // goto LABEL_253;
        // label LABEL_186:
        v212 = NativeSupport.exceptionOccurred();
        // label LABEL_253:
        if ((v212 instanceof Pl) == 0) {
            v226 = env;
            // goto LABEL_205;
        }
        // label LABEL_191:
        if (((int)(NativeSupport.raw(5715, v282))) == 0) {
            v229 = Object.lookup();
            return null;
            v231 = new Class[3];
            v231[0] = MethodHandles.Lookup.class;
            v231[1] = String.class;
            v231[2] = MethodType.class;
            v238 = MethodType.methodType();
            return null;
            v229.findStatic();
            return null;
            v243 = new Class[3];
            v243[0] = Object.class;
            v243[1] = Long.TYPE;
            v243[2] = Long.TYPE;
            v252 = MethodType.methodType();
            v254 = new Object[3];
            v254[0] = v229;
            v254[1] = "o";
            v254[2] = v252;
            v282 = InternalUtil.invokeMethodHandle();
            v282 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v282);
            // goto LABEL_234;
        }
        // label LABEL_192:
        v215 = new Object[3];
        v215[0] = v212;
        v220 = Long.valueOf();
        v215[1] = v220;
        v221 = Long.valueOf();
        v215[2] = v221;
        v225 = InternalUtil.invokeSpread();
        if (v225 != 0) {
            v226 = env;
            // label LABEL_205:
            NativeSupport.raw(a1);
            return null;
        }
    }

    // native EA: 0x46ef42a854e0  ((CIS)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$new$3(char arg0, int arg1, short arg2) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v29;
            long v35;
            long v36;
            long v40;
            long v43;
            long v46;
            long v54;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v82;
            long v85;
            long v87;
            long v89;
            long v96;
            long v101;
            long v110;
            long v112;
            long v118;
            long v122;
            long v123;
            long v126;
            long v129;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v144;
            long v149;
            long v151;
            long v154;
            long v158;
            long v160;
            long v167;
            long v173;
            long v177;
            long v179;
            long v185;
            long v187;
            long v190;
            long v194;
            long v196;
            long v201;
            long v202;
            long v207;
            long v209;
            long v212;
            long v213;
            long v216;
            long v221;
            long v222;
            long v226;
            long v227;
            long v230;
            long v232;
            long v239;
            long v244;
            long v253;
            long v255;
            long v263;
            long v265;
            long v271;
            long v277;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;

        v286 = 48;
        v284 = (arg2 | (((long)arg0) << 48)) | (((long)arg1) << 16);
        v10 = v284 ^ xO.b;
        if (((int)(NativeSupport.raw(5712, v283))) == 0) {
            v43 = Object.lookup();
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v54 = MethodType.methodType();
            v43.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v43;
            v73[1] = "o";
            v73[2] = v71;
            v283 = InternalUtil.invokeMethodHandle();
            v283 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v283);
            v283 = sub_46EF4360ED20(a1, 5712, v79);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v284 = v22.intValue();
        v285 = v284;
        if (v284 == 0) {
            // goto LABEL_24;
        }
        v285 = v10 ^ 0x5BD4285C3A3;
        if (xO.class == 0) {
            // goto LABEL_108;
        }
        if (self.D == 0) {
            // goto LABEL_108;
        }
        v284 = self.D(v285);
        if (((int)v284) == 0) {
            // goto LABEL_134;
        }
        // label LABEL_24:
        if (self == 0) {
            v81 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
        }
        if (xO.class == 0) {
            // goto LABEL_74;
        }
        if (self.a == 0) {
            // goto LABEL_74;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (((int)(NativeSupport.raw(5718, v283))) != 0) {
            // goto LABEL_29;
        }
        // label LABEL_74:
        v82 = NativeSupport.exceptionOccurred();
        // goto LABEL_75;
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_235;
        }
        v151 = NativeSupport.raw(a1, 3, Class.class, 0);
        v28 = env;
        // label LABEL_235:
        v82 = NativeSupport.raw(a1);
        // goto LABEL_75;
        NativeSupport.raw(a1, v151, 2, v154);
        if (methodType == 0) {
            // goto LABEL_74;
        }
        v158 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        // goto LABEL_74;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_74;
        }
        v160 = env;
        if (self.findStatic == 0) {
            v82 = NativeSupport.raw(a1);
            // label LABEL_75:
            v85 = env;
            if ((NativeSupport.raw(a1, v82, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(5720, v283))) == 0) {
                    v87 = Object.lookup();
                    return null;
                    v89 = new Class[3];
                    v89[0] = MethodHandles.Lookup.class;
                    v89[1] = String.class;
                    v89[2] = MethodType.class;
                    v96 = MethodType.methodType();
                    return null;
                    v87.findStatic();
                    return null;
                    v101 = new Class[3];
                    v101[0] = Object.class;
                    v101[1] = Long.TYPE;
                    v101[2] = Long.TYPE;
                    v110 = MethodType.methodType();
                    v112 = new Object[3];
                    v112[0] = v87;
                    v112[1] = "o";
                    v112[2] = v110;
                    v283 = InternalUtil.invokeMethodHandle();
                    v283 = InternalUtil.spreadOf();
                    v118 = NewGlobalRef(v283);
                    // label LABEL_234:
                    v283 = sub_46EF4360ED20(a1, 5720, v118);
                    // goto LABEL_192;
                }
                // goto LABEL_192;
            }
            // label LABEL_204:
            v227 = env;
            // goto LABEL_205;
            // label LABEL_203:
            NativeSupport.raw(a1);
            // goto LABEL_204;
        }
        NativeSupport.raw(a1, "d");
        v149.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (Boolean.class == 0) {
            // goto LABEL_74;
        }
        v81 = env;
        v287 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_235;
        }
        v167 = NativeSupport.raw(a1, 3, Class.class, 0);
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_235;
        }
        NativeSupport.raw(a1, v167, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_74;
        }
        v81 = env;
        v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v167[1] = v173;
        v167[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_74;
        }
        v177 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        v28 = env;
        v179 = NativeSupport.raw(a1, 3, Object.class, 0, v167, v158);
        v179[0] = v149;
        v179[1] = "\u00e7";
        v179[2] = v177;
        v283 = InternalUtil.invokeMethodHandle();
        v283 = InternalUtil.spreadOf();
        v185 = NewGlobalRef(v283);
        v283 = sub_46EF4360ED20(a1, 5718, v185);
        // label LABEL_29:
        v28 = env;
        v29 = NativeSupport.raw(a1, 3, Object.class, 0);
        v29[0] = v82;
        v35 = Long.valueOf();
        v29[1] = v35;
        v36 = Long.valueOf();
        v29[2] = v36;
        v40 = InternalUtil.invokeSpread();
        v284 = (int)(v40.booleanValue());
        v285 = v284;
        if (v284 != 0) {
            if (((int)v284) != 0) {
                v284 = 1;
                // goto LABEL_135;
            }
            // label LABEL_134:
            v284 = 0;
        }
        // label LABEL_135:
        v284 = Boolean.valueOf(v284);
        return null;
        // goto LABEL_74;
        // goto LABEL_235;
        // goto LABEL_74;
        // goto LABEL_235;
        // label LABEL_167:
        v82 = NativeSupport.raw(a1);
        // goto LABEL_75;
        // goto LABEL_108;
        v122 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_108:
        v123 = NativeSupport.exceptionOccurred();
        // goto LABEL_109;
        v123 = NativeSupport.raw(a1);
        // label LABEL_109:
        v126 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_126:
            // goto LABEL_204;
        }
        if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
            if ((v123 instanceof Pl) == 0) {
                // goto LABEL_204;
            }
            // label LABEL_190:
            // goto LABEL_191;
        }
        if (((int)(NativeSupport.raw(5714, v283))) != 0) {
            // label LABEL_112:
            v129 = env;
            v130 = NativeSupport.raw(a1, 3, Object.class, 0);
            v130[0] = v123;
            v136 = Long.valueOf();
            v130[1] = v136;
            v137 = Long.valueOf();
            v130[2] = v137;
            v141 = InternalUtil.invokeSpread();
            if (v141 != 0) {
                Throw();
            } else {
                v263 = env;
                if (NullPointerException.class == 0) {
                    v144 = NativeSupport.raw(a1);
                    // goto LABEL_188;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_132;
            // goto LABEL_187;
        }
        // label LABEL_132:
        v144 = NativeSupport.exceptionOccurred();
        // label LABEL_188:
        v85 = env;
        if (Pl.class == 0) {
            // goto LABEL_203;
        }
        if ((NativeSupport.raw(a1, v144, Pl.class)) == 0) {
            // goto LABEL_204;
        }
        // goto LABEL_190;
        v129 = env;
        if (Class.class == 0) {
            // goto LABEL_187;
        }
        v187 = NativeSupport.raw(a1, 3, Class.class, 0);
        v129 = env;
        // label LABEL_187:
        v144 = NativeSupport.raw(a1);
        // goto LABEL_188;
        NativeSupport.raw(a1, v187, 2, v190);
        if (methodType == 0) {
            // goto LABEL_132;
        }
        v194 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        // goto LABEL_132;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_132;
        }
        v196 = env;
        if (self.findStatic == 0) {
            v144 = NativeSupport.raw(a1);
            // goto LABEL_188;
        }
        v277 = NativeSupport.raw(a1, "d");
        v143.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_126;
        }
        v201 = env;
        if (Class.class == 0) {
            // goto LABEL_252;
        }
        v202 = NativeSupport.raw(a1, 3, Class.class, 0, v277, v194, MethodHandles.Lookup.class, v283);
        v201 = env;
        if (Object.class == 0) {
            // goto LABEL_252;
        }
        NativeSupport.raw(a1, v202, 0, Object.class);
        v207 = env;
        if (Long.TYPE == 0) {
            v213 = NativeSupport.raw(a1);
            // goto LABEL_253;
        }
        v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v202[1] = v209;
        v202[2] = Long.TYPE;
        v212 = Object.methodType();
        v201 = env;
        v265 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
        v265[0] = v143;
        v265[1] = "o";
        v265[2] = v212;
        v283 = InternalUtil.invokeMethodHandle();
        v283 = InternalUtil.spreadOf();
        v271 = NewGlobalRef(v283);
        v283 = sub_46EF4360ED20(a1, 5714, v271);
        // goto LABEL_112;
        // goto LABEL_186;
        // label LABEL_252:
        v213 = NativeSupport.raw(a1);
        // goto LABEL_253;
        // label LABEL_186:
        v213 = NativeSupport.exceptionOccurred();
        // label LABEL_253:
        if ((v213 instanceof Pl) == 0) {
            v227 = env;
            // goto LABEL_205;
        }
        // label LABEL_191:
        if (((int)(NativeSupport.raw(5717, v283))) == 0) {
            v230 = Object.lookup();
            return null;
            v232 = new Class[3];
            v232[0] = MethodHandles.Lookup.class;
            v232[1] = String.class;
            v232[2] = MethodType.class;
            v239 = MethodType.methodType();
            return null;
            v230.findStatic();
            return null;
            v244 = new Class[3];
            v244[0] = Object.class;
            v244[1] = Long.TYPE;
            v244[2] = Long.TYPE;
            v253 = MethodType.methodType();
            v255 = new Object[3];
            v255[0] = v230;
            v255[1] = "o";
            v255[2] = v253;
            v283 = InternalUtil.invokeMethodHandle();
            v283 = InternalUtil.spreadOf();
            v118 = NewGlobalRef(v283);
            // goto LABEL_234;
        }
        // label LABEL_192:
        v216 = new Object[3];
        v216[0] = v213;
        v221 = Long.valueOf();
        v216[1] = v221;
        v222 = Long.valueOf();
        v216[2] = v222;
        v226 = InternalUtil.invokeSpread();
        if (v226 != 0) {
            v227 = env;
            // label LABEL_205:
            NativeSupport.raw(a1);
            return null;
        }
    }

    // native EA: 0x46ef42a885b0  ((J)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$new$2(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            long v41;
            long v44;
            long v52;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v80;
            long v81;
            long v84;
            long v86;
            long v88;
            long v95;
            long v100;
            long v109;
            long v111;
            long v117;
            long v121;
            long v122;
            long v125;
            long v128;
            long v129;
            long v135;
            long v136;
            long v140;
            long v142;
            long v143;
            long v145;
            long v147;
            long v150;
            long v154;
            long v156;
            long v163;
            long v169;
            long v173;
            long v175;
            long v181;
            long v186;
            long v189;
            long v193;
            long v195;
            long v200;
            long v201;
            long v206;
            long v208;
            long v211;
            long v212;
            long v215;
            long v220;
            long v221;
            long v225;
            long v226;
            long v229;
            long v231;
            long v238;
            long v243;
            long v252;
            long v254;
            long v262;
            long v264;
            long v270;
            long v276;
            long v282;
            long v283;
            long v284;
            long v286;

        v9 = xO.b ^ arg0;
        if (((int)(NativeSupport.raw(5721, v282))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v41.findStatic();
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v41;
            v71[1] = "o";
            v71[2] = v69;
            v282 = InternalUtil.invokeMethodHandle();
            v282 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v282);
            v282 = sub_46EF4360ED20(a1, 5721, v77);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v283 = v21.intValue();
        v284 = v283;
        if (v283 != 0) {
            if (self == 0) {
                // label LABEL_72:
                v80 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_162;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_74;
                }
            }
            // label LABEL_19:
            if (xO.class == 0) {
                // goto LABEL_74;
            }
            if (self.N == 0) {
                // goto LABEL_74;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (((int)(NativeSupport.raw(5730, v282))) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_74:
            v81 = NativeSupport.exceptionOccurred();
            // goto LABEL_75;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_164;
            }
            v147 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            // label LABEL_164:
            v81 = NativeSupport.raw(a1);
            // goto LABEL_75;
            NativeSupport.raw(a1, v147, 2, v150);
            if (methodType == 0) {
                // goto LABEL_74;
            }
            v154 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            // goto LABEL_74;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_74;
            }
            v156 = env;
            if (self.findStatic == 0) {
                v81 = NativeSupport.raw(a1);
                // label LABEL_75:
                v84 = env;
                if ((NativeSupport.raw(a1, v81, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(5732, v282))) == 0) {
                        v86 = Object.lookup();
                        return null;
                        v88 = new Class[3];
                        v88[0] = MethodHandles.Lookup.class;
                        v88[1] = String.class;
                        v88[2] = MethodType.class;
                        v95 = MethodType.methodType();
                        return null;
                        v86.findStatic();
                        return null;
                        v100 = new Class[3];
                        v100[0] = Object.class;
                        v100[1] = Long.TYPE;
                        v100[2] = Long.TYPE;
                        v109 = MethodType.methodType();
                        v111 = new Object[3];
                        v111[0] = v86;
                        v111[1] = "o";
                        v111[2] = v109;
                        v282 = InternalUtil.invokeMethodHandle();
                        v282 = InternalUtil.spreadOf();
                        v117 = NewGlobalRef(v282);
                        // label LABEL_235:
                        v282 = sub_46EF4360ED20(a1, 5732, v117);
                        // goto LABEL_193;
                    }
                    // goto LABEL_193;
                }
                // label LABEL_205:
                v226 = env;
                // goto LABEL_206;
                // label LABEL_204:
                NativeSupport.raw(a1);
                // goto LABEL_205;
            }
            NativeSupport.raw(a1, "d");
            v145.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (Boolean.class == 0) {
                // goto LABEL_74;
            }
            v80 = env;
            v286 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_164;
            }
            v163 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_164;
            }
            NativeSupport.raw(a1, v163, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_74;
            }
            v80 = env;
            v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v163[1] = v169;
            v163[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_74;
            }
            v173 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v26 = env;
            v175 = NativeSupport.raw(a1, 3, Object.class, 0, v163, v154);
            v175[0] = v145;
            v175[1] = "\u00e7";
            v175[2] = v173;
            v282 = InternalUtil.invokeMethodHandle();
            v282 = InternalUtil.spreadOf();
            v181 = NewGlobalRef(v282);
            v282 = sub_46EF4360ED20(a1, 5730, v181);
            // label LABEL_23:
            v26 = env;
            v27 = NativeSupport.raw(a1, 3, Object.class, 0);
            v27[0] = v81;
            v33 = Long.valueOf();
            v27[1] = v33;
            v34 = Long.valueOf();
            v27[2] = v34;
            v38 = InternalUtil.invokeSpread();
            v283 = (int)(v38.booleanValue());
            v284 = v283;
            if (v283 == 0) {
                if (((int)v283) != 0) {
                    v283 = 1;
                    // goto LABEL_166;
                }
                // label LABEL_165:
                v283 = 0;
            }
            // label LABEL_166:
            v283 = Boolean.valueOf(v283);
            return null;
            // goto LABEL_74;
            // goto LABEL_164;
            // goto LABEL_74;
            // goto LABEL_164;
            // label LABEL_162:
            v81 = NativeSupport.raw(a1);
            // goto LABEL_75;
        }
        v284 = v9 ^ 0x167A0BFA6A43;
        if (xO.class == 0) {
            // goto LABEL_108;
        }
        if (self.D == 0) {
            // goto LABEL_108;
        }
        if (v283 != 0) {
            v283 = v283.D(v284);
            if (((int)v283) == 0) {
                // goto LABEL_165;
            }
            // goto LABEL_19;
            // goto LABEL_72;
            // goto LABEL_108;
        }
        v121 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_108:
        v122 = NativeSupport.exceptionOccurred();
        // goto LABEL_109;
        v122 = NativeSupport.raw(a1);
        // label LABEL_109:
        v125 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_126:
            // goto LABEL_205;
        }
        if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
            if ((v122 instanceof Pl) == 0) {
                // goto LABEL_205;
            }
            // label LABEL_191:
            // goto LABEL_192;
        }
        if (((int)(NativeSupport.raw(5722, v282))) != 0) {
            // label LABEL_112:
            v128 = env;
            v129 = NativeSupport.raw(a1, 3, Object.class, 0);
            v129[0] = v122;
            v135 = Long.valueOf();
            v129[1] = v135;
            v136 = Long.valueOf();
            v129[2] = v136;
            v140 = InternalUtil.invokeSpread();
            if (v140 != 0) {
                Throw();
            } else {
                v262 = env;
                if (NullPointerException.class == 0) {
                    v143 = NativeSupport.raw(a1);
                    // goto LABEL_189;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_132;
            // goto LABEL_188;
        }
        // label LABEL_132:
        v143 = NativeSupport.exceptionOccurred();
        // label LABEL_189:
        v84 = env;
        if (Pl.class == 0) {
            // goto LABEL_204;
        }
        if ((NativeSupport.raw(a1, v143, Pl.class)) == 0) {
            // goto LABEL_205;
        }
        // goto LABEL_191;
        v128 = env;
        if (Class.class == 0) {
            // goto LABEL_188;
        }
        v186 = NativeSupport.raw(a1, 3, Class.class, 0);
        v128 = env;
        // label LABEL_188:
        v143 = NativeSupport.raw(a1);
        // goto LABEL_189;
        NativeSupport.raw(a1, v186, 2, v189);
        if (methodType == 0) {
            // goto LABEL_132;
        }
        v193 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        // goto LABEL_132;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_132;
        }
        v195 = env;
        if (self.findStatic == 0) {
            v143 = NativeSupport.raw(a1);
            // goto LABEL_189;
        }
        v276 = NativeSupport.raw(a1, "d");
        v142.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_126;
        }
        v200 = env;
        if (Class.class == 0) {
            // goto LABEL_252;
        }
        v201 = NativeSupport.raw(a1, 3, Class.class, 0, v276, v193, MethodHandles.Lookup.class, v282);
        v200 = env;
        if (Object.class == 0) {
            // goto LABEL_252;
        }
        NativeSupport.raw(a1, v201, 0, Object.class);
        v206 = env;
        if (Long.TYPE == 0) {
            v212 = NativeSupport.raw(a1);
            // goto LABEL_253;
        }
        v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v201[1] = v208;
        v201[2] = Long.TYPE;
        v211 = Object.methodType();
        v200 = env;
        v264 = NativeSupport.raw(a1, 3, Object.class, 0, v201);
        v264[0] = v142;
        v264[1] = "o";
        v264[2] = v211;
        v282 = InternalUtil.invokeMethodHandle();
        v282 = InternalUtil.spreadOf();
        v270 = NewGlobalRef(v282);
        v282 = sub_46EF4360ED20(a1, 5722, v270);
        // goto LABEL_112;
        // goto LABEL_187;
        // label LABEL_252:
        v212 = NativeSupport.raw(a1);
        // goto LABEL_253;
        // label LABEL_187:
        v212 = NativeSupport.exceptionOccurred();
        // label LABEL_253:
        if ((v212 instanceof Pl) == 0) {
            v226 = env;
            // goto LABEL_206;
        }
        // label LABEL_192:
        if (((int)(NativeSupport.raw(5724, v282))) == 0) {
            v229 = Object.lookup();
            return null;
            v231 = new Class[3];
            v231[0] = MethodHandles.Lookup.class;
            v231[1] = String.class;
            v231[2] = MethodType.class;
            v238 = MethodType.methodType();
            return null;
            v229.findStatic();
            return null;
            v243 = new Class[3];
            v243[0] = Object.class;
            v243[1] = Long.TYPE;
            v243[2] = Long.TYPE;
            v252 = MethodType.methodType();
            v254 = new Object[3];
            v254[0] = v229;
            v254[1] = "o";
            v254[2] = v252;
            v282 = InternalUtil.invokeMethodHandle();
            v282 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v282);
            // goto LABEL_235;
        }
        // label LABEL_193:
        v215 = new Object[3];
        v215[0] = v212;
        v220 = Long.valueOf();
        v215[1] = v220;
        v221 = Long.valueOf();
        v215[2] = v221;
        v225 = InternalUtil.invokeSpread();
        if (v225 != 0) {
            v226 = env;
            // label LABEL_206:
            NativeSupport.raw(a1);
            return null;
        }
    }

    // native EA: 0x46ef42a8b650  ((J)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$new$1(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v42;
            long v45;
            long v53;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v81;
            long v84;
            long v86;
            long v88;
            long v95;
            long v100;
            long v109;
            long v111;
            long v117;
            long v121;
            long v122;
            long v125;
            long v128;
            long v129;
            long v135;
            long v136;
            long v140;
            long v142;
            long v143;
            long v148;
            long v150;
            long v153;
            long v157;
            long v159;
            long v166;
            long v172;
            long v176;
            long v178;
            long v184;
            long v186;
            long v189;
            long v193;
            long v195;
            long v200;
            long v201;
            long v206;
            long v208;
            long v211;
            long v212;
            long v215;
            long v220;
            long v221;
            long v225;
            long v226;
            long v229;
            long v231;
            long v238;
            long v243;
            long v252;
            long v254;
            long v262;
            long v264;
            long v270;
            long v276;
            long v282;
            long v283;
            long v284;
            long v286;

        v9 = xO.b ^ arg0;
        if (((int)(NativeSupport.raw(5723, v282))) == 0) {
            v42 = Object.lookup();
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v42.findStatic();
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v42;
            v72[1] = "o";
            v72[2] = v70;
            v282 = InternalUtil.invokeMethodHandle();
            v282 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v282);
            v282 = sub_46EF4360ED20(a1, 5723, v78);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v283 = v21.intValue();
        v284 = v283;
        if (v283 == 0) {
            // goto LABEL_24;
        }
        v284 = v9 ^ 0x4662E4F714E8;
        if (xO.class == 0) {
            // goto LABEL_108;
        }
        if (self.D == 0) {
            // goto LABEL_108;
        }
        v283 = self.D(v284);
        if (((int)v283) == 0) {
            // goto LABEL_134;
        }
        // label LABEL_24:
        if (self == 0) {
            v80 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
        }
        if (xO.class == 0) {
            // goto LABEL_74;
        }
        if (self.N == 0) {
            // goto LABEL_74;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (((int)(NativeSupport.raw(5727, v282))) != 0) {
            // goto LABEL_29;
        }
        // label LABEL_74:
        v81 = NativeSupport.exceptionOccurred();
        // goto LABEL_75;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_235;
        }
        v150 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        // label LABEL_235:
        v81 = NativeSupport.raw(a1);
        // goto LABEL_75;
        NativeSupport.raw(a1, v150, 2, v153);
        if (methodType == 0) {
            // goto LABEL_74;
        }
        v157 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        // goto LABEL_74;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_74;
        }
        v159 = env;
        if (self.findStatic == 0) {
            v81 = NativeSupport.raw(a1);
            // label LABEL_75:
            v84 = env;
            if ((NativeSupport.raw(a1, v81, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(5728, v282))) == 0) {
                    v86 = Object.lookup();
                    return null;
                    v88 = new Class[3];
                    v88[0] = MethodHandles.Lookup.class;
                    v88[1] = String.class;
                    v88[2] = MethodType.class;
                    v95 = MethodType.methodType();
                    return null;
                    v86.findStatic();
                    return null;
                    v100 = new Class[3];
                    v100[0] = Object.class;
                    v100[1] = Long.TYPE;
                    v100[2] = Long.TYPE;
                    v109 = MethodType.methodType();
                    v111 = new Object[3];
                    v111[0] = v86;
                    v111[1] = "o";
                    v111[2] = v109;
                    v282 = InternalUtil.invokeMethodHandle();
                    v282 = InternalUtil.spreadOf();
                    v117 = NewGlobalRef(v282);
                    // label LABEL_234:
                    v282 = sub_46EF4360ED20(a1, 5728, v117);
                    // goto LABEL_192;
                }
                // goto LABEL_192;
            }
            // label LABEL_204:
            v226 = env;
            // goto LABEL_205;
            // label LABEL_203:
            NativeSupport.raw(a1);
            // goto LABEL_204;
        }
        NativeSupport.raw(a1, "d");
        v148.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (Boolean.class == 0) {
            // goto LABEL_74;
        }
        v80 = env;
        v286 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_235;
        }
        v166 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_235;
        }
        NativeSupport.raw(a1, v166, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_74;
        }
        v80 = env;
        v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v166[1] = v172;
        v166[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_74;
        }
        v176 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        v27 = env;
        v178 = NativeSupport.raw(a1, 3, Object.class, 0, v166, v157);
        v178[0] = v148;
        v178[1] = "\u00e7";
        v178[2] = v176;
        v282 = InternalUtil.invokeMethodHandle();
        v282 = InternalUtil.spreadOf();
        v184 = NewGlobalRef(v282);
        v282 = sub_46EF4360ED20(a1, 5727, v184);
        // label LABEL_29:
        v27 = env;
        v28 = NativeSupport.raw(a1, 3, Object.class, 0);
        v28[0] = v81;
        v34 = Long.valueOf();
        v28[1] = v34;
        v35 = Long.valueOf();
        v28[2] = v35;
        v39 = InternalUtil.invokeSpread();
        v283 = (int)(v39.booleanValue());
        v284 = v283;
        if (v283 != 0) {
            if (((int)v283) != 0) {
                v283 = 1;
                // goto LABEL_135;
            }
            // label LABEL_134:
            v283 = 0;
        }
        // label LABEL_135:
        v283 = Boolean.valueOf(v283);
        return null;
        // goto LABEL_74;
        // goto LABEL_235;
        // goto LABEL_74;
        // goto LABEL_235;
        // label LABEL_167:
        v81 = NativeSupport.raw(a1);
        // goto LABEL_75;
        // goto LABEL_108;
        v121 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_108:
        v122 = NativeSupport.exceptionOccurred();
        // goto LABEL_109;
        v122 = NativeSupport.raw(a1);
        // label LABEL_109:
        v125 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_126:
            // goto LABEL_204;
        }
        if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
            if ((v122 instanceof Pl) == 0) {
                // goto LABEL_204;
            }
            // label LABEL_190:
            // goto LABEL_191;
        }
        if (((int)(NativeSupport.raw(5725, v282))) != 0) {
            // label LABEL_112:
            v128 = env;
            v129 = NativeSupport.raw(a1, 3, Object.class, 0);
            v129[0] = v122;
            v135 = Long.valueOf();
            v129[1] = v135;
            v136 = Long.valueOf();
            v129[2] = v136;
            v140 = InternalUtil.invokeSpread();
            if (v140 != 0) {
                Throw();
            } else {
                v262 = env;
                if (NullPointerException.class == 0) {
                    v143 = NativeSupport.raw(a1);
                    // goto LABEL_188;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_132;
            // goto LABEL_187;
        }
        // label LABEL_132:
        v143 = NativeSupport.exceptionOccurred();
        // label LABEL_188:
        v84 = env;
        if (Pl.class == 0) {
            // goto LABEL_203;
        }
        if ((NativeSupport.raw(a1, v143, Pl.class)) == 0) {
            // goto LABEL_204;
        }
        // goto LABEL_190;
        v128 = env;
        if (Class.class == 0) {
            // goto LABEL_187;
        }
        v186 = NativeSupport.raw(a1, 3, Class.class, 0);
        v128 = env;
        // label LABEL_187:
        v143 = NativeSupport.raw(a1);
        // goto LABEL_188;
        NativeSupport.raw(a1, v186, 2, v189);
        if (methodType == 0) {
            // goto LABEL_132;
        }
        v193 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        // goto LABEL_132;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_132;
        }
        v195 = env;
        if (self.findStatic == 0) {
            v143 = NativeSupport.raw(a1);
            // goto LABEL_188;
        }
        v276 = NativeSupport.raw(a1, "d");
        v142.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_126;
        }
        v200 = env;
        if (Class.class == 0) {
            // goto LABEL_252;
        }
        v201 = NativeSupport.raw(a1, 3, Class.class, 0, v276, v193, MethodHandles.Lookup.class, v282);
        v200 = env;
        if (Object.class == 0) {
            // goto LABEL_252;
        }
        NativeSupport.raw(a1, v201, 0, Object.class);
        v206 = env;
        if (Long.TYPE == 0) {
            v212 = NativeSupport.raw(a1);
            // goto LABEL_253;
        }
        v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v201[1] = v208;
        v201[2] = Long.TYPE;
        v211 = Object.methodType();
        v200 = env;
        v264 = NativeSupport.raw(a1, 3, Object.class, 0, v201);
        v264[0] = v142;
        v264[1] = "o";
        v264[2] = v211;
        v282 = InternalUtil.invokeMethodHandle();
        v282 = InternalUtil.spreadOf();
        v270 = NewGlobalRef(v282);
        v282 = sub_46EF4360ED20(a1, 5725, v270);
        // goto LABEL_112;
        // goto LABEL_186;
        // label LABEL_252:
        v212 = NativeSupport.raw(a1);
        // goto LABEL_253;
        // label LABEL_186:
        v212 = NativeSupport.exceptionOccurred();
        // label LABEL_253:
        if ((v212 instanceof Pl) == 0) {
            v226 = env;
            // goto LABEL_205;
        }
        // label LABEL_191:
        if (((int)(NativeSupport.raw(5726, v282))) == 0) {
            v229 = Object.lookup();
            return null;
            v231 = new Class[3];
            v231[0] = MethodHandles.Lookup.class;
            v231[1] = String.class;
            v231[2] = MethodType.class;
            v238 = MethodType.methodType();
            return null;
            v229.findStatic();
            return null;
            v243 = new Class[3];
            v243[0] = Object.class;
            v243[1] = Long.TYPE;
            v243[2] = Long.TYPE;
            v252 = MethodType.methodType();
            v254 = new Object[3];
            v254[0] = v229;
            v254[1] = "o";
            v254[2] = v252;
            v282 = InternalUtil.invokeMethodHandle();
            v282 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v282);
            // goto LABEL_234;
        }
        // label LABEL_192:
        v215 = new Object[3];
        v215[0] = v212;
        v220 = Long.valueOf();
        v215[1] = v220;
        v221 = Long.valueOf();
        v215[2] = v221;
        v225 = InternalUtil.invokeSpread();
        if (v225 != 0) {
            v226 = env;
            // label LABEL_205:
            NativeSupport.raw(a1);
            return null;
        }
    }

    // native EA: 0x46ef42a8e6f0  ((III)Ljava/lang/Boolean;)
    // lift confidence: medium
    private Boolean lambda$new$0(int arg0, int arg1, int arg2) {
            long v7;
            long v16;
            long v20;
            long v25;
            long v26;
            long v30;
            long v36;
            long v38;
            long v45;
            long v54;
            long v57;
            long v69;
            long v71;
            long v77;
            long v80;
            long v84;
            long v85;
            long v86;
            long v87;

        v7 = (((long)arg0) << 32) | ((int)(arg1 << 16));
        v86 = 48;
        v85 = 1;
        v87 = (arg2 | v7) ^ xO.b;
        if (((int)(NativeSupport.raw(5729, v80))) == 0) {
            v36 = Object.lookup();
            return null;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v36.findStatic();
            v54 = new Class[4];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, Object.class);
            v54[1] = Integer.TYPE;
            v54[2] = Long.TYPE;
            v54[3] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v36;
            v71[1] = "\u00e7";
            v71[2] = v69;
            v80 = InternalUtil.invokeMethodHandle();
            v80 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(a1, 5729, v77);
        }
        v16 = new Object[4];
        v16[0] = self.U;
        v20 = Integer.valueOf();
        v16[1] = v20;
        v25 = Long.valueOf();
        v16[2] = v25;
        v26 = Long.valueOf();
        v16[3] = v26;
        v30 = InternalUtil.invokeSpread();
        v84 = (int)(v30.booleanValue());
        v84 = Boolean.valueOf(v84);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42a8f3a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42a8f3b0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef42a8fb40  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3DAE;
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
        if (xO.class == 0) {
            // goto LABEL_186;
        }
        if (xO.u == 0) {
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
        if (xO.u == 0) {
            // goto LABEL_183;
        }
        v129 = xO.u.get(v9);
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
        if (xO.class == 0) {
            // goto LABEL_23;
        }
        if (xO.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (xO.ab == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, xO.class, xO.ab);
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
        if (((int)(NativeSupport.raw(5737, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 5737, v84);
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
        if (((int)(NativeSupport.raw(5740, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 5740, v108);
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
                    v129 = NativeSupport.raw(a1, xO.class, xO.ab);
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
                                    if (xO.r == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= xO.r.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(5743, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 5743, v112);
                                    }
                                    if (xO.r[0] == 0) {
                                        break;
                                    }
                                    v129 = xO.r[0].getBytes(v106);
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
                                    v129 = xO.a(v129);
                                    if (xO.u == 0) {
                                        break;
                                    }
                                    v129 = xO.u.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(5742, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x4F0078002F0061);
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
                v30 = sub_46EF4360ED20(a1, 5742, v58);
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

    // native EA: 0x46ef42a91840  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef42a91910  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = xO.a(v67);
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

    // native EA: 0x46ef42a92450  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xO.class == 0) {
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
        if (xO.class == 0) {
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
        if (((int)(NativeSupport.raw(5738, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 5738, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(5739, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 5739, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(5741, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 5741, v82);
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
            super.<init>(v89, xO.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef42a93600  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x57E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (xO.db == 0) {
            // goto LABEL_206;
        }
        v158 = xO.db.get(v9);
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
        if (xO.cb == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= xO.cb.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(xO.cb, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(xO.cb, v40, 2);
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
        if (xO.fb == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = xO.fb.get(v158);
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
            if (((int)(NativeSupport.raw(5744, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 5744, v119);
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
            if (((int)(NativeSupport.raw(5745, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 5745, v125);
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
                        if (((int)(NativeSupport.raw(5749, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4F0078002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 5749, v155);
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
            if (xO.class == 0) {
                // goto LABEL_185;
            }
            if (xO.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (xO.fb == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, xO.class, xO.fb);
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
        if (xO.db == 0) {
            // goto LABEL_206;
        }
        v158 = xO.db.putIfAbsent(v9);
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

    // native EA: 0x46ef42a958e0  ((IJIIJ)I)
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

    // native EA: 0x46ef42a959b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = xO.b(v73);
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

    // native EA: 0x46ef42a965b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xO.class == 0) {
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
        if (((int)(NativeSupport.raw(5746, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 5746, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(5747, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 5747, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(5748, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 5748, v86);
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

    // native EA: 0x46ef42a97820  ((IJ)J)
    // lift confidence: low
    private static long c(int arg0, long arg1) {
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
            Object[] v198 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3E02;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (xO.hb == 0) {
            // goto LABEL_214;
        }
        v166 = xO.hb.get(v9);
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
        if (xO.gb == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= xO.gb.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(xO.gb, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(xO.gb, v40, 2);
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
        if (xO.ib == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = xO.ib.get(v166);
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
            if (((int)(NativeSupport.raw(5752, v191))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 5752, v127);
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
            if (((int)(NativeSupport.raw(5754, v190))) != 0) {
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
                v130 = sub_46EF4360ED20(a1, 5754, v133);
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
                        if (((int)(NativeSupport.raw(5759, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x4F0078002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 5759, v163);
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
            if (xO.class == 0) {
                // goto LABEL_193;
            }
            if (xO.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (xO.ib == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, xO.class, xO.ib);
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
        if (xO.hb == 0) {
            // goto LABEL_214;
        }
        v166 = xO.hb.putIfAbsent(v9);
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

    // native EA: 0x46ef42a99d00  ((IJJIJ)J)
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

    // native EA: 0x46ef42a99dd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = xO.c(v73);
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

    // native EA: 0x46ef42a9a9d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (xO.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "c");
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
        if (((int)(NativeSupport.raw(5750, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 5750, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(5751, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 5751, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(5753, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 5753, v86);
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

    // native EA: 0x46ef42a9bc40  ((JJ)I)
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
        if (xO.class == 0) {
            // goto LABEL_138;
        }
        if (xO.lb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xO.lb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= xO.lb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (xO.lb[0] != 0) {
            // goto LABEL_7;
        }
        if (xO.class == 0) {
            // goto LABEL_138;
        }
        if (xO.kb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xO.kb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= xO.kb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((xO.kb[0] != 0) && ((xO.kb[0] instanceof String) != 0)) {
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
                    v62 = (0 + ((v5 >> 35) & 0x7F)) + (((0 + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = xO.kb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (xO.kb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = xO.kb[0].toCharArray();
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
                        if (xO.class == 0) {
                            break;
                        }
                        if (xO.lb == 0) {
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
                        if (xO.lb == 0) {
                            // goto LABEL_135;
                        }
                        xO.lb[(int)v6] = v50;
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

    // native EA: 0x46ef42a9cb00  (()V)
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
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            long v355;
            long v357;
            long v359;
            long v361;
            long v363;
            long v365;
            long v367;
            long v369;
            long v371;
            long v373;
            long v375;
            long v377;
            long v379;
            long v381;
            long v383;
            long v385;
            long v387;
            long v389;
            long v391;
            long v393;
            long v395;
            long v397;
            long v399;
            long v401;
            long v403;
            long v405;
            long v407;
            long v409;
            long v411;
            long v413;
            long v415;
            long v417;
            long v419;
            long v421;
            long v423;
            long v425;
            long v427;
            long v429;
            long v431;
            long v433;
            long v434;
            long v435;
            long v436;
            long v437;
            long v438;
            long v439;
            long v440;
            long v441;
            long v442;
            long v443;
            long v444;
            long v445;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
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
            long v465;
            long v466;
            long v467;
            long v468;
            long v469;
            long v470;
            long v471;
            long v472;
            long v473;
            long v474;
            long v475;
            long v476;
            long v477;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;
            long v483;
            long v484;
            long v485;
            long v486;
            long v487;
            long v488;
            long v489;
            long v490;
            long v491;
            long v492;
            long v493;
            long v494;
            long v495;
            long v496;
            long v497;
            long v498;
            long v499;
            long v500;
            long v501;
            long v502;
            long v503;
            long v504;
            long v505;
            long v506;
            long v507;
            long v508;
            long v509;
            long v510;
            long v511;
            long v512;
            long v513;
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
            Object[] v665 = new Object[3];
            Object[] v668 = new Object[3];
            Object[] v670 = new Object[3];
            Object[] v672 = new Object[4];
            Object[] v674 = new Object[4];
            Object[] v676 = new Object[5];
            Object[] v679 = new Object[5];
            Object[] v682 = new Object[5];
            Object[] v685 = new Object[5];
            Object[] v688 = new Object[5];
            Object[] v691 = new Object[5];
            Object[] v694 = new Object[5];
            Object[] v697 = new Object[5];
            Object[] v700 = new Object[5];
            Object[] v703 = new Object[5];
            Object[] v706 = new Object[5];
            Object[] v709 = new Object[5];
            Object[] v712 = new Object[6];
            Object[] v715 = new Object[6];
            Object[] v717 = new Object[6];
            Object[] v719 = new Object[8];
            Object[] v732 = new Object[8];
            Object[] v745 = new Object[8];
            Object[] v748 = new Object[8];
            Object[] v751 = new Object[8];
            Object[] v754 = new Object[8];
            Object[] v767 = new Object[8];
            Object[] v790 = new Object[8];
            Object[] v803 = new Object[8];
            Object[] v806 = new Object[8];
            Object[] v809 = new Object[8];
            Object[] v812 = new Object[8];
            Object[] v815 = new Object[4];
            Object[] v816 = new Object[4];
            Object[] v817 = new Object[4];
            Object[] v818 = new Object[6];
            Object[] v819 = new Object[6];
            Object[] v820 = new Object[6];
            Object[] v821 = new Object[6];
            Object[] v822 = new Object[6];
            Object[] v823 = new Object[6];
            Object[] v824 = new Object[6];
            Object[] v825 = new Object[6];
            Object[] v826 = new Object[6];
            Object[] v827 = new Object[6];
            Object[] v828 = new Object[6];
            Object[] v829 = new Object[6];
            Object[] v830 = new Object[6];
            Object[] v831 = new Object[6];
            Object[] v832 = new Object[6];
            Object[] v833 = new Object[6];
            Object[] v834 = new Object[6];
            Object[] v835 = new Object[6];
            Object[] v836 = new Object[8];
            Object[] v837 = new Object[11];
            Object[] v839 = new Object[11];

        if (((int)(NativeSupport.raw(5755, v528))) != 0) {
            if (xO.kb != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x4F003E00160070);
            v528 = v43.intern();
            v45 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(env, 5755, v45);
            if (xO.kb != 0) {
                // label LABEL_7:
                xO.kb[0] = v528;
                if (((int)(NativeSupport.raw(5756, v527))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x2200710029007F);
                    v527 = v47.intern();
                    v49 = NewGlobalRef(v527);
                    v527 = sub_46EF4360ED20(env, 5756, v49);
                }
                xO.kb[1] = v527;
                if (((int)(NativeSupport.raw(5757, v526))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x1700190010003D);
                    v526 = v50.intern();
                    v52 = NewGlobalRef(v526);
                    v526 = sub_46EF4360ED20(env, 5757, v52);
                }
                xO.kb[2] = v526;
                xO.kb[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(5758, v525))) != 0) {
                    if (xO.lb != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v525 = v53.intern();
                    v55 = NewGlobalRef(v525);
                    v525 = sub_46EF4360ED20(env, 5758, v55);
                    if (xO.lb != 0) {
                        // label LABEL_23:
                        xO.lb[3] = v525;
                        if (((int)(NativeSupport.raw(5760, v524))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x2A003C00160011);
                            v524 = v56.intern();
                            v58 = NewGlobalRef(v524);
                            v524 = sub_46EF4360ED20(env, 5760, v58);
                        }
                        xO.kb[4] = v524;
                        if (((int)(NativeSupport.raw(5761, v523))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x3A000600450013);
                            v523 = v59.intern();
                            v61 = NewGlobalRef(v523);
                            v523 = sub_46EF4360ED20(env, 5761, v61);
                        }
                        xO.kb[5] = v523;
                        if (((int)(NativeSupport.raw(5762, v522))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x5C0007000C0069);
                            v522 = v62.intern();
                            v64 = NewGlobalRef(v522);
                            v522 = sub_46EF4360ED20(env, 5762, v64);
                        }
                        xO.kb[6] = v522;
                        if (((int)(NativeSupport.raw(5763, v521))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x11005E00330051);
                            v521 = v65.intern();
                            v67 = NewGlobalRef(v521);
                            v521 = sub_46EF4360ED20(env, 5763, v67);
                        }
                        xO.kb[7] = v521;
                        xO.kb[8] = Void.TYPE;
                        if (((int)(NativeSupport.raw(5764, v520))) != 0) {
                            if (xO.lb != 0) {
                                // label LABEL_45:
                                xO.lb[8] = v520;
                                if (((int)(NativeSupport.raw(5765, v519))) != 0) {
                                } else {
                                    __rdtsc();
                                    v71 = NativeSupport.newString(&0x2A0027004E002D);
                                    v519 = v71.intern();
                                    v73 = NewGlobalRef(v519);
                                    v519 = sub_46EF4360ED20(env, 5765, v73);
                                }
                                xO.kb[9] = v519;
                                if (((int)(NativeSupport.raw(5766, v518))) != 0) {
                                } else {
                                    __rdtsc();
                                    v74 = NativeSupport.newString(&0x6B00210032003D);
                                    v518 = v74.intern();
                                    v76 = NewGlobalRef(v518);
                                    v518 = sub_46EF4360ED20(env, 5766, v76);
                                }
                                xO.kb[10] = v518;
                                if (((int)(NativeSupport.raw(5767, v517))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x2E005A001C0051);
                                    v517 = v77.intern();
                                    v79 = NewGlobalRef(v517);
                                    v517 = sub_46EF4360ED20(env, 5767, v79);
                                }
                                xO.kb[11] = v517;
                                xO.kb[12] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(5768, v516))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v516 = v39.intern();
                                    v41 = NewGlobalRef(v516);
                                    v516 = sub_46EF4360ED20(env, 5768, v41);
                                }
                                if (xO.lb != 0) {
                                    xO.lb[12] = v516;
                                    if (((int)(NativeSupport.raw(5769, v515))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v80 = NativeSupport.newString(&0x41002D003E0034);
                                        v515 = v80.intern();
                                        v82 = NewGlobalRef(v515);
                                        v515 = sub_46EF4360ED20(env, 5769, v82);
                                    }
                                    xO.kb[13] = v515;
                                    if (((int)(NativeSupport.raw(5770, v514))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v84 = NativeSupport.newString(&0x48004A0068002C);
                                        v514 = v84.intern();
                                        v86 = NewGlobalRef(v514);
                                        v514 = sub_46EF4360ED20(env, 5770, v86);
                                    }
                                    xO.kb[14] = v514;
                                    if (((int)(NativeSupport.raw(5771, v513))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0xC001C00730004);
                                        v513 = v88.intern();
                                        v90 = NewGlobalRef(v513);
                                        v513 = sub_46EF4360ED20(env, 5771, v90);
                                    }
                                    xO.kb[15] = v513;
                                    if (((int)(NativeSupport.raw(5772, v512))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x45007000590034);
                                        v512 = v92.intern();
                                        v94 = NewGlobalRef(v512);
                                        v512 = sub_46EF4360ED20(env, 5772, v94);
                                    }
                                    xO.kb[16] = v512;
                                    xO.kb[17] = Float.TYPE;
                                    if (((int)(NativeSupport.raw(5773, v511))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v103 = NativeSupport.newString(stack);
                                        v511 = v103.intern();
                                        v105 = NewGlobalRef(v511);
                                        v511 = sub_46EF4360ED20(env, 5773, v105);
                                    }
                                    if (xO.lb != 0) {
                                        xO.lb[17] = v511;
                                        if (((int)(NativeSupport.raw(5774, v510))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v107 = NativeSupport.newString(&0x7E006A0071006D);
                                            v510 = v107.intern();
                                            v109 = NewGlobalRef(v510);
                                            v510 = sub_46EF4360ED20(env, 5774, v109);
                                        }
                                        xO.kb[18] = v510;
                                        if (((int)(NativeSupport.raw(5775, v509))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&0x4F000200330035);
                                            v509 = v111.intern();
                                            v113 = NewGlobalRef(v509);
                                            v509 = sub_46EF4360ED20(env, 5775, v113);
                                        }
                                        xO.kb[19] = v509;
                                        if (((int)(NativeSupport.raw(5776, v508))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&0x6E0046005B000D);
                                            v508 = v115.intern();
                                            v117 = NewGlobalRef(v508);
                                            v508 = sub_46EF4360ED20(env, 5776, v117);
                                        }
                                        xO.kb[20] = v508;
                                        if (((int)(NativeSupport.raw(5777, v507))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&0x19001D00240037);
                                            v507 = v119.intern();
                                            v121 = NewGlobalRef(v507);
                                            v507 = sub_46EF4360ED20(env, 5777, v121);
                                        }
                                        xO.kb[21] = v507;
                                        if (((int)(NativeSupport.raw(5778, v506))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&4128789);
                                            v506 = v123.intern();
                                            v125 = NewGlobalRef(v506);
                                            v506 = sub_46EF4360ED20(env, 5778, v125);
                                        }
                                        xO.kb[22] = v506;
                                        if (((int)(NativeSupport.raw(5779, v505))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v127 = NativeSupport.newString(&0x590038006A0027);
                                            v505 = v127.intern();
                                            v129 = NewGlobalRef(v505);
                                            v505 = sub_46EF4360ED20(env, 5779, v129);
                                        }
                                        xO.kb[23] = v505;
                                        if (((int)(NativeSupport.raw(5780, v504))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0xB006400040068);
                                            v504 = v131.intern();
                                            v133 = NewGlobalRef(v504);
                                            v504 = sub_46EF4360ED20(env, 5780, v133);
                                        }
                                        xO.kb[24] = v504;
                                        if (((int)(NativeSupport.raw(5781, v503))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&0x2000160072002A);
                                            v503 = v135.intern();
                                            v137 = NewGlobalRef(v503);
                                            v503 = sub_46EF4360ED20(env, 5781, v137);
                                        }
                                        xO.kb[25] = v503;
                                        if (((int)(NativeSupport.raw(5783, v502))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&0x2E0018006F);
                                            v502 = v139.intern();
                                            v141 = NewGlobalRef(v502);
                                            v502 = sub_46EF4360ED20(env, 5783, v141);
                                        }
                                        xO.kb[26] = v502;
                                        if (((int)(NativeSupport.raw(5784, v501))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v143 = NativeSupport.newString(&0x400075000E006A);
                                            v501 = v143.intern();
                                            v145 = NewGlobalRef(v501);
                                            v501 = sub_46EF4360ED20(env, 5784, v145);
                                        }
                                        xO.kb[27] = v501;
                                        if (((int)(NativeSupport.raw(5785, v500))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v500 = v147.intern();
                                            v149 = NewGlobalRef(v500);
                                            v500 = sub_46EF4360ED20(env, 5785, v149);
                                        }
                                        xO.kb[28] = v500;
                                        if (((int)(NativeSupport.raw(5787, v499))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(&0x290010003C0057);
                                            v499 = v151.intern();
                                            v153 = NewGlobalRef(v499);
                                            v499 = sub_46EF4360ED20(env, 5787, v153);
                                        }
                                        xO.kb[29] = v499;
                                        if (((int)(NativeSupport.raw(5788, v498))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v155 = NativeSupport.newString(&0x48007000640040);
                                            v498 = v155.intern();
                                            v157 = NewGlobalRef(v498);
                                            v498 = sub_46EF4360ED20(env, 5788, v157);
                                        }
                                        xO.kb[30] = v498;
                                        xO.kb[31] = Long.TYPE;
                                        if (((int)(NativeSupport.raw(5789, v497))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v166 = NativeSupport.newString(stack);
                                            v497 = v166.intern();
                                            v168 = NewGlobalRef(v497);
                                            v497 = sub_46EF4360ED20(env, 5789, v168);
                                        }
                                        if (xO.lb != 0) {
                                            xO.lb[31] = v497;
                                            if (((int)(NativeSupport.raw(5790, v496))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v170 = NativeSupport.newString(&0x25005900780052);
                                                v496 = v170.intern();
                                                v172 = NewGlobalRef(v496);
                                                v496 = sub_46EF4360ED20(env, 5790, v172);
                                            }
                                            xO.kb[32] = v496;
                                            if (((int)(NativeSupport.raw(5791, v495))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v174 = NativeSupport.newString(stack);
                                                v495 = v174.intern();
                                                v176 = NewGlobalRef(v495);
                                                v495 = sub_46EF4360ED20(env, 5791, v176);
                                            }
                                            xO.kb[33] = v495;
                                            if (((int)(NativeSupport.raw(5792, v494))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v178 = NativeSupport.newString(&0x64007F00320054);
                                                v494 = v178.intern();
                                                v180 = NewGlobalRef(v494);
                                                v494 = sub_46EF4360ED20(env, 5792, v180);
                                            }
                                            xO.kb[34] = v494;
                                            if (((int)(NativeSupport.raw(5793, v493))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v182 = NativeSupport.newString(&0x42003E0060);
                                                v493 = v182.intern();
                                                v184 = NewGlobalRef(v493);
                                                v493 = sub_46EF4360ED20(env, 5793, v184);
                                            }
                                            xO.kb[35] = v493;
                                            if (((int)(NativeSupport.raw(5794, v492))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v186 = NativeSupport.newString(&0x71000700670050);
                                                v492 = v186.intern();
                                                v188 = NewGlobalRef(v492);
                                                v492 = sub_46EF4360ED20(env, 5794, v188);
                                            }
                                            xO.kb[36] = v492;
                                            xO.kb[37] = Double.TYPE;
                                            if (((int)(NativeSupport.raw(5795, v491))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v197 = NativeSupport.newString(stack);
                                                v491 = v197.intern();
                                                v199 = NewGlobalRef(v491);
                                                v491 = sub_46EF4360ED20(env, 5795, v199);
                                            }
                                            if (xO.lb != 0) {
                                                xO.lb[37] = v491;
                                                if (((int)(NativeSupport.raw(5796, v490))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v201 = NativeSupport.newString(stack);
                                                    v490 = v201.intern();
                                                    v203 = NewGlobalRef(v490);
                                                    v490 = sub_46EF4360ED20(env, 5796, v203);
                                                }
                                                xO.kb[38] = v490;
                                                if (((int)(NativeSupport.raw(5798, v489))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v205 = NativeSupport.newString(&0x2E003B004D0047);
                                                    v489 = v205.intern();
                                                    v207 = NewGlobalRef(v489);
                                                    v489 = sub_46EF4360ED20(env, 5798, v207);
                                                }
                                                xO.kb[39] = v489;
                                                if (((int)(NativeSupport.raw(5799, v488))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v209 = NativeSupport.newString(&0x3A004200560012);
                                                    v488 = v209.intern();
                                                    v211 = NewGlobalRef(v488);
                                                    v488 = sub_46EF4360ED20(env, 5799, v211);
                                                }
                                                xO.kb[40] = v488;
                                                if (((int)(NativeSupport.raw(5800, v487))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v213 = NativeSupport.newString(stack);
                                                    v487 = v213.intern();
                                                    v215 = NewGlobalRef(v487);
                                                    v487 = sub_46EF4360ED20(env, 5800, v215);
                                                }
                                                xO.kb[41] = v487;
                                                if (((int)(NativeSupport.raw(5801, v486))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v217 = NativeSupport.newString(&0x3D00680002006E);
                                                    v486 = v217.intern();
                                                    v219 = NewGlobalRef(v486);
                                                    v486 = sub_46EF4360ED20(env, 5801, v219);
                                                }
                                                xO.kb[42] = v486;
                                                if (((int)(NativeSupport.raw(5802, v485))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v221 = NativeSupport.newString(&1310734);
                                                    v485 = v221.intern();
                                                    v223 = NewGlobalRef(v485);
                                                    v485 = sub_46EF4360ED20(env, 5802, v223);
                                                }
                                                xO.kb[43] = v485;
                                                if (((int)(NativeSupport.raw(5803, v484))) != 0) {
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
                                                    v484 = v225.intern();
                                                    v227 = NewGlobalRef(v484);
                                                    v484 = sub_46EF4360ED20(env, 5803, v227);
                                                }
                                                xO.kb[44] = v484;
                                                if (((int)(NativeSupport.raw(5805, v483))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v229 = NativeSupport.newString(stack);
                                                    v483 = v229.intern();
                                                    v231 = NewGlobalRef(v483);
                                                    v483 = sub_46EF4360ED20(env, 5805, v231);
                                                }
                                                xO.kb[45] = v483;
                                                if (((int)(NativeSupport.raw(5807, v482))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v233 = NativeSupport.newString(stack);
                                                    v482 = v233.intern();
                                                    v235 = NewGlobalRef(v482);
                                                    v482 = sub_46EF4360ED20(env, 5807, v235);
                                                }
                                                xO.kb[46] = v482;
                                                if (((int)(NativeSupport.raw(5808, v481))) != 0) {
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
                                                    v481 = v237.intern();
                                                    v239 = NewGlobalRef(v481);
                                                    v481 = sub_46EF4360ED20(env, 5808, v239);
                                                }
                                                xO.kb[47] = v481;
                                                if (((int)(NativeSupport.raw(5809, v480))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v241 = NativeSupport.newString(stack);
                                                    v480 = v241.intern();
                                                    v243 = NewGlobalRef(v480);
                                                    v480 = sub_46EF4360ED20(env, 5809, v243);
                                                }
                                                xO.kb[48] = v480;
                                                if (((int)(NativeSupport.raw(5811, v479))) != 0) {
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
                                                    v245 = NativeSupport.newString(stack);
                                                    v479 = v245.intern();
                                                    v247 = NewGlobalRef(v479);
                                                    v479 = sub_46EF4360ED20(env, 5811, v247);
                                                }
                                                xO.kb[49] = v479;
                                                if (((int)(NativeSupport.raw(5812, v478))) != 0) {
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
                                                    v249 = NativeSupport.newString(stack);
                                                    v478 = v249.intern();
                                                    v251 = NewGlobalRef(v478);
                                                    v478 = sub_46EF4360ED20(env, 5812, v251);
                                                }
                                                xO.kb[50] = v478;
                                                if (((int)(NativeSupport.raw(5813, v477))) != 0) {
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
                                                    v477 = v253.intern();
                                                    v255 = NewGlobalRef(v477);
                                                    v477 = sub_46EF4360ED20(env, 5813, v255);
                                                }
                                                xO.kb[51] = v477;
                                                if (((int)(NativeSupport.raw(5814, v476))) != 0) {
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
                                                    v257 = NativeSupport.newString(&0x4F007400310063);
                                                    v476 = v257.intern();
                                                    v259 = NewGlobalRef(v476);
                                                    v476 = sub_46EF4360ED20(env, 5814, v259);
                                                }
                                                xO.kb[52] = v476;
                                                if (((int)(NativeSupport.raw(5817, v475))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v261 = NativeSupport.newString(stack);
                                                    v475 = v261.intern();
                                                    v263 = NewGlobalRef(v475);
                                                    v475 = sub_46EF4360ED20(env, 5817, v263);
                                                }
                                                xO.kb[53] = v475;
                                                if (((int)(NativeSupport.raw(5819, v474))) != 0) {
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
                                                    v474 = v265.intern();
                                                    v267 = NewGlobalRef(v474);
                                                    v474 = sub_46EF4360ED20(env, 5819, v267);
                                                }
                                                xO.kb[54] = v474;
                                                if (((int)(NativeSupport.raw(5821, v473))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v269 = NativeSupport.newString(stack);
                                                    v473 = v269.intern();
                                                    v271 = NewGlobalRef(v473);
                                                    v473 = sub_46EF4360ED20(env, 5821, v271);
                                                }
                                                xO.kb[55] = v473;
                                                if (((int)(NativeSupport.raw(5824, v472))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v273 = NativeSupport.newString(stack);
                                                    v472 = v273.intern();
                                                    v275 = NewGlobalRef(v472);
                                                    v472 = sub_46EF4360ED20(env, 5824, v275);
                                                }
                                                xO.kb[56] = v472;
                                                if (((int)(NativeSupport.raw(5825, v471))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v277 = NativeSupport.newString(stack);
                                                    v471 = v277.intern();
                                                    v279 = NewGlobalRef(v471);
                                                    v471 = sub_46EF4360ED20(env, 5825, v279);
                                                }
                                                xO.kb[57] = v471;
                                                if (((int)(NativeSupport.raw(5826, v470))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v281 = NativeSupport.newString(stack);
                                                    v470 = v281.intern();
                                                    v283 = NewGlobalRef(v470);
                                                    v470 = sub_46EF4360ED20(env, 5826, v283);
                                                }
                                                xO.kb[58] = v470;
                                                if (((int)(NativeSupport.raw(5827, v469))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v285 = NativeSupport.newString(stack);
                                                    v469 = v285.intern();
                                                    v287 = NewGlobalRef(v469);
                                                    v469 = sub_46EF4360ED20(env, 5827, v287);
                                                }
                                                xO.kb[59] = v469;
                                                if (((int)(NativeSupport.raw(5828, v468))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v289 = NativeSupport.newString(stack);
                                                    v468 = v289.intern();
                                                    v291 = NewGlobalRef(v468);
                                                    v468 = sub_46EF4360ED20(env, 5828, v291);
                                                }
                                                xO.kb[60] = v468;
                                                if (((int)(NativeSupport.raw(5829, v467))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v293 = NativeSupport.newString(stack);
                                                    v467 = v293.intern();
                                                    v295 = NewGlobalRef(v467);
                                                    v467 = sub_46EF4360ED20(env, 5829, v295);
                                                }
                                                xO.kb[61] = v467;
                                                if (((int)(NativeSupport.raw(5830, v466))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v297 = NativeSupport.newString(stack);
                                                    v466 = v297.intern();
                                                    v299 = NewGlobalRef(v466);
                                                    v466 = sub_46EF4360ED20(env, 5830, v299);
                                                }
                                                xO.kb[62] = v466;
                                                if (((int)(NativeSupport.raw(5831, v465))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v301 = NativeSupport.newString(stack);
                                                    v465 = v301.intern();
                                                    v303 = NewGlobalRef(v465);
                                                    v465 = sub_46EF4360ED20(env, 5831, v303);
                                                }
                                                xO.kb[63] = v465;
                                                if (((int)(NativeSupport.raw(5832, v464))) != 0) {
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
                                                    v305 = NativeSupport.newString(&0x23007000110043);
                                                    v464 = v305.intern();
                                                    v307 = NewGlobalRef(v464);
                                                    v464 = sub_46EF4360ED20(env, 5832, v307);
                                                }
                                                xO.kb[64] = v464;
                                                if (((int)(NativeSupport.raw(5833, v463))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v309 = NativeSupport.newString(stack);
                                                    v463 = v309.intern();
                                                    v311 = NewGlobalRef(v463);
                                                    v463 = sub_46EF4360ED20(env, 5833, v311);
                                                }
                                                xO.kb[65] = v463;
                                                if (((int)(NativeSupport.raw(5834, v462))) != 0) {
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
                                                    v313 = NativeSupport.newString(&0x580042001D0006);
                                                    v462 = v313.intern();
                                                    v315 = NewGlobalRef(v462);
                                                    v462 = sub_46EF4360ED20(env, 5834, v315);
                                                }
                                                xO.kb[66] = v462;
                                                if (((int)(NativeSupport.raw(5835, v461))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v317 = NativeSupport.newString(stack);
                                                    v461 = v317.intern();
                                                    v319 = NewGlobalRef(v461);
                                                    v461 = sub_46EF4360ED20(env, 5835, v319);
                                                }
                                                xO.kb[67] = v461;
                                                if (((int)(NativeSupport.raw(5836, v460))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v321 = NativeSupport.newString(stack);
                                                    v460 = v321.intern();
                                                    v323 = NewGlobalRef(v460);
                                                    v460 = sub_46EF4360ED20(env, 5836, v323);
                                                }
                                                xO.kb[68] = v460;
                                                if (((int)(NativeSupport.raw(5837, v459))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v325 = NativeSupport.newString(stack);
                                                    v459 = v325.intern();
                                                    v327 = NewGlobalRef(v459);
                                                    v459 = sub_46EF4360ED20(env, 5837, v327);
                                                }
                                                xO.kb[69] = v459;
                                                if (((int)(NativeSupport.raw(5838, v458))) != 0) {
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
                                                    v329 = NativeSupport.newString(stack);
                                                    v458 = v329.intern();
                                                    v331 = NewGlobalRef(v458);
                                                    v458 = sub_46EF4360ED20(env, 5838, v331);
                                                }
                                                xO.kb[70] = v458;
                                                if (((int)(NativeSupport.raw(5839, v457))) != 0) {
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
                                                    v333 = NativeSupport.newString(&0x7002200180034);
                                                    v457 = v333.intern();
                                                    v335 = NewGlobalRef(v457);
                                                    v457 = sub_46EF4360ED20(env, 5839, v335);
                                                }
                                                xO.kb[71] = v457;
                                                if (((int)(NativeSupport.raw(5840, v456))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v337 = NativeSupport.newString(stack);
                                                    v456 = v337.intern();
                                                    v339 = NewGlobalRef(v456);
                                                    v456 = sub_46EF4360ED20(env, 5840, v339);
                                                }
                                                xO.kb[72] = v456;
                                                if (((int)(NativeSupport.raw(5841, v455))) != 0) {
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
                                                    v341 = NativeSupport.newString(stack);
                                                    v455 = v341.intern();
                                                    v343 = NewGlobalRef(v455);
                                                    v455 = sub_46EF4360ED20(env, 5841, v343);
                                                }
                                                xO.kb[73] = v455;
                                                if (((int)(NativeSupport.raw(5842, v454))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v345 = NativeSupport.newString(stack);
                                                    v454 = v345.intern();
                                                    v347 = NewGlobalRef(v454);
                                                    v454 = sub_46EF4360ED20(env, 5842, v347);
                                                }
                                                xO.kb[74] = v454;
                                                if (((int)(NativeSupport.raw(5843, v453))) != 0) {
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
                                                    v349 = NativeSupport.newString(stack);
                                                    v453 = v349.intern();
                                                    v351 = NewGlobalRef(v453);
                                                    v453 = sub_46EF4360ED20(env, 5843, v351);
                                                }
                                                xO.kb[75] = v453;
                                                if (((int)(NativeSupport.raw(5844, v452))) != 0) {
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
                                                    v353 = NativeSupport.newString(stack);
                                                    v452 = v353.intern();
                                                    v355 = NewGlobalRef(v452);
                                                    v452 = sub_46EF4360ED20(env, 5844, v355);
                                                }
                                                xO.kb[76] = v452;
                                                if (((int)(NativeSupport.raw(5845, v451))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v357 = NativeSupport.newString(stack);
                                                    v451 = v357.intern();
                                                    v359 = NewGlobalRef(v451);
                                                    v451 = sub_46EF4360ED20(env, 5845, v359);
                                                }
                                                xO.kb[77] = v451;
                                                if (((int)(NativeSupport.raw(5846, v450))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v361 = NativeSupport.newString(stack);
                                                    v450 = v361.intern();
                                                    v363 = NewGlobalRef(v450);
                                                    v450 = sub_46EF4360ED20(env, 5846, v363);
                                                }
                                                xO.kb[78] = v450;
                                                if (((int)(NativeSupport.raw(5847, v449))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v365 = NativeSupport.newString(stack);
                                                    v449 = v365.intern();
                                                    v367 = NewGlobalRef(v449);
                                                    v449 = sub_46EF4360ED20(env, 5847, v367);
                                                }
                                                xO.kb[79] = v449;
                                                if (((int)(NativeSupport.raw(5848, v448))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v369 = NativeSupport.newString(stack);
                                                    v448 = v369.intern();
                                                    v371 = NewGlobalRef(v448);
                                                    v448 = sub_46EF4360ED20(env, 5848, v371);
                                                }
                                                xO.kb[80] = v448;
                                                if (((int)(NativeSupport.raw(5849, v447))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v373 = NativeSupport.newString(stack);
                                                    v447 = v373.intern();
                                                    v375 = NewGlobalRef(v447);
                                                    v447 = sub_46EF4360ED20(env, 5849, v375);
                                                }
                                                xO.kb[81] = v447;
                                                if (((int)(NativeSupport.raw(5850, v446))) != 0) {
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
                                                    v377 = NativeSupport.newString(stack);
                                                    v446 = v377.intern();
                                                    v379 = NewGlobalRef(v446);
                                                    v446 = sub_46EF4360ED20(env, 5850, v379);
                                                }
                                                xO.kb[82] = v446;
                                                if (((int)(NativeSupport.raw(5851, v445))) != 0) {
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
                                                    v381 = NativeSupport.newString(&0x58006D0040004D);
                                                    v445 = v381.intern();
                                                    v383 = NewGlobalRef(v445);
                                                    v445 = sub_46EF4360ED20(env, 5851, v383);
                                                }
                                                xO.kb[83] = v445;
                                                if (((int)(NativeSupport.raw(5852, v444))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v385 = NativeSupport.newString(stack);
                                                    v444 = v385.intern();
                                                    v387 = NewGlobalRef(v444);
                                                    v444 = sub_46EF4360ED20(env, 5852, v387);
                                                }
                                                xO.kb[84] = v444;
                                                if (((int)(NativeSupport.raw(5853, v443))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v389 = NativeSupport.newString(stack);
                                                    v443 = v389.intern();
                                                    v391 = NewGlobalRef(v443);
                                                    v443 = sub_46EF4360ED20(env, 5853, v391);
                                                }
                                                xO.kb[85] = v443;
                                                if (((int)(NativeSupport.raw(5854, v442))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v393 = NativeSupport.newString(stack);
                                                    v442 = v393.intern();
                                                    v395 = NewGlobalRef(v442);
                                                    v442 = sub_46EF4360ED20(env, 5854, v395);
                                                }
                                                xO.kb[86] = v442;
                                                if (((int)(NativeSupport.raw(5855, v441))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v397 = NativeSupport.newString(stack);
                                                    v441 = v397.intern();
                                                    v399 = NewGlobalRef(v441);
                                                    v441 = sub_46EF4360ED20(env, 5855, v399);
                                                }
                                                xO.kb[87] = v441;
                                                if (((int)(NativeSupport.raw(5856, v440))) != 0) {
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
                                                    v401 = NativeSupport.newString(stack);
                                                    v440 = v401.intern();
                                                    v403 = NewGlobalRef(v440);
                                                    v440 = sub_46EF4360ED20(env, 5856, v403);
                                                }
                                                xO.kb[88] = v440;
                                                if (((int)(NativeSupport.raw(5857, v439))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v405 = NativeSupport.newString(stack);
                                                    v439 = v405.intern();
                                                    v407 = NewGlobalRef(v439);
                                                    v439 = sub_46EF4360ED20(env, 5857, v407);
                                                }
                                                xO.kb[89] = v439;
                                                if (((int)(NativeSupport.raw(5858, v438))) != 0) {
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
                                                    v409 = NativeSupport.newString(&0x26004E0065005C);
                                                    v438 = v409.intern();
                                                    v411 = NewGlobalRef(v438);
                                                    v438 = sub_46EF4360ED20(env, 5858, v411);
                                                }
                                                xO.kb[90] = v438;
                                                if (((int)(NativeSupport.raw(5859, v437))) != 0) {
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
                                                    v413 = NativeSupport.newString(stack);
                                                    v437 = v413.intern();
                                                    v415 = NewGlobalRef(v437);
                                                    v437 = sub_46EF4360ED20(env, 5859, v415);
                                                }
                                                xO.kb[91] = v437;
                                                if (((int)(NativeSupport.raw(5863, v436))) != 0) {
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
                                                    v417 = NativeSupport.newString(stack);
                                                    v436 = v417.intern();
                                                    v419 = NewGlobalRef(v436);
                                                    v436 = sub_46EF4360ED20(env, 5863, v419);
                                                }
                                                xO.kb[92] = v436;
                                                if (((int)(NativeSupport.raw(5866, v435))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v421 = NativeSupport.newString(stack);
                                                    v435 = v421.intern();
                                                    v423 = NewGlobalRef(v435);
                                                    v435 = sub_46EF4360ED20(env, 5866, v423);
                                                }
                                                xO.kb[93] = v435;
                                                if (((int)(NativeSupport.raw(5868, v434))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v425 = NativeSupport.newString(stack);
                                                    v434 = v425.intern();
                                                    v427 = NewGlobalRef(v434);
                                                    v434 = sub_46EF4360ED20(env, 5868, v427);
                                                }
                                                xO.kb[94] = v434;
                                                if (((int)(NativeSupport.raw(5870, v433))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v429 = NativeSupport.newString(stack);
                                                    v433 = v429.intern();
                                                    v431 = NewGlobalRef(v433);
                                                    v433 = sub_46EF4360ED20(env, 5870, v431);
                                                }
                                                xO.kb[95] = v433;
                                                return;
                                            }
        }
        }
        }
                                // label LABEL_328:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v68 = NativeSupport.newString(stack);
                            v520 = v68.intern();
                            v70 = NewGlobalRef(v520);
                            v520 = sub_46EF4360ED20(env, 5764, v70);
                            if (xO.lb != 0) {
                                // goto LABEL_45;
                            }
                        }
                        // goto LABEL_328;
                    }
                }
                // goto LABEL_328;
            }
        }
        // goto LABEL_328;
    }

    // native EA: 0x46ef42aa6a10  ((JJ)Ljava/lang/Class;)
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

        v53 = xO.a(arg0);
        v54 = v53;
        if (xO.kb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= xO.kb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((xO.kb[0] == 0) || (v15 = xO.kb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((xO.kb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (xO.class == 0) {
            // goto LABEL_41;
        }
        if (xO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (xO.lb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, xO.class, xO.lb);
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
        if (xO.class == 0) {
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
        if (xO.class == 0) {
            // goto LABEL_41;
        }
        if (xO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, xO.class, xO.kb);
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

    // native EA: 0x46ef42aa71f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42aa7670  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (xO.class == 0) {
            // goto LABEL_4;
        }
        if (xO.a == 0) {
            // goto LABEL_4;
        }
        v30 = xO.a(arg0);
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
                if (xO.class == 0) {
                    // goto LABEL_4;
                }
                if (xO.b == 0) {
                    // goto LABEL_4;
                }
                v30 = xO.b(v30);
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

    // native EA: 0x46ef42aa7a50  ((JJ)Ljava/lang/reflect/Field;)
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

        if (xO.class == 0) {
            // goto LABEL_4;
        }
        if (xO.a == 0) {
            // goto LABEL_4;
        }
        v150 = xO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xO.kb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (xO.kb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= xO.kb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (xO.kb[0] != 0) {
            v16 = xO.kb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (xO.lb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (xO.lb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < xO.lb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (xO.lb[0] != 0) {
                        v150 = xO.lb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (xO.lb[0] != 0) {
                            v150 = xO.lb[0].substring(v151);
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
                            if (xO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xO.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = xO.b(v150);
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
                            if (xO.lb[0] != 0) {
                                v150 = xO.lb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (xO.lb[0] != 0) {
                                    v150 = xO.lb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (xO.lb[0] != 0) {
                                        v150 = xO.lb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = xO.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (xO.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = xO.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (xO.kb == 0) {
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
                                                if (xO.kb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                xO.kb[(int)v151] = v124;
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
                                                        if (xO.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (xO.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = xO.b(v150);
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
                                            if (xO.lb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xO.lb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(5782, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 5782, v94);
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
                                                if (((int)(NativeSupport.raw(5786, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 5786, v148);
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
                                            if (xO.lb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xO.lb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = xO.lb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (xO.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (xO.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = xO.b(&0x859145830D089);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = xO.lb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (xO.class == 0) {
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
        v108 = xO.kb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (xO.kb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = xO.kb[0].getKey();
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

    // native EA: 0x46ef42aa9a30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42aaa1b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (xO.class == 0) {
            // goto LABEL_4;
        }
        if (xO.a == 0) {
            // goto LABEL_4;
        }
        v37 = xO.a(arg0);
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
                if (xO.class == 0) {
                    // goto LABEL_4;
                }
                if (xO.b == 0) {
                    // goto LABEL_4;
                }
                v37 = xO.b(v37);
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

    // native EA: 0x46ef42aaa610  ((JJ)Ljava/lang/reflect/Method;)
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

        if (xO.class == 0) {
            // goto LABEL_4;
        }
        if (xO.a == 0) {
            // goto LABEL_4;
        }
        v315 = xO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xO.kb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (xO.kb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= xO.kb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((xO.kb[0] == 0) || (v16 = xO.kb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = xO.kb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (xO.kb[0] != 0) {
                v315 = xO.kb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.lb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.lb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.lb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.lb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.lb[0].substring(v316);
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
        if (xO.class == 0) {
            // goto LABEL_4;
        }
        if (xO.b == 0) {
            // goto LABEL_4;
        }
        v315 = xO.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.lb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.lb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.lb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.lb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.lb[0].substring(v316);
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
                if (xO.class == 0) {
                    // goto LABEL_4;
                }
                if (xO.b == 0) {
                    // goto LABEL_4;
                }
                v315 = xO.b(v315);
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
        if (xO.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (xO.a == 0) {
                // goto LABEL_4;
            }
            v315 = xO.a(&AbstractMap.SimpleImmutableEntry.lb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.lb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(5797, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 5797, v105);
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
            if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.lb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = xO.b(&0x859145830D089);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.lb[0].getInterfaces();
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
                            if (xO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xO.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = xO.b(v315);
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
                        if (xO.kb == 0) {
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
                        if (xO.kb == 0) {
                            // goto LABEL_289;
                        }
                        xO.kb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(5804, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 5804, v172);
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
                        if (((int)(NativeSupport.raw(5806, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 5806, v197);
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
                        if (xO.kb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xO.kb[0].getName();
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
                        if (xO.kb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xO.kb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.lb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.lb[0][0];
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
                                if (((int)(NativeSupport.raw(5810, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 5810, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.lb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.lb[0].toString();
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
                        if (xO.class == 0) {
                            // goto LABEL_4;
                        }
                        if (xO.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = xO.b(&0x859145830D089);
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
            if (xO.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.kb == 0) {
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
        if (Class.kb == 0) {
            // goto LABEL_289;
        }
        Class.kb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42aadb30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 195) {
            if ((((int)v138) != 86) && (((int)v138) != 97)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 208) || (((int)v138) == 196)) {
            // label LABEL_11:
            if (xO.class == 0) {
                // goto LABEL_22;
            }
            if (xO.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (xO.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, xO.class, xO.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (xO.kb == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, xO.class, xO.kb);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (xO.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, xO.class, xO.a, arg4);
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
                        case 86:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 196:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 208:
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
        if (xO.class == 0) {
            // goto LABEL_22;
        }
        if (xO.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, xO.class, xO.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (xO.kb == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, xO.class, xO.kb);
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
        if (xO.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, xO.class, xO.a, arg4);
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
                                if (v138 == 111) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 231) {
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
        if (((int)(NativeSupport.raw(5815, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 5815, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(5816, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 5816, v110);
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
        if (((int)(NativeSupport.raw(5818, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 5818, v113);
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

    // native EA: 0x46ef42aaf950  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = xO.a(arg0);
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

    // native EA: 0x46ef42aaffd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (xO.class == 0) {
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
        if (xO.class == 0) {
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
        if (((int)(NativeSupport.raw(5820, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 5820, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(5822, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 5822, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(5823, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 5823, v79);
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
            super.<init>(v86, xO.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42ab1180  (()V)
    // lift confidence: low
    private static void _42701f5af382be83e6ce7548b0eb010e() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v56;
            long v63;
            long v70;
            long v72;
            long v73;
            long v75;
            int v79;
            int v81;
            long v82;
            long v85;
            long v86;
            long v88;
            int v102;
            int v107;
            long v114;
            long v121;
            long v126;
            long v127;
            long v129;
            long v134;
            long v135;
            long v137;
            long v141;
            long v144;
            int v145;
            long v152;
            int v155;
            int v158;
            long v165;
            long v170;
            long v172;
            long v173;
            long v175;
            int v184;
            long v189;
            long v190;
            long v192;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            int v226;
            int v228;
            long v230;
            int v231;
            long v233;
            int v234;
            long v236;
            int v237;
            long v239;
            int v240;
            int v242;
            int v246;
            long v247;
            int v248;
            long v249;
            int v250;
            long v251;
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
            long v272;
            int v281;
            long v282;
            long v284;
            long v286;
            long v287;
            long v289;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            int v314;
            long v323;
            long v329;
            long v331;
            long v337;
            long v345;
            long v352;
            long v354;
            long v360;
            long v362;
            long v366;
            long v370;
            long v374;
            long v381;
            long v388;
            long v397;
            long v404;
            long v406;
            long v412;
            long v414;
            long v418;
            long v422;
            long v426;
            long v433;
            long v438;
            long v439;
            long v441;
            long v446;
            long v447;
            long v449;
            long v453;
            long v456;
            int v465;
            int v471;
            int v472;
            long v486;
            long v491;
            long v493;
            long v494;
            long v496;
            int v506;
            long v509;
            long v510;
            long v512;
            long v516;
            long v518;
            long v520;
            long v522;
            long v524;
            long v526;
            long v528;
            long v530;
            long v532;
            int v536;
            int v538;
            long v540;
            int v541;
            long v543;
            int v544;
            long v546;
            int v547;
            long v549;
            int v550;
            int v552;
            int v556;
            long v557;
            int v558;
            long v559;
            int v560;
            long v561;
            int v562;
            long v563;
            int v564;
            long v565;
            int v566;
            long v567;
            int v568;
            long v569;
            int v570;
            long v571;
            int v584;
            int v597;
            int v598;
            long v607;
            long v613;
            long v615;
            long v622;
            long v630;
            long v640;
            long v642;
            long v643;
            long v648;
            long v650;
            long v654;
            long v658;
            long v662;
            long v674;
            long v675;
            long v676;
            long v677;
            long v680;
            long v681;
            long v682;
            long v683;
            long v684;
            long v685;
            long v687;
            long v689;
            long v690;
            long v691;
            long v692;
            long v693;
            long v716;
            long v717;
            long v720;
            long v721;
            long v722;
            long v723;
            long v724;
            long v725;
            long v726;
            long v727;
            long v728;
            long v729;
            long v730;
            long v731;
            long v732;
            long v733;
            int v817;
            int v842;
            int v845;
            Object[] v846 = new Object[2];
            Object[] v848 = new Object[2];
            Object[] v850 = new Object[2];
            Object[] v852 = new Object[2];
            Object[] v854 = new Object[4];
            Object[] v856 = new Object[4];
            Object[] v858 = new Object[4];
            Object[] v859 = new Object[4];
            Object[] v860 = new Object[8];
            Object[] v862 = new Object[6];
            Object[] v863 = new Object[133];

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
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v674 == 0) {
            // goto LABEL_640;
        }
        v674 = v674.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Gy == 0) {
            // goto LABEL_4;
        }
        v674 = odd.Gy(v674);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xO.class == 0) {
            // goto LABEL_4;
        }
        if (xO.b == 0) {
            // goto LABEL_4;
        }
        xO.b = v674;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v674 = 96;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v674 = new Object[(int)v674];
        if (v674 == 0) {
            // goto LABEL_4;
        }
        if (xO.kb == 0) {
            // goto LABEL_4;
        }
        xO.kb = v674;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v674 = 96;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v674 = new String[(int)v674];
        if (v674 == 0) {
            // goto LABEL_4;
        }
        if (xO.lb == 0) {
            // goto LABEL_4;
        }
        xO.lb = v674;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xO.a == 0) {
            // goto LABEL_4;
        }
        xO.a();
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
        v676.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_640;
        }
        super.<init>(v676);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xO.class == 0) {
            // goto LABEL_4;
        }
        if (xO.ab == 0) {
            // goto LABEL_4;
        }
        xO.ab = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xO.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = xO.b ^ 0x2FEF18E63315;
        if (((int)(NativeSupport.raw(5860, v733))) != 0) {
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
            v733 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v733);
            v30 = sub_46EF4360ED20(env, 5860, v49);
        }
        v674 = Cipher.getInstance(v30);
        v675 = (int)(((int)(v674 >>> 32)) >>> 32);
        v675 = 2;
        if (((int)(NativeSupport.raw(5862, v732))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v732 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v732);
            v35 = sub_46EF4360ED20(env, 5862, v52);
        }
        v676.m256i_i64[0] = v35;
        v676.m256i_i64[0] = SecretKeyFactory.getInstance(v676);
        v676.m256i_i32[2] = 8;
        v39 = new byte[8];
        v676.m256i_i64[1] = v39;
        if (v39 != 0) {
            v676.m256i_i64[2] = v39;
            v676.m256i_i32[6] = 0;
            v693 = HIBYTE(xO.b);
            v691 = SHIBYTE(xO.b);
            v677 = (int)(SHIBYTE(xO.b));
            if ((v676.m256i_i32[6] >= v39.length) || (v676.m256i_i32[6] < 0)) {
                // label LABEL_582:
                // goto LABEL_641;
            }
            NativeSupport.setByteArrayRegion(v39, v676.m256i_u32[6], 1, v677);
            while (1) {
                v676.m256i_i64[2] = v676.m256i_i64[1];
                v676.m256i_i32[6] = 1;
                v677 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v676.m256i_i64[1] == 0) {
                    break;
                }
                v56 = v676.m256i_i64[1].length;
                if ((v676.m256i_i32[6] >= v56) || (v676.m256i_i32[6] < 0)) {
                    // goto LABEL_582;
                }
                NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v677);
                if (0 >= 0xFF) {
                    v845 = *v676.m256i_i8;
                    *v676.m256i_i8 = v845;
                } else {
                    v54 = 0 + 1;
                }
                v676.m256i_i32[4] = ++v44;
                v676.m256i_i32[6] = 8;
                if (8 == 64) {
                    v676.m256i_i64[2] = new DESKeySpec();
                    if (v676.m256i_i64[2] != 0) {
                        *(v676.m256i_u64[2]) = *(v676.m256i_u64[1]);
                        v676.m256i_i64[1] = v676.m256i_i64[3];
                        v676.m256i_i64[2] = v676.m256i_i64[3];
                        v676.m256i_i64[3] = v676.m256i_i64[2];
                        if (v676.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v676.m256i_u64[3]);
                        if (v676.m256i_i64[0] == 0) {
                            break;
                        }
                        v676.m256i_i64[0] = v676.m256i_i64[0].generateSecret(v676.m256i_u64[1]);
                        v63 = new IvParameterSpec();
                        v676.m256i_i64[1] = v63;
                        if (v63 != 0) {
                            v676.m256i_i64[2] = v63;
                            v676.m256i_i32[6] = 8;
                            v676.m256i_i64[3] = new byte[8];
                            if (v676.m256i_i64[3] != 0) {
                                if (v676.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v676.m256i_u64[3]);
                                if (v674 == 0) {
                                    break;
                                }
                                v674.init(v675);
                                v674 = 2;
                                v70 = new String[(int)v674];
                                if (v70 != 0) {
                                    v674 = 0;
                                    if (((int)(NativeSupport.raw(5865, v731))) != 0) {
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
                                        v73 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v731 = v73.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v75 = NewGlobalRef(v731);
                                        v72 = sub_46EF4360ED20(env, 5865, v75);
                                    }
                                    v674 = sub_46EF4360F510(env, v72);
                                    v684 = v674;
                                    while (1) {
                                        v680 = v54;
                                        v683 = 0;
                                        v81 = (-1) + 1;
                                        v675 = (-1) + 1;
                                        v82 = (int)(((int)(v675 >>> 32)) >>> 32);
                                        v676.m256i_i32[2] = 16;
                                        v82 = (16 + (-1)) + 1;
                                        v676.m256i_i64[0] = v82;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v72 == 0) {
                                            // goto LABEL_640;
                                        }
                                        v674 = v72.substring(v675);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v675 = -1;
                                        if (((int)(NativeSupport.raw(5871, v730))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v86 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v730 = v86.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v88 = NewGlobalRef(v730);
                                            v85 = sub_46EF4360ED20(env, 5871, v88);
                                        }
                                        v676.m256i_i64[0] = v85;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v674 == 0) {
                                            // goto LABEL_640;
                                        }
                                        v675 = v674.getBytes(v676);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v676.m256i_i64[0] = v675;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v674 == 0) {
                                            // goto LABEL_640;
                                        }
                                        v675 = v674.doFinal(v676);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (xO.class == 0) {
                                            break;
                                        }
                                        if (xO.a == 0) {
                                            break;
                                        }
                                        v675 = xO.a(v675);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v675 == 0) {
                                            // goto LABEL_640;
                                        }
                                        v675 = v675.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v680) < 0xFF) {
                                            v102 = v680 + 1;
        }
                                        v682 = 0;
                                        v676.m256i_i32[0] = v683;
                                        v676.m256i_i64[0] = v675;
                                        if (v70 == 0) {
                                            // goto LABEL_640;
                                        }
                                        v70[(int)v683] = v675;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v674 = 16 + v81;
                                        v675 = __PAIR64__((int)(v674 >>> 32), v684);
                                        if ((16 + v81) >= ((int)v684)) {
                                            if (xO.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (xO.r == 0) {
                                                // goto LABEL_4;
                                            }
                                            xO.r = v70;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v114 = new ConcurrentHashMap();
                                            if (v114 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v114 == 0) {
                                                // goto LABEL_640;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (xO.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (xO.u == 0) {
                                                // goto LABEL_4;
                                            }
                                            xO.u = v114;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v121 = new HashMap();
                                            if (v121 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v676.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v121 == 0) {
                                                // goto LABEL_640;
                                            }
                                            super.<init>(v676);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (xO.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (xO.fb == 0) {
                                                // goto LABEL_4;
                                            }
                                            xO.fb = v121;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(5874, v729))) != 0) {
                                            } else {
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
                                                v729 = v127.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v129 = NewGlobalRef(v729);
                                                v126 = sub_46EF4360ED20(env, 5874, v129);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v674 = Cipher.getInstance(v126);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v675 = (int)(((int)(v674 >>> 32)) >>> 32);
                                            v675 = 2;
                                            if (((int)(NativeSupport.raw(5875, v728))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v135 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v728 = v135.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v137 = NewGlobalRef(v728);
                                                v134 = sub_46EF4360ED20(env, 5875, v137);
                                            }
                                            v676.m256i_i64[0] = v134;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v676.m256i_i64[0] = SecretKeyFactory.getInstance(v676);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v676.m256i_i32[2] = 8;
                                            v141 = new byte[8];
                                            v676.m256i_i64[1] = v141;
                                            if (v141 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v676.m256i_i64[2] = v141;
                                            v676.m256i_i32[6] = 0;
                                            v677 = __PAIR64__((int)(v693 >>> 32), v691);
                                            if ((v676.m256i_i32[6] >= v141.length) || (v676.m256i_i32[6] < 0)) {
                                                // goto LABEL_582;
                                            }
                                            NativeSupport.setByteArrayRegion(v141, v676.m256i_u32[6], 1, v677);
                                            while (1) {
                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                v683 = 1;
                                                v676.m256i_i32[6] = 1;
                                                v152 = ((long)(v29 << 8)) >> 56;
                                                v677 = (int)(((int)(v152 >>> 32)) >>> 32);
                                                v677 = (byte)v152;
                                                if (v676.m256i_i64[1] == 0) {
                                                    // goto LABEL_640;
                                                }
                                                v155 = v676.m256i_i64[1].length;
                                                if ((v676.m256i_i32[6] >= v155) || (v676.m256i_i32[6] < 0)) {
                                                    // goto LABEL_582;
                                                }
                                                NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v677);
                                                if (v682 >= 0xFF) {
                                                    v842 = *v676.m256i_i8;
                                                    *v676.m256i_i8 = v842;
                                                } else {
                                                    v158 = v682 + 1;
                                                }
                                                v145 = v683 + 1;
                                                v676.m256i_i32[4] = v683 + 1;
                                                v676.m256i_i32[6] = 8;
                                                v144 = 8 + 8;
                                                v687 = v158;
                                                if (v144 == 64) {
                                                    if (DESKeySpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v676.m256i_i64[2] = new DESKeySpec();
                                                    if (v676.m256i_i64[2] == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    *(v676.m256i_u64[2]) = *(v676.m256i_u64[1]);
                                                    v676.m256i_i64[1] = v676.m256i_i64[3];
                                                    v676.m256i_i64[2] = v676.m256i_i64[3];
                                                    v676.m256i_i64[3] = v676.m256i_i64[2];
                                                    if (self. >= init>) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v676.m256i_i64[2] == 0) {
                                                        // goto LABEL_640;
                                                    }
                                                    super.<init>(v676.m256i_u64[3]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (SecretKeyFactory.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.generateSecret == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v676.m256i_i64[0] == 0) {
                                                        // goto LABEL_640;
                                                    }
                                                    v676.m256i_i64[0] = v676.m256i_i64[0].generateSecret(v676.m256i_u64[1]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (IvParameterSpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v165 = new IvParameterSpec();
                                                    v676.m256i_i64[1] = v165;
                                                    if (v165 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v676.m256i_i64[2] = v165;
                                                    v676.m256i_i32[6] = 8;
                                                    v676.m256i_i64[3] = new byte[8];
                                                    if (v676.m256i_i64[3] == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (IvParameterSpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self. >= init>) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v676.m256i_i64[2] == 0) {
                                                        // goto LABEL_640;
                                                    }
                                                    super.<init>(v676.m256i_u64[3]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Cipher.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.init == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v674 == 0) {
                                                        // goto LABEL_640;
                                                    }
                                                    v674.init(v675);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v674 = 64;
                                                    v170 = new long[64];
                                                    if (v170 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v674 = 0;
                                                    if (((int)(NativeSupport.raw(5878, v727))) != 0) {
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
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v173 = NativeSupport.newString(stack);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v727 = v173.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v175 = NewGlobalRef(v727);
                                                        v172 = sub_46EF4360ED20(env, 5878, v175);
                                                    }
                                                    v674 = sub_46EF4360F510(env, v172);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v675 = 0;
                                                    v676.m256i_i32[0] = 8;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    // label LABEL_212:
                                                    v681 = v674;
                                                    v690 = v687;
                                                    v683 = 8;
                                                    if (self.substring == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v172 == 0) {
                                                        // goto LABEL_640;
                                                    }
                                                    v674 = v172.substring(v675);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (((int)(NativeSupport.raw(5893, v726))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v190 = NativeSupport.newString(stack);
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v726 = v190.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v192 = NewGlobalRef(v726);
                                                        v189 = sub_46EF4360ED20(env, 5893, v192);
                                                    }
                                                    if (self.getBytes == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v674 != 0) {
                                                        v674 = v674.getBytes(v189);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v675 = 0;
                                                        v676.m256i_i64[0] = v674;
                                                        v676.m256i_i32[2] = 0;
                                                        if (v674 != 0) {
                                                            if ((v676.m256i_i32[2] < v674.length) && (v676.m256i_i32[2] >= 0)) {
                                                                v196 = GetPrimitiveArrayCritical(v674, 0);
                                                                v676.m256i_i32[0] = *(v196 + v676.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v674, v196, 2);
                                                                v676.m256i_i64[0] = ((long)v676.m256i_u32[0]) << 56;
                                                                v676.m256i_i64[1] = v674;
                                                                v676.m256i_i32[4] = 1;
                                                                if ((v676.m256i_i32[4] < v674.length) && (v676.m256i_i32[4] >= 0)) {
                                                                    v198 = GetPrimitiveArrayCritical(v674, 0);
                                                                    v676.m256i_i32[2] = *(v198 + v676.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v674, v198, 2);
                                                                    v676.m256i_i64[2] = 2;
                                                                    v676.m256i_i64[0] = ((long)v676.m256i_u8[8]) << 48;
                                                                    v676.m256i_i64[1] = v674;
                                                                    if ((v676.m256i_i32[4] < v674.length) && (v676.m256i_i32[4] >= 0)) {
                                                                        v200 = GetPrimitiveArrayCritical(v674, 0);
                                                                        v676.m256i_i32[2] = *(v200 + v676.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v674, v200, 2);
                                                                        v676.m256i_i64[2] = 3;
                                                                        v676.m256i_i64[0] = ((long)v676.m256i_u8[8]) << 40;
                                                                        v676.m256i_i64[1] = v674;
                                                                        if ((v676.m256i_i32[4] < v674.length) && (v676.m256i_i32[4] >= 0)) {
                                                                            v202 = GetPrimitiveArrayCritical(v674, 0);
                                                                            v676.m256i_i32[2] = *(v202 + v676.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v674, v202, 2);
                                                                            v676.m256i_i64[2] = 4;
                                                                            v676.m256i_i64[0] = ((long)v676.m256i_u8[8]) << 32;
                                                                            v676.m256i_i64[1] = v674;
                                                                            if ((v676.m256i_i32[4] < v674.length) && (v676.m256i_i32[4] >= 0)) {
                                                                                v204 = GetPrimitiveArrayCritical(v674, 0);
                                                                                v676.m256i_i32[2] = *(v204 + v676.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v674, v204, 2);
                                                                                v676.m256i_i64[2] = 5;
                                                                                v676.m256i_i64[0] = (int)(v676.m256i_i32[2] << 24);
                                                                                v676.m256i_i64[1] = v674;
                                                                                if ((v676.m256i_i32[4] < v674.length) && (v676.m256i_i32[4] >= 0)) {
                                                                                    v206 = GetPrimitiveArrayCritical(v674, 0);
                                                                                    v676.m256i_i32[2] = *(v206 + v676.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v674, v206, 2);
                                                                                    v676.m256i_i64[2] = 6;
                                                                                    v676.m256i_i64[0] = v676.m256i_u8[8] << 16;
                                                                                    v676.m256i_i64[1] = v674;
                                                                                    if ((v676.m256i_i32[4] < v674.length) && (v676.m256i_i32[4] >= 0)) {
                                                                                        v208 = GetPrimitiveArrayCritical(v674, 0);
                                                                                        v676.m256i_i32[2] = *(v208 + v676.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v674, v208, 2);
                                                                                        v676.m256i_i64[2] = 7;
                                                                                        v676.m256i_i64[0] = (int)(v676.m256i_i16[4] << 8);
                                                                                        v676.m256i_i64[1] = v674;
                                                                                        if ((v676.m256i_i32[4] < v674.length) && (v676.m256i_i32[4] >= 0)) {
                                                                                            v210 = GetPrimitiveArrayCritical(v674, 0);
                                                                                            v676.m256i_i32[2] = *(v210 + v676.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v674, v210, 2);
                                                                                            v676.m256i_i64[0] = v676.m256i_u8[8];
                                                                                            v676.m256i_i64[1] = 0xFFFFFFFF;
                                                                                            *(v676.m256i_u64[1]) = *v676.m256i_i8;
                                                                                            v676.m256i_i64[0] = v676.m256i_i64[2];
                                                                                            v676.m256i_i32[2] = 8;
                                                                                            v212 = new byte[8];
                                                                                            v676.m256i_i64[1] = v212;
                                                                                            if (v212 == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v692 = 0 + 1;
                                                                                            while (1) {
                                                                                                v690 = v683;
                                                                                                v685 = v681;
                                                                                                v717 = v692;
                                                                                                v676.m256i_i64[2] = v212;
                                                                                                v676.m256i_i32[6] = 0;
                                                                                                v677 = (int)(SHIBYTE(v676.m256i_i64[1]));
                                                                                                if (v676.m256i_i32[6] >= v212.length) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v212, v676.m256i_u32[6], 1, v677);
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v676.m256i_i32[6] = 1;
                                                                                                v677 = (int)(SBYTE6(v676.m256i_i64[1]));
                                                                                                v226 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[6] >= v226) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v677);
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v676.m256i_i32[6] = 2;
                                                                                                v677 = (int)(SBYTE5(v676.m256i_i64[1]));
                                                                                                v228 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[6] >= v228) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v677);
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v676.m256i_i32[6] = 3;
                                                                                                v230 = (int)(v676.m256i_i64[1] >>> 32);
                                                                                                v230 = SBYTE4(v676.m256i_i64[1]);
                                                                                                v231 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[6] >= v231) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v230);
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v676.m256i_i32[6] = 4;
                                                                                                v233 = v676.m256i_i64[1] >> 24;
                                                                                                v233 = SBYTE3(v676.m256i_i64[1]);
                                                                                                v234 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[6] >= v234) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v233);
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v676.m256i_i32[6] = 5;
                                                                                                v236 = v676.m256i_i64[1] >> 16;
                                                                                                v236 = SBYTE2(v676.m256i_i64[1]);
                                                                                                v237 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[6] >= v237) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v236);
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v676.m256i_i32[6] = 6;
                                                                                                v239 = v676.m256i_i64[1] >> 8;
                                                                                                v239 = SBYTE1(v676.m256i_i64[1]);
                                                                                                v240 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[6] >= v240) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v239);
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v676.m256i_i32[6] = 7;
                                                                                                v677 = (int)(((int)(v676.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                v677 = (byte)v676.m256i_i64[1];
                                                                                                v242 = v676.m256i_i64[1].length;
                                                                                                if ((v676.m256i_i32[6] >= v242) || (v676.m256i_i32[6] < 0)) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v677);
                                                                                                v676.m256i_i64[1] = v674;
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                if (Cipher.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.doFinal == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v676.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_640;
                                                                                                }
                                                                                                v676.m256i_i64[1] = v676.m256i_i64[1].doFinal(v676.m256i_u64[2]);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v676.m256i_i32[4] = 0;
                                                                                                if (v676.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_640;
                                                                                                }
                                                                                                v246 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[4] >= v246) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[4] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v247 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                v676.m256i_i32[2] = *(v247 + v676.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v247, 2);
                                                                                                v676.m256i_i64[1] = ((long)v676.m256i_u32[2]) << 56;
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v676.m256i_i32[6] = 1;
                                                                                                v248 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[6] >= v248) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v249 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                v676.m256i_i32[4] = *(v249 + v676.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v249, 2);
                                                                                                v676.m256i_i64[3] = 2;
                                                                                                v676.m256i_i64[1] = ((long)v676.m256i_u8[16]) << 48;
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v250 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[6] >= v250) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v251 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                v676.m256i_i32[4] = *(v251 + v676.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v251, 2);
                                                                                                v676.m256i_i64[3] = 3;
                                                                                                v676.m256i_i64[1] = ((long)v676.m256i_u8[16]) << 40;
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v252 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[6] >= v252) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v253 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                v676.m256i_i32[4] = *(v253 + v676.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v253, 2);
                                                                                                v676.m256i_i64[3] = 4;
                                                                                                v676.m256i_i64[1] = ((long)v676.m256i_u8[16]) << 32;
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v254 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[6] >= v254) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v255 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                v676.m256i_i32[4] = *(v255 + v676.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v255, 2);
                                                                                                v676.m256i_i64[3] = 5;
                                                                                                v676.m256i_i64[1] = (int)(v676.m256i_i32[4] << 24);
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v256 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[6] >= v256) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v257 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                v676.m256i_i32[4] = *(v257 + v676.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v257, 2);
                                                                                                v676.m256i_i64[3] = 6;
                                                                                                v676.m256i_i64[1] = v676.m256i_u8[16] << 16;
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v258 = v676.m256i_i64[1].length;
                                                                                                if (v676.m256i_i32[6] >= v258) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v676.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v259 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                v676.m256i_i32[4] = *(v259 + v676.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v259, 2);
                                                                                                v676.m256i_i64[3] = 7;
                                                                                                v676.m256i_i64[1] = (int)(v676.m256i_i16[8] << 8);
                                                                                                v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                v260 = v676.m256i_i64[1].length;
                                                                                                if ((v676.m256i_i32[6] >= v260) || (v676.m256i_i32[6] < 0)) {
                                                                                                    break;
                                                                                                }
                                                                                                v261 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                v676.m256i_i32[4] = *(v261 + v676.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v261, 2);
                                                                                                v676.m256i_i64[3] = 255;
                                                                                                v676.m256i_i64[1] = v676.m256i_u8[16];
                                                                                                *(v676.m256i_u64[1]) = *v676.m256i_i8;
                                                                                                v676.m256i_i64[0] = v676.m256i_i64[2];
                                                                                                if (v690 >= 0xFF) {
                                                                                                } else {
                                                                                                    v262 = v690 + 1;
                                                                                                }
                                                                                                v687 = v262;
                                                                                                if (v676.m256i_i32[2] != 0) {
                                                                                                    if (v170 == 0) {
                                                                                                        // goto LABEL_640;
                                                                                                    }
                                                                                                    if ((((int)v675) >= v170.length) || (((int)v675) < 0)) {
                                                                                                        // goto LABEL_582;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v170, (int)v675, 1, v676.m256i_i64[0]);
                                                                                                    v674 = v690;
                                                                                                    v675 = v685;
                                                                                                    if (((int)v690) < ((int)v685)) {
                                                                                                        if (((int)v687) == 255) {
                                                                                                        } else {
                                                                                                            v314 = v687 + 1;
                                                                                                        }
                                                                                                        v675 = v690;
                                                                                                        v184 = v690 + 8;
                                                                                                        v676.m256i_i32[0] = v690 + 8;
                                                                                                        // goto LABEL_212;
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(5896, v725))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v282 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v725 = v282.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v284 = NewGlobalRef(v725);
                                                                                                        v272 = sub_46EF4360ED20(env, 5896, v284);
                                                                                                    }
                                                                                                    v674 = sub_46EF4360F510(env, v272);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                } else {
                                                                                                    if (v674 == 0) {
                                                                                                        // goto LABEL_640;
                                                                                                    }
                                                                                                    if ((((int)v272) >= v674.length) || (((int)v272) < 0)) {
                                                                                                        // goto LABEL_582;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v170, (int)v272, 1, v676.m256i_i64[0]);
                                                                                                    v674 = v690;
                                                                                                    v675 = v685;
                                                                                                    if (((int)v690) >= ((int)v685)) {
                                                                                                        xO.cb = v170;
                                                                                                        v323 = new ConcurrentHashMap();
                                                                                                        if (v323 != 0) {
                                                                                                            if (v323 == 0) {
                                                                                                                // goto LABEL_640;
                                                                                                            }
                                                                                                            super.<init>();
                                                                                                            xO.db = v323;
                                                                                                            v674 = 1692;
                                                                                                            v676.m256i_i64[0] = 0x69FF7CD2011D9D26;
                                                                                                            v675 = xO.b ^ 0x69FF533D19FBAE33;
                                                                                                            if (((int)(NativeSupport.raw(5901, v689))) == 0) {
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (lookup == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v329 = Object.lookup();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v331 = new Class[3];
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v331[0] = MethodHandles.Lookup.class;
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v331[1] = String.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v331[2] = MethodType.class;
                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v337 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (self.findStatic == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v329.findStatic();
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
                                                                                                                v345 = new Class[2];
                                                                                                                v345[0] = Integer.TYPE;
                                                                                                                if (Long.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Long.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v345[1] = Long.TYPE;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v352 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v354 = new Object[3];
                                                                                                                v354[0] = v329;
                                                                                                                v354[1] = "q";
                                                                                                                v354[2] = v352;
                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v689 = InternalUtil.invokeMethodHandle();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v689 = InternalUtil.spreadOf();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v360 = NewGlobalRef(v689);
                                                                                                                v689 = sub_46EF4360ED20(env, 5901, v360);
                                                                                                            }
                                                                                                            v362 = new Object[2];
                                                                                                            v366 = Integer.valueOf();
                                                                                                            v362[0] = v366;
                                                                                                            v370 = Long.valueOf();
                                                                                                            v362[1] = v370;
                                                                                                            v374 = InternalUtil.invokeSpread();
                                                                                                            v674 = v374.intValue();
                                                                                                            xO.h = (int)v674;
                                                                                                            v674 = 26943;
                                                                                                            v676.m256i_i64[0] = 0x1362DE8D17AE72B3;
                                                                                                            v675 = xO.b ^ 0x1362F1620F4841A6;
                                                                                                            if (((int)(NativeSupport.raw(5902, v689))) == 0) {
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (lookup == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v685 = Object.lookup();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v381 = new Class[3];
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v381[0] = MethodHandles.Lookup.class;
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v381[1] = String.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v381[2] = MethodType.class;
                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v388 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (self.findStatic == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v685.findStatic();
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
                                                                                                                v397 = new Class[2];
                                                                                                                v397[0] = Integer.TYPE;
                                                                                                                if (Long.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Long.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v397[1] = Long.TYPE;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v404 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v406 = new Object[3];
                                                                                                                v406[0] = v685;
                                                                                                                v406[1] = "q";
                                                                                                                v406[2] = v404;
                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v689 = InternalUtil.invokeMethodHandle();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v689 = InternalUtil.spreadOf();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v412 = NewGlobalRef(v689);
                                                                                                                v689 = sub_46EF4360ED20(env, 5902, v412);
                                                                                                            }
                                                                                                            v414 = new Object[2];
                                                                                                            v418 = Integer.valueOf();
                                                                                                            v414[0] = v418;
                                                                                                            v422 = Long.valueOf();
                                                                                                            v414[1] = v422;
                                                                                                            v426 = InternalUtil.invokeSpread();
                                                                                                            v674 = v426.intValue();
                                                                                                            xO.G = (int)v674;
                                                                                                            v433 = new HashMap();
                                                                                                            if (v433 != 0) {
                                                                                                                v676.m256i_i32[0] = 13;
                                                                                                                if (v433 == 0) {
                                                                                                                    // goto LABEL_640;
                                                                                                                }
                                                                                                                super.<init>(v676);
                                                                                                                xO.ib = v433;
                                                                                                                if (((int)(NativeSupport.raw(5904, v723))) != 0) {
                                                                                                                } else {
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    v439 = NativeSupport.newString(stack);
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (self.intern == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v723 = v439.intern();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v441 = NewGlobalRef(v723);
                                                                                                                    v438 = sub_46EF4360ED20(env, 5904, v441);
                                                                                                                }
                                                                                                                if (Cipher.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Cipher.getInstance == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v674 = Cipher.getInstance(v438);
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v675 = (int)(((int)(v674 >>> 32)) >>> 32);
                                                                                                                v675 = 2;
                                                                                                                if (((int)(NativeSupport.raw(5905, v722))) != 0) {
                                                                                                                } else {
                                                                                                                    __rdtsc();
                                                                                                                    v447 = NativeSupport.newString(&4522052);
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (self.intern == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v722 = v447.intern();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v449 = NewGlobalRef(v722);
                                                                                                                    v446 = sub_46EF4360ED20(env, 5905, v449);
                                                                                                                }
                                                                                                                v676.m256i_i64[0] = v446;
                                                                                                                if (SecretKeyFactory.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (SecretKeyFactory.getInstance == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v676.m256i_i64[0] = SecretKeyFactory.getInstance(v676);
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v676.m256i_i32[2] = 8;
                                                                                                                v453 = new byte[8];
                                                                                                                v676.m256i_i64[1] = v453;
                                                                                                                if (v453 == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v676.m256i_i64[2] = v453;
                                                                                                                v676.m256i_i32[6] = 0;
                                                                                                                v677 = __PAIR64__((int)(v693 >>> 32), v691);
                                                                                                                if ((v676.m256i_i32[6] >= v453.length) || (v676.m256i_i32[6] < 0)) {
                                                                                                                    // goto LABEL_582;
                                                                                                                }
                                                                                                                NativeSupport.setByteArrayRegion(v453, v676.m256i_u32[6], 1, v677);
                                                                                                                while (1) {
                                                                                                                    v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                    v690 = 1;
                                                                                                                    v676.m256i_i32[6] = 1;
                                                                                                                    v677 = (int)((byte)(((long)(v29 << 8)) >> 56));
                                                                                                                    if (v676.m256i_i64[1] == 0) {
                                                                                                                        // goto LABEL_640;
                                                                                                                    }
                                                                                                                    v471 = v676.m256i_i64[1].length;
                                                                                                                    if ((v676.m256i_i32[6] >= v471) || (v676.m256i_i32[6] < 0)) {
                                                                                                                        // goto LABEL_582;
                                                                                                                    }
                                                                                                                    NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v677);
                                                                                                                    if (v687 >= 0xFF) {
                                                                                                                        v817 = *v676.m256i_i8;
                                                                                                                        *v676.m256i_i8 = v817;
                                                                                                                    } else {
                                                                                                                        v472 = v687 + 1;
                                                                                                                    }
                                                                                                                    v691 = v472;
                                                                                                                    v465 = v690 + 1;
                                                                                                                    v676.m256i_i32[4] = v690 + 1;
                                                                                                                    v676.m256i_i32[6] = 8;
                                                                                                                    v456 = 8 + 8;
                                                                                                                    v687 = v691;
                                                                                                                    if (v456 == 64) {
                                                                                                                        v676.m256i_i64[2] = new DESKeySpec();
                                                                                                                        if (v676.m256i_i64[2] != 0) {
                                                                                                                            *(v676.m256i_u64[2]) = *(v676.m256i_u64[1]);
                                                                                                                            v676.m256i_i64[1] = v676.m256i_i64[3];
                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[3];
                                                                                                                            v676.m256i_i64[3] = v676.m256i_i64[2];
                                                                                                                            if (v676.m256i_i64[2] == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            super.<init>(v676.m256i_u64[3]);
                                                                                                                            if (v676.m256i_i64[0] == 0) {
                                                                                                                                // goto LABEL_640;
                                                                                                                            }
                                                                                                                            v676.m256i_i64[0] = v676.m256i_i64[0].generateSecret(v676.m256i_u64[1]);
                                                                                                                            v486 = new IvParameterSpec();
                                                                                                                            v676.m256i_i64[1] = v486;
                                                                                                                            if (v486 != 0) {
                                                                                                                                v676.m256i_i64[2] = v486;
                                                                                                                                v676.m256i_i32[6] = 8;
                                                                                                                                v676.m256i_i64[3] = new byte[8];
                                                                                                                                if (v676.m256i_i64[3] != 0) {
                                                                                                                                    if (v676.m256i_i64[2] == 0) {
                                                                                                                                        // goto LABEL_640;
                                                                                                                                    }
                                                                                                                                    super.<init>(v676.m256i_u64[3]);
                                                                                                                                    if (v674 == 0) {
                                                                                                                                        // goto LABEL_640;
                                                                                                                                    }
                                                                                                                                    v674.init(v675);
                                                                                                                                    v674 = 2;
                                                                                                                                    v491 = new long[2];
                                                                                                                                    if (v491 != 0) {
                                                                                                                                        v674 = 0;
                                                                                                                                        if (((int)(NativeSupport.raw(5909, v721))) != 0) {
                                                                                                                                        } else {
                                                                                                                                            __rdtsc();
                                                                                                                                            __rdtsc();
                                                                                                                                            __rdtsc();
                                                                                                                                            __rdtsc();
                                                                                                                                            v494 = NativeSupport.newString(stack);
                                                                                                                                            if (String.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (self.intern == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v721 = v494.intern();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v496 = NewGlobalRef(v721);
                                                                                                                                            v493 = sub_46EF4360ED20(env, 5909, v496);
                                                                                                                                        }
                                                                                                                                        v674 = sub_46EF4360F510(env, v493);
                                                                                                                                        v675 = 0;
                                                                                                                                        v676.m256i_i32[0] = 8;
                                                                                                                                        v682 = v691;
                                                                                                                                        while (1) {
                                                                                                                                            v681 = 0;
                                                                                                                                            v716 = v682;
                                                                                                                                            v682 = 8;
                                                                                                                                            if (self.substring == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (v493 == 0) {
                                                                                                                                                // goto LABEL_640;
                                                                                                                                            }
                                                                                                                                            v674 = v493.substring(v675);
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (((int)(NativeSupport.raw(5910, v720))) != 0) {
                                                                                                                                            } else {
                                                                                                                                                __rdtsc();
                                                                                                                                                __rdtsc();
                                                                                                                                                __rdtsc();
                                                                                                                                                v510 = NativeSupport.newString(stack);
                                                                                                                                                if (self.intern == 0) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v720 = v510.intern();
                                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                                    // goto LABEL_4;
                                                                                                                                                }
                                                                                                                                                v512 = NewGlobalRef(v720);
                                                                                                                                                v509 = sub_46EF4360ED20(env, 5910, v512);
                                                                                                                                            }
                                                                                                                                            if (self.getBytes == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (v674 == 0) {
                                                                                                                                                // goto LABEL_640;
                                                                                                                                            }
                                                                                                                                            v674 = v674.getBytes(v509);
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v675 = v681;
                                                                                                                                            v676.m256i_i64[0] = v674;
                                                                                                                                            v676.m256i_i32[2] = 0;
                                                                                                                                            if (v674 == 0) {
                                                                                                                                                // goto LABEL_640;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[2] >= v674.length) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[2] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v516 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                                                            v676.m256i_i32[0] = *(v516 + v676.m256i_i32[2]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v674, v516, 2);
                                                                                                                                            v676.m256i_i64[0] = ((long)v676.m256i_u32[0]) << 56;
                                                                                                                                            v676.m256i_i64[1] = v674;
                                                                                                                                            v676.m256i_i32[4] = 1;
                                                                                                                                            if (v676.m256i_i32[4] >= v674.length) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[4] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v518 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                                                            v676.m256i_i32[2] = *(v518 + v676.m256i_i32[4]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v674, v518, 2);
                                                                                                                                            v676.m256i_i64[2] = 2;
                                                                                                                                            v676.m256i_i64[0] = ((long)v676.m256i_u8[8]) << 48;
                                                                                                                                            v676.m256i_i64[1] = v674;
                                                                                                                                            if (v676.m256i_i32[4] >= v674.length) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[4] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v520 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                                                            v676.m256i_i32[2] = *(v520 + v676.m256i_i32[4]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v674, v520, 2);
                                                                                                                                            v676.m256i_i64[2] = 3;
                                                                                                                                            v676.m256i_i64[0] = ((long)v676.m256i_u8[8]) << 40;
                                                                                                                                            v676.m256i_i64[1] = v674;
                                                                                                                                            if (v676.m256i_i32[4] >= v674.length) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[4] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v522 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                                                            v676.m256i_i32[2] = *(v522 + v676.m256i_i32[4]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v674, v522, 2);
                                                                                                                                            v676.m256i_i64[2] = 4;
                                                                                                                                            v676.m256i_i64[0] = ((long)v676.m256i_u8[8]) << 32;
                                                                                                                                            v676.m256i_i64[1] = v674;
                                                                                                                                            if (v676.m256i_i32[4] >= v674.length) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[4] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v524 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                                                            v676.m256i_i32[2] = *(v524 + v676.m256i_i32[4]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v674, v524, 2);
                                                                                                                                            v676.m256i_i64[2] = 5;
                                                                                                                                            v676.m256i_i64[0] = (int)(v676.m256i_i32[2] << 24);
                                                                                                                                            v676.m256i_i64[1] = v674;
                                                                                                                                            if (v676.m256i_i32[4] >= v674.length) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[4] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v526 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                                                            v676.m256i_i32[2] = *(v526 + v676.m256i_i32[4]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v674, v526, 2);
                                                                                                                                            v676.m256i_i64[2] = 6;
                                                                                                                                            v676.m256i_i64[0] = v676.m256i_u8[8] << 16;
                                                                                                                                            v676.m256i_i64[1] = v674;
                                                                                                                                            if (v676.m256i_i32[4] >= v674.length) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[4] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v528 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                                                            v676.m256i_i32[2] = *(v528 + v676.m256i_i32[4]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v674, v528, 2);
                                                                                                                                            v676.m256i_i64[2] = 7;
                                                                                                                                            v676.m256i_i64[0] = (int)(v676.m256i_i16[4] << 8);
                                                                                                                                            v676.m256i_i64[1] = v674;
                                                                                                                                            if ((v676.m256i_i32[4] >= v674.length) || (v676.m256i_i32[4] < 0)) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v530 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                                                            v676.m256i_i32[2] = *(v530 + v676.m256i_i32[4]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v674, v530, 2);
                                                                                                                                            v676.m256i_i64[0] = v676.m256i_u8[8];
                                                                                                                                            v676.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                                                            *(v676.m256i_u64[1]) = *v676.m256i_i8;
                                                                                                                                            v676.m256i_i64[0] = v676.m256i_i64[2];
                                                                                                                                            v676.m256i_i32[2] = 8;
                                                                                                                                            v532 = new byte[8];
                                                                                                                                            v676.m256i_i64[1] = v532;
                                                                                                                                            if (v532 == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v676.m256i_i64[2] = v532;
                                                                                                                                            v676.m256i_i32[6] = 0;
                                                                                                                                            v677 = (int)(SHIBYTE(v676.m256i_u64[1]));
                                                                                                                                            if (v676.m256i_i32[6] >= v532.length) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            NativeSupport.setByteArrayRegion(v532, v676.m256i_u32[6], 1, v677);
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v676.m256i_i32[6] = 1;
                                                                                                                                            v677 = (int)(SBYTE6(v676.m256i_u64[1]));
                                                                                                                                            v536 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[6] >= v536) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v677);
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v676.m256i_i32[6] = 2;
                                                                                                                                            v677 = (int)(SBYTE5(v676.m256i_u64[1]));
                                                                                                                                            v538 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[6] >= v538) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v677);
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v676.m256i_i32[6] = 3;
                                                                                                                                            v540 = (int)(v676.m256i_u64[1] >>> 32);
                                                                                                                                            v540 = SBYTE4(v676.m256i_u64[1]);
                                                                                                                                            v541 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[6] >= v541) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v540);
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v676.m256i_i32[6] = 4;
                                                                                                                                            v543 = v676.m256i_u64[1] >> 24;
                                                                                                                                            v543 = SBYTE3(v676.m256i_u64[1]);
                                                                                                                                            v544 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[6] >= v544) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v543);
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v676.m256i_i32[6] = 5;
                                                                                                                                            v546 = v676.m256i_u64[1] >> 16;
                                                                                                                                            v546 = SBYTE2(v676.m256i_u64[1]);
                                                                                                                                            v547 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[6] >= v547) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v546);
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v676.m256i_i32[6] = 6;
                                                                                                                                            v549 = v676.m256i_u64[1] >> 8;
                                                                                                                                            v549 = SBYTE1(v676.m256i_u64[1]);
                                                                                                                                            v550 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[6] >= v550) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v549);
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v676.m256i_i32[6] = 7;
                                                                                                                                            v677 = (int)(((int)(v676.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                                                            v677 = (byte)v676.m256i_u64[1];
                                                                                                                                            v552 = v676.m256i_i64[1].length;
                                                                                                                                            if ((v676.m256i_i32[6] >= v552) || (v676.m256i_i32[6] < 0)) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            NativeSupport.setByteArrayRegion(v676.m256i_i64[1], v676.m256i_u32[6], 1, v677);
                                                                                                                                            v676.m256i_i64[1] = v674;
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            if (Cipher.class == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (self.doFinal == 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i64[1] == 0) {
                                                                                                                                                // goto LABEL_640;
                                                                                                                                            }
                                                                                                                                            v676.m256i_i64[1] = v676.m256i_i64[1].doFinal(v676.m256i_u64[2]);
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            v676.m256i_i32[4] = 0;
                                                                                                                                            if (v676.m256i_i64[1] == 0) {
                                                                                                                                                // goto LABEL_640;
                                                                                                                                            }
                                                                                                                                            v556 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[4] >= v556) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[4] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v557 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                                                            v676.m256i_i32[2] = *(v557 + v676.m256i_i32[4]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v557, 2);
                                                                                                                                            v676.m256i_i64[1] = ((long)v676.m256i_u32[2]) << 56;
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v676.m256i_i32[6] = 1;
                                                                                                                                            v558 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[6] >= v558) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v559 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                                                            v676.m256i_i32[4] = *(v559 + v676.m256i_i32[6]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v559, 2);
                                                                                                                                            v676.m256i_i64[3] = 2;
                                                                                                                                            v676.m256i_i64[1] = ((long)v676.m256i_u8[16]) << 48;
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v560 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[6] >= v560) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v561 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                                                            v676.m256i_i32[4] = *(v561 + v676.m256i_i32[6]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v561, 2);
                                                                                                                                            v676.m256i_i64[3] = 3;
                                                                                                                                            v676.m256i_i64[1] = ((long)v676.m256i_u8[16]) << 40;
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v562 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[6] >= v562) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v563 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                                                            v676.m256i_i32[4] = *(v563 + v676.m256i_i32[6]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v563, 2);
                                                                                                                                            v676.m256i_i64[3] = 4;
                                                                                                                                            v676.m256i_i64[1] = ((long)v676.m256i_u8[16]) << 32;
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v564 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[6] >= v564) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v565 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                                                            v676.m256i_i32[4] = *(v565 + v676.m256i_i32[6]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v565, 2);
                                                                                                                                            v676.m256i_i64[3] = 5;
                                                                                                                                            v676.m256i_i64[1] = (int)(v676.m256i_i32[4] << 24);
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v566 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[6] >= v566) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v567 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                                                            v676.m256i_i32[4] = *(v567 + v676.m256i_i32[6]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v567, 2);
                                                                                                                                            v676.m256i_i64[3] = 6;
                                                                                                                                            v676.m256i_i64[1] = v676.m256i_u8[16] << 16;
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v568 = v676.m256i_i64[1].length;
                                                                                                                                            if (v676.m256i_i32[6] >= v568) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            if (v676.m256i_i32[6] < 0) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v569 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                                                            v676.m256i_i32[4] = *(v569 + v676.m256i_i32[6]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v569, 2);
                                                                                                                                            v676.m256i_i64[3] = 7;
                                                                                                                                            v676.m256i_i64[1] = (int)(v676.m256i_i16[8] << 8);
                                                                                                                                            v676.m256i_i64[2] = v676.m256i_i64[1];
                                                                                                                                            v570 = v676.m256i_i64[1].length;
                                                                                                                                            if ((v676.m256i_i32[6] >= v570) || (v676.m256i_i32[6] < 0)) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            v571 = GetPrimitiveArrayCritical(v676.m256i_i64[1], 0);
                                                                                                                                            v676.m256i_i32[4] = *(v571 + v676.m256i_i32[6]);
                                                                                                                                            ReleasePrimitiveArrayCritical(v676.m256i_i64[1], v571, 2);
                                                                                                                                            v676.m256i_i64[3] = 255;
                                                                                                                                            v676.m256i_i64[1] = v676.m256i_u8[16];
                                                                                                                                            *(v676.m256i_u64[1]) = *v676.m256i_i8;
                                                                                                                                            v676.m256i_i64[0] = v676.m256i_i64[2];
                                                                                                                                            if (((int)v716) < 0xFF) {
                                                                                                                                                v584 = v716 + 1;
        }
                                                                                                                                            if (v491 == 0) {
                                                                                                                                                // goto LABEL_640;
                                                                                                                                            }
                                                                                                                                            if ((((int)v675) >= v491.length) || (((int)v675) < 0)) {
                                                                                                                                                // goto LABEL_582;
                                                                                                                                            }
                                                                                                                                            SetLongArrayRegion(v491, (int)v675, 1, v676.m256i_i64[0]);
                                                                                                                                            v674 = v682;
                                                                                                                                            v675 = v674;
                                                                                                                                            if (((int)v682) >= v674) {
                                                                                                                                                xO.gb = v491;
                                                                                                                                                v607 = new ConcurrentHashMap();
                                                                                                                                                if (v607 != 0) {
                                                                                                                                                    if (v607 == 0) {
                                                                                                                                                        // goto LABEL_640;
                                                                                                                                                    }
                                                                                                                                                    super.<init>();
                                                                                                                                                    xO.hb = v607;
                                                                                                                                                    v674 = 26085;
                                                                                                                                                    v676.m256i_i64[0] = 0x437D429A9C8B4509;
                                                                                                                                                    v675 = xO.b ^ 0x437D6D75846D761C;
                                                                                                                                                    if (((int)(NativeSupport.raw(5914, v689))) == 0) {
                                                                                                                                                        if (Object.class == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        if (lookup == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v613 = Object.lookup();
                                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        // goto LABEL_4;
                                                                                                                                                        if (Class.class == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v615 = new Class[3];
                                                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v615[0] = MethodHandles.Lookup.class;
                                                                                                                                                        if (String.class == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v615[1] = String.class;
                                                                                                                                                        if (MethodType.class == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v615[2] = MethodType.class;
                                                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v622 = MethodType.methodType();
                                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        if (self.findStatic == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v613.findStatic();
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
                                                                                                                                                        v630 = new Class[2];
                                                                                                                                                        if (Integer.class == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        if (Integer.TYPE == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v630[0] = Integer.TYPE;
                                                                                                                                                        if (Long.class == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v630[1] = Long.TYPE;
                                                                                                                                                        if (MethodType.class == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v640 = MethodType.methodType();
                                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        if (Object.class == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v642 = new Object[3];
                                                                                                                                                        v642[0] = v613;
                                                                                                                                                        v643 = &aBxes[2];
                                                                                                                                                        v642[1] = v643;
                                                                                                                                                        v642[2] = v640;
                                                                                                                                                        if (InternalUtil.class == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v689 = InternalUtil.invokeMethodHandle();
                                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v689 = InternalUtil.spreadOf();
                                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                                            // goto LABEL_4;
                                                                                                                                                        }
                                                                                                                                                        v648 = NewGlobalRef(v689);
                                                                                                                                                        v689 = sub_46EF4360ED20(env, 5914, v648);
                                                                                                                                                    }
                                                                                                                                                    v650 = new Object[2];
                                                                                                                                                    v654 = Integer.valueOf();
                                                                                                                                                    v650[0] = v654;
                                                                                                                                                    v658 = Long.valueOf();
                                                                                                                                                    v650[1] = v658;
                                                                                                                                                    v662 = InternalUtil.invokeSpread();
                                                                                                                                                    v674 = v662.longValue();
                                                                                                                                                    xO.g = v674;
                                                                                                                                                }
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (0 == 255) {
                                                                                                                                            } else {
                                                                                                                                                v597 = 0 + 1;
                                                                                                                                            }
                                                                                                                                            v690 = v597;
                                                                                                                                            v675 = v682;
                                                                                                                                            v598 = v682 + 8;
                                                                                                                                            v676.m256i_i32[0] = v682 + 8;
                                                                                                                                            v506 = v681 + 1;
                                                                                                                                            v682 = v690;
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
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)v72) == 255) {
                                                                                                    } else {
                                                                                                        v281 = v72 + 1;
                                                                                                    }
                                                                                                }
                                                                                                v685 = v281;
                                                                                                v682 = v674;
                                                                                                v675 = v674;
                                                                                                v690 = v674 + 8;
                                                                                                v676.m256i_i32[0] = v674 + 8;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.substring == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v674 == 0) {
                                                                                                    // goto LABEL_640;
                                                                                                }
                                                                                                v674 = v674.substring(v675);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(5897, v724))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v287 = NativeSupport.newString(stack);
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v724 = v287.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v289 = NewGlobalRef(v724);
                                                                                                    v286 = sub_46EF4360ED20(env, 5897, v289);
                                                                                                }
                                                                                                if (self.getBytes == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v674 == 0) {
                                                                                                    // goto LABEL_640;
                                                                                                }
                                                                                                v674 = v674.getBytes(v286);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v675 = v674;
                                                                                                v676.m256i_i64[0] = v674;
                                                                                                v676.m256i_i32[2] = 0;
                                                                                                if (v674 == 0) {
                                                                                                    // goto LABEL_640;
                                                                                                }
                                                                                                if (v676.m256i_i32[2] >= v674.length) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                if (v676.m256i_i32[2] < 0) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                v292 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                v676.m256i_i32[0] = *(v292 + v676.m256i_i32[2]);
                                                                                                ReleasePrimitiveArrayCritical(v674, v292, 2);
                                                                                                v676.m256i_i64[0] = ((long)v676.m256i_u32[0]) << 56;
                                                                                                v676.m256i_i64[1] = v674;
                                                                                                v676.m256i_i32[4] = 1;
                                                                                                if (v676.m256i_i32[4] >= v674.length) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                if (v676.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                v294 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                v676.m256i_i32[2] = *(v294 + v676.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v674, v294, 2);
                                                                                                v676.m256i_i64[2] = 2;
                                                                                                v676.m256i_i64[0] = ((long)v676.m256i_u8[8]) << 48;
                                                                                                v676.m256i_i64[1] = v674;
                                                                                                if (v676.m256i_i32[4] >= v674.length) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                if (v676.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                v296 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                v676.m256i_i32[2] = *(v296 + v676.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v674, v296, 2);
                                                                                                v676.m256i_i64[2] = 3;
                                                                                                v676.m256i_i64[0] = ((long)v676.m256i_u8[8]) << 40;
                                                                                                v676.m256i_i64[1] = v674;
                                                                                                if (v676.m256i_i32[4] >= v674.length) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                if (v676.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                v298 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                v676.m256i_i32[2] = *(v298 + v676.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v674, v298, 2);
                                                                                                v676.m256i_i64[2] = 4;
                                                                                                v676.m256i_i64[0] = ((long)v676.m256i_u8[8]) << 32;
                                                                                                v676.m256i_i64[1] = v674;
                                                                                                if (v676.m256i_i32[4] >= v674.length) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                if (v676.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                v300 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                v676.m256i_i32[2] = *(v300 + v676.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v674, v300, 2);
                                                                                                v676.m256i_i64[2] = 5;
                                                                                                v676.m256i_i64[0] = (int)(v676.m256i_i32[2] << 24);
                                                                                                v676.m256i_i64[1] = v674;
                                                                                                if (v676.m256i_i32[4] >= v674.length) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                if (v676.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                v302 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                v676.m256i_i32[2] = *(v302 + v676.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v674, v302, 2);
                                                                                                v676.m256i_i64[2] = 6;
                                                                                                v676.m256i_i64[0] = v676.m256i_u8[8] << 16;
                                                                                                v676.m256i_i64[1] = v674;
                                                                                                if (v676.m256i_i32[4] >= v674.length) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                if (v676.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                v304 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                v676.m256i_i32[2] = *(v304 + v676.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v674, v304, 2);
                                                                                                v676.m256i_i64[2] = 7;
                                                                                                v676.m256i_i64[0] = (int)(v676.m256i_i16[4] << 8);
                                                                                                v676.m256i_i64[1] = v674;
                                                                                                if ((v676.m256i_i32[4] >= v674.length) || (v676.m256i_i32[4] < 0)) {
                                                                                                    // goto LABEL_582;
                                                                                                }
                                                                                                v306 = GetPrimitiveArrayCritical(v674, 0);
                                                                                                v676.m256i_i32[2] = *(v306 + v676.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v674, v306, 2);
                                                                                                *v676.m256i_i8 = v676.m256i_u8[8] | ((int)v676.m256i_u64[0]);
                                                                                                *(v676.m256i_u64[1]) = *v676.m256i_i8;
                                                                                                v676.m256i_i64[0] = v676.m256i_i64[2];
                                                                                                v676.m256i_i32[2] = 8;
                                                                                                v676.m256i_i64[1] = new byte[8];
                                                                                                v692 = v674 + 1;
                                                                                                if (v676.m256i_i64[1] == 0) {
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
                                                            // goto LABEL_582;
                                                        }
                                                    }
                                                    // goto LABEL_640;
                                                }
                                            }
                                        }
                                        v675 = 16 + v81;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v72 == 0) {
                                            // goto LABEL_640;
                                        }
                                        v674 = v72.charAt(v675);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v682) == 255) {
                                        } else {
                                            v107 = v682 + 1;
                                        }
                                        v79 = v676.m256i_i64[1] + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_640:
            // label LABEL_641:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
