package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/H6
public class H6 {

    private static int p; // I
    private Predicate l; // Ljava/util/function/Predicate;
    private Hq Y; // La/Hq;
    private QC c; // La/QC;
    private Jo G; // La/Jo;
    private CFX D; // La/CFX;
    private cl a; // La/cl;
    private int L; // I
    private static long b; // J
    private static long[] d; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public H6(Predicate arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef397fae40  ((La/rF;)V)
    // lift confidence: medium
    public void O(rF arg0) {
            long v12;
            long v17;
            long v18;
            long v27;
            long v33;
            long v40;
            long v43;
            long v52;
            long v54;
            long v60;
            long v64;
            long v65;

        self.g();
        if (((int)(NativeSupport.raw(81411, v64))) == 0) {
            v65 = Object.lookup();
            return;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v33 = MethodType.methodType();
            v65.findStatic();
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, Object.class);
            v40[1] = Long.TYPE;
            v40[2] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v65;
            v54[1] = "\u00da";
            v54[2] = v52;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 81411, v60);
        }
        v12 = new Object[3];
        v12[0] = self;
        v17 = Long.valueOf();
        v12[1] = v17;
        v18 = Long.valueOf();
        v12[2] = v18;
        InternalUtil.invokeSpread();
        arg0.S(self.D);
        return;
        // goto LABEL_25;
    }

    // native EA: 0x46ef397fba00  ((La/rF;)V)
    // lift confidence: medium
    public void k(rF arg0) {
            long v9;
            long v13;
            long v18;
            long v19;
            long v27;
            long v29;
            long v36;
            long v44;
            long v53;
            long v55;
            long v61;
            long v64;

        v9 = H6.b ^ 0x355974E7171A;
        if (arg0 == 0) {
            // label LABEL_29:
            return;
        }
        arg0.t(self.D);
        if (((int)(NativeSupport.raw(81412, v64))) == 0) {
            v27 = Object.lookup();
            return;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            return;
            v27.findStatic();
            v44 = new Class[3];
            v44[0] = Object.class;
            v44[1] = Long.TYPE;
            v44[2] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v27;
            v55[1] = "\u00da";
            v55[2] = v53;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(env, 81412, v61);
        }
        v13 = new Object[3];
        v13[0] = self;
        v18 = Long.valueOf();
        v13[1] = v18;
        v19 = Long.valueOf();
        v13[2] = v19;
        InternalUtil.invokeSpread();
        self.g();
        return;
        // goto LABEL_29;
    }

    // native EA: 0x46ef397fc5a0  (()La/QC;)
    // lift confidence: high
    public QC l() {
            return self.c;
    }

    // native EA: 0x46ef397fc6a0  (()V)
    // lift confidence: medium
    public void g() {
            long v20;
            long v24;
            long v28;
            long v32;
            int v34;
            long v42;
            long v44;
            long v51;
            long v60;
            long v67;
            long v69;
            long v75;
            Object[] v79 = new Object[10];

        if (self.c == 0) {
            // goto LABEL_57;
        }
        self.c.S();
        if (self == 0) {
        }
        if (self.Y == 0) {
            // goto LABEL_57;
        }
        self.Y.j();
        if (self == 0) {
        }
        if (self.G == 0) {
            // goto LABEL_57;
        }
        self.G.X();
        if (self == 0) {
        }
        if (self.a != 0) {
            self.a.l();
            if (((int)(NativeSupport.raw(81413, stack))) == 0) {
                v42 = Object.lookup();
                return;
                v44 = new Class[3];
                v44[0] = MethodHandles.Lookup.class;
                v44[1] = String.class;
                v44[2] = MethodType.class;
                v51 = MethodType.methodType();
                return;
                v42.findStatic();
                v60 = new Class[2];
                v60[0] = Integer.TYPE;
                v60[1] = Long.TYPE;
                v67 = MethodType.methodType();
                v69 = new Object[3];
                v69[0] = v42;
                v69[1] = "l";
                v69[2] = v67;
                v75 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v20 = new Object[2];
            v24 = Integer.valueOf();
            v20[0] = v24;
            v28 = Long.valueOf();
            v20[1] = v28;
            v32 = InternalUtil.invokeSpread();
            v34 = v32.intValue();
            self.L = v34;
        } else {
            // label LABEL_57:
        }
    }

    // native EA: 0x46ef397fd750  ((La/Yo;)V)
    // lift confidence: medium
    public void R(Yo arg0) {
            long v13;
            long v19;
            long v20;
            long v24;
            long v28;
            long v30;
            long v36;
            long v42;
            long v45;
            long v53;
            long v55;
            long v61;
            long v67;

        if (((int)(NativeSupport.raw(81414, v67))) == 0) {
            v28 = Object.lookup();
            return;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v36 = MethodType.methodType();
            v28.findStatic();
            return;
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, Object.class);
            v42[1] = Long.TYPE;
            v42[2] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v28;
            v55[1] = "\u00aa";
            v55[2] = v53;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(a1, 81414, v61);
        }
        v13 = new Object[3];
        v13[0] = arg0;
        v19 = Long.valueOf();
        v13[1] = v19;
        v20 = Long.valueOf();
        v13[2] = v20;
        v24 = InternalUtil.invokeSpread();
        if (self.Y != 0) {
            self.Y.N(v24);
        }
    }

    // native EA: 0x46ef397fe230  ((La/YD;)V)
    // lift confidence: medium
    public void o(YD arg0) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v32;
            long v33;
            long v37;
            long v40;
            long v46;
            long v47;
            long v51;
            long v53;
            long v58;
            long v59;
            long v63;
            long v66;
            long v71;
            long v72;
            long v76;
            long v81;
            long v83;
            long v90;
            long v94;
            long v97;
            long v106;
            long v108;
            long v114;
            long v117;
            long v129;
            long v132;
            long v138;
            long v142;
            long v144;
            long v148;
            long v151;
            long v157;
            long v161;
            long v164;
            long v173;
            long v175;
            long v179;
            long v182;
            long v185;
            long v190;
            long v196;
            long v199;
            long v208;
            long v210;
            long v214;
            long v217;
            long v223;
            long v234;
            long v239;
            long v241;
            long v245;
            long v259;
            long v260;
            long v261;
            long v262;
            long v266;
            long v267;
            long v268;

        v12 = H6.b ^ 0x7174E95D59ED;
        if (((int)(NativeSupport.raw(81415, v259))) == 0) {
            v81 = Object.lookup();
            return;
            v83 = new Class[3];
            v83[0] = MethodHandles.Lookup.class;
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v90 = MethodType.methodType();
            return;
            v81.findStatic();
            return;
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, Object.class);
            v94[1] = Long.TYPE;
            v94[2] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v81;
            v108[1] = "\u00aa";
            v108[2] = v106;
            v259 = InternalUtil.invokeMethodHandle();
            v259 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 81415, v114);
        }
        v14 = new Object[3];
        v14[0] = arg0;
        v19 = Long.valueOf();
        v14[1] = v19;
        v20 = Long.valueOf();
        v14[2] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(81416, v259))) == 0) {
            v260 = Object.lookup();
            v117 = new Class[3];
            v117[0] = MethodHandles.Lookup.class;
            v117[1] = String.class;
            v117[2] = MethodType.class;
            v261 = MethodType.methodType();
            return;
            v260 = v260.findStatic();
            v129 = new Class[3];
            v132 = env;
            NativeSupport.raw(a1, v129, 0, Object.class);
            v138 = GetStaticObjectField(Long.class);
            v129[1] = v138;
            v129[2] = Long.TYPE;
            v142 = MethodType.methodType();
            v144 = new Object[3];
            v144[0] = v260;
            v144[1] = "\u00aa";
            v144[2] = v142;
            v259 = InternalUtil.invokeMethodHandle();
            v259 = InternalUtil.spreadOf();
            v148 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 81416, v148);
        }
        v26 = new Object[3];
        v26[0] = v24;
        v32 = Long.valueOf();
        v26[1] = v32;
        v33 = Long.valueOf();
        v26[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v266 = v37.intValue();
        if (((int)(NativeSupport.raw(81417, v259))) == 0) {
            v260 = Object.lookup();
            return;
            v151 = new Class[3];
            v151[0] = MethodHandles.Lookup.class;
            v151[1] = String.class;
            v151[2] = MethodType.class;
            v157 = MethodType.methodType();
            return;
            v260 = v260.findStatic();
            return;
            v161 = new Class[3];
            v164 = env;
            NativeSupport.raw(a1, v161, 0, Object.class);
            v161[1] = Long.TYPE;
            v161[2] = Long.TYPE;
            v173 = MethodType.methodType();
            v175 = new Object[3];
            v175[0] = v260;
            v175[1] = "\u00aa";
            v175[2] = v173;
            v259 = InternalUtil.invokeMethodHandle();
            v259 = InternalUtil.spreadOf();
            v179 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 81417, v179);
        }
        v40 = new Object[3];
        v40[0] = arg0;
        v46 = Long.valueOf();
        v40[1] = v46;
        v47 = Long.valueOf();
        v40[2] = v47;
        v51 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(81418, v259))) == 0) {
            v260 = Object.lookup();
            return;
            v182 = new Class[3];
            v185 = env;
            NativeSupport.raw(a1, v182, 0, MethodHandles.Lookup.class);
            v182[1] = String.class;
            v182[2] = MethodType.class;
            v190 = MethodType.methodType();
            return;
            v262 = v260.findStatic();
            v196 = new Class[3];
            v199 = env;
            NativeSupport.raw(a1, v196, 0, Object.class);
            v196[1] = Long.TYPE;
            v196[2] = Long.TYPE;
            v208 = MethodType.methodType();
            v210 = new Object[3];
            v210[0] = v260;
            v210[1] = "\u00aa";
            v210[2] = v208;
            v259 = InternalUtil.invokeMethodHandle();
            v259 = InternalUtil.spreadOf();
            v214 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 81418, v214);
        }
        v53 = new Object[3];
        v53[0] = v51;
        v58 = Long.valueOf();
        v53[1] = v58;
        v59 = Long.valueOf();
        v53[2] = v59;
        v63 = InternalUtil.invokeSpread();
        v267 = v63.intValue();
        if (((int)(NativeSupport.raw(81419, v259))) == 0) {
            v260 = Object.lookup();
            return;
            v217 = new Class[3];
            v217[0] = MethodHandles.Lookup.class;
            v217[1] = String.class;
            v217[2] = MethodType.class;
            v223 = MethodType.methodType();
            v260 = v260.findStatic();
            v234 = new Class[2];
            v234[0] = Long.TYPE;
            v234[1] = Long.TYPE;
            v239 = MethodType.methodType();
            v241 = new Object[3];
            v241[0] = v260;
            v241[1] = "\u00da";
            v241[2] = v239;
            v259 = InternalUtil.invokeMethodHandle();
            v259 = InternalUtil.spreadOf();
            v245 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 81419, v245);
        }
        v66 = new Object[2];
        v71 = Long.valueOf();
        v66[0] = v71;
        v72 = Long.valueOf();
        v66[1] = v72;
        v76 = InternalUtil.invokeSpread();
        v268 = v76.longValue();
        if (self.a != 0) {
            self.a.s(v266);
        }
    }

    // native EA: 0x46ef39801080  ((La/Yt;)V)
    // lift confidence: low
    public void X(Yt arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x183, ExceptionClear x21, ExceptionOccurred x43, GetStaticLongField x1, GetStaticObjectField x39, IsInstanceOf x16, NewGlobalRef x18, NewObjectArray x72, NewStringUTF x36, SetObjectArrayElement x210, Throw x5, ThrowNew x4
        return;
    }

    // native EA: 0x46ef3980b6c0  ((La/Y5;)V)
    // lift confidence: low
    public void W(Y5 arg0) {
        // assembly fallback; JNI calls observed: CallVoidMethodA x2, ExceptionCheck x170, ExceptionClear x314, ExceptionOccurred x316, GetIntField x1, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x562, NewGlobalRef x15, NewObjectArray x66, NewStringUTF x32, SetIntField x2, SetObjectArrayElement x187, Throw x5, ThrowNew x10
        return;
    }

    // native EA: 0x46ef3981db70  ((La/Yr;)V)
    // lift confidence: high
    public void W(Yr arg0) {
        if (self != 0) {
            self.g();
        }
    }

    // native EA: 0x46ef3981dc40  ((La/Ya;)V)
    // lift confidence: high
    public void o(Ya arg0) {
        if (self != 0) {
            self.g();
        }
    }

    // native EA: 0x46ef3981dd10  ((La/M1;J)V)
    // lift confidence: low
    private void K(M1 arg0, long arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v43;
            long v48;
            long v50;
            long v51;
            long v56;
            long v58;
            long v61;
            long v67;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v90;
            long v91;
            long v93;
            long v95;
            long v97;
            long v98;
            long v104;
            long v108;
            long v111;
            long v116;
            long v119;
            long v122;
            long v124;
            long v130;
            long v131;
            long v134;
            long v136;
            long v137;
            long v143;
            long v144;
            long v148;
            long v150;
            long v151;
            long v153;
            long v160;
            long v162;
            long v168;
            long v169;
            long v174;
            long v176;
            long v179;
            long v180;
            long v182;
            long v184;
            long v190;
            long v191;
            long v195;
            long v197;
            long v203;
            long v204;
            long v208;
            long v211;
            long v215;
            long v216;
            long v222;
            long v226;
            long v230;
            long v234;
            long v236;
            long v239;
            long v241;
            long v242;
            long v247;
            long v249;
            long v255;
            long v256;
            long v260;
            long v263;
            long v269;
            long v276;
            long v282;
            long v285;
            long v287;
            long v293;
            long v295;
            long v301;
            long v302;
            long v306;
            long v309;
            long v315;
            long v322;
            long v328;
            long v331;
            long v333;
            long v339;
            long v341;
            long v347;
            long v348;
            long v352;
            long v356;
            long v361;
            long v362;
            long v366;
            long v368;
            long v370;
            long v377;
            long v382;
            long v391;
            long v393;
            long v399;
            long v402;
            long v408;
            long v412;
            long v413;
            long v417;
            long v418;
            long v424;
            long v428;
            long v431;
            long v435;
            long v438;
            long v441;
            long v443;
            long v444;
            long v449;
            long v451;
            long v453;
            long v460;
            long v468;
            long v480;
            long v482;
            long v488;
            long v490;
            long v492;
            long v495;
            long v498;
            long v507;
            long v513;
            long v516;
            long v518;
            long v524;
            long v525;
            long v526;
            long v531;
            long v533;
            long v540;
            long v545;
            long v554;
            long v556;
            long v562;
            long v564;
            long v569;
            long v570;
            long v574;
            long v576;
            long v578;
            long v581;
            long v584;
            long v587;
            long v590;
            long v595;
            long v596;
            long v601;
            long v602;
            long v605;

        v11 = H6.b ^ 0x46E7B8CDC016;
        if (((int)(NativeSupport.raw(81452, v595))) == 0) {
            v56 = Object.lookup();
            return;
            v58 = new Class[3];
            v61 = env;
            NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v67 = MethodType.methodType();
            v601 = v56.findStatic();
            return;
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v56;
            v81[1] = "\u00da";
            v81[2] = v79;
            v595 = InternalUtil.invokeMethodHandle();
            v595 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v595);
            v595 = sub_46EF4360ED20(a1, 81452, v87);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (self == 0) {
            v89 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_119;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
        }
        if (H6.class == 0) {
            // goto LABEL_118;
        }
        if (self.l == 0) {
            // goto LABEL_118;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (((int)(NativeSupport.raw(81453, v595))) != 0) {
            // goto LABEL_20;
        }
        if (Object.class == 0) {
            // goto LABEL_81;
        }
        if (lookup == 0) {
            // goto LABEL_81;
        }
        v95 = Object.lookup();
        // goto LABEL_81;
        v97 = env;
        if (Class.class == 0) {
            // goto LABEL_114;
        }
        v98 = NativeSupport.raw(a1, 3, Class.class, 0);
        v97 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
        v97 = env;
        if (String.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v98, 1, String.class);
        v97 = env;
        if (MethodType.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v98, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_81;
        }
        v104 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (H6.class == 0) {
            // goto LABEL_81;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_81;
        }
        v108 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        v576 = NativeSupport.raw(a1, aBxes);
        v602 = v95.findStatic();
        // goto LABEL_81;
        v97 = env;
        if (Class.class == 0) {
            // goto LABEL_114;
        }
        v111 = NativeSupport.raw(a1, 3, Class.class, 0, v576, v104, MethodHandles.Lookup.class, v595);
        v97 = env;
        if (Object.class == 0) {
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, v111, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_81;
        }
        v116 = env;
        if (Long.TYPE == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v111[1] = v119;
        v111[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_81;
        }
        v122 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v97 = env;
        if (Object.class == 0) {
            // label LABEL_114:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        v124 = NativeSupport.raw(a1, 3, Object.class, 0, v111);
        v124[0] = v95;
        v124[1] = "\u00aa";
        v124[2] = v122;
        // label LABEL_81:
        v90 = NativeSupport.exceptionOccurred();
        // label LABEL_82:
        v93 = env;
        if (Pl.class == 0) {
            // goto LABEL_532;
        }
        if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
            // goto LABEL_533;
        }
        // goto LABEL_122;
        v130 = NewGlobalRef(v595);
        v595 = sub_46EF4360ED20(a1, 81453, v130);
        // label LABEL_20:
        v27 = env;
        if (Object.class == 0) {
            v131 = NativeSupport.raw(a1);
            // label LABEL_120:
            v134 = env;
            if (Pl.class == 0) {
                // goto LABEL_483;
            }
            if ((NativeSupport.raw(a1, v131, Pl.class)) == 0) {
                // goto LABEL_533;
            }
            // label LABEL_122:
            if (((int)(NativeSupport.raw(81455, v595))) != 0) {
                // goto LABEL_123;
            }
            if (Object.class == 0) {
                // goto LABEL_139;
            }
            if (lookup == 0) {
                // goto LABEL_139;
            }
            v150 = Object.lookup();
            // goto LABEL_139;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_323;
            }
            v153 = NativeSupport.raw(a1, 3, Class.class, 0);
            v136 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
            v136 = env;
            if (String.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v153, 1, String.class);
            v136 = env;
            if (MethodType.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v153, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_139;
            }
            v160 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            // goto LABEL_139;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_139;
            }
            v162 = env;
            if (self.findStatic == 0) {
                v151 = NativeSupport.raw(a1);
                // goto LABEL_324;
            }
            v578 = NativeSupport.raw(a1, aBxes);
            v150.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_139:
                v151 = NativeSupport.exceptionOccurred();
                // label LABEL_324:
                v134 = env;
                if (Pl.class == 0) {
                    // goto LABEL_483;
                }
                if ((NativeSupport.raw(a1, v151, Pl.class)) == 0) {
                    // goto LABEL_533;
                }
                // goto LABEL_326;
            }
            if (Pl.class == 0) {
                v91 = NativeSupport.exceptionOccurred();
                // goto LABEL_533;
            }
            v168 = env;
            v169 = NativeSupport.raw(a1, 3, Class.class, 0, v578, v160, MethodHandles.Lookup.class);
            v168 = env;
            NativeSupport.raw(a1, v169, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            v174 = env;
            if (Long.TYPE == 0) {
                v180 = NativeSupport.raw(a1);
                // goto LABEL_377;
            }
            v176 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v169[1] = v176;
            v169[2] = Long.TYPE;
            // label LABEL_158:
            // label LABEL_377:
            if ((v180 instanceof Pl) == 0) {
                Throw(v180);
                return;
            }
            // label LABEL_327:
            if (((int)(NativeSupport.raw(81464, v595))) == 0) {
                v368 = Object.lookup();
                return;
                v370 = new Class[3];
                v370[0] = MethodHandles.Lookup.class;
                v370[1] = String.class;
                v370[2] = MethodType.class;
                v377 = MethodType.methodType();
                return;
                v368.findStatic();
                return;
                v382 = new Class[3];
                v382[0] = Object.class;
                v382[1] = Long.TYPE;
                v382[2] = Long.TYPE;
                v391 = MethodType.methodType();
                v393 = new Object[3];
                v393[0] = v368;
                v393[1] = "\u00da";
                v393[2] = v391;
                v595 = InternalUtil.invokeMethodHandle();
                v595 = InternalUtil.spreadOf();
                v399 = NewGlobalRef(v595);
                v595 = sub_46EF4360ED20(a1, 81464, v399);
            }
            v356 = new Object[3];
            v356[0] = v180;
            v361 = Long.valueOf();
            v356[1] = v361;
            v362 = Long.valueOf();
            v356[2] = v362;
            v366 = InternalUtil.invokeSpread();
            if (v366 == 0) {
                // goto LABEL_368;
            }
            // label LABEL_338:
            Throw();
            return;
            v168 = env;
            v402 = NativeSupport.raw(a1, 3, Object.class, 0, v169);
            v402[0] = v150;
            v402[1] = "\u00da";
            v402[2] = v179;
            v595 = InternalUtil.invokeMethodHandle();
            v595 = InternalUtil.spreadOf();
            v408 = NewGlobalRef(v595);
            v595 = sub_46EF4360ED20(a1, 81455, v408);
            // label LABEL_123:
            v136 = env;
            v137 = NativeSupport.raw(a1, 3, Object.class, 0);
            v137[0] = v366;
            v143 = Long.valueOf();
            v137[1] = v143;
            v144 = Long.valueOf();
            v137[2] = v144;
            v148 = InternalUtil.invokeSpread();
            if (v148 != 0) {
                Throw();
            } else {
                v182 = env;
                if (NullPointerException.class == 0) {
                    v151 = NativeSupport.raw(a1);
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_139;
            // goto LABEL_323;
            // goto LABEL_158;
            v180 = NativeSupport.raw(a1);
            // goto LABEL_377;
        }
        v28 = NativeSupport.raw(a1, 3, Object.class, 0);
        v28[0] = 0xFCF30CF1C4F6A67B;
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_118;
        }
        v34 = Long.valueOf();
        v28[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v35 = Long.valueOf();
        v28[2] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_118;
        }
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        // label LABEL_118:
        v131 = NativeSupport.exceptionOccurred();
        // goto LABEL_120;
        if (v148 == 0) {
            v89 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_118;
            // label LABEL_119:
            v131 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        v596 = v148.method(v39);
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (v23 != 0) {
            // goto LABEL_37;
        }
        if (((int)v596) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(81456, v595))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_384;
            }
            if (lookup == 0) {
                // goto LABEL_384;
            }
            v412 = Object.lookup();
            // goto LABEL_384;
            v417 = env;
            if (Class.class == 0) {
                // goto LABEL_473;
            }
            v418 = NativeSupport.raw(a1, 3, Class.class, 0);
            v417 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_473;
            }
            NativeSupport.raw(a1, v418, 0, MethodHandles.Lookup.class);
            v417 = env;
            if (String.class == 0) {
                // goto LABEL_473;
            }
            NativeSupport.raw(a1, v418, 1, String.class);
            v417 = env;
            if (MethodType.class == 0) {
                // goto LABEL_473;
            }
            NativeSupport.raw(a1, v418, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_384;
            }
            v424 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_384;
            }
            if (H6.class == 0) {
                // goto LABEL_384;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_384;
            }
            v428 = env;
            if (self.findStatic == 0) {
                // goto LABEL_474;
            }
            v590 = NativeSupport.raw(a1, aBxes);
            v602 = v412.findStatic();
            // goto LABEL_384;
            v417 = env;
            if (Class.class == 0) {
                // goto LABEL_473;
            }
            v431 = NativeSupport.raw(a1, 2, Class.class, 0, v590, v424, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_384;
            }
            v435 = env;
            if (Long.TYPE == 0) {
                // label LABEL_475:
                v413 = NativeSupport.raw(a1);
                // goto LABEL_385;
            }
            v438 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v431[0] = v438;
            v431[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_384;
            }
            v441 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_384;
            }
            v417 = env;
            if (Object.class == 0) {
                // goto LABEL_473;
            }
            v443 = NativeSupport.raw(a1, 3, Object.class, 0, v431);
            v443[0] = v412;
            v444 = &aBxes[3];
            v443[1] = v444;
            v443[2] = v441;
            if (InternalUtil.class == 0) {
                // goto LABEL_384;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_384;
            }
            v595 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_384;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_384;
            }
            v595 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_384;
            }
            v449 = NewGlobalRef(v595);
            v595 = sub_46EF4360ED20(a1, 81456, v449);
        }
        v136 = env;
        if (Object.class == 0) {
            // label LABEL_323:
            v151 = NativeSupport.raw(a1);
            // goto LABEL_324;
        }
        v184 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_139;
        }
        if (Long.class == 0) {
            // goto LABEL_139;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_139;
        }
        v190 = Long.valueOf();
        v184[0] = v190;
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        v191 = Long.valueOf();
        v184[1] = v191;
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_139;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_139;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_139;
        }
        v195 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (((int)(NativeSupport.raw(81459, v595))) != 0) {
            // goto LABEL_179;
        }
        if (Object.class == 0) {
            // goto LABEL_384;
        }
        if (lookup == 0) {
            // goto LABEL_384;
        }
        v490 = Object.lookup();
        // goto LABEL_384;
        v417 = env;
        if (Class.class == 0) {
            // goto LABEL_473;
        }
        v492 = NativeSupport.raw(a1, 3, Class.class, 0);
        v417 = env;
        // label LABEL_473:
        v413 = NativeSupport.raw(a1);
        // goto LABEL_385;
        NativeSupport.raw(a1, MethodType.methodType, 2, v495);
        if (methodType == 0) {
            // goto LABEL_384;
        }
        v498 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (H6.class == 0) {
            // goto LABEL_384;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_384;
        }
        v428 = env;
        if (self.findStatic == 0) {
            // label LABEL_474:
            v413 = NativeSupport.raw(a1);
            // goto LABEL_385;
        }
        NativeSupport.raw(a1, aBxes);
        v602 = v490.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (Boolean.class == 0) {
            // goto LABEL_384;
        }
        v435 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_475;
        }
        v605 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v417 = env;
        if (Class.class == 0) {
            // goto LABEL_473;
        }
        v507 = NativeSupport.raw(a1, 3, Class.class, 0);
        v417 = env;
        if (Object.class == 0) {
            // goto LABEL_473;
        }
        NativeSupport.raw(a1, v507, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_384;
        }
        v435 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_475;
        }
        v513 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v507[1] = v513;
        v507[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_384;
        }
        v516 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        v417 = env;
        if (Object.class == 0) {
            // goto LABEL_473;
        }
        v518 = NativeSupport.raw(a1, 3, Object.class, 0, v507, v498);
        v518[0] = v490;
        v518[1] = "\u00aa";
        v518[2] = v516;
        if (InternalUtil.class == 0) {
            // goto LABEL_384;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_384;
        }
        v595 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_384;
        }
        v595 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        v524 = NewGlobalRef(v595);
        v595 = sub_46EF4360ED20(a1, 81459, v524);
        // label LABEL_179:
        v136 = env;
        if (Object.class == 0) {
            // goto LABEL_323;
        }
        v197 = NativeSupport.raw(a1, 3, Object.class, 0, v184);
        v197[0] = v195;
        if (Long.class == 0) {
            // goto LABEL_139;
        }
        if (Long.class == 0) {
            // goto LABEL_139;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_139;
        }
        v203 = Long.valueOf();
        v197[1] = v203;
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        v204 = Long.valueOf();
        v197[2] = v204;
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_139;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_139;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_139;
        }
        v208 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_384:
            v413 = NativeSupport.exceptionOccurred();
            // label LABEL_385:
            v93 = env;
            if (Pl.class == 0) {
                // goto LABEL_532;
            }
            if ((NativeSupport.raw(a1, v413, Pl.class)) == 0) {
                // goto LABEL_533;
            }
            // label LABEL_326:
            // goto LABEL_327;
        }
        if (Boolean.class == 0) {
            // goto LABEL_139;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_139;
        }
        v596 = (int)(v208.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (((int)v596) == 0) {
            return;
        }
        if (self == 0) {
            v211 = env;
            if (NullPointerException.class == 0) {
                v526 = NativeSupport.raw(a1);
                // goto LABEL_480;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
        }
        if (H6.class == 0) {
            v526 = NativeSupport.exceptionOccurred();
            // label LABEL_480:
            v134 = env;
            if ((NativeSupport.raw(a1, v526, Pl.class)) != 0) {
                // goto LABEL_491;
            }
            // goto LABEL_533;
            // label LABEL_483:
            NativeSupport.raw(a1);
            // goto LABEL_533;
        }
        if (self.a == 0) {
            // goto LABEL_487;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (((int)(NativeSupport.raw(81471, v595))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            if (lookup == 0) {
                // goto LABEL_487;
            }
            v601 = Object.lookup();
            // goto LABEL_487;
            v215 = env;
            if (Class.class == 0) {
                // goto LABEL_476;
            }
            v216 = NativeSupport.raw(a1, 3, Class.class, 0);
            v215 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_476;
            }
            NativeSupport.raw(a1, v216, 0, MethodHandles.Lookup.class);
            v215 = env;
            if (String.class == 0) {
                // goto LABEL_476;
            }
            NativeSupport.raw(a1, v216, 1, String.class);
            v215 = env;
            if (MethodType.class == 0) {
                // goto LABEL_476;
            }
            NativeSupport.raw(a1, v216, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_487;
            }
            v222 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (H6.class == 0) {
                // goto LABEL_487;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_487;
            }
            v226 = env;
            if (self.findStatic == 0) {
                // goto LABEL_477;
            }
            v581 = NativeSupport.raw(a1, aBxes);
            v601 = v601.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (mx.class == 0) {
                // goto LABEL_487;
            }
            v215 = env;
            if (Class.class == 0) {
                // goto LABEL_476;
            }
            v230 = NativeSupport.raw(a1, 2, Class.class, 0, v581, v222, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_487;
            }
            v234 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_488;
            }
            v236 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v230[0] = v236;
            v230[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v239 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            v215 = env;
            if (Object.class == 0) {
                // goto LABEL_476;
            }
            v241 = NativeSupport.raw(a1, 3, Object.class, 0, v230);
            v241[0] = v601;
            v242 = &aBxes[3];
            v241[1] = v242;
            v241[2] = v239;
            if (InternalUtil.class == 0) {
                // goto LABEL_487;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_487;
            }
            v595 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_487;
            }
            v595 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            v247 = NewGlobalRef(v595);
            v595 = sub_46EF4360ED20(a1, 81471, v247);
        }
        v215 = env;
        if (Object.class == 0) {
            // goto LABEL_476;
        }
        v249 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_487;
        }
        v255 = Long.valueOf();
        v249[0] = v255;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        v256 = Long.valueOf();
        v249[1] = v256;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_487;
        }
        v260 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (((int)(NativeSupport.raw(81473, v595))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            if (lookup == 0) {
                // goto LABEL_487;
            }
            v601 = Object.lookup();
            // goto LABEL_487;
            v215 = env;
            if (Class.class == 0) {
                // goto LABEL_476;
            }
            v263 = NativeSupport.raw(a1, 3, Class.class, 0);
            v215 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_476;
            }
            NativeSupport.raw(a1, v263, 0, MethodHandles.Lookup.class);
            v215 = env;
            if (String.class == 0) {
                // goto LABEL_476;
            }
            NativeSupport.raw(a1, v263, 1, String.class);
            v215 = env;
            if (MethodType.class == 0) {
                // goto LABEL_476;
            }
            NativeSupport.raw(a1, v263, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_487;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (H6.class == 0) {
                // goto LABEL_487;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_487;
            }
            v226 = env;
            v584 = NativeSupport.raw(a1, aBxes);
            v601 = v601.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (z1.class == 0) {
                // goto LABEL_487;
            }
            v215 = env;
            if (Class.class == 0) {
                // goto LABEL_476;
            }
            v276 = NativeSupport.raw(a1, 3, Class.class, 0, v584, v269, MethodHandles.Lookup.class);
            v215 = env;
            if (Object.class == 0) {
                // goto LABEL_476;
            }
            NativeSupport.raw(a1, v276, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_487;
            }
            v234 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_488;
            }
            v282 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v276[1] = v282;
            v276[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v285 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            v215 = env;
            v287 = NativeSupport.raw(a1, 3, Object.class, 0, v276);
            v287[0] = v601;
            v287[1] = "\u00aa";
            v287[2] = v285;
            if (InternalUtil.class == 0) {
                // goto LABEL_487;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_487;
            }
            v595 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_487;
            }
            v595 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            v293 = NewGlobalRef(v595);
            v595 = sub_46EF4360ED20(a1, 81473, v293);
            // goto LABEL_267;
            // label LABEL_476:
            v525 = NativeSupport.raw(a1);
            // goto LABEL_489;
            // label LABEL_477:
            v525 = NativeSupport.raw(a1);
            // goto LABEL_489;
        }
        // label LABEL_267:
        v215 = env;
        if (Object.class == 0) {
            // goto LABEL_476;
        }
        v295 = NativeSupport.raw(a1, 3, Object.class, 0, v249);
        v295[0] = v260;
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_487;
        }
        v301 = Long.valueOf();
        v295[1] = v301;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        v302 = Long.valueOf();
        v295[2] = v302;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_487;
        }
        v306 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (((int)(NativeSupport.raw(81476, v595))) != 0) {
            // goto LABEL_307;
        }
        if (Object.class == 0) {
            // goto LABEL_487;
        }
        if (lookup == 0) {
            // goto LABEL_487;
        }
        v601 = Object.lookup();
        // goto LABEL_487;
        v215 = env;
        if (Class.class == 0) {
            // goto LABEL_476;
        }
        v309 = NativeSupport.raw(a1, 3, Class.class, 0);
        v215 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_476;
        }
        NativeSupport.raw(a1, v309, 0, MethodHandles.Lookup.class);
        v215 = env;
        if (String.class == 0) {
            // goto LABEL_476;
        }
        NativeSupport.raw(a1, v309, 1, String.class);
        v215 = env;
        if (MethodType.class == 0) {
            // goto LABEL_476;
        }
        NativeSupport.raw(a1, v309, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_487;
        }
        v315 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (H6.class == 0) {
            // goto LABEL_487;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_487;
        }
        v226 = env;
        if (self.findStatic == 0) {
            // goto LABEL_477;
        }
        v587 = NativeSupport.raw(a1, aBxes);
        v601 = v601.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (mz.class == 0) {
            // goto LABEL_487;
        }
        v215 = env;
        if (Class.class == 0) {
            // goto LABEL_476;
        }
        v322 = NativeSupport.raw(a1, 3, Class.class, 0, v587, v315, MethodHandles.Lookup.class);
        v215 = env;
        if (Object.class == 0) {
            // goto LABEL_476;
        }
        NativeSupport.raw(a1, v322, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_487:
            v525 = NativeSupport.exceptionOccurred();
            // goto LABEL_489;
        }
        v234 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_488;
        }
        v328 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v322[1] = v328;
        v322[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_487;
        }
        v331 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        v215 = env;
        if (Object.class == 0) {
            // goto LABEL_476;
        }
        v333 = NativeSupport.raw(a1, 3, Object.class, 0, v322);
        v333[0] = v601;
        v333[1] = "\u00aa";
        v333[2] = v331;
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_487;
        }
        v595 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_487;
        }
        v595 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        v339 = NewGlobalRef(v595);
        v595 = sub_46EF4360ED20(a1, 81476, v339);
        // label LABEL_307:
        v215 = env;
        if (Object.class == 0) {
            // goto LABEL_476;
        }
        v341 = NativeSupport.raw(a1, 3, Object.class, 0, v295);
        v341[0] = v306;
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_487;
        }
        v347 = Long.valueOf();
        v341[1] = v347;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        v348 = Long.valueOf();
        v341[2] = v348;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_487;
        }
        v352 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (cl.class == 0) {
            // goto LABEL_487;
        }
        if (self.z == 0) {
            // goto LABEL_487;
        }
        if (self.a == 0) {
            v234 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_487;
            // label LABEL_488:
            v525 = NativeSupport.raw(a1);
            // label LABEL_489:
            v93 = env;
            if ((NativeSupport.raw(a1, v525, Pl.class)) != 0) {
                // label LABEL_491:
                if (((int)(NativeSupport.raw(81478, v595))) == 0) {
                    v531 = Object.lookup();
                    return;
                    v533 = new Class[3];
                    v533[0] = MethodHandles.Lookup.class;
                    v533[1] = String.class;
                    v533[2] = MethodType.class;
                    v540 = MethodType.methodType();
                    return;
                    v531.findStatic();
                    return;
                    v545 = new Class[3];
                    v545[0] = Object.class;
                    v545[1] = Long.TYPE;
                    v545[2] = Long.TYPE;
                    v554 = MethodType.methodType();
                    v556 = new Object[3];
                    v556[0] = v531;
                    v556[1] = "\u00da";
                    v556[2] = v554;
                    v595 = InternalUtil.invokeMethodHandle();
                    v595 = InternalUtil.spreadOf();
                    v562 = NewGlobalRef(v595);
                    v595 = sub_46EF4360ED20(a1, 81478, v562);
                }
                v564 = new Object[3];
                v564[0] = v525;
                v569 = Long.valueOf();
                v564[1] = v569;
                v570 = Long.valueOf();
                v564[2] = v570;
                v574 = InternalUtil.invokeSpread();
                if (v574 == 0) {
                    // label LABEL_368:
                    return;
                }
                // goto LABEL_338;
            }
            // label LABEL_533:
            Throw(v525);
            return;
            // label LABEL_532:
            NativeSupport.raw(a1);
            // goto LABEL_533;
        }
        v596 = v574.z(&0xFCF30CF1C4F6A67B);
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        // label LABEL_37:
        if (((int)v596) == 0) {
            if (((int)(NativeSupport.raw(81479, v595))) == 0) {
                v451 = Object.lookup();
                return;
                v453 = new Class[3];
                v453[0] = MethodHandles.Lookup.class;
                v453[1] = String.class;
                v453[2] = MethodType.class;
                v460 = MethodType.methodType();
                return;
                v451.findStatic();
                v468 = new Class[5];
                v468[0] = Object.class;
                v468[1] = Object.class;
                v468[2] = Long.TYPE;
                v468[3] = Long.TYPE;
                v468[4] = Long.TYPE;
                v480 = MethodType.methodType();
                v482 = new Object[3];
                v482[0] = v451;
                v482[1] = "\u00aa";
                v482[2] = v480;
                v595 = InternalUtil.invokeMethodHandle();
                v595 = InternalUtil.spreadOf();
                v488 = NewGlobalRef(v595);
                v595 = sub_46EF4360ED20(a1, 81479, v488);
            }
            v43 = new Object[5];
            v43[0] = self.c;
            v43[1] = arg0;
            v48 = Long.valueOf();
            v43[2] = v48;
            v50 = Long.valueOf();
            v43[3] = v50;
            v51 = Long.valueOf();
            v43[4] = v51;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef39824890  ((La/M;La/CEY;)V)
    // lift confidence: low
    private void R(M arg0, CEY arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallVoidMethodA x1, ExceptionCheck x235, ExceptionClear x16, ExceptionOccurred x33, GetObjectField x6, GetStaticLongField x1, GetStaticObjectField x58, IsInstanceOf x13, IsSameObject x1, NewGlobalRef x21, NewObjectArray x84, NewStringUTF x42, PopLocalFrame x1, SetObjectArrayElement x248, Throw x8, ThrowNew x13
        return;
    }

    // native EA: 0x46ef398320e0  ((JLa/M1;)V)
    // lift confidence: high
    private void lambda$onTick$1(long arg0, M1 arg1) {
        if (self != 0) {
            self.K(arg1, arg0);
        }
    }

    // native EA: 0x46ef398321c0  ((J)Z)
    // lift confidence: medium
    private static boolean lambda$onTick$0(long arg0) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v36;
            long v38;
            long v39;
            long v43;
            long v46;
            long v51;
            long v53;
            long v54;
            long v58;
            long v62;
            long v67;
            long v68;
            long v73;
            long v74;
            long v78;
            long v81;
            long v83;
            long v90;
            long v95;
            long v101;
            long v104;
            long v106;
            long v107;
            long v112;
            long v114;
            long v116;
            long v119;
            long v124;
            long v130;
            long v133;
            long v141;
            long v143;
            long v147;
            long v149;
            long v151;
            long v154;
            long v159;
            long v176;
            long v178;
            long v182;
            long v185;
            long v188;
            long v193;
            long v199;
            long v205;
            long v209;
            long v211;
            long v215;
            long v218;
            long v221;
            long v226;
            long v233;
            long v236;
            long v252;
            long v254;
            long v258;
            long v270;
            long v271;
            long v272;
            long v273;

        if (((int)(NativeSupport.raw(81457, v270))) == 0) {
            v81 = Object.lookup();
            return false;
            v83 = new Class[3];
            v83[0] = MethodHandles.Lookup.class;
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v90 = MethodType.methodType();
            v272 = v81.findStatic();
            return false;
            v95 = new Class[2];
            v101 = GetStaticObjectField(Long.class);
            v95[0] = v101;
            v95[1] = Long.TYPE;
            v104 = MethodType.methodType();
            v106 = new Object[3];
            v106[0] = v81;
            v107 = &aBxes[3];
            v106[1] = v107;
            v106[2] = v104;
            v270 = InternalUtil.invokeMethodHandle();
            v270 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v270);
            v270 = sub_46EF4360ED20(a1, 81457, v112);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(81458, v270))) == 0) {
            v114 = Object.lookup();
            return false;
            v116 = new Class[3];
            v119 = env;
            NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
            v116[1] = String.class;
            v116[2] = MethodType.class;
            v124 = MethodType.methodType();
            v114.findStatic();
            return false;
            v130 = new Class[3];
            v133 = env;
            NativeSupport.raw(a1, v130, 0, Object.class);
            v130[1] = Long.TYPE;
            v130[2] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v114;
            v143[1] = "\u00aa";
            v143[2] = v141;
            v270 = InternalUtil.invokeMethodHandle();
            v270 = InternalUtil.spreadOf();
            v147 = NewGlobalRef(v270);
            v270 = sub_46EF4360ED20(a1, 81458, v147);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(81460, v270))) == 0) {
            v149 = Object.lookup();
            return false;
            v151 = new Class[3];
            v154 = env;
            NativeSupport.raw(a1, v151, 0, MethodHandles.Lookup.class);
            v151[1] = String.class;
            v151[2] = MethodType.class;
            v159 = MethodType.methodType();
            v149.findStatic();
            v273 = new Class[3];
            v273[0] = Long.TYPE;
            v273[1] = Long.TYPE;
            v273[2] = Long.TYPE;
            v176 = MethodType.methodType();
            v178 = new Object[3];
            v178[0] = v149;
            v178[1] = "\u00da";
            v178[2] = v176;
            v270 = InternalUtil.invokeMethodHandle();
            v270 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v270);
            v270 = sub_46EF4360ED20(a1, 81460, v182);
        }
        v31 = new Object[3];
        v36 = Long.valueOf();
        v31[0] = v36;
        v38 = Long.valueOf();
        v31[1] = v38;
        v39 = Long.valueOf();
        v31[2] = v39;
        v43 = InternalUtil.invokeSpread();
        v43.intValue();
        if (((int)(NativeSupport.raw(81462, v270))) == 0) {
            v272 = Object.lookup();
            return false;
            v185 = new Class[3];
            v188 = env;
            NativeSupport.raw(a1, v185, 0, MethodHandles.Lookup.class);
            v185[1] = String.class;
            v185[2] = MethodType.class;
            v193 = MethodType.methodType();
            return false;
            v273 = v272.findStatic();
            v199 = new Class[3];
            v205 = GetStaticObjectField(Long.class);
            v199[0] = v205;
            v199[1] = Long.TYPE;
            v199[2] = Long.TYPE;
            v209 = MethodType.methodType();
            v211 = new Object[3];
            v211[0] = v272;
            v211[1] = "\u00da";
            v211[2] = v209;
            v270 = InternalUtil.invokeMethodHandle();
            v270 = InternalUtil.spreadOf();
            v215 = NewGlobalRef(v270);
            v270 = sub_46EF4360ED20(a1, 81462, v215);
        }
        v46 = new Object[3];
        v51 = Long.valueOf();
        v46[0] = v51;
        v53 = Long.valueOf();
        v46[1] = v53;
        v54 = Long.valueOf();
        v46[2] = v54;
        v58 = InternalUtil.invokeSpread();
        v58.intValue();
        if (((int)(NativeSupport.raw(81463, v270))) == 0) {
            v272 = Object.lookup();
            return false;
            v218 = new Class[3];
            v221 = env;
            NativeSupport.raw(a1, v218, 0, MethodHandles.Lookup.class);
            v218[1] = String.class;
            v218[2] = MethodType.class;
            v226 = MethodType.methodType();
            v271 = v272.findStatic();
            v233 = new Class[5];
            v236 = env;
            NativeSupport.raw(a1, v233, 0, Object.class);
            v233[1] = Integer.TYPE;
            v233[2] = Integer.TYPE;
            v233[3] = Long.TYPE;
            v233[4] = Long.TYPE;
            v252 = MethodType.methodType();
            v254 = new Object[3];
            v254[0] = v272;
            v254[1] = "\u00aa";
            v254[2] = v252;
            v270 = InternalUtil.invokeMethodHandle();
            v270 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v270);
            v270 = sub_46EF4360ED20(a1, 81463, v258);
        }
        v62 = new Object[5];
        v62[0] = v29;
        v67 = Integer.valueOf();
        v62[1] = v67;
        v68 = Integer.valueOf();
        v62[2] = v68;
        v73 = Long.valueOf();
        v62[3] = v73;
        v74 = Long.valueOf();
        v62[4] = v74;
        v78 = InternalUtil.invokeSpread();
        v78.booleanValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39835000  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39835010  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x25A2;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (H6.e == 0) {
            // goto LABEL_206;
        }
        v158 = H6.e.get(v9);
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
        if (H6.d == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= H6.d.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(H6.d, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(H6.d, v40, 2);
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
        if (H6.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = H6.f.get(v158);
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
            if (((int)(NativeSupport.raw(81477, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 81477, v119);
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
            if (((int)(NativeSupport.raw(81480, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 81480, v125);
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
                        if (((int)(NativeSupport.raw(81484, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x360048002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 81484, v155);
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
            if (H6.class == 0) {
                // goto LABEL_185;
            }
            if (H6.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (H6.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, H6.class, H6.f);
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
        if (H6.e == 0) {
            // goto LABEL_206;
        }
        v158 = H6.e.putIfAbsent(v9);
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

    // native EA: 0x46ef39837450  ((IJIIJ)I)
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

    // native EA: 0x46ef39837550  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = H6.a(v73);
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

    // native EA: 0x46ef39838150  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (H6.class == 0) {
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
        if (((int)(NativeSupport.raw(81488, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 81488, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(81489, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 81489, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(81490, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 81490, v86);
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

    // native EA: 0x46ef398393c0  ((JJ)I)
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
        if (H6.class == 0) {
            // goto LABEL_138;
        }
        if (H6.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (H6.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= H6.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (H6.h[0] != 0) {
            // goto LABEL_7;
        }
        if (H6.class == 0) {
            // goto LABEL_138;
        }
        if (H6.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (H6.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= H6.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((H6.g[0] != 0) && ((H6.g[0] instanceof String) != 0)) {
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
                    v62 = ((-50) + ((v5 >> 35) & 0x7F)) + ((((-50) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = H6.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (H6.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = H6.g[0].toCharArray();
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
                        if (H6.class == 0) {
                            break;
                        }
                        if (H6.h == 0) {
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
                        if (H6.h == 0) {
                            // goto LABEL_135;
                        }
                        H6.h[(int)v6] = v50;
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

    // native EA: 0x46ef3983a280  (()V)
    // lift confidence: low
    private static void a() {
            long v43;
            long v45;
            long v47;
            long v49;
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
            long v79;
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
            long v323;
            long v325;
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
            long v389;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            Object[] v510 = new Object[3];
            Object[] v512 = new Object[3];
            Object[] v514 = new Object[4];
            Object[] v516 = new Object[4];
            Object[] v518 = new Object[5];
            Object[] v521 = new Object[6];
            Object[] v523 = new Object[6];
            Object[] v525 = new Object[6];
            Object[] v527 = new Object[6];
            Object[] v529 = new Object[6];
            Object[] v531 = new Object[8];
            Object[] v534 = new Object[8];
            Object[] v537 = new Object[8];
            Object[] v540 = new Object[8];
            Object[] v543 = new Object[8];
            Object[] v546 = new Object[8];
            Object[] v549 = new Object[4];
            Object[] v550 = new Object[8];
            Object[] v552 = new Object[8];
            Object[] v554 = new Object[6];
            Object[] v555 = new Object[6];
            Object[] v556 = new Object[6];
            Object[] v557 = new Object[6];
            Object[] v558 = new Object[6];
            Object[] v559 = new Object[6];
            Object[] v560 = new Object[6];
            Object[] v561 = new Object[6];
            Object[] v562 = new Object[6];
            Object[] v563 = new Object[6];
            Object[] v564 = new Object[6];
            Object[] v565 = new Object[6];
            Object[] v566 = new Object[6];
            Object[] v567 = new Object[6];
            Object[] v568 = new Object[6];
            Object[] v569 = new Object[6];
            Object[] v570 = new Object[6];
            Object[] v571 = new Object[6];
            Object[] v572 = new Object[11];
            Object[] v574 = new Object[11];
            Object[] v576 = new Object[11];
            Object[] v578 = new Object[8];
            Object[] v579 = new Object[14];
            Object[] v581 = new Object[21];

        if (((int)(NativeSupport.raw(81492, v399))) != 0) {
            if (H6.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0x2E0072006D007E);
            v399 = v47.intern();
            v49 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(env, 81492, v49);
            if (H6.g != 0) {
                // label LABEL_7:
                H6.g[0] = v399;
                if (((int)(NativeSupport.raw(81493, v398))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v398 = v51.intern();
                    v53 = NewGlobalRef(v398);
                    v398 = sub_46EF4360ED20(env, 81493, v53);
                }
                H6.g[1] = v398;
                H6.g[2] = Void.TYPE;
                if (((int)(NativeSupport.raw(81495, v397))) != 0) {
                    if (H6.h != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v397 = v54.intern();
                    v56 = NewGlobalRef(v397);
                    v397 = sub_46EF4360ED20(env, 81495, v56);
                    if (H6.h != 0) {
                        // label LABEL_20:
                        H6.h[2] = v397;
                        if (((int)(NativeSupport.raw(81496, v396))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x25001C007D0055);
                            v396 = v57.intern();
                            v59 = NewGlobalRef(v396);
                            v396 = sub_46EF4360ED20(env, 81496, v59);
                        }
                        H6.g[3] = v396;
                        if (((int)(NativeSupport.raw(81497, v395))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0xB0073002C0025);
                            v395 = v60.intern();
                            v62 = NewGlobalRef(v395);
                            v395 = sub_46EF4360ED20(env, 81497, v62);
                        }
                        H6.g[4] = v395;
                        if (((int)(NativeSupport.raw(81498, v394))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(&0x68002000290041);
                            v394 = v63.intern();
                            v65 = NewGlobalRef(v394);
                            v394 = sub_46EF4360ED20(env, 81498, v65);
                        }
                        H6.g[5] = v394;
                        if (((int)(NativeSupport.raw(81500, v393))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&3801166);
                            v393 = v66.intern();
                            v68 = NewGlobalRef(v393);
                            v393 = sub_46EF4360ED20(env, 81500, v68);
                        }
                        H6.g[6] = v393;
                        H6.g[7] = Long.TYPE;
                        if (((int)(NativeSupport.raw(81501, v392))) != 0) {
                            if (H6.h != 0) {
                                // goto LABEL_42;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v69 = NativeSupport.newString(stack);
                            v392 = v69.intern();
                            v71 = NewGlobalRef(v392);
                            v392 = sub_46EF4360ED20(env, 81501, v71);
                            if (H6.h != 0) {
                                // label LABEL_42:
                                H6.h[7] = v392;
                                H6.g[8] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(81504, v391))) != 0) {
                                    if (H6.h != 0) {
                                        // label LABEL_52:
                                        H6.h[8] = v391;
                                        H6.g[9] = Boolean.TYPE;
                                        if (((int)(NativeSupport.raw(81506, v390))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v43 = NativeSupport.newString(stack);
                                            v390 = v43.intern();
                                            v45 = NewGlobalRef(v390);
                                            v390 = sub_46EF4360ED20(env, 81506, v45);
                                        }
                                        if (H6.h != 0) {
                                            H6.h[9] = v390;
                                            if (((int)(NativeSupport.raw(81507, v389))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v75 = NativeSupport.newString(&0x55005800440020);
                                                v389 = v75.intern();
                                                v77 = NewGlobalRef(v389);
                                                v389 = sub_46EF4360ED20(env, 81507, v77);
                                            }
                                            H6.g[10] = v389;
                                            if (((int)(NativeSupport.raw(81509, v388))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v79 = NativeSupport.newString(&0x73000C00620021);
                                                v388 = v79.intern();
                                                v81 = NewGlobalRef(v388);
                                                v388 = sub_46EF4360ED20(env, 81509, v81);
                                            }
                                            H6.g[11] = v388;
                                            if (((int)(NativeSupport.raw(81510, v387))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0x1A005A001F000F);
                                                v387 = v83.intern();
                                                v85 = NewGlobalRef(v387);
                                                v387 = sub_46EF4360ED20(env, 81510, v85);
                                            }
                                            H6.g[12] = v387;
                                            if (((int)(NativeSupport.raw(81512, v386))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x53001F0000007F);
                                                v386 = v87.intern();
                                                v89 = NewGlobalRef(v386);
                                                v386 = sub_46EF4360ED20(env, 81512, v89);
                                            }
                                            H6.g[13] = v386;
                                            if (((int)(NativeSupport.raw(81513, v385))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x5D0049007E003A);
                                                v385 = v91.intern();
                                                v93 = NewGlobalRef(v385);
                                                v385 = sub_46EF4360ED20(env, 81513, v93);
                                            }
                                            H6.g[14] = v385;
                                            if (((int)(NativeSupport.raw(81514, v384))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x72004E00280020);
                                                v384 = v95.intern();
                                                v97 = NewGlobalRef(v384);
                                                v384 = sub_46EF4360ED20(env, 81514, v97);
                                            }
                                            H6.g[15] = v384;
                                            if (((int)(NativeSupport.raw(81515, v383))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x1100630060003B);
                                                v383 = v99.intern();
                                                v101 = NewGlobalRef(v383);
                                                v383 = sub_46EF4360ED20(env, 81515, v101);
                                            }
                                            H6.g[16] = v383;
                                            if (((int)(NativeSupport.raw(81516, v382))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x2600750022002B);
                                                v382 = v103.intern();
                                                v105 = NewGlobalRef(v382);
                                                v382 = sub_46EF4360ED20(env, 81516, v105);
                                            }
                                            H6.g[17] = v382;
                                            if (((int)(NativeSupport.raw(81517, v381))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&0x5800730042004B);
                                                v381 = v107.intern();
                                                v109 = NewGlobalRef(v381);
                                                v381 = sub_46EF4360ED20(env, 81517, v109);
                                            }
                                            H6.g[18] = v381;
                                            if (((int)(NativeSupport.raw(81518, v380))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v111 = NativeSupport.newString(&0x2D0016002C005E);
                                                v380 = v111.intern();
                                                v113 = NewGlobalRef(v380);
                                                v380 = sub_46EF4360ED20(env, 81518, v113);
                                            }
                                            H6.g[19] = v380;
                                            if (((int)(NativeSupport.raw(81519, v379))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v115 = NativeSupport.newString(stack);
                                                v379 = v115.intern();
                                                v117 = NewGlobalRef(v379);
                                                v379 = sub_46EF4360ED20(env, 81519, v117);
                                            }
                                            H6.g[20] = v379;
                                            if (((int)(NativeSupport.raw(81521, v378))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v119 = NativeSupport.newString(&0x3003E00340013);
                                                v378 = v119.intern();
                                                v121 = NewGlobalRef(v378);
                                                v378 = sub_46EF4360ED20(env, 81521, v121);
                                            }
                                            H6.g[21] = v378;
                                            if (((int)(NativeSupport.raw(81522, v377))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v123 = NativeSupport.newString(&0x3B006B002B0043);
                                                v377 = v123.intern();
                                                v125 = NewGlobalRef(v377);
                                                v377 = sub_46EF4360ED20(env, 81522, v125);
                                            }
                                            H6.g[22] = v377;
                                            if (((int)(NativeSupport.raw(81524, v376))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v127 = NativeSupport.newString(&0x56001B003B002B);
                                                v376 = v127.intern();
                                                v129 = NewGlobalRef(v376);
                                                v376 = sub_46EF4360ED20(env, 81524, v129);
                                            }
                                            H6.g[23] = v376;
                                            if (((int)(NativeSupport.raw(81525, v375))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v131 = NativeSupport.newString(&0x32006100340063);
                                                v375 = v131.intern();
                                                v133 = NewGlobalRef(v375);
                                                v375 = sub_46EF4360ED20(env, 81525, v133);
                                            }
                                            H6.g[24] = v375;
                                            if (((int)(NativeSupport.raw(81526, v374))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v135 = NativeSupport.newString(&0x10001B00280049);
                                                v374 = v135.intern();
                                                v137 = NewGlobalRef(v374);
                                                v374 = sub_46EF4360ED20(env, 81526, v137);
                                            }
                                            H6.g[25] = v374;
                                            if (((int)(NativeSupport.raw(81527, v373))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v139 = NativeSupport.newString(&0x230064005C0045);
                                                v373 = v139.intern();
                                                v141 = NewGlobalRef(v373);
                                                v373 = sub_46EF4360ED20(env, 81527, v141);
                                            }
                                            H6.g[26] = v373;
                                            if (((int)(NativeSupport.raw(81528, v372))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v143 = NativeSupport.newString(&0x670021003B004C);
                                                v372 = v143.intern();
                                                v145 = NewGlobalRef(v372);
                                                v372 = sub_46EF4360ED20(env, 81528, v145);
                                            }
                                            H6.g[27] = v372;
                                            if (((int)(NativeSupport.raw(81529, v371))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v147 = NativeSupport.newString(&0x3D007F004E006F);
                                                v371 = v147.intern();
                                                v149 = NewGlobalRef(v371);
                                                v371 = sub_46EF4360ED20(env, 81529, v149);
                                            }
                                            H6.g[28] = v371;
                                            if (((int)(NativeSupport.raw(81530, v370))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v151 = NativeSupport.newString(&0x560042007C005F);
                                                v370 = v151.intern();
                                                v153 = NewGlobalRef(v370);
                                                v370 = sub_46EF4360ED20(env, 81530, v153);
                                            }
                                            H6.g[29] = v370;
                                            if (((int)(NativeSupport.raw(81531, v369))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v155 = NativeSupport.newString(&0x5D00750037004F);
                                                v369 = v155.intern();
                                                v157 = NewGlobalRef(v369);
                                                v369 = sub_46EF4360ED20(env, 81531, v157);
                                            }
                                            H6.g[30] = v369;
                                            if (((int)(NativeSupport.raw(81532, v368))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(&0x36006F001A0063);
                                                v368 = v159.intern();
                                                v161 = NewGlobalRef(v368);
                                                v368 = sub_46EF4360ED20(env, 81532, v161);
                                            }
                                            H6.g[31] = v368;
                                            if (((int)(NativeSupport.raw(81533, v367))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v163 = NativeSupport.newString(&0x9003E00420054);
                                                v367 = v163.intern();
                                                v165 = NewGlobalRef(v367);
                                                v367 = sub_46EF4360ED20(env, 81533, v165);
                                            }
                                            H6.g[32] = v367;
                                            if (((int)(NativeSupport.raw(81534, v366))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v167 = NativeSupport.newString(&0x1D00580056001A);
                                                v366 = v167.intern();
                                                v169 = NewGlobalRef(v366);
                                                v366 = sub_46EF4360ED20(env, 81534, v169);
                                            }
                                            H6.g[33] = v366;
                                            if (((int)(NativeSupport.raw(81535, v365))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v171 = NativeSupport.newString(&0x59004200440052);
                                                v365 = v171.intern();
                                                v173 = NewGlobalRef(v365);
                                                v365 = sub_46EF4360ED20(env, 81535, v173);
                                            }
                                            H6.g[34] = v365;
                                            if (((int)(NativeSupport.raw(81536, v364))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v175 = NativeSupport.newString(&0x1B006E0029007E);
                                                v364 = v175.intern();
                                                v177 = NewGlobalRef(v364);
                                                v364 = sub_46EF4360ED20(env, 81536, v177);
                                            }
                                            H6.g[35] = v364;
                                            if (((int)(NativeSupport.raw(81537, v363))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v179 = NativeSupport.newString(stack);
                                                v363 = v179.intern();
                                                v181 = NewGlobalRef(v363);
                                                v363 = sub_46EF4360ED20(env, 81537, v181);
                                            }
                                            H6.g[36] = v363;
                                            if (((int)(NativeSupport.raw(81538, v362))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v183 = NativeSupport.newString(stack);
                                                v362 = v183.intern();
                                                v185 = NewGlobalRef(v362);
                                                v362 = sub_46EF4360ED20(env, 81538, v185);
                                            }
                                            H6.g[37] = v362;
                                            if (((int)(NativeSupport.raw(81539, v361))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v187 = NativeSupport.newString(stack);
                                                v361 = v187.intern();
                                                v189 = NewGlobalRef(v361);
                                                v361 = sub_46EF4360ED20(env, 81539, v189);
                                            }
                                            H6.g[38] = v361;
                                            if (((int)(NativeSupport.raw(81541, v360))) != 0) {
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
                                                v191 = NativeSupport.newString(stack);
                                                v360 = v191.intern();
                                                v193 = NewGlobalRef(v360);
                                                v360 = sub_46EF4360ED20(env, 81541, v193);
                                            }
                                            H6.g[39] = v360;
                                            if (((int)(NativeSupport.raw(81543, v359))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v195 = NativeSupport.newString(stack);
                                                v359 = v195.intern();
                                                v197 = NewGlobalRef(v359);
                                                v359 = sub_46EF4360ED20(env, 81543, v197);
                                            }
                                            H6.g[40] = v359;
                                            if (((int)(NativeSupport.raw(81545, v358))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v199 = NativeSupport.newString(stack);
                                                v358 = v199.intern();
                                                v201 = NewGlobalRef(v358);
                                                v358 = sub_46EF4360ED20(env, 81545, v201);
                                            }
                                            H6.g[41] = v358;
                                            if (((int)(NativeSupport.raw(81546, v357))) != 0) {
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
                                                v203 = NativeSupport.newString(stack);
                                                v357 = v203.intern();
                                                v205 = NewGlobalRef(v357);
                                                v357 = sub_46EF4360ED20(env, 81546, v205);
                                            }
                                            H6.g[42] = v357;
                                            if (((int)(NativeSupport.raw(81548, v356))) != 0) {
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
                                                v207 = NativeSupport.newString(stack);
                                                v356 = v207.intern();
                                                v209 = NewGlobalRef(v356);
                                                v356 = sub_46EF4360ED20(env, 81548, v209);
                                            }
                                            H6.g[43] = v356;
                                            if (((int)(NativeSupport.raw(81551, v355))) != 0) {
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
                                                v211 = NativeSupport.newString(stack);
                                                v355 = v211.intern();
                                                v213 = NewGlobalRef(v355);
                                                v355 = sub_46EF4360ED20(env, 81551, v213);
                                            }
                                            H6.g[44] = v355;
                                            if (((int)(NativeSupport.raw(81553, v354))) != 0) {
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
                                                v215 = NativeSupport.newString(stack);
                                                v354 = v215.intern();
                                                v217 = NewGlobalRef(v354);
                                                v354 = sub_46EF4360ED20(env, 81553, v217);
                                            }
                                            H6.g[45] = v354;
                                            if (((int)(NativeSupport.raw(81554, v353))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v219 = NativeSupport.newString(stack);
                                                v353 = v219.intern();
                                                v221 = NewGlobalRef(v353);
                                                v353 = sub_46EF4360ED20(env, 81554, v221);
                                            }
                                            H6.g[46] = v353;
                                            if (((int)(NativeSupport.raw(81556, v352))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v223 = NativeSupport.newString(stack);
                                                v352 = v223.intern();
                                                v225 = NewGlobalRef(v352);
                                                v352 = sub_46EF4360ED20(env, 81556, v225);
                                            }
                                            H6.g[47] = v352;
                                            if (((int)(NativeSupport.raw(81559, v351))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v227 = NativeSupport.newString(stack);
                                                v351 = v227.intern();
                                                v229 = NewGlobalRef(v351);
                                                v351 = sub_46EF4360ED20(env, 81559, v229);
                                            }
                                            H6.g[48] = v351;
                                            if (((int)(NativeSupport.raw(81560, v350))) != 0) {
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
                                                v231 = NativeSupport.newString(stack);
                                                v350 = v231.intern();
                                                v233 = NewGlobalRef(v350);
                                                v350 = sub_46EF4360ED20(env, 81560, v233);
                                            }
                                            H6.g[49] = v350;
                                            if (((int)(NativeSupport.raw(81561, v349))) != 0) {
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
                                                v235 = NativeSupport.newString(stack);
                                                v349 = v235.intern();
                                                v237 = NewGlobalRef(v349);
                                                v349 = sub_46EF4360ED20(env, 81561, v237);
                                            }
                                            H6.g[50] = v349;
                                            if (((int)(NativeSupport.raw(81562, v348))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v239 = NativeSupport.newString(stack);
                                                v348 = v239.intern();
                                                v241 = NewGlobalRef(v348);
                                                v348 = sub_46EF4360ED20(env, 81562, v241);
                                            }
                                            H6.g[51] = v348;
                                            if (((int)(NativeSupport.raw(81563, v347))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v243 = NativeSupport.newString(stack);
                                                v347 = v243.intern();
                                                v245 = NewGlobalRef(v347);
                                                v347 = sub_46EF4360ED20(env, 81563, v245);
                                            }
                                            H6.g[52] = v347;
                                            if (((int)(NativeSupport.raw(81564, v346))) != 0) {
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
                                                v247 = NativeSupport.newString(stack);
                                                v346 = v247.intern();
                                                v249 = NewGlobalRef(v346);
                                                v346 = sub_46EF4360ED20(env, 81564, v249);
                                            }
                                            H6.g[53] = v346;
                                            if (((int)(NativeSupport.raw(81566, v345))) != 0) {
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
                                                v251 = NativeSupport.newString(stack);
                                                v345 = v251.intern();
                                                v253 = NewGlobalRef(v345);
                                                v345 = sub_46EF4360ED20(env, 81566, v253);
                                            }
                                            H6.g[54] = v345;
                                            if (((int)(NativeSupport.raw(81569, v344))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v255 = NativeSupport.newString(stack);
                                                v344 = v255.intern();
                                                v257 = NewGlobalRef(v344);
                                                v344 = sub_46EF4360ED20(env, 81569, v257);
                                            }
                                            H6.g[55] = v344;
                                            if (((int)(NativeSupport.raw(81570, v343))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v259 = NativeSupport.newString(stack);
                                                v343 = v259.intern();
                                                v261 = NewGlobalRef(v343);
                                                v343 = sub_46EF4360ED20(env, 81570, v261);
                                            }
                                            H6.g[56] = v343;
                                            if (((int)(NativeSupport.raw(81572, v342))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v263 = NativeSupport.newString(stack);
                                                v342 = v263.intern();
                                                v265 = NewGlobalRef(v342);
                                                v342 = sub_46EF4360ED20(env, 81572, v265);
                                            }
                                            H6.g[57] = v342;
                                            if (((int)(NativeSupport.raw(81573, v341))) != 0) {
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
                                                v267 = NativeSupport.newString(stack);
                                                v341 = v267.intern();
                                                v269 = NewGlobalRef(v341);
                                                v341 = sub_46EF4360ED20(env, 81573, v269);
                                            }
                                            H6.g[58] = v341;
                                            if (((int)(NativeSupport.raw(81578, v340))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v271 = NativeSupport.newString(stack);
                                                v340 = v271.intern();
                                                v273 = NewGlobalRef(v340);
                                                v340 = sub_46EF4360ED20(env, 81578, v273);
                                            }
                                            H6.g[59] = v340;
                                            if (((int)(NativeSupport.raw(81579, v339))) != 0) {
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
                                                v275 = NativeSupport.newString(stack);
                                                v339 = v275.intern();
                                                v277 = NewGlobalRef(v339);
                                                v339 = sub_46EF4360ED20(env, 81579, v277);
                                            }
                                            H6.g[60] = v339;
                                            if (((int)(NativeSupport.raw(81582, v338))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v279 = NativeSupport.newString(stack);
                                                v338 = v279.intern();
                                                v281 = NewGlobalRef(v338);
                                                v338 = sub_46EF4360ED20(env, 81582, v281);
                                            }
                                            H6.g[61] = v338;
                                            if (((int)(NativeSupport.raw(81583, v337))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v283 = NativeSupport.newString(stack);
                                                v337 = v283.intern();
                                                v285 = NewGlobalRef(v337);
                                                v337 = sub_46EF4360ED20(env, 81583, v285);
                                            }
                                            H6.g[62] = v337;
                                            if (((int)(NativeSupport.raw(81585, v336))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v287 = NativeSupport.newString(stack);
                                                v336 = v287.intern();
                                                v289 = NewGlobalRef(v336);
                                                v336 = sub_46EF4360ED20(env, 81585, v289);
                                            }
                                            H6.g[63] = v336;
                                            if (((int)(NativeSupport.raw(81587, v335))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v291 = NativeSupport.newString(stack);
                                                v335 = v291.intern();
                                                v293 = NewGlobalRef(v335);
                                                v335 = sub_46EF4360ED20(env, 81587, v293);
                                            }
                                            H6.g[64] = v335;
                                            if (((int)(NativeSupport.raw(81588, v334))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v295 = NativeSupport.newString(stack);
                                                v334 = v295.intern();
                                                v297 = NewGlobalRef(v334);
                                                v334 = sub_46EF4360ED20(env, 81588, v297);
                                            }
                                            H6.g[65] = v334;
                                            if (((int)(NativeSupport.raw(81590, v333))) != 0) {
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
                                                v299 = NativeSupport.newString(stack);
                                                v333 = v299.intern();
                                                v301 = NewGlobalRef(v333);
                                                v333 = sub_46EF4360ED20(env, 81590, v301);
                                            }
                                            H6.g[66] = v333;
                                            if (((int)(NativeSupport.raw(81592, v332))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v303 = NativeSupport.newString(stack);
                                                v332 = v303.intern();
                                                v305 = NewGlobalRef(v332);
                                                v332 = sub_46EF4360ED20(env, 81592, v305);
                                            }
                                            H6.g[67] = v332;
                                            if (((int)(NativeSupport.raw(81593, v331))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v307 = NativeSupport.newString(stack);
                                                v331 = v307.intern();
                                                v309 = NewGlobalRef(v331);
                                                v331 = sub_46EF4360ED20(env, 81593, v309);
                                            }
                                            H6.g[68] = v331;
                                            if (((int)(NativeSupport.raw(81594, v330))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v311 = NativeSupport.newString(stack);
                                                v330 = v311.intern();
                                                v313 = NewGlobalRef(v330);
                                                v330 = sub_46EF4360ED20(env, 81594, v313);
                                            }
                                            H6.g[69] = v330;
                                            if (((int)(NativeSupport.raw(81596, v329))) != 0) {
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
                                                v315 = NativeSupport.newString(stack);
                                                v329 = v315.intern();
                                                v317 = NewGlobalRef(v329);
                                                v329 = sub_46EF4360ED20(env, 81596, v317);
                                            }
                                            H6.g[70] = v329;
                                            if (((int)(NativeSupport.raw(81598, v328))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v319 = NativeSupport.newString(stack);
                                                v328 = v319.intern();
                                                v321 = NewGlobalRef(v328);
                                                v328 = sub_46EF4360ED20(env, 81598, v321);
                                            }
                                            H6.g[71] = v328;
                                            if (((int)(NativeSupport.raw(81599, v327))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v323 = NativeSupport.newString(stack);
                                                v327 = v323.intern();
                                                v325 = NewGlobalRef(v327);
                                                v327 = sub_46EF4360ED20(env, 81599, v325);
                                            }
                                            H6.g[72] = v327;
                                            return;
                                        }
                                        // label LABEL_114:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v391 = v72.intern();
                                    v74 = NewGlobalRef(v391);
                                    v391 = sub_46EF4360ED20(env, 81504, v74);
                                    if (H6.h != 0) {
                                        // goto LABEL_52;
                                    }
                                }
                                // goto LABEL_114;
                            }
                        }
                        // goto LABEL_114;
                    }
                }
                // goto LABEL_114;
            }
        }
        // goto LABEL_114;
    }

    // native EA: 0x46ef39841a80  ((JJ)Ljava/lang/Class;)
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

        v53 = H6.a(arg0);
        v54 = v53;
        if (H6.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= H6.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((H6.g[0] == 0) || (v15 = H6.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((H6.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (H6.class == 0) {
            // goto LABEL_41;
        }
        if (H6.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (H6.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, H6.class, H6.h);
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
        if (H6.class == 0) {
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
        if (H6.class == 0) {
            // goto LABEL_41;
        }
        if (H6.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, H6.class, H6.g);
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

    // native EA: 0x46ef39842260  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef398426e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (H6.class == 0) {
            // goto LABEL_4;
        }
        if (H6.a == 0) {
            // goto LABEL_4;
        }
        v30 = H6.a(arg0);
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
                if (H6.class == 0) {
                    // goto LABEL_4;
                }
                if (H6.b == 0) {
                    // goto LABEL_4;
                }
                v30 = H6.b(v30);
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

    // native EA: 0x46ef39842ac0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (H6.class == 0) {
            // goto LABEL_4;
        }
        if (H6.a == 0) {
            // goto LABEL_4;
        }
        v150 = H6.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H6.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (H6.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= H6.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (H6.g[0] != 0) {
            v16 = H6.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (H6.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (H6.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < H6.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (H6.h[0] != 0) {
                        v150 = H6.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (H6.h[0] != 0) {
                            v150 = H6.h[0].substring(v151);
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
                            if (H6.class == 0) {
                                // goto LABEL_4;
                            }
                            if (H6.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = H6.b(v150);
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
                            if (H6.h[0] != 0) {
                                v150 = H6.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (H6.h[0] != 0) {
                                    v150 = H6.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (H6.h[0] != 0) {
                                        v150 = H6.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = H6.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (H6.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = H6.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (H6.g == 0) {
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
                                                if (H6.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                H6.g[(int)v151] = v124;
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
                                                        if (H6.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (H6.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = H6.b(v150);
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
                                            if (H6.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = H6.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(81520, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 81520, v94);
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
                                                if (((int)(NativeSupport.raw(81523, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 81523, v148);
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
                                            if (H6.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = H6.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = H6.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (H6.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (H6.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = H6.b(&0x5B52BB8B4DFD);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = H6.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (H6.class == 0) {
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
        v108 = H6.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (H6.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = H6.g[0].getKey();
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

    // native EA: 0x46ef39844aa0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39845220  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (H6.class == 0) {
            // goto LABEL_4;
        }
        if (H6.a == 0) {
            // goto LABEL_4;
        }
        v37 = H6.a(arg0);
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
                if (H6.class == 0) {
                    // goto LABEL_4;
                }
                if (H6.b == 0) {
                    // goto LABEL_4;
                }
                v37 = H6.b(v37);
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

    // native EA: 0x46ef39845680  ((JJ)Ljava/lang/reflect/Method;)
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

        if (H6.class == 0) {
            // goto LABEL_4;
        }
        if (H6.a == 0) {
            // goto LABEL_4;
        }
        v315 = H6.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H6.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (H6.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= H6.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((H6.g[0] == 0) || (v16 = H6.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = H6.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (H6.g[0] != 0) {
                v315 = H6.g[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (H6.class == 0) {
            // goto LABEL_4;
        }
        if (H6.b == 0) {
            // goto LABEL_4;
        }
        v315 = H6.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (H6.class == 0) {
                    // goto LABEL_4;
                }
                if (H6.b == 0) {
                    // goto LABEL_4;
                }
                v315 = H6.b(v315);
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
        if (H6.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (H6.a == 0) {
                // goto LABEL_4;
            }
            v315 = H6.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(81540, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 81540, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = H6.b(&0x5B52BB8B4DFD);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (H6.class == 0) {
                                // goto LABEL_4;
                            }
                            if (H6.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = H6.b(v315);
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
                        if (H6.g == 0) {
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
                        if (H6.g == 0) {
                            // goto LABEL_289;
                        }
                        H6.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(81542, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 81542, v172);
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
                        if (((int)(NativeSupport.raw(81544, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 81544, v197);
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
                        if (H6.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = H6.g[0].getName();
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
                        if (H6.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = H6.g[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(81547, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 81547, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (H6.class == 0) {
                            // goto LABEL_4;
                        }
                        if (H6.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = H6.b(&0x5B52BB8B4DFD);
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
            if (H6.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.g == 0) {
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
        if (Class.g == 0) {
            // goto LABEL_289;
        }
        Class.g[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef39848ba0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 78)) > 0x25) || (, !(_bittest64(&0x2004000001, (int)(v139 - 78))))) {
            if (((int)v139) != 204) {
                if (H6.class == 0) {
                    // goto LABEL_19;
                }
                if (H6.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (H6.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, H6.class, H6.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (H6.g == 0) {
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
                v139 = NativeSupport.raw(a1, H6.class, H6.g);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (H6.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, H6.class, H6.a, arg4);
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
                                    if (v139 == 218) {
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
        if (H6.class == 0) {
            // goto LABEL_19;
        }
        if (H6.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, H6.class, H6.c, arg4);
        v20 = env;
        if (H6.g == 0) {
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
        v139 = NativeSupport.raw(a1, H6.class, H6.g);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (H6.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, H6.class, H6.a, arg4);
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
                            case 104:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 115:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 204:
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
        if (((int)(NativeSupport.raw(81549, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 81549, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(81550, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 81550, v111);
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
        if (((int)(NativeSupport.raw(81552, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 81552, v114);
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

    // native EA: 0x46ef3984a9b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = H6.a(arg0);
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

    // native EA: 0x46ef3984b030  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (H6.class == 0) {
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
        if (H6.class == 0) {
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
        if (((int)(NativeSupport.raw(81555, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 81555, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(81557, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 81557, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(81558, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 81558, v79);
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
            super.<init>(v86, H6.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3984c1e0  (()V)
    // lift confidence: low
    private static void _5453b47d7de537ebfafeb6711c059acb() {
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
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
            long v81;
            long v82;
            long v84;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v105;
            int v112;
            int v118;
            int v120;
            int v122;
            long v124;
            int v125;
            long v127;
            int v128;
            long v130;
            int v131;
            long v133;
            int v134;
            int v136;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v164;
            int v169;
            long v170;
            long v172;
            long v176;
            long v177;
            long v179;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            int v199;
            long v208;
            long v214;
            long v216;
            long v223;
            long v232;
            long v239;
            long v241;
            long v247;
            long v249;
            long v253;
            long v257;
            long v261;
            long v269;
            long v270;
            long v271;
            long v272;
            long v286;
            long v287;
            long v288;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            int v326;
            Object[] v327 = new Object[2];
            Object[] v329 = new Object[2];
            Object[] v331 = new Object[4];
            Object[] v333 = new Object[4];
            Object[] v334 = new Object[19];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v269 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v269 == 0) {
            // goto LABEL_278;
        }
        v269 = v269.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.og == 0) {
            // goto LABEL_4;
        }
        v269 = odd.og(v269);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H6.class == 0) {
            // goto LABEL_4;
        }
        if (H6.b == 0) {
            // goto LABEL_4;
        }
        H6.b = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v269 = 73;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v269 = new Object[(int)v269];
        if (v269 == 0) {
            // goto LABEL_4;
        }
        if (H6.g == 0) {
            // goto LABEL_4;
        }
        H6.g = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v269 = 73;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v269 = new String[(int)v269];
        if (v269 == 0) {
            // goto LABEL_4;
        }
        if (H6.h == 0) {
            // goto LABEL_4;
        }
        H6.h = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H6.a == 0) {
            // goto LABEL_4;
        }
        H6.a();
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
        v271.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_278;
        }
        super.<init>(v271);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H6.class == 0) {
            // goto LABEL_4;
        }
        if (H6.f == 0) {
            // goto LABEL_4;
        }
        H6.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (H6.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = H6.b ^ 0x5D11A6AF00F2;
        if (((int)(NativeSupport.raw(81565, v296))) != 0) {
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
            v296 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v296);
            v30 = sub_46EF4360ED20(env, 81565, v49);
        }
        v269 = Cipher.getInstance(v30);
        v270 = (int)(((int)(v269 >>> 32)) >>> 32);
        v270 = 2;
        if (((int)(NativeSupport.raw(81567, v295))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v295 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v295);
            v35 = sub_46EF4360ED20(env, 81567, v52);
        }
        v271.m256i_i64[0] = v35;
        v271.m256i_i64[0] = SecretKeyFactory.getInstance(v271);
        v271.m256i_i32[2] = 8;
        v39 = new byte[8];
        v271.m256i_i64[1] = v39;
        if (v39 != 0) {
            v271.m256i_i64[2] = v39;
            v271.m256i_i32[6] = 0;
            v272 = (int)(SHIBYTE(H6.b));
            if ((v271.m256i_i32[6] >= v39.length) || (v271.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_279;
            }
            NativeSupport.setByteArrayRegion(v39, v271.m256i_u32[6], 1, v272);
            while (1) {
                v271.m256i_i64[2] = v271.m256i_i64[1];
                v271.m256i_i32[6] = 1;
                v272 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v271.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v271.m256i_i64[1].length;
                if ((v271.m256i_i32[6] >= v57) || (v271.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                if (0 >= 0xFF) {
                    v326 = *v271.m256i_i8;
                    *v271.m256i_i8 = v326;
                } else {
                    v54 = 0 + 1;
                }
                v271.m256i_i32[4] = ++v44;
                v271.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v271.m256i_i64[2] = new DESKeySpec();
                    if (v271.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v271.m256i_u64[2]) = *(v271.m256i_u64[1]);
                    v271.m256i_i64[1] = v271.m256i_i64[3];
                    v271.m256i_i64[2] = v271.m256i_i64[3];
                    v271.m256i_i64[3] = v271.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v271.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v271.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v271.m256i_i64[0] == 0) {
                        break;
                    }
                    v271.m256i_i64[0] = v271.m256i_i64[0].generateSecret(v271.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v271.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v271.m256i_i64[2] = v64;
                    v271.m256i_i32[6] = 8;
                    v271.m256i_i64[3] = new byte[8];
                    if (v271.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v271.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v271.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v269 == 0) {
                        break;
                    }
                    v269.init(v270);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v269 = 7;
                    v69 = new long[7];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v269 = 0;
                    if (((int)(NativeSupport.raw(81568, v294))) != 0) {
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
                        v72 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v294 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v294);
                        v71 = sub_46EF4360ED20(env, 81568, v74);
                    }
                    v269 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v270 = 0;
                    v271.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    v286 = v54;
                    v288 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v269 = v71.substring(v270);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(81571, v293))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v82 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v293 = v82.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v84 = NewGlobalRef(v293);
                        v81 = sub_46EF4360ED20(env, 81571, v84);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v269 != 0) {
                        v269 = v269.getBytes(v81);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v270 = 0;
                        v271.m256i_i64[0] = v269;
                        v271.m256i_i32[2] = 0;
                        if (v269 != 0) {
                            if ((v271.m256i_i32[2] < v269.length) && (v271.m256i_i32[2] >= 0)) {
                                v88 = GetPrimitiveArrayCritical(v269, 0);
                                v271.m256i_i32[0] = *(v88 + v271.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v269, v88, 2);
                                v271.m256i_i64[0] = ((long)v271.m256i_u32[0]) << 56;
                                v271.m256i_i64[1] = v269;
                                v271.m256i_i32[4] = 1;
                                if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                    v90 = GetPrimitiveArrayCritical(v269, 0);
                                    v271.m256i_i32[2] = *(v90 + v271.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v269, v90, 2);
                                    v271.m256i_i64[2] = 2;
                                    v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 48;
                                    v271.m256i_i64[1] = v269;
                                    if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                        v92 = GetPrimitiveArrayCritical(v269, 0);
                                        v271.m256i_i32[2] = *(v92 + v271.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v269, v92, 2);
                                        v271.m256i_i64[2] = 3;
                                        v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 40;
                                        v271.m256i_i64[1] = v269;
                                        if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                            v94 = GetPrimitiveArrayCritical(v269, 0);
                                            v271.m256i_i32[2] = *(v94 + v271.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v269, v94, 2);
                                            v271.m256i_i64[2] = 4;
                                            v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 32;
                                            v271.m256i_i64[1] = v269;
                                            if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                v96 = GetPrimitiveArrayCritical(v269, 0);
                                                v271.m256i_i32[2] = *(v96 + v271.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v269, v96, 2);
                                                v271.m256i_i64[2] = 5;
                                                v271.m256i_i64[0] = (int)(v271.m256i_i32[2] << 24);
                                                v271.m256i_i64[1] = v269;
                                                if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                    v98 = GetPrimitiveArrayCritical(v269, 0);
                                                    v271.m256i_i32[2] = *(v98 + v271.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v269, v98, 2);
                                                    v271.m256i_i64[2] = 6;
                                                    v271.m256i_i64[0] = v271.m256i_u8[8] << 16;
                                                    v271.m256i_i64[1] = v269;
                                                    if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                        v100 = GetPrimitiveArrayCritical(v269, 0);
                                                        v271.m256i_i32[2] = *(v100 + v271.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v269, v100, 2);
                                                        v271.m256i_i64[2] = 7;
                                                        v271.m256i_i64[0] = (int)(v271.m256i_i16[4] << 8);
                                                        v271.m256i_i64[1] = v269;
                                                        if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                            v102 = GetPrimitiveArrayCritical(v269, 0);
                                                            v271.m256i_i32[2] = *(v102 + v271.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v269, v102, 2);
                                                            v271.m256i_i64[0] = v271.m256i_u8[8];
                                                            v271.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                            v271.m256i_i64[0] = v271.m256i_i64[2];
                                                            v271.m256i_i32[2] = 8;
                                                            v104 = new byte[8];
                                                            v271.m256i_i64[1] = v104;
                                                            if (v104 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v105 = 0 + 1;
                                                            while (1) {
                                                                v287 = v288;
                                                                v288 = v269;
                                                                v271.m256i_i64[2] = v104;
                                                                v271.m256i_i32[6] = 0;
                                                                v272 = (int)(SHIBYTE(v271.m256i_u64[1]));
                                                                v118 = jni_558(env);
                                                                if (v271.m256i_i32[6] >= v118) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v104, v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 1;
                                                                v272 = (int)(SBYTE6(v271.m256i_u64[1]));
                                                                v120 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v120) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 2;
                                                                v272 = (int)(SBYTE5(v271.m256i_u64[1]));
                                                                v122 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v122) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 3;
                                                                v124 = (int)(v271.m256i_u64[1] >>> 32);
                                                                v124 = SBYTE4(v271.m256i_u64[1]);
                                                                v125 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v124);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 4;
                                                                v127 = v271.m256i_u64[1] >> 24;
                                                                v127 = SBYTE3(v271.m256i_u64[1]);
                                                                v128 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v128) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v127);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 5;
                                                                v130 = v271.m256i_u64[1] >> 16;
                                                                v130 = SBYTE2(v271.m256i_u64[1]);
                                                                v131 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v131) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v130);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 6;
                                                                v133 = v271.m256i_u64[1] >> 8;
                                                                v133 = SBYTE1(v271.m256i_u64[1]);
                                                                v134 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v134) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v133);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 7;
                                                                v272 = (int)(((int)(v271.m256i_u64[1] >>> 32)) >>> 32);
                                                                v272 = (byte)v271.m256i_u64[1];
                                                                v136 = v271.m256i_i64[1].length;
                                                                if ((v271.m256i_i32[6] >= v136) || (v271.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[1] = v269;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v271.m256i_i64[1] == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v271.m256i_i64[1] = v271.m256i_i64[1].doFinal(v271.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v271.m256i_i32[4] = 0;
                                                                if (v271.m256i_i64[1] == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v140 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[4] >= v140) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v141 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[2] = *(v141 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v141, 2);
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u32[2]) << 56;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 1;
                                                                v142 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v142) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v143 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v143 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v143, 2);
                                                                v271.m256i_i64[3] = 2;
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 48;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v144 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v144) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v145 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v145 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v145, 2);
                                                                v271.m256i_i64[3] = 3;
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 40;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v146 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v146) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v147 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v147 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v147, 2);
                                                                v271.m256i_i64[3] = 4;
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 32;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v148 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v148) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v149 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v149 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v149, 2);
                                                                v271.m256i_i64[3] = 5;
                                                                v271.m256i_i64[1] = (int)(v271.m256i_i32[4] << 24);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v150 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v150) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v151 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v151 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v151, 2);
                                                                v271.m256i_i64[3] = 6;
                                                                v271.m256i_i64[1] = v271.m256i_u8[16] << 16;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v152 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v152) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v153 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v153 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v153, 2);
                                                                v271.m256i_i64[3] = 7;
                                                                v271.m256i_i64[1] = (int)(v271.m256i_i16[8] << 8);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v154 = v271.m256i_i64[1].length;
                                                                if ((v271.m256i_i32[6] >= v154) || (v271.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v155 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v155 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v155, 2);
                                                                v271.m256i_i64[3] = 255;
                                                                v271.m256i_i64[1] = v271.m256i_u8[16];
                                                                *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                                v271.m256i_i64[0] = v271.m256i_i64[2];
                                                                if (v286 >= 0xFF) {
                                                                } else {
                                                                    v156 = v286 + 1;
                                                                }
                                                                v286 = v156;
                                                                if (v271.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_278;
                                                                    }
                                                                    if ((((int)v270) >= v69.length) || (((int)v270) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v270, 1, v271.m256i_i64[0]);
                                                                    v269 = v287;
                                                                    v270 = v288;
                                                                    if (((int)v287) < ((int)v288)) {
                                                                        if (((int)v286) == 255) {
                                                                        } else {
                                                                            v54 = v286 + 1;
                                                                        }
                                                                        v270 = v287;
                                                                        v199 = v287 + 8;
                                                                        v271.m256i_i32[0] = v287 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(81574, v292))) != 0) {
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
                                                                        v292 = v170.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v172 = NewGlobalRef(v292);
                                                                        v164 = sub_46EF4360ED20(env, 81574, v172);
                                                                    }
                                                                    v269 = sub_46EF4360F510(env, v164);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v269 == 0) {
                                                                        // goto LABEL_278;
                                                                    }
                                                                    if ((((int)v164) >= v269.length) || (((int)v164) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v164, 1, v271.m256i_i64[0]);
                                                                    v269 = v287;
                                                                    v270 = v288;
                                                                    if (((int)v287) >= ((int)v288)) {
                                                                        H6.d = v69;
                                                                        v208 = new ConcurrentHashMap();
                                                                        if (v208 != 0) {
                                                                            if (v208 == 0) {
                                                                                // goto LABEL_278;
                                                                            }
                                                                            super.<init>();
                                                                            H6.e = v208;
                                                                            v269 = 18895;
                                                                            v271.m256i_i64[0] = 0x5F7DA21CEA8DD073;
                                                                            v270 = H6.b ^ 0x5F7DFF0D4C22D081;
                                                                            if (((int)(NativeSupport.raw(81580, v290))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v223 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214.findStatic();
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
                                                                                v232 = new Class[2];
                                                                                v232[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v232[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v239 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v241 = new Object[3];
                                                                                v241[0] = v214;
                                                                                v241[1] = "l";
                                                                                v241[2] = v239;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v290 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v290 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v247 = NewGlobalRef(v290);
                                                                                v290 = sub_46EF4360ED20(env, 81580, v247);
                                                                            }
                                                                            v249 = new Object[2];
                                                                            v253 = Integer.valueOf();
                                                                            v249[0] = v253;
                                                                            v257 = Long.valueOf();
                                                                            v249[1] = v257;
                                                                            v261 = InternalUtil.invokeSpread();
                                                                            v269 = v261.intValue();
                                                                            H6.p = (int)v269;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v286) == 255) {
                                                                    } else {
                                                                        v169 = v286 + 1;
                                                                    }
                                                                }
                                                                v287 = v169;
                                                                v270 = v287;
                                                                v112 = v287 + 8;
                                                                v271.m256i_i32[0] = v287 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v269 = v71.substring(v270);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(81576, v291))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v177 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v291 = v177.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v179 = NewGlobalRef(v291);
                                                                    v176 = sub_46EF4360ED20(env, 81576, v179);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v269 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v269 = v269.getBytes(v176);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v270 = v105;
                                                                v271.m256i_i64[0] = v269;
                                                                v271.m256i_i32[2] = 0;
                                                                if (v269 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                if (v271.m256i_i32[2] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v182 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[0] = *(v182 + v271.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v269, v182, 2);
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u32[0]) << 56;
                                                                v271.m256i_i64[1] = v269;
                                                                v271.m256i_i32[4] = 1;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v184 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v184 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v184, 2);
                                                                v271.m256i_i64[2] = 2;
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 48;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v186 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v186, 2);
                                                                v271.m256i_i64[2] = 3;
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 40;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v188 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v188, 2);
                                                                v271.m256i_i64[2] = 4;
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 32;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v190 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v190, 2);
                                                                v271.m256i_i64[2] = 5;
                                                                v271.m256i_i64[0] = (int)(v271.m256i_i32[2] << 24);
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v192 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v192, 2);
                                                                v271.m256i_i64[2] = 6;
                                                                v271.m256i_i64[0] = v271.m256i_u8[8] << 16;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v194 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v194, 2);
                                                                v271.m256i_i64[2] = 7;
                                                                v271.m256i_i64[0] = (int)(v271.m256i_i16[4] << 8);
                                                                v271.m256i_i64[1] = v269;
                                                                if ((v271.m256i_i32[4] >= v269.length) || (v271.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v196 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v196, 2);
                                                                *v271.m256i_i8 = v271.m256i_u8[8] | ((int)v271.m256i_u64[0]);
                                                                *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                                v271.m256i_i64[0] = v271.m256i_i64[2];
                                                                v271.m256i_i32[2] = 8;
                                                                v271.m256i_i64[1] = new byte[8];
                                                                v105 = v105 + 1;
                                                                if (v271.m256i_i64[1] == 0) {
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
                            // goto LABEL_222;
                        }
                    }
                    break;
                }
            }
            // label LABEL_278:
            // label LABEL_279:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
