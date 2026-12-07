package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/oS
public class oS {

     Ra e; // La/Ra;
     Ra T; // La/Ra;
     Ra P; // La/Ra;
     Ra y; // La/Ra;
     Ra Z; // La/Ra;
     Ra w; // La/Ra;
     Ra K; // La/Ra;
     float J; // F
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public oS() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e534470  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void i(Object[] arg0) {
            byte v11;
            byte v19;
            byte v24;
            long v30;
            long v35;
            long v36;
            long v40;
            long v48;
            long v53;
            long v55;
            long v56;
            long v57;
            long v62;
            long v63;
            long v72;
            long v74;
            long v76;
            long v82;
            long v90;
            long v108;
            long v110;
            long v116;
            long v119;
            long v124;
            long v126;
            long v127;
            long v128;
            long v133;
            long v134;
            long v141;
            long v144;
            long v146;
            long v147;
            long v153;
            long v155;
            long v162;
            long v168;
            long v177;
            long v180;
            long v182;
            long v188;
            long v191;
            long v197;
            long v198;
            long v199;
            long v200;
            long v206;
            long v207;
            long v212;
            long v217;
            long v219;
            long v225;
            long v233;
            long v239;
            long v248;
            long v251;
            long v253;
            long v259;
            long v262;
            long v268;
            long v269;
            long v270;
            long v271;
            long v277;
            long v278;
            long v286;
            long v288;
            long v294;
            long v302;
            long v308;
            long v317;
            long v320;
            long v322;
            long v328;
            long v331;
            long v337;
            long v338;
            long v339;
            long v340;
            long v346;
            long v347;
            long v355;
            long v357;
            long v363;
            long v371;
            long v377;
            long v386;
            long v389;
            long v391;
            long v397;
            long v400;
            long v406;
            long v407;
            long v408;
            long v409;
            long v415;
            long v416;
            long v424;
            long v426;
            long v432;
            long v439;
            long v445;
            long v454;
            long v457;
            long v459;
            long v465;
            long v468;
            long v474;
            long v475;
            long v476;
            long v477;
            long v483;
            long v484;
            long v489;
            long v491;
            long v493;
            long v496;
            long v502;
            long v505;
            long v511;
            long v514;
            long v516;
            long v522;
            long v528;
            long v530;
            long v536;
            long v545;
            long v563;
            long v565;
            long v571;
            long v615;
            long v617;
            long v618;
            long v625;
            long v627;
            long v633;
            long v635;
            long v640;
            long v643;
            long v645;
            long v651;
            long v653;
            long v654;
            long v660;
            long v661;
            long v663;
            long v665;
            byte v667;
            long v668;
            long v672;
            long v694;
            long v696;
            long v701;
            long v703;
            long v710;
            long v718;
            long v730;
            long v732;
            long v738;
            long v740;
            long v744;
            long v749;
            long v750;
            long v820;
            long v821;
            long v822;
            long v823;
            long v824;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Float;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_700;
        }
        arg0[1].floatValue();
        if (arg0.length <= 2) {
            // label LABEL_14:
            // goto LABEL_701;
        }
        v19 = arg0[2] instanceof Long;
        if (v19 == 0) {
            // goto LABEL_422;
        }
        if (arg0[2] == 0) {
            // goto LABEL_700;
        }
        arg0[2].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_14;
        }
        v24 = arg0[0] instanceof Float;
        if (v24 == 0) {
            // label LABEL_422:
            // goto LABEL_701;
        }
        if (arg0[0] == 0) {
            // label LABEL_700:
            // label LABEL_701:
            return;
        }
        arg0[0].floatValue();
        sub_46EF4360F650(a1);
        sub_46EF4360F650(a1);
        sub_46EF4360F650(a1);
        if (((int)(NativeSupport.raw(25471, v820))) == 0) {
            v491 = Object.lookup();
            return;
            v493 = new Class[3];
            v496 = env;
            NativeSupport.raw(a1, v493, 0, MethodHandles.Lookup.class);
            v493[1] = String.class;
            v493[2] = MethodType.class;
            v502 = MethodType.methodType();
            v821 = v491.findStatic();
            return;
            v505 = new Class[2];
            v511 = GetStaticObjectField(Long.class);
            v505[0] = v511;
            v505[1] = Long.TYPE;
            v514 = MethodType.methodType();
            v516 = new Object[3];
            v516[0] = v491;
            v516[1] = "\u00fc";
            v516[2] = v514;
            v820 = InternalUtil.invokeMethodHandle();
            v820 = InternalUtil.spreadOf();
            v522 = NewGlobalRef(v820);
            v820 = sub_46EF4360ED20(a1, 25471, v522);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        sub_46EF4360F650(a1);
        if (self == 0) {
        }
        self.J = arg0;
        if (self == 0) {
        }
        sub_46EF4360F650(a1);
        sub_46EF4360F650(a1);
        if (self == 0) {
        }
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(25472, v820))) == 0) {
            v528 = Object.lookup();
            v530 = new Class[3];
            v530[0] = MethodHandles.Lookup.class;
            v530[1] = String.class;
            v530[2] = MethodType.class;
            v536 = MethodType.methodType();
            v821 = v528.findStatic();
            v545 = new Class[7];
            v545[0] = Object.class;
            v545[1] = Float.TYPE;
            v545[2] = Float.TYPE;
            v545[3] = Float.TYPE;
            v545[4] = Float.TYPE;
            v545[5] = Long.TYPE;
            v545[6] = Long.TYPE;
            v563 = MethodType.methodType();
            v565 = new Object[3];
            v565[0] = v528;
            v565[1] = "\u00d0";
            v565[2] = v563;
            v820 = InternalUtil.invokeMethodHandle();
            v820 = InternalUtil.spreadOf();
            v571 = NewGlobalRef(v820);
            v820 = sub_46EF4360ED20(a1, 25472, v571);
        }
        v48 = new Object[7];
        v48[0] = self.e;
        v53 = Float.valueOf();
        v48[1] = v53;
        v55 = Float.valueOf();
        v48[2] = v55;
        v56 = Float.valueOf();
        v48[3] = v56;
        v57 = Float.valueOf();
        v48[4] = v57;
        v62 = Long.valueOf();
        v48[5] = v62;
        v63 = Long.valueOf();
        v48[6] = v63;
        InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (self == 0) {
        }
        v72 = env;
        NativeSupport.raw(a1, self);
        if (((int)(NativeSupport.raw(25473, v820))) == 0) {
            v74 = Object.lookup();
            return;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v82 = MethodType.methodType();
            return;
            v823 = v74.findStatic();
            v90 = new Class[7];
            v90[0] = Object.class;
            v90[1] = Float.TYPE;
            v90[2] = Float.TYPE;
            v90[3] = Float.TYPE;
            v90[4] = Float.TYPE;
            v90[5] = Long.TYPE;
            v90[6] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v74;
            v110[1] = "\u00d0";
            v110[2] = v108;
            v820 = InternalUtil.invokeMethodHandle();
            v820 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v820);
            v820 = sub_46EF4360ED20(a1, 25473, v116);
        }
        v119 = new Object[7];
        v119[0] = self.T;
        v124 = Float.valueOf();
        v119[1] = v124;
        v126 = Float.valueOf();
        v119[2] = v126;
        v127 = Float.valueOf();
        v119[3] = v127;
        v128 = Float.valueOf();
        v119[4] = v128;
        v133 = Long.valueOf();
        v119[5] = v133;
        v134 = Long.valueOf();
        v119[6] = v134;
        InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (self == 0) {
        }
        if (self == 0) {
            v141 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_462;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
        }
        if (oS.class == 0) {
            // goto LABEL_496;
        }
        v141 = env;
        if (self.P == 0) {
            // goto LABEL_462;
        }
        v821 = NativeSupport.raw(a1, self, self.P);
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (((int)(NativeSupport.raw(25475, v820))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_496;
            }
            if (lookup == 0) {
                // goto LABEL_496;
            }
            v144 = Object.lookup();
            // goto LABEL_496;
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_461;
            }
            v147 = NativeSupport.raw(a1, 3, Class.class, 0);
            v146 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
            v146 = env;
            if (String.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v147, 1, String.class);
            v146 = env;
            if (MethodType.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v147, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_496;
            }
            v153 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            // goto LABEL_496;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_496;
            }
            v155 = env;
            if (self.findStatic == 0) {
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, "a");
            v822 = v144.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (Void.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_462;
            }
            v824 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_461;
            }
            v162 = NativeSupport.raw(a1, 7, Class.class, 0);
            v146 = env;
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v162, 0, Object.class);
            if (Float.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_462;
            }
            v168 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v162[1] = v168;
            v162[2] = Float.TYPE;
            v162[3] = Float.TYPE;
            v162[4] = Float.TYPE;
            if (Long.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_462;
            }
            v177 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v162[5] = v177;
            v162[6] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_496;
            }
            v180 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            v146 = env;
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            v182 = NativeSupport.raw(a1, 3, Object.class, 0, v162, v153);
            v182[0] = v144;
            v182[1] = "\u00d0";
            v182[2] = v180;
            if (InternalUtil.class == 0) {
                // goto LABEL_496;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_496;
            }
            v820 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_496;
            }
            v820 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            v188 = NewGlobalRef(v820);
            v820 = sub_46EF4360ED20(a1, 25475, v188);
        }
        v146 = env;
        if (Object.class == 0) {
            // goto LABEL_461;
        }
        v191 = NativeSupport.raw(a1, 7, Object.class, 0);
        v191[0] = v821;
        if (Float.class == 0) {
            // goto LABEL_496;
        }
        if (Float.class == 0) {
            // goto LABEL_496;
        }
        if (Float.valueOf == 0) {
            // goto LABEL_496;
        }
        v197 = Float.valueOf();
        v191[1] = v197;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v198 = Float.valueOf();
        v191[2] = v198;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v199 = Float.valueOf();
        v191[3] = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v200 = Float.valueOf();
        v191[4] = v200;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (Long.class == 0) {
            // goto LABEL_496;
        }
        if (Long.class == 0) {
            // goto LABEL_496;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_496;
        }
        v206 = Long.valueOf();
        v191[5] = v206;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v207 = Long.valueOf();
        v191[6] = v207;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_496;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_496;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_496;
        }
        InternalUtil.invokeSpread();
        v212 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_421;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_496;
        }
        if (self == 0) {
            v141 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_462;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
        }
        if (oS.class == 0) {
            // goto LABEL_496;
        }
        v141 = env;
        if (self.y == 0) {
            // goto LABEL_462;
        }
        v821 = NativeSupport.raw(a1, self, self.y);
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (((int)(NativeSupport.raw(25477, v820))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_496;
            }
            if (lookup == 0) {
                // goto LABEL_496;
            }
            v217 = Object.lookup();
            // goto LABEL_496;
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_461;
            }
            v219 = NativeSupport.raw(a1, 3, Class.class, 0);
            v146 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
            v146 = env;
            if (String.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v219, 1, String.class);
            v146 = env;
            if (MethodType.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v219, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_496;
            }
            v225 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            // goto LABEL_496;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_496;
            }
            v155 = env;
            if (self.findStatic == 0) {
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, "a");
            v822 = v217.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (Void.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_462;
            }
            v824 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_461;
            }
            v233 = NativeSupport.raw(a1, 7, Class.class, 0);
            v146 = env;
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v233, 0, Object.class);
            if (Float.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_462;
            }
            v239 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v233[1] = v239;
            v233[2] = Float.TYPE;
            v233[3] = Float.TYPE;
            v233[4] = Float.TYPE;
            if (Long.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_462;
            }
            v248 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v233[5] = v248;
            v233[6] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_496;
            }
            v251 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            v146 = env;
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            v253 = NativeSupport.raw(a1, 3, Object.class, 0, v233, v225);
            v253[0] = v217;
            v253[1] = "\u00d0";
            v253[2] = v251;
            if (InternalUtil.class == 0) {
                // goto LABEL_496;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_496;
            }
            v820 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_496;
            }
            v820 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            v259 = NewGlobalRef(v820);
            v820 = sub_46EF4360ED20(a1, 25477, v259);
        }
        v146 = env;
        if (Object.class == 0) {
            // goto LABEL_461;
        }
        v262 = NativeSupport.raw(a1, 7, Object.class, 0);
        v262[0] = v821;
        if (Float.class == 0) {
            // goto LABEL_496;
        }
        if (Float.class == 0) {
            // goto LABEL_496;
        }
        if (Float.valueOf == 0) {
            // goto LABEL_496;
        }
        v268 = Float.valueOf();
        v262[1] = v268;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v269 = Float.valueOf();
        v262[2] = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v270 = Float.valueOf();
        v262[3] = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v271 = Float.valueOf();
        v262[4] = v271;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (Long.class == 0) {
            // goto LABEL_496;
        }
        if (Long.class == 0) {
            // goto LABEL_496;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_496;
        }
        v277 = Long.valueOf();
        v262[5] = v277;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v278 = Long.valueOf();
        v262[6] = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_496;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_496;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_496;
        }
        InternalUtil.invokeSpread();
        v212 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_421;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_496;
        }
        if (self == 0) {
            v141 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_462;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
        }
        if (oS.class == 0) {
            // goto LABEL_496;
        }
        v141 = env;
        if (self.Z == 0) {
            // goto LABEL_462;
        }
        v821 = NativeSupport.raw(a1, self, self.Z);
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (((int)(NativeSupport.raw(25479, v820))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_496;
            }
            if (lookup == 0) {
                // goto LABEL_496;
            }
            v286 = Object.lookup();
            // goto LABEL_496;
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_461;
            }
            v288 = NativeSupport.raw(a1, 3, Class.class, 0);
            v146 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v288, 0, MethodHandles.Lookup.class);
            v146 = env;
            if (String.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v288, 1, String.class);
            v146 = env;
            if (MethodType.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v288, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_496;
            }
            v294 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            // goto LABEL_496;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_496;
            }
            v155 = env;
            if (self.findStatic == 0) {
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, "a");
            v822 = v286.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (Void.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_462;
            }
            v824 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_461;
            }
            v302 = NativeSupport.raw(a1, 7, Class.class, 0);
            v146 = env;
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v302, 0, Object.class);
            if (Float.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_462;
            }
            v308 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v302[1] = v308;
            v302[2] = Float.TYPE;
            v302[3] = Float.TYPE;
            v302[4] = Float.TYPE;
            if (Long.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_462;
            }
            v317 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v302[5] = v317;
            v302[6] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_496;
            }
            v320 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            v146 = env;
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            v322 = NativeSupport.raw(a1, 3, Object.class, 0, v302, v294);
            v322[0] = v286;
            v322[1] = "\u00d0";
            v322[2] = v320;
            if (InternalUtil.class == 0) {
                // goto LABEL_496;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_496;
            }
            v820 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_496;
            }
            v820 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            v328 = NewGlobalRef(v820);
            v820 = sub_46EF4360ED20(a1, 25479, v328);
        }
        v146 = env;
        if (Object.class == 0) {
            // goto LABEL_461;
        }
        v331 = NativeSupport.raw(a1, 7, Object.class, 0);
        v331[0] = v821;
        if (Float.class == 0) {
            // goto LABEL_496;
        }
        if (Float.class == 0) {
            // goto LABEL_496;
        }
        if (Float.valueOf == 0) {
            // goto LABEL_496;
        }
        v337 = Float.valueOf();
        v331[1] = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v338 = Float.valueOf();
        v331[2] = v338;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v339 = Float.valueOf();
        v331[3] = v339;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v340 = Float.valueOf();
        v331[4] = v340;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (Long.class == 0) {
            // goto LABEL_496;
        }
        if (Long.class == 0) {
            // goto LABEL_496;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_496;
        }
        v346 = Long.valueOf();
        v331[5] = v346;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v347 = Long.valueOf();
        v331[6] = v347;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_496;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_496;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_496;
        }
        InternalUtil.invokeSpread();
        v212 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_421;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_496;
        }
        if (self == 0) {
            v141 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_462;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
        }
        if (oS.class == 0) {
            // goto LABEL_496;
        }
        v141 = env;
        if (self.w == 0) {
            // label LABEL_462:
            v489 = NativeSupport.raw(a1);
            // goto LABEL_497;
        }
        v821 = NativeSupport.raw(a1, self, self.w);
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (((int)(NativeSupport.raw(25481, v820))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_496;
            }
            if (lookup == 0) {
                // goto LABEL_496;
            }
            v355 = Object.lookup();
            // goto LABEL_496;
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_461;
            }
            v357 = NativeSupport.raw(a1, 3, Class.class, 0);
            v146 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v357, 0, MethodHandles.Lookup.class);
            v146 = env;
            if (String.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v357, 1, String.class);
            v146 = env;
            if (MethodType.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v357, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_496;
            }
            v363 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            // goto LABEL_496;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_496;
            }
            v155 = env;
            if (self.findStatic == 0) {
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, "a");
            v822 = v355.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (Void.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_462;
            }
            v824 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_461;
            }
            v371 = NativeSupport.raw(a1, 7, Class.class, 0);
            v146 = env;
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v371, 0, Object.class);
            if (Float.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_462;
            }
            v377 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v371[1] = v377;
            v371[2] = Float.TYPE;
            v371[3] = Float.TYPE;
            v371[4] = Float.TYPE;
            if (Long.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_462;
            }
            v386 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v371[5] = v386;
            v371[6] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_496;
            }
            v389 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            v146 = env;
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            v391 = NativeSupport.raw(a1, 3, Object.class, 0, v371, v363);
            v391[0] = v355;
            v391[1] = "\u00d0";
            v391[2] = v389;
            if (InternalUtil.class == 0) {
                // goto LABEL_496;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_496;
            }
            v820 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_496;
            }
            v820 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            v397 = NewGlobalRef(v820);
            v820 = sub_46EF4360ED20(a1, 25481, v397);
        }
        v146 = env;
        if (Object.class == 0) {
            // goto LABEL_461;
        }
        v400 = NativeSupport.raw(a1, 7, Object.class, 0);
        v400[0] = v821;
        if (Float.class == 0) {
            // goto LABEL_496;
        }
        if (Float.class == 0) {
            // goto LABEL_496;
        }
        if (Float.valueOf == 0) {
            // goto LABEL_496;
        }
        v406 = Float.valueOf();
        v400[1] = v406;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v407 = Float.valueOf();
        v400[2] = v407;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v408 = Float.valueOf();
        v400[3] = v408;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v409 = Float.valueOf();
        v400[4] = v409;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (Long.class == 0) {
            // goto LABEL_496;
        }
        if (Long.class == 0) {
            // goto LABEL_496;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_496;
        }
        v415 = Long.valueOf();
        v400[5] = v415;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v416 = Long.valueOf();
        v400[6] = v416;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_496;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_496;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_496;
        }
        InternalUtil.invokeSpread();
        v212 = env;
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_496;
        }
        if (self == 0) {
            v141 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_462;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
        }
        if (oS.class == 0) {
            // goto LABEL_496;
        }
        v141 = env;
        if (self.K == 0) {
            // goto LABEL_462;
        }
        v821 = NativeSupport.raw(a1, self, self.K);
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (((int)(NativeSupport.raw(25483, v820))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_496;
            }
            if (lookup == 0) {
                // goto LABEL_496;
            }
            v424 = Object.lookup();
            // goto LABEL_496;
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_461;
            }
            v426 = NativeSupport.raw(a1, 3, Class.class, 0);
            v146 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v426, 0, MethodHandles.Lookup.class);
            v146 = env;
            if (String.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v426, 1, String.class);
            v146 = env;
            if (MethodType.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v426, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_496;
            }
            v432 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            // goto LABEL_496;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_496;
            }
            v155 = env;
            NativeSupport.raw(a1, "a");
            v822 = v424.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (Void.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v146 = env;
            if (Class.class == 0) {
                // goto LABEL_461;
            }
            v439 = NativeSupport.raw(a1, 7, Class.class, 0);
            v146 = env;
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, v439, 0, Object.class);
            if (Float.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            v445 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v439[1] = v445;
            v439[2] = Float.TYPE;
            v439[3] = Float.TYPE;
            v439[4] = Float.TYPE;
            if (Long.class == 0) {
                // goto LABEL_496;
            }
            v141 = env;
            v454 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v439[5] = v454;
            v439[6] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_496;
            }
            v457 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            v146 = env;
            v459 = NativeSupport.raw(a1, 3, Object.class, 0, v439, v432);
            v459[0] = v424;
            v459[1] = "\u00d0";
            v459[2] = v457;
            if (InternalUtil.class == 0) {
                // goto LABEL_496;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_496;
            }
            v820 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_496;
            }
            v820 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            v465 = NewGlobalRef(v820);
            v820 = sub_46EF4360ED20(a1, 25483, v465);
            // goto LABEL_404;
            // label LABEL_461:
            v489 = NativeSupport.raw(a1);
            // goto LABEL_497;
            // goto LABEL_462;
            // label LABEL_494:
            v489 = NativeSupport.raw(a1);
            // goto LABEL_497;
        }
        // label LABEL_404:
        v146 = env;
        if (Object.class == 0) {
            // goto LABEL_461;
        }
        v468 = NativeSupport.raw(a1, 7, Object.class, 0);
        v468[0] = v821;
        if (Float.class == 0) {
            // goto LABEL_496;
        }
        if (Float.class == 0) {
            // goto LABEL_496;
        }
        if (Float.valueOf == 0) {
            // goto LABEL_496;
        }
        v474 = Float.valueOf();
        v468[1] = v474;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v475 = Float.valueOf();
        v468[2] = v475;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v476 = Float.valueOf();
        v468[3] = v476;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v477 = Float.valueOf();
        v468[4] = v477;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (Long.class == 0) {
            // goto LABEL_496;
        }
        if (Long.class == 0) {
            // goto LABEL_496;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_496;
        }
        v483 = Long.valueOf();
        v468[5] = v483;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        v484 = Long.valueOf();
        v468[6] = v484;
        if (NativeSupport.hasException()) {
            // goto LABEL_496;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_496;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_496;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_496;
        }
        InternalUtil.invokeSpread();
        v212 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_421;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_496:
            v489 = NativeSupport.exceptionOccurred();
            // goto LABEL_497;
        }
        if (v40 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(25489, v820))) != 0) {
            // goto LABEL_558;
        }
        if (Object.class == 0) {
            // goto LABEL_571;
        }
        if (lookup == 0) {
            // goto LABEL_571;
        }
        v615 = Object.lookup();
        // goto LABEL_571;
        v617 = env;
        if (Class.class == 0) {
            // goto LABEL_592;
        }
        v618 = NativeSupport.raw(a1, 3, Class.class, 0);
        v617 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_592;
        }
        NativeSupport.raw(a1, v618, 0, MethodHandles.Lookup.class);
        v617 = env;
        if (String.class == 0) {
            // goto LABEL_592;
        }
        NativeSupport.raw(a1, v618, 1, String.class);
        v617 = env;
        if (MethodType.class == 0) {
            // goto LABEL_592;
        }
        NativeSupport.raw(a1, v618, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_571;
        }
        v625 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_571;
        }
        // goto LABEL_571;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_571;
        }
        v627 = env;
        if (self.findStatic == 0) {
            v668 = NativeSupport.raw(a1);
            // goto LABEL_593;
        }
        NativeSupport.raw(a1, "a");
        v821 = v615.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_571;
        }
        if (Boolean.class == 0) {
            // goto LABEL_571;
        }
        v633 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_591;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v617 = env;
        if (Class.class == 0) {
            // label LABEL_592:
            v668 = NativeSupport.raw(a1);
            // label LABEL_593:
            v694 = env;
            if ((NativeSupport.raw(a1, v668, Pl.class)) == 0) {
                if ((v668 instanceof Pl) != 0) {
                    // goto LABEL_660;
                }
                // goto LABEL_705;
            }
            // goto LABEL_499;
            // goto LABEL_603;
        }
        v635 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_571;
        }
        v633 = env;
        if (Long.TYPE == 0) {
            // label LABEL_591:
            v668 = NativeSupport.raw(a1);
            // goto LABEL_593;
        }
        v640 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v635[0] = v640;
        v635[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_571;
        }
        v643 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_571;
        }
        v617 = env;
        if (Object.class == 0) {
            // goto LABEL_592;
        }
        v645 = NativeSupport.raw(a1, 3, Object.class, 0, v635, v625);
        v645[0] = v615;
        v645[1] = "\u00fc";
        v645[2] = v643;
        if (InternalUtil.class == 0) {
            // goto LABEL_571;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_571;
        }
        v820 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_571;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_571;
        }
        v820 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_571;
        }
        v651 = NewGlobalRef(v820);
        v820 = sub_46EF4360ED20(a1, 25489, v651);
        // label LABEL_558:
        v653 = env;
        if (Object.class == 0) {
            v696 = NativeSupport.raw(a1);
            // goto LABEL_599;
        }
        v654 = NativeSupport.raw(a1, 2, Object.class, 0, v468);
        if (Long.class == 0) {
            // goto LABEL_598;
        }
        if (Long.class == 0) {
            // goto LABEL_598;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_598;
        }
        v660 = Long.valueOf();
        v654[0] = v660;
        if (NativeSupport.hasException()) {
            // goto LABEL_571;
        }
        v661 = Long.valueOf();
        v654[1] = v661;
        if (NativeSupport.hasException()) {
            // goto LABEL_571;
        }
        // label LABEL_598:
        v696 = NativeSupport.exceptionOccurred();
        // label LABEL_599:
        v694 = env;
        if ((NativeSupport.raw(a1, v696, Pl.class)) == 0) {
            v672 = env;
            // goto LABEL_602;
        }
        // goto LABEL_499;
        // label LABEL_603:
        NativeSupport.raw(a1);
        // goto LABEL_705;
        v665 = v663.method();
        if (NativeSupport.hasException()) {
            // label LABEL_571:
            v668 = NativeSupport.exceptionOccurred();
            // goto LABEL_593;
        }
        if (Boolean.class == 0) {
            // goto LABEL_598;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_571;
        }
        v667 = v665.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_571;
        }
        LOBYTE(v821) = v667 == 0;
        if (((int)(NativeSupport.raw(25501, v820))) == 0) {
            v701 = Object.lookup();
            return;
            v703 = new Class[3];
            v703[0] = MethodHandles.Lookup.class;
            v703[1] = String.class;
            v703[2] = MethodType.class;
            v710 = MethodType.methodType();
            return;
            v822 = v701.findStatic();
            v718 = new Class[3];
            v718[0] = Boolean.TYPE;
            v718[1] = Long.TYPE;
            v718[2] = Long.TYPE;
            v730 = MethodType.methodType();
            v732 = new Object[3];
            v732[0] = v701;
            v732[1] = "\u00fc";
            v732[2] = v730;
            v820 = InternalUtil.invokeMethodHandle();
            v820 = InternalUtil.spreadOf();
            v738 = NewGlobalRef(v820);
            v820 = sub_46EF4360ED20(a1, 25501, v738);
        }
        v740 = new Object[3];
        v744 = Boolean.valueOf();
        v740[0] = v744;
        v749 = Long.valueOf();
        v740[1] = v749;
        v750 = Long.valueOf();
        v740[2] = v750;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e53d770  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3e53d780  ((JJ)I)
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
        if (oS.class == 0) {
            // goto LABEL_138;
        }
        if (oS.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (oS.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= oS.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (oS.c[0] != 0) {
            // goto LABEL_7;
        }
        if (oS.class == 0) {
            // goto LABEL_138;
        }
        if (oS.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (oS.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= oS.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((oS.b[0] != 0) && ((oS.b[0] instanceof String) != 0)) {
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
                        v26 = oS.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (oS.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = oS.b[0].toCharArray();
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
                        if (oS.class == 0) {
                            break;
                        }
                        if (oS.c == 0) {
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
                        if (oS.c == 0) {
                            // goto LABEL_135;
                        }
                        oS.c[(int)v6] = v50;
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

    // native EA: 0x46ef3e53e7a0  (()V)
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
            long v89;
            long v90;
            long v91;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            Object[] v123 = new Object[3];
            Object[] v126 = new Object[3];
            Object[] v128 = new Object[4];
            Object[] v130 = new Object[5];
            Object[] v133 = new Object[8];
            Object[] v136 = new Object[4];
            Object[] v137 = new Object[4];
            Object[] v138 = new Object[8];
            Object[] v140 = new Object[6];
            Object[] v141 = new Object[21];

        if (((int)(NativeSupport.raw(25482, v102))) != 0) {
            if (oS.b == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x2C0074006D0062);
            v102 = v38.intern();
            v40 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 25482, v40);
            if (oS.b == 0) {
                // goto LABEL_65;
            }
        }
        oS.b[0] = v102;
        oS.b[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(25484, v101))) != 0) {
            if (oS.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v101 = v42.intern();
            v44 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 25484, v44);
            if (oS.c == 0) {
                // goto LABEL_65;
            }
        }
        oS.c[1] = v101;
        oS.b[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(25486, v100))) != 0) {
            if (oS.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v100 = v45.intern();
            v47 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 25486, v47);
            if (oS.c == 0) {
                // goto LABEL_65;
            }
        }
        oS.c[2] = v100;
        if (((int)(NativeSupport.raw(25487, v99))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x9005A00260073);
            v99 = v48.intern();
            v50 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 25487, v50);
        }
        oS.b[3] = v99;
        oS.b[4] = Float.TYPE;
        if (((int)(NativeSupport.raw(25488, v98))) != 0) {
            if (oS.c != 0) {
                // goto LABEL_40;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v98 = v51.intern();
            v53 = NewGlobalRef(v98);
            v98 = sub_46EF4360ED20(env, 25488, v53);
            if (oS.c != 0) {
                // label LABEL_40:
                oS.c[4] = v98;
                if (((int)(NativeSupport.raw(25490, v97))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x12006D00450072);
                    v97 = v54.intern();
                    v56 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 25490, v56);
                }
                oS.b[5] = v97;
                if (((int)(NativeSupport.raw(25491, v96))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v96 = v57.intern();
                    v59 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 25491, v59);
                }
                oS.b[6] = v96;
                if (((int)(NativeSupport.raw(25493, v95))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x39007F0022003C);
                    v95 = v60.intern();
                    v62 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 25493, v62);
                }
                oS.b[7] = v95;
                if (((int)(NativeSupport.raw(25494, v94))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x77004F000E);
                    v94 = v63.intern();
                    v65 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 25494, v65);
                }
                oS.b[8] = v94;
                if (((int)(NativeSupport.raw(25496, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v93 = v66.intern();
                    v68 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 25496, v68);
                }
                oS.b[9] = v93;
                if (((int)(NativeSupport.raw(25497, v92))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v92 = v69.intern();
                    v71 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 25497, v71);
                }
                oS.b[10] = v92;
                if (((int)(NativeSupport.raw(25499, v91))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v91 = v72.intern();
                    v74 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 25499, v74);
                }
                oS.b[11] = v91;
                if (((int)(NativeSupport.raw(25502, v90))) != 0) {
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
                    v76 = NativeSupport.newString(stack);
                    v90 = v76.intern();
                    v78 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 25502, v78);
                }
                oS.b[12] = v90;
                if (((int)(NativeSupport.raw(25504, v89))) != 0) {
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
                    v80 = NativeSupport.newString(stack);
                    v89 = v80.intern();
                    v82 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 25504, v82);
                }
                oS.b[13] = v89;
                if (((int)(NativeSupport.raw(25506, v88))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v84 = NativeSupport.newString(stack);
                    v88 = v84.intern();
                    v86 = NewGlobalRef(v88);
                    v88 = sub_46EF4360ED20(env, 25506, v86);
                }
                oS.b[14] = v88;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3e540370  ((JJ)Ljava/lang/Class;)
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

        v53 = oS.a(arg0);
        v54 = v53;
        if (oS.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= oS.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((oS.b[0] == 0) || (v15 = oS.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((oS.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (oS.class == 0) {
            // goto LABEL_41;
        }
        if (oS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (oS.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, oS.class, oS.c);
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
        if (oS.class == 0) {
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
        if (oS.class == 0) {
            // goto LABEL_41;
        }
        if (oS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, oS.class, oS.b);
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

    // native EA: 0x46ef3e540b50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3e540fd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (oS.class == 0) {
            // goto LABEL_4;
        }
        if (oS.a == 0) {
            // goto LABEL_4;
        }
        v30 = oS.a(arg0);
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
                if (oS.class == 0) {
                    // goto LABEL_4;
                }
                if (oS.b == 0) {
                    // goto LABEL_4;
                }
                v30 = oS.b(v30);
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

    // native EA: 0x46ef3e5413b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (oS.class == 0) {
            // goto LABEL_4;
        }
        if (oS.a == 0) {
            // goto LABEL_4;
        }
        v150 = oS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (oS.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (oS.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= oS.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (oS.b[0] != 0) {
            v16 = oS.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (oS.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (oS.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < oS.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (oS.c[0] != 0) {
                        v150 = oS.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (oS.c[0] != 0) {
                            v150 = oS.c[0].substring(v151);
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
                            if (oS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (oS.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = oS.b(v150);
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
                            if (oS.c[0] != 0) {
                                v150 = oS.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (oS.c[0] != 0) {
                                    v150 = oS.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (oS.c[0] != 0) {
                                        v150 = oS.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = oS.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (oS.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = oS.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (oS.b == 0) {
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
                                                if (oS.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                oS.b[(int)v151] = v124;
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
                                                        if (oS.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (oS.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = oS.b(v150);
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
                                            if (oS.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = oS.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(25509, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 25509, v94);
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
                                                if (((int)(NativeSupport.raw(25510, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 25510, v148);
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
                                            if (oS.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = oS.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = oS.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (oS.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (oS.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = oS.b(&0x27CE46B4E54F8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = oS.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (oS.class == 0) {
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
        v108 = oS.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (oS.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = oS.b[0].getKey();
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

    // native EA: 0x46ef3e5433c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3e543b40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (oS.class == 0) {
            // goto LABEL_4;
        }
        if (oS.a == 0) {
            // goto LABEL_4;
        }
        v37 = oS.a(arg0);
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
                if (oS.class == 0) {
                    // goto LABEL_4;
                }
                if (oS.b == 0) {
                    // goto LABEL_4;
                }
                v37 = oS.b(v37);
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

    // native EA: 0x46ef3e543fa0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (oS.class == 0) {
            // goto LABEL_4;
        }
        if (oS.a == 0) {
            // goto LABEL_4;
        }
        v315 = oS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (oS.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (oS.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= oS.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((oS.b[0] == 0) || (v16 = oS.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = oS.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (oS.b[0] != 0) {
                v315 = oS.b[0].getKey();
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
        if (oS.class == 0) {
            // goto LABEL_4;
        }
        if (oS.b == 0) {
            // goto LABEL_4;
        }
        v315 = oS.b(v315);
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
                if (oS.class == 0) {
                    // goto LABEL_4;
                }
                if (oS.b == 0) {
                    // goto LABEL_4;
                }
                v315 = oS.b(v315);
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
        if (oS.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (oS.a == 0) {
                // goto LABEL_4;
            }
            v315 = oS.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(25513, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 25513, v105);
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
                v315 = oS.b(&0x27CE46B4E54F8);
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
                            if (oS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (oS.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = oS.b(v315);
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
                        if (oS.b == 0) {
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
                        if (oS.b == 0) {
                            // goto LABEL_289;
                        }
                        oS.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(25515, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 25515, v172);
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
                        if (((int)(NativeSupport.raw(25516, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 25516, v197);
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
                        if (oS.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = oS.b[0].getName();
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
                        if (oS.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = oS.b[0].getName();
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
                                if (((int)(NativeSupport.raw(25518, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 25518, v223);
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
                        if (oS.class == 0) {
                            // goto LABEL_4;
                        }
                        if (oS.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = oS.b(&0x27CE46B4E54F8);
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
            if (oS.class == 0) {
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

    // native EA: 0x46ef3e5474c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 103)) > 0xF) || (, !(_bittest(&32777, (int)(v139 - 103))))) {
            if (((int)v139) != 192) {
                if (oS.class == 0) {
                    // goto LABEL_19;
                }
                if (oS.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (oS.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, oS.class, oS.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (oS.b == 0) {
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
                v139 = NativeSupport.raw(a1, oS.class, oS.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (oS.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, oS.class, oS.a, arg4);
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
                                    if (v139 == 252) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 208) {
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
        if (oS.class == 0) {
            // goto LABEL_19;
        }
        if (oS.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, oS.class, oS.c, arg4);
        v20 = env;
        if (oS.b == 0) {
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
        v139 = NativeSupport.raw(a1, oS.class, oS.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (oS.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, oS.class, oS.a, arg4);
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
                            case 192:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 118:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 103:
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
        if (((int)(NativeSupport.raw(25520, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 25520, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(25521, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 25521, v111);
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
        if (((int)(NativeSupport.raw(25522, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 25522, v114);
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

    // native EA: 0x46ef3e549300  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = oS.a(arg0);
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

    // native EA: 0x46ef3e549980  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (oS.class == 0) {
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
        if (oS.class == 0) {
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
        if (((int)(NativeSupport.raw(25523, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 25523, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(25524, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 25524, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(25525, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 25525, v79);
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
            super.<init>(v86, oS.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e54ab30  (()V)
    // lift confidence: high
    private static void _e39475ee52bd43f89d231334c3111a7d() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            oS.a = odd.fK(v5.lookupClass());
            oS.b = new Object[(int)15];
            oS.c = new String[(int)15];
            oS.a();
        }
    }

}
