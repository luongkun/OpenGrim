package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/o_
public class o_ {

    private static iq[] l; // [La/iq;
    private dw U; // La/dw;
    private wH L; // La/wH;
    private jn E; // La/jn;
    private NX s; // La/NX;
    private mL P; // La/mL;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public o_(dw arg0, wH arg1, jn arg2, NX arg3) {
        // non-native constructor; body in original jar
    }

    public jn R() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public void v(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3e6b1d50  (()V)
    // lift confidence: high
    public void A() {
        if (self.P != 0) {
            self.P.t();
        }
    }

    // native EA: 0x46ef3e6b1f30  ((III)Z)
    // lift confidence: medium
    public boolean K(int arg0, int arg1, int arg2) {
            long v11;
            long v16;
            long v18;
            long v19;
            long v24;
            long v25;
            long v29;
            long v33;
            long v36;
            long v42;
            long v51;
            long v54;
            long v59;
            long v62;
            long v73;
            long v75;
            long v81;
            long v84;

        if (((int)(NativeSupport.raw(25084, v84))) == 0) {
            v33 = Object.lookup();
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[6];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, Object.class);
            v59 = env;
            v62 = NativeSupport.raw(a1, Integer.class);
            v51[1] = v62;
            v51[2] = Integer.TYPE;
            v51[3] = Integer.TYPE;
            v51[4] = Long.TYPE;
            v51[5] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v33;
            v75[1] = "a";
            v75[2] = v73;
            v84 = InternalUtil.invokeMethodHandle();
            v84 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(a1, 25084, v81);
        }
        v11 = new Object[6];
        v11[0] = self.P;
        v16 = Integer.valueOf();
        v11[1] = v16;
        v18 = Integer.valueOf();
        v11[2] = v18;
        v19 = Integer.valueOf();
        v11[3] = v19;
        v24 = Long.valueOf();
        v11[4] = v24;
        v25 = Long.valueOf();
        v11[5] = v25;
        v29 = InternalUtil.invokeSpread();
            return (v29.booleanValue() != 0);
    }

    // native EA: 0x46ef3e6b2ca0  ((IIIIII)Z)
    // lift confidence: high
    public boolean c(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        Object[] stack = new Object[256];
            long v18;

        if (self.s != 0) {
            v18 = self.s.i(arg0, stack[1], arg1, stack[3], arg2, stack[5]);
        }
            return (v18 = self.s.i(arg0, stack[1], arg1, stack[3], arg2, stack[5]) != 0);
    }

    public int W() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef3e6b2eb0  (()I)
    // lift confidence: medium
    public int c() {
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

        if (((int)(NativeSupport.raw(25085, v66))) == 0) {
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
            v56[1] = "a";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 25085, v62);
        }
        v11 = new Object[3];
        v11[0] = self.U;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.intValue();
    }

    public i9 B(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public boolean o(int arg0, int arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean M(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean W(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean k(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean i(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean O(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public double B(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    public boolean r(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean m(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3e6b39a0  ((III)Z)
    // lift confidence: high
    public boolean y(int arg0, int arg1, int arg2) {
        Object[] stack = new Object[256];
            long v15;

        if (self.P != 0) {
            v15 = self.P.o(arg0, stack[1], arg1);
        }
            return (v15 = self.P.o(arg0, stack[1], arg1) != 0);
    }

    public boolean B(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3e6b3b90  ((III)I)
    // lift confidence: medium
    public int y(int arg0, int arg1, int arg2) {
            long v11;
            long v16;
            long v18;
            long v19;
            long v24;
            long v25;
            long v29;
            long v33;
            long v36;
            long v42;
            long v52;
            long v66;
            long v68;
            long v74;
            long v77;
            long v78;

        if (((int)(NativeSupport.raw(25086, v77))) == 0) {
            v33 = Object.lookup();
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            v78 = v33.findStatic();
            v52 = new Class[6];
            v52[0] = Object.class;
            v52[1] = Integer.TYPE;
            v52[2] = Integer.TYPE;
            v52[3] = Integer.TYPE;
            v52[4] = Long.TYPE;
            v52[5] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v33;
            v68[1] = "a";
            v68[2] = v66;
            v77 = InternalUtil.invokeMethodHandle();
            v77 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(env, 25086, v74);
        }
        v11 = new Object[6];
        v11[0] = self.P;
        v16 = Integer.valueOf();
        v11[1] = v16;
        v18 = Integer.valueOf();
        v11[2] = v18;
        v19 = Integer.valueOf();
        v11[3] = v19;
        v24 = Long.valueOf();
        v11[4] = v24;
        v25 = Long.valueOf();
        v11[5] = v25;
        v29 = InternalUtil.invokeSpread();
            return v29.intValue();
    }

    public boolean e(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public double e(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    public boolean F(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean m(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3e6b4820  ((III)Z)
    // lift confidence: high
    public boolean L(int arg0, int arg1, int arg2) {
        Object[] stack = new Object[256];
            long v15;

        if (self.P != 0) {
            v15 = self.P.T(arg0, stack[1], arg1);
        }
            return (v15 = self.P.T(arg0, stack[1], arg1) != 0);
    }

    public boolean z(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3e6b4a10  ((III)Z)
    // lift confidence: high
    public boolean g(int arg0, int arg1, int arg2) {
        Object[] stack = new Object[256];
            long v15;

        if (self.P != 0) {
            v15 = self.P.q(arg0, stack[1], arg1);
        }
            return (v15 = self.P.q(arg0, stack[1], arg1) != 0);
    }

    // native EA: 0x46ef3e6b4c00  ((III)Z)
    // lift confidence: medium
    public boolean t(int arg0, int arg1, int arg2) {
            long v11;
            long v16;
            long v18;
            long v19;
            long v24;
            long v25;
            long v29;
            long v33;
            long v36;
            long v42;
            long v51;
            long v54;
            long v59;
            long v62;
            long v73;
            long v75;
            long v81;
            long v84;

        if (((int)(NativeSupport.raw(25087, v84))) == 0) {
            v33 = Object.lookup();
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[6];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, Object.class);
            v59 = env;
            v62 = NativeSupport.raw(a1, Integer.class);
            v51[1] = v62;
            v51[2] = Integer.TYPE;
            v51[3] = Integer.TYPE;
            v51[4] = Long.TYPE;
            v51[5] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v33;
            v75[1] = "a";
            v75[2] = v73;
            v84 = InternalUtil.invokeMethodHandle();
            v84 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(a1, 25087, v81);
        }
        v11 = new Object[6];
        v11[0] = self.P;
        v16 = Integer.valueOf();
        v11[1] = v16;
        v18 = Integer.valueOf();
        v11[2] = v18;
        v19 = Integer.valueOf();
        v11[3] = v19;
        v24 = Long.valueOf();
        v11[4] = v24;
        v25 = Long.valueOf();
        v11[5] = v25;
        v29 = InternalUtil.invokeSpread();
            return (v29.booleanValue() != 0);
    }

    public double i(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    public boolean Y(int arg0, int arg1, int arg2, iq arg3) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean w(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean I(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean Y(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean p(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean n(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3e6b58e0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean N(Object[] arg0) {
            byte v11;
            int v15;
            int v18;
            byte v24;
            long v26;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v45;
            long v51;
            long v52;
            long v53;
            long v59;
            long v60;
            long v64;
            long v67;
            long v68;
            long v69;
            long v71;
            long v74;
            long v76;
            long v79;
            long v85;
            long v88;
            long v94;
            long v97;
            long v99;
            long v105;
            long v107;
            long v108;
            long v110;
            long v111;
            long v113;
            long v115;
            long v116;
            long v122;
            long v123;
            long v127;
            long v129;
            long v130;
            long v132;
            long v133;
            long v139;
            long v141;
            long v147;
            long v149;
            long v156;
            long v164;
            long v168;
            long v170;
            long v176;
            long v178;
            long v181;
            long v185;
            long v187;
            long v193;
            long v194;
            long v199;
            long v201;
            long v204;
            long v206;
            long v212;
            long v215;
            long v216;
            long v222;
            long v223;
            long v227;
            long v229;
            long v230;
            long v233;
            long v234;
            long v240;
            long v241;
            long v245;
            long v247;
            long v248;
            long v251;
            long v252;
            long v255;
            long v259;
            long v261;
            long v267;
            long v268;
            long v273;
            long v275;
            long v278;
            long v280;
            long v286;
            long v288;
            long v295;
            long v297;
            long v303;
            long v304;
            long v309;
            long v311;
            long v314;
            long v316;
            long v322;
            long v325;
            long v326;
            long v332;
            long v333;
            long v337;
            long v339;
            long v340;
            long v342;
            long v349;
            long v351;
            long v357;
            long v358;
            long v363;
            long v365;
            long v368;
            long v370;
            long v376;
            long v379;
            long v384;
            long v385;
            long v389;
            long v393;
            long v395;
            long v402;
            long v407;
            long v416;
            long v418;
            long v424;
            long v428;
            long v432;
            long v435;
            long v437;
            long v438;
            long v440;
            long v443;
            long v445;
            long v446;
            long v452;
            long v454;
            long v460;
            long v462;
            long v468;
            long v476;
            long v479;
            long v481;
            long v487;
            long v489;
            long v495;
            long v496;
            long v497;
            long v503;
            long v504;
            long v508;
            long v510;
            long v511;
            long v512;
            long v514;
            long v516;
            long v518;
            long v522;
            long v524;
            long v529;
            long v530;
            long v532;
            long v534;
            long v535;
            long v538;
            long v542;
            long v544;
            long v547;
            long v551;
            long v553;
            long v556;
            long v558;
            long v564;
            long v566;
            long v567;
            long v573;
            long v574;
            long v578;
            long v588;
            long v589;
            long v590;
            long v594;
            long v599;
            long v603;
            long v605;
            long v612;
            long v617;
            long v626;
            long v628;
            long v634;
            long v636;
            long v641;
            long v643;
            long v650;
            long v655;
            long v664;
            long v666;
            long v672;
            long v674;
            long v679;
            long v680;
            long v684;
            long v688;
            long v690;
            long v692;
            long v694;
            long v697;
            long v703;
            long v704;
            Object[] v705 = new Object[7];
            long v706;
            long v707;
            int v709;
            long v710;
            long v713;

        if (arg0 == 0) {
            // goto LABEL_347;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_348;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_76;
        }
        if (arg0[2] == 0) {
            // goto LABEL_347;
        }
        v15 = arg0[2].intValue();
        if (arg0 == 0) {
            // goto LABEL_347;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // goto LABEL_78;
        }
        if (arg0[0] == 0) {
            // goto LABEL_347;
        }
        v18 = arg0[0].intValue();
        if (arg0 == 0) {
            // goto LABEL_347;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof Integer) == 0) {
            // label LABEL_78:
            // goto LABEL_77;
        }
        if (arg0[1] == 0) {
            // goto LABEL_347;
        }
        v709 = arg0[1].intValue();
        if (arg0 == 0) {
            // goto LABEL_347;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        v24 = arg0[3] instanceof Long;
        if (v24 == 0) {
            // label LABEL_76:
            // label LABEL_77:
            // goto LABEL_348;
        }
        if (arg0[3] == 0) {
            // label LABEL_347:
            // label LABEL_348:
            // goto LABEL_349;
        }
        v26 = arg0[3].longValue();
        v30 = o_.a ^ v26;
        if (((int)(NativeSupport.raw(25088, v703))) == 0) {
            v74 = Object.lookup();
            return false;
            v76 = new Class[3];
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v85 = MethodType.methodType();
            v707 = v74.findStatic();
            return false;
            v88 = new Class[2];
            v94 = GetStaticObjectField(Long.class);
            v88[0] = v94;
            v88[1] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v74;
            v99[1] = "\u00ce";
            v99[2] = v97;
            v703 = InternalUtil.invokeMethodHandle();
            v703 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v703);
            v703 = sub_46EF4360ED20(a1, 25088, v105);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = Long.valueOf();
        v32[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(25089, v703))) != 0) {
            // goto LABEL_45;
        }
        if (Object.class == 0) {
            // goto LABEL_108;
        }
        if (lookup == 0) {
            // goto LABEL_108;
        }
        v107 = Object.lookup();
        // goto LABEL_108;
        v132 = env;
        if (Class.class == 0) {
            // goto LABEL_162;
        }
        v133 = NativeSupport.raw(a1, 3, Class.class, 0);
        v132 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_162;
        }
        NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
        v132 = env;
        if (String.class == 0) {
            // goto LABEL_162;
        }
        NativeSupport.raw(a1, v133, 1, String.class);
        v132 = env;
        if (MethodType.class == 0) {
            // goto LABEL_162;
        }
        NativeSupport.raw(a1, v133, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_108;
        }
        v139 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        // goto LABEL_108;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_108;
        }
        v141 = env;
        if (self.findStatic == 0) {
            v108 = NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        NativeSupport.raw(a1, "a");
        v107.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (Boolean.class == 0) {
            // goto LABEL_108;
        }
        v147 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_383;
        }
        v713 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v132 = env;
        if (Class.class == 0) {
            // goto LABEL_162;
        }
        v149 = NativeSupport.raw(a1, 6, Class.class, 0);
        v132 = env;
        if (Object.class == 0) {
            // goto LABEL_162;
        }
        NativeSupport.raw(a1, v149, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_108;
        }
        v147 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_383;
        }
        v156 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v149[1] = v156;
        v149[2] = Integer.TYPE;
        v149[3] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        v147 = env;
        if (Long.TYPE == 0) {
            // label LABEL_383:
            v108 = NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        v164 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v149[4] = v164;
        v149[5] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_108;
        }
        v168 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v132 = env;
        if (Object.class == 0) {
            // label LABEL_162:
            v108 = NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        v170 = NativeSupport.raw(a1, 3, Object.class, 0, v149, v139);
        v170[0] = v107;
        v170[1] = "a";
        v170[2] = v168;
        if (InternalUtil.class == 0) {
            // goto LABEL_108;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_108;
        }
        v703 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_108;
        }
        v703 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v176 = NewGlobalRef(v703);
        v703 = sub_46EF4360ED20(a1, 25089, v176);
        // label LABEL_45:
        v44 = env;
        if (Object.class == 0) {
            v111 = NativeSupport.raw(a1);
            // goto LABEL_114;
        }
        v45 = NativeSupport.raw(a1, 6, Object.class, 0, v32);
        v45[0] = self;
        if (Integer.class == 0) {
            // goto LABEL_112;
        }
        if (Integer.class == 0) {
            // goto LABEL_112;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_112;
        }
        v51 = Integer.valueOf();
        v45[1] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v52 = Integer.valueOf();
        v45[2] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v53 = Integer.valueOf();
        v45[3] = v53;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_112;
        }
        v59 = Long.valueOf();
        v45[4] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        v60 = Long.valueOf();
        v45[5] = v60;
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_112;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_112;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_112;
        }
        v64 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_108:
            v108 = NativeSupport.exceptionOccurred();
            // label LABEL_109:
            v110 = env;
            if (Pl.class == 0) {
                // goto LABEL_674;
            }
            if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                // goto LABEL_675;
            }
            // label LABEL_116:
            if (((int)(NativeSupport.raw(25090, v703))) != 0) {
                // goto LABEL_117;
            }
            // label LABEL_133:
            v130 = NativeSupport.exceptionOccurred();
            // label LABEL_189:
            v113 = env;
            if (Pl.class == 0) {
                // goto LABEL_624;
            }
            if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                // goto LABEL_625;
            }
            // label LABEL_191:
            // goto LABEL_192;
            v115 = env;
            if (Class.class == 0) {
                // goto LABEL_188;
            }
            v178 = NativeSupport.raw(a1, 3, Class.class, 0);
            v115 = env;
            // label LABEL_188:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_189;
            NativeSupport.raw(a1, v178, 2, v181);
            if (methodType == 0) {
                // goto LABEL_133;
            }
            v185 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            // goto LABEL_133;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            v187 = env;
            if (self.findStatic == 0) {
                v130 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v688 = NativeSupport.raw(a1, "a");
            v129.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (Pl.class == 0) {
                // goto LABEL_385;
            }
            v193 = env;
            v194 = NativeSupport.raw(a1, 3, Class.class, 0, v688, v185, MethodHandles.Lookup.class);
            v193 = env;
            NativeSupport.raw(a1, v194, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_187;
            }
            v199 = env;
            if (Long.TYPE == 0) {
                v212 = NativeSupport.raw(a1);
                // goto LABEL_388;
            }
            v201 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v194[1] = v201;
            v194[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_187;
            }
            v204 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v193 = env;
            v206 = NativeSupport.raw(a1, 3, Object.class, 0, v194);
            v206[0] = v129;
            v206[1] = "\u00ce";
            v206[2] = v204;
            v703 = InternalUtil.invokeMethodHandle();
            v703 = InternalUtil.spreadOf();
            v511 = NewGlobalRef(v703);
            v703 = sub_46EF4360ED20(a1, 25090, v511);
            // label LABEL_117:
            v115 = env;
            v116 = NativeSupport.raw(a1, 3, Object.class, 0);
            v116[0] = v130;
            v122 = Long.valueOf();
            v116[1] = v122;
            v123 = Long.valueOf();
            v116[2] = v123;
            v127 = InternalUtil.invokeSpread();
            if (v127 != 0) {
                Throw();
            } else {
                v428 = env;
                if (NullPointerException.class == 0) {
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_189;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_133;
            // goto LABEL_188;
            // label LABEL_187:
            v212 = NativeSupport.exceptionOccurred();
            // label LABEL_388:
            if ((v212 instanceof Pl) == 0) {
                // goto LABEL_479;
            }
            // label LABEL_192:
            if (((int)(NativeSupport.raw(25091, v703))) != 0) {
                // goto LABEL_193;
            }
            if (Object.class == 0) {
                // goto LABEL_209;
            }
            if (lookup == 0) {
                // goto LABEL_209;
            }
            v229 = Object.lookup();
            // goto LABEL_209;
            v251 = env;
            if (Class.class == 0) {
                // goto LABEL_259;
            }
            v252 = NativeSupport.raw(a1, 3, Class.class, 0);
            v251 = env;
            // label LABEL_259:
            v230 = NativeSupport.raw(a1);
            // goto LABEL_210;
            NativeSupport.raw(a1, v252, 2, v255);
            if (methodType == 0) {
                // goto LABEL_209;
            }
            v259 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            // goto LABEL_209;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            v261 = env;
            if (self.findStatic == 0) {
                v230 = NativeSupport.raw(a1);
                // goto LABEL_210;
            }
            v690 = NativeSupport.raw(a1, "a");
            v229.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_209:
                v230 = NativeSupport.exceptionOccurred();
                // label LABEL_210:
                v113 = env;
                if (Pl.class == 0) {
                    // goto LABEL_624;
                }
                if ((NativeSupport.raw(a1, v230, Pl.class)) == 0) {
                    // goto LABEL_625;
                }
                // goto LABEL_212;
            }
            if (Pl.class == 0) {
                // goto LABEL_385;
            }
            v267 = env;
            v268 = NativeSupport.raw(a1, 3, Class.class, 0, v690, v259, MethodHandles.Lookup.class);
            v267 = env;
            NativeSupport.raw(a1, v268, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_258;
            }
            v273 = env;
            if (Long.TYPE == 0) {
                v286 = NativeSupport.raw(a1);
                // goto LABEL_395;
            }
            v275 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v268[1] = v275;
            v268[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_258;
            }
            v278 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            v267 = env;
            v280 = NativeSupport.raw(a1, 3, Object.class, 0, v268);
            v280[0] = v229;
            v280[1] = "\u00ce";
            v280[2] = v278;
            v703 = InternalUtil.invokeMethodHandle();
            v703 = InternalUtil.spreadOf();
            v512 = NewGlobalRef(v703);
            v703 = sub_46EF4360ED20(a1, 25091, v512);
            // label LABEL_193:
            v215 = env;
            if (Object.class == 0) {
                v69 = NativeSupport.raw(a1);
                v113 = env;
                if (Pl.class == 0) {
                    // goto LABEL_624;
                }
                if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
                    // goto LABEL_625;
                }
                // goto LABEL_212;
            }
            v216 = NativeSupport.raw(a1, 3, Object.class, 0);
            v216[0] = v212;
            v222 = Long.valueOf();
            v216[1] = v222;
            v223 = Long.valueOf();
            v216[2] = v223;
            v227 = InternalUtil.invokeSpread();
            if (v227 != 0) {
                Throw();
            } else {
                v432 = env;
                if (NullPointerException.class == 0) {
                    v230 = NativeSupport.raw(a1);
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_209;
            // label LABEL_258:
            v286 = NativeSupport.exceptionOccurred();
            // label LABEL_395:
            if ((v286 instanceof Pl) == 0) {
                // goto LABEL_479;
            }
            // label LABEL_213:
            if (((int)(NativeSupport.raw(25093, v703))) != 0) {
                // goto LABEL_214;
            }
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            if (lookup == 0) {
                // goto LABEL_230;
            }
            v247 = Object.lookup();
            // goto LABEL_230;
            v233 = env;
            if (Class.class == 0) {
                // goto LABEL_285;
            }
            v288 = NativeSupport.raw(a1, 3, Class.class, 0);
            v233 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_285;
            }
            NativeSupport.raw(a1, v288, 0, MethodHandles.Lookup.class);
            v233 = env;
            if (String.class == 0) {
                // goto LABEL_285;
            }
            NativeSupport.raw(a1, v288, 1, String.class);
            v233 = env;
            if (MethodType.class == 0) {
                // goto LABEL_285;
            }
            NativeSupport.raw(a1, v288, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_230;
            }
            v295 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            // goto LABEL_230;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_230;
            }
            v297 = env;
            if (self.findStatic == 0) {
                v248 = NativeSupport.raw(a1);
                // goto LABEL_286;
            }
            v692 = NativeSupport.raw(a1, "a");
            v247.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v303 = env;
            v304 = NativeSupport.raw(a1, 3, Class.class, 0, v692, v295, MethodHandles.Lookup.class);
            v303 = env;
            NativeSupport.raw(a1, v304, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_284;
            }
            v309 = env;
            if (Long.TYPE == 0) {
                v322 = NativeSupport.raw(a1);
                // label LABEL_473:
                if ((v322 instanceof Pl) != 0) {
                    // label LABEL_289:
                    if (((int)(NativeSupport.raw(25094, v703))) != 0) {
                        // goto LABEL_290;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_306;
                    }
                    if (lookup == 0) {
                        // goto LABEL_306;
                    }
                    v339 = Object.lookup();
                    // goto LABEL_306;
                    v325 = env;
                    if (Class.class == 0) {
                        // goto LABEL_332;
                    }
                    v342 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v325 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_332;
                    }
                    NativeSupport.raw(a1, v342, 0, MethodHandles.Lookup.class);
                    v325 = env;
                    if (String.class == 0) {
                        // goto LABEL_332;
                    }
                    NativeSupport.raw(a1, v342, 1, String.class);
                    v325 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_332;
                    }
                    NativeSupport.raw(a1, v342, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_306;
                    }
                    v349 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_306;
                    }
                    // goto LABEL_306;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_306;
                    }
                    v351 = env;
                    if (self.findStatic == 0) {
                        v340 = NativeSupport.raw(a1);
                        // goto LABEL_333;
                    }
                    v694 = NativeSupport.raw(a1, "a");
                    v339.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_306;
                    }
                    v357 = env;
                    v358 = NativeSupport.raw(a1, 3, Class.class, 0, v694, v349, MethodHandles.Lookup.class);
                    v357 = env;
                    NativeSupport.raw(a1, v358, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_331;
                    }
                    v363 = env;
                    if (Long.TYPE == 0) {
                        v376 = NativeSupport.raw(a1);
                        // label LABEL_477:
                        if ((v376 instanceof Pl) != 0) {
                            // goto LABEL_336;
                        }
                        // goto LABEL_479;
                    }
                    v365 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v358[1] = v365;
                    v358[2] = Long.TYPE;
                    // label LABEL_331:
                    // goto LABEL_477;
                    v357 = env;
                    v370 = NativeSupport.raw(a1, 3, Object.class, 0, v358);
                    v370[0] = v339;
                    v370[1] = "\u00ce";
                    v370[2] = v368;
                    v703 = InternalUtil.invokeMethodHandle();
                    v703 = InternalUtil.spreadOf();
                    v518 = NewGlobalRef(v703);
                    v703 = sub_46EF4360ED20(a1, 25094, v518);
                    // label LABEL_290:
                    v325 = env;
                    v326 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v326[0] = v376;
                    if (Long.class == 0) {
                        // goto LABEL_306;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_306;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_306;
                    }
                    v332 = Long.valueOf();
                    v326[1] = v332;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_306;
                    }
                    v333 = Long.valueOf();
                    v326[2] = v333;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_306;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_306;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_306;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_306;
                    }
                    v337 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_306;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_306;
                    }
                    if (v337 != 0) {
                        Throw();
                        // label LABEL_306:
                        v340 = NativeSupport.exceptionOccurred();
                        // goto LABEL_333;
                    }
                    v437 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_306;
                    v340 = NativeSupport.raw(a1);
                    // label LABEL_333:
                    v113 = env;
                    if ((NativeSupport.raw(a1, v340, Pl.class)) != 0) {
                        // label LABEL_335:
                        // label LABEL_336:
                        if (((int)(NativeSupport.raw(25095, v703))) != 0) {
                            // label LABEL_337:
                            v379 = new Object[3];
                            v379[0] = v340;
                            v384 = Long.valueOf();
                            v379[1] = v384;
                            v385 = Long.valueOf();
                            v379[2] = v385;
                            v389 = InternalUtil.invokeSpread();
                            if (v389 == 0) {
                                // goto LABEL_347;
                            }
                            // goto LABEL_673;
                            return false;
                        }
                        v393 = Object.lookup();
                        return false;
                        v395 = new Class[3];
                        v395[0] = MethodHandles.Lookup.class;
                        v395[1] = String.class;
                        v395[2] = MethodType.class;
                        v402 = MethodType.methodType();
                        return false;
                        v393.findStatic();
                        return false;
                        v407 = new Class[3];
                        v407[0] = Object.class;
                        v407[1] = Long.TYPE;
                        v407[2] = Long.TYPE;
                        v416 = MethodType.methodType();
                        v418 = new Object[3];
                        v418[0] = v393;
                        v418[1] = "\u00ce";
                        v418[2] = v416;
                        v703 = InternalUtil.invokeMethodHandle();
                        v703 = InternalUtil.spreadOf();
                        v424 = NewGlobalRef(v703);
                        // label LABEL_613:
                        v703 = sub_46EF4360ED20(a1, 25095, v424);
                        // goto LABEL_337;
                    }
                    // goto LABEL_625;
                    // goto LABEL_624;
                    // label LABEL_332:
                    v340 = NativeSupport.raw(a1);
                    // goto LABEL_333;
                    // goto LABEL_331;
                    v376 = NativeSupport.raw(a1);
                    // goto LABEL_477;
                    // goto LABEL_385;
                }
                // label LABEL_479:
                v516 = env;
                // label LABEL_626:
                NativeSupport.raw(a1, v376);
                return false;
            }
            v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v304[1] = v311;
            v304[2] = Long.TYPE;
            // label LABEL_284:
            // goto LABEL_473;
            v303 = env;
            v316 = NativeSupport.raw(a1, 3, Object.class, 0, v304);
            v316[0] = v247;
            v316[1] = "\u00ce";
            v316[2] = v314;
            v703 = InternalUtil.invokeMethodHandle();
            v703 = InternalUtil.spreadOf();
            v514 = NewGlobalRef(v703);
            v703 = sub_46EF4360ED20(a1, 25093, v514);
            // label LABEL_214:
            v233 = env;
            v234 = NativeSupport.raw(a1, 3, Object.class, 0);
            v234[0] = v389;
            if (Long.class == 0) {
                // goto LABEL_230;
            }
            if (Long.class == 0) {
                // goto LABEL_230;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_230;
            }
            v240 = Long.valueOf();
            v234[1] = v240;
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v241 = Long.valueOf();
            v234[2] = v241;
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_230;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_230;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_230;
            }
            v245 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            if (v245 != 0) {
                Throw();
                // label LABEL_230:
                v248 = NativeSupport.exceptionOccurred();
                // goto LABEL_286;
            }
            v435 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_230;
            v248 = NativeSupport.raw(a1);
            // label LABEL_286:
            v113 = env;
            if ((NativeSupport.raw(a1, v248, Pl.class)) != 0) {
                // label LABEL_288:
                // goto LABEL_289;
            }
            // label LABEL_625:
            v516 = env;
            // goto LABEL_626;
            // label LABEL_624:
            NativeSupport.raw(a1);
            // goto LABEL_625;
            // label LABEL_285:
            v248 = NativeSupport.raw(a1);
            // goto LABEL_286;
            // goto LABEL_284;
            v322 = NativeSupport.raw(a1);
            // goto LABEL_473;
            // label LABEL_385:
            v69 = NativeSupport.exceptionOccurred();
            // label LABEL_386:
            // goto LABEL_625;
            v286 = NativeSupport.raw(a1);
            // goto LABEL_395;
            v212 = NativeSupport.raw(a1);
            // goto LABEL_388;
        }
        // label LABEL_112:
        v111 = NativeSupport.exceptionOccurred();
        // label LABEL_114:
        v113 = env;
        if (Pl.class == 0) {
            // goto LABEL_624;
        }
        if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
            // goto LABEL_625;
        }
        // goto LABEL_116;
        v704 = (int)(v64.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if ((v42 == 0) || (((int)v704) != 0)) {
            return false;
        }
        if (self == 0) {
            v67 = env;
            if (NullPointerException.class == 0) {
                v438 = NativeSupport.raw(a1);
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
        }
        v438 = NativeSupport.exceptionOccurred();
        // label LABEL_410:
        v440 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_386;
        }
        if ((NativeSupport.raw(a1, v438, Pl.class)) == 0) {
            if ((v438 instanceof Pl) == 0) {
                // goto LABEL_625;
            }
            // goto LABEL_212;
        }
        // goto LABEL_191;
        v704 = NativeSupport.getField(self, v68);
        if (NativeSupport.hasException()) {
            // label LABEL_72:
            v69 = NativeSupport.exceptionOccurred();
            v71 = env;
            if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
                if ((v69 instanceof Pl) == 0) {
                    // goto LABEL_675;
                }
                // label LABEL_212:
                // goto LABEL_213;
            }
            // goto LABEL_191;
            // goto LABEL_488;
        }
        if (v30 <= 0) {
            // goto LABEL_502;
        }
        v710 = v709 + 1;
        if (((int)(NativeSupport.raw(25092, v703))) != 0) {
            // goto LABEL_447;
        }
        if (Object.class == 0) {
            // goto LABEL_466;
        }
        if (lookup == 0) {
            // goto LABEL_466;
        }
        v443 = Object.lookup();
        // goto LABEL_466;
        v445 = env;
        if (Class.class == 0) {
            // goto LABEL_467;
        }
        v446 = NativeSupport.raw(a1, 3, Class.class, 0);
        v445 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_467;
        }
        NativeSupport.raw(a1, v446, 0, MethodHandles.Lookup.class);
        v445 = env;
        if (String.class == 0) {
            // goto LABEL_467;
        }
        NativeSupport.raw(a1, v446, 1, String.class);
        v445 = env;
        if (MethodType.class == 0) {
            // goto LABEL_467;
        }
        NativeSupport.raw(a1, v446, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_466;
        }
        v452 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_466;
        }
        // goto LABEL_466;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_466;
        }
        v454 = env;
        if (self.findStatic == 0) {
            v510 = NativeSupport.raw(a1);
            // label LABEL_484:
            v71 = env;
            if ((NativeSupport.raw(a1, v510, Pl.class)) == 0) {
                if ((v510 instanceof Pl) == 0) {
                    // goto LABEL_675;
                }
                // goto LABEL_288;
            }
            // goto LABEL_212;
            // label LABEL_488:
            NativeSupport.raw(a1);
            // label LABEL_675:
            Throw(v510);
            return false;
        }
        NativeSupport.raw(a1, "a");
        v713 = v443.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_466;
        }
        if (Boolean.class == 0) {
            // goto LABEL_466;
        }
        v460 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_468;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v445 = env;
        if (Class.class == 0) {
            // goto LABEL_467;
        }
        v462 = NativeSupport.raw(a1, 6, Class.class, 0);
        v445 = env;
        if (Object.class == 0) {
            // goto LABEL_467;
        }
        NativeSupport.raw(a1, v462, 0, Object.class);
        if (Integer.class == 0) {
            // label LABEL_466:
            v510 = NativeSupport.exceptionOccurred();
            // goto LABEL_484;
        }
        v460 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_468:
            v510 = NativeSupport.raw(a1);
            // goto LABEL_484;
        }
        v468 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v462[1] = v468;
        v462[2] = Integer.TYPE;
        v462[3] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_466;
        }
        v460 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_468;
        }
        v476 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v462[4] = v476;
        v462[5] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_466;
        }
        v479 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_466;
        }
        v445 = env;
        if (Object.class == 0) {
            // goto LABEL_467;
        }
        v481 = NativeSupport.raw(a1, 3, Object.class, 0, v462, v452);
        v481[0] = v443;
        v481[1] = "a";
        v481[2] = v479;
        if (InternalUtil.class == 0) {
            // goto LABEL_466;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_466;
        }
        v703 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_466;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_466;
        }
        v703 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_466;
        }
        v487 = NewGlobalRef(v703);
        v703 = sub_46EF4360ED20(a1, 25092, v487);
        // label LABEL_447:
        v445 = env;
        if (Object.class == 0) {
            // label LABEL_467:
            v510 = NativeSupport.raw(a1);
            // goto LABEL_484;
        }
        v489 = NativeSupport.raw(a1, 6, Object.class, 0);
        v489[0] = v69;
        if (Integer.class == 0) {
            // goto LABEL_466;
        }
        if (Integer.class == 0) {
            // goto LABEL_466;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_466;
        }
        v495 = Integer.valueOf();
        v489[1] = v495;
        if (NativeSupport.hasException()) {
            // goto LABEL_466;
        }
        v496 = Integer.valueOf();
        v489[2] = v496;
        if (NativeSupport.hasException()) {
            // goto LABEL_466;
        }
        v497 = Integer.valueOf();
        v489[3] = v497;
        if (NativeSupport.hasException()) {
            // goto LABEL_466;
        }
        if (Long.class == 0) {
            // goto LABEL_466;
        }
        if (Long.class == 0) {
            // goto LABEL_466;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_466;
        }
        v503 = Long.valueOf();
        v489[4] = v503;
        if (NativeSupport.hasException()) {
            // goto LABEL_466;
        }
        v504 = Long.valueOf();
        v489[5] = v504;
        if (NativeSupport.hasException()) {
            // goto LABEL_466;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_466;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_466;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_466;
        }
        v508 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_466;
        }
        if (Boolean.class == 0) {
            // goto LABEL_466;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_466;
        }
        v704 = (int)(v508.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_466;
        }
        if (((int)v704) != 0) {
            return false;
        }
        if (self == 0) {
            v522 = env;
            if (NullPointerException.class == 0) {
                v524 = NativeSupport.raw(a1);
                // label LABEL_498:
                v110 = env;
                if ((NativeSupport.raw(a1, v524, Pl.class)) == 0) {
                    // goto LABEL_675;
                }
                // goto LABEL_335;
                // goto LABEL_674;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
        }
        // label LABEL_496:
        v524 = NativeSupport.exceptionOccurred();
        // goto LABEL_498;
        // label LABEL_502:
        if (mL.class == 0) {
            // goto LABEL_511;
        }
        if (self.o == 0) {
            // goto LABEL_511;
        }
        if (self == 0) {
            v529 = env;
            if (NullPointerException.class == 0) {
                v530 = NativeSupport.raw(a1);
                // goto LABEL_582;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_511:
            v530 = NativeSupport.exceptionOccurred();
            // label LABEL_582:
            v113 = env;
            if (Pl.class == 0) {
                // goto LABEL_624;
            }
            if ((NativeSupport.raw(a1, v530, Pl.class)) == 0) {
                // goto LABEL_625;
            }
            // label LABEL_584:
            if (((int)(NativeSupport.raw(25096, v703))) != 0) {
                // goto LABEL_337;
            }
            v603 = Object.lookup();
            return false;
            v605 = new Class[3];
            v605[0] = MethodHandles.Lookup.class;
            v605[1] = String.class;
            v605[2] = MethodType.class;
            v612 = MethodType.methodType();
            return false;
            v603.findStatic();
            return false;
            v617 = new Class[3];
            v617[0] = Object.class;
            v617[1] = Long.TYPE;
            v617[2] = Long.TYPE;
            v626 = MethodType.methodType();
            v628 = new Object[3];
            v628[0] = v603;
            v628[1] = "\u00ce";
            v628[2] = v626;
            v703 = InternalUtil.invokeMethodHandle();
            v703 = InternalUtil.spreadOf();
            v424 = NewGlobalRef(v703);
            // goto LABEL_613;
        }
        v704 = v530.o(0xED7DF2F855255954, v30, v15);
        if (NativeSupport.hasException()) {
            v69 = NativeSupport.exceptionOccurred();
            v110 = env;
            if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
                // goto LABEL_675;
            }
            // goto LABEL_584;
            // label LABEL_674:
            NativeSupport.raw(a1);
            // goto LABEL_675;
        }
        if (((int)v704) != 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(25097, v703))) != 0) {
            // goto LABEL_541;
        }
        if (Object.class == 0) {
            // goto LABEL_630;
        }
        if (lookup == 0) {
            // goto LABEL_630;
        }
        v532 = Object.lookup();
        // goto LABEL_630;
        v534 = env;
        if (Class.class == 0) {
            // goto LABEL_627;
        }
        v535 = NativeSupport.raw(a1, 3, Class.class, 0);
        v534 = env;
        // label LABEL_627:
        v634 = NativeSupport.raw(a1);
        // goto LABEL_632;
        NativeSupport.raw(a1, v535, 2, v538);
        if (methodType == 0) {
            // goto LABEL_630;
        }
        v542 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        // goto LABEL_630;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_630;
        }
        v544 = env;
        v697 = NativeSupport.raw(a1, "a");
        v532.findStatic();
        // goto LABEL_630;
        v534 = env;
        if (Class.class == 0) {
            // goto LABEL_627;
        }
        v547 = NativeSupport.raw(a1, 2, Class.class, 0, v697, v542, MethodHandles.Lookup.class, v703);
        if (Long.class == 0) {
            // goto LABEL_630;
        }
        v551 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_631;
        }
        v553 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v547[0] = v553;
        v547[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_630;
        }
        v556 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        v534 = env;
        if (Object.class == 0) {
            // goto LABEL_627;
        }
        v558 = NativeSupport.raw(a1, 3, Object.class, 0, v547);
        v558[0] = v532;
        v558[1] = "\u00c7";
        v558[2] = v556;
        if (InternalUtil.class == 0) {
            // goto LABEL_630;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_630;
        }
        v703 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_630;
        }
        v703 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        v564 = NewGlobalRef(v703);
        v703 = sub_46EF4360ED20(a1, 25097, v564);
        // label LABEL_541:
        v566 = env;
        v567 = NativeSupport.raw(a1, 2, Object.class, 0);
        v573 = Long.valueOf();
        v567[0] = v573;
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        v574 = Long.valueOf();
        v567[1] = v574;
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        v578 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        v706 = 4;
        if (v578 != 0) {
            v578[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            v566 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            v588 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+5);
            if (v15 != 0) {
                v15[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                v589 = v709 + 1;
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                v590 = Integer.valueOf(v589);
                if ((v709 + 1) == 0) {
                    // goto LABEL_628;
                }
                v709 + 1[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                if (Long.class == 0) {
                    // goto LABEL_630;
                }
                if (Long.class == 0) {
                    // goto LABEL_630;
                }
                v534 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                v594 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                v709 + 1[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                if (Integer.class == 0) {
                    // goto LABEL_630;
                }
                if (Integer.class == 0) {
                    // goto LABEL_630;
                }
                v534 = env;
                v599 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+2);
                if (v18 != 0) {
                    v18[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_630;
                    }
                    if (o_.class == 0) {
                        // goto LABEL_630;
                    }
                    if (self.a == 0) {
                        // goto LABEL_630;
                    }
                    v704 = self.a(v18);
                    return false;
                    // goto LABEL_630;
                }
                // label LABEL_628:
                v551 = env;
                // goto LABEL_629;
                // label LABEL_631:
                v634 = NativeSupport.raw(a1);
                // goto LABEL_632;
                // label LABEL_630:
                v634 = NativeSupport.exceptionOccurred();
                // goto LABEL_632;
                // goto LABEL_627;
            }
            v551 = env;
            // label LABEL_629:
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_630;
            // goto LABEL_620;
            // goto LABEL_618;
        } else {
            v551 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_620:
                v636 = NativeSupport.raw(a1);
                // goto LABEL_621;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v636 = NativeSupport.exceptionOccurred();
        // label LABEL_621:
        v113 = env;
        if (Pl.class == 0) {
            // goto LABEL_624;
        }
        if ((NativeSupport.raw(a1, v636, Pl.class)) == 0) {
            // goto LABEL_625;
        }
        // goto LABEL_634;
        // label LABEL_618:
        v636 = NativeSupport.raw(a1);
        // goto LABEL_621;
        v634 = NativeSupport.raw(a1);
        // label LABEL_632:
        v110 = env;
        if (Pl.class == 0) {
            // goto LABEL_674;
        }
        if ((NativeSupport.raw(a1, v634, Pl.class)) == 0) {
            // goto LABEL_675;
        }
        // label LABEL_634:
        if (((int)(NativeSupport.raw(25098, v703))) == 0) {
            v641 = Object.lookup();
            return false;
            v643 = new Class[3];
            v643[0] = MethodHandles.Lookup.class;
            v643[1] = String.class;
            v643[2] = MethodType.class;
            v650 = MethodType.methodType();
            return false;
            v641.findStatic();
            return false;
            v655 = new Class[3];
            v655[0] = Object.class;
            v655[1] = Long.TYPE;
            v655[2] = Long.TYPE;
            v664 = MethodType.methodType();
            v666 = new Object[3];
            v666[0] = v641;
            v666[1] = "\u00ce";
            v666[2] = v664;
            v703 = InternalUtil.invokeMethodHandle();
            v703 = InternalUtil.spreadOf();
            v672 = NewGlobalRef(v703);
            v703 = sub_46EF4360ED20(a1, 25098, v672);
        }
        v674 = new Object[3];
        v674[0] = v634;
        v679 = Long.valueOf();
        v674[1] = v679;
        v680 = Long.valueOf();
        v674[2] = v680;
        v684 = InternalUtil.invokeSpread();
        if (v684 == 0) {
            // label LABEL_349:
            return false;
        }
        // label LABEL_673:
        v516 = env;
        // goto LABEL_626;
    }

    public boolean R(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private boolean v(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private boolean E(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean F(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3e6bd6b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean V(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x203, ExceptionClear x31, ExceptionOccurred x105, GetArrayLength x4, GetObjectArrayElement x4, GetStaticLongField x1, GetStaticObjectField x60, IsInstanceOf x35, NewGlobalRef x18, NewObjectArray x72, NewStringUTF x36, SetObjectArrayElement x250, Throw x11, ThrowNew x11
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    private static boolean e(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public double D(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    public double F(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    private boolean n(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3e6c97e0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean a(Object[] arg0) {
            byte v11;
            byte v21;
            long v29;
            long v32;
            long v37;
            long v39;
            long v40;
            long v45;
            long v46;
            long v50;
            long v55;
            long v57;
            long v60;
            long v65;
            long v71;
            long v74;
            long v92;
            long v94;
            long v100;
            long v104;
            long v105;
            int v109;

        if (arg0 == 0) {
            // goto LABEL_51;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_52;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_55;
        }
        if (arg0[1] == 0) {
            // goto LABEL_51;
        }
        arg0[1].longValue();
        if (self == 0) {
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v21 = arg0[0] instanceof Integer;
        if (v21 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            // label LABEL_52:
            return false;
        }
        if (arg0[0] == 0) {
            // goto LABEL_51;
        }
        arg0[0].intValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_60;
        }
        if (arg0[2] == 0) {
            // goto LABEL_51;
        }
        v109 = arg0[2].intValue();
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof Integer) == 0) {
            // goto LABEL_60;
        }
        if (arg0[3] == 0) {
            // label LABEL_51:
            // goto LABEL_52;
        }
        arg0[3].intValue();
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        v29 = env;
        if ((NativeSupport.raw(a1, arg0[4], dT.class)) == 0) {
            // label LABEL_60:
            // goto LABEL_56;
        }
        if (((int)(NativeSupport.raw(25112, v105))) == 0) {
            v55 = Object.lookup();
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v104 = v55.findStatic();
            v71 = new Class[7];
            v74 = env;
            NativeSupport.raw(a1, v71, 0, Object.class);
            v71[1] = Integer.TYPE;
            v71[2] = Integer.TYPE;
            v71[3] = Integer.TYPE;
            v71[4] = Object.class;
            v71[5] = Long.TYPE;
            v71[6] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v55;
            v94[1] = "a";
            v94[2] = v92;
            v105 = InternalUtil.invokeMethodHandle();
            v105 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(a1, 25112, v100);
        }
        v32 = new Object[7];
        v32[0] = self.P;
        v37 = Integer.valueOf();
        v32[1] = v37;
        v39 = Integer.valueOf();
        v32[2] = v39;
        v40 = Integer.valueOf();
        v32[3] = v40;
        v32[4] = arg0[4];
        v45 = Long.valueOf();
        v32[5] = v45;
        v46 = Long.valueOf();
        v32[6] = v46;
        v50 = InternalUtil.invokeSpread();
        v50.booleanValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e6ca920  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3e6ca930  ((JJ)I)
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
        if (o_.class == 0) {
            // goto LABEL_138;
        }
        if (o_.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (o_.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= o_.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (o_.c[0] != 0) {
            // goto LABEL_7;
        }
        if (o_.class == 0) {
            // goto LABEL_138;
        }
        if (o_.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (o_.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= o_.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((o_.b[0] != 0) && ((o_.b[0] instanceof String) != 0)) {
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
                    v62 = ((-57) + ((v5 >> 35) & 0x7F)) + ((((-57) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = o_.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (o_.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = o_.b[0].toCharArray();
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
                        if (o_.class == 0) {
                            break;
                        }
                        if (o_.c == 0) {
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
                        if (o_.c == 0) {
                            // goto LABEL_135;
                        }
                        o_.c[(int)v6] = v50;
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

    // native EA: 0x46ef3e6cb7f0  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x182, GetStaticObjectField x11, NewGlobalRef x83, NewString x83, SetObjectArrayElement x88, ThrowNew x6
        return;
    }

    // native EA: 0x46ef3e6d5720  ((JJ)Ljava/lang/Class;)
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

        v53 = o_.a(arg0);
        v54 = v53;
        if (o_.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= o_.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((o_.b[0] == 0) || (v15 = o_.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((o_.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (o_.class == 0) {
            // goto LABEL_41;
        }
        if (o_.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (o_.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, o_.class, o_.c);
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
        if (o_.class == 0) {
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
        if (o_.class == 0) {
            // goto LABEL_41;
        }
        if (o_.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, o_.class, o_.b);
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

    // native EA: 0x46ef3e6d5f00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3e6d6380  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (o_.class == 0) {
            // goto LABEL_4;
        }
        if (o_.a == 0) {
            // goto LABEL_4;
        }
        v30 = o_.a(arg0);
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
                if (o_.class == 0) {
                    // goto LABEL_4;
                }
                if (o_.b == 0) {
                    // goto LABEL_4;
                }
                v30 = o_.b(v30);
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

    // native EA: 0x46ef3e6d6760  ((JJ)Ljava/lang/reflect/Field;)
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

        if (o_.class == 0) {
            // goto LABEL_4;
        }
        if (o_.a == 0) {
            // goto LABEL_4;
        }
        v150 = o_.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (o_.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (o_.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= o_.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (o_.b[0] != 0) {
            v16 = o_.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (o_.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (o_.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < o_.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (o_.c[0] != 0) {
                        v150 = o_.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (o_.c[0] != 0) {
                            v150 = o_.c[0].substring(v151);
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
                            if (o_.class == 0) {
                                // goto LABEL_4;
                            }
                            if (o_.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = o_.b(v150);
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
                            if (o_.c[0] != 0) {
                                v150 = o_.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (o_.c[0] != 0) {
                                    v150 = o_.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (o_.c[0] != 0) {
                                        v150 = o_.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = o_.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (o_.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = o_.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (o_.b == 0) {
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
                                                if (o_.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                o_.b[(int)v151] = v124;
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
                                                        if (o_.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (o_.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = o_.b(v150);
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
                                            if (o_.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = o_.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(25141, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 25141, v94);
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
                                                if (((int)(NativeSupport.raw(25144, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 25144, v148);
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
                                            if (o_.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = o_.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = o_.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (o_.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (o_.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = o_.b(&0x5D2B3C1B62C06);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = o_.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (o_.class == 0) {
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
        v108 = o_.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (o_.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = o_.b[0].getKey();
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

    // native EA: 0x46ef3e6d8770  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3e6d8ef0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (o_.class == 0) {
            // goto LABEL_4;
        }
        if (o_.a == 0) {
            // goto LABEL_4;
        }
        v37 = o_.a(arg0);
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
                if (o_.class == 0) {
                    // goto LABEL_4;
                }
                if (o_.b == 0) {
                    // goto LABEL_4;
                }
                v37 = o_.b(v37);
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

    // native EA: 0x46ef3e6d9350  ((JJ)Ljava/lang/reflect/Method;)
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

        if (o_.class == 0) {
            // goto LABEL_4;
        }
        if (o_.a == 0) {
            // goto LABEL_4;
        }
        v315 = o_.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (o_.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (o_.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= o_.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((o_.b[0] == 0) || (v16 = o_.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = o_.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (o_.b[0] != 0) {
                v315 = o_.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (o_.class == 0) {
            // goto LABEL_4;
        }
        if (o_.b == 0) {
            // goto LABEL_4;
        }
        v315 = o_.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (o_.class == 0) {
                    // goto LABEL_4;
                }
                if (o_.b == 0) {
                    // goto LABEL_4;
                }
                v315 = o_.b(v315);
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
        if (o_.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (o_.a == 0) {
                // goto LABEL_4;
            }
            v315 = o_.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(25151, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 25151, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = o_.b(&0x5D2B3C1B62C06);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (o_.class == 0) {
                                // goto LABEL_4;
                            }
                            if (o_.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = o_.b(v315);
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
                        if (o_.b == 0) {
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
                        if (o_.b == 0) {
                            // goto LABEL_289;
                        }
                        o_.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(25153, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 25153, v172);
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
                        if (((int)(NativeSupport.raw(25156, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 25156, v197);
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
                        if (o_.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = o_.b[0].getName();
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
                        if (o_.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = o_.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(25158, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 25158, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (o_.class == 0) {
                            // goto LABEL_4;
                        }
                        if (o_.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = o_.b(&0x5D2B3C1B62C06);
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
            if (o_.class == 0) {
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

    // native EA: 0x46ef3e6dc870  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 198) {
            if ((((int)v138) != 65) && (((int)v138) != 75)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 217) || (((int)v138) == 199)) {
            // label LABEL_11:
            if (o_.class == 0) {
                // goto LABEL_22;
            }
            if (o_.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (o_.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, o_.class, o_.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (o_.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, o_.class, o_.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (o_.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, o_.class, o_.a, arg4);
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
                        case 75:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 199:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 217:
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
        if (o_.class == 0) {
            // goto LABEL_22;
        }
        if (o_.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, o_.class, o_.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (o_.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, o_.class, o_.b);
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
        if (o_.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, o_.class, o_.a, arg4);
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
                                if (v138 == 206) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 97) {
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
        if (((int)(NativeSupport.raw(25172, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 25172, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(25174, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 25174, v110);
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
        if (((int)(NativeSupport.raw(25175, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 25175, v113);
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

    // native EA: 0x46ef3e6de690  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = o_.a(arg0);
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

    // native EA: 0x46ef3e6ded10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (o_.class == 0) {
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
        if (o_.class == 0) {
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
        if (((int)(NativeSupport.raw(25183, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 25183, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(25184, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 25184, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(25186, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 25186, v79);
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
            super.<init>(v86, o_.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e6dfec0  (()V)
    // lift confidence: medium
    private static void _364f29a16fa48b4bd2f759eb1869f607() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v39;
            long v41;
            long v48;
            long v53;
            long v61;
            long v63;
            long v69;
            long v72;
            long v73;

        v73 = Object.lookup();
        if (v73 != 0) {
            v73 = v73.lookupClass();
            v73 = odd.zj(v73);
            o_.a = v73;
            v13 = o_.a ^ 0x37F31E5A4A7D;
            v73 = (int)(((o_.a ^ 0x37F31E5A4A7D) >> 32) >>> 32);
            v73 = 83;
            v73 = new Object[(int)v73];
            if (v73 != 0) {
                o_.b = v73;
                v73 = 83;
                v73 = new String[(int)v73];
                if (v73 != 0) {
                    o_.c = v73;
                    o_.a();
                    if (((int)(NativeSupport.raw(25221, v72))) == 0) {
                        v39 = Object.lookup();
                        return;
                        v41 = new Class[3];
                        v41[0] = MethodHandles.Lookup.class;
                        v41[1] = String.class;
                        v41[2] = MethodType.class;
                        v48 = MethodType.methodType();
                        v39.findStatic();
                        return;
                        v53 = new Class[2];
                        v53[0] = Long.TYPE;
                        v53[1] = Long.TYPE;
                        v61 = MethodType.methodType();
                        v63 = new Object[3];
                        v63[0] = v39;
                        v63[1] = "\u00ce";
                        v63[2] = v61;
                        v72 = InternalUtil.invokeMethodHandle();
                        v72 = InternalUtil.spreadOf();
                        v69 = NewGlobalRef(v72);
                        v72 = sub_46EF4360ED20(env, 25221, v69);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    o_.l = v33;
                }
            }
        }
    }

}
