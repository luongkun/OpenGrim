package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/wJ
public class wJ {

    private ex Z; // La/ex;
    private RL y; // La/RL;
    private boolean j; // Z
    private wt B; // La/wt;
    private WQ D; // La/WQ;
    private Map R; // Ljava/util/Map;
    private static String[] X; // [Ljava/lang/String;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public wJ(ex arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef421900d0  ((La/Yr;)V)
    // lift confidence: medium
    public void Z(Yr arg0) {
        G1.G();
        if (self.R == 0) {
            // goto LABEL_32;
        }
        self.R.clear();
        if (self == 0) {
        }
        if (self.B == 0) {
            // label LABEL_32:
            return;
        }
        self.B.v();
        if (self.D != 0) {
            self.D.v();
            return;
        }
        // goto LABEL_32;
    }

    // native EA: 0x46ef42190640  ((La/YV;)V)
    // lift confidence: low
    public void l(YV arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticIntMethodA x1, ExceptionCheck x218, ExceptionClear x31, ExceptionOccurred x61, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x58, IsInstanceOf x23, NewGlobalRef x21, NewObjectArray x86, NewStringUTF x43, SetObjectArrayElement x259, Throw x7, ThrowNew x6
        return;
    }

    // native EA: 0x46ef4219d8c0  ((La/dY;)V)
    // lift confidence: low
    public void E(dY arg0) {
        // assembly fallback; JNI calls observed: CallStaticBooleanMethodA x1, CallVoidMethodA x4, ExceptionCheck x243, ExceptionClear x37, ExceptionOccurred x71, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x51, IsInstanceOf x38, IsSameObject x2, NewGlobalRef x23, NewObjectArray x91, NewStringUTF x46, SetObjectArrayElement x267, Throw x8, ThrowNew x15
        return;
    }

    // native EA: 0x46ef421abc20  ((La/Yo;)V)
    // lift confidence: low
    public void L(Yo arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, CallVoidMethodA x3, ExceptionCheck x272, ExceptionClear x14, ExceptionOccurred x30, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x72, IsInstanceOf x16, NewGlobalRef x26, NewObjectArray x111, NewStringUTF x55, SetObjectArrayElement x321, Throw x3, ThrowNew x8
        return;
    }

    // native EA: 0x46ef421bb930  (()Z)
    // lift confidence: high
    public boolean w() {
        if (self.D != 0) {
            self.D.r();
        }
            return (self.D.r() != 0);
    }

    // native EA: 0x46ef421bbaf0  (()Z)
    // lift confidence: medium
    public boolean S() {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v29;
            long v30;
            long v34;
            long v36;
            long v42;
            long v43;
            long v47;
            long v50;
            long v55;
            long v56;
            long v60;
            long v63;
            long v65;
            long v72;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v96;
            long v98;
            long v101;
            long v106;
            long v112;
            long v115;
            long v123;
            long v125;
            long v129;
            long v132;
            long v135;
            long v140;
            long v149;
            long v152;
            long v161;
            long v163;
            long v167;
            long v169;
            long v171;
            long v177;
            long v182;
            long v188;
            long v191;
            long v193;
            long v197;
            long v199;
            long v205;
            long v206;
            long v209;
            long v211;
            long v213;
            long v220;
            long v228;
            long v237;
            long v239;
            long v243;
            long v245;
            long v250;
            long v251;
            long v255;
            long v259;
            long v261;
            long v267;
            long v272;
            long v281;
            long v283;
            long v287;
            long v303;
            long v304;
            long v305;
            long v306;
            long v309;
            double v310;
            long v311;

        v9 = wJ.a ^ 0x38037076E88A;
        v310 = 1.272974258031644e140;
        v311 = wJ.a ^ 0x38037076E88A;
        if (((int)(NativeSupport.raw(8023, v303))) == 0) {
            v63 = Object.lookup();
            return false;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            return false;
            v304 = v63.findStatic();
            return false;
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v63;
            v88[1] = "\u00ff";
            v88[2] = v86;
            v303 = InternalUtil.invokeMethodHandle();
            v303 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v303);
            v303 = sub_46EF4360ED20(a1, 8023, v94);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8025, v303))) == 0) {
            v96 = Object.lookup();
            return false;
            v98 = new Class[3];
            v101 = env;
            NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v106 = MethodType.methodType();
            v96.findStatic();
            return false;
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v96;
            v125[1] = "\u00f6";
            v125[2] = v123;
            v303 = InternalUtil.invokeMethodHandle();
            v303 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v303);
            v303 = sub_46EF4360ED20(a1, 8025, v129);
        }
        v23 = new Object[3];
        v23[0] = v21;
        v29 = Long.valueOf();
        v23[1] = v29;
        v30 = Long.valueOf();
        v23[2] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8026, v303))) == 0) {
            v304 = Object.lookup();
            return false;
            v132 = new Class[3];
            v135 = env;
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v140 = MethodType.methodType();
            v306 = v304.findStatic();
            v149 = new Class[3];
            v152 = env;
            NativeSupport.raw(a1, v149, 0, Object.class);
            v149[1] = Long.TYPE;
            v149[2] = Long.TYPE;
            v161 = MethodType.methodType();
            v163 = new Object[3];
            v163[0] = v304;
            v163[1] = "\u00f6";
            v163[2] = v161;
            v303 = InternalUtil.invokeMethodHandle();
            v303 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v303);
            v303 = sub_46EF4360ED20(a1, 8026, v167);
        }
        v36 = new Object[3];
        v36[0] = v34;
        v42 = Long.valueOf();
        v36[1] = v42;
        v43 = Long.valueOf();
        v36[2] = v43;
        v47 = InternalUtil.invokeSpread();
        v310 = v47.doubleValue();
        if (((int)(NativeSupport.raw(8027, v303))) == 0) {
            v169 = Object.lookup();
            return false;
            v171 = new Class[3];
            v171[0] = MethodHandles.Lookup.class;
            v171[1] = String.class;
            v171[2] = MethodType.class;
            v177 = MethodType.methodType();
            return false;
            v305 = v169.findStatic();
            return false;
            v182 = new Class[2];
            v188 = GetStaticObjectField(Long.class);
            v182[0] = v188;
            v182[1] = Long.TYPE;
            v191 = MethodType.methodType();
            v193 = new Object[3];
            v193[0] = v169;
            v193[1] = "\u00ff";
            v193[2] = v191;
            v303 = InternalUtil.invokeMethodHandle();
            v303 = InternalUtil.spreadOf();
            v197 = NewGlobalRef(v303);
            v303 = sub_46EF4360ED20(a1, 8027, v197);
        }
        v50 = new Object[2];
        v55 = Long.valueOf();
        v50[0] = v55;
        v56 = Long.valueOf();
        v50[1] = v56;
        v60 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8028, v303))) == 0) {
            v259 = Object.lookup();
            return false;
            v261 = new Class[3];
            v261[0] = MethodHandles.Lookup.class;
            v261[1] = String.class;
            v261[2] = MethodType.class;
            v267 = MethodType.methodType();
            return false;
            v304 = v259.findStatic();
            return false;
            v272 = new Class[3];
            v272[0] = Object.class;
            v272[1] = Long.TYPE;
            v272[2] = Long.TYPE;
            v281 = MethodType.methodType();
            v283 = new Object[3];
            v283[0] = v259;
            v283[1] = "\u00f6";
            v283[2] = v281;
            v303 = InternalUtil.invokeMethodHandle();
            v303 = InternalUtil.spreadOf();
            v287 = NewGlobalRef(v303);
            v303 = sub_46EF4360ED20(a1, 8028, v287);
        }
        v199 = new Object[3];
        v199[0] = v60;
        v205 = Long.valueOf();
        v199[1] = v205;
        v206 = Long.valueOf();
        v199[2] = v206;
        v209 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8030, v303))) == 0) {
            v211 = Object.lookup();
            return false;
            v213 = new Class[3];
            v213[0] = MethodHandles.Lookup.class;
            v213[1] = String.class;
            v213[2] = MethodType.class;
            v220 = MethodType.methodType();
            return false;
            v306 = v211.findStatic();
            v228 = new Class[3];
            v228[0] = Object.class;
            v228[1] = Long.TYPE;
            v228[2] = Long.TYPE;
            v237 = MethodType.methodType();
            v239 = new Object[3];
            v239[0] = v211;
            v239[1] = "\u00f6";
            v239[2] = v237;
            v303 = InternalUtil.invokeMethodHandle();
            v303 = InternalUtil.spreadOf();
            v243 = NewGlobalRef(v303);
            v303 = sub_46EF4360ED20(a1, 8030, v243);
        }
        v245 = new Object[3];
        v245[0] = v209;
        v250 = Long.valueOf();
        v245[1] = v250;
        v251 = Long.valueOf();
        v245[2] = v251;
        v255 = InternalUtil.invokeSpread();
        v311 = (int)(v255.booleanValue());
        if (self.D != 0) {
            v309 = self.D.l(v310);
        }
    }

    // native EA: 0x46ef421bf080  ((La/JO;)V)
    // lift confidence: low
    public void x(JO arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v38;
            long v44;
            long v45;
            long v49;
            long v54;
            long v55;
            long v56;
            long v58;
            long v61;
            long v63;
            long v66;
            long v72;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v94;
            long v95;
            long v97;
            long v98;
            long v100;
            long v102;
            long v103;
            long v109;
            long v110;
            long v114;
            long v116;
            byte v118;
            long v120;
            long v121;
            long v127;
            long v129;
            long v133;
            long v138;
            long v139;
            long v143;
            long v145;
            long v151;
            long v153;
            long v156;
            long v160;
            long v162;
            long v168;
            long v169;
            long v174;
            long v176;
            long v179;
            long v180;
            long v181;
            long v183;
            long v185;
            long v188;
            long v192;
            long v198;
            long v204;
            long v207;
            long v209;
            long v215;
            long v217;
            long v220;
            long v225;
            long v226;
            long v230;
            long v231;
            long v234;
            long v236;
            long v243;
            long v248;
            long v257;
            long v259;
            long v265;
            long v268;
            long v274;
            long v277;
            long v280;
            long v285;
            long v286;
            long v289;
            long v291;
            long v293;
            long v300;
            long v305;
            long v314;
            long v316;
            long v320;
            long v322;
            long v327;
            long v328;
            long v332;
            long v337;
            long v339;
            long v341;
            long v342;
            long v349;
            long v351;
            long v358;
            long v363;
            long v368;
            long v371;
            long v373;
            long v379;
            long v381;
            long v385;
            long v391;
            long v392;
            long v397;
            long v398;
            long v400;
            long v402;
            long v405;
            long v407;
            long v414;
            long v419;
            long v427;
            long v429;
            long v435;
            long v440;
            long v442;
            long v449;
            long v454;
            long v463;
            long v465;
            long v471;
            long v473;
            long v478;
            long v479;
            long v483;
            long v488;
            long v490;
            long v492;
            long v500;
            long v501;
            Object[] v502 = new Object[4];
            long v503;
            long v504;
            long v506;

        v10 = wJ.a ^ 0x315DFFE9F223;
        if (((int)(NativeSupport.raw(8031, v500))) == 0) {
            v61 = Object.lookup();
            return;
            v63 = new Class[3];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v72 = MethodType.methodType();
            v504 = v61.findStatic();
            return;
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v61;
            v86[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v86[2] = v84;
            v500 = InternalUtil.invokeMethodHandle();
            v500 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v500);
            v500 = sub_46EF4360ED20(a1, 8031, v92);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8033, v500))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_80;
            }
            if (lookup == 0) {
                // goto LABEL_80;
            }
            v94 = Object.lookup();
            // goto LABEL_80;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_183;
            }
            v121 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
            v120 = env;
            if (String.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, v121, 1, String.class);
            v120 = env;
            if (MethodType.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, v121, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_80;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            // goto LABEL_80;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_80;
            }
            v129 = env;
            if (self.findStatic == 0) {
                // goto LABEL_184;
            }
            v488 = NativeSupport.raw(a1, aBxes);
            v94.findStatic();
            // goto LABEL_80;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_183;
            }
            v133 = NativeSupport.raw(a1, 3, Class.class, 0, v488, v127, MethodHandles.Lookup.class, v500);
            v120 = env;
            if (Object.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, v133, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_80;
            }
            v138 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_237;
            }
            v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v133[1] = v139;
            v133[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_80;
            }
            v143 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v120 = env;
            if (Object.class == 0) {
                // goto LABEL_183;
            }
            v145 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
            v145[0] = v94;
            v145[1] = "\u00f6";
            v145[2] = v143;
            if (InternalUtil.class == 0) {
                // goto LABEL_80;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_80;
            }
            v500 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_80;
            }
            v500 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v151 = NewGlobalRef(v500);
            v500 = sub_46EF4360ED20(a1, 8033, v151);
        }
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_87;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
        v25[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_84;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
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
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (((int)(NativeSupport.raw(8034, v500))) != 0) {
            // label LABEL_28:
            v24 = env;
            v38 = NativeSupport.raw(a1, 2, Object.class, 0, v25);
            v44 = Long.valueOf();
            v38[0] = v44;
            v45 = Long.valueOf();
            v38[1] = v45;
            v49 = InternalUtil.invokeSpread();
            if (v36 != v49) {
                return;
            }
            v54 = env;
            if (Long.valueOf == 0) {
                v277 = NativeSupport.raw(a1);
                // goto LABEL_364;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            v55 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] wJ.a ^ 0x4716475C58E8[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            v501 = self.K(wJ.a ^ 0x4716475C58E8);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v56 = NativeSupport.exceptionOccurred();
                v58 = env;
                if ((NativeSupport.raw(a1, v56, Pl.class)) == 0) {
                    if ((v56 instanceof Pl) == 0) {
                        // goto LABEL_86;
                    }
                    // goto LABEL_191;
                }
                // goto LABEL_90;
                NativeSupport.raw(a1);
                // label LABEL_86:
                Throw(v56);
                return;
            }
            if (((int)v501) == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(8038, v500))) == 0) {
                v405 = Object.lookup();
                return;
                v407 = new Class[3];
                v407[0] = MethodHandles.Lookup.class;
                v407[1] = String.class;
                v407[2] = MethodType.class;
                v414 = MethodType.methodType();
                return;
                v503 = v405.findStatic();
                return;
                v419 = new Class[2];
                v419[0] = Long.TYPE;
                v419[1] = Long.TYPE;
                v427 = MethodType.methodType();
                v429 = new Object[3];
                v429[0] = v405;
                v429[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v429[2] = v427;
                v500 = InternalUtil.invokeMethodHandle();
                v500 = InternalUtil.spreadOf();
                v435 = NewGlobalRef(v500);
                v500 = sub_46EF4360ED20(a1, 8038, v435);
            }
            v280 = new Object[2];
            v285 = Long.valueOf();
            v280[0] = v285;
            v286 = Long.valueOf();
            v280[1] = v286;
            v289 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(8039, v500))) == 0) {
                v291 = Object.lookup();
                return;
                v293 = new Class[3];
                v293[0] = MethodHandles.Lookup.class;
                v293[1] = String.class;
                v293[2] = MethodType.class;
                v300 = MethodType.methodType();
                return;
                v506 = v291.findStatic();
                return;
                v305 = new Class[3];
                v305[0] = Object.class;
                v305[1] = Long.TYPE;
                v305[2] = Long.TYPE;
                v314 = MethodType.methodType();
                v316 = new Object[3];
                v316[0] = v291;
                v316[1] = "\u00f6";
                v316[2] = v314;
                v500 = InternalUtil.invokeMethodHandle();
                v500 = InternalUtil.spreadOf();
                v320 = NewGlobalRef(v500);
                v500 = sub_46EF4360ED20(a1, 8039, v320);
            }
            v322 = new Object[3];
            v322[0] = v289;
            v327 = Long.valueOf();
            v322[1] = v327;
            v328 = Long.valueOf();
            v322[2] = v328;
            v332 = InternalUtil.invokeSpread();
            if ((v332 | v22) == 0) {
                return;
            }
            if (zC.class == 0) {
                // goto LABEL_401;
            }
            if (self.j == 0) {
                // goto LABEL_401;
            }
            if (v332 != 0) {
                v501 = v332.j();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                if (RL.class == 0) {
                    // goto LABEL_401;
                }
                if (RL.class == 0) {
                    // goto LABEL_401;
                }
                v337 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                if (v501 != NativeSupport.raw(a1, RL.class, RL.J)) {
                    return;
                }
                if (((int)(NativeSupport.raw(8041, v500))) != 0) {
                    // label LABEL_346:
                    v341 = env;
                    v381 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v381[0] = arg0;
                    v385 = Boolean.valueOf();
                    v381[1] = v385;
                    v391 = Long.valueOf();
                    v381[2] = v391;
                    v392 = Long.valueOf();
                    v381[3] = v392;
                    InternalUtil.invokeSpread();
                    v397 = env;
                    if (NativeSupport.hasException()) {
                        v398 = NativeSupport.raw(a1);
                        // goto LABEL_403;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        return;
                    }
                    // goto LABEL_401;
                    // label LABEL_399:
                    v398 = NativeSupport.raw(a1);
                    // goto LABEL_403;
                }
                // label LABEL_401:
                v398 = NativeSupport.exceptionOccurred();
                // goto LABEL_403;
                v341 = env;
                if (Class.class == 0) {
                    // goto LABEL_399;
                }
                v342 = NativeSupport.raw(a1, 3, Class.class, 0);
                v341 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_399;
                }
                NativeSupport.raw(a1, v342, 0, MethodHandles.Lookup.class);
                v341 = env;
                if (String.class == 0) {
                    // goto LABEL_399;
                }
                NativeSupport.raw(a1, v342, 1, String.class);
                v341 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_399;
                }
                NativeSupport.raw(a1, v342, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_401;
                }
                v349 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                // goto LABEL_401;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_401;
                }
                v351 = env;
                if (self.findStatic == 0) {
                    v398 = NativeSupport.raw(a1);
                    // goto LABEL_403;
                }
                NativeSupport.raw(a1, aBxes);
                v339.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                if (Void.class == 0) {
                    // goto LABEL_401;
                }
                v337 = env;
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v341 = env;
                if (Class.class == 0) {
                    // goto LABEL_399;
                }
                v358 = NativeSupport.raw(a1, 4, Class.class, 0);
                v341 = env;
                if (Object.class == 0) {
                    // goto LABEL_399;
                }
                NativeSupport.raw(a1, v358, 0, Object.class);
                if (Boolean.class == 0) {
                    // goto LABEL_401;
                }
                v337 = env;
                v363 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v358[1] = v363;
                if (Long.class == 0) {
                    // goto LABEL_401;
                }
                v337 = env;
                v368 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v358[2] = v368;
                v358[3] = Long.TYPE;
                v371 = MethodType.methodType();
                v341 = env;
                if (Object.class == 0) {
                    // goto LABEL_399;
                }
                v373 = NativeSupport.raw(a1, 3, Object.class, 0, v358, v349);
                v373[0] = v339;
                v373[1] = "\u00f6";
                v373[2] = v371;
                v500 = InternalUtil.invokeMethodHandle();
                v500 = InternalUtil.spreadOf();
                v379 = NewGlobalRef(v500);
                v500 = sub_46EF4360ED20(a1, 8041, v379);
                // goto LABEL_346;
                // goto LABEL_401;
            } else {
                v337 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_401;
            }
            v398 = NativeSupport.raw(a1);
            // label LABEL_403:
            v100 = env;
            if ((NativeSupport.raw(a1, v398, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(8044, v500))) == 0) {
                    v440 = Object.lookup();
                    return;
                    v442 = new Class[3];
                    v442[0] = MethodHandles.Lookup.class;
                    v442[1] = String.class;
                    v442[2] = MethodType.class;
                    v449 = MethodType.methodType();
                    return;
                    v440.findStatic();
                    return;
                    v454 = new Class[3];
                    v454[0] = Object.class;
                    v454[1] = Long.TYPE;
                    v454[2] = Long.TYPE;
                    v463 = MethodType.methodType();
                    v465 = new Object[3];
                    v465[0] = v440;
                    v465[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v465[2] = v463;
                    v500 = InternalUtil.invokeMethodHandle();
                    v500 = InternalUtil.spreadOf();
                    v471 = NewGlobalRef(v500);
                    v500 = sub_46EF4360ED20(a1, 8044, v471);
                }
                v473 = new Object[3];
                v473[0] = v398;
                v478 = Long.valueOf();
                v473[1] = v478;
                v479 = Long.valueOf();
                v473[2] = v479;
                v483 = InternalUtil.invokeSpread();
                if (v483 != 0) {
                    // goto LABEL_203;
                }
                // goto LABEL_233;
            }
            // goto LABEL_447;
            // goto LABEL_446;
            v400 = env;
            if (NullPointerException.class == 0) {
                v277 = NativeSupport.raw(a1);
                // label LABEL_364:
                v402 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_235;
                }
                if ((NativeSupport.raw(a1, v277, Pl.class)) == 0) {
                    v118 = v277 instanceof Pl;
                    // goto LABEL_109;
                }
                // goto LABEL_90;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v277 = NativeSupport.exceptionOccurred();
            // goto LABEL_364;
            // goto LABEL_80;
            // goto LABEL_84;
            // label LABEL_80:
            v95 = NativeSupport.exceptionOccurred();
            // label LABEL_81:
            v97 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_86;
            }
            if ((NativeSupport.raw(a1, v95, Pl.class)) == 0) {
                // goto LABEL_86;
            }
            // label LABEL_90:
            if (((int)(NativeSupport.raw(8036, v500))) != 0) {
                // goto LABEL_91;
            }
            if (Object.class == 0) {
                // goto LABEL_188;
            }
            if (lookup == 0) {
                // goto LABEL_188;
            }
            v116 = Object.lookup();
            // goto LABEL_188;
            v102 = env;
            if (Class.class == 0) {
                // goto LABEL_155;
            }
            v153 = NativeSupport.raw(a1, 3, Class.class, 0);
            v102 = env;
            // label LABEL_155:
            v181 = NativeSupport.raw(a1);
            // goto LABEL_189;
            NativeSupport.raw(a1, v153, 2, v156);
            if (methodType == 0) {
                // goto LABEL_188;
            }
            v160 = Object.methodType();
            // goto LABEL_188;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_188;
            }
            v162 = env;
            if (self.findStatic == 0) {
                v181 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v490 = NativeSupport.raw(a1, aBxes);
            v116.findStatic();
            v168 = env;
            v169 = NativeSupport.raw(a1, 3, Class.class, 0, v490, v160, MethodHandles.Lookup.class);
            v168 = env;
            NativeSupport.raw(a1, v169, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_154;
            }
            v174 = env;
            if (Long.TYPE == 0) {
                v180 = NativeSupport.raw(a1);
                // goto LABEL_247;
            }
            v176 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v169[1] = v176;
            v169[2] = Long.TYPE;
            // label LABEL_154:
            // label LABEL_247:
            if ((v180 instanceof Pl) == 0) {
                v231 = env;
                // goto LABEL_448;
            }
            // goto LABEL_192;
            v168 = env;
            v268 = NativeSupport.raw(a1, 3, Object.class, 0, v169);
            v268[0] = v116;
            v268[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v268[2] = v179;
            v500 = InternalUtil.invokeMethodHandle();
            v500 = InternalUtil.spreadOf();
            v274 = NewGlobalRef(v500);
            v500 = sub_46EF4360ED20(a1, 8036, v274);
            // label LABEL_91:
            v102 = env;
            v103 = NativeSupport.raw(a1, 3, Object.class, 0);
            v103[0] = v180;
            v109 = Long.valueOf();
            v103[1] = v109;
            v110 = Long.valueOf();
            v103[2] = v110;
            v114 = InternalUtil.invokeSpread();
            if (v114 != 0) {
                Throw();
            } else {
                v217 = env;
                if (NullPointerException.class == 0) {
                    v181 = NativeSupport.raw(a1);
                    // label LABEL_189:
                    v100 = env;
                    if ((NativeSupport.raw(a1, v181, Pl.class)) != 0) {
                        // goto LABEL_191;
                    }
                    // goto LABEL_447;
                    // label LABEL_446:
                    NativeSupport.raw(a1);
                    // goto LABEL_447;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_188:
            v181 = NativeSupport.exceptionOccurred();
            // goto LABEL_189;
            // goto LABEL_155;
            // goto LABEL_154;
            v180 = NativeSupport.raw(a1);
            // goto LABEL_247;
            NativeSupport.exceptionOccurred();
            // label LABEL_235:
            // goto LABEL_447;
            v56 = NativeSupport.exceptionOccurred();
            v100 = env;
            if (Pl.class == 0) {
                // goto LABEL_446;
            }
            v118 = NativeSupport.raw(a1, v56, Pl.class);
            // label LABEL_109:
            if (v118 != 0) {
                // label LABEL_191:
                // label LABEL_192:
                if (((int)(NativeSupport.raw(8037, v500))) == 0) {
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
                    v259[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v259[2] = v257;
                    v500 = InternalUtil.invokeMethodHandle();
                    v500 = InternalUtil.spreadOf();
                    v265 = NewGlobalRef(v500);
                    v500 = sub_46EF4360ED20(a1, 8037, v265);
                }
                v220 = new Object[3];
                v220[0] = v56;
                v225 = Long.valueOf();
                v220[1] = v225;
                v226 = Long.valueOf();
                v220[2] = v226;
                v230 = InternalUtil.invokeSpread();
                if (v230 != 0) {
                    // label LABEL_203:
                    v231 = env;
                    // label LABEL_448:
                    NativeSupport.raw(a1);
                    return;
                }
                // label LABEL_233:
                return;
            }
            // label LABEL_447:
            v231 = env;
            // goto LABEL_448;
            // label LABEL_84:
            v98 = NativeSupport.exceptionOccurred();
            // label LABEL_88:
            v100 = env;
            if (Pl.class == 0) {
                // goto LABEL_446;
            }
            if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                // goto LABEL_447;
            }
            // goto LABEL_90;
            // label LABEL_87:
            v98 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        if (Object.class == 0) {
            // goto LABEL_80;
        }
        if (lookup == 0) {
            // goto LABEL_80;
        }
        v183 = Object.lookup();
        // goto LABEL_80;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_183;
        }
        v185 = NativeSupport.raw(a1, 3, Class.class, 0);
        v120 = env;
        // label LABEL_183:
        v95 = NativeSupport.raw(a1);
        // goto LABEL_81;
        NativeSupport.raw(a1, v185, 2, v188);
        if (methodType == 0) {
            // goto LABEL_80;
        }
        v192 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (wJ.class == 0) {
            // goto LABEL_80;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_80;
        }
        v129 = env;
        v492 = NativeSupport.raw(a1, aBxes);
        v503 = v183.findStatic();
        // goto LABEL_80;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_183;
        }
        v198 = NativeSupport.raw(a1, 2, Class.class, 0, v492, v192, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        v138 = env;
        v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v198[0] = v204;
        v198[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_80;
        }
        v207 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v120 = env;
        v209 = NativeSupport.raw(a1, 3, Object.class, 0, v198);
        v209[0] = v183;
        v209[1] = "\u00ff";
        v209[2] = v207;
        if (InternalUtil.class == 0) {
            // goto LABEL_80;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_80;
        }
        v500 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_80;
        }
        v500 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        v215 = NewGlobalRef(v500);
        v500 = sub_46EF4360ED20(a1, 8034, v215);
        // goto LABEL_28;
        // goto LABEL_183;
        // label LABEL_237:
        v95 = NativeSupport.raw(a1);
        // goto LABEL_81;
        // label LABEL_184:
        v95 = NativeSupport.raw(a1);
        // goto LABEL_81;
    }

    // native EA: 0x46ef421c4a10  ((Ljava/lang/Object;La/Priority;Ljava/util/function/BooleanSupplier;)V)
    // lift confidence: low
    public void Z(Object arg0, Priority arg1, BooleanSupplier arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v29;
            long v30;
            long v32;
            long v34;
            long v36;
            long v39;
            long v45;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v66;
            long v68;
            long v70;
            long v75;
            long v76;
            long v80;
            long v82;
            long v84;
            long v91;
            long v96;
            long v105;
            long v107;
            long v113;
            long v117;
            long v122;
            long v123;
            long v127;
            long v129;
            long v134;
            long v135;
            long v139;
            int v144;
            long v146;
            long v148;
            long v151;
            long v156;
            long v165;
            long v168;
            long v176;
            long v178;
            long v184;
            long v186;
            long v188;
            long v191;
            long v196;
            long v202;
            long v208;
            long v211;
            long v213;
            long v219;
            long v221;
            long v222;
            long v226;
            long v228;
            long v230;
            long v234;
            int v236;
            long v237;
            long v239;
            long v243;
            long v247;
            long v251;
            long v257;
            long v259;
            long v266;
            long v275;
            long v282;
            long v284;
            long v290;
            long v292;
            long v296;
            long v300;
            long v304;
            int v306;
            int v308;
            long v316;
            long v318;
            long v320;
            long v327;
            long v336;
            long v343;
            long v345;
            long v351;
            long v353;
            long v357;
            long v361;
            long v365;
            long v368;
            long v370;
            long v371;
            long v378;
            long v380;
            long v386;
            long v389;
            long v394;
            long v396;
            long v398;
            long v404;
            long v406;
            long v410;
            long v414;
            long v421;
            long v422;
            long v426;
            long v429;
            long v434;
            long v444;
            long v446;
            long v453;
            long v455;
            long v461;
            long v462;
            long v465;
            long v470;
            long v471;
            long v476;
            long v478;
            long v485;
            long v490;
            long v499;
            long v501;
            long v507;
            long v509;
            long v510;
            long v516;
            long v520;
            long v525;
            long v528;
            long v530;
            long v535;
            long v537;
            long v539;
            long v545;
            long v546;
            int v554;
            int v555;
            long v561;
            long v563;
            long v570;
            long v575;
            long v583;
            long v585;
            long v591;
            long v593;
            long v598;
            long v599;
            long v603;
            long v605;
            long v607;
            long v614;
            long v622;
            long v637;
            long v639;
            long v643;
            long v645;
            long v649;
            long v654;
            long v655;
            long v668;
            long v670;
            long v677;
            long v682;
            long v691;
            long v693;
            long v716;
            long v717;
            long v718;
            long v721;
            long v725;
            long v727;
            long v730;
            long v731;
            long v732;
            long v733;
            long v748;

        if (wJ.class == 0) {
            // goto LABEL_4;
        }
        if (wJ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v12 = wJ.a ^ 0x7A5F34984104;
        if (((int)(NativeSupport.raw(8042, v716))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v34 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v36 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v39 = env;
            NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v36[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v36[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v45 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v718 = v34.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v48 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v57 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v59 = new Object[3];
            v59[0] = v34;
            v59[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v59[2] = v57;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v716 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v716 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v65 = NewGlobalRef(v716);
            v716 = sub_46EF4360ED20(a1, 8042, v65);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v14 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v19 = Long.valueOf();
        v14[0] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v20 = Long.valueOf();
        v14[1] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v24 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_4;
        }
        if (v24 == 0) {
            if (arg2 == 0) {
                // goto LABEL_4;
            }
        }
        v66 = NativeSupport.exceptionOccurred();
        // goto LABEL_55;
        v29 = env;
        if (InternalUtil.Y == 0) {
            v66 = NativeSupport.raw(a1);
            // label LABEL_55:
            v68 = env;
            if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
                // goto LABEL_373;
            }
            // goto LABEL_57;
            // goto LABEL_616;
        }
        if (NativeSupport.hasException()) {
            v30 = NativeSupport.exceptionOccurred();
            v32 = env;
            if ((NativeSupport.raw(a1, v30, Pl.class)) == 0) {
                // goto LABEL_373;
            }
            // label LABEL_57:
            if (((int)(NativeSupport.raw(8049, v716))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v82 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v84 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v84[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v84[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v84[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v91 = MethodType.methodType();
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
                v82.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v96 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v96[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v96[1] = Long.TYPE;
                v96[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v105 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v107 = new Object[3];
                v107[0] = v82;
                v107[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v107[2] = v105;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v716 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v716 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v113 = NewGlobalRef(v716);
                // label LABEL_97:
                v716 = sub_46EF4360ED20(a1, 8049, v113);
            }
            // label LABEL_58:
            v70 = new Object[3];
            v70[0] = v30;
            v75 = Long.valueOf();
            v70[1] = v75;
            v76 = Long.valueOf();
            v70[2] = v76;
            v80 = InternalUtil.invokeSpread();
            // goto LABEL_66;
            // goto LABEL_4;
            // label LABEL_372:
            NativeSupport.raw(a1);
            // label LABEL_373:
            Throw(v30);
            // goto LABEL_4;
        }
        if ((arg1 | v24) == 0) {
            if (((int)(NativeSupport.raw(8051, v716))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v186 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v188 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v191 = env;
                NativeSupport.raw(a1, v188, 0, MethodHandles.Lookup.class);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v188[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v188[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v196 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (wJ.class == 0) {
                    // goto LABEL_4;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v717 = v186.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v202 = new Class[2];
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v208 = GetStaticObjectField(Long.class);
                v202[0] = v208;
                v202[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v211 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v213 = new Object[3];
                v213[0] = v186;
                v213[1] = "\u00ff";
                v213[2] = v211;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v716 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v716 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v219 = NewGlobalRef(v716);
                v716 = sub_46EF4360ED20(a1, 8051, v219);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v117 = new Object[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v122 = Long.valueOf();
            v117[0] = v122;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v123 = Long.valueOf();
            v117[1] = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v127 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (((int)(NativeSupport.raw(8053, v716))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v146 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v148 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v151 = env;
            NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v148[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v148[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (wJ.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v146.findStatic();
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
            v165 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v168 = env;
            NativeSupport.raw(a1, v165, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v165[1] = Long.TYPE;
            v165[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v176 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v178 = new Object[3];
            v178[0] = v146;
            v178[1] = "\u00f6";
            v178[2] = v176;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v716 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v716 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v184 = NewGlobalRef(v716);
            v716 = sub_46EF4360ED20(a1, 8053, v184);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v129 = new Object[3];
        v129[0] = v127;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v134 = Long.valueOf();
        v129[1] = v134;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v135 = Long.valueOf();
        v129[2] = v135;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v139 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (G1.class == 0) {
            // goto LABEL_4;
        }
        if (G1.M == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v144 = G1.M(v30, 0xF4969446C89238BA, v139.intValue());
        if (v24 != 0) {
            // goto LABEL_4;
        }
        if (((int)v24) == 0) {
            v237 = wJ.a ^ 0x4E1BAD3CA3BFDC7C;
            if (((int)(NativeSupport.raw(8057, v716))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v718 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v426 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v429 = env;
                NativeSupport.raw(a1, v426, 0, MethodHandles.Lookup.class);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v426[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v426[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v434 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (wJ.class == 0) {
                    // goto LABEL_4;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v725 = v718.findStatic();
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
                v444 = new Class[2];
                v446 = env;
                NativeSupport.raw(a1, v444, 0, Integer.TYPE);
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v444[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v453 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v455 = new Object[3];
                v455[0] = v718;
                v455[1] = "g";
                v455[2] = v453;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v716 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v716 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v461 = NewGlobalRef(v716);
                v716 = sub_46EF4360ED20(a1, 8057, v461);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v239 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v243 = Integer.valueOf();
            v239[0] = v243;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v247 = Long.valueOf();
            v239[1] = v247;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v251 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v236 = ((int)0) ^ ((int)(v251.intValue()));
            // label LABEL_217:
            v730 = v144;
            v733 = wJ.a ^ 0x9C28EAFE9CE430A;
            v732 = wJ.a ^ 0xF87AD92F4047306;
            while (1) {
                if (((int)(NativeSupport.raw(8081, v716))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v257 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v259 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v259[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v259[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v259[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v266 = MethodType.methodType();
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
                    v257.findStatic();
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
                    v275 = new Class[2];
                    v275[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v275[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v282 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v284 = new Object[3];
                    v284[0] = v257;
                    v284[1] = "g";
                    v284[2] = v282;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v716 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v716 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v290 = NewGlobalRef(v716);
                    v716 = sub_46EF4360ED20(a1, 8081, v290);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v292 = new Object[2];
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_4;
                }
                v296 = Integer.valueOf();
                v292[0] = v296;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v300 = Long.valueOf();
                v292[1] = v300;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v304 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intValue == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v306 = ((int)(v236 ^ v144)) ^ ((int)(v304.intValue()));
                if (0 >= 0xFF) {
                    v306 = (int)(v304.intValue());
                } else {
                    v308 = 0 + 1;
                }
                v725 = v308;
                if (v306 != 2) {
                    break;
                }
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                if (wJ.class == 0) {
                    // goto LABEL_4;
                }
                if (self.R == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Map.class == 0) {
                    // goto LABEL_4;
                }
                if (self.put == 0) {
                    // goto LABEL_4;
                }
                if (self.R == 0) {
                    // goto LABEL_580;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (0 != 0) {
                    // label LABEL_478:
                    if (yt.j == 0) {
                        // goto LABEL_580;
                    }
                    v727 = yt.j.length;
                    if (yt.j.length > 0) {
                        v731 = v727;
                        while (1) {
                            v732 = v725;
                            if (yt.j == 0) {
                                // goto LABEL_580;
                            }
                            if ((((int)0) >= yt.j.length) || (((int)0) < 0)) {
                                // goto LABEL_581;
                            }
                            v721 = 0;
                            if (((int)(NativeSupport.raw(8073, v716))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v561 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v563 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v563[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v563[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v563[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v570 = MethodType.methodType();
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
                                v561.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v575 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v575[0] = Long.TYPE;
                                v575[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v583 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v585 = new Object[3];
                                v585[0] = v561;
                                v585[1] = "\u00ff";
                                v585[2] = v583;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v716 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v716 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v591 = NewGlobalRef(v716);
                                v716 = sub_46EF4360ED20(a1, 8073, v591);
                            }
                            v593 = new Object[2];
                            v598 = Long.valueOf();
                            v593[0] = v598;
                            v599 = Long.valueOf();
                            v593[1] = v599;
                            v603 = InternalUtil.invokeSpread();
                            if (((int)(NativeSupport.raw(8079, v716))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v605 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v607 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v607[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v607[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v607[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v614 = MethodType.methodType();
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
                                v748 = v605.findStatic();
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
                                v622 = new Class[7];
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v622[0] = Object.class;
                                v622[1] = Object.class;
                                v622[2] = Object.class;
                                if (Boolean.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Boolean.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v622[3] = Boolean.TYPE;
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v622[4] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v622[5] = Long.TYPE;
                                v622[6] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v637 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v639 = new Object[3];
                                v639[0] = v605;
                                v639[1] = "\u00f6";
                                v639[2] = v637;
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v716 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v716 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v643 = NewGlobalRef(v716);
                                v716 = sub_46EF4360ED20(a1, 8079, v643);
                            }
                            v645 = new Object[7];
                            v645[0] = self.Z;
                            v645[1] = arg0;
                            v645[2] = yt.j[0];
                            v649 = Boolean.valueOf();
                            v645[3] = v649;
                            v645[4] = v603;
                            v654 = Long.valueOf();
                            v645[5] = v654;
                            v655 = Long.valueOf();
                            v645[6] = v655;
                            InternalUtil.invokeSpread();
                            if (((int)v732) >= 0xFF) {
                            } else {
                                v554 = v732 + 1;
                            }
                            v555 = 0 + 1;
                            if (((int)v727) != (0 + 1)) {
                                continue;
                            }
                            // goto LABEL_4;
                        }
                    }
                    // goto LABEL_4;
                }
                v316 = 0 + 1;
                v727 = v731;
                if (((int)v731) == ((int)v731)) {
                    if (((int)(NativeSupport.raw(8066, v716))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v318 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v320 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v320[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v320[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v320[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v327 = MethodType.methodType();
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
                        v731 = v318.findStatic();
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
                        v336 = new Class[2];
                        v336[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v336[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v343 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v345 = new Object[3];
                        v345[0] = v318;
                        v345[1] = "g";
                        v345[2] = v343;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v716 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v716 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v351 = NewGlobalRef(v716);
                        v716 = sub_46EF4360ED20(a1, 8066, v351);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v353 = new Object[2];
                    if (Integer.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v357 = Integer.valueOf();
                    v353[0] = v357;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v361 = Long.valueOf();
                    v353[1] = v361;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v365 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                } else {
                    if (((int)(NativeSupport.raw(8068, v716))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_472;
                        }
                        if (lookup == 0) {
                            // goto LABEL_472;
                        }
                        v368 = Object.lookup();
                        // goto LABEL_472;
                        v370 = env;
                        if (Class.class == 0) {
                            // goto LABEL_476;
                        }
                        v371 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v370 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_476;
                        }
                        NativeSupport.raw(a1, v371, 0, MethodHandles.Lookup.class);
                        v370 = env;
                        if (String.class == 0) {
                            // goto LABEL_476;
                        }
                        NativeSupport.raw(a1, v371, 1, String.class);
                        v370 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_476;
                        }
                        NativeSupport.raw(a1, v371, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_472;
                        }
                        v378 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_472;
                        }
                        // goto LABEL_472;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_472;
                        }
                        v380 = env;
                        if (self.findStatic == 0) {
                            v546 = NativeSupport.raw(a1);
                            // goto LABEL_585;
                        }
                        NativeSupport.raw(a1, "a");
                        v731 = v368.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_472;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_472;
                        }
                        v386 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_584;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v370 = env;
                        if (Class.class == 0) {
                            // label LABEL_476:
                            v546 = NativeSupport.raw(a1);
                            // goto LABEL_585;
                        }
                        v389 = NativeSupport.raw(a1, 2, Class.class, 0);
                        v389[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_472;
                        }
                        v386 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_584:
                            v546 = NativeSupport.raw(a1);
                            // label LABEL_585:
                            v68 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_616;
                            }
                            if ((NativeSupport.raw(a1, v546, Pl.class)) == 0) {
                                // goto LABEL_373;
                            }
                            if (((int)(NativeSupport.raw(8071, v716))) != 0) {
                                // goto LABEL_58;
                            }
                            v668 = Object.lookup();
                            v670 = new Class[3];
                            v670[0] = MethodHandles.Lookup.class;
                            v670[1] = String.class;
                            v670[2] = MethodType.class;
                            v677 = MethodType.methodType();
                            v668.findStatic();
                            v682 = new Class[3];
                            v682[0] = Object.class;
                            v682[1] = Long.TYPE;
                            v682[2] = Long.TYPE;
                            v691 = MethodType.methodType();
                            v693 = new Object[3];
                            v693[0] = v668;
                            v693[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                            v693[2] = v691;
                            v716 = InternalUtil.invokeMethodHandle();
                            v716 = InternalUtil.spreadOf();
                            v113 = NewGlobalRef(v716);
                            // goto LABEL_97;
                            // goto LABEL_4;
                        }
                        v394 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v389[1] = v394;
                        if (MethodType.class == 0) {
                            // goto LABEL_472;
                        }
                        v396 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_472;
                        }
                        v370 = env;
                        if (Object.class == 0) {
                            // goto LABEL_476;
                        }
                        v398 = NativeSupport.raw(a1, 3, Object.class, 0, v389, v378);
                        v398[0] = v368;
                        v398[1] = "g";
                        v398[2] = v396;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_472;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_472;
                        }
                        v716 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_472;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_472;
                        }
                        v716 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_472;
                        }
                        v404 = NewGlobalRef(v716);
                        v716 = sub_46EF4360ED20(a1, 8068, v404);
                    }
                    v370 = env;
                    if (Object.class == 0) {
                        // goto LABEL_476;
                    }
                    v406 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Integer.class == 0) {
                        // goto LABEL_472;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_472;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_472;
                    }
                    v410 = Integer.valueOf();
                    v406[0] = v410;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_472;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_472;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_472;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_472;
                    }
                    v414 = Long.valueOf();
                    v406[1] = v414;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_472;
                    }
                    // label LABEL_472:
                    v546 = NativeSupport.exceptionOccurred();
                    // goto LABEL_585;
                }
                v236 = ((int)v546) ^ ((int)0xF4969446C89238BA);
            }
            if (v306 < 2) {
                // goto LABEL_4;
            }
            if (v306 != 3) {
                // goto LABEL_580;
            }
            // goto LABEL_478;
        }
        if (((int)(NativeSupport.raw(8059, v716))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_368;
            }
            if (lookup == 0) {
                // goto LABEL_368;
            }
            v421 = Object.lookup();
            // goto LABEL_368;
            v509 = env;
            v510 = NativeSupport.raw(a1, 3, Class.class, 0);
            v509 = env;
            NativeSupport.raw(a1, v510, 0, MethodHandles.Lookup.class);
            v509 = env;
            NativeSupport.raw(a1, v510, 1, String.class);
            v509 = env;
            NativeSupport.raw(a1, v510, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_368;
            }
            v516 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_368;
            }
            if (wJ.class == 0) {
                // goto LABEL_368;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_368;
            }
            v520 = env;
            if (self.findStatic == 0) {
                v422 = NativeSupport.raw(a1);
                // goto LABEL_369;
            }
            NativeSupport.raw(a1, "a");
            v421.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_368;
            }
            if (Integer.class == 0) {
                // goto LABEL_368;
            }
            v525 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_471;
            }
            v717 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v509 = env;
            if (Class.class == 0) {
                // goto LABEL_469;
            }
            v528 = NativeSupport.raw(a1, 2, Class.class, 0);
            v530 = env;
            NativeSupport.raw(a1, v528, 0, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_368;
            }
            v525 = env;
            if (Long.TYPE == 0) {
                // label LABEL_471:
                v422 = NativeSupport.raw(a1);
                // goto LABEL_369;
            }
            v535 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v528[1] = v535;
            if (MethodType.class == 0) {
                // goto LABEL_368;
            }
            v537 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_368;
            }
            v509 = env;
            v539 = NativeSupport.raw(a1, 3, Object.class, 0, v528, v516);
            v539[0] = v421;
            v539[1] = "g";
            v539[2] = v537;
            if (InternalUtil.class == 0) {
                // goto LABEL_368;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_368;
            }
            v716 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_368;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_368;
            }
            v716 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_368;
            }
            v545 = NewGlobalRef(v716);
            v716 = sub_46EF4360ED20(a1, 8059, v545);
            // goto LABEL_185;
            // label LABEL_469:
            v422 = NativeSupport.raw(a1);
            // goto LABEL_369;
        }
        // label LABEL_185:
        v221 = env;
        if (Object.class == 0) {
            v462 = NativeSupport.raw(a1);
            // label LABEL_404:
            v68 = env;
            if ((NativeSupport.raw(a1, v462, Pl.class)) == 0) {
                // goto LABEL_373;
            }
            // goto LABEL_406;
            // label LABEL_616:
            NativeSupport.raw(a1);
            // goto LABEL_373;
        }
        v222 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_402;
        }
        if (Integer.class == 0) {
            // goto LABEL_402;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_402;
        }
        v226 = Integer.valueOf();
        v222[0] = v226;
        if (NativeSupport.hasException()) {
            // goto LABEL_368;
        }
        // label LABEL_402:
        v462 = NativeSupport.exceptionOccurred();
        // goto LABEL_404;
        v230 = v228.method();
        v222[1] = v230;
        v234 = InternalUtil.invokeSpread();
        v236 = ((int)0) ^ ((int)(v234.intValue()));
        v237 = yt.j ^ 0x4E1BAD3CA3BFDC7C;
        // goto LABEL_217;
        // goto LABEL_368;
        // goto LABEL_402;
        // label LABEL_368:
        v422 = NativeSupport.exceptionOccurred();
        // label LABEL_369:
        v32 = env;
        if (Pl.class == 0) {
            // goto LABEL_372;
        }
        if ((NativeSupport.raw(a1, v422, Pl.class)) == 0) {
            // goto LABEL_373;
        }
        // label LABEL_406:
        if (((int)(NativeSupport.raw(8063, v716))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v476 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v478 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v478[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v478[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v478[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v485 = MethodType.methodType();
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
            v476.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v490 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v490[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v490[1] = Long.TYPE;
            v490[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v499 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v501 = new Object[3];
            v501[0] = v476;
            v501[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v501[2] = v499;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v716 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v716 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v507 = NewGlobalRef(v716);
            v716 = sub_46EF4360ED20(a1, 8063, v507);
        }
        v465 = new Object[3];
        v465[0] = v422;
        v470 = Long.valueOf();
        v465[1] = v470;
        v471 = Long.valueOf();
        v465[2] = v471;
        v80 = InternalUtil.invokeSpread();
        // label LABEL_66:
        if (v80 != 0) {
            Throw();
        } else {
            // label LABEL_580:
            // label LABEL_581:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef421ccc00  ((Ljava/lang/Object;)V)
    // lift confidence: low
    public void i(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v29;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v46;
            long v48;
            long v51;
            long v57;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v80;
            long v82;
            long v89;
            long v94;
            long v103;
            long v105;
            long v111;
            int v119;
            int v120;
            long v126;
            long v128;
            long v135;
            long v143;
            long v153;
            long v155;
            long v161;
            long v163;
            long v168;
            long v169;
            long v184;
            long v185;
            long v188;
            long v189;
            long v205;

        if (wJ.class == 0) {
            // goto LABEL_4;
        }
        if (wJ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = wJ.a ^ 0x52364000DD76;
        if (((int)(NativeSupport.raw(8045, v184))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v46 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v48 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v48[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v48[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v57 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v185 = v46.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v60 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v71 = new Object[3];
            v71[0] = v46;
            v71[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v71[2] = v69;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v184 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v184 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v77 = NewGlobalRef(v184);
            v184 = sub_46EF4360ED20(a1, 8045, v77);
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
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (wJ.class == 0) {
            // goto LABEL_4;
        }
        if (self.R == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Map.class == 0) {
            // goto LABEL_4;
        }
        if (self.remove == 0) {
            // goto LABEL_4;
        }
        if (self.R == 0) {
            // label LABEL_165:
            // label LABEL_166:
            // goto LABEL_4;
        }
        v189 = self.R.remove(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (G1.class == 0) {
            // goto LABEL_29;
        }
        if (G1.class == 0) {
            // goto LABEL_29;
        }
        v28 = env;
        v188 = NativeSupport.raw(a1, G1.class, G1.b, arg0);
        if (((int)v188) == 0) {
            // goto LABEL_4;
        }
        if (yt.class == 0) {
            // goto LABEL_4;
        }
        if (yt.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yt.j != 0) {
            v188 = 0;
            v189 = yt.j.length;
            if (yt.j.length <= 0) {
                // goto LABEL_4;
            }
            while (1) {
                v189 = 0;
                if (yt.j == 0) {
                    break;
                }
                if ((((int)v189) >= yt.j.length) || (((int)v189) < 0)) {
                    // goto LABEL_166;
                }
                if (((int)(NativeSupport.raw(8048, v184))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v126 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v128 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v128[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v128[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v128[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v135 = MethodType.methodType();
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
                    v205 = v126.findStatic();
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
                    v143 = new Class[5];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v143[0] = Object.class;
                    v143[1] = Object.class;
                    v143[2] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v143[3] = Long.TYPE;
                    v143[4] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v153 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v155 = new Object[3];
                    v155[0] = v126;
                    v155[1] = "\u00f6";
                    v155[2] = v153;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v184 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v184 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v161 = NewGlobalRef(v184);
                    v184 = sub_46EF4360ED20(a1, 8048, v161);
                }
                v163 = new Object[5];
                v163[0] = self.Z;
                v163[1] = arg0;
                v163[2] = yt.j[0];
                v168 = Long.valueOf();
                v163[3] = v168;
                v169 = Long.valueOf();
                v163[4] = v169;
                InternalUtil.invokeSpread();
                if (0 >= 0xFF) {
                } else {
                    v119 = 0 + 1;
                }
                v188 = 0 + 1;
                v189 = yt.j.length;
                v120 = 0 + 1;
                if (yt.j.length != (0 + 1)) {
                    continue;
                }
                // goto LABEL_4;
            }
        }
        // goto LABEL_165;
        // label LABEL_29:
        v29 = NativeSupport.exceptionOccurred();
        // goto LABEL_30;
        v29 = NativeSupport.raw(a1);
        // label LABEL_30:
        v32 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_74;
        }
        if ((NativeSupport.raw(a1, v29, Pl.class)) == 0) {
            // label LABEL_74:
            Throw(v29);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(8046, v184))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v80 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v82 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v82[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v82[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v82[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v89 = MethodType.methodType();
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
            v80.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v94 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v94[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v94[1] = Long.TYPE;
            v94[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v103 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v105 = new Object[3];
            v105[0] = v80;
            v105[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v105[2] = v103;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v184 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v184 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v111 = NewGlobalRef(v184);
            v184 = sub_46EF4360ED20(a1, 8046, v111);
        }
        v34 = new Object[3];
        v34[0] = v29;
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        v44 = InternalUtil.invokeSpread();
        if (v44 != 0) {
            Throw();
            // goto LABEL_4;
        }
        // goto LABEL_165;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef421ced70  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean l(Object arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v28;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v44;
            long v46;
            long v53;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v78;
            long v80;
            long v87;
            long v89;
            long v94;
            long v95;
            long v100;
            long v102;
            long v106;
            long v107;
            long v111;
            long v116;
            long v117;
            long v121;
            long v122;
            long v125;
            long v127;
            long v134;
            long v139;
            long v148;
            long v150;
            long v156;
            long v158;
            long v161;
            long v167;
            long v172;
            long v176;
            long v177;
            long v178;

        v8 = wJ.a ^ 0x2ABB03F0E5C9;
        if (((int)(NativeSupport.raw(8050, v176))) == 0) {
            v44 = Object.lookup();
            return false;
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v53 = MethodType.methodType();
            v177 = v44.findStatic();
            return false;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = "m";
            v69[2] = v67;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 8050, v75);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v24 = env;
        if (G1.R == 0) {
            v25 = NativeSupport.raw(a1);
            // label LABEL_20:
            v28 = env;
            if (Pl.class == 0) {
                // goto LABEL_103;
            }
            if ((NativeSupport.raw(a1, v25, Pl.class)) == 0) {
                // goto LABEL_104;
            }
            if (((int)(NativeSupport.raw(8052, v176))) != 0) {
                // label LABEL_23:
                v30 = env;
                v31 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
                v31[0] = v25;
                if (Long.class == 0) {
                    // goto LABEL_65;
                }
                if (Long.class == 0) {
                    // goto LABEL_65;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_65;
                }
                v37 = Long.valueOf();
                v31[1] = v37;
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                v38 = Long.valueOf();
                v31[2] = v38;
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_65;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_65;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_65;
                }
                v42 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (v42 != 0) {
                    Throw();
                    // label LABEL_65:
                    v78 = NativeSupport.exceptionOccurred();
                    // goto LABEL_88;
                }
                v158 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_65;
                v78 = NativeSupport.raw(a1);
                // label LABEL_88:
                v28 = env;
                if ((NativeSupport.raw(a1, v78, Pl.class)) != 0) {
                    // label LABEL_91:
                    if (((int)(NativeSupport.raw(8054, v176))) == 0) {
                        v125 = Object.lookup();
                        return false;
                        v127 = new Class[3];
                        v127[0] = MethodHandles.Lookup.class;
                        v127[1] = String.class;
                        v127[2] = MethodType.class;
                        v134 = MethodType.methodType();
                        return false;
                        v125.findStatic();
                        return false;
                        v139 = new Class[3];
                        v139[0] = Object.class;
                        v139[1] = Long.TYPE;
                        v139[2] = Long.TYPE;
                        v148 = MethodType.methodType();
                        v150 = new Object[3];
                        v150[0] = v125;
                        v150[1] = "m";
                        v150[2] = v148;
                        v176 = InternalUtil.invokeMethodHandle();
                        v176 = InternalUtil.spreadOf();
                        v156 = NewGlobalRef(v176);
                        v176 = sub_46EF4360ED20(a1, 8054, v156);
                    }
                    v111 = new Object[3];
                    v111[0] = v78;
                    v116 = Long.valueOf();
                    v111[1] = v116;
                    v117 = Long.valueOf();
                    v111[2] = v117;
                    v121 = InternalUtil.invokeSpread();
                    if (v121 == 0) {
                        return false;
                    }
                    v122 = env;
                    // label LABEL_105:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_104:
                v122 = env;
                // goto LABEL_105;
                // label LABEL_103:
                NativeSupport.raw(a1);
                // goto LABEL_104;
                // label LABEL_87:
                v78 = NativeSupport.raw(a1);
                // goto LABEL_88;
            }
            if (Object.class == 0) {
                // goto LABEL_65;
            }
            if (lookup == 0) {
                // goto LABEL_65;
            }
            v77 = Object.lookup();
            // goto LABEL_65;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_87;
            }
            v80 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v30 = env;
            if (String.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v80, 1, String.class);
            v30 = env;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v80, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_65;
            }
            v87 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
            // goto LABEL_65;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_65;
            }
            v89 = env;
            if (self.findStatic == 0) {
                v78 = NativeSupport.raw(a1);
                // goto LABEL_88;
            }
            v172 = NativeSupport.raw(a1, aBxes);
            v77.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_104;
            }
            v94 = env;
            v95 = NativeSupport.raw(a1, 3, Class.class, 0, v172, v87);
            v94 = env;
            NativeSupport.raw(a1, v95, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            v100 = env;
            if (Long.TYPE == 0) {
                v107 = NativeSupport.raw(a1);
                // goto LABEL_150;
            }
            v102 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v95[1] = v102;
            v95[2] = Long.TYPE;
            // label LABEL_86:
            // label LABEL_150:
            if ((v107 instanceof Pl) == 0) {
                v122 = env;
                // goto LABEL_105;
            }
            // goto LABEL_91;
            v94 = env;
            v161 = NativeSupport.raw(a1, 3, Object.class, 0, v95);
            v161[0] = v77;
            v161[1] = "m";
            v161[2] = v106;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 8052, v167);
            // goto LABEL_23;
            // goto LABEL_86;
            v107 = NativeSupport.raw(a1);
            // goto LABEL_150;
        }
        v178 = NativeSupport.raw(a1, G1.class, G1.R, v107);
        return false;
        v25 = NativeSupport.exceptionOccurred();
        // goto LABEL_20;
    }

    // native EA: 0x46ef421d0a60  (()Z)
    // lift confidence: low
    public boolean y() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            long v24;
            long v27;
            long v29;
            long v30;
            long v36;
            long v37;
            long v41;
            long v43;
            long v45;
            long v52;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v77;
            long v79;
            long v86;
            long v88;
            long v93;
            long v94;
            long v99;
            long v101;
            long v105;
            long v106;
            long v110;
            long v115;
            long v116;
            long v120;
            long v121;
            long v124;
            long v126;
            long v133;
            long v138;
            long v147;
            long v149;
            long v155;
            long v157;
            long v160;
            long v166;
            long v171;
            long v175;
            long v176;
            long v177;

        v7 = wJ.a ^ 0x492EA7060C39;
        if (((int)(NativeSupport.raw(8056, v175))) == 0) {
            v43 = Object.lookup();
            return false;
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v52 = MethodType.methodType();
            v176 = v43.findStatic();
            return false;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v43;
            v68[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v68[2] = v66;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 8056, v74);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v23 = env;
        if (G1.R == 0) {
            v24 = NativeSupport.raw(a1);
            // label LABEL_20:
            v27 = env;
            if (Pl.class == 0) {
                // goto LABEL_103;
            }
            if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                // goto LABEL_104;
            }
            if (((int)(NativeSupport.raw(8058, v175))) != 0) {
                // label LABEL_23:
                v29 = env;
                v30 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
                v30[0] = v24;
                if (Long.class == 0) {
                    // goto LABEL_65;
                }
                if (Long.class == 0) {
                    // goto LABEL_65;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_65;
                }
                v36 = Long.valueOf();
                v30[1] = v36;
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                v37 = Long.valueOf();
                v30[2] = v37;
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_65;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_65;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_65;
                }
                v41 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (v41 != 0) {
                    Throw();
                    // label LABEL_65:
                    v77 = NativeSupport.exceptionOccurred();
                    // goto LABEL_88;
                }
                v157 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_65;
                v77 = NativeSupport.raw(a1);
                // label LABEL_88:
                v27 = env;
                if ((NativeSupport.raw(a1, v77, Pl.class)) != 0) {
                    // label LABEL_91:
                    if (((int)(NativeSupport.raw(8060, v175))) == 0) {
                        v124 = Object.lookup();
                        return false;
                        v126 = new Class[3];
                        v126[0] = MethodHandles.Lookup.class;
                        v126[1] = String.class;
                        v126[2] = MethodType.class;
                        v133 = MethodType.methodType();
                        return false;
                        v124.findStatic();
                        return false;
                        v138 = new Class[3];
                        v138[0] = Object.class;
                        v138[1] = Long.TYPE;
                        v138[2] = Long.TYPE;
                        v147 = MethodType.methodType();
                        v149 = new Object[3];
                        v149[0] = v124;
                        v149[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                        v149[2] = v147;
                        v175 = InternalUtil.invokeMethodHandle();
                        v175 = InternalUtil.spreadOf();
                        v155 = NewGlobalRef(v175);
                        v175 = sub_46EF4360ED20(a1, 8060, v155);
                    }
                    v110 = new Object[3];
                    v110[0] = v77;
                    v115 = Long.valueOf();
                    v110[1] = v115;
                    v116 = Long.valueOf();
                    v110[2] = v116;
                    v120 = InternalUtil.invokeSpread();
                    if (v120 == 0) {
                        return false;
                    }
                    v121 = env;
                    // label LABEL_105:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_104:
                v121 = env;
                // goto LABEL_105;
                // label LABEL_103:
                NativeSupport.raw(a1);
                // goto LABEL_104;
                // label LABEL_87:
                v77 = NativeSupport.raw(a1);
                // goto LABEL_88;
            }
            if (Object.class == 0) {
                // goto LABEL_65;
            }
            if (lookup == 0) {
                // goto LABEL_65;
            }
            v76 = Object.lookup();
            // goto LABEL_65;
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_87;
            }
            v79 = NativeSupport.raw(a1, 3, Class.class, 0);
            v29 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
            v29 = env;
            if (String.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v79, 1, String.class);
            v29 = env;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v79, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_65;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
            // goto LABEL_65;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_65;
            }
            v88 = env;
            if (self.findStatic == 0) {
                v77 = NativeSupport.raw(a1);
                // goto LABEL_88;
            }
            v171 = NativeSupport.raw(a1, aBxes);
            v76.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_104;
            }
            v93 = env;
            v94 = NativeSupport.raw(a1, 3, Class.class, 0, v171, v86);
            v93 = env;
            NativeSupport.raw(a1, v94, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            v99 = env;
            if (Long.TYPE == 0) {
                v106 = NativeSupport.raw(a1);
                // goto LABEL_150;
            }
            v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v94[1] = v101;
            v94[2] = Long.TYPE;
            // label LABEL_86:
            // label LABEL_150:
            if ((v106 instanceof Pl) == 0) {
                v121 = env;
                // goto LABEL_105;
            }
            // goto LABEL_91;
            v93 = env;
            v160 = NativeSupport.raw(a1, 3, Object.class, 0, v94);
            v160[0] = v76;
            v160[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v160[2] = v105;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v166 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 8058, v166);
            // goto LABEL_23;
            // goto LABEL_86;
            v106 = NativeSupport.raw(a1);
            // goto LABEL_150;
        }
        v177 = NativeSupport.raw(a1, G1.class, G1.R, v106);
        return false;
        v24 = NativeSupport.exceptionOccurred();
        // goto LABEL_20;
    }

    // native EA: 0x46ef421d2750  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean b(Object arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v38;
            long v39;
            long v42;
            long v44;
            long v46;
            long v53;
            long v58;
            long v67;
            long v69;
            long v75;
            long v79;
            long v81;
            long v88;
            long v93;
            long v99;
            long v102;
            long v104;
            long v110;
            long v112;
            long v114;
            long v120;
            long v125;
            long v131;
            long v134;
            long v136;
            long v140;
            long v144;
            long v145;
            long v148;
            long v151;
            long v152;
            long v158;
            long v159;
            long v163;
            byte v164;
            long v166;
            long v167;
            long v171;
            long v174;
            long v178;
            long v180;
            long v185;
            long v186;
            long v191;
            long v193;
            long v196;
            long v197;
            long v200;
            long v205;
            long v206;
            long v210;
            long v211;
            long v214;
            long v216;
            long v223;
            long v228;
            long v237;
            long v239;
            long v249;
            long v251;
            long v257;
            long v265;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;

        v8 = wJ.a ^ 0x2E46449F2099;
        if (((int)(NativeSupport.raw(8061, v269))) == 0) {
            v79 = Object.lookup();
            return false;
            v81 = new Class[3];
            v81[0] = MethodHandles.Lookup.class;
            v81[1] = String.class;
            v81[2] = MethodType.class;
            v88 = MethodType.methodType();
            v273 = v79.findStatic();
            return false;
            v93 = new Class[2];
            v99 = GetStaticObjectField(Long.class);
            v93[0] = v99;
            v93[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v79;
            v104[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v104[2] = v102;
            v269 = InternalUtil.invokeMethodHandle();
            v269 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v269);
            v269 = sub_46EF4360ED20(a1, 8061, v110);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8062, v269))) == 0) {
            v112 = Object.lookup();
            return false;
            v114 = new Class[3];
            v114[0] = MethodHandles.Lookup.class;
            v114[1] = String.class;
            v114[2] = MethodType.class;
            v120 = MethodType.methodType();
            return false;
            v274 = v112.findStatic();
            return false;
            v125 = new Class[2];
            v131 = GetStaticObjectField(Long.class);
            v125[0] = v131;
            v125[1] = Long.TYPE;
            v134 = MethodType.methodType();
            v136 = new Object[3];
            v136[0] = v112;
            v136[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v136[2] = v134;
            v269 = InternalUtil.invokeMethodHandle();
            v269 = InternalUtil.spreadOf();
            v140 = NewGlobalRef(v269);
            v269 = sub_46EF4360ED20(a1, 8062, v140);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v20 != 0) {
            // label LABEL_26:
            if (CEb.class == 0) {
                // goto LABEL_30;
            }
            if (CEb.class == 0) {
                // goto LABEL_30;
            }
            v38 = env;
            v272 = NativeSupport.raw(a1, CEb.class, CEb.I);
            if (NativeSupport.hasException()) {
                // goto LABEL_30;
            }
            if (dh.class == 0) {
                // goto LABEL_30;
            }
            if (self.w == 0) {
                // goto LABEL_30;
            }
            if (v32 != 0) {
                v270 = v32.w(arg0);
                return false;
                // goto LABEL_30;
            }
            v38 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_30:
            v39 = NativeSupport.exceptionOccurred();
            // goto LABEL_31;
            v39 = NativeSupport.raw(a1);
            // label LABEL_31:
            v42 = env;
            if ((NativeSupport.raw(a1, v39, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(8069, v269))) != 0) {
                    // goto LABEL_178;
                }
                v44 = Object.lookup();
                return false;
                v46 = new Class[3];
                v46[0] = MethodHandles.Lookup.class;
                v46[1] = String.class;
                v46[2] = MethodType.class;
                v53 = MethodType.methodType();
                return false;
                v44.findStatic();
                return false;
                v58 = new Class[3];
                v58[0] = Object.class;
                v58[1] = Long.TYPE;
                v58[2] = Long.TYPE;
                v67 = MethodType.methodType();
                v69 = new Object[3];
                v69[0] = v44;
                v69[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v69[2] = v67;
                v269 = InternalUtil.invokeMethodHandle();
                v269 = InternalUtil.spreadOf();
                v75 = NewGlobalRef(v269);
                // goto LABEL_220;
            }
            // label LABEL_190:
            v211 = env;
            // goto LABEL_191;
            // label LABEL_189:
            NativeSupport.raw(a1);
            // goto LABEL_190;
        }
        if (CEb.class == 0) {
            // goto LABEL_118;
        }
        if (CEb.class == 0) {
            // goto LABEL_118;
        }
        v144 = env;
        v271 = NativeSupport.raw(a1, CEb.class, CEb.I);
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (dh.class == 0) {
            // goto LABEL_118;
        }
        if (self.Y == 0) {
            // goto LABEL_118;
        }
        if (v39 != 0) {
            v270 = v39.Y(v271);
            if (v270 == 0) {
                return false;
            }
            // goto LABEL_26;
            // goto LABEL_118;
        }
        v144 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_118:
        v145 = NativeSupport.exceptionOccurred();
        // goto LABEL_119;
        v145 = NativeSupport.raw(a1);
        // label LABEL_119:
        v148 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v145, Pl.class)) == 0) {
                v164 = v145 instanceof Pl;
                // label LABEL_175:
                if (v164 == 0) {
                    // goto LABEL_190;
                }
                // label LABEL_177:
                if (((int)(NativeSupport.raw(8067, v269))) == 0) {
                    v214 = Object.lookup();
                    return false;
                    v216 = new Class[3];
                    v216[0] = MethodHandles.Lookup.class;
                    v216[1] = String.class;
                    v216[2] = MethodType.class;
                    v223 = MethodType.methodType();
                    return false;
                    v214.findStatic();
                    return false;
                    v228 = new Class[3];
                    v228[0] = Object.class;
                    v228[1] = Long.TYPE;
                    v228[2] = Long.TYPE;
                    v237 = MethodType.methodType();
                    v239 = new Object[3];
                    v239[0] = v214;
                    v239[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v239[2] = v237;
                    v269 = InternalUtil.invokeMethodHandle();
                    v269 = InternalUtil.spreadOf();
                    v75 = NewGlobalRef(v269);
                    // label LABEL_220:
                    v269 = sub_46EF4360ED20(a1, 8067, v75);
                }
                // label LABEL_178:
                v200 = new Object[3];
                v200[0] = v145;
                v205 = Long.valueOf();
                v200[1] = v205;
                v206 = Long.valueOf();
                v200[2] = v206;
                v210 = InternalUtil.invokeSpread();
                if (v210 == 0) {
                    return false;
                }
                v211 = env;
                // label LABEL_191:
                NativeSupport.raw(a1);
                return false;
            }
            if (((int)(NativeSupport.raw(8064, v269))) != 0) {
                // label LABEL_122:
                v151 = env;
                v152 = NativeSupport.raw(a1, 3, Object.class, 0, v22);
                v152[0] = v145;
                v158 = Long.valueOf();
                v152[1] = v158;
                v159 = Long.valueOf();
                v152[2] = v159;
                v163 = InternalUtil.invokeSpread();
                if (v163 != 0) {
                    Throw();
                } else {
                    v249 = env;
                    if (NullPointerException.class == 0) {
                        v167 = NativeSupport.raw(a1);
                        // goto LABEL_173;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_141;
                // goto LABEL_172;
            }
            // label LABEL_141:
            v167 = NativeSupport.exceptionOccurred();
            // label LABEL_173:
            v42 = env;
            if (Pl.class == 0) {
                // goto LABEL_189;
            }
            v164 = NativeSupport.raw(a1, v167, Pl.class);
            // goto LABEL_175;
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_172;
            }
            v171 = NativeSupport.raw(a1, 3, Class.class, 0);
            v151 = env;
            // label LABEL_172:
            v167 = NativeSupport.raw(a1);
            // goto LABEL_173;
            NativeSupport.raw(a1, v171, 2, v174);
            if (methodType == 0) {
                // goto LABEL_141;
            }
            v178 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            // goto LABEL_141;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_141;
            }
            v180 = env;
            if (self.findStatic == 0) {
                v167 = NativeSupport.raw(a1);
                // goto LABEL_173;
            }
            v265 = NativeSupport.raw(a1, aBxes);
            v166.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            v185 = env;
            v186 = NativeSupport.raw(a1, 3, Class.class, 0, v265, v178, MethodHandles.Lookup.class);
            v185 = env;
            NativeSupport.raw(a1, v186, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_171;
            }
            v191 = env;
            if (Long.TYPE == 0) {
                v197 = NativeSupport.raw(a1);
                // goto LABEL_244;
            }
            v193 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v186[1] = v193;
            v186[2] = Long.TYPE;
            // label LABEL_171:
            // label LABEL_244:
            if ((v197 instanceof Pl) == 0) {
                v211 = env;
                // goto LABEL_191;
            }
            // goto LABEL_177;
            v185 = env;
            v251 = NativeSupport.raw(a1, 3, Object.class, 0, v186);
            v251[0] = v166;
            v251[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v251[2] = v196;
            v269 = InternalUtil.invokeMethodHandle();
            v269 = InternalUtil.spreadOf();
            v257 = NewGlobalRef(v269);
            v269 = sub_46EF4360ED20(a1, 8064, v257);
            // goto LABEL_122;
            // goto LABEL_171;
            v197 = NativeSupport.raw(a1);
            // goto LABEL_244;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_190;
    }

    // native EA: 0x46ef421d55c0  ((Ljava/lang/Object;)La/IR;)
    // lift confidence: low
    public IR K(Object arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticLongMethodA x1, CallVoidMethodA x2, ExceptionCheck x396, ExceptionClear x195, ExceptionOccurred x260, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x93, IsInstanceOf x313, IsSameObject x1, NewGlobalRef x40, NewIntArray x1, NewObjectArray x160, NewStringUTF x80, SetObjectArrayElement x444, Throw x7, ThrowNew x10
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef421f0f70  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean D(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v24;
            long v30;
            long v31;
            long v35;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v57;
            long v58;
            long v62;
            long v65;
            long v67;
            long v74;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v99;
            long v101;
            long v108;
            long v112;
            long v115;
            long v119;
            long v122;
            long v125;
            long v127;
            long v133;
            long v136;
            long v138;
            long v139;
            long v145;
            long v146;
            long v150;
            long v152;
            long v153;
            long v155;
            long v158;
            long v162;
            long v164;
            long v170;
            long v171;
            long v176;
            long v178;
            long v181;
            long v182;
            long v184;
            long v185;
            long v187;
            long v191;
            long v192;
            long v196;
            long v198;
            long v204;
            long v205;
            long v209;
            long v212;
            long v217;
            long v218;
            long v222;
            long v223;
            long v226;
            long v228;
            long v235;
            long v240;
            long v249;
            long v251;
            long v257;
            long v261;
            long v262;
            long v264;
            long v265;
            long v267;
            long v271;
            long v272;
            long v276;
            long v283;
            long v285;
            long v289;
            long v294;
            long v295;
            long v299;
            long v301;
            long v307;
            long v309;
            long v310;
            long v316;
            long v320;
            long v323;
            long v324;
            long v328;
            long v331;
            long v334;
            long v336;
            long v342;
            long v344;
            long v350;
            long v354;
            long v356;
            long v359;
            long v363;
            long v371;
            long v378;
            long v381;
            long v383;
            long v389;
            long v393;
            long v394;
            long v400;
            long v401;
            long v405;
            long v407;
            long v408;
            long v410;
            long v417;
            long v419;
            long v425;
            long v426;
            long v431;
            long v433;
            long v436;
            long v437;
            long v441;
            long v443;
            long v450;
            long v455;
            long v464;
            long v466;
            long v473;
            long v474;
            long v477;
            long v478;
            long v485;
            long v489;
            long v495;
            long v496;
            long v500;
            long v502;
            long v508;
            long v510;
            long v516;
            long v521;
            long v526;
            long v527;
            long v531;
            long v533;
            long v535;
            long v538;
            long v541;
            long v544;
            long v545;
            long v546;
            long v548;

        v9 = wJ.a ^ 0x6B32DBE2CA7;
        if (((int)(NativeSupport.raw(8084, v544))) == 0) {
            v65 = Object.lookup();
            return false;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            v548 = v65.findStatic();
            return false;
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v65;
            v90[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v90[2] = v88;
            v544 = InternalUtil.invokeMethodHandle();
            v544 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 8084, v96);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8086, v544))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_85;
            }
            if (lookup == 0) {
                // goto LABEL_85;
            }
            v98 = Object.lookup();
            // goto LABEL_85;
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_110;
            }
            v101 = NativeSupport.raw(a1, 3, Class.class, 0);
            v23 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
            v23 = env;
            if (String.class == 0) {
                // goto LABEL_110;
            }
            NativeSupport.raw(a1, v101, 1, String.class);
            v23 = env;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            NativeSupport.raw(a1, v101, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_85;
            }
            v108 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (wJ.class == 0) {
                // goto LABEL_85;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_85;
            }
            v112 = env;
            if (self.findStatic == 0) {
                v99 = NativeSupport.raw(a1);
                // goto LABEL_111;
            }
            v526 = NativeSupport.raw(a1, aBxes);
            v545 = v98.findStatic();
            // goto LABEL_85;
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_110;
            }
            v115 = NativeSupport.raw(a1, 2, Class.class, 0, v526, v108);
            if (Long.class == 0) {
                // goto LABEL_85;
            }
            v119 = env;
            if (Long.TYPE == 0) {
                v99 = NativeSupport.raw(a1);
                // goto LABEL_111;
            }
            v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v115[0] = v122;
            v115[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_85;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v23 = env;
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            v127 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
            v127[0] = v98;
            v127[1] = "\u00ff";
            v127[2] = v125;
            // label LABEL_85:
            v99 = NativeSupport.exceptionOccurred();
            // label LABEL_111:
            v136 = env;
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                // goto LABEL_425;
            }
            // goto LABEL_113;
            v133 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 8086, v133);
        }
        v23 = env;
        v24 = NativeSupport.raw(a1, 2, Object.class, 0, v11);
        v30 = Long.valueOf();
        v24[0] = v30;
        v31 = Long.valueOf();
        v24[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // goto LABEL_28;
        }
        if (((int)(NativeSupport.raw(8088, v544))) != 0) {
            // label LABEL_152:
            v184 = env;
            if (Object.class == 0) {
                v272 = NativeSupport.raw(a1);
                // label LABEL_241:
                v267 = env;
                if ((NativeSupport.raw(a1, v272, Pl.class)) == 0) {
                    if ((v272 instanceof Pl) == 0) {
                        // goto LABEL_425;
                    }
                    // label LABEL_180:
                    // goto LABEL_181;
                }
                // label LABEL_113:
                if (((int)(NativeSupport.raw(8091, v544))) != 0) {
                    // goto LABEL_114;
                }
                if (Object.class == 0) {
                    // goto LABEL_130;
                }
                if (lookup == 0) {
                    // goto LABEL_130;
                }
                v152 = Object.lookup();
                // goto LABEL_130;
                v138 = env;
                if (Class.class == 0) {
                    // goto LABEL_177;
                }
                v155 = NativeSupport.raw(a1, 3, Class.class, 0);
                v138 = env;
                // label LABEL_177:
                v153 = NativeSupport.raw(a1);
                // goto LABEL_178;
                NativeSupport.raw(a1, v155, 2, v158);
                if (methodType == 0) {
                    // goto LABEL_130;
                }
                v162 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                // goto LABEL_130;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_130;
                }
                v164 = env;
                if (self.findStatic == 0) {
                    v153 = NativeSupport.raw(a1);
                    // goto LABEL_178;
                }
                v527 = NativeSupport.raw(a1, aBxes);
                v152.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                if (Pl.class == 0) {
                    // label LABEL_379:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_380;
                }
                v170 = env;
                v171 = NativeSupport.raw(a1, 3, Class.class, 0, v527, v162);
                v170 = env;
                NativeSupport.raw(a1, v171, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_149;
                }
                v176 = env;
                if (Long.TYPE == 0) {
                    v182 = NativeSupport.raw(a1);
                    // goto LABEL_308;
                }
                v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v171[1] = v178;
                v171[2] = Long.TYPE;
                // label LABEL_149:
                // label LABEL_308:
                if ((v182 instanceof Pl) == 0) {
                    // goto LABEL_465;
                }
                // label LABEL_181:
                if (((int)(NativeSupport.raw(8097, v544))) != 0) {
                    // goto LABEL_182;
                }
                v226 = Object.lookup();
                return false;
                v228 = new Class[3];
                v228[0] = MethodHandles.Lookup.class;
                v228[1] = String.class;
                v228[2] = MethodType.class;
                v235 = MethodType.methodType();
                return false;
                v226.findStatic();
                return false;
                v240 = new Class[3];
                v240[0] = Object.class;
                v240[1] = Long.TYPE;
                v240[2] = Long.TYPE;
                v249 = MethodType.methodType();
                v251 = new Object[3];
                v251[0] = v226;
                v251[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v251[2] = v249;
                v544 = InternalUtil.invokeMethodHandle();
                v544 = InternalUtil.spreadOf();
                v257 = NewGlobalRef(v544);
                // goto LABEL_221;
                v170 = env;
                v344 = NativeSupport.raw(a1, 3, Object.class, 0, v171);
                v344[0] = v152;
                v344[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v344[2] = v181;
                v544 = InternalUtil.invokeMethodHandle();
                v544 = InternalUtil.spreadOf();
                v350 = NewGlobalRef(v544);
                v544 = sub_46EF4360ED20(a1, 8091, v350);
                // label LABEL_114:
                v138 = env;
                v139 = NativeSupport.raw(a1, 3, Object.class, 0);
                v139[0] = v182;
                v145 = Long.valueOf();
                v139[1] = v145;
                v146 = Long.valueOf();
                v139[2] = v146;
                v150 = InternalUtil.invokeSpread();
                if (v150 != 0) {
                    Throw();
                } else {
                    v271 = env;
                    if (NullPointerException.class == 0) {
                        v153 = NativeSupport.raw(a1);
                        // goto LABEL_178;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_130;
                // goto LABEL_177;
                // goto LABEL_149;
                v182 = NativeSupport.raw(a1);
                // goto LABEL_308;
                // label LABEL_245:
                NativeSupport.raw(a1);
                // label LABEL_380:
                // goto LABEL_425;
            }
            v185 = NativeSupport.raw(a1, 3, Object.class, 0, v24);
            v185[0] = v150;
            // label LABEL_239:
            v272 = NativeSupport.exceptionOccurred();
            // goto LABEL_241;
            v191 = v187.method();
            v185[1] = v191;
            v192 = InternalUtil.class.method();
            v185[2] = v192;
            v196 = InternalUtil.invokeSpread();
            if (v196 == 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(8095, v544))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_420;
                }
                if (lookup == 0) {
                    // goto LABEL_420;
                }
                v473 = Object.lookup();
                // goto LABEL_420;
                v477 = env;
                if (Class.class == 0) {
                    // goto LABEL_452;
                }
                v478 = NativeSupport.raw(a1, 3, Class.class, 0);
                v477 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_452;
                }
                NativeSupport.raw(a1, v478, 0, MethodHandles.Lookup.class);
                v477 = env;
                if (String.class == 0) {
                    // goto LABEL_452;
                }
                NativeSupport.raw(a1, v478, 1, String.class);
                v477 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_452;
                }
                NativeSupport.raw(a1, v478, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_420;
                }
                v485 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_420;
                }
                if (wJ.class == 0) {
                    // goto LABEL_420;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_420;
                }
                v489 = env;
                if (self.findStatic == 0) {
                    v474 = NativeSupport.raw(a1);
                    // goto LABEL_421;
                }
                v538 = NativeSupport.raw(a1, aBxes);
                v473.findStatic();
                // goto LABEL_420;
                v477 = env;
                if (Class.class == 0) {
                    // goto LABEL_452;
                }
                v545 = NativeSupport.raw(a1, 2, Class.class, 0, v538, v485);
                if (Long.class == 0) {
                    // goto LABEL_420;
                }
                v495 = env;
                if (Long.TYPE == 0) {
                    v474 = NativeSupport.raw(a1);
                    // goto LABEL_421;
                }
                v496 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v545[0] = v496;
                v545[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_420;
                }
                v500 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_420;
                }
                v477 = env;
                if (Object.class == 0) {
                    // label LABEL_452:
                    v474 = NativeSupport.raw(a1);
                    // goto LABEL_421;
                }
                v502 = NativeSupport.raw(a1, 3, Object.class, 0, v545);
                v502[0] = v473;
                v502[1] = "\u00ff";
                v502[2] = v500;
                if (InternalUtil.class == 0) {
                    // goto LABEL_420;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_420;
                }
                v544 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_420;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_420;
                }
                v544 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_420;
                }
                v508 = NewGlobalRef(v544);
                v544 = sub_46EF4360ED20(a1, 8095, v508);
            }
            v138 = env;
            v198 = NativeSupport.raw(a1, 2, Object.class, 0, v185);
            v204 = Long.valueOf();
            v198[0] = v204;
            v205 = Long.valueOf();
            v198[1] = v205;
            v209 = InternalUtil.invokeSpread();
            // label LABEL_28:
            if (((int)(NativeSupport.raw(8098, v544))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_225;
                }
                if (lookup == 0) {
                    // goto LABEL_225;
                }
                v261 = Object.lookup();
                // goto LABEL_225;
                v37 = env;
                if (Class.class == 0) {
                    // goto LABEL_339;
                }
                v276 = NativeSupport.raw(a1, 3, Class.class, 0);
                v37 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_339;
                }
                NativeSupport.raw(a1, v276, 0, MethodHandles.Lookup.class);
                v37 = env;
                if (String.class == 0) {
                    // goto LABEL_339;
                }
                NativeSupport.raw(a1, v276, 1, String.class);
                v37 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_339;
                }
                NativeSupport.raw(a1, v276, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_225;
                }
                v283 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_225;
                }
                // goto LABEL_225;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_225;
                }
                v285 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_414;
                }
                v531 = NativeSupport.raw(a1, aBxes);
                v261.findStatic();
                // goto LABEL_225;
                v37 = env;
                if (Class.class == 0) {
                    // goto LABEL_339;
                }
                v289 = NativeSupport.raw(a1, 3, Class.class, 0, v531, v283);
                v37 = env;
                if (Object.class == 0) {
                    // goto LABEL_339;
                }
                NativeSupport.raw(a1, v289, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_225;
                }
                v294 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_451:
                    v262 = NativeSupport.raw(a1);
                    // label LABEL_340:
                    v136 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_424;
                    }
                    if ((NativeSupport.raw(a1, v262, Pl.class)) == 0) {
                        // goto LABEL_425;
                    }
                    if (((int)(NativeSupport.raw(8102, v544))) != 0) {
                        // label LABEL_343:
                        v393 = env;
                        v394 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v394[0] = v262;
                        if (Long.class == 0) {
                            // goto LABEL_359;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_359;
                        }
                        v400 = Long.valueOf();
                        v394[1] = v400;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_359;
                        }
                        v401 = Long.valueOf();
                        v394[2] = v401;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_359;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_359;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_359;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_359;
                        }
                        v405 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_359;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_359;
                        }
                        if (v405 == 0) {
                            // goto LABEL_473;
                        }
                        Throw();
                        // label LABEL_359:
                        v408 = NativeSupport.exceptionOccurred();
                        // goto LABEL_382;
                        // label LABEL_381:
                        v408 = NativeSupport.raw(a1);
                        // goto LABEL_382;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_359;
                    }
                    if (lookup == 0) {
                        // goto LABEL_359;
                    }
                    v407 = Object.lookup();
                    // goto LABEL_359;
                    v393 = env;
                    if (Class.class == 0) {
                        // goto LABEL_381;
                    }
                    v410 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v393 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_381;
                    }
                    NativeSupport.raw(a1, v410, 0, MethodHandles.Lookup.class);
                    v393 = env;
                    if (String.class == 0) {
                        // goto LABEL_381;
                    }
                    NativeSupport.raw(a1, v410, 1, String.class);
                    v393 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_381;
                    }
                    NativeSupport.raw(a1, v410, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_359;
                    }
                    v417 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_359;
                    }
                    // goto LABEL_359;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_359;
                    }
                    v419 = env;
                    if (self.findStatic == 0) {
                        v408 = NativeSupport.raw(a1);
                        // goto LABEL_382;
                    }
                    v535 = NativeSupport.raw(a1, aBxes);
                    v407.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_359;
                    }
                    v425 = env;
                    v426 = NativeSupport.raw(a1, 3, Class.class, 0, v535, v417);
                    v425 = env;
                    NativeSupport.raw(a1, v426, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_378:
                        v437 = NativeSupport.exceptionOccurred();
                        // goto LABEL_463;
                    }
                    v431 = env;
                    if (Long.TYPE == 0) {
                        v437 = NativeSupport.raw(a1);
                        // goto LABEL_463;
                    }
                    v433 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v426[1] = v433;
                    v426[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_378;
                    }
                    v436 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_378;
                    }
                    v425 = env;
                    v510 = NativeSupport.raw(a1, 3, Object.class, 0, v426);
                    v510[0] = v407;
                    v510[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v510[2] = v436;
                    v544 = InternalUtil.invokeMethodHandle();
                    v544 = InternalUtil.spreadOf();
                    v516 = NewGlobalRef(v544);
                    v544 = sub_46EF4360ED20(a1, 8102, v516);
                    // goto LABEL_343;
                    // goto LABEL_378;
                    v437 = NativeSupport.raw(a1);
                    // label LABEL_463:
                    if ((v437 instanceof Pl) != 0) {
                        // goto LABEL_385;
                    }
                    // label LABEL_465:
                    v223 = env;
                    // goto LABEL_426;
                    // goto LABEL_379;
                }
                v295 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v289[1] = v295;
                v289[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_225;
                }
                v299 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_225;
                }
                v37 = env;
                if (Object.class == 0) {
                    // goto LABEL_339;
                }
                v301 = NativeSupport.raw(a1, 3, Object.class, 0, v289);
                v301[0] = v261;
                v301[1] = "\u00f6";
                v301[2] = v299;
                if (InternalUtil.class == 0) {
                    // goto LABEL_225;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_225;
                }
                v544 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_225;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_225;
                }
                v544 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_225;
                }
                v307 = NewGlobalRef(v544);
                v544 = sub_46EF4360ED20(a1, 8098, v307);
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            v38 = NativeSupport.raw(a1, 3, Object.class, 0);
            v38[0] = v437;
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_225;
            }
            v44 = Long.valueOf();
            v38[1] = v44;
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            v45 = Long.valueOf();
            v38[2] = v45;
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
            v49 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            if (((int)(NativeSupport.raw(8100, v544))) != 0) {
                // goto LABEL_41;
            }
            // label LABEL_225:
            v262 = NativeSupport.exceptionOccurred();
            // goto LABEL_340;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v356 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            // label LABEL_339:
            v262 = NativeSupport.raw(a1);
            // goto LABEL_340;
            NativeSupport.raw(a1, v356, 2, v359);
            if (methodType == 0) {
                // goto LABEL_225;
            }
            v363 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            // goto LABEL_225;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_225;
            }
            v285 = env;
            NativeSupport.raw(a1, aBxes);
            v354.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            if (Boolean.class == 0) {
                // goto LABEL_225;
            }
            v294 = env;
            v545 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v371 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v371, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            v294 = env;
            v378 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v371[1] = v378;
            v371[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_225;
            }
            v381 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            v37 = env;
            v383 = NativeSupport.raw(a1, 3, Object.class, 0, v371, v363);
            v383[0] = v354;
            v383[1] = "\u00f6";
            v383[2] = v381;
            v544 = InternalUtil.invokeMethodHandle();
            v544 = InternalUtil.spreadOf();
            v389 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 8100, v389);
            // label LABEL_41:
            v37 = env;
            v51 = NativeSupport.raw(a1, 3, Object.class, 0, v38);
            v51[0] = v49;
            v57 = Long.valueOf();
            v51[1] = v57;
            v58 = Long.valueOf();
            v51[2] = v58;
            v62 = InternalUtil.invokeSpread();
            v541 = (int)(v62.booleanValue());
            if ((v21 != 0) || (((int)v541) == 0)) {
                return false;
            }
            if (wJ.class == 0) {
                // goto LABEL_359;
            }
            if (self.m == 0) {
                // goto LABEL_359;
            }
            v541 = self.m(arg0);
            return false;
            // goto LABEL_359;
            // label LABEL_473:
            v521 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_359;
            v408 = NativeSupport.raw(a1);
            // label LABEL_382:
            v136 = env;
            if ((NativeSupport.raw(a1, v408, Pl.class)) != 0) {
                // label LABEL_385:
                if (((int)(NativeSupport.raw(8105, v544))) != 0) {
                    // label LABEL_182:
                    v212 = new Object[3];
                    v212[0] = v408;
                    v217 = Long.valueOf();
                    v212[1] = v217;
                    v218 = Long.valueOf();
                    v212[2] = v218;
                    v222 = InternalUtil.invokeSpread();
                    if (v222 == 0) {
                        return false;
                    }
                    v223 = env;
                    // label LABEL_426:
                    NativeSupport.raw(a1);
                    return false;
                }
                v441 = Object.lookup();
                return false;
                v443 = new Class[3];
                v443[0] = MethodHandles.Lookup.class;
                v443[1] = String.class;
                v443[2] = MethodType.class;
                v450 = MethodType.methodType();
                return false;
                v441.findStatic();
                return false;
                v455 = new Class[3];
                v455[0] = Object.class;
                v455[1] = Long.TYPE;
                v455[2] = Long.TYPE;
                v464 = MethodType.methodType();
                v466 = new Object[3];
                v466[0] = v441;
                v466[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v466[2] = v464;
                v544 = InternalUtil.invokeMethodHandle();
                v544 = InternalUtil.spreadOf();
                v257 = NewGlobalRef(v544);
                // label LABEL_221:
                v544 = sub_46EF4360ED20(a1, 8105, v257);
                // goto LABEL_182;
            }
            // label LABEL_425:
            v223 = env;
            // goto LABEL_426;
            // label LABEL_424:
            NativeSupport.raw(a1);
            // goto LABEL_425;
            // goto LABEL_225;
            // goto LABEL_339;
            // goto LABEL_225;
            // goto LABEL_339;
            // goto LABEL_451;
            // label LABEL_414:
            v262 = NativeSupport.raw(a1);
            // goto LABEL_340;
            // goto LABEL_420;
            // goto LABEL_130;
            // label LABEL_420:
            v474 = NativeSupport.exceptionOccurred();
            // label LABEL_421:
            v136 = env;
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            if ((NativeSupport.raw(a1, v474, Pl.class)) == 0) {
                // goto LABEL_425;
            }
            // goto LABEL_180;
            // label LABEL_130:
            v153 = NativeSupport.exceptionOccurred();
            // label LABEL_178:
            v136 = env;
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            if ((NativeSupport.raw(a1, v153, Pl.class)) == 0) {
                // goto LABEL_425;
            }
            // goto LABEL_180;
            // goto LABEL_177;
            // goto LABEL_230;
            // goto LABEL_239;
            // label LABEL_230:
            v265 = NativeSupport.exceptionOccurred();
            // goto LABEL_231;
        }
        if (Object.class == 0) {
            // goto LABEL_230;
        }
        if (lookup == 0) {
            // goto LABEL_230;
        }
        v264 = Object.lookup();
        // goto LABEL_230;
        v309 = env;
        if (Class.class == 0) {
            // goto LABEL_298;
        }
        v310 = NativeSupport.raw(a1, 3, Class.class, 0);
        v309 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_298;
        }
        NativeSupport.raw(a1, v310, 0, MethodHandles.Lookup.class);
        v309 = env;
        if (String.class == 0) {
            // goto LABEL_298;
        }
        NativeSupport.raw(a1, v310, 1, String.class);
        v309 = env;
        if (MethodType.class == 0) {
            // goto LABEL_298;
        }
        NativeSupport.raw(a1, v310, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_230;
        }
        v316 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (wJ.class == 0) {
            // goto LABEL_230;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_230;
        }
        v320 = env;
        if (self.findStatic != 0) {
            v533 = NativeSupport.raw(a1, aBxes);
            v546 = v264.findStatic();
            // goto LABEL_230;
            v309 = env;
            // label LABEL_298:
            v265 = NativeSupport.raw(a1);
            // goto LABEL_231;
            NativeSupport.raw(a1, v323, 0, v324);
            if (Long.class == 0) {
                // goto LABEL_230;
            }
            v328 = env;
            v331 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v323[1] = v331;
            v323[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_230;
            }
            v334 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v309 = env;
            v336 = NativeSupport.raw(a1, 3, Object.class, 0, v323);
            v336[0] = v264;
            v336[1] = "\u00f6";
            v336[2] = v334;
            if (InternalUtil.class == 0) {
                // goto LABEL_230;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_230;
            }
            v544 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_230;
            }
            v544 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v342 = NewGlobalRef(v544);
            v544 = sub_46EF4360ED20(a1, 8088, v342);
            // goto LABEL_152;
            // goto LABEL_298;
            v265 = NativeSupport.raw(a1);
        } else {
            v265 = NativeSupport.raw(a1);
        }
        // label LABEL_231:
        v267 = env;
        if ((NativeSupport.raw(a1, v265, Pl.class)) == 0) {
            if ((v265 instanceof Pl) == 0) {
                // goto LABEL_425;
            }
            // goto LABEL_180;
        }
        // goto LABEL_113;
        // goto LABEL_245;
        // goto LABEL_85;
        // label LABEL_110:
        v99 = NativeSupport.raw(a1);
        // goto LABEL_111;
    }

    // native EA: 0x46ef421f6b70  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean m(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v25;
            long v31;
            long v32;
            long v38;
            long v39;
            long v43;
            long v47;
            long v51;
            int v56;
            long v58;
            long v63;
            long v64;
            long v68;
            long v70;
            long v72;
            long v79;
            long v84;
            long v93;
            long v95;
            long v99;
            long v101;
            long v106;
            long v107;
            long v111;
            long v113;
            long v115;
            long v122;
            long v127;
            long v135;
            long v137;
            long v141;
            long v143;
            long v148;
            long v149;
            long v153;
            long v155;
            long v157;
            long v164;
            long v169;
            long v178;
            long v180;
            long v184;
            long v186;
            long v191;
            long v192;
            long v196;
            long v198;
            long v200;
            long v207;
            long v212;
            long v220;
            long v222;
            long v226;
            long v228;
            long v233;
            long v234;
            long v238;
            long v240;
            long v242;
            long v249;
            long v254;
            long v256;
            long v263;
            long v268;
            long v274;
            long v277;
            long v279;
            long v285;
            long v287;
            long v288;
            long v290;
            long v297;
            long v301;
            long v304;
            long v308;
            long v311;
            long v314;
            long v316;
            long v322;
            long v325;
            long v327;
            long v328;
            long v334;
            long v335;
            long v339;
            long v341;
            long v342;
            long v344;
            long v347;
            long v351;
            long v353;
            long v359;
            long v360;
            long v365;
            long v367;
            long v370;
            long v371;
            long v374;
            long v379;
            long v380;
            long v384;
            long v385;
            long v388;
            long v390;
            long v397;
            long v402;
            long v411;
            long v413;
            long v419;
            long v423;
            long v424;
            long v430;
            long v431;
            long v437;
            long v438;
            long v440;
            long v441;
            long v444;
            long v446;
            long v453;
            long v455;
            long v461;
            long v464;
            long v469;
            long v471;
            long v473;
            long v479;
            long v483;
            long v485;
            long v492;
            long v497;
            long v506;
            long v508;
            long v515;
            long v521;
            long v523;
            long v527;
            long v532;
            long v533;
            long v537;
            long v539;
            long v545;
            long v547;
            long v550;
            long v556;
            long v560;
            long v562;
            long v569;
            long v574;
            long v582;
            long v584;
            long v590;
            long v592;
            long v602;
            long v604;
            long v608;
            long v610;
            long v615;
            long v616;
            long v620;
            long v622;
            long v624;
            long v631;
            long v639;
            long v649;
            long v651;
            long v655;
            long v657;
            long v662;
            long v663;
            long v668;
            long v680;
            long v681;
            long v686;
            long v693;
            long v694;
            long v695;
            long v696;
            long v700;
            long v701;

        v9 = wJ.a ^ 0x5CBB4433FF33;
        if (((int)(NativeSupport.raw(8108, v693))) == 0) {
            v254 = Object.lookup();
            return false;
            v256 = new Class[3];
            v256[0] = MethodHandles.Lookup.class;
            v256[1] = String.class;
            v256[2] = MethodType.class;
            v263 = MethodType.methodType();
            v700 = v254.findStatic();
            return false;
            v268 = new Class[2];
            v274 = GetStaticObjectField(Long.class);
            v268[0] = v274;
            v268[1] = Long.TYPE;
            v277 = MethodType.methodType();
            v279 = new Object[3];
            v279[0] = v254;
            v279[1] = "m";
            v279[2] = v277;
            v693 = InternalUtil.invokeMethodHandle();
            v693 = InternalUtil.spreadOf();
            v285 = NewGlobalRef(v693);
            v693 = sub_46EF4360ED20(a1, 8108, v285);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8110, v693))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_256;
            }
            if (lookup == 0) {
                // goto LABEL_256;
            }
            v287 = Object.lookup();
            // goto LABEL_256;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_281;
            }
            v290 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, v290, 0, MethodHandles.Lookup.class);
            v24 = env;
            if (String.class == 0) {
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, v290, 1, String.class);
            v24 = env;
            if (MethodType.class == 0) {
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, v290, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_256;
            }
            v297 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (wJ.class == 0) {
                // goto LABEL_256;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_256;
            }
            v301 = env;
            if (self.findStatic == 0) {
                v288 = NativeSupport.raw(a1);
                // goto LABEL_282;
            }
            v680 = NativeSupport.raw(a1, aBxes);
            v700 = v287.findStatic();
            // goto LABEL_256;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_281;
            }
            v304 = NativeSupport.raw(a1, 2, Class.class, 0, v680, v297, MethodHandles.Lookup.class, v693);
            if (Long.class == 0) {
                // goto LABEL_256;
            }
            v308 = env;
            if (Long.TYPE == 0) {
                v288 = NativeSupport.raw(a1);
                // goto LABEL_282;
            }
            v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v304[0] = v311;
            v304[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_256;
            }
            v314 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            v24 = env;
            if (Object.class == 0) {
                // label LABEL_281:
                v288 = NativeSupport.raw(a1);
                // goto LABEL_282;
            }
            v316 = NativeSupport.raw(a1, 3, Object.class, 0, v304);
            v316[0] = v287;
            v316[1] = "\u00ff";
            v316[2] = v314;
            if (InternalUtil.class == 0) {
                // goto LABEL_256;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_256;
            }
            v693 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_256;
            }
            v693 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            v322 = NewGlobalRef(v693);
            v693 = sub_46EF4360ED20(a1, 8110, v322);
        }
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_281;
        }
        v25 = NativeSupport.raw(a1, 2, Object.class, 0, v11);
        if (Long.class == 0) {
            // goto LABEL_256;
        }
        if (Long.class == 0) {
            // goto LABEL_256;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_256;
        }
        v31 = Long.valueOf();
        v25[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        v32 = Long.valueOf();
        v25[1] = v32;
        // label LABEL_256:
        v288 = NativeSupport.exceptionOccurred();
        // label LABEL_282:
        v325 = env;
        if (Pl.class == 0) {
            // goto LABEL_454;
        }
        if ((NativeSupport.raw(a1, v288, Pl.class)) == 0) {
            // goto LABEL_455;
        }
        // goto LABEL_284;
        if (v21 != 0) {
            // goto LABEL_29;
        }
        if (((int)(NativeSupport.raw(8113, v693))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_390;
            }
            if (lookup == 0) {
                // goto LABEL_390;
            }
            v440 = Object.lookup();
            // goto LABEL_390;
            v423 = env;
            if (Class.class == 0) {
                // goto LABEL_483;
            }
            v515 = NativeSupport.raw(a1, 3, Class.class, 0);
            v423 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_483;
            }
            NativeSupport.raw(a1, v515, 0, MethodHandles.Lookup.class);
            v423 = env;
            if (String.class == 0) {
                // goto LABEL_483;
            }
            NativeSupport.raw(a1, v515, 1, String.class);
            v423 = env;
            if (MethodType.class == 0) {
                // goto LABEL_483;
            }
            NativeSupport.raw(a1, v515, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_390;
            }
            v521 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_390;
            }
            // goto LABEL_390;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_390;
            }
            v523 = env;
            if (self.findStatic == 0) {
                v441 = NativeSupport.raw(a1);
                // goto LABEL_484;
            }
            v686 = NativeSupport.raw(a1, aBxes);
            v440.findStatic();
            // goto LABEL_390;
            v423 = env;
            if (Class.class == 0) {
                // goto LABEL_483;
            }
            v527 = NativeSupport.raw(a1, 3, Class.class, 0, v686, v521, MethodHandles.Lookup.class);
            v423 = env;
            if (Object.class == 0) {
                // goto LABEL_483;
            }
            NativeSupport.raw(a1, v527, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_390;
            }
            v532 = env;
            if (Long.TYPE == 0) {
                v441 = NativeSupport.raw(a1);
                // goto LABEL_484;
            }
            v533 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v527[1] = v533;
            v527[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_390;
            }
            v537 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_390;
            }
            v423 = env;
            if (Object.class == 0) {
                // label LABEL_483:
                v441 = NativeSupport.raw(a1);
                // goto LABEL_484;
            }
            v539 = NativeSupport.raw(a1, 3, Object.class, 0, v527);
            v539[0] = v440;
            v539[1] = "\u00f6";
            v539[2] = v537;
            if (InternalUtil.class == 0) {
                // goto LABEL_390;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_390;
            }
            v693 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_390;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_390;
            }
            v693 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_390;
            }
            v545 = NewGlobalRef(v693);
            v693 = sub_46EF4360ED20(a1, 8113, v545);
        }
        v423 = env;
        if (Object.class == 0) {
            // goto LABEL_483;
        }
        v424 = NativeSupport.raw(a1, 3, Object.class, 0, v668);
        v424[0] = 0x4ABC05ABF8B27C10;
        if (Long.class == 0) {
            // goto LABEL_390;
        }
        if (Long.class == 0) {
            // goto LABEL_390;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_390;
        }
        v430 = Long.valueOf();
        v424[1] = v430;
        if (NativeSupport.hasException()) {
            // goto LABEL_390;
        }
        v431 = Long.valueOf();
        v424[2] = v431;
        // label LABEL_390:
        v441 = NativeSupport.exceptionOccurred();
        // label LABEL_484:
        v547 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_489;
        }
        if ((NativeSupport.raw(a1, v441, Pl.class)) == 0) {
            if ((v441 instanceof Pl) == 0) {
                // goto LABEL_455;
            }
            // label LABEL_324:
            // label LABEL_325:
            if (((int)(NativeSupport.raw(8116, v693))) != 0) {
                // goto LABEL_326;
            }
            v388 = Object.lookup();
            return false;
            v390 = new Class[3];
            v390[0] = MethodHandles.Lookup.class;
            v390[1] = String.class;
            v390[2] = MethodType.class;
            v397 = MethodType.methodType();
            return false;
            v388.findStatic();
            return false;
            v402 = new Class[3];
            v402[0] = Object.class;
            v402[1] = Long.TYPE;
            v402[2] = Long.TYPE;
            v411 = MethodType.methodType();
            v413 = new Object[3];
            v413[0] = v388;
            v413[1] = "m";
            v413[2] = v411;
            v693 = InternalUtil.invokeMethodHandle();
            v693 = InternalUtil.spreadOf();
            v419 = NewGlobalRef(v693);
            // goto LABEL_365;
        }
        // label LABEL_284:
        if (((int)(NativeSupport.raw(8114, v693))) != 0) {
            // goto LABEL_285;
        }
        // label LABEL_301:
        v342 = NativeSupport.exceptionOccurred();
        // label LABEL_322:
        v325 = env;
        if (Pl.class == 0) {
            // goto LABEL_454;
        }
        if ((NativeSupport.raw(a1, v342, Pl.class)) == 0) {
            // goto LABEL_455;
        }
        // goto LABEL_324;
        v327 = env;
        if (Class.class == 0) {
            // goto LABEL_321;
        }
        v344 = NativeSupport.raw(a1, 3, Class.class, 0);
        v327 = env;
        // label LABEL_321:
        v342 = NativeSupport.raw(a1);
        // goto LABEL_322;
        NativeSupport.raw(a1, v344, 2, v347);
        if (methodType == 0) {
            // goto LABEL_301;
        }
        v351 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_301;
        }
        // goto LABEL_301;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_301;
        }
        v353 = env;
        if (self.findStatic == 0) {
            v342 = NativeSupport.raw(a1);
            // goto LABEL_322;
        }
        v681 = NativeSupport.raw(a1, aBxes);
        v341.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_301;
        }
        v359 = env;
        v360 = NativeSupport.raw(a1, 3, Class.class, 0, v681, v351, MethodHandles.Lookup.class);
        v359 = env;
        NativeSupport.raw(a1, v360, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_320;
        }
        v365 = env;
        if (Long.TYPE == 0) {
            v371 = NativeSupport.raw(a1);
            // goto LABEL_499;
        }
        v367 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v360[1] = v367;
        v360[2] = Long.TYPE;
        // label LABEL_320:
        // label LABEL_499:
        if ((v371 instanceof Pl) == 0) {
            v385 = env;
            // goto LABEL_456;
        }
        // goto LABEL_325;
        v359 = env;
        v550 = NativeSupport.raw(a1, 3, Object.class, 0, v360);
        v550[0] = v341;
        v550[1] = "m";
        v550[2] = v370;
        v693 = InternalUtil.invokeMethodHandle();
        v693 = InternalUtil.spreadOf();
        v556 = NewGlobalRef(v693);
        v693 = sub_46EF4360ED20(a1, 8114, v556);
        // label LABEL_285:
        v327 = env;
        v328 = NativeSupport.raw(a1, 3, Object.class, 0);
        v328[0] = v371;
        v334 = Long.valueOf();
        v328[1] = v334;
        v335 = Long.valueOf();
        v328[2] = v335;
        v339 = InternalUtil.invokeSpread();
        if (v339 != 0) {
            Throw();
        } else {
            v444 = env;
            if (NullPointerException.class == 0) {
                v342 = NativeSupport.raw(a1);
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_301;
        // goto LABEL_321;
        // goto LABEL_320;
        v371 = NativeSupport.raw(a1);
        // goto LABEL_499;
        NativeSupport.exceptionOccurred();
        // label LABEL_489:
        // goto LABEL_455;
        if (v339 == 0) {
            return false;
        }
        // label LABEL_29:
        v695 = 21380;
        v696 = wJ.a ^ 0xEF7C45A2ADADF05;
        if (((int)(NativeSupport.raw(8121, v693))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_385;
            }
            if (lookup == 0) {
                // goto LABEL_385;
            }
            v437 = Object.lookup();
            // goto LABEL_385;
            v38 = env;
            if (Class.class == 0) {
                // goto LABEL_422;
            }
            v446 = NativeSupport.raw(a1, 3, Class.class, 0);
            v38 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_422;
            }
            NativeSupport.raw(a1, v446, 0, MethodHandles.Lookup.class);
            v38 = env;
            if (String.class == 0) {
                // goto LABEL_422;
            }
            NativeSupport.raw(a1, v446, 1, String.class);
            v38 = env;
            if (MethodType.class == 0) {
                // goto LABEL_422;
            }
            NativeSupport.raw(a1, v446, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_385;
            }
            v453 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_385;
            }
            // goto LABEL_385;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_385;
            }
            v455 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "a");
                v437.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_385;
                }
                if (Integer.class == 0) {
                    // goto LABEL_385;
                }
                v461 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v38 = env;
                if (Class.class == 0) {
                    // goto LABEL_422;
                }
                v464 = NativeSupport.raw(a1, 2, Class.class, 0);
                v464[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_385;
                }
                v461 = env;
                v469 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v464[1] = v469;
                if (MethodType.class == 0) {
                    // goto LABEL_385;
                }
                v471 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_385;
                }
                v38 = env;
                v473 = NativeSupport.raw(a1, 3, Object.class, 0, v464, v453);
                v473[0] = v437;
                v473[1] = "g";
                v473[2] = v471;
                if (InternalUtil.class == 0) {
                    // goto LABEL_385;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_385;
                }
                v693 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_385;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_385;
                }
                v693 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_385;
                }
                v479 = NewGlobalRef(v693);
                v693 = sub_46EF4360ED20(a1, 8121, v479);
                // goto LABEL_30;
                // label LABEL_422:
                v438 = NativeSupport.raw(a1);
                // goto LABEL_423;
                v438 = NativeSupport.raw(a1);
            } else {
                v438 = NativeSupport.raw(a1);
            }
            // label LABEL_423:
            v325 = env;
            if ((NativeSupport.raw(a1, v438, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(8126, v693))) != 0) {
                    // label LABEL_326:
                    v374 = new Object[3];
                    v374[0] = v438;
                    v379 = Long.valueOf();
                    v374[1] = v379;
                    v380 = Long.valueOf();
                    v374[2] = v380;
                    v384 = InternalUtil.invokeSpread();
                    if (v384 == 0) {
                        return false;
                    }
                    v385 = env;
                    // label LABEL_456:
                    NativeSupport.raw(a1);
                    return false;
                }
                v483 = Object.lookup();
                return false;
                v485 = new Class[3];
                v485[0] = MethodHandles.Lookup.class;
                v485[1] = String.class;
                v485[2] = MethodType.class;
                v492 = MethodType.methodType();
                return false;
                v483.findStatic();
                return false;
                v497 = new Class[3];
                v497[0] = Object.class;
                v497[1] = Long.TYPE;
                v497[2] = Long.TYPE;
                v506 = MethodType.methodType();
                v508 = new Object[3];
                v508[0] = v483;
                v508[1] = "m";
                v508[2] = v506;
                v693 = InternalUtil.invokeMethodHandle();
                v693 = InternalUtil.spreadOf();
                v419 = NewGlobalRef(v693);
                // label LABEL_365:
                v693 = sub_46EF4360ED20(a1, 8126, v419);
                // goto LABEL_326;
            }
            // label LABEL_455:
            v385 = env;
            // goto LABEL_456;
            // label LABEL_454:
            NativeSupport.raw(a1);
            // goto LABEL_455;
        }
        // label LABEL_30:
        v38 = env;
        if (Object.class == 0) {
            // goto LABEL_422;
        }
        v39 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_385;
        }
        if (Integer.class == 0) {
            // goto LABEL_385;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_385;
        }
        v43 = Integer.valueOf();
        v39[0] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_385;
        }
        if (Long.class == 0) {
            // goto LABEL_385;
        }
        if (Long.class == 0) {
            // goto LABEL_385;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_385;
        }
        v47 = Long.valueOf();
        v39[1] = v47;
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
        v51 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_385;
        }
        if (Integer.class == 0) {
            // goto LABEL_385;
        }
        if (self.intValue == 0) {
            // goto LABEL_385;
        }
        v695 = v51.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_385;
        }
        v696 = 0;
        v696 = new int[0];
        if (v696 == 0) {
            // goto LABEL_385;
        }
        if (CP1.class == 0) {
            // goto LABEL_385;
        }
        if (CP1.class == 0) {
            // goto LABEL_385;
        }
        v38 = env;
        if (CP1.y == 0) {
            // goto LABEL_422;
        }
        v694 = NativeSupport.raw(a1, CP1.class, CP1.y, v384);
        if (NativeSupport.hasException()) {
            // label LABEL_385:
            v438 = NativeSupport.exceptionOccurred();
            // goto LABEL_423;
        }
        if (v694 <= 0) {
            v56 = -(v694 != 0);
        }
        if ((v21 == 0) && (v56 != 0)) {
            if (((int)(NativeSupport.raw(8127, v693))) == 0) {
                v560 = Object.lookup();
                return false;
                v562 = new Class[3];
                v562[0] = MethodHandles.Lookup.class;
                v562[1] = String.class;
                v562[2] = MethodType.class;
                v569 = MethodType.methodType();
                return false;
                v560.findStatic();
                return false;
                v574 = new Class[2];
                v574[0] = Long.TYPE;
                v574[1] = Long.TYPE;
                v582 = MethodType.methodType();
                v584 = new Object[3];
                v584[0] = v560;
                v584[1] = "m";
                v584[2] = v582;
                v693 = InternalUtil.invokeMethodHandle();
                v693 = InternalUtil.spreadOf();
                v590 = NewGlobalRef(v693);
                v693 = sub_46EF4360ED20(a1, 8127, v590);
            }
            v58 = new Object[2];
            v63 = Long.valueOf();
            v58[0] = v63;
            v64 = Long.valueOf();
            v58[1] = v64;
            v68 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(8130, v693))) == 0) {
                v70 = Object.lookup();
                return false;
                v72 = new Class[3];
                v72[0] = MethodHandles.Lookup.class;
                v72[1] = String.class;
                v72[2] = MethodType.class;
                v79 = MethodType.methodType();
                return false;
                v700 = v70.findStatic();
                return false;
                v84 = new Class[3];
                v84[0] = Object.class;
                v84[1] = Long.TYPE;
                v84[2] = Long.TYPE;
                v93 = MethodType.methodType();
                v95 = new Object[3];
                v95[0] = v70;
                v95[1] = "\u00f6";
                v95[2] = v93;
                v693 = InternalUtil.invokeMethodHandle();
                v693 = InternalUtil.spreadOf();
                v99 = NewGlobalRef(v693);
                v693 = sub_46EF4360ED20(a1, 8130, v99);
            }
            v101 = new Object[3];
            v101[0] = v68;
            v106 = Long.valueOf();
            v101[1] = v106;
            v107 = Long.valueOf();
            v101[2] = v107;
            v111 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(8132, v693))) == 0) {
                v113 = Object.lookup();
                return false;
                v115 = new Class[3];
                v115[0] = MethodHandles.Lookup.class;
                v115[1] = String.class;
                v115[2] = MethodType.class;
                v122 = MethodType.methodType();
                return false;
                v700 = v113.findStatic();
                return false;
                v127 = new Class[2];
                v127[0] = Long.TYPE;
                v127[1] = Long.TYPE;
                v135 = MethodType.methodType();
                v137 = new Object[3];
                v137[0] = v113;
                v137[1] = "\u00ff";
                v137[2] = v135;
                v693 = InternalUtil.invokeMethodHandle();
                v693 = InternalUtil.spreadOf();
                v141 = NewGlobalRef(v693);
                v693 = sub_46EF4360ED20(a1, 8132, v141);
            }
            v143 = new Object[2];
            v148 = Long.valueOf();
            v143[0] = v148;
            v149 = Long.valueOf();
            v143[1] = v149;
            v153 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(8134, v693))) == 0) {
                v155 = Object.lookup();
                return false;
                v157 = new Class[3];
                v157[0] = MethodHandles.Lookup.class;
                v157[1] = String.class;
                v157[2] = MethodType.class;
                v164 = MethodType.methodType();
                return false;
                v700 = v155.findStatic();
                return false;
                v169 = new Class[3];
                v169[0] = Object.class;
                v169[1] = Long.TYPE;
                v169[2] = Long.TYPE;
                v178 = MethodType.methodType();
                v180 = new Object[3];
                v180[0] = v155;
                v180[1] = "\u00f6";
                v180[2] = v178;
                v693 = InternalUtil.invokeMethodHandle();
                v693 = InternalUtil.spreadOf();
                v184 = NewGlobalRef(v693);
                v693 = sub_46EF4360ED20(a1, 8134, v184);
            }
            v186 = new Object[3];
            v186[0] = v153;
            v191 = Long.valueOf();
            v186[1] = v191;
            v192 = Long.valueOf();
            v186[2] = v192;
            v196 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(8135, v693))) == 0) {
                v198 = Object.lookup();
                return false;
                v200 = new Class[3];
                v200[0] = MethodHandles.Lookup.class;
                v200[1] = String.class;
                v200[2] = MethodType.class;
                v207 = MethodType.methodType();
                return false;
                v700 = v198.findStatic();
                return false;
                v212 = new Class[2];
                v212[0] = Long.TYPE;
                v212[1] = Long.TYPE;
                v220 = MethodType.methodType();
                v222 = new Object[3];
                v222[0] = v198;
                v222[1] = "\u00ff";
                v222[2] = v220;
                v693 = InternalUtil.invokeMethodHandle();
                v693 = InternalUtil.spreadOf();
                v226 = NewGlobalRef(v693);
                v693 = sub_46EF4360ED20(a1, 8135, v226);
            }
            v228 = new Object[2];
            v233 = Long.valueOf();
            v228[0] = v233;
            v234 = Long.valueOf();
            v228[1] = v234;
            v238 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(8137, v693))) == 0) {
                v240 = Object.lookup();
                return false;
                v242 = new Class[3];
                v242[0] = MethodHandles.Lookup.class;
                v242[1] = String.class;
                v242[2] = MethodType.class;
                v249 = MethodType.methodType();
                return false;
                v700 = v240.findStatic();
                return false;
                v592 = new Class[5];
                v592[0] = Object.class;
                v592[1] = Object.class;
                v592[2] = Object.class;
                v592[3] = Long.TYPE;
                v592[4] = Long.TYPE;
                v602 = MethodType.methodType();
                v604 = new Object[3];
                v604[0] = v240;
                v604[1] = "\u00f6";
                v604[2] = v602;
                v693 = InternalUtil.invokeMethodHandle();
                v693 = InternalUtil.spreadOf();
                v608 = NewGlobalRef(v693);
                v693 = sub_46EF4360ED20(a1, 8137, v608);
            }
            v610 = new Object[5];
            v610[0] = v111;
            v610[1] = v196;
            v610[2] = v238;
            v615 = Long.valueOf();
            v610[3] = v615;
            v616 = Long.valueOf();
            v610[4] = v616;
            v620 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(8139, v693))) == 0) {
                v622 = Object.lookup();
                return false;
                v624 = new Class[3];
                v624[0] = MethodHandles.Lookup.class;
                v624[1] = String.class;
                v624[2] = MethodType.class;
                v631 = MethodType.methodType();
                return false;
                v701 = v622.findStatic();
                v639 = new Class[4];
                v639[0] = Object.class;
                v639[1] = Object.class;
                v639[2] = Long.TYPE;
                v639[3] = Long.TYPE;
                v649 = MethodType.methodType();
                v651 = new Object[3];
                v651[0] = v622;
                v651[1] = "\u00f6";
                v651[2] = v649;
                v693 = InternalUtil.invokeMethodHandle();
                v693 = InternalUtil.spreadOf();
                v655 = NewGlobalRef(v693);
                v693 = sub_46EF4360ED20(a1, 8139, v655);
            }
            v657 = new Object[4];
            v657[0] = v111;
            v657[1] = v620;
            v662 = Long.valueOf();
            v657[2] = v662;
            v663 = Long.valueOf();
            v657[3] = v663;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef421fe5e0  ((Ljava/lang/Object;)V)
    // lift confidence: low
    public void Q(Object arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            boolean v21;
            long v25;
            long v26;
            long v29;
            long v31;
            long v33;
            long v40;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v67;
            long v73;
            long v74;
            long v78;
            long v80;
            long v86;
            long v87;
            long v91;
            long v93;
            long v94;
            long v98;
            long v104;
            long v105;
            long v110;
            long v111;
            long v113;
            long v115;
            long v120;
            long v121;
            long v125;
            long v126;
            long v129;
            long v131;
            long v138;
            long v143;
            long v152;
            long v154;
            long v160;
            long v162;
            long v164;
            long v171;
            long v173;
            long v177;
            long v181;
            long v183;
            long v186;
            long v188;
            long v194;
            long v197;
            long v199;
            long v206;
            long v211;
            long v217;
            long v221;
            long v223;
            long v229;
            long v231;
            long v233;
            long v240;
            long v248;
            long v253;
            long v258;
            long v261;
            long v263;
            long v269;
            long v274;
            long v275;
            long v279;
            long v280;
            long v281;
            long v284;

        v8 = wJ.a ^ 0x32D3F98A75EE;
        if (((int)(NativeSupport.raw(8118, v279))) == 0) {
            v31 = Object.lookup();
            return;
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v40 = MethodType.methodType();
            v284 = v31.findStatic();
            return;
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v31;
            v56[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v56[2] = v54;
            v279 = InternalUtil.invokeMethodHandle();
            v279 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v279);
            v279 = sub_46EF4360ED20(a1, 8118, v62);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v21 = (arg0 | v20) == 0;
        if (v21) {
            return;
        }
        v25 = env;
        if (CP1.Y == 0) {
            // goto LABEL_141;
        }
        v281 = NativeSupport.raw(a1, CP1.class, CP1.Y, arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        v25 = env;
        if (G1.i == 0) {
            // goto LABEL_141;
        }
        v280 = NativeSupport.raw(a1, G1.class, G1.i, arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (((int)v280) != 1) {
            return;
        }
        if (((int)(NativeSupport.raw(8123, v279))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_20;
            }
            if (lookup == 0) {
                // goto LABEL_20;
            }
            v162 = Object.lookup();
            // goto LABEL_20;
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_232;
            }
            v164 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v164, 0, MethodHandles.Lookup.class);
            v93 = env;
            if (String.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v164, 1, String.class);
            v93 = env;
            if (MethodType.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v164, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_20;
            }
            v171 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            // goto LABEL_20;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_20;
            }
            v173 = env;
            if (self.findStatic == 0) {
                // goto LABEL_233;
            }
            v274 = NativeSupport.raw(a1, aBxes);
            v284 = v162.findStatic();
            // goto LABEL_20;
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_232;
            }
            v177 = NativeSupport.raw(a1, 2, Class.class, 0, v274, v171, MethodHandles.Lookup.class, v279);
            if (Long.class == 0) {
                // goto LABEL_20;
            }
            v181 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_234;
            }
            v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v177[0] = v183;
            v177[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_20;
            }
            v186 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_232;
            }
            v188 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
            v188[0] = v162;
            v188[1] = "\u00ff";
            v188[2] = v186;
            if (InternalUtil.class == 0) {
                // goto LABEL_20;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_20;
            }
            v279 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_20;
            }
            v279 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            v194 = NewGlobalRef(v279);
            v279 = sub_46EF4360ED20(a1, 8123, v194);
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_141;
        }
        v67 = NativeSupport.raw(a1, 2, Object.class, 0);
        v73 = Long.valueOf();
        v67[0] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        v74 = Long.valueOf();
        v67[1] = v74;
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        v78 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (((int)(NativeSupport.raw(8125, v279))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_20;
            }
            if (lookup == 0) {
                // goto LABEL_20;
            }
            v197 = Object.lookup();
            // goto LABEL_20;
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_232;
            }
            v199 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v199, 0, MethodHandles.Lookup.class);
            v93 = env;
            if (String.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v199, 1, String.class);
            v93 = env;
            if (MethodType.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v199, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_20;
            }
            v206 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            // goto LABEL_20;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_20;
            }
            v173 = env;
            if (self.findStatic == 0) {
                // goto LABEL_233;
            }
            v275 = NativeSupport.raw(a1, aBxes);
            v197.findStatic();
            // goto LABEL_20;
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_232;
            }
            v211 = NativeSupport.raw(a1, 3, Class.class, 0, v275, v206, MethodHandles.Lookup.class);
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v211, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_20;
            }
            v181 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_234;
            }
            v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v211[1] = v217;
            v211[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_20;
            }
            v221 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_232;
            }
            v223 = NativeSupport.raw(a1, 3, Object.class, 0, v211);
            v223[0] = v197;
            v223[1] = "\u00f6";
            v223[2] = v221;
            if (InternalUtil.class == 0) {
                // goto LABEL_20;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_20;
            }
            v279 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_20;
            }
            v279 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_20;
            }
            v229 = NewGlobalRef(v279);
            v279 = sub_46EF4360ED20(a1, 8125, v229);
        }
        v25 = env;
        v80 = NativeSupport.raw(a1, 3, Object.class, 0, v67);
        v80[0] = v78;
        v86 = Long.valueOf();
        v80[1] = v86;
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        v87 = Long.valueOf();
        v80[2] = v87;
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_20;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_20;
        }
        v91 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        v281 = 1;
        if (((int)(NativeSupport.raw(8129, v279))) != 0) {
            // goto LABEL_80;
        }
        if (Object.class == 0) {
            // goto LABEL_20;
        }
        if (lookup == 0) {
            // goto LABEL_20;
        }
        v231 = Object.lookup();
        // goto LABEL_20;
        v93 = env;
        if (Class.class == 0) {
            // goto LABEL_232;
        }
        v233 = NativeSupport.raw(a1, 3, Class.class, 0);
        v93 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_232;
        }
        NativeSupport.raw(a1, v233, 0, MethodHandles.Lookup.class);
        v93 = env;
        if (String.class == 0) {
            // goto LABEL_232;
        }
        NativeSupport.raw(a1, v233, 1, String.class);
        v93 = env;
        if (MethodType.class == 0) {
            // goto LABEL_232;
        }
        NativeSupport.raw(a1, v233, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_20;
        }
        v240 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        // goto LABEL_20;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_20;
        }
        v173 = env;
        NativeSupport.raw(a1, aBxes);
        v284 = v231.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (Void.class == 0) {
            // goto LABEL_20;
        }
        v181 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v93 = env;
        if (Class.class == 0) {
            // goto LABEL_232;
        }
        v248 = NativeSupport.raw(a1, 4, Class.class, 0);
        v93 = env;
        if (Object.class == 0) {
            // goto LABEL_232;
        }
        NativeSupport.raw(a1, v248, 0, Object.class);
        if (Boolean.class == 0) {
            // goto LABEL_20;
        }
        v181 = env;
        v253 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v248[1] = v253;
        if (Long.class == 0) {
            // goto LABEL_20;
        }
        v181 = env;
        v258 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v248[2] = v258;
        v248[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_20;
        }
        v261 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        v93 = env;
        if (Object.class == 0) {
            // goto LABEL_232;
        }
        v263 = NativeSupport.raw(a1, 3, Object.class, 0, v248, v240);
        v263[0] = v231;
        v263[1] = "\u00f6";
        v263[2] = v261;
        if (InternalUtil.class == 0) {
            // goto LABEL_20;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_20;
        }
        v279 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_20;
        }
        v279 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        v269 = NewGlobalRef(v279);
        v279 = sub_46EF4360ED20(a1, 8129, v269);
        // label LABEL_80:
        v93 = env;
        v94 = NativeSupport.raw(a1, 4, Object.class, 0, v80);
        v94[0] = v91;
        v98 = Boolean.valueOf();
        v94[1] = v98;
        v104 = Long.valueOf();
        v94[2] = v104;
        v105 = Long.valueOf();
        v94[3] = v105;
        InternalUtil.invokeSpread();
        v110 = env;
        if (NativeSupport.hasException()) {
            v26 = NativeSupport.raw(a1);
            // goto LABEL_21;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            return;
        }
        // label LABEL_20:
        v26 = NativeSupport.exceptionOccurred();
        // label LABEL_21:
        v29 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_143:
            Throw(v26);
            return;
        }
        if ((NativeSupport.raw(a1, v26, Pl.class)) == 0) {
            // goto LABEL_143;
        }
        // goto LABEL_98;
        // label LABEL_232:
        v26 = NativeSupport.raw(a1);
        // goto LABEL_21;
        // label LABEL_234:
        v26 = NativeSupport.raw(a1);
        // goto LABEL_21;
        // label LABEL_233:
        v26 = NativeSupport.raw(a1);
        // goto LABEL_21;
        // goto LABEL_95;
        // label LABEL_141:
        v111 = NativeSupport.raw(a1);
        // label LABEL_96:
        v113 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v111, Pl.class)) != 0) {
                // label LABEL_98:
                if (((int)(NativeSupport.raw(8136, v279))) == 0) {
                    v129 = Object.lookup();
                    return;
                    v131 = new Class[3];
                    v131[0] = MethodHandles.Lookup.class;
                    v131[1] = String.class;
                    v131[2] = MethodType.class;
                    v138 = MethodType.methodType();
                    return;
                    v129.findStatic();
                    return;
                    v143 = new Class[3];
                    v143[0] = Object.class;
                    v143[1] = Long.TYPE;
                    v143[2] = Long.TYPE;
                    v152 = MethodType.methodType();
                    v154 = new Object[3];
                    v154[0] = v129;
                    v154[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v154[2] = v152;
                    v279 = InternalUtil.invokeMethodHandle();
                    v279 = InternalUtil.spreadOf();
                    v160 = NewGlobalRef(v279);
                    v279 = sub_46EF4360ED20(a1, 8136, v160);
                }
                v115 = new Object[3];
                v115[0] = v111;
                v120 = Long.valueOf();
                v115[1] = v120;
                v121 = Long.valueOf();
                v115[2] = v121;
                v125 = InternalUtil.invokeSpread();
                if (v125 == 0) {
                    return;
                }
                v126 = env;
                // label LABEL_112:
                NativeSupport.raw(a1);
                return;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v126 = env;
        // goto LABEL_112;
        // label LABEL_95:
        v111 = NativeSupport.exceptionOccurred();
        // goto LABEL_96;
    }

    // native EA: 0x46ef422015c0  ((Ljava/lang/Object;)V)
    // lift confidence: low
    public void g(Object arg0) {
            long v8;
            long v10;
            long v12;
            long v13;
            long v15;
            long v16;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v34;
            long v41;
            long v46;
            long v55;
            long v57;
            long v63;
            long v65;
            long v66;
            long v72;
            long v73;
            long v77;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            long v93;
            long v98;
            long v99;
            long v103;
            long v105;
            long v110;
            long v111;
            long v115;
            long v118;
            long v120;
            long v126;
            long v131;
            long v139;
            long v141;
            long v145;
            long v147;
            long v152;
            long v153;
            long v156;
            long v158;
            long v160;
            long v167;
            long v172;
            long v181;
            long v183;
            long v187;
            long v189;
            long v194;
            long v195;
            long v199;
            long v201;
            long v203;
            long v210;
            long v218;
            long v231;
            long v233;
            long v237;
            long v239;
            long v243;
            long v248;
            long v249;
            long v254;
            long v255;
            long v257;
            long v261;
            long v266;
            long v267;
            long v271;
            long v273;
            long v275;
            long v282;
            long v287;
            long v296;
            long v298;
            long v304;
            long v306;
            long v307;
            long v314;
            long v316;
            long v320;
            long v324;
            long v327;
            long v330;
            long v332;
            long v338;
            long v341;
            long v343;
            long v346;
            long v350;
            long v355;
            long v360;
            long v364;
            long v366;
            long v372;
            long v374;
            long v376;
            long v383;
            long v388;
            long v394;
            long v397;
            long v399;
            long v405;
            long v407;
            long v409;
            long v415;
            long v423;
            long v432;
            long v434;
            long v438;
            long v448;
            long v449;
            long v454;
            long v455;
            long v456;
            long v459;
            long v460;
            long v461;

        v8 = wJ.a ^ 0x1528C68C3852;
        v16 = NativeSupport.exceptionOccurred();
        // goto LABEL_12;
        v12 = env;
        if (wJ.L == 0) {
            v16 = NativeSupport.raw(a1);
            // label LABEL_12:
            v18 = env;
            if ((NativeSupport.raw(a1, v16, Pl.class)) != 0) {
                // label LABEL_14:
                if (((int)(NativeSupport.raw(8140, v454))) == 0) {
                    v32 = Object.lookup();
                    return;
                    v34 = new Class[3];
                    v34[0] = MethodHandles.Lookup.class;
                    v34[1] = String.class;
                    v34[2] = MethodType.class;
                    v41 = MethodType.methodType();
                    return;
                    v32.findStatic();
                    return;
                    v46 = new Class[3];
                    v46[0] = Object.class;
                    v46[1] = Long.TYPE;
                    v46[2] = Long.TYPE;
                    v55 = MethodType.methodType();
                    v57 = new Object[3];
                    v57[0] = v32;
                    v57[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v57[2] = v55;
                    v454 = InternalUtil.invokeMethodHandle();
                    v454 = InternalUtil.spreadOf();
                    v63 = NewGlobalRef(v454);
                    v454 = sub_46EF4360ED20(a1, 8140, v63);
                }
                v20 = new Object[3];
                v20[0] = v16;
                v25 = Long.valueOf();
                v20[1] = v25;
                v26 = Long.valueOf();
                v20[2] = v26;
                v30 = InternalUtil.invokeSpread();
                if (v30 != 0) {
                    // label LABEL_25:
                    Throw();
                    return;
                }
                // goto LABEL_302;
                return;
            }
            // label LABEL_246:
            Throw(v16);
            return;
            // label LABEL_245:
            NativeSupport.raw(a1);
            // goto LABEL_246;
        }
        v455 = NativeSupport.raw(a1, v10, wJ.L, v30);
        if (NativeSupport.hasException()) {
            v13 = NativeSupport.exceptionOccurred();
            v15 = env;
            if ((NativeSupport.raw(a1, v13, Pl.class)) == 0) {
                // goto LABEL_277;
            }
            // goto LABEL_14;
            // label LABEL_276:
            NativeSupport.raw(a1);
            // label LABEL_277:
            Throw(v13);
            return;
        }
        if (((int)v455) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(8141, v454))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_222;
            }
            if (lookup == 0) {
                // goto LABEL_222;
            }
            v254 = Object.lookup();
            // goto LABEL_222;
            v306 = env;
            if (Class.class == 0) {
                // goto LABEL_332;
            }
            v307 = NativeSupport.raw(a1, 3, Class.class, 0);
            v306 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_332;
            }
            NativeSupport.raw(a1, v307, 0, MethodHandles.Lookup.class);
            v306 = env;
            if (String.class == 0) {
                // goto LABEL_332;
            }
            NativeSupport.raw(a1, v307, 1, String.class);
            v306 = env;
            if (MethodType.class == 0) {
                // goto LABEL_332;
            }
            NativeSupport.raw(a1, v307, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_222;
            }
            v314 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            // goto LABEL_222;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_222;
            }
            v316 = env;
            if (self.findStatic == 0) {
                // goto LABEL_333;
            }
            v448 = NativeSupport.raw(a1, aBxes);
            v459 = v254.findStatic();
            // goto LABEL_222;
            v306 = env;
            if (Class.class == 0) {
                // goto LABEL_332;
            }
            v320 = NativeSupport.raw(a1, 2, Class.class, 0, v448, v314, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_222;
            }
            v324 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_335;
            }
            v327 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v320[0] = v327;
            v320[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_222;
            }
            v330 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            v306 = env;
            if (Object.class == 0) {
                // goto LABEL_332;
            }
            v332 = NativeSupport.raw(a1, 3, Object.class, 0, v320);
            v332[0] = v254;
            v332[1] = "\u00ff";
            v332[2] = v330;
            if (InternalUtil.class == 0) {
                // goto LABEL_222;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_222;
            }
            v454 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_222;
            }
            v454 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            v338 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 8141, v338);
        }
        v65 = env;
        v66 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_227;
        }
        if (Long.class == 0) {
            // goto LABEL_227;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_227;
        }
        v72 = Long.valueOf();
        v66[0] = v72;
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        v73 = Long.valueOf();
        v66[1] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_227;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_227;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_227;
        }
        v77 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        if (((int)(NativeSupport.raw(8146, v454))) != 0) {
            // label LABEL_69:
            v79 = env;
            if (Object.class == 0) {
                v257 = NativeSupport.raw(a1);
                // goto LABEL_228;
            }
            v80 = NativeSupport.raw(a1, 3, Object.class, 0, v66);
            v80[0] = v77;
            v86 = Long.valueOf();
            v80[1] = v86;
            v87 = Long.valueOf();
            v80[2] = v87;
            v91 = InternalUtil.invokeSpread();
            if (v91 == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(8150, v454))) == 0) {
                v374 = Object.lookup();
                return;
                v376 = new Class[3];
                v376[0] = MethodHandles.Lookup.class;
                v376[1] = String.class;
                v376[2] = MethodType.class;
                v383 = MethodType.methodType();
                return;
                v459 = v374.findStatic();
                return;
                v388 = new Class[2];
                v394 = GetStaticObjectField(Long.class);
                v388[0] = v394;
                v388[1] = Long.TYPE;
                v397 = MethodType.methodType();
                v399 = new Object[3];
                v399[0] = v374;
                v399[1] = "\u00ff";
                v399[2] = v397;
                v454 = InternalUtil.invokeMethodHandle();
                v454 = InternalUtil.spreadOf();
                v405 = NewGlobalRef(v454);
                v454 = sub_46EF4360ED20(a1, 8150, v405);
            }
            v93 = new Object[2];
            v98 = Long.valueOf();
            v93[0] = v98;
            v99 = Long.valueOf();
            v93[1] = v99;
            v103 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(8152, v454))) == 0) {
                v407 = Object.lookup();
                return;
                v409 = new Class[3];
                v409[0] = MethodHandles.Lookup.class;
                v409[1] = String.class;
                v409[2] = MethodType.class;
                v415 = MethodType.methodType();
                return;
                v460 = v407.findStatic();
                v423 = new Class[3];
                v423[0] = Object.class;
                v423[1] = Long.TYPE;
                v423[2] = Long.TYPE;
                v432 = MethodType.methodType();
                v434 = new Object[3];
                v434[0] = v407;
                v434[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v434[2] = v432;
                v454 = InternalUtil.invokeMethodHandle();
                v454 = InternalUtil.spreadOf();
                v438 = NewGlobalRef(v454);
                v454 = sub_46EF4360ED20(a1, 8152, v438);
            }
            v105 = new Object[3];
            v105[0] = v103;
            v110 = Long.valueOf();
            v105[1] = v110;
            v111 = Long.valueOf();
            v105[2] = v111;
            v115 = InternalUtil.invokeSpread();
            v455 = (int)(v115.booleanValue());
            v459 = v455;
            if (((int)(NativeSupport.raw(8153, v454))) == 0) {
                v118 = Object.lookup();
                return;
                v120 = new Class[3];
                v120[0] = MethodHandles.Lookup.class;
                v120[1] = String.class;
                v120[2] = MethodType.class;
                v126 = MethodType.methodType();
                return;
                v460 = v118.findStatic();
                return;
                v131 = new Class[2];
                v131[0] = Long.TYPE;
                v131[1] = Long.TYPE;
                v139 = MethodType.methodType();
                v141 = new Object[3];
                v141[0] = v118;
                v141[1] = "\u00ff";
                v141[2] = v139;
                v454 = InternalUtil.invokeMethodHandle();
                v454 = InternalUtil.spreadOf();
                v145 = NewGlobalRef(v454);
                v454 = sub_46EF4360ED20(a1, 8153, v145);
            }
            v147 = new Object[2];
            v152 = Long.valueOf();
            v147[0] = v152;
            v153 = Long.valueOf();
            v147[1] = v153;
            v156 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(8155, v454))) == 0) {
                v158 = Object.lookup();
                return;
                v160 = new Class[3];
                v160[0] = MethodHandles.Lookup.class;
                v160[1] = String.class;
                v160[2] = MethodType.class;
                v167 = MethodType.methodType();
                return;
                v461 = v158.findStatic();
                return;
                v172 = new Class[3];
                v172[0] = Object.class;
                v172[1] = Long.TYPE;
                v172[2] = Long.TYPE;
                v181 = MethodType.methodType();
                v183 = new Object[3];
                v183[0] = v158;
                v183[1] = "\u00f6";
                v183[2] = v181;
                v454 = InternalUtil.invokeMethodHandle();
                v454 = InternalUtil.spreadOf();
                v187 = NewGlobalRef(v454);
                v454 = sub_46EF4360ED20(a1, 8155, v187);
            }
            v189 = new Object[3];
            v189[0] = v156;
            v194 = Long.valueOf();
            v189[1] = v194;
            v195 = Long.valueOf();
            v189[2] = v195;
            v199 = InternalUtil.invokeSpread();
            v456 = v459;
            if (((int)(NativeSupport.raw(8157, v454))) == 0) {
                v201 = Object.lookup();
                return;
                v203 = new Class[3];
                v203[0] = MethodHandles.Lookup.class;
                v203[1] = String.class;
                v203[2] = MethodType.class;
                v210 = MethodType.methodType();
                return;
                v459 = v201.findStatic();
                v218 = new Class[4];
                v218[0] = Object.class;
                v218[1] = Boolean.TYPE;
                v218[2] = Long.TYPE;
                v218[3] = Long.TYPE;
                v231 = MethodType.methodType();
                v233 = new Object[3];
                v233[0] = v201;
                v233[1] = "\u00f6";
                v233[2] = v231;
                v454 = InternalUtil.invokeMethodHandle();
                v454 = InternalUtil.spreadOf();
                v237 = NewGlobalRef(v454);
                v454 = sub_46EF4360ED20(a1, 8157, v237);
            }
            v239 = new Object[4];
            v239[0] = v199;
            v243 = Boolean.valueOf();
            v239[1] = v243;
            v248 = Long.valueOf();
            v239[2] = v248;
            v249 = Long.valueOf();
            v239[3] = v249;
            InternalUtil.invokeSpread();
            return;
            // goto LABEL_222;
            // goto LABEL_227;
            // label LABEL_222:
            v255 = NativeSupport.exceptionOccurred();
            // label LABEL_223:
            v15 = env;
            if (Pl.class == 0) {
                // goto LABEL_276;
            }
            if ((NativeSupport.raw(a1, v255, Pl.class)) == 0) {
                // goto LABEL_277;
            }
            // goto LABEL_233;
            // label LABEL_227:
            v257 = NativeSupport.exceptionOccurred();
            // label LABEL_228:
            v15 = env;
            if (Pl.class == 0) {
                // goto LABEL_276;
            }
            if ((NativeSupport.raw(a1, v257, Pl.class)) == 0) {
                // goto LABEL_277;
            }
            // goto LABEL_233;
        }
        if (Object.class == 0) {
            // goto LABEL_222;
        }
        if (lookup == 0) {
            // goto LABEL_222;
        }
        v341 = Object.lookup();
        // goto LABEL_222;
        v306 = env;
        if (Class.class == 0) {
            // goto LABEL_332;
        }
        v343 = NativeSupport.raw(a1, 3, Class.class, 0);
        v306 = env;
        // label LABEL_332:
        v255 = NativeSupport.raw(a1);
        // goto LABEL_223;
        NativeSupport.raw(a1, v343, 2, v346);
        if (methodType == 0) {
            // goto LABEL_222;
        }
        v350 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        // goto LABEL_222;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_222;
        }
        v316 = env;
        v449 = NativeSupport.raw(a1, aBxes);
        v341.findStatic();
        // goto LABEL_222;
        v306 = env;
        if (Class.class == 0) {
            // goto LABEL_332;
        }
        v355 = NativeSupport.raw(a1, 3, Class.class, 0, v449, v350, MethodHandles.Lookup.class, v454);
        v306 = env;
        if (Object.class == 0) {
            // goto LABEL_332;
        }
        NativeSupport.raw(a1, v355, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_222;
        }
        v324 = env;
        v360 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v355[1] = v360;
        v355[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_222;
        }
        v364 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        v306 = env;
        v366 = NativeSupport.raw(a1, 3, Object.class, 0, v355);
        v366[0] = v341;
        v366[1] = "\u00f6";
        v366[2] = v364;
        if (InternalUtil.class == 0) {
            // goto LABEL_222;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_222;
        }
        v454 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_222;
        }
        v454 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        v372 = NewGlobalRef(v454);
        v454 = sub_46EF4360ED20(a1, 8146, v372);
        // goto LABEL_69;
        // goto LABEL_332;
        // label LABEL_335:
        v255 = NativeSupport.raw(a1);
        // goto LABEL_223;
        // label LABEL_333:
        v255 = NativeSupport.raw(a1);
        // goto LABEL_223;
        v13 = NativeSupport.raw(a1);
        v18 = env;
        if (Pl.class == 0) {
            // goto LABEL_245;
        }
        if ((NativeSupport.raw(a1, v13, Pl.class)) == 0) {
            // goto LABEL_246;
        }
        // label LABEL_233:
        if (((int)(NativeSupport.raw(8148, v454))) == 0) {
            v273 = Object.lookup();
            return;
            v275 = new Class[3];
            v275[0] = MethodHandles.Lookup.class;
            v275[1] = String.class;
            v275[2] = MethodType.class;
            v282 = MethodType.methodType();
            return;
            v273.findStatic();
            return;
            v287 = new Class[3];
            v287[0] = Object.class;
            v287[1] = Long.TYPE;
            v287[2] = Long.TYPE;
            v296 = MethodType.methodType();
            v298 = new Object[3];
            v298[0] = v273;
            v298[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v298[2] = v296;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v304 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 8148, v304);
        }
        v261 = new Object[3];
        v261[0] = v13;
        v266 = Long.valueOf();
        v261[1] = v266;
        v267 = Long.valueOf();
        v261[2] = v267;
        v271 = InternalUtil.invokeSpread();
        if (v271 != 0) {
            // goto LABEL_25;
        }
        // label LABEL_302:
    }

    // native EA: 0x46ef42206730  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean e(Object arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v28;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v44;
            long v46;
            long v53;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v78;
            long v80;
            long v87;
            long v89;
            long v94;
            long v95;
            long v100;
            long v102;
            long v106;
            long v107;
            long v111;
            long v116;
            long v117;
            long v121;
            long v122;
            long v125;
            long v127;
            long v134;
            long v139;
            long v148;
            long v150;
            long v156;
            long v158;
            long v161;
            long v167;
            long v172;
            long v176;
            long v177;
            long v178;

        v8 = wJ.a ^ 0x17C76995EB5D;
        if (((int)(NativeSupport.raw(8142, v176))) == 0) {
            v44 = Object.lookup();
            return false;
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v53 = MethodType.methodType();
            v177 = v44.findStatic();
            return false;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = "m";
            v69[2] = v67;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 8142, v75);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v24 = env;
        if (G1.R == 0) {
            v25 = NativeSupport.raw(a1);
            // label LABEL_20:
            v28 = env;
            if (Pl.class == 0) {
                // goto LABEL_103;
            }
            if ((NativeSupport.raw(a1, v25, Pl.class)) == 0) {
                // goto LABEL_104;
            }
            if (((int)(NativeSupport.raw(8145, v176))) != 0) {
                // label LABEL_23:
                v30 = env;
                v31 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
                v31[0] = v25;
                if (Long.class == 0) {
                    // goto LABEL_65;
                }
                if (Long.class == 0) {
                    // goto LABEL_65;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_65;
                }
                v37 = Long.valueOf();
                v31[1] = v37;
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                v38 = Long.valueOf();
                v31[2] = v38;
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_65;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_65;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_65;
                }
                v42 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_65;
                }
                if (v42 != 0) {
                    Throw();
                    // label LABEL_65:
                    v78 = NativeSupport.exceptionOccurred();
                    // goto LABEL_88;
                }
                v158 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_65;
                v78 = NativeSupport.raw(a1);
                // label LABEL_88:
                v28 = env;
                if ((NativeSupport.raw(a1, v78, Pl.class)) != 0) {
                    // label LABEL_91:
                    if (((int)(NativeSupport.raw(8149, v176))) == 0) {
                        v125 = Object.lookup();
                        return false;
                        v127 = new Class[3];
                        v127[0] = MethodHandles.Lookup.class;
                        v127[1] = String.class;
                        v127[2] = MethodType.class;
                        v134 = MethodType.methodType();
                        return false;
                        v125.findStatic();
                        return false;
                        v139 = new Class[3];
                        v139[0] = Object.class;
                        v139[1] = Long.TYPE;
                        v139[2] = Long.TYPE;
                        v148 = MethodType.methodType();
                        v150 = new Object[3];
                        v150[0] = v125;
                        v150[1] = "m";
                        v150[2] = v148;
                        v176 = InternalUtil.invokeMethodHandle();
                        v176 = InternalUtil.spreadOf();
                        v156 = NewGlobalRef(v176);
                        v176 = sub_46EF4360ED20(a1, 8149, v156);
                    }
                    v111 = new Object[3];
                    v111[0] = v78;
                    v116 = Long.valueOf();
                    v111[1] = v116;
                    v117 = Long.valueOf();
                    v111[2] = v117;
                    v121 = InternalUtil.invokeSpread();
                    if (v121 == 0) {
                        return false;
                    }
                    v122 = env;
                    // label LABEL_105:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_104:
                v122 = env;
                // goto LABEL_105;
                // label LABEL_103:
                NativeSupport.raw(a1);
                // goto LABEL_104;
                // label LABEL_87:
                v78 = NativeSupport.raw(a1);
                // goto LABEL_88;
            }
            if (Object.class == 0) {
                // goto LABEL_65;
            }
            if (lookup == 0) {
                // goto LABEL_65;
            }
            v77 = Object.lookup();
            // goto LABEL_65;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_87;
            }
            v80 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v30 = env;
            if (String.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v80, 1, String.class);
            v30 = env;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v80, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_65;
            }
            v87 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
            // goto LABEL_65;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_65;
            }
            v89 = env;
            if (self.findStatic == 0) {
                v78 = NativeSupport.raw(a1);
                // goto LABEL_88;
            }
            v172 = NativeSupport.raw(a1, aBxes);
            v77.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_104;
            }
            v94 = env;
            v95 = NativeSupport.raw(a1, 3, Class.class, 0, v172, v87);
            v94 = env;
            NativeSupport.raw(a1, v95, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            v100 = env;
            if (Long.TYPE == 0) {
                v107 = NativeSupport.raw(a1);
                // goto LABEL_150;
            }
            v102 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v95[1] = v102;
            v95[2] = Long.TYPE;
            // label LABEL_86:
            // label LABEL_150:
            if ((v107 instanceof Pl) == 0) {
                v122 = env;
                // goto LABEL_105;
            }
            // goto LABEL_91;
            v94 = env;
            v161 = NativeSupport.raw(a1, 3, Object.class, 0, v95);
            v161[0] = v77;
            v161[1] = "m";
            v161[2] = v106;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 8145, v167);
            // goto LABEL_23;
            // goto LABEL_86;
            v107 = NativeSupport.raw(a1);
            // goto LABEL_150;
        }
        v178 = NativeSupport.raw(a1, G1.class, G1.R, v107);
        return false;
        v25 = NativeSupport.exceptionOccurred();
        // goto LABEL_20;
    }

    // native EA: 0x46ef42208420  (()Z)
    // lift confidence: low
    public boolean L() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            long v26;
            long v29;
            long v31;
            long v32;
            long v38;
            long v39;
            long v43;
            long v45;
            long v48;
            long v56;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v81;
            long v83;
            long v84;
            long v88;
            long v92;
            long v96;
            long v99;
            long v106;
            long v108;
            long v113;
            long v114;
            long v119;
            long v121;
            long v124;
            long v125;
            long v128;
            long v133;
            long v134;
            long v138;
            long v139;
            long v142;
            long v144;
            long v151;
            long v156;
            long v165;
            long v167;
            long v173;
            long v175;
            long v176;
            long v178;
            long v185;
            long v187;
            long v193;
            long v196;
            long v201;
            long v203;
            long v205;
            long v211;
            long v213;
            long v217;
            long v219;
            long v225;
            long v229;
            long v234;
            long v235;
            long v236;
            long v237;
            long v240;

        v8 = wJ.a ^ 0x27FE7A351C5;
        if (((int)(NativeSupport.raw(8154, v234))) == 0) {
            v45 = Object.lookup();
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v56 = MethodType.methodType();
            v240 = v45.findStatic();
            return false;
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v45;
            v72[1] = "m";
            v72[2] = v70;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 8154, v78);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v25 = env;
        if (G1.R == 0) {
            v26 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v235 = NativeSupport.raw(a1, G1.class, G1.R, self);
        if (v20 != 0) {
            return false;
        }
        v236 = 18169;
        v237 = wJ.a ^ 0x5BEAAF8BBFA5CA7A;
        if (((int)(NativeSupport.raw(8156, v234))) != 0) {
            // label LABEL_69:
            v83 = env;
            v84 = NativeSupport.raw(a1, 2, Object.class, 0);
            v88 = Integer.valueOf();
            v84[0] = v88;
            v92 = Long.valueOf();
            v84[1] = v92;
            v96 = InternalUtil.invokeSpread();
            v236 = v96.intValue();
            return false;
            // goto LABEL_155;
            // label LABEL_181:
            v176 = NativeSupport.raw(a1);
            // goto LABEL_182;
        }
        v175 = Object.lookup();
        v83 = env;
        if (Class.class == 0) {
            // goto LABEL_181;
        }
        v178 = NativeSupport.raw(a1, 3, Class.class, 0);
        v83 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_181;
        }
        NativeSupport.raw(a1, v178, 0, MethodHandles.Lookup.class);
        v83 = env;
        if (String.class == 0) {
            // goto LABEL_181;
        }
        NativeSupport.raw(a1, v178, 1, String.class);
        v83 = env;
        if (MethodType.class == 0) {
            // goto LABEL_181;
        }
        NativeSupport.raw(a1, v178, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_155;
        }
        v185 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        // goto LABEL_155;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_155;
        }
        v187 = env;
        if (self.findStatic == 0) {
            v176 = NativeSupport.raw(a1);
            // goto LABEL_182;
        }
        NativeSupport.raw(a1, "a");
        v175.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        if (Integer.class == 0) {
            // goto LABEL_155;
        }
        v193 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v83 = env;
        if (Class.class == 0) {
            // goto LABEL_181;
        }
        v196 = NativeSupport.raw(a1, 2, Class.class, 0);
        v196[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_155;
        }
        v193 = env;
        if (Long.TYPE == 0) {
            // label LABEL_197:
            v176 = NativeSupport.raw(a1);
            // goto LABEL_182;
        }
        v201 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v196[1] = v201;
        v203 = MethodType.methodType();
        v83 = env;
        if (Object.class == 0) {
            // goto LABEL_181;
        }
        v205 = NativeSupport.raw(a1, 3, Object.class, 0, v196, v185);
        v205[0] = v175;
        v205[1] = "g";
        v205[2] = v203;
        v234 = InternalUtil.invokeMethodHandle();
        v234 = InternalUtil.spreadOf();
        v211 = NewGlobalRef(v234);
        v234 = sub_46EF4360ED20(a1, 8156, v211);
        // goto LABEL_69;
        // label LABEL_155:
        v176 = NativeSupport.exceptionOccurred();
        // label LABEL_182:
        v213 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_187;
        }
        if ((NativeSupport.raw(a1, v176, Pl.class)) == 0) {
            if ((v176 instanceof Pl) != 0) {
                // goto LABEL_108;
            }
            // goto LABEL_122;
        }
        // label LABEL_22:
        if (((int)(NativeSupport.raw(8161, v234))) != 0) {
            // goto LABEL_23;
        }
        if (Object.class == 0) {
            // goto LABEL_65;
        }
        if (lookup == 0) {
            // goto LABEL_65;
        }
        v80 = Object.lookup();
        // goto LABEL_65;
        v31 = env;
        if (Class.class == 0) {
            // goto LABEL_105;
        }
        v99 = NativeSupport.raw(a1, 3, Class.class, 0);
        v31 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_105;
        }
        NativeSupport.raw(a1, v99, 0, MethodHandles.Lookup.class);
        v31 = env;
        if (String.class == 0) {
            // goto LABEL_105;
        }
        NativeSupport.raw(a1, v99, 1, String.class);
        v31 = env;
        if (MethodType.class == 0) {
            // goto LABEL_105;
        }
        NativeSupport.raw(a1, v99, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_65;
        }
        v106 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        // goto LABEL_65;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_65;
        }
        v108 = env;
        if (self.findStatic == 0) {
            v81 = NativeSupport.raw(a1);
            // goto LABEL_106;
        }
        v229 = NativeSupport.raw(a1, aBxes);
        v80.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        v113 = env;
        v114 = NativeSupport.raw(a1, 3, Class.class, 0, v229, v106, MethodHandles.Lookup.class);
        v113 = env;
        NativeSupport.raw(a1, v114, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_104;
        }
        v119 = env;
        if (Long.TYPE == 0) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        v121 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v114[1] = v121;
        v114[2] = Long.TYPE;
        // label LABEL_104:
        // label LABEL_206:
        if ((v125 instanceof Pl) == 0) {
            v139 = env;
            // goto LABEL_123;
        }
        // goto LABEL_109;
        v113 = env;
        v219 = NativeSupport.raw(a1, 3, Object.class, 0, v114);
        v219[0] = v80;
        v219[1] = "m";
        v219[2] = v124;
        v234 = InternalUtil.invokeMethodHandle();
        v234 = InternalUtil.spreadOf();
        v225 = NewGlobalRef(v234);
        v234 = sub_46EF4360ED20(a1, 8161, v225);
        // label LABEL_23:
        v31 = env;
        v32 = NativeSupport.raw(a1, 3, Object.class, 0);
        v32[0] = v125;
        if (Long.class == 0) {
            // goto LABEL_65;
        }
        if (Long.class == 0) {
            // goto LABEL_65;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_65;
        }
        v38 = Long.valueOf();
        v32[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        v39 = Long.valueOf();
        v32[2] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_65;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_65;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_65;
        }
        v43 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (v43 != 0) {
            Throw();
            // label LABEL_65:
            v81 = NativeSupport.exceptionOccurred();
            // goto LABEL_106;
        }
        v217 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_65;
        v81 = NativeSupport.raw(a1);
        // label LABEL_106:
        v29 = env;
        if ((NativeSupport.raw(a1, v81, Pl.class)) != 0) {
            // label LABEL_108:
            // label LABEL_109:
            if (((int)(NativeSupport.raw(8163, v234))) == 0) {
                v142 = Object.lookup();
                return false;
                v144 = new Class[3];
                v144[0] = MethodHandles.Lookup.class;
                v144[1] = String.class;
                v144[2] = MethodType.class;
                v151 = MethodType.methodType();
                return false;
                v142.findStatic();
                return false;
                v156 = new Class[3];
                v156[0] = Object.class;
                v156[1] = Long.TYPE;
                v156[2] = Long.TYPE;
                v165 = MethodType.methodType();
                v167 = new Object[3];
                v167[0] = v142;
                v167[1] = "m";
                v167[2] = v165;
                v234 = InternalUtil.invokeMethodHandle();
                v234 = InternalUtil.spreadOf();
                v173 = NewGlobalRef(v234);
                v234 = sub_46EF4360ED20(a1, 8163, v173);
            }
            v128 = new Object[3];
            v128[0] = v81;
            v133 = Long.valueOf();
            v128[1] = v133;
            v134 = Long.valueOf();
            v128[2] = v134;
            v138 = InternalUtil.invokeSpread();
            if (v138 == 0) {
                return false;
            }
            v139 = env;
            // label LABEL_123:
            NativeSupport.raw(a1);
            return false;
        }
        // label LABEL_122:
        v139 = env;
        // goto LABEL_123;
        // label LABEL_121:
        NativeSupport.raw(a1);
        // goto LABEL_122;
        // label LABEL_105:
        v81 = NativeSupport.raw(a1);
        // goto LABEL_106;
        // goto LABEL_104;
        v125 = NativeSupport.raw(a1);
        // goto LABEL_206;
        NativeSupport.exceptionOccurred();
        // label LABEL_187:
        // goto LABEL_122;
        v26 = NativeSupport.exceptionOccurred();
        // label LABEL_20:
        v29 = env;
        if (Pl.class == 0) {
            // goto LABEL_121;
        }
        if ((NativeSupport.raw(a1, v26, Pl.class)) == 0) {
            // goto LABEL_122;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef4220ab80  ((La/bZ;)La/RL;)
    // lift confidence: low
    public static RL P(bZ arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v27;
            long v33;
            long v34;
            long v38;
            byte v40;
            long v44;
            long v46;
            long v48;
            long v55;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v79;
            long v80;
            long v84;
            long v90;
            long v91;
            long v95;
            byte v97;
            long v101;
            long v103;
            long v104;
            long v106;
            long v107;
            long v109;
            long v116;
            long v118;
            long v125;
            long v130;
            long v136;
            long v139;
            long v141;
            long v147;
            long v163;
            long v200;
            long v207;
            long v209;
            long v215;
            long v217;
            long v222;
            long v228;
            long v231;
            long v233;
            long v239;
            long v241;
            long v244;
            long v245;
            long v251;
            long v252;
            long v256;
            long v258;
            long v259;
            long v260;
            byte v264;
            long v266;
            long v268;
            long v271;
            long v275;
            long v277;
            long v282;
            long v283;
            long v288;
            long v290;
            long v294;
            long v295;
            long v309;
            long v351;
            long v357;
            long v363;
            long v370;
            long v371;

        if (((int)(NativeSupport.raw(8159, v370))) == 0) {
            v46 = Object.lookup();
            return null;
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v55 = MethodType.methodType();
            v371 = v46.findStatic();
            return null;
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v46;
            v71[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v71[2] = v69;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 8159, v77);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            if (((int)(NativeSupport.raw(8160, v370))) != 0) {
                // goto LABEL_67;
            }
            // label LABEL_97:
            v107 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
            v79 = env;
            v200 = NativeSupport.raw(a1, 3, Class.class, 0);
            v79 = env;
            NativeSupport.raw(a1, v200, 0, MethodHandles.Lookup.class);
            v79 = env;
            NativeSupport.raw(a1, v200, 1, String.class);
            v79 = env;
            NativeSupport.raw(a1, v200, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_97;
            }
            v207 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            // goto LABEL_97;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_97;
            }
            v209 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v106.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_97;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_97;
                }
                v215 = env;
                v371 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v79 = env;
                if (Class.class == 0) {
                    // goto LABEL_197;
                }
                v217 = NativeSupport.raw(a1, 4, Class.class, 0);
                v79 = env;
                if (Object.class == 0) {
                    // goto LABEL_197;
                }
                NativeSupport.raw(a1, v217, 0, Object.class);
                if (Integer.class == 0) {
                    // goto LABEL_97;
                }
                v215 = env;
                v222 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v217[1] = v222;
                if (Long.class == 0) {
                    // goto LABEL_97;
                }
                v215 = env;
                v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v217[2] = v228;
                v217[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_97;
                }
                v231 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_97;
                }
                v79 = env;
                v233 = NativeSupport.raw(a1, 3, Object.class, 0, v217, v207);
                v233[0] = v106;
                v233[1] = "\u00f6";
                v233[2] = v231;
                v370 = InternalUtil.invokeMethodHandle();
                v370 = InternalUtil.spreadOf();
                v239 = NewGlobalRef(v370);
                v370 = sub_46EF4360ED20(a1, 8160, v239);
                // label LABEL_67:
                v79 = env;
                v80 = NativeSupport.raw(a1, 4, Object.class, 0, v9);
                v80[0] = arg0;
                v84 = Integer.valueOf();
                v80[1] = v84;
                v90 = Long.valueOf();
                v80[2] = v90;
                v91 = Long.valueOf();
                v80[3] = v91;
                v95 = InternalUtil.invokeSpread();
                v97 = v95.booleanValue();
                if (v97 == 0) {
                    // goto LABEL_16;
                }
                if (RL.class == 0) {
                    // goto LABEL_218;
                }
                if (RL.class == 0) {
                    // goto LABEL_218;
                }
                v101 = env;
                NativeSupport.raw(a1, RL.class, RL.J);
                return null;
                // goto LABEL_218;
                // label LABEL_298:
                v259 = NativeSupport.raw(a1);
                // goto LABEL_239;
                // goto LABEL_97;
                // goto LABEL_197;
                // goto LABEL_97;
                // goto LABEL_197;
                v107 = NativeSupport.raw(a1);
            } else {
                v107 = NativeSupport.raw(a1);
            }
            // label LABEL_198:
            v241 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_255;
            }
            if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                v260 = env;
                // label LABEL_214:
                v264 = NativeSupport.raw(a1, v107, Pl.class);
                // goto LABEL_241;
            }
            if (((int)(NativeSupport.raw(8164, v370))) != 0) {
                // goto LABEL_201;
            }
            if (Object.class == 0) {
                // goto LABEL_218;
            }
            if (lookup == 0) {
                // goto LABEL_218;
            }
            v266 = Object.lookup();
            // goto LABEL_218;
            v244 = env;
            if (Class.class == 0) {
                // goto LABEL_238;
            }
            v268 = NativeSupport.raw(a1, 3, Class.class, 0);
            v244 = env;
            // label LABEL_238:
            v259 = NativeSupport.raw(a1);
            // goto LABEL_239;
            NativeSupport.raw(a1, v268, 2, v271);
            if (methodType == 0) {
                // goto LABEL_218;
            }
            v275 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            // goto LABEL_218;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_218;
            }
            v277 = env;
            if (self.findStatic == 0) {
                v259 = NativeSupport.raw(a1);
                // goto LABEL_239;
            }
            v363 = NativeSupport.raw(a1, aBxes);
            v266.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (Pl.class == 0) {
                v163 = NativeSupport.exceptionOccurred();
                // label LABEL_253:
                v309 = env;
                // label LABEL_256:
                NativeSupport.raw(a1, v163);
                return null;
            }
            v282 = env;
            v283 = NativeSupport.raw(a1, 3, Class.class, 0, v363, v275);
            v282 = env;
            NativeSupport.raw(a1, v283, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_237;
            }
            v288 = env;
            if (Long.TYPE == 0) {
                v295 = NativeSupport.raw(a1);
                // goto LABEL_311;
            }
            v290 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v283[1] = v290;
            v283[2] = Long.TYPE;
            // label LABEL_237:
            // label LABEL_311:
            v260 = env;
            // goto LABEL_214;
            v282 = env;
            v351 = NativeSupport.raw(a1, 3, Object.class, 0, v283);
            v351[0] = v266;
            v351[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v351[2] = v294;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v357 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 8164, v357);
            // label LABEL_201:
            v244 = env;
            v245 = NativeSupport.raw(a1, 3, Object.class, 0);
            v245[0] = v295;
            v251 = Long.valueOf();
            v245[1] = v251;
            v252 = Long.valueOf();
            v245[2] = v252;
            v256 = InternalUtil.invokeSpread();
            v258 = env;
            if ((NativeSupport.raw(a1)) == 0) {
                if (v256 != 0) {
                    Throw(v256);
                } else {
                    v101 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_298;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_218:
            v259 = NativeSupport.exceptionOccurred();
            // goto LABEL_239;
            // goto LABEL_238;
            // goto LABEL_237;
            v295 = NativeSupport.raw(a1);
            // goto LABEL_311;
            // label LABEL_197:
            v107 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        // label LABEL_16:
        if (((int)(NativeSupport.raw(8167, v370))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_93;
            }
            if (lookup == 0) {
                // goto LABEL_93;
            }
            v103 = Object.lookup();
            // goto LABEL_93;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_126;
            }
            v109 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v109, 1, String.class);
            v21 = env;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v109, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_93;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            // goto LABEL_93;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_93;
            }
            v118 = env;
            if (self.findStatic == 0) {
                v104 = NativeSupport.raw(a1);
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, aBxes);
            v103.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (Boolean.class == 0) {
                // goto LABEL_93;
            }
            v44 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_293;
            }
            v371 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_126;
            }
            v125 = NativeSupport.raw(a1, 4, Class.class, 0);
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v125, 0, Object.class);
            if (Integer.class == 0) {
                // goto LABEL_93;
            }
            v44 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_293;
            }
            v130 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v125[1] = v130;
            if (Long.class == 0) {
                // goto LABEL_93;
            }
            v44 = env;
            v136 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v125[2] = v136;
            v125[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_93;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            v21 = env;
            if (Object.class == 0) {
                // label LABEL_126:
                v104 = NativeSupport.raw(a1);
                // goto LABEL_127;
            }
            v141 = NativeSupport.raw(a1, 3, Object.class, 0, v125, v116);
            v141[0] = v103;
            v141[1] = "\u00f6";
            v141[2] = v139;
            if (InternalUtil.class == 0) {
                // goto LABEL_93;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_93;
            }
            v370 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_93;
            }
            v370 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            v147 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 8167, v147);
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        v22 = NativeSupport.raw(a1, 4, Object.class, 0);
        v22[0] = arg0;
        if (Integer.class == 0) {
            // goto LABEL_93;
        }
        if (Integer.class == 0) {
            // goto LABEL_93;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_93;
        }
        v27 = Integer.valueOf();
        v22[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (Long.class == 0) {
            // goto LABEL_93;
        }
        if (Long.class == 0) {
            // goto LABEL_93;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_93;
        }
        v33 = Long.valueOf();
        v22[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        v34 = Long.valueOf();
        v22[3] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_93;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_93;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_93;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (Boolean.class == 0) {
            // goto LABEL_93;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_93;
        }
        v40 = v38.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (v40 != 0) {
            v44 = env;
            NativeSupport.raw(a1, RL.class, RL.U);
            return null;
            // goto LABEL_93;
            // goto LABEL_293;
            // label LABEL_93:
            v104 = NativeSupport.exceptionOccurred();
            // goto LABEL_127;
        }
    }

    // native EA: 0x46ef4220e840  ((Ljava/lang/Object;La/RL;)V)
    // lift confidence: low
    public void C(Object arg0, RL arg1) {
        // assembly fallback; JNI calls observed: CallStaticLongMethodA x1, ExceptionCheck x215, ExceptionClear x25, ExceptionOccurred x43, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x48, IsInstanceOf x18, NewGlobalRef x21, NewIntArray x1, NewObjectArray x82, NewStringUTF x42, SetBooleanField x1, SetObjectArrayElement x238, SetObjectField x1, Throw x4, ThrowNew x9
        return;
    }

    // native EA: 0x46ef4221a9d0  ((La/RL;)Z)
    // lift confidence: low
    public boolean c(RL arg0) {
            long v10;
            long v15;
            long v16;
            long v23;
            long v24;
            long v26;
            long v28;
            long v31;
            long v39;
            long v43;
            long v49;
            long v52;
            long v54;
            long v60;
            long v63;
            long v65;
            long v66;
            long v72;
            long v73;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v85;
            long v88;
            long v95;
            long v97;
            long v102;
            long v103;
            long v108;
            long v110;
            long v114;
            long v115;
            long v118;
            long v124;
            long v125;
            long v129;
            long v131;
            long v133;
            long v140;
            long v145;
            long v148;
            long v156;
            long v158;
            long v164;
            long v166;
            long v169;
            long v171;
            long v177;
            long v179;
            long v185;
            long v189;
            long v195;
            long v196;

        if (((int)(NativeSupport.raw(8173, v195))) == 0) {
            v28 = Object.lookup();
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v39 = MethodType.methodType();
            v196 = v28.findStatic();
            return false;
            v43 = new Class[2];
            v49 = GetStaticObjectField(Long.class);
            v43[0] = v49;
            v43[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v28;
            v54[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v54[2] = v52;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 8173, v60);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        InternalUtil.invokeSpread();
        v26 = NativeSupport.exceptionOccurred();
        // goto LABEL_47;
        v23 = env;
        // label LABEL_47:
        v63 = env;
        if (Pl.class == 0) {
            // goto LABEL_110;
        }
        if ((NativeSupport.raw(a1, v26, Pl.class)) == 0) {
            // goto LABEL_111;
        }
        // goto LABEL_49;
        if ((NativeSupport.raw(a1, arg0, v24)) != 0) {
            return false;
        }
        // goto LABEL_68;
        v84 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_145;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_68:
        v84 = env;
        v85 = NativeSupport.raw(a1, self, self.B);
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (wt.class == 0) {
            // goto LABEL_142;
        }
        if (self.p == 0) {
            // goto LABEL_142;
        }
        if (v85 != 0) {
            v85.p();
            return false;
            // goto LABEL_142;
        }
        v84 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_142;
        // label LABEL_145:
        v166 = NativeSupport.raw(a1);
        // label LABEL_146:
        v169 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        if ((NativeSupport.raw(a1, v166, Pl.class)) == 0) {
            v171 = env;
            // goto LABEL_149;
        }
        // label LABEL_49:
        if (((int)(NativeSupport.raw(8175, v195))) != 0) {
            // goto LABEL_50;
        }
        if (Object.class == 0) {
            // goto LABEL_64;
        }
        if (lookup == 0) {
            // goto LABEL_64;
        }
        v82 = Object.lookup();
        // goto LABEL_64;
        v65 = env;
        if (Class.class == 0) {
            // goto LABEL_95;
        }
        v88 = NativeSupport.raw(a1, 3, Class.class, 0);
        v65 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_95;
        }
        NativeSupport.raw(a1, v88, 0, MethodHandles.Lookup.class);
        v65 = env;
        if (String.class == 0) {
            // goto LABEL_95;
        }
        NativeSupport.raw(a1, v88, 1, String.class);
        v65 = env;
        if (MethodType.class == 0) {
            // goto LABEL_95;
        }
        NativeSupport.raw(a1, v88, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_64;
        }
        v95 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        // goto LABEL_64;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_64;
        }
        v97 = env;
        if (self.findStatic == 0) {
            v80 = NativeSupport.raw(a1);
            // goto LABEL_96;
        }
        v189 = NativeSupport.raw(a1, aBxes);
        v82.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_64:
            v80 = NativeSupport.exceptionOccurred();
            // goto LABEL_96;
        }
        if (Pl.class == 0) {
            v129 = NativeSupport.exceptionOccurred();
            // goto LABEL_109;
        }
        v102 = env;
        v103 = NativeSupport.raw(a1, 3, Class.class, 0, v189, v95);
        v102 = env;
        NativeSupport.raw(a1, v103, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_94;
        }
        v108 = env;
        if (Long.TYPE == 0) {
            v115 = NativeSupport.raw(a1);
            // goto LABEL_171;
        }
        v110 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v103[1] = v110;
        v103[2] = Long.TYPE;
        // label LABEL_94:
        // label LABEL_171:
        v171 = env;
        // label LABEL_149:
        if ((NativeSupport.raw(a1, v115, Pl.class)) != 0) {
            // goto LABEL_98;
        }
        // goto LABEL_111;
        v102 = env;
        v179 = NativeSupport.raw(a1, 3, Object.class, 0, v103);
        v179[0] = v82;
        v179[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
        v179[2] = v114;
        v195 = InternalUtil.invokeMethodHandle();
        v195 = InternalUtil.spreadOf();
        v185 = NewGlobalRef(v195);
        v195 = sub_46EF4360ED20(a1, 8175, v185);
        // label LABEL_50:
        v65 = env;
        v66 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
        v66[0] = v115;
        if (Long.class == 0) {
            // goto LABEL_64;
        }
        if (Long.class == 0) {
            // goto LABEL_64;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_64;
        }
        v72 = Long.valueOf();
        v66[1] = v72;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v73 = Long.valueOf();
        v66[2] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_64;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_64;
        }
        v77 = InternalUtil.invokeSpread();
        v79 = env;
        if (NativeSupport.hasException()) {
            v80 = NativeSupport.raw(a1);
            // goto LABEL_96;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_64;
        }
        if (v77 != 0) {
            Throw(v77);
            // goto LABEL_64;
        }
        v177 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_64;
        v80 = NativeSupport.raw(a1);
        // label LABEL_96:
        v63 = env;
        if ((NativeSupport.raw(a1, v80, Pl.class)) != 0) {
            // label LABEL_98:
            if (((int)(NativeSupport.raw(8179, v195))) == 0) {
                v131 = Object.lookup();
                return false;
                v133 = new Class[3];
                v133[0] = MethodHandles.Lookup.class;
                v133[1] = String.class;
                v133[2] = MethodType.class;
                v140 = MethodType.methodType();
                return false;
                v131.findStatic();
                return false;
                v145 = new Class[3];
                v148 = env;
                NativeSupport.raw(a1, v145, 0, Object.class);
                v145[1] = Long.TYPE;
                v145[2] = Long.TYPE;
                v156 = MethodType.methodType();
                v158 = new Object[3];
                v158[0] = v131;
                v158[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v158[2] = v156;
                v195 = InternalUtil.invokeMethodHandle();
                v195 = InternalUtil.spreadOf();
                v164 = NewGlobalRef(v195);
                v195 = sub_46EF4360ED20(a1, 8179, v164);
            }
            v118 = new Object[3];
            v118[0] = v80;
            v124 = Long.valueOf();
            v118[1] = v124;
            v125 = Long.valueOf();
            v118[2] = v125;
            v129 = InternalUtil.invokeSpread();
            if (v129 == 0) {
                return false;
            }
            // label LABEL_109:
            Throw(v129);
            return false;
        }
        // label LABEL_111:
        Throw(v80);
        return false;
        // label LABEL_110:
        NativeSupport.raw(a1);
        // goto LABEL_111;
        // label LABEL_95:
        v80 = NativeSupport.raw(a1);
        // goto LABEL_96;
        // goto LABEL_94;
        v115 = NativeSupport.raw(a1);
        // goto LABEL_171;
        // label LABEL_142:
        v166 = NativeSupport.exceptionOccurred();
        // goto LABEL_146;
    }

    // native EA: 0x46ef4221c8d0  ((Ljava/lang/Object;)V)
    // lift confidence: low
    public void B(Object arg0) {
        // assembly fallback; JNI calls observed: CallStaticLongMethodA x1, ExceptionCheck x241, ExceptionClear x30, ExceptionOccurred x53, GetBooleanField x1, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x52, IsInstanceOf x24, NewGlobalRef x23, NewIntArray x1, NewObjectArray x92, NewStringUTF x46, SetBooleanField x1, SetObjectArrayElement x268, Throw x8, ThrowNew x10
        return;
    }

    // native EA: 0x46ef4222a1e0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean K(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x204, ExceptionClear x28, ExceptionOccurred x80, GetArrayLength x1, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x46, IsInstanceOf x24, NewGlobalRef x21, NewObjectArray x83, NewStringUTF x42, SetObjectArrayElement x237, Throw x6, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef42236370  ((ZJJLa/z1;)V)
    // lift confidence: medium
    private void lambda$onPacketReceived$1(boolean arg0, long arg1, long arg2, z1 arg3) {
        Object[] stack = new Object[256];
            long v17;
            long v23;
            long v24;
            long v28;
            int v30;
            long v34;
            long v36;
            long v42;
            long v51;
            long v54;
            long v62;
            long v64;
            long v70;
            long v75;
            long v83;

        v83 = arg1 ^ wJ.a;
        if (((int)(NativeSupport.raw(8213, v75))) == 0) {
            v34 = Object.lookup();
            return;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            v34.findStatic();
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, Object.class);
            v51[1] = Long.TYPE;
            v51[2] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v34;
            v64[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v64[2] = v62;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 8213, v70);
        }
        v17 = new Object[3];
        v17[0] = arg3;
        v23 = Long.valueOf();
        v17[1] = v23;
        v24 = Long.valueOf();
        v17[2] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.intValue();
        if (self.B != 0) {
            self.B.D(arg0, arg2, stack[2]);
        }
    }

    // native EA: 0x46ef42236f40  ((I)V)
    // lift confidence: high
    private void lambda$onPacketReceived$0(int arg0) {
        if (self.B != 0) {
            self.B.N(arg0);
        }
    }

    public static void T(String[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String[] G() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42237100  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42237110  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x391E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (wJ.c == 0) {
            // goto LABEL_206;
        }
        v158 = wJ.c.get(v9);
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
        if (wJ.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= wJ.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(wJ.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(wJ.b, v40, 2);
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
        if (wJ.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = wJ.d.get(v158);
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
            if (((int)(NativeSupport.raw(8227, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 8227, v119);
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
            if (((int)(NativeSupport.raw(8232, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 8232, v125);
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
                        if (((int)(NativeSupport.raw(8237, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4A0077002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 8237, v155);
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
            if (wJ.class == 0) {
                // goto LABEL_185;
            }
            if (wJ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (wJ.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, wJ.class, wJ.d);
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
        if (wJ.c == 0) {
            // goto LABEL_206;
        }
        v158 = wJ.c.putIfAbsent(v9);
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

    // native EA: 0x46ef422393f0  ((IJIIJ)I)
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

    // native EA: 0x46ef422394f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = wJ.a(v73);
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

    // native EA: 0x46ef4223a0f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (wJ.class == 0) {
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
        if (((int)(NativeSupport.raw(8240, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 8240, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(8242, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 8242, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(8243, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 8243, v86);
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

    // native EA: 0x46ef4223b360  ((JJ)I)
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
        if (wJ.class == 0) {
            // goto LABEL_138;
        }
        if (wJ.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (wJ.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= wJ.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (wJ.f[0] != 0) {
            // goto LABEL_7;
        }
        if (wJ.class == 0) {
            // goto LABEL_138;
        }
        if (wJ.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (wJ.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= wJ.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((wJ.e[0] != 0) && ((wJ.e[0] instanceof String) != 0)) {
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
                    v62 = ((-54) + ((v5 >> 35) & 0x7F)) + ((((-54) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = wJ.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (wJ.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = wJ.e[0].toCharArray();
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
                        if (wJ.class == 0) {
                            break;
                        }
                        if (wJ.f == 0) {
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
                        if (wJ.f == 0) {
                            // goto LABEL_135;
                        }
                        wJ.f[(int)v6] = v50;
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

    // native EA: 0x46ef4223c220  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x239, GetStaticObjectField x9, NewGlobalRef x113, NewString x113, SetObjectArrayElement x117, ThrowNew x5
        return;
    }

    // native EA: 0x46ef42247a10  ((JJ)Ljava/lang/Class;)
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

        v53 = wJ.a(arg0);
        v54 = v53;
        if (wJ.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= wJ.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((wJ.e[0] == 0) || (v15 = wJ.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((wJ.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (wJ.class == 0) {
            // goto LABEL_41;
        }
        if (wJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (wJ.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, wJ.class, wJ.f);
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
        if (wJ.class == 0) {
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
        if (wJ.class == 0) {
            // goto LABEL_41;
        }
        if (wJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, wJ.class, wJ.e);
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

    // native EA: 0x46ef422481f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42248670  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (wJ.class == 0) {
            // goto LABEL_4;
        }
        if (wJ.a == 0) {
            // goto LABEL_4;
        }
        v30 = wJ.a(arg0);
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
                if (wJ.class == 0) {
                    // goto LABEL_4;
                }
                if (wJ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = wJ.b(v30);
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

    // native EA: 0x46ef42248a50  ((JJ)Ljava/lang/reflect/Field;)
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

        if (wJ.class == 0) {
            // goto LABEL_4;
        }
        if (wJ.a == 0) {
            // goto LABEL_4;
        }
        v150 = wJ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wJ.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (wJ.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= wJ.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (wJ.e[0] != 0) {
            v16 = wJ.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (wJ.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (wJ.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < wJ.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (wJ.f[0] != 0) {
                        v150 = wJ.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (wJ.f[0] != 0) {
                            v150 = wJ.f[0].substring(v151);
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
                            if (wJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (wJ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = wJ.b(v150);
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
                            if (wJ.f[0] != 0) {
                                v150 = wJ.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (wJ.f[0] != 0) {
                                    v150 = wJ.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (wJ.f[0] != 0) {
                                        v150 = wJ.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = wJ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (wJ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = wJ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (wJ.e == 0) {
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
                                                if (wJ.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                wJ.e[(int)v151] = v124;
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
                                                        if (wJ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (wJ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = wJ.b(v150);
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
                                            if (wJ.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = wJ.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(8262, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 8262, v94);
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
                                                if (((int)(NativeSupport.raw(8267, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 8267, v148);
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
                                            if (wJ.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = wJ.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = wJ.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (wJ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (wJ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = wJ.b(&0xAA08B6E2AB773);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = wJ.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (wJ.class == 0) {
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
        v108 = wJ.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (wJ.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = wJ.e[0].getKey();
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

    // native EA: 0x46ef4224aa30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4224b1b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (wJ.class == 0) {
            // goto LABEL_4;
        }
        if (wJ.a == 0) {
            // goto LABEL_4;
        }
        v37 = wJ.a(arg0);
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
                if (wJ.class == 0) {
                    // goto LABEL_4;
                }
                if (wJ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = wJ.b(v37);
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

    // native EA: 0x46ef4224b610  ((JJ)Ljava/lang/reflect/Method;)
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

        if (wJ.class == 0) {
            // goto LABEL_4;
        }
        if (wJ.a == 0) {
            // goto LABEL_4;
        }
        v315 = wJ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wJ.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (wJ.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= wJ.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((wJ.e[0] == 0) || (v16 = wJ.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = wJ.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (wJ.e[0] != 0) {
                v315 = wJ.e[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (wJ.class == 0) {
            // goto LABEL_4;
        }
        if (wJ.b == 0) {
            // goto LABEL_4;
        }
        v315 = wJ.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (wJ.class == 0) {
                    // goto LABEL_4;
                }
                if (wJ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = wJ.b(v315);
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
        if (wJ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (wJ.a == 0) {
                // goto LABEL_4;
            }
            v315 = wJ.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(8293, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 8293, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = wJ.b(&0xAA08B6E2AB773);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (wJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (wJ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = wJ.b(v315);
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
                        if (wJ.e == 0) {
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
                        if (wJ.e == 0) {
                            // goto LABEL_289;
                        }
                        wJ.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(8297, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 8297, v172);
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
                        if (((int)(NativeSupport.raw(8299, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 8299, v197);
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
                        if (wJ.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = wJ.e[0].getName();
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
                        if (wJ.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = wJ.e[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(8302, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 8302, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (wJ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (wJ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = wJ.b(&0xAA08B6E2AB773);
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
            if (wJ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef4224eb30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 197)) > 0x3A) || (, !(_bittest64(&0x408000000000001, (int)(v139 + 59))))) {
            if (((int)v139) != 85) {
                if (wJ.class == 0) {
                    // goto LABEL_19;
                }
                if (wJ.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (wJ.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, wJ.class, wJ.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (wJ.e == 0) {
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
                v139 = NativeSupport.raw(a1, wJ.class, wJ.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (wJ.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, wJ.class, wJ.a, arg4);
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
                                    if (v139 == 109) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 246) {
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
        if (wJ.class == 0) {
            // goto LABEL_19;
        }
        if (wJ.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, wJ.class, wJ.c, arg4);
        v20 = env;
        if (wJ.e == 0) {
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
        v139 = NativeSupport.raw(a1, wJ.class, wJ.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (wJ.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, wJ.class, wJ.a, arg4);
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
                            case 255:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 248:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 197:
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
        if (((int)(NativeSupport.raw(8317, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 8317, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(8318, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 8318, v111);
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
        if (((int)(NativeSupport.raw(8320, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 8320, v114);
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

    // native EA: 0x46ef42250950  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = wJ.a(arg0);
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

    // native EA: 0x46ef42250fd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (wJ.class == 0) {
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
        if (wJ.class == 0) {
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
        if (((int)(NativeSupport.raw(8330, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 8330, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(8332, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 8332, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(8333, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 8333, v79);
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
            super.<init>(v86, wJ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42252180  (()V)
    // lift confidence: low
    private static void _08a3287c0ad51a83a08846edfbfdf65f() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v52;
            int v55;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v83;
            long v86;
            long v88;
            long v94;
            long v95;
            long v97;
            long v98;
            long v100;
            int v102;
            int v105;
            long v112;
            long v117;
            long v119;
            long v120;
            long v122;
            long v130;
            long v131;
            long v133;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            int v154;
            int v161;
            int v166;
            int v168;
            int v170;
            long v172;
            int v173;
            long v175;
            int v176;
            long v178;
            int v179;
            long v181;
            int v182;
            int v184;
            int v188;
            long v189;
            int v190;
            long v191;
            int v192;
            long v193;
            int v194;
            long v195;
            int v196;
            long v197;
            int v198;
            long v199;
            int v200;
            long v201;
            int v202;
            long v203;
            int v204;
            long v212;
            long v217;
            long v219;
            long v222;
            long v223;
            long v225;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            int v244;
            int v245;
            long v254;
            long v262;
            long v263;
            long v264;
            long v265;
            long v268;
            long v279;
            long v281;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            int v318;
            Object[] v319 = new Object[2];
            Object[] v321 = new Object[2];
            Object[] v323 = new Object[4];
            Object[] v325 = new Object[4];
            Object[] v326 = new Object[23];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v262 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v262 == 0) {
            // goto LABEL_272;
        }
        v262 = v262.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Oi == 0) {
            // goto LABEL_4;
        }
        v262 = odd.Oi(v262);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wJ.class == 0) {
            // goto LABEL_4;
        }
        if (wJ.a == 0) {
            // goto LABEL_4;
        }
        wJ.a = v262;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = wJ.a ^ 0x2E9757F9A5DA;
        v262 = (int)(((wJ.a ^ 0x2E9757F9A5DA) >> 32) >>> 32);
        v262 = 113;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v262 = new Object[(int)v262];
        if (v262 == 0) {
            // goto LABEL_4;
        }
        if (wJ.e == 0) {
            // goto LABEL_4;
        }
        wJ.e = v262;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v262 = 113;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v262 = new String[(int)v262];
        if (v262 == 0) {
            // goto LABEL_4;
        }
        if (wJ.f == 0) {
            // goto LABEL_4;
        }
        wJ.f = v262;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wJ.a == 0) {
            // goto LABEL_4;
        }
        wJ.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v264.m256i_i64[0] = v25;
        v264.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v264.m256i_i64[0] == 0) {
            // goto LABEL_272;
        }
        super.<init>(v264.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wJ.class == 0) {
            // goto LABEL_4;
        }
        if (wJ.d == 0) {
            // goto LABEL_4;
        }
        wJ.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v264.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(8337, v283))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v59.findStatic();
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
            v76 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v76[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v83 = GetStaticObjectField(Long.class);
            v76[1] = v83;
            v76[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v88 = new Object[3];
            v88[0] = v59;
            v88[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v283 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v283 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v283);
            v283 = sub_46EF4360ED20(a1, 8337, v94);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8339, v289))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v95 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v289 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v289);
            v41 = sub_46EF4360ED20(a1, 8339, v97);
        }
        v262 = Cipher.getInstance(v41);
        v263 = (int)(((int)(v262 >>> 32)) >>> 32);
        v263 = 2;
        if (((int)(NativeSupport.raw(8340, v288))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v288 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v288);
            v46 = sub_46EF4360ED20(a1, 8340, v100);
        }
        v264.m256i_i64[0] = v46;
        v264.m256i_i64[0] = SecretKeyFactory.getInstance(v264);
        v264.m256i_i32[2] = 8;
        v50 = new byte[8];
        v264.m256i_i64[1] = v50;
        if (v50 != 0) {
            v264.m256i_i64[2] = v50;
            v264.m256i_i32[6] = 0;
            v52 = HIBYTE(wJ.a);
            v265 = (int)(((int)(v52 >>> 32)) >>> 32);
            v265 = (byte)v52;
            if ((v264.m256i_i32[6] >= v50.length) || (v264.m256i_i32[6] < 0)) {
                // label LABEL_260:
                // goto LABEL_273;
            }
            NativeSupport.setByteArrayRegion(v50, v264.m256i_u32[6], 1, v265);
            do {
                v264.m256i_i64[2] = v264.m256i_i64[1];
                v264.m256i_i32[6] = 1;
                v265 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v264.m256i_i64[1] == 0) {
                    // goto LABEL_272;
                }
                v105 = v264.m256i_i64[1].length;
                if ((v264.m256i_i32[6] >= v105) || (v264.m256i_i32[6] < 0)) {
                    // goto LABEL_260;
                }
                NativeSupport.setByteArrayRegion(v264.m256i_i64[1], v264.m256i_u32[6], 1, v265);
                if (0 >= 0xFF) {
                    v318 = *v264.m256i_i8;
                    *v264.m256i_i8 = v318;
                } else {
                    v102 = 0 + 1;
                }
                v264.m256i_i32[4] = ++v55;
                v264.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v264.m256i_i64[2] = new DESKeySpec();
            if (v264.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v264.m256i_u64[2]) = *(v264.m256i_u64[1]);
            v264.m256i_i64[1] = v264.m256i_i64[3];
            v264.m256i_i64[2] = v264.m256i_i64[3];
            v264.m256i_i64[3] = v264.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v264.m256i_i64[2] == 0) {
                // goto LABEL_272;
            }
            super.<init>(v264.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v264.m256i_i64[0] == 0) {
                // goto LABEL_272;
            }
            v264.m256i_i64[0] = v264.m256i_i64[0].generateSecret(v264.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v112 = new IvParameterSpec();
            v264.m256i_i64[1] = v112;
            if (v112 == 0) {
                // goto LABEL_4;
            }
            v264.m256i_i64[2] = v112;
            v264.m256i_i32[6] = 8;
            v264.m256i_i64[3] = new byte[8];
            if (v264.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v264.m256i_i64[2] == 0) {
                // goto LABEL_272;
            }
            super.<init>(v264.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v262 == 0) {
                // label LABEL_272:
                // label LABEL_273:
                // goto LABEL_4;
            }
            v262.init(v263);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v262 = 9;
            v117 = new long[9];
            if (v117 == 0) {
                // goto LABEL_4;
            }
            v262 = 0;
            if (((int)(NativeSupport.raw(8342, v287))) != 0) {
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
                v120 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v287 = v120.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v122 = NewGlobalRef(v287);
                v119 = sub_46EF4360ED20(a1, 8342, v122);
            }
            v262 = sub_46EF4360F510(a1, v119);
            v263 = 0;
            v264.m256i_i32[0] = 8;
            // label LABEL_133:
            v268 = v262;
            v281 = 8;
            if (v119 == 0) {
                // goto LABEL_272;
            }
            v262 = v119.substring(v263);
            if (((int)(NativeSupport.raw(8346, v286))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v131 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v286 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v133 = NewGlobalRef(v286);
                v130 = sub_46EF4360ED20(a1, 8346, v133);
            }
            if (v262 != 0) {
                v262 = v262.getBytes(v130);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v263 = 0;
                v264.m256i_i64[0] = v262;
                v264.m256i_i32[2] = 0;
                if (v262 != 0) {
                    if ((v264.m256i_i32[2] < v262.length) && (v264.m256i_i32[2] >= 0)) {
                        v137 = GetPrimitiveArrayCritical(v262, 0);
                        v264.m256i_i32[0] = *(v137 + v264.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v262, v137, 2);
                        v264.m256i_i64[0] = ((long)v264.m256i_u32[0]) << 56;
                        v264.m256i_i64[1] = v262;
                        v264.m256i_i32[4] = 1;
                        if ((v264.m256i_i32[4] < v262.length) && (v264.m256i_i32[4] >= 0)) {
                            v139 = GetPrimitiveArrayCritical(v262, 0);
                            v264.m256i_i32[2] = *(v139 + v264.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v262, v139, 2);
                            v264.m256i_i64[2] = 2;
                            v264.m256i_i64[0] = ((long)v264.m256i_u8[8]) << 48;
                            v264.m256i_i64[1] = v262;
                            if ((v264.m256i_i32[4] < v262.length) && (v264.m256i_i32[4] >= 0)) {
                                v141 = GetPrimitiveArrayCritical(v262, 0);
                                v264.m256i_i32[2] = *(v141 + v264.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v262, v141, 2);
                                v264.m256i_i64[2] = 3;
                                v264.m256i_i64[0] = ((long)v264.m256i_u8[8]) << 40;
                                v264.m256i_i64[1] = v262;
                                if ((v264.m256i_i32[4] < v262.length) && (v264.m256i_i32[4] >= 0)) {
                                    v143 = GetPrimitiveArrayCritical(v262, 0);
                                    v264.m256i_i32[2] = *(v143 + v264.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v262, v143, 2);
                                    v264.m256i_i64[2] = 4;
                                    v264.m256i_i64[0] = ((long)v264.m256i_u8[8]) << 32;
                                    v264.m256i_i64[1] = v262;
                                    if ((v264.m256i_i32[4] < v262.length) && (v264.m256i_i32[4] >= 0)) {
                                        v145 = GetPrimitiveArrayCritical(v262, 0);
                                        v264.m256i_i32[2] = *(v145 + v264.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v262, v145, 2);
                                        v264.m256i_i64[2] = 5;
                                        v264.m256i_i64[0] = (int)(v264.m256i_i32[2] << 24);
                                        v264.m256i_i64[1] = v262;
                                        if ((v264.m256i_i32[4] < v262.length) && (v264.m256i_i32[4] >= 0)) {
                                            v147 = GetPrimitiveArrayCritical(v262, 0);
                                            v264.m256i_i32[2] = *(v147 + v264.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v262, v147, 2);
                                            v264.m256i_i64[2] = 6;
                                            v264.m256i_i64[0] = v264.m256i_u8[8] << 16;
                                            v264.m256i_i64[1] = v262;
                                            if ((v264.m256i_i32[4] < v262.length) && (v264.m256i_i32[4] >= 0)) {
                                                v149 = GetPrimitiveArrayCritical(v262, 0);
                                                v264.m256i_i32[2] = *(v149 + v264.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v262, v149, 2);
                                                v264.m256i_i64[2] = 7;
                                                v264.m256i_i64[0] = (int)(v264.m256i_i16[4] << 8);
                                                v264.m256i_i64[1] = v262;
                                                if ((v264.m256i_i32[4] < v262.length) && (v264.m256i_i32[4] >= 0)) {
                                                    v151 = GetPrimitiveArrayCritical(v262, 0);
                                                    v264.m256i_i32[2] = *(v151 + v264.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v262, v151, 2);
                                                    v264.m256i_i64[0] = v264.m256i_u8[8];
                                                    v264.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v264.m256i_u64[1]) = *v264.m256i_i8;
                                                    v264.m256i_i64[0] = v264.m256i_i64[2];
                                                    v264.m256i_i32[2] = 8;
                                                    v153 = new byte[8];
                                                    v264.m256i_i64[1] = v153;
                                                    if (v153 != 0) {
                                                        v154 = 0 + 1;
                                                        while (1) {
                                                            v279 = v281;
                                                            v268 = v268;
                                                            v264.m256i_i64[2] = v153;
                                                            v264.m256i_i32[6] = 0;
                                                            v265 = (int)(SHIBYTE(v264.m256i_i64[1]));
                                                            v166 = jni_558(a1);
                                                            if (v264.m256i_i32[6] >= v166) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v153, v264.m256i_u32[6], 1, v265);
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v264.m256i_i32[6] = 1;
                                                            v265 = (int)(SBYTE6(v264.m256i_i64[1]));
                                                            v168 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[6] >= v168) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v264.m256i_i64[1], v264.m256i_u32[6], 1, v265);
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v264.m256i_i32[6] = 2;
                                                            v265 = (int)(SBYTE5(v264.m256i_i64[1]));
                                                            v170 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[6] >= v170) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v264.m256i_i64[1], v264.m256i_u32[6], 1, v265);
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v264.m256i_i32[6] = 3;
                                                            v172 = (int)(v264.m256i_i64[1] >>> 32);
                                                            v172 = SBYTE4(v264.m256i_i64[1]);
                                                            v173 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[6] >= v173) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v264.m256i_i64[1], v264.m256i_u32[6], 1, v172);
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v264.m256i_i32[6] = 4;
                                                            v175 = v264.m256i_i64[1] >> 24;
                                                            v175 = SBYTE3(v264.m256i_i64[1]);
                                                            v176 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[6] >= v176) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v264.m256i_i64[1], v264.m256i_u32[6], 1, v175);
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v264.m256i_i32[6] = 5;
                                                            v178 = v264.m256i_i64[1] >> 16;
                                                            v178 = SBYTE2(v264.m256i_i64[1]);
                                                            v179 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[6] >= v179) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v264.m256i_i64[1], v264.m256i_u32[6], 1, v178);
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v264.m256i_i32[6] = 6;
                                                            v181 = v264.m256i_i64[1] >> 8;
                                                            v181 = SBYTE1(v264.m256i_i64[1]);
                                                            v182 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[6] >= v182) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v264.m256i_i64[1], v264.m256i_u32[6], 1, v181);
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v264.m256i_i32[6] = 7;
                                                            v265 = (int)(((int)(v264.m256i_i64[1] >>> 32)) >>> 32);
                                                            v265 = (byte)v264.m256i_i64[1];
                                                            v184 = v264.m256i_i64[1].length;
                                                            if ((v264.m256i_i32[6] >= v184) || (v264.m256i_i32[6] < 0)) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v264.m256i_i64[1], v264.m256i_u32[6], 1, v265);
                                                            v264.m256i_i64[1] = v262;
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v264.m256i_i64[1] == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v264.m256i_i64[1] = v264.m256i_i64[1].doFinal(v264.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v264.m256i_i32[4] = 0;
                                                            if (v264.m256i_i64[1] == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v188 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[4] >= v188) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v264.m256i_i64[1], 0);
                                                            v264.m256i_i32[2] = *(v189 + v264.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264.m256i_i64[1], v189, 2);
                                                            v264.m256i_i64[1] = ((long)v264.m256i_u32[2]) << 56;
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v264.m256i_i32[6] = 1;
                                                            v190 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[6] >= v190) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v264.m256i_i64[1], 0);
                                                            v264.m256i_i32[4] = *(v191 + v264.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v264.m256i_i64[1], v191, 2);
                                                            v264.m256i_i64[3] = 2;
                                                            v264.m256i_i64[1] = ((long)v264.m256i_u8[16]) << 48;
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v192 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[6] >= v192) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v264.m256i_i64[1], 0);
                                                            v264.m256i_i32[4] = *(v193 + v264.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v264.m256i_i64[1], v193, 2);
                                                            v264.m256i_i64[3] = 3;
                                                            v264.m256i_i64[1] = ((long)v264.m256i_u8[16]) << 40;
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v194 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[6] >= v194) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v264.m256i_i64[1], 0);
                                                            v264.m256i_i32[4] = *(v195 + v264.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v264.m256i_i64[1], v195, 2);
                                                            v264.m256i_i64[3] = 4;
                                                            v264.m256i_i64[1] = ((long)v264.m256i_u8[16]) << 32;
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v196 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[6] >= v196) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v264.m256i_i64[1], 0);
                                                            v264.m256i_i32[4] = *(v197 + v264.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v264.m256i_i64[1], v197, 2);
                                                            v264.m256i_i64[3] = 5;
                                                            v264.m256i_i64[1] = (int)(v264.m256i_i32[4] << 24);
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v198 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[6] >= v198) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v199 = GetPrimitiveArrayCritical(v264.m256i_i64[1], 0);
                                                            v264.m256i_i32[4] = *(v199 + v264.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v264.m256i_i64[1], v199, 2);
                                                            v264.m256i_i64[3] = 6;
                                                            v264.m256i_i64[1] = v264.m256i_u8[16] << 16;
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v200 = v264.m256i_i64[1].length;
                                                            if (v264.m256i_i32[6] >= v200) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v201 = GetPrimitiveArrayCritical(v264.m256i_i64[1], 0);
                                                            v264.m256i_i32[4] = *(v201 + v264.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v264.m256i_i64[1], v201, 2);
                                                            v264.m256i_i64[3] = 7;
                                                            v264.m256i_i64[1] = (int)(v264.m256i_i16[8] << 8);
                                                            v264.m256i_i64[2] = v264.m256i_i64[1];
                                                            v202 = v264.m256i_i64[1].length;
                                                            if ((v264.m256i_i32[6] >= v202) || (v264.m256i_i32[6] < 0)) {
                                                                // goto LABEL_260;
                                                            }
                                                            v203 = GetPrimitiveArrayCritical(v264.m256i_i64[1], 0);
                                                            v264.m256i_i32[4] = *(v203 + v264.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v264.m256i_i64[1], v203, 2);
                                                            v264.m256i_i64[3] = 255;
                                                            v264.m256i_i64[1] = v264.m256i_u8[16];
                                                            *(v264.m256i_u64[1]) = *v264.m256i_i8;
                                                            v264.m256i_i64[0] = v264.m256i_i64[2];
                                                            if (v102 >= 0xFF) {
                                                            } else {
                                                                v204 = v102 + 1;
                                                            }
                                                            if (v264.m256i_i32[2] != 0) {
                                                                if (v117 == 0) {
                                                                    // goto LABEL_272;
                                                                }
                                                                if ((((int)v263) >= v117.length) || (((int)v263) < 0)) {
                                                                    // goto LABEL_260;
                                                                }
                                                                SetLongArrayRegion(v117, (int)v263, 1, v264.m256i_i64[0]);
                                                                v262 = v279;
                                                                v263 = v268;
                                                                if (((int)v279) < ((int)v268)) {
                                                                    if (v204 == 255) {
                                                                    } else {
                                                                        v244 = v204 + 1;
                                                                    }
                                                                    v263 = v279;
                                                                    v245 = v279 + 8;
                                                                    v264.m256i_i32[0] = v279 + 8;
                                                                    // goto LABEL_133;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(8348, v285))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v217 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v285 = v217.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v219 = NewGlobalRef(v285);
                                                                    v212 = sub_46EF4360ED20(a1, 8348, v219);
                                                                }
                                                                v262 = sub_46EF4360F510(a1, v212);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v262 == 0) {
                                                                    // goto LABEL_272;
                                                                }
                                                                if ((((int)v212) >= v262.length) || (((int)v212) < 0)) {
                                                                    // goto LABEL_260;
                                                                }
                                                                SetLongArrayRegion(v117, (int)v212, 1, v264.m256i_i64[0]);
                                                                v262 = v279;
                                                                v263 = v268;
                                                                if (((int)v279) >= ((int)v268)) {
                                                                    wJ.b = v117;
                                                                    v254 = new ConcurrentHashMap();
                                                                    if (v254 != 0) {
                                                                        if (v254 == 0) {
                                                                            // goto LABEL_272;
                                                                        }
                                                                        super.<init>();
                                                                        wJ.c = v254;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v204 == 255) {
                                                                    // goto LABEL_224;
                                                                }
                                                                ++v204;
                                                            }
                                                            // label LABEL_224:
                                                            v279 = 0;
                                                            v263 = v279;
                                                            v161 = v279 + 8;
                                                            v264.m256i_i32[0] = v279 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v119 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v262 = v119.substring(v263);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(8350, v284))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v223 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v284 = v223.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v225 = NewGlobalRef(v284);
                                                                v222 = sub_46EF4360ED20(a1, 8350, v225);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v262 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v262 = v262.getBytes(v222);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v263 = v154;
                                                            v264.m256i_i64[0] = v262;
                                                            v264.m256i_i32[2] = 0;
                                                            if (v262 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            if (v264.m256i_i32[2] >= v262.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[2] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v228 = GetPrimitiveArrayCritical(v262, 0);
                                                            v264.m256i_i32[0] = *(v228 + v264.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v262, v228, 2);
                                                            v264.m256i_i64[0] = ((long)v264.m256i_u32[0]) << 56;
                                                            v264.m256i_i64[1] = v262;
                                                            v264.m256i_i32[4] = 1;
                                                            if (v264.m256i_i32[4] >= v262.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v230 = GetPrimitiveArrayCritical(v262, 0);
                                                            v264.m256i_i32[2] = *(v230 + v264.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v262, v230, 2);
                                                            v264.m256i_i64[2] = 2;
                                                            v264.m256i_i64[0] = ((long)v264.m256i_u8[8]) << 48;
                                                            v264.m256i_i64[1] = v262;
                                                            if (v264.m256i_i32[4] >= v262.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v232 = GetPrimitiveArrayCritical(v262, 0);
                                                            v264.m256i_i32[2] = *(v232 + v264.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v262, v232, 2);
                                                            v264.m256i_i64[2] = 3;
                                                            v264.m256i_i64[0] = ((long)v264.m256i_u8[8]) << 40;
                                                            v264.m256i_i64[1] = v262;
                                                            if (v264.m256i_i32[4] >= v262.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v234 = GetPrimitiveArrayCritical(v262, 0);
                                                            v264.m256i_i32[2] = *(v234 + v264.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v262, v234, 2);
                                                            v264.m256i_i64[2] = 4;
                                                            v264.m256i_i64[0] = ((long)v264.m256i_u8[8]) << 32;
                                                            v264.m256i_i64[1] = v262;
                                                            if (v264.m256i_i32[4] >= v262.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v236 = GetPrimitiveArrayCritical(v262, 0);
                                                            v264.m256i_i32[2] = *(v236 + v264.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v262, v236, 2);
                                                            v264.m256i_i64[2] = 5;
                                                            v264.m256i_i64[0] = (int)(v264.m256i_i32[2] << 24);
                                                            v264.m256i_i64[1] = v262;
                                                            if (v264.m256i_i32[4] >= v262.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v238 = GetPrimitiveArrayCritical(v262, 0);
                                                            v264.m256i_i32[2] = *(v238 + v264.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v262, v238, 2);
                                                            v264.m256i_i64[2] = 6;
                                                            v264.m256i_i64[0] = v264.m256i_u8[8] << 16;
                                                            v264.m256i_i64[1] = v262;
                                                            if (v264.m256i_i32[4] >= v262.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v264.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v240 = GetPrimitiveArrayCritical(v262, 0);
                                                            v264.m256i_i32[2] = *(v240 + v264.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v262, v240, 2);
                                                            v264.m256i_i64[2] = 7;
                                                            v264.m256i_i64[0] = (int)(v264.m256i_i16[4] << 8);
                                                            v264.m256i_i64[1] = v262;
                                                            if ((v264.m256i_i32[4] >= v262.length) || (v264.m256i_i32[4] < 0)) {
                                                                // goto LABEL_260;
                                                            }
                                                            v242 = GetPrimitiveArrayCritical(v262, 0);
                                                            v264.m256i_i32[2] = *(v242 + v264.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v262, v242, 2);
                                                            *v264.m256i_i8 = v264.m256i_u8[8] | ((int)v264.m256i_u64[0]);
                                                            *(v264.m256i_u64[1]) = *v264.m256i_i8;
                                                            v264.m256i_i64[0] = v264.m256i_i64[2];
                                                            v264.m256i_i32[2] = 8;
                                                            v264.m256i_i64[1] = new byte[8];
                                                            v154 = v154 + 1;
                                                            if (v264.m256i_i64[1] == 0) {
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
                    // goto LABEL_260;
                }
            }
            // goto LABEL_272;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
