package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/tt
public class tt {

    private Nh n; // La/Nh;
    private wX p; // La/wX;
    private _J D; // La/_J;
    private NN s; // La/NN;
    private wq c; // La/wq;
    private wq i; // La/wq;
    private int l; // I
    private static int g; // I
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public tt(Nh arg0, wX arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef409750c0  (()La/Nh;)
    // lift confidence: high
    public Nh Z() {
            return self.n;
    }

    // native EA: 0x46ef409751c0  (()La/wX;)
    // lift confidence: high
    public wX w() {
            return self.p;
    }

    public void i(wX arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef409752c0  (()La/_J;)
    // lift confidence: high
    public _J B() {
            return self.D;
    }

    // native EA: 0x46ef409753c0  ((La/_J;)V)
    // lift confidence: low
    public void e(_J arg0) {
            long v19;

        if ((Objects.requireNonNull(arg0, 0) instanceof _J) == 0) {
            // label LABEL_25:
            return;
        }
        self.D = Objects.requireNonNull(arg0, 0);
        v19 = Long.valueOf(tt.a ^ 0x7AC3EBFDD8B0);
        // [invalid target] tt.a ^ 0x7AC3EBFDD8B0[0] = /*value unresolved*/ null;
        self.z(tt.a ^ 0x7AC3EBFDD8B0);
        return;
        // goto LABEL_25;
    }

    public NN t() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public void J(NN arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef409759f0  (()La/tt;)
    // lift confidence: low
    public tt W() {
            long v5;

        v5 = new tt();
        if (v5 != 0) {
            super.<init>(self.n, self.p);
            if (v5 == 0) {
                // label LABEL_33:
                return null;
            }
            v5.e(self.D);
            if (v5 != 0) {
                v5.J(self.s);
                return null;
            }
            // goto LABEL_33;
        }
    }

    // native EA: 0x46ef40975f00  (()La/wq;)
    // lift confidence: high
    public wq F() {
            return self.i;
    }

    // native EA: 0x46ef40976000  (()I)
    // lift confidence: high
    public int E() {
            return self.l;
    }

    public W5 J() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public boolean Q(wX arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public i9 i(wX arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public boolean t(wX arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef40976100  (([Ljava/lang/Object;)La/i9;)
    // lift confidence: low
    private i9 q(Object[] arg0) {
            byte v12;
            long v15;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v39;
            long v40;
            long v44;
            long v49;
            long v54;
            long v55;
            long v59;
            long v61;
            long v68;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v97;
            long v104;
            long v112;
            long v115;
            long v124;
            long v126;
            long v130;
            long v133;
            long v135;
            long v142;
            long v150;
            long v153;
            long v162;
            long v164;
            long v170;
            long v174;
            long v177;
            long v182;
            long v183;
            long v187;
            long v192;
            long v194;
            long v200;
            long v208;
            long v217;
            long v219;
            long v225;
            long v227;
            long v232;
            long v233;
            long v236;
            long v239;
            long v241;
            long v248;
            long v256;
            long v265;
            long v267;
            long v271;
            long v273;
            long v278;
            long v279;
            long v283;
            long v288;
            long v290;
            long v297;
            long v305;
            long v314;
            long v316;
            long v322;
            long v324;
            long v329;
            long v330;
            long v334;
            int v336;
            long v341;
            long v347;
            long v349;
            int v356;
            long v360;
            long v365;
            long v368;
            long v372;
            long v374;
            long v380;
            long v388;
            long v397;
            long v399;
            long v403;
            long v405;
            long v407;
            long v408;
            long v415;
            long v417;
            long v421;
            long v426;
            long v429;
            long v431;
            long v437;
            long v439;
            long v445;
            long v446;
            long v450;
            long v451;
            long v454;
            long v456;
            long v458;
            long v465;
            long v470;
            long v479;
            long v481;
            long v487;
            long v489;
            int v491;
            int v492;
            long v494;
            long v496;
            long v500;
            long v502;
            long v509;
            long v514;
            long v523;
            long v525;
            long v531;
            long v536;
            long v537;
            long v541;
            long v543;
            long v545;
            long v552;
            long v556;
            long v564;
            long v566;
            long v572;
            long v574;
            long v579;
            long v580;
            long v584;
            byte v585;
            long v589;
            long v597;
            long v599;
            long v606;
            long v611;
            long v628;
            long v630;
            long v636;
            long v638;
            long v643;
            long v645;
            long v646;
            long v651;
            long v652;
            long v656;
            long v658;
            long v661;
            long v664;
            long v666;
            long v667;
            long v670;
            long v674;
            long v676;
            long v682;
            long v683;
            long v688;
            long v690;
            long v693;
            long v695;
            long v701;
            long v702;
            long v706;
            long v708;
            long v715;
            long v720;
            long v729;
            long v731;
            long v737;
            long v739;
            long v744;
            long v745;
            long v749;
            long v750;
            long v752;
            long v754;
            long v760;
            long v761;
            long v765;
            long v767;
            long v772;
            long v778;
            long v789;
            long v790;
            long v792;
            long v795;
            long v796;
            long v797;
            long v798;

        if (arg0 == 0) {
            // label LABEL_51:
            // goto LABEL_52;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_52;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // label LABEL_56:
            // label LABEL_52:
            // goto LABEL_53;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_56;
        }
        if (arg0[0] == 0) {
            // goto LABEL_51;
        }
        v15 = arg0[0].longValue();
        v19 = tt.a ^ v15;
        if (((int)(NativeSupport.raw(18098, v789))) == 0) {
            v59 = Object.lookup();
            return null;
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
            v87[1] = "\u00ef";
            v87[2] = v85;
            v789 = InternalUtil.invokeMethodHandle();
            v789 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v789);
            v789 = sub_46EF4360ED20(a1, 18098, v93);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v790 = v31.intValue();
        if (((int)(NativeSupport.raw(18099, v789))) == 0) {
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
            v126[1] = "U";
            v126[2] = v124;
            v789 = InternalUtil.invokeMethodHandle();
            v789 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v789);
            v789 = sub_46EF4360ED20(a1, 18099, v130);
        }
        v34 = new Object[3];
        v34[0] = arg0[1];
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        v44 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(18100, v789))) == 0) {
            v133 = Object.lookup();
            return null;
            v135 = new Class[3];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v142 = MethodType.methodType();
            return null;
            v133.findStatic();
            v150 = new Class[3];
            v153 = env;
            NativeSupport.raw(a1, v150, 0, Object.class);
            v150[1] = Long.TYPE;
            v150[2] = Long.TYPE;
            v162 = MethodType.methodType();
            v164 = new Object[3];
            v164[0] = v133;
            v164[1] = "U";
            v164[2] = v162;
            v789 = InternalUtil.invokeMethodHandle();
            v789 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v789);
            v789 = sub_46EF4360ED20(a1, 18100, v170);
        }
        v49 = new Object[3];
        v49[0] = self.c;
        v54 = Long.valueOf();
        v49[1] = v54;
        v55 = Long.valueOf();
        v49[2] = v55;
        v174 = InternalUtil.invokeSpread();
        v795 = ((int)(v44.intValue())) - ((int)(v174.intValue()));
        if (((int)(NativeSupport.raw(18102, v789))) == 0) {
            v372 = Object.lookup();
            return null;
            v374 = new Class[3];
            v374[0] = MethodHandles.Lookup.class;
            v374[1] = String.class;
            v374[2] = MethodType.class;
            v380 = MethodType.methodType();
            return null;
            v792 = v372.findStatic();
            v388 = new Class[3];
            v388[0] = Object.class;
            v388[1] = Long.TYPE;
            v388[2] = Long.TYPE;
            v397 = MethodType.methodType();
            v399 = new Object[3];
            v399[0] = v372;
            v399[1] = "U";
            v399[2] = v397;
            v789 = InternalUtil.invokeMethodHandle();
            v789 = InternalUtil.spreadOf();
            v403 = NewGlobalRef(v789);
            v789 = sub_46EF4360ED20(a1, 18102, v403);
        }
        v177 = new Object[3];
        v177[0] = arg0[1];
        v182 = Long.valueOf();
        v177[1] = v182;
        v183 = Long.valueOf();
        v177[2] = v183;
        v187 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(18103, v789))) == 0) {
            v192 = Object.lookup();
            return null;
            v194 = new Class[3];
            v194[0] = MethodHandles.Lookup.class;
            v194[1] = String.class;
            v194[2] = MethodType.class;
            v200 = MethodType.methodType();
            return null;
            v792 = v192.findStatic();
            v208 = new Class[3];
            v208[0] = Object.class;
            v208[1] = Long.TYPE;
            v208[2] = Long.TYPE;
            v217 = MethodType.methodType();
            v219 = new Object[3];
            v219[0] = v192;
            v219[1] = "U";
            v219[2] = v217;
            v789 = InternalUtil.invokeMethodHandle();
            v789 = InternalUtil.spreadOf();
            v225 = NewGlobalRef(v789);
            v789 = sub_46EF4360ED20(a1, 18103, v225);
        }
        v227 = new Object[3];
        v227[0] = self.c;
        v232 = Long.valueOf();
        v227[1] = v232;
        v233 = Long.valueOf();
        v227[2] = v233;
        v236 = InternalUtil.invokeSpread();
        v797 = v790;
        v796 = ((int)(v187.intValue())) - ((int)(v236.intValue()));
        if (((int)(NativeSupport.raw(18104, v789))) == 0) {
            v239 = Object.lookup();
            return null;
            v241 = new Class[3];
            v241[0] = MethodHandles.Lookup.class;
            v241[1] = String.class;
            v241[2] = MethodType.class;
            v248 = MethodType.methodType();
            return null;
            v798 = v239.findStatic();
            v256 = new Class[3];
            v256[0] = Object.class;
            v256[1] = Long.TYPE;
            v256[2] = Long.TYPE;
            v265 = MethodType.methodType();
            v267 = new Object[3];
            v267[0] = v239;
            v267[1] = "U";
            v267[2] = v265;
            v789 = InternalUtil.invokeMethodHandle();
            v789 = InternalUtil.spreadOf();
            v271 = NewGlobalRef(v789);
            v789 = sub_46EF4360ED20(a1, 18104, v271);
        }
        v273 = new Object[3];
        v273[0] = arg0[1];
        v278 = Long.valueOf();
        v273[1] = v278;
        v279 = Long.valueOf();
        v273[2] = v279;
        v283 = InternalUtil.invokeSpread();
        v790 = v283.intValue();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(18105, v789))) == 0) {
            v288 = Object.lookup();
            return null;
            v290 = new Class[3];
            v290[0] = MethodHandles.Lookup.class;
            v290[1] = String.class;
            v290[2] = MethodType.class;
            v297 = MethodType.methodType();
            return null;
            v288.findStatic();
            v305 = new Class[3];
            v305[0] = Object.class;
            v305[1] = Long.TYPE;
            v305[2] = Long.TYPE;
            v314 = MethodType.methodType();
            v316 = new Object[3];
            v316[0] = v288;
            v316[1] = "U";
            v316[2] = v314;
            v789 = InternalUtil.invokeMethodHandle();
            v789 = InternalUtil.spreadOf();
            v322 = NewGlobalRef(v789);
            v789 = sub_46EF4360ED20(a1, 18105, v322);
        }
        v324 = new Object[3];
        v324[0] = self.c;
        v329 = Long.valueOf();
        v324[1] = v329;
        v330 = Long.valueOf();
        v324[2] = v330;
        v334 = InternalUtil.invokeSpread();
        v336 = v790 - ((int)(v334.intValue()));
        return null;
        v341 = Long.valueOf(v19 ^ 0x620D3C430355);
        // [invalid target] v19 ^ 0x620D3C430355[0] = /*value unresolved*/ null;
        v347 = Integer.valueOf(v336);
        if (v336 == 0) {
            // goto LABEL_501;
        }
        v336[0] = /*value unresolved*/ null;
        v349 = Integer.valueOf(v795);
        if (v795 == 0) {
            // goto LABEL_501;
        }
        v795[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_501;
        }
        v790 = self.X(v795);
        v792 = v790;
        v356 = Integer.valueOf(v336);
        if (v336 == 0) {
            // goto LABEL_501;
        }
        v336[0] = /*value unresolved*/ null;
        v360 = Long.valueOf(v19 ^ 0x38ACDA273D37);
        // [invalid target] v19 ^ 0x38ACDA273D37[0] = /*value unresolved*/ null;
        v365 = Integer.valueOf(v795);
        if (v795 == 0) {
            // goto LABEL_501;
        }
        v795[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_501:
            // goto LABEL_53;
        }
        v790 = self.G(v795);
        v795 = v790;
        // goto LABEL_336;
        v368 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_444;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_336:
        if (tt.class == 0) {
            // goto LABEL_408;
        }
        if (self.s == 0) {
            // goto LABEL_408;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_408;
        }
        if (((int)v797) != 0) {
            // goto LABEL_503;
        }
        if (((int)(NativeSupport.raw(18108, v789))) != 0) {
            // goto LABEL_397;
        }
        if (Object.class == 0) {
            // goto LABEL_408;
        }
        if (lookup == 0) {
            // goto LABEL_408;
        }
        v405 = Object.lookup();
        // goto LABEL_408;
        v407 = env;
        if (Class.class == 0) {
            // goto LABEL_443;
        }
        v408 = NativeSupport.raw(a1, 3, Class.class, 0);
        v407 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_443;
        }
        NativeSupport.raw(a1, v408, 0, MethodHandles.Lookup.class);
        v407 = env;
        if (String.class == 0) {
            // goto LABEL_443;
        }
        NativeSupport.raw(a1, v408, 1, String.class);
        v407 = env;
        if (MethodType.class == 0) {
            // goto LABEL_443;
        }
        NativeSupport.raw(a1, v408, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_408;
        }
        v415 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_408;
        }
        // goto LABEL_408;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_408;
        }
        v417 = env;
        if (self.findStatic == 0) {
            v451 = NativeSupport.raw(a1);
            // goto LABEL_409;
        }
        v772 = NativeSupport.raw(a1, "a");
        v405.findStatic();
        // goto LABEL_408;
        v407 = env;
        if (Class.class == 0) {
            // goto LABEL_443;
        }
        v421 = NativeSupport.raw(a1, 2, Class.class, 0, v772, v415, MethodHandles.Lookup.class, v789);
        v368 = env;
        v426 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v421[0] = v426;
        v421[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_408;
        }
        v429 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_408;
        }
        v407 = env;
        if (Object.class == 0) {
            // goto LABEL_443;
        }
        v431 = NativeSupport.raw(a1, 3, Object.class, 0, v421);
        v431[0] = v405;
        v431[1] = "\u00e1";
        v431[2] = v429;
        if (InternalUtil.class == 0) {
            // goto LABEL_408;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_408;
        }
        v789 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_408;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_408;
        }
        v789 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_408;
        }
        v437 = NewGlobalRef(v789);
        v789 = sub_46EF4360ED20(a1, 18108, v437);
        // label LABEL_397:
        v407 = env;
        v439 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_408;
        }
        if (Long.class == 0) {
            // goto LABEL_408;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_408;
        }
        v445 = Long.valueOf();
        v439[0] = v445;
        if (NativeSupport.hasException()) {
            // goto LABEL_408;
        }
        v446 = Long.valueOf();
        v439[1] = v446;
        if (NativeSupport.hasException()) {
            // goto LABEL_408;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_408;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_408;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_408;
        }
        v450 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_408;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_408;
        }
        if (self.s == v450) {
            v491 = -((int)v792);
            if (v19 > 0) {
                // goto LABEL_544;
            }
        }
        if (v19 <= 0) {
            // goto LABEL_544;
        }
        // goto LABEL_454;
        v494 = env;
        if (NullPointerException.class == 0) {
            v496 = NativeSupport.raw(a1);
            // goto LABEL_460;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_454:
        // label LABEL_503:
        v792 = v792;
        if (((int)(NativeSupport.raw(18119, v789))) == 0) {
            v543 = Object.lookup();
            return null;
            v545 = new Class[3];
            v545[0] = MethodHandles.Lookup.class;
            v545[1] = String.class;
            v545[2] = MethodType.class;
            v552 = MethodType.methodType();
            return null;
            v543.findStatic();
            return null;
            v556 = new Class[2];
            v556[0] = Long.TYPE;
            v556[1] = Long.TYPE;
            v564 = MethodType.methodType();
            v566 = new Object[3];
            v566[0] = v543;
            v566[1] = "\u00e1";
            v566[2] = v564;
            v789 = InternalUtil.invokeMethodHandle();
            v789 = InternalUtil.spreadOf();
            v572 = NewGlobalRef(v789);
            v789 = sub_46EF4360ED20(a1, 18119, v572);
        }
        v574 = new Object[2];
        v579 = Long.valueOf();
        v574[0] = v579;
        v580 = Long.valueOf();
        v574[1] = v580;
        v584 = InternalUtil.invokeSpread();
        v585 = self.s == v584;
        v492 = -((int)v795);
        if (v585 == 0) {
        }
        if (((int)v797) != 0) {
            // goto LABEL_556;
        }
        // label LABEL_544:
        if (self == 0) {
            v589 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_610;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_609:
                v658 = NativeSupport.exceptionOccurred();
                // goto LABEL_611;
            }
        }
        if (tt.class == 0) {
            // goto LABEL_609;
        }
        if (self.n == 0) {
            // goto LABEL_609;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_609;
        }
        if (Nh.class == 0) {
            // goto LABEL_609;
        }
        if (self.T == 0) {
            // goto LABEL_609;
        }
        if (self.n != 0) {
            v790 = self.n.T(v792, v796, v795);
            if (((int)v790) == 0) {
                return null;
            }
            // label LABEL_556:
            if (((int)(NativeSupport.raw(18130, v789))) == 0) {
                v597 = Object.lookup();
                return null;
                v599 = new Class[3];
                v599[0] = MethodHandles.Lookup.class;
                v599[1] = String.class;
                v599[2] = MethodType.class;
                v606 = MethodType.methodType();
                return null;
                v597.findStatic();
                return null;
                v611 = new Class[6];
                v611[0] = Object.class;
                v611[1] = Integer.TYPE;
                v611[2] = Integer.TYPE;
                v611[3] = Integer.TYPE;
                v611[4] = Long.TYPE;
                v611[5] = Long.TYPE;
                v628 = MethodType.methodType();
                v630 = new Object[3];
                v630[0] = v597;
                v630[1] = "U";
                v630[2] = v628;
                v789 = InternalUtil.invokeMethodHandle();
                v789 = InternalUtil.spreadOf();
                v636 = NewGlobalRef(v789);
                v789 = sub_46EF4360ED20(a1, 18130, v636);
            }
            v638 = new Object[6];
            v638[0] = self.n;
            v643 = Integer.valueOf();
            v638[1] = v643;
            v645 = Integer.valueOf();
            v638[2] = v645;
            v646 = Integer.valueOf();
            v638[3] = v646;
            v651 = Long.valueOf();
            v638[4] = v651;
            v652 = Long.valueOf();
            v638[5] = v652;
            v656 = InternalUtil.invokeSpread();
            return null;
            // goto LABEL_609;
        }
        v589 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_609;
        // label LABEL_610:
        v658 = NativeSupport.raw(a1);
        // label LABEL_611:
        v661 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v658, Pl.class)) == 0) {
                if ((v658 instanceof Pl) != 0) {
                    // label LABEL_715:
                    // label LABEL_652:
                    if (((int)(NativeSupport.raw(18127, v789))) == 0) {
                        v706 = Object.lookup();
                        return null;
                        v708 = new Class[3];
                        v708[0] = MethodHandles.Lookup.class;
                        v708[1] = String.class;
                        v708[2] = MethodType.class;
                        v715 = MethodType.methodType();
                        return null;
                        v706.findStatic();
                        return null;
                        v720 = new Class[3];
                        v720[0] = Object.class;
                        v720[1] = Long.TYPE;
                        v720[2] = Long.TYPE;
                        v729 = MethodType.methodType();
                        v731 = new Object[3];
                        v731[0] = v706;
                        v731[1] = "\u00ef";
                        v731[2] = v729;
                        v789 = InternalUtil.invokeMethodHandle();
                        v789 = InternalUtil.spreadOf();
                        v737 = NewGlobalRef(v789);
                        v789 = sub_46EF4360ED20(a1, 18127, v737);
                    }
                    v739 = new Object[3];
                    v739[0] = v658;
                    v744 = Long.valueOf();
                    v739[1] = v744;
                    v745 = Long.valueOf();
                    v739[2] = v745;
                    v749 = InternalUtil.invokeSpread();
                    if (v749 != 0) {
                        // label LABEL_691:
                        v750 = env;
                        // label LABEL_718:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_53:
                    return null;
                }
                // label LABEL_717:
                v750 = env;
                // goto LABEL_718;
            }
            if (((int)(NativeSupport.raw(18123, v789))) != 0) {
                // label LABEL_693:
                v666 = env;
                v754 = NativeSupport.raw(a1, 3, Object.class, 0, v574);
                v754[0] = v658;
                v760 = Long.valueOf();
                v754[1] = v760;
                v761 = Long.valueOf();
                v754[2] = v761;
                v765 = InternalUtil.invokeSpread();
                if (v765 != 0) {
                    Throw();
                } else {
                    v767 = env;
                    if (NullPointerException.class == 0) {
                        v702 = NativeSupport.raw(a1);
                        // label LABEL_713:
                        v454 = env;
                        if ((NativeSupport.raw(a1, v702, Pl.class)) != 0) {
                            // goto LABEL_715;
                        }
                        // goto LABEL_717;
                        // label LABEL_716:
                        NativeSupport.raw(a1);
                        // goto LABEL_717;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_712:
                v702 = NativeSupport.exceptionOccurred();
                // goto LABEL_713;
                // goto LABEL_706;
            }
            if (Object.class == 0) {
                // goto LABEL_712;
            }
            if (lookup == 0) {
                // goto LABEL_712;
            }
            v664 = Object.lookup();
            // goto LABEL_712;
            v666 = env;
            if (Class.class == 0) {
                // goto LABEL_706;
            }
            v667 = NativeSupport.raw(a1, 3, Class.class, 0);
            v666 = env;
            // label LABEL_706:
            v702 = NativeSupport.raw(a1);
            // goto LABEL_713;
            NativeSupport.raw(a1, v667, 2, v670);
            if (methodType == 0) {
                // goto LABEL_712;
            }
            v674 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_712;
            }
            // goto LABEL_712;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_712;
            }
            v676 = env;
            if (self.findStatic == 0) {
                v702 = NativeSupport.raw(a1);
                // goto LABEL_713;
            }
            v778 = NativeSupport.raw(a1, "a");
            v664.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_712;
            }
            v682 = env;
            v683 = NativeSupport.raw(a1, 3, Class.class, 0, v778, v674, MethodHandles.Lookup.class);
            v682 = env;
            NativeSupport.raw(a1, v683, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_641;
            }
            v688 = env;
            if (Long.TYPE == 0) {
                v701 = NativeSupport.raw(a1);
                // goto LABEL_650;
            }
            v690 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v683[1] = v690;
            v683[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_641;
            }
            v693 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_641;
            }
            v682 = env;
            v695 = NativeSupport.raw(a1, 3, Object.class, 0, v683);
            v695[0] = v664;
            v695[1] = "\u00ef";
            v695[2] = v693;
            // label LABEL_641:
            v701 = NativeSupport.exceptionOccurred();
            // label LABEL_650:
            if ((v701 instanceof Pl) == 0) {
                v750 = env;
                // goto LABEL_718;
            }
            // goto LABEL_652;
            v752 = NewGlobalRef(v789);
            v789 = sub_46EF4360ED20(a1, 18123, v752);
            // goto LABEL_693;
            v701 = NativeSupport.raw(a1);
            // goto LABEL_650;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_717;
        v496 = NativeSupport.exceptionOccurred();
        // label LABEL_460:
        v454 = env;
        if (Pl.class == 0) {
            // goto LABEL_716;
        }
        if ((NativeSupport.raw(a1, v496, Pl.class)) == 0) {
            // goto LABEL_717;
        }
        if (((int)(NativeSupport.raw(18117, v789))) == 0) {
            v500 = Object.lookup();
            return null;
            v502 = new Class[3];
            v502[0] = MethodHandles.Lookup.class;
            v502[1] = String.class;
            v502[2] = MethodType.class;
            v509 = MethodType.methodType();
            return null;
            v500.findStatic();
            return null;
            v514 = new Class[3];
            v514[0] = Object.class;
            v514[1] = Long.TYPE;
            v514[2] = Long.TYPE;
            v523 = MethodType.methodType();
            v525 = new Object[3];
            v525[0] = v500;
            v525[1] = "\u00ef";
            v525[2] = v523;
            v789 = InternalUtil.invokeMethodHandle();
            v789 = InternalUtil.spreadOf();
            v531 = NewGlobalRef(v789);
            v789 = sub_46EF4360ED20(a1, 18117, v531);
        }
        v489 = new Object[3];
        v489[0] = v496;
        // label LABEL_493:
        v536 = Long.valueOf();
        v489[1] = v536;
        v537 = Long.valueOf();
        v489[2] = v537;
        v541 = InternalUtil.invokeSpread();
        if (v541 != 0) {
            // goto LABEL_691;
        }
        // goto LABEL_501;
        // label LABEL_443:
        v451 = NativeSupport.raw(a1);
        // goto LABEL_409;
        // label LABEL_444:
        v451 = NativeSupport.raw(a1);
        // goto LABEL_409;
        // label LABEL_408:
        v451 = NativeSupport.exceptionOccurred();
        // label LABEL_409:
        v454 = env;
        if (Pl.class == 0) {
            // goto LABEL_716;
        }
        if ((NativeSupport.raw(a1, v451, Pl.class)) == 0) {
            // goto LABEL_717;
        }
        if (((int)(NativeSupport.raw(18112, v789))) == 0) {
            v456 = Object.lookup();
            return null;
            v458 = new Class[3];
            v458[0] = MethodHandles.Lookup.class;
            v458[1] = String.class;
            v458[2] = MethodType.class;
            v465 = MethodType.methodType();
            return null;
            v456.findStatic();
            return null;
            v470 = new Class[3];
            v470[0] = Object.class;
            v470[1] = Long.TYPE;
            v470[2] = Long.TYPE;
            v479 = MethodType.methodType();
            v481 = new Object[3];
            v481[0] = v456;
            v481[1] = "\u00ef";
            v481[2] = v479;
            v789 = InternalUtil.invokeMethodHandle();
            v789 = InternalUtil.spreadOf();
            v487 = NewGlobalRef(v789);
            v789 = sub_46EF4360ED20(a1, 18112, v487);
        }
        v489 = new Object[3];
        v489[0] = v451;
        // goto LABEL_493;
    }

    // native EA: 0x46ef4097f480  (()J)
    // lift confidence: medium
    public long q() {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v25;
            long v30;
            long v31;
            long v35;
            long v38;
            long v44;
            long v45;
            long v49;
            long v54;
            long v56;
            long v63;
            long v71;
            long v74;
            long v83;
            long v85;
            long v91;
            long v93;
            long v95;
            long v98;
            long v103;
            long v112;
            long v115;
            long v123;
            long v125;
            long v129;
            long v132;
            long v135;
            long v140;
            long v146;
            long v149;
            long v158;
            long v160;
            long v164;
            long v171;
            long v173;
            long v174;

        if (self.n != 0) {
            v10 = self.n.o();
            if (((int)(NativeSupport.raw(18094, v171))) == 0) {
                v54 = Object.lookup();
                return 0L;
                v56 = new Class[3];
                v56[0] = MethodHandles.Lookup.class;
                v56[1] = String.class;
                v56[2] = MethodType.class;
                v63 = MethodType.methodType();
                return 0L;
                v54.findStatic();
                v71 = new Class[3];
                v74 = env;
                NativeSupport.raw(a1, v71, 0, Object.class);
                v71[1] = Long.TYPE;
                v71[2] = Long.TYPE;
                v83 = MethodType.methodType();
                v85 = new Object[3];
                v85[0] = v54;
                v85[1] = "U";
                v85[2] = v83;
                v171 = InternalUtil.invokeMethodHandle();
                v171 = InternalUtil.spreadOf();
                v91 = NewGlobalRef(v171);
                v171 = sub_46EF4360ED20(a1, 18094, v91);
            }
            v12 = new Object[3];
            v12[0] = v10;
            v17 = Long.valueOf();
            v12[1] = v17;
            v18 = Long.valueOf();
            v12[2] = v18;
            v22 = InternalUtil.invokeSpread();
            v22.intValue();
            if (((int)(NativeSupport.raw(18095, v171))) == 0) {
                v93 = Object.lookup();
                return 0L;
                v95 = new Class[3];
                v98 = env;
                NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
                v95[1] = String.class;
                v95[2] = MethodType.class;
                v103 = MethodType.methodType();
                v93.findStatic();
                v112 = new Class[3];
                v115 = env;
                NativeSupport.raw(a1, v112, 0, Object.class);
                v112[1] = Long.TYPE;
                v112[2] = Long.TYPE;
                v123 = MethodType.methodType();
                v125 = new Object[3];
                v125[0] = v93;
                v125[1] = "U";
                v125[2] = v123;
                v171 = InternalUtil.invokeMethodHandle();
                v171 = InternalUtil.spreadOf();
                v129 = NewGlobalRef(v171);
                v171 = sub_46EF4360ED20(a1, 18095, v129);
            }
            v25 = new Object[3];
            v25[0] = v10;
            v30 = Long.valueOf();
            v25[1] = v30;
            v31 = Long.valueOf();
            v25[2] = v31;
            v35 = InternalUtil.invokeSpread();
            v35.intValue();
            if (((int)(NativeSupport.raw(18097, v171))) == 0) {
                v173 = Object.lookup();
                return 0L;
                v132 = new Class[3];
                v135 = env;
                NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
                v132[1] = String.class;
                v132[2] = MethodType.class;
                v140 = MethodType.methodType();
                return 0L;
                v174 = v173.findStatic();
                v146 = new Class[3];
                v149 = env;
                NativeSupport.raw(a1, v146, 0, Object.class);
                v146[1] = Long.TYPE;
                v146[2] = Long.TYPE;
                v158 = MethodType.methodType();
                v160 = new Object[3];
                v160[0] = v173;
                v160[1] = "U";
                v160[2] = v158;
                v171 = InternalUtil.invokeMethodHandle();
                v171 = InternalUtil.spreadOf();
                v164 = NewGlobalRef(v171);
                v171 = sub_46EF4360ED20(a1, 18097, v164);
            }
            v38 = new Object[3];
            v38[0] = v10;
            v44 = Long.valueOf();
            v38[1] = v44;
            v45 = Long.valueOf();
            v38[2] = v45;
            v49 = InternalUtil.invokeSpread();
            v49.intValue();
        }
    }

    // native EA: 0x46ef40981270  ((La/EI;)V)
    // lift confidence: high
    public void Z(EI arg0) {
        if (self != 0) {
            self.x(0, self.q(), arg0);
        }
    }

    // native EA: 0x46ef409813c0  ((JJLa/EI;)V)
    // lift confidence: low
    public void x(long arg0, long arg1, EI arg2) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallIntMethodA x2, CallObjectMethodA x1, CallStaticObjectMethodA x7, ExceptionCheck x226, ExceptionClear x18, ExceptionOccurred x36, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x52, IsInstanceOf x13, IsSameObject x2, NewGlobalRef x18, NewObjectArray x74, NewStringUTF x36, PopLocalFrame x1, SetObjectArrayElement x231, Throw x6, ThrowNew x14
        return;
    }

    // native EA: 0x46ef4098d890  (([Ljava/lang/Object;)La/i9;)
    // lift confidence: low
    private i9 e(Object[] arg0) {
            byte v13;
            long v20;
            long v25;
            long v26;
            long v30;
            int v32;
            long v34;
            long v35;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v52;
            long v55;
            long v58;
            long v63;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v102;
            long v105;
            long v111;
            long v114;
            long v116;
            long v122;
            long v126;
            long v129;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v144;
            long v145;
            byte v149;
            long v151;
            long v153;
            long v160;
            long v162;
            long v167;
            long v168;
            long v173;
            long v175;
            long v179;
            long v180;
            long v182;
            long v184;
            long v190;
            long v191;
            long v195;
            long v197;
            long v199;
            long v206;
            long v211;
            long v214;
            long v222;
            long v224;
            long v230;
            byte v231;
            long v233;
            long v234;
            long v236;
            long v237;
            long v243;
            long v244;
            long v248;
            long v250;
            long v251;
            long v254;
            long v256;
            long v262;
            long v266;
            long v269;
            long v275;
            long v278;
            long v280;
            long v286;
            long v290;
            long v296;
            long v297;
            long v301;
            long v306;
            long v308;
            long v315;
            long v320;
            long v323;
            long v331;
            long v333;
            long v339;
            byte v340;
            long v342;
            long v347;
            long v353;
            long v354;
            long v358;
            long v362;
            long v364;
            long v370;
            long v375;
            long v385;
            long v387;
            long v393;
            long v396;
            long v401;
            long v402;
            long v408;
            long v414;
            long v417;
            long v419;
            long v422;
            long v427;
            long v433;
            long v443;
            long v445;
            long v451;
            long v453;
            long v454;
            long v458;
            long v465;
            long v466;
            long v467;

        if (arg0 == 0) {
            // goto LABEL_258;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_259;
        }
        if ((arg0[0] instanceof i9) == 0) {
            // label LABEL_8:
            // goto LABEL_259;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_258:
            // label LABEL_259:
            return null;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(18110, v465))) == 0) {
            v466 = Object.lookup();
            return null;
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v63 = MethodType.methodType();
            v466.findStatic();
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v466;
            v81[1] = "\u00ef";
            v81[2] = v79;
            v465 = InternalUtil.invokeMethodHandle();
            v465 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v465);
            v465 = sub_46EF4360ED20(a1, 18110, v87);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v32 = v30.intValue();
        if (v32 == 0) {
            // goto LABEL_196;
        }
        if (self == 0) {
            v34 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_105;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
        }
        if (tt.class == 0) {
            // goto LABEL_77;
        }
        v34 = env;
        if (self.D == 0) {
            // label LABEL_105:
            // label LABEL_106:
            v52 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v35 = NativeSupport.raw(a1, self, self.D);
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (((int)(NativeSupport.raw(18113, v465))) != 0) {
            // goto LABEL_36;
        }
        if (Object.class == 0) {
            // goto LABEL_77;
        }
        if (lookup == 0) {
            // goto LABEL_77;
        }
        v90 = Object.lookup();
        // goto LABEL_77;
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_190;
        }
        v92 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v92, 0, MethodHandles.Lookup.class);
        v37 = env;
        if (String.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v92, 1, String.class);
        v37 = env;
        if (MethodType.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v92, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_77;
        }
        v98 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (tt.class == 0) {
            // goto LABEL_77;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_77;
        }
        v102 = env;
        if (self.findStatic == 0) {
            v52 = NativeSupport.raw(a1);
            // label LABEL_107:
            v126 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            if ((NativeSupport.raw(a1, v52, Pl.class)) == 0) {
                v145 = env;
                // label LABEL_123:
                v149 = NativeSupport.raw(a1, v52, Pl.class);
                // goto LABEL_150;
            }
            if (((int)(NativeSupport.raw(18115, v465))) != 0) {
                // goto LABEL_110;
            }
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            if (lookup == 0) {
                // goto LABEL_127;
            }
            v151 = Object.lookup();
            // goto LABEL_127;
            v129 = env;
            if (Class.class == 0) {
                // goto LABEL_147;
            }
            v153 = NativeSupport.raw(a1, 3, Class.class, 0);
            v129 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_147;
            }
            NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
            v129 = env;
            if (String.class == 0) {
                // goto LABEL_147;
            }
            NativeSupport.raw(a1, v153, 1, String.class);
            v129 = env;
            if (MethodType.class == 0) {
                // goto LABEL_147;
            }
            NativeSupport.raw(a1, v153, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_127;
            }
            v160 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            // goto LABEL_127;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_127;
            }
            v162 = env;
            if (self.findStatic == 0) {
                v144 = NativeSupport.raw(a1);
                // goto LABEL_148;
            }
            v454 = NativeSupport.raw(a1, "a");
            v151.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_127:
                v144 = NativeSupport.exceptionOccurred();
                // goto LABEL_148;
            }
            if (Pl.class == 0) {
                v195 = NativeSupport.exceptionOccurred();
                // goto LABEL_257;
            }
            v167 = env;
            v168 = NativeSupport.raw(a1, 3, Class.class, 0, v454, v160);
            v167 = env;
            NativeSupport.raw(a1, v168, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_146;
            }
            v173 = env;
            if (Long.TYPE == 0) {
                v180 = NativeSupport.raw(a1);
                // goto LABEL_374;
            }
            v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v168[1] = v175;
            v168[2] = Long.TYPE;
            // label LABEL_146:
            // label LABEL_374:
            v145 = env;
            // goto LABEL_123;
            v167 = env;
            v408 = NativeSupport.raw(a1, 3, Object.class, 0, v168);
            v408[0] = v151;
            v408[1] = "\u00ef";
            v408[2] = v179;
            v465 = InternalUtil.invokeMethodHandle();
            v465 = InternalUtil.spreadOf();
            v414 = NewGlobalRef(v465);
            v465 = sub_46EF4360ED20(a1, 18115, v414);
            // label LABEL_110:
            v129 = env;
            v130 = NativeSupport.raw(a1, 3, Object.class, 0);
            v130[0] = v180;
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_127;
            }
            v136 = Long.valueOf();
            v130[1] = v136;
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            v137 = Long.valueOf();
            v130[2] = v137;
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_127;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_127;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_127;
            }
            v141 = InternalUtil.invokeSpread();
            v143 = env;
            if (NativeSupport.hasException()) {
                v144 = NativeSupport.raw(a1);
                // goto LABEL_148;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_127;
            }
            if (v141 != 0) {
                Throw(v141);
                // goto LABEL_127;
            }
            v342 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_127;
            v144 = NativeSupport.raw(a1);
            // label LABEL_148:
            v182 = env;
            v149 = NativeSupport.raw(a1, v144, Pl.class);
            // label LABEL_150:
            if (v149 != 0) {
                if (((int)(NativeSupport.raw(18120, v465))) == 0) {
                    v197 = Object.lookup();
                    return null;
                    v199 = new Class[3];
                    v199[0] = MethodHandles.Lookup.class;
                    v199[1] = String.class;
                    v199[2] = MethodType.class;
                    v206 = MethodType.methodType();
                    return null;
                    v197.findStatic();
                    return null;
                    v211 = new Class[3];
                    v214 = env;
                    NativeSupport.raw(a1, v211, 0, Object.class);
                    v211[1] = Long.TYPE;
                    v211[2] = Long.TYPE;
                    v222 = MethodType.methodType();
                    v224 = new Object[3];
                    v224[0] = v197;
                    v224[1] = "\u00ef";
                    v224[2] = v222;
                    v465 = InternalUtil.invokeMethodHandle();
                    v465 = InternalUtil.spreadOf();
                    v230 = NewGlobalRef(v465);
                    v465 = sub_46EF4360ED20(a1, 18120, v230);
                }
                v184 = new Object[3];
                v184[0] = v144;
                v190 = Long.valueOf();
                v184[1] = v190;
                v191 = Long.valueOf();
                v184[2] = v191;
                v195 = InternalUtil.invokeSpread();
                // goto LABEL_256;
                return null;
            }
            // label LABEL_263:
            v301 = env;
            // goto LABEL_264;
            // label LABEL_262:
            NativeSupport.raw(a1);
            // goto LABEL_263;
            // label LABEL_147:
            v144 = NativeSupport.raw(a1);
            // goto LABEL_148;
            // goto LABEL_146;
            v180 = NativeSupport.raw(a1);
            // goto LABEL_374;
        }
        v453 = NativeSupport.raw(a1, "a");
        v467 = v90.findStatic();
        // goto LABEL_77;
        v37 = env;
        if (Class.class == 0) {
            // label LABEL_190:
            v52 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v105 = NativeSupport.raw(a1, 2, Class.class, 0, v453, v98);
        if (Long.class == 0) {
            // label LABEL_77:
            v52 = NativeSupport.exceptionOccurred();
            // goto LABEL_107;
        }
        v34 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_105;
        }
        v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v105[0] = v111;
        v105[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_77;
        }
        v114 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_190;
        }
        v116 = NativeSupport.raw(a1, 3, Object.class, 0, v105);
        v116[0] = v90;
        v116[1] = "\u00e1";
        v116[2] = v114;
        if (InternalUtil.class == 0) {
            // goto LABEL_77;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_77;
        }
        v465 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_77;
        }
        v465 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        v122 = NewGlobalRef(v465);
        v465 = sub_46EF4360ED20(a1, 18113, v122);
        // label LABEL_36:
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_190;
        }
        v38 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_77;
        }
        if (Long.class == 0) {
            // goto LABEL_77;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_77;
        }
        v44 = Long.valueOf();
        v38[0] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        v45 = Long.valueOf();
        v38[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_77;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_77;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_77;
        }
        v49 = InternalUtil.invokeSpread();
        v51 = env;
        if (NativeSupport.hasException()) {
            v52 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v231 = NativeSupport.raw(a1);
        v34 = env;
        if (v231 != 0) {
            // goto LABEL_106;
        }
        if ((NativeSupport.raw(a1, v35, v49)) == 0) {
            // goto LABEL_301;
        }
        // label LABEL_196:
        if (self == 0) {
            v233 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_242;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
        }
        if (tt.class == 0) {
            // goto LABEL_214;
        }
        v233 = env;
        if (self.s == 0) {
            // label LABEL_242:
            // goto LABEL_243;
        }
        v234 = NativeSupport.raw(a1, self, self.s);
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (((int)(NativeSupport.raw(18122, v465))) != 0) {
            // goto LABEL_201;
        }
        if (Object.class == 0) {
            // goto LABEL_214;
        }
        if (lookup == 0) {
            // goto LABEL_214;
        }
        v254 = Object.lookup();
        // goto LABEL_214;
        v236 = env;
        if (Class.class == 0) {
            // goto LABEL_293;
        }
        v256 = NativeSupport.raw(a1, 3, Class.class, 0);
        v236 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_293;
        }
        NativeSupport.raw(a1, v256, 0, MethodHandles.Lookup.class);
        v236 = env;
        if (String.class == 0) {
            // goto LABEL_293;
        }
        NativeSupport.raw(a1, v256, 1, String.class);
        v236 = env;
        if (MethodType.class == 0) {
            // goto LABEL_293;
        }
        NativeSupport.raw(a1, v256, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_214;
        }
        v262 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (tt.class == 0) {
            // goto LABEL_214;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_214;
        }
        v266 = env;
        if (self.findStatic == 0) {
            v251 = NativeSupport.raw(a1);
            // goto LABEL_244;
        }
        v458 = NativeSupport.raw(a1, "a");
        v467 = v254.findStatic();
        // goto LABEL_214;
        v236 = env;
        if (Class.class == 0) {
            // label LABEL_293:
            v251 = NativeSupport.raw(a1);
            // goto LABEL_244;
        }
        v269 = NativeSupport.raw(a1, 2, Class.class, 0, v458, v262);
        if (Long.class == 0) {
            // label LABEL_214:
            v251 = NativeSupport.exceptionOccurred();
            // goto LABEL_244;
        }
        v233 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_242;
        }
        v275 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v269[0] = v275;
        v269[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_214;
        }
        v278 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        v236 = env;
        if (Object.class == 0) {
            // goto LABEL_293;
        }
        v280 = NativeSupport.raw(a1, 3, Object.class, 0, v269);
        v280[0] = v254;
        v280[1] = "\u00e1";
        v280[2] = v278;
        if (InternalUtil.class == 0) {
            // goto LABEL_214;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_214;
        }
        v465 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_214;
        }
        v465 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        v286 = NewGlobalRef(v465);
        v465 = sub_46EF4360ED20(a1, 18122, v286);
        // label LABEL_201:
        v236 = env;
        if (Object.class == 0) {
            // goto LABEL_293;
        }
        v237 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_214;
        }
        v243 = Long.valueOf();
        v237[0] = v243;
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        v244 = Long.valueOf();
        v237[1] = v244;
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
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
        v248 = InternalUtil.invokeSpread();
        v250 = env;
        v340 = NativeSupport.raw(a1);
        v233 = env;
        if (v340 == 0) {
            if ((NativeSupport.raw(a1, v234, v248)) != 0) {
                return null;
            }
            // label LABEL_301:
            if (((int)(NativeSupport.raw(18126, v465))) == 0) {
                v417 = Object.lookup();
                return null;
                v419 = new Class[3];
                v422 = env;
                NativeSupport.raw(a1, v419, 0, MethodHandles.Lookup.class);
                v419[1] = String.class;
                v419[2] = MethodType.class;
                v427 = MethodType.methodType();
                v467 = v417.findStatic();
                v433 = new Class[4];
                v433[0] = Object.class;
                v433[1] = Object.class;
                v433[2] = Long.TYPE;
                v433[3] = Long.TYPE;
                v443 = MethodType.methodType();
                v445 = new Object[3];
                v445[0] = v417;
                v445[1] = "U";
                v445[2] = v443;
                v465 = InternalUtil.invokeMethodHandle();
                v465 = InternalUtil.spreadOf();
                v451 = NewGlobalRef(v465);
                v465 = sub_46EF4360ED20(a1, 18126, v451);
            }
            v347 = new Object[4];
            v347[0] = arg0[0];
            v347[1] = self.s;
            v353 = Long.valueOf();
            v347[2] = v353;
            v354 = Long.valueOf();
            v347[3] = v354;
            v358 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(18129, v465))) == 0) {
                v362 = Object.lookup();
                return null;
                v364 = new Class[3];
                v364[0] = MethodHandles.Lookup.class;
                v364[1] = String.class;
                v364[2] = MethodType.class;
                v370 = MethodType.methodType();
                return null;
                v467 = v362.findStatic();
                return null;
                v375 = new Class[4];
                v375[0] = Object.class;
                v375[1] = Object.class;
                v375[2] = Long.TYPE;
                v375[3] = Long.TYPE;
                v385 = MethodType.methodType();
                v387 = new Object[3];
                v387[0] = v362;
                v387[1] = "U";
                v387[2] = v385;
                v465 = InternalUtil.invokeMethodHandle();
                v465 = InternalUtil.spreadOf();
                v393 = NewGlobalRef(v465);
                v465 = sub_46EF4360ED20(a1, 18129, v393);
            }
            v396 = new Object[4];
            v396[0] = v358;
            v396[1] = self.D;
            v401 = Long.valueOf();
            v396[2] = v401;
            v402 = Long.valueOf();
            v396[3] = v402;
            InternalUtil.invokeSpread();
            return null;
        }
        // label LABEL_243:
        v251 = NativeSupport.raw(a1);
        // goto LABEL_244;
        v251 = NativeSupport.raw(a1);
        // label LABEL_244:
        v182 = env;
        if (Pl.class == 0) {
            // goto LABEL_262;
        }
        if ((NativeSupport.raw(a1, v251, Pl.class)) == 0) {
            // goto LABEL_263;
        }
        if (((int)(NativeSupport.raw(18125, v465))) == 0) {
            v306 = Object.lookup();
            return null;
            v308 = new Class[3];
            v308[0] = MethodHandles.Lookup.class;
            v308[1] = String.class;
            v308[2] = MethodType.class;
            v315 = MethodType.methodType();
            return null;
            v306.findStatic();
            return null;
            v320 = new Class[3];
            v323 = env;
            NativeSupport.raw(a1, v320, 0, Object.class);
            v320[1] = Long.TYPE;
            v320[2] = Long.TYPE;
            v331 = MethodType.methodType();
            v333 = new Object[3];
            v333[0] = v306;
            v333[1] = "\u00ef";
            v333[2] = v331;
            v465 = InternalUtil.invokeMethodHandle();
            v465 = InternalUtil.spreadOf();
            v339 = NewGlobalRef(v465);
            v465 = sub_46EF4360ED20(a1, 18125, v339);
        }
        v290 = new Object[3];
        v290[0] = v251;
        v296 = Long.valueOf();
        v290[1] = v296;
        v297 = Long.valueOf();
        v290[2] = v297;
        v195 = InternalUtil.invokeSpread();
        // label LABEL_256:
        if (v195 != 0) {
            // label LABEL_257:
            v301 = env;
            // label LABEL_264:
            NativeSupport.raw(a1, v195);
            return null;
        }
        // goto LABEL_258;
    }

    // native EA: 0x46ef40992660  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void z(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallIntMethodA x4, CallNonvirtualVoidMethodA x3, CallStaticObjectMethodA x12, ExceptionCheck x294, ExceptionClear x22, ExceptionOccurred x41, GetArrayLength x1, GetIntField x1, GetObjectArrayElement x1, GetObjectField x8, GetStaticLongField x1, GetStaticObjectField x62, IsInstanceOf x16, IsSameObject x4, NewGlobalRef x24, NewObjectArray x99, NewStringUTF x48, SetIntField x1, SetObj
        return;
    }

    // native EA: 0x46ef409a23c0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int u(Object[] arg0) {
            byte v11;
            byte v17;
            long v25;
            long v30;
            long v31;
            long v35;
            long v40;
            long v41;
            long v42;
            long v45;
            long v47;
            long v48;
            long v54;
            long v55;
            long v59;
            long v61;
            long v62;
            long v65;
            long v68;
            long v73;
            long v88;
            long v90;
            long v95;
            long v97;
            long v99;
            int v101;
            long v103;
            long v106;
            long v113;
            long v115;
            long v120;
            long v121;
            long v126;
            long v128;
            long v132;
            long v133;
            long v136;
            long v142;
            long v143;
            long v147;
            long v148;
            long v153;
            long v155;
            long v162;
            long v167;
            long v170;
            long v178;
            long v180;
            long v186;
            long v192;
            long v194;
            long v200;
            long v203;
            long v209;
            long v211;
            long v212;

        if (arg0 == 0) {
            // goto LABEL_138;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_139;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_55;
        }
        if (arg0[1] == 0) {
            // label LABEL_138:
            // label LABEL_139:
            return 0;
        }
        arg0[1].longValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v17 = arg0[2] instanceof Integer;
        if (v17 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            // goto LABEL_139;
        }
        if (arg0[2] == 0) {
            // goto LABEL_138;
        }
        arg0[2].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // goto LABEL_56;
        }
        if (arg0[0] == 0) {
            // goto LABEL_138;
        }
        arg0[0].intValue();
        if (((int)(NativeSupport.raw(18132, v209))) == 0) {
            v211 = Object.lookup();
            return 0;
            v65 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v73 = MethodType.methodType();
            v211.findStatic();
            v212 = new Class[2];
            v212[0] = Long.TYPE;
            v212[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v211;
            v90[1] = "\u00ef";
            v90[2] = v88;
            v209 = InternalUtil.invokeMethodHandle();
            v209 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v209);
            v209 = sub_46EF4360ED20(a1, 18132, v95);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v35.intValue();
        if (e7.class == 0) {
            // goto LABEL_40;
        }
        if (e7.class == 0) {
            // goto LABEL_40;
        }
        v40 = env;
        if (e7.Z == 0) {
            // goto LABEL_176;
        }
        v41 = NativeSupport.raw(a1, e7.class, e7.Z);
        if (self == 0) {
            v40 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_176;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_40;
            }
        }
        if (tt.class == 0) {
            // goto LABEL_40;
        }
        v40 = env;
        v99 = NativeSupport.raw(a1, self, self.D);
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        if (_J.class == 0) {
            // goto LABEL_40;
        }
        if (self.ordinal == 0) {
            // goto LABEL_40;
        }
        if (v99 == 0) {
            // goto LABEL_173;
        }
        v101 = v99.ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        if (v41 != 0) {
            if ((v101 >= 0) && (v101 < v41.length)) {
                v103 = GetPrimitiveArrayCritical(v41, 0);
                ReleasePrimitiveArrayCritical(v41, v103, 2);
                return 0;
            }
        } else {
            // label LABEL_173:
        }
        v40 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_40;
        // label LABEL_176:
        v42 = NativeSupport.raw(a1);
        // goto LABEL_41;
        // label LABEL_40:
        v42 = NativeSupport.exceptionOccurred();
        // label LABEL_41:
        v45 = env;
        if (Pl.class == 0) {
            // label LABEL_142:
            NativeSupport.raw(a1);
            // goto LABEL_143;
        }
        if ((NativeSupport.raw(a1, v42, Pl.class)) == 0) {
            // label LABEL_143:
            v148 = env;
            // goto LABEL_144;
        }
        if (((int)(NativeSupport.raw(18135, v209))) != 0) {
            // goto LABEL_44;
        }
        if (Object.class == 0) {
            // goto LABEL_88;
        }
        if (lookup == 0) {
            // goto LABEL_88;
        }
        v97 = Object.lookup();
        // goto LABEL_88;
        v47 = env;
        if (Class.class == 0) {
            // goto LABEL_123;
        }
        v106 = NativeSupport.raw(a1, 3, Class.class, 0);
        v47 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_123;
        }
        NativeSupport.raw(a1, v106, 0, MethodHandles.Lookup.class);
        v47 = env;
        if (String.class == 0) {
            // goto LABEL_123;
        }
        NativeSupport.raw(a1, v106, 1, String.class);
        v47 = env;
        if (MethodType.class == 0) {
            // goto LABEL_123;
        }
        NativeSupport.raw(a1, v106, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_88;
        }
        v113 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        // goto LABEL_88;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_88;
        }
        v115 = env;
        if (self.findStatic == 0) {
            v62 = NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        v203 = NativeSupport.raw(a1, "a");
        v97.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_88:
            v62 = NativeSupport.exceptionOccurred();
            // goto LABEL_124;
        }
        if (Pl.class == 0) {
            v147 = NativeSupport.exceptionOccurred();
            // goto LABEL_137;
        }
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_194;
        }
        v121 = NativeSupport.raw(a1, 3, Class.class, 0, v203, v113, MethodHandles.Lookup.class, v209);
        v120 = env;
        if (Object.class == 0) {
            // goto LABEL_194;
        }
        NativeSupport.raw(a1, v121, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_122:
            v133 = NativeSupport.exceptionOccurred();
            // goto LABEL_195;
        }
        v126 = env;
        if (Long.TYPE == 0) {
            v133 = NativeSupport.raw(a1);
            // goto LABEL_195;
        }
        v128 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v121[1] = v128;
        v121[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_122;
        }
        v132 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        v120 = env;
        if (Object.class == 0) {
            // label LABEL_194:
            v133 = NativeSupport.raw(a1);
            // label LABEL_195:
            if ((v133 instanceof Pl) != 0) {
                // goto LABEL_126;
            }
            // goto LABEL_143;
        }
        v194 = NativeSupport.raw(a1, 3, Object.class, 0, v121);
        v194[0] = v97;
        v194[1] = "\u00ef";
        v194[2] = v132;
        if (InternalUtil.class == 0) {
            // goto LABEL_122;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_122;
        }
        v209 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_122;
        }
        v209 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        v200 = NewGlobalRef(v209);
        v209 = sub_46EF4360ED20(a1, 18135, v200);
        // label LABEL_44:
        v47 = env;
        if (Object.class == 0) {
            // label LABEL_123:
            v62 = NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        v48 = NativeSupport.raw(a1, 3, Object.class, 0);
        v48[0] = v133;
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_88;
        }
        v54 = Long.valueOf();
        v48[1] = v54;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v55 = Long.valueOf();
        v48[2] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_88;
        }
        v59 = InternalUtil.invokeSpread();
        v61 = env;
        if (NativeSupport.hasException()) {
            v62 = NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_88;
        }
        if (v59 != 0) {
            Throw(v59);
            // goto LABEL_88;
        }
        v192 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_88;
        v62 = NativeSupport.raw(a1);
        // label LABEL_124:
        v45 = env;
        if (Pl.class == 0) {
            // goto LABEL_142;
        }
        if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
            // goto LABEL_143;
        }
        // label LABEL_126:
        if (((int)(NativeSupport.raw(18137, v209))) == 0) {
            v153 = Object.lookup();
            return 0;
            v155 = new Class[3];
            v155[0] = MethodHandles.Lookup.class;
            v155[1] = String.class;
            v155[2] = MethodType.class;
            v162 = MethodType.methodType();
            return 0;
            v153.findStatic();
            return 0;
            v167 = new Class[3];
            v170 = env;
            NativeSupport.raw(a1, v167, 0, Object.class);
            v167[1] = Long.TYPE;
            v167[2] = Long.TYPE;
            v178 = MethodType.methodType();
            v180 = new Object[3];
            v180[0] = v153;
            v180[1] = "\u00ef";
            v180[2] = v178;
            v209 = InternalUtil.invokeMethodHandle();
            v209 = InternalUtil.spreadOf();
            v186 = NewGlobalRef(v209);
            v209 = sub_46EF4360ED20(a1, 18137, v186);
        }
        v136 = new Object[3];
        v136[0] = v62;
        v142 = Long.valueOf();
        v136[1] = v142;
        v143 = Long.valueOf();
        v136[2] = v143;
        v147 = InternalUtil.invokeSpread();
        if (v147 != 0) {
            // label LABEL_137:
            v148 = env;
            // label LABEL_144:
            NativeSupport.raw(a1, v147);
            return 0;
        }
        // goto LABEL_138;
    }

    // native EA: 0x46ef409a46b0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int s(Object[] arg0) {
            byte v11;
            byte v16;
            byte v20;
            long v26;
            long v31;
            long v32;
            long v36;
            long v41;
            long v42;
            long v43;
            long v46;
            long v48;
            long v54;
            long v55;
            long v59;
            long v60;
            long v66;
            long v69;
            long v74;
            long v89;
            long v91;
            long v96;
            long v98;
            long v100;
            long v107;
            long v112;
            long v115;
            long v123;
            long v125;
            long v131;
            long v133;
            int v135;
            long v137;
            long v148;
            long v149;
            long v150;

        if (arg0 == 0) {
            // goto LABEL_58;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_59;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_62;
        }
        if (arg0[2] == 0) {
            // goto LABEL_58;
        }
        arg0[2].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v16 = arg0[0] instanceof Long;
        if (v16 == 0) {
            // goto LABEL_62;
        }
        if (arg0[0] == 0) {
            // label LABEL_58:
            // goto LABEL_59;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v20 = arg0[1] instanceof Integer;
        if (v20 == 0) {
            // label LABEL_62:
            // label LABEL_59:
            return 0;
        }
        if (arg0[1] == 0) {
            // goto LABEL_58;
        }
        arg0[1].intValue();
        if (((int)(NativeSupport.raw(18143, v148))) == 0) {
            v149 = Object.lookup();
            return 0;
            v66 = new Class[3];
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v74 = MethodType.methodType();
            v149.findStatic();
            v150 = new Class[2];
            v150[0] = Long.TYPE;
            v150[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v149;
            v91[1] = "\u00ef";
            v91[2] = v89;
            v148 = InternalUtil.invokeMethodHandle();
            v148 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v148);
            v148 = sub_46EF4360ED20(a1, 18143, v96);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v36.intValue();
        if (e7.class == 0) {
            // goto LABEL_43;
        }
        if (e7.class == 0) {
            // goto LABEL_43;
        }
        v41 = env;
        v42 = NativeSupport.raw(a1, e7.class, e7.Z);
        if (NativeSupport.hasException()) {
            // label LABEL_43:
            v43 = NativeSupport.exceptionOccurred();
            // goto LABEL_44;
        }
        if (self == 0) {
            v41 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_139;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
        }
        if (tt.class == 0) {
            // goto LABEL_43;
        }
        v41 = env;
        v133 = NativeSupport.raw(a1, self, self.D);
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (_J.class == 0) {
            // goto LABEL_43;
        }
        if (self.ordinal == 0) {
            // goto LABEL_43;
        }
        if (v133 == 0) {
            // goto LABEL_136;
        }
        v135 = v133.ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (v42 != 0) {
            if ((v135 >= 0) && (v135 < v42.length)) {
                v137 = GetPrimitiveArrayCritical(v42, 0);
                ReleasePrimitiveArrayCritical(v42, v137, 2);
                return 0;
            }
        } else {
            // label LABEL_136:
        }
        v41 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_43;
        // label LABEL_139:
        v43 = NativeSupport.raw(a1);
        // label LABEL_44:
        v46 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_91;
        }
        if ((NativeSupport.raw(a1, v43, Pl.class)) == 0) {
            // label LABEL_91:
            v60 = env;
            // goto LABEL_92;
        }
        if (((int)(NativeSupport.raw(18147, v148))) == 0) {
            v98 = Object.lookup();
            return 0;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v107 = MethodType.methodType();
            return 0;
            v98.findStatic();
            return 0;
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v98;
            v125[1] = "\u00ef";
            v125[2] = v123;
            v148 = InternalUtil.invokeMethodHandle();
            v148 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v148);
            v148 = sub_46EF4360ED20(a1, 18147, v131);
        }
        v48 = new Object[3];
        v48[0] = v43;
        v54 = Long.valueOf();
        v48[1] = v54;
        v55 = Long.valueOf();
        v48[2] = v55;
        v59 = InternalUtil.invokeSpread();
        if (v59 != 0) {
            v60 = env;
            // label LABEL_92:
            NativeSupport.raw(a1, v59);
            return 0;
        }
        // goto LABEL_58;
    }

    // native EA: 0x46ef409a6010  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int X(Object[] arg0) {
            byte v11;
            byte v17;
            long v25;
            long v30;
            long v31;
            long v35;
            long v40;
            long v41;
            long v42;
            long v45;
            long v47;
            long v53;
            long v54;
            long v58;
            long v59;
            long v65;
            long v68;
            long v73;
            long v88;
            long v90;
            long v95;
            long v97;
            long v99;
            long v106;
            long v111;
            long v114;
            long v122;
            long v124;
            long v130;
            long v132;
            int v134;
            long v136;
            long v147;
            long v148;
            long v149;

        if (arg0 == 0) {
            // goto LABEL_55;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_56;
        }
        v11 = arg0[2] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_59;
        }
        if (arg0[2] == 0) {
            // label LABEL_55:
            // goto LABEL_56;
        }
        arg0[2].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v17 = arg0[1] instanceof Integer;
        if (v17 == 0) {
            // label LABEL_59:
            // label LABEL_60:
            // label LABEL_56:
            return 0;
        }
        if (arg0[1] == 0) {
            // goto LABEL_55;
        }
        arg0[1].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // goto LABEL_60;
        }
        if (arg0[0] == 0) {
            // goto LABEL_55;
        }
        arg0[0].intValue();
        if (((int)(NativeSupport.raw(18151, v147))) == 0) {
            v148 = Object.lookup();
            return 0;
            v65 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v73 = MethodType.methodType();
            v148.findStatic();
            v149 = new Class[2];
            v149[0] = Long.TYPE;
            v149[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v148;
            v90[1] = "\u00ef";
            v90[2] = v88;
            v147 = InternalUtil.invokeMethodHandle();
            v147 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(a1, 18151, v95);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v35.intValue();
        if (e7.class == 0) {
            // goto LABEL_40;
        }
        if (e7.class == 0) {
            // goto LABEL_40;
        }
        v40 = env;
        v41 = NativeSupport.raw(a1, e7.class, e7.Z);
        if (NativeSupport.hasException()) {
            // label LABEL_40:
            v42 = NativeSupport.exceptionOccurred();
            // goto LABEL_41;
        }
        if (self == 0) {
            v40 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_138;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_40;
            }
        }
        if (tt.class == 0) {
            // goto LABEL_40;
        }
        v40 = env;
        v132 = NativeSupport.raw(a1, self, self.D);
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        if (_J.class == 0) {
            // goto LABEL_40;
        }
        if (self.ordinal == 0) {
            // goto LABEL_40;
        }
        if (v132 == 0) {
            // goto LABEL_135;
        }
        v134 = v132.ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        if (v41 != 0) {
            if ((v134 >= 0) && (v134 < v41.length)) {
                v136 = GetPrimitiveArrayCritical(v41, 0);
                ReleasePrimitiveArrayCritical(v41, v136, 2);
                return 0;
            }
        } else {
            // label LABEL_135:
        }
        v40 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_40;
        // label LABEL_138:
        v42 = NativeSupport.raw(a1);
        // label LABEL_41:
        v45 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_90;
        }
        if ((NativeSupport.raw(a1, v42, Pl.class)) == 0) {
            // label LABEL_90:
            v59 = env;
            // goto LABEL_91;
        }
        if (((int)(NativeSupport.raw(18155, v147))) == 0) {
            v97 = Object.lookup();
            return 0;
            v99 = new Class[3];
            v99[0] = MethodHandles.Lookup.class;
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v106 = MethodType.methodType();
            return 0;
            v97.findStatic();
            return 0;
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, Object.class);
            v111[1] = Long.TYPE;
            v111[2] = Long.TYPE;
            v122 = MethodType.methodType();
            v124 = new Object[3];
            v124[0] = v97;
            v124[1] = "\u00ef";
            v124[2] = v122;
            v147 = InternalUtil.invokeMethodHandle();
            v147 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(a1, 18155, v130);
        }
        v47 = new Object[3];
        v47[0] = v42;
        v53 = Long.valueOf();
        v47[1] = v53;
        v54 = Long.valueOf();
        v47[2] = v54;
        v58 = InternalUtil.invokeSpread();
        if (v58 != 0) {
            v59 = env;
            // label LABEL_91:
            NativeSupport.raw(a1, v58);
            return 0;
        }
        // goto LABEL_55;
    }

    // native EA: 0x46ef409a78f0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int G(Object[] arg0) {
            byte v8;
            byte v18;
            long v24;
            long v29;
            long v30;
            long v34;
            long v39;
            long v40;
            long v41;
            long v44;
            long v46;
            long v47;
            long v53;
            long v54;
            long v58;
            long v60;
            long v61;
            long v64;
            long v67;
            long v72;
            long v87;
            long v89;
            long v94;
            long v96;
            long v98;
            int v100;
            long v102;
            long v105;
            long v112;
            long v114;
            long v119;
            long v120;
            long v125;
            long v127;
            long v131;
            long v132;
            long v135;
            long v141;
            long v142;
            long v146;
            long v147;
            long v152;
            long v154;
            long v161;
            long v166;
            long v169;
            long v177;
            long v179;
            long v185;
            long v191;
            long v193;
            long v199;
            long v202;
            long v208;
            long v210;
            long v211;

        if (arg0 == 0) {
            // goto LABEL_138;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_139;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // goto LABEL_55;
        }
        if (arg0[0] == 0) {
            // label LABEL_138:
            // label LABEL_139:
            return 0;
        }
        arg0[0].intValue();
        if (arg0.length <= 2) {
            // goto LABEL_10;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_56;
        }
        if (arg0[2] == 0) {
            // goto LABEL_138;
        }
        arg0[2].intValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v18 = arg0[1] instanceof Long;
        if (v18 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            // goto LABEL_139;
        }
        if (arg0[1] == 0) {
            // goto LABEL_138;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(18157, v208))) == 0) {
            v210 = Object.lookup();
            return 0;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v72 = MethodType.methodType();
            v210.findStatic();
            v211 = new Class[2];
            v211[0] = Long.TYPE;
            v211[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v210;
            v89[1] = "\u00ef";
            v89[2] = v87;
            v208 = InternalUtil.invokeMethodHandle();
            v208 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v208);
            v208 = sub_46EF4360ED20(a1, 18157, v94);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v34.intValue();
        if (e7.class == 0) {
            // goto LABEL_40;
        }
        if (e7.class == 0) {
            // goto LABEL_40;
        }
        v39 = env;
        if (e7.Z == 0) {
            // goto LABEL_176;
        }
        v40 = NativeSupport.raw(a1, e7.class, e7.Z);
        if (self == 0) {
            v39 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_176;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_40;
            }
        }
        if (tt.class == 0) {
            // goto LABEL_40;
        }
        v39 = env;
        v98 = NativeSupport.raw(a1, self, self.D);
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        if (_J.class == 0) {
            // goto LABEL_40;
        }
        if (self.ordinal == 0) {
            // goto LABEL_40;
        }
        if (v98 == 0) {
            // goto LABEL_173;
        }
        v100 = v98.ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        if (v40 != 0) {
            if ((v100 >= 0) && (v100 < v40.length)) {
                v102 = GetPrimitiveArrayCritical(v40, 0);
                ReleasePrimitiveArrayCritical(v40, v102, 2);
                return 0;
            }
        } else {
            // label LABEL_173:
        }
        v39 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_40;
        // label LABEL_176:
        v41 = NativeSupport.raw(a1);
        // goto LABEL_41;
        // label LABEL_40:
        v41 = NativeSupport.exceptionOccurred();
        // label LABEL_41:
        v44 = env;
        if (Pl.class == 0) {
            // label LABEL_142:
            NativeSupport.raw(a1);
            // goto LABEL_143;
        }
        if ((NativeSupport.raw(a1, v41, Pl.class)) == 0) {
            // label LABEL_143:
            v147 = env;
            // goto LABEL_144;
        }
        if (((int)(NativeSupport.raw(18158, v208))) != 0) {
            // goto LABEL_44;
        }
        if (Object.class == 0) {
            // goto LABEL_88;
        }
        if (lookup == 0) {
            // goto LABEL_88;
        }
        v96 = Object.lookup();
        // goto LABEL_88;
        v46 = env;
        if (Class.class == 0) {
            // goto LABEL_123;
        }
        v105 = NativeSupport.raw(a1, 3, Class.class, 0);
        v46 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_123;
        }
        NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
        v46 = env;
        if (String.class == 0) {
            // goto LABEL_123;
        }
        NativeSupport.raw(a1, v105, 1, String.class);
        v46 = env;
        if (MethodType.class == 0) {
            // goto LABEL_123;
        }
        NativeSupport.raw(a1, v105, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_88;
        }
        v112 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        // goto LABEL_88;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_88;
        }
        v114 = env;
        if (self.findStatic == 0) {
            v61 = NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        v202 = NativeSupport.raw(a1, "a");
        v96.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_88:
            v61 = NativeSupport.exceptionOccurred();
            // goto LABEL_124;
        }
        if (Pl.class == 0) {
            v146 = NativeSupport.exceptionOccurred();
            // goto LABEL_137;
        }
        v119 = env;
        if (Class.class == 0) {
            // goto LABEL_194;
        }
        v120 = NativeSupport.raw(a1, 3, Class.class, 0, v202, v112, MethodHandles.Lookup.class, v208);
        v119 = env;
        if (Object.class == 0) {
            // goto LABEL_194;
        }
        NativeSupport.raw(a1, v120, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_122:
            v132 = NativeSupport.exceptionOccurred();
            // goto LABEL_195;
        }
        v125 = env;
        if (Long.TYPE == 0) {
            v132 = NativeSupport.raw(a1);
            // goto LABEL_195;
        }
        v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v120[1] = v127;
        v120[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_122;
        }
        v131 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        v119 = env;
        if (Object.class == 0) {
            // label LABEL_194:
            v132 = NativeSupport.raw(a1);
            // label LABEL_195:
            if ((v132 instanceof Pl) != 0) {
                // goto LABEL_126;
            }
            // goto LABEL_143;
        }
        v193 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
        v193[0] = v96;
        v193[1] = "\u00ef";
        v193[2] = v131;
        if (InternalUtil.class == 0) {
            // goto LABEL_122;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_122;
        }
        v208 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_122;
        }
        v208 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        v199 = NewGlobalRef(v208);
        v208 = sub_46EF4360ED20(a1, 18158, v199);
        // label LABEL_44:
        v46 = env;
        if (Object.class == 0) {
            // label LABEL_123:
            v61 = NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        v47 = NativeSupport.raw(a1, 3, Object.class, 0);
        v47[0] = v132;
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_88;
        }
        v53 = Long.valueOf();
        v47[1] = v53;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v54 = Long.valueOf();
        v47[2] = v54;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_88;
        }
        v58 = InternalUtil.invokeSpread();
        v60 = env;
        if (NativeSupport.hasException()) {
            v61 = NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_88;
        }
        if (v58 != 0) {
            Throw(v58);
            // goto LABEL_88;
        }
        v191 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_88;
        v61 = NativeSupport.raw(a1);
        // label LABEL_124:
        v44 = env;
        if (Pl.class == 0) {
            // goto LABEL_142;
        }
        if ((NativeSupport.raw(a1, v61, Pl.class)) == 0) {
            // goto LABEL_143;
        }
        // label LABEL_126:
        if (((int)(NativeSupport.raw(18160, v208))) == 0) {
            v152 = Object.lookup();
            return 0;
            v154 = new Class[3];
            v154[0] = MethodHandles.Lookup.class;
            v154[1] = String.class;
            v154[2] = MethodType.class;
            v161 = MethodType.methodType();
            return 0;
            v152.findStatic();
            return 0;
            v166 = new Class[3];
            v169 = env;
            NativeSupport.raw(a1, v166, 0, Object.class);
            v166[1] = Long.TYPE;
            v166[2] = Long.TYPE;
            v177 = MethodType.methodType();
            v179 = new Object[3];
            v179[0] = v152;
            v179[1] = "\u00ef";
            v179[2] = v177;
            v208 = InternalUtil.invokeMethodHandle();
            v208 = InternalUtil.spreadOf();
            v185 = NewGlobalRef(v208);
            v208 = sub_46EF4360ED20(a1, 18160, v185);
        }
        v135 = new Object[3];
        v135[0] = v61;
        v141 = Long.valueOf();
        v135[1] = v141;
        v142 = Long.valueOf();
        v135[2] = v142;
        v146 = InternalUtil.invokeSpread();
        if (v146 != 0) {
            // label LABEL_137:
            v147 = env;
            // label LABEL_144:
            NativeSupport.raw(a1, v146);
            return 0;
        }
        // goto LABEL_138;
    }

    // native EA: 0x46ef409a9be0  ((I)V)
    // lift confidence: high
    public static void d(int arg0) {
        tt.g = arg0;
    }

    public static int M() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int A() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef409a9c70  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef409a9c80  ((JJ)I)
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
        if (tt.class == 0) {
            // goto LABEL_138;
        }
        if (tt.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (tt.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= tt.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (tt.d[0] != 0) {
            // goto LABEL_7;
        }
        if (tt.class == 0) {
            // goto LABEL_138;
        }
        if (tt.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (tt.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= tt.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((tt.b[0] != 0) && ((tt.b[0] instanceof String) != 0)) {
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
                    v62 = ((-40) + ((v5 >> 35) & 0x7F)) + ((((-40) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = tt.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (tt.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = tt.b[0].toCharArray();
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
                        if (tt.class == 0) {
                            break;
                        }
                        if (tt.d == 0) {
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
                        if (tt.d == 0) {
                            // goto LABEL_135;
                        }
                        tt.d[(int)v6] = v50;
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

    // native EA: 0x46ef409aab40  (()V)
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
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            Object[] v272 = new Object[3];
            Object[] v274 = new Object[4];
            Object[] v276 = new Object[4];
            Object[] v278 = new Object[5];
            Object[] v281 = new Object[5];
            Object[] v284 = new Object[5];
            Object[] v287 = new Object[5];
            Object[] v290 = new Object[5];
            Object[] v293 = new Object[5];
            Object[] v296 = new Object[5];
            Object[] v299 = new Object[5];
            Object[] v302 = new Object[5];
            Object[] v315 = new Object[8];
            Object[] v328 = new Object[4];
            Object[] v329 = new Object[8];
            Object[] v331 = new Object[8];
            Object[] v333 = new Object[6];
            Object[] v334 = new Object[6];
            Object[] v335 = new Object[6];
            Object[] v336 = new Object[6];
            Object[] v337 = new Object[6];
            Object[] v338 = new Object[6];
            Object[] v339 = new Object[6];
            Object[] v340 = new Object[6];
            Object[] v341 = new Object[11];
            Object[] v343 = new Object[14];
            Object[] v345 = new Object[14];

        if (((int)(NativeSupport.raw(18162, v222))) != 0) {
            if (tt.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x5000730002006A);
            v222 = v38.intern();
            v40 = NewGlobalRef(v222);
            v222 = sub_46EF4360ED20(env, 18162, v40);
            if (tt.b != 0) {
                // label LABEL_7:
                tt.b[0] = v222;
                if (((int)(NativeSupport.raw(18164, v221))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x68001900300079);
                    v221 = v42.intern();
                    v44 = NewGlobalRef(v221);
                    v221 = sub_46EF4360ED20(env, 18164, v44);
                }
                tt.b[1] = v221;
                tt.b[2] = Integer.TYPE;
                if (((int)(NativeSupport.raw(18166, v220))) != 0) {
                    if (tt.d != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v220 = v45.intern();
                    v47 = NewGlobalRef(v220);
                    v220 = sub_46EF4360ED20(env, 18166, v47);
                    if (tt.d != 0) {
                        // label LABEL_20:
                        tt.d[2] = v220;
                        tt.b[3] = Void.TYPE;
                        if (((int)(NativeSupport.raw(18167, v219))) != 0) {
                            if (tt.d != 0) {
                                // label LABEL_30:
                                tt.d[3] = v219;
                                if (((int)(NativeSupport.raw(18169, v218))) != 0) {
                                } else {
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0x1002C00000047);
                                    v218 = v51.intern();
                                    v53 = NewGlobalRef(v218);
                                    v218 = sub_46EF4360ED20(env, 18169, v53);
                                }
                                tt.b[4] = v218;
                                if (((int)(NativeSupport.raw(18170, v217))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x1A0060007E005C);
                                    v217 = v54.intern();
                                    v56 = NewGlobalRef(v217);
                                    v217 = sub_46EF4360ED20(env, 18170, v56);
                                }
                                tt.b[5] = v217;
                                if (((int)(NativeSupport.raw(18171, v216))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x13007800340009);
                                    v216 = v57.intern();
                                    v59 = NewGlobalRef(v216);
                                    v216 = sub_46EF4360ED20(env, 18171, v59);
                                }
                                tt.b[6] = v216;
                                if (((int)(NativeSupport.raw(18173, v215))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x5D007200390015);
                                    v215 = v60.intern();
                                    v62 = NewGlobalRef(v215);
                                    v215 = sub_46EF4360ED20(env, 18173, v62);
                                }
                                tt.b[7] = v215;
                                if (((int)(NativeSupport.raw(18174, v214))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x4E0073007D0022);
                                    v214 = v63.intern();
                                    v65 = NewGlobalRef(v214);
                                    v214 = sub_46EF4360ED20(env, 18174, v65);
                                }
                                tt.b[8] = v214;
                                tt.b[9] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(18175, v213))) != 0) {
                                    if (tt.d != 0) {
                                        // goto LABEL_55;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v213 = v66.intern();
                                    v68 = NewGlobalRef(v213);
                                    v213 = sub_46EF4360ED20(env, 18175, v68);
                                    if (tt.d != 0) {
                                        // label LABEL_55:
                                        tt.d[9] = v213;
                                        if (((int)(NativeSupport.raw(18176, v212))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x28002A0002003E);
                                            v212 = v69.intern();
                                            v71 = NewGlobalRef(v212);
                                            v212 = sub_46EF4360ED20(env, 18176, v71);
                                        }
                                        tt.b[10] = v212;
                                        if (((int)(NativeSupport.raw(18178, v211))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x27007900580065);
                                            v211 = v72.intern();
                                            v74 = NewGlobalRef(v211);
                                            v211 = sub_46EF4360ED20(env, 18178, v74);
                                        }
                                        tt.b[11] = v211;
                                        if (((int)(NativeSupport.raw(18179, v210))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x79006A004E0056);
                                            v210 = v76.intern();
                                            v78 = NewGlobalRef(v210);
                                            v210 = sub_46EF4360ED20(env, 18179, v78);
                                        }
                                        tt.b[12] = v210;
                                        if (((int)(NativeSupport.raw(18180, v209))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v80 = NativeSupport.newString(stack);
                                            v209 = v80.intern();
                                            v82 = NewGlobalRef(v209);
                                            v209 = sub_46EF4360ED20(env, 18180, v82);
                                        }
                                        tt.b[13] = v209;
                                        if (((int)(NativeSupport.raw(18181, v208))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            v208 = v84.intern();
                                            v86 = NewGlobalRef(v208);
                                            v208 = sub_46EF4360ED20(env, 18181, v86);
                                        }
                                        tt.b[14] = v208;
                                        if (((int)(NativeSupport.raw(18183, v207))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v88 = NativeSupport.newString(stack);
                                            v207 = v88.intern();
                                            v90 = NewGlobalRef(v207);
                                            v207 = sub_46EF4360ED20(env, 18183, v90);
                                        }
                                        tt.b[15] = v207;
                                        if (((int)(NativeSupport.raw(18185, v206))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v92 = NativeSupport.newString(stack);
                                            v206 = v92.intern();
                                            v94 = NewGlobalRef(v206);
                                            v206 = sub_46EF4360ED20(env, 18185, v94);
                                        }
                                        tt.b[16] = v206;
                                        if (((int)(NativeSupport.raw(18188, v205))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v96 = NativeSupport.newString(stack);
                                            v205 = v96.intern();
                                            v98 = NewGlobalRef(v205);
                                            v205 = sub_46EF4360ED20(env, 18188, v98);
                                        }
                                        tt.b[17] = v205;
                                        if (((int)(NativeSupport.raw(18190, v204))) != 0) {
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
                                            v100 = NativeSupport.newString(&0x7D003000390028);
                                            v204 = v100.intern();
                                            v102 = NewGlobalRef(v204);
                                            v204 = sub_46EF4360ED20(env, 18190, v102);
                                        }
                                        tt.b[18] = v204;
                                        if (((int)(NativeSupport.raw(18194, v203))) != 0) {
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
                                            v104 = NativeSupport.newString(stack);
                                            v203 = v104.intern();
                                            v106 = NewGlobalRef(v203);
                                            v203 = sub_46EF4360ED20(env, 18194, v106);
                                        }
                                        tt.b[19] = v203;
                                        if (((int)(NativeSupport.raw(18197, v202))) != 0) {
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
                                            v108 = NativeSupport.newString(stack);
                                            v202 = v108.intern();
                                            v110 = NewGlobalRef(v202);
                                            v202 = sub_46EF4360ED20(env, 18197, v110);
                                        }
                                        tt.b[20] = v202;
                                        if (((int)(NativeSupport.raw(18198, v201))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v112 = NativeSupport.newString(stack);
                                            v201 = v112.intern();
                                            v114 = NewGlobalRef(v201);
                                            v201 = sub_46EF4360ED20(env, 18198, v114);
                                        }
                                        tt.b[21] = v201;
                                        if (((int)(NativeSupport.raw(18199, v200))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v116 = NativeSupport.newString(stack);
                                            v200 = v116.intern();
                                            v118 = NewGlobalRef(v200);
                                            v200 = sub_46EF4360ED20(env, 18199, v118);
                                        }
                                        tt.b[22] = v200;
                                        if (((int)(NativeSupport.raw(18200, v199))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v120 = NativeSupport.newString(stack);
                                            v199 = v120.intern();
                                            v122 = NewGlobalRef(v199);
                                            v199 = sub_46EF4360ED20(env, 18200, v122);
                                        }
                                        tt.b[23] = v199;
                                        if (((int)(NativeSupport.raw(18202, v198))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v124 = NativeSupport.newString(stack);
                                            v198 = v124.intern();
                                            v126 = NewGlobalRef(v198);
                                            v198 = sub_46EF4360ED20(env, 18202, v126);
                                        }
                                        tt.b[24] = v198;
                                        if (((int)(NativeSupport.raw(18203, v197))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v128 = NativeSupport.newString(stack);
                                            v197 = v128.intern();
                                            v130 = NewGlobalRef(v197);
                                            v197 = sub_46EF4360ED20(env, 18203, v130);
                                        }
                                        tt.b[25] = v197;
                                        if (((int)(NativeSupport.raw(18204, v196))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v132 = NativeSupport.newString(stack);
                                            v196 = v132.intern();
                                            v134 = NewGlobalRef(v196);
                                            v196 = sub_46EF4360ED20(env, 18204, v134);
                                        }
                                        tt.b[26] = v196;
                                        if (((int)(NativeSupport.raw(18206, v195))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v136 = NativeSupport.newString(stack);
                                            v195 = v136.intern();
                                            v138 = NewGlobalRef(v195);
                                            v195 = sub_46EF4360ED20(env, 18206, v138);
                                        }
                                        tt.b[27] = v195;
                                        if (((int)(NativeSupport.raw(18208, v194))) != 0) {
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
                                            v140 = NativeSupport.newString(&0x5000690010003D);
                                            v194 = v140.intern();
                                            v142 = NewGlobalRef(v194);
                                            v194 = sub_46EF4360ED20(env, 18208, v142);
                                        }
                                        tt.b[28] = v194;
                                        if (((int)(NativeSupport.raw(18209, v193))) != 0) {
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
                                            v144 = NativeSupport.newString(stack);
                                            v193 = v144.intern();
                                            v146 = NewGlobalRef(v193);
                                            v193 = sub_46EF4360ED20(env, 18209, v146);
                                        }
                                        tt.b[29] = v193;
                                        if (((int)(NativeSupport.raw(18213, v192))) != 0) {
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
                                            v148 = NativeSupport.newString(stack);
                                            v192 = v148.intern();
                                            v150 = NewGlobalRef(v192);
                                            v192 = sub_46EF4360ED20(env, 18213, v150);
                                        }
                                        tt.b[30] = v192;
                                        if (((int)(NativeSupport.raw(18215, v191))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v152 = NativeSupport.newString(stack);
                                            v191 = v152.intern();
                                            v154 = NewGlobalRef(v191);
                                            v191 = sub_46EF4360ED20(env, 18215, v154);
                                        }
                                        tt.b[31] = v191;
                                        if (((int)(NativeSupport.raw(18217, v190))) != 0) {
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
                                            v156 = NativeSupport.newString(stack);
                                            v190 = v156.intern();
                                            v158 = NewGlobalRef(v190);
                                            v190 = sub_46EF4360ED20(env, 18217, v158);
                                        }
                                        tt.b[32] = v190;
                                        if (((int)(NativeSupport.raw(18222, v189))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v160 = NativeSupport.newString(stack);
                                            v189 = v160.intern();
                                            v162 = NewGlobalRef(v189);
                                            v189 = sub_46EF4360ED20(env, 18222, v162);
                                        }
                                        tt.b[33] = v189;
                                        if (((int)(NativeSupport.raw(18224, v188))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v164 = NativeSupport.newString(stack);
                                            v188 = v164.intern();
                                            v166 = NewGlobalRef(v188);
                                            v188 = sub_46EF4360ED20(env, 18224, v166);
                                        }
                                        tt.b[34] = v188;
                                        if (((int)(NativeSupport.raw(18225, v187))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v168 = NativeSupport.newString(stack);
                                            v187 = v168.intern();
                                            v170 = NewGlobalRef(v187);
                                            v187 = sub_46EF4360ED20(env, 18225, v170);
                                        }
                                        tt.b[35] = v187;
                                        if (((int)(NativeSupport.raw(18227, v186))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v172 = NativeSupport.newString(stack);
                                            v186 = v172.intern();
                                            v174 = NewGlobalRef(v186);
                                            v186 = sub_46EF4360ED20(env, 18227, v174);
                                        }
                                        tt.b[36] = v186;
                                        if (((int)(NativeSupport.raw(18229, v185))) != 0) {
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
                                            v185 = v176.intern();
                                            v178 = NewGlobalRef(v185);
                                            v185 = sub_46EF4360ED20(env, 18229, v178);
                                        }
                                        tt.b[37] = v185;
                                        if (((int)(NativeSupport.raw(18233, v184))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v180 = NativeSupport.newString(stack);
                                            v184 = v180.intern();
                                            v182 = NewGlobalRef(v184);
                                            v184 = sub_46EF4360ED20(env, 18233, v182);
                                        }
                                        tt.b[38] = v184;
                                        return;
                                    }
                                }
                                // label LABEL_108:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v219 = v48.intern();
                            v50 = NewGlobalRef(v219);
                            v219 = sub_46EF4360ED20(env, 18167, v50);
                            if (tt.d != 0) {
                                // goto LABEL_30;
                            }
                        }
                        // goto LABEL_108;
                    }
                }
                // goto LABEL_108;
            }
        }
        // goto LABEL_108;
    }

    // native EA: 0x46ef409aef30  ((JJ)Ljava/lang/Class;)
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

        v53 = tt.a(arg0);
        v54 = v53;
        if (tt.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= tt.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((tt.b[0] == 0) || (v15 = tt.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((tt.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (tt.class == 0) {
            // goto LABEL_41;
        }
        if (tt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (tt.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, tt.class, tt.d);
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
        if (tt.class == 0) {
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
        if (tt.class == 0) {
            // goto LABEL_41;
        }
        if (tt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, tt.class, tt.b);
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

    // native EA: 0x46ef409af710  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef409afb90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (tt.class == 0) {
            // goto LABEL_4;
        }
        if (tt.a == 0) {
            // goto LABEL_4;
        }
        v30 = tt.a(arg0);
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
                if (tt.class == 0) {
                    // goto LABEL_4;
                }
                if (tt.b == 0) {
                    // goto LABEL_4;
                }
                v30 = tt.b(v30);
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

    // native EA: 0x46ef409aff70  ((JJ)Ljava/lang/reflect/Field;)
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

        if (tt.class == 0) {
            // goto LABEL_4;
        }
        if (tt.a == 0) {
            // goto LABEL_4;
        }
        v150 = tt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tt.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (tt.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= tt.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (tt.b[0] != 0) {
            v16 = tt.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (tt.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (tt.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < tt.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (tt.d[0] != 0) {
                        v150 = tt.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (tt.d[0] != 0) {
                            v150 = tt.d[0].substring(v151);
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
                            if (tt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (tt.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = tt.b(v150);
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
                            if (tt.d[0] != 0) {
                                v150 = tt.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (tt.d[0] != 0) {
                                    v150 = tt.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (tt.d[0] != 0) {
                                        v150 = tt.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = tt.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (tt.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = tt.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (tt.b == 0) {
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
                                                if (tt.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                tt.b[(int)v151] = v124;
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
                                                        if (tt.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (tt.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = tt.b(v150);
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
                                            if (tt.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = tt.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(18184, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 18184, v94);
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
                                                if (((int)(NativeSupport.raw(18186, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 18186, v148);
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
                                            if (tt.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = tt.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = tt.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (tt.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (tt.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = tt.b(&0x35A7F02AAE5B4);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = tt.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (tt.class == 0) {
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
        v108 = tt.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (tt.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = tt.b[0].getKey();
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

    // native EA: 0x46ef409b1f50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef409b26d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (tt.class == 0) {
            // goto LABEL_4;
        }
        if (tt.a == 0) {
            // goto LABEL_4;
        }
        v37 = tt.a(arg0);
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
                if (tt.class == 0) {
                    // goto LABEL_4;
                }
                if (tt.b == 0) {
                    // goto LABEL_4;
                }
                v37 = tt.b(v37);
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

    // native EA: 0x46ef409b2b30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (tt.class == 0) {
            // goto LABEL_4;
        }
        if (tt.a == 0) {
            // goto LABEL_4;
        }
        v315 = tt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tt.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (tt.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= tt.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((tt.b[0] == 0) || (v16 = tt.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = tt.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (tt.b[0] != 0) {
                v315 = tt.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (tt.class == 0) {
            // goto LABEL_4;
        }
        if (tt.b == 0) {
            // goto LABEL_4;
        }
        v315 = tt.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (tt.class == 0) {
                    // goto LABEL_4;
                }
                if (tt.b == 0) {
                    // goto LABEL_4;
                }
                v315 = tt.b(v315);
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
        if (tt.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (tt.a == 0) {
                // goto LABEL_4;
            }
            v315 = tt.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(18201, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 18201, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = tt.b(&0x35A7F02AAE5B4);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (tt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (tt.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = tt.b(v315);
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
                        if (tt.b == 0) {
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
                        if (tt.b == 0) {
                            // goto LABEL_289;
                        }
                        tt.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(18205, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 18205, v172);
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
                        if (((int)(NativeSupport.raw(18207, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 18207, v197);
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
                        if (tt.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = tt.b[0].getName();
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
                        if (tt.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = tt.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(18210, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 18210, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (tt.class == 0) {
                            // goto LABEL_4;
                        }
                        if (tt.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = tt.b(&0x35A7F02AAE5B4);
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
            if (tt.class == 0) {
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

    // native EA: 0x46ef409b6050  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 222)) > 0xB) || (, !(_bittest(&2057, (int)(v139 + 34))))) {
            if (((int)v139) != 81) {
                if (tt.class == 0) {
                    // goto LABEL_19;
                }
                if (tt.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (tt.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, tt.class, tt.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (tt.b == 0) {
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
                v139 = NativeSupport.raw(a1, tt.class, tt.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (tt.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, tt.class, tt.a, arg4);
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
                                    if (v139 == 239) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 85) {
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
        if (tt.class == 0) {
            // goto LABEL_19;
        }
        if (tt.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, tt.class, tt.c, arg4);
        v20 = env;
        if (tt.b == 0) {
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
        v139 = NativeSupport.raw(a1, tt.class, tt.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (tt.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, tt.class, tt.a, arg4);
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
                            case 222:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 225:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 233:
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
        if (((int)(NativeSupport.raw(18211, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 18211, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(18212, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 18212, v111);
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
        if (((int)(NativeSupport.raw(18214, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 18214, v114);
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

    // native EA: 0x46ef409b7e60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = tt.a(arg0);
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

    // native EA: 0x46ef409b84e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (tt.class == 0) {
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
        if (tt.class == 0) {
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
        if (((int)(NativeSupport.raw(18219, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 18219, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(18220, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 18220, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(18221, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 18221, v79);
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
            super.<init>(v86, tt.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef409b9690  (()V)
    // lift confidence: medium
    private static void _bf4b03e8a870942237a2c998c0494525() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v40;
            long v45;
            long v46;
            long v52;
            long v54;
            long v61;
            long v69;
            long v77;
            long v79;
            long v85;
            long v87;
            long v89;
            long v96;
            long v104;
            long v109;
            long v118;
            long v120;
            long v124;
            long v129;
            long v130;

        v130 = Object.lookup();
        if (v130 != 0) {
            v130 = v130.lookupClass();
            v130 = odd.Ik(v130);
            tt.a = v130;
            v13 = tt.a ^ 0x7E4EDC177F14;
            v130 = (int)(((tt.a ^ 0x7E4EDC177F14) >> 32) >>> 32);
            v130 = 39;
            v130 = new Object[(int)v130];
            if (v130 != 0) {
                tt.b = v130;
                v130 = 39;
                v130 = new String[(int)v130];
                if (v130 != 0) {
                    tt.d = v130;
                    tt.a();
                    if (((int)(NativeSupport.raw(18216, v129))) == 0) {
                        v52 = Object.lookup();
                        return;
                        v54 = new Class[3];
                        v54[0] = MethodHandles.Lookup.class;
                        v54[1] = String.class;
                        v54[2] = MethodType.class;
                        v61 = MethodType.methodType();
                        v52.findStatic();
                        v69 = new Class[2];
                        v69[0] = Long.TYPE;
                        v69[1] = Long.TYPE;
                        v77 = MethodType.methodType();
                        v79 = new Object[3];
                        v79[0] = v52;
                        v79[1] = "\u00ef";
                        v79[2] = v77;
                        v129 = InternalUtil.invokeMethodHandle();
                        v129 = InternalUtil.spreadOf();
                        v85 = NewGlobalRef(v129);
                        v129 = sub_46EF4360ED20(a1, 18216, v85);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v130 = v33.intValue();
                    v130 = 38;
                    if (((int)(NativeSupport.raw(18218, v129))) == 0) {
                        v87 = Object.lookup();
                        return;
                        v89 = new Class[3];
                        v89[0] = MethodHandles.Lookup.class;
                        v89[1] = String.class;
                        v89[2] = MethodType.class;
                        v96 = MethodType.methodType();
                        return;
                        v87.findStatic();
                        v104 = new Class[3];
                        v109 = env;
                        NativeSupport.raw(a1, v104, 0, Integer.TYPE);
                        v104[1] = Long.TYPE;
                        v104[2] = Long.TYPE;
                        v118 = MethodType.methodType();
                        v120 = new Object[3];
                        v120[0] = v87;
                        v120[1] = "\u00ef";
                        v120[2] = v118;
                        v129 = InternalUtil.invokeMethodHandle();
                        v129 = InternalUtil.spreadOf();
                        v124 = NewGlobalRef(v129);
                        v129 = sub_46EF4360ED20(a1, 18218, v124);
                    }
                    v36 = new Object[3];
                    v40 = Integer.valueOf();
                    v36[0] = v40;
                    v45 = Long.valueOf();
                    v36[1] = v45;
                    v46 = Long.valueOf();
                    v36[2] = v46;
                    InternalUtil.invokeSpread();
                }
            }
        }
    }

}
