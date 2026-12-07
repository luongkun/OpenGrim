package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Cv
public class Cv {

    private j4 E; // La/j4;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public Cv() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37d05340  ((IILa/C0x;)V)
    // lift confidence: low
    public void q(int arg0, int arg1, C0x arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v30;
            long v35;
            long v36;
            long v41;
            long v42;
            long v46;
            long v49;
            long v53;
            long v55;
            long v60;
            long v62;
            long v63;
            long v67;
            long v80;
            long v82;
            long v83;
            long v90;
            long v92;
            long v98;
            long v100;
            long v101;
            long v107;
            long v110;
            long v112;
            long v118;
            long v120;
            long v126;
            long v127;
            long v131;
            int v133;
            int v140;
            long v142;
            long v144;
            long v147;
            long v153;
            long v156;
            long v162;
            long v165;
            long v167;
            long v173;
            long v176;
            long v178;
            long v185;
            long v193;
            long v199;
            long v201;
            long v210;
            long v212;
            long v218;
            long v220;
            long v222;
            long v226;
            long v227;
            long v237;
            long v240;
            long v242;
            long v246;
            long v254;
            long v260;
            long v264;
            long v268;
            long v270;
            long v272;
            long v279;
            long v287;
            long v288;
            long v298;
            long v299;
            long v303;
            long v312;
            long v316;
            long v318;
            long v319;
            long v326;
            long v328;
            long v332;
            long v338;
            long v340;
            long v343;
            long v345;
            long v351;
            long v353;
            long v359;
            long v360;
            long v364;
            long v366;
            long v368;
            long v371;
            long v373;
            long v380;
            long v387;
            long v388;
            long v393;
            long v395;
            long v398;
            long v400;
            long v406;
            byte v407;
            long v408;
            long v415;
            long v417;
            long v424;
            long v429;
            long v438;
            long v440;
            long v446;
            long v448;
            long v453;
            long v454;
            long v458;
            long v460;
            long v462;
            long v468;
            long v469;
            long v473;
            long v476;
            long v481;
            long v483;
            long v486;
            long v487;
            long v494;
            long v495;
            long v496;
            long v497;
            long v498;
            long v501;
            long v502;
            long v504;
            long v505;
            long v508;

        if (Cv.class == 0) {
            // goto LABEL_4;
        }
        if (Cv.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v12 = Cv.a ^ 0x25F4D7F57749;
        if (((int)(NativeSupport.raw(86157, v494))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v142 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v144 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v147 = env;
            NativeSupport.raw(a1, v144, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v144[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v144[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v153 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v501 = v142.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v156 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v162 = GetStaticObjectField(Long.class);
            v156[0] = v162;
            v156[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v165 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v167 = new Object[3];
            v167[0] = v142;
            v167[1] = "\u00a3";
            v167[2] = v165;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v494 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v494 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v173 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 86157, v173);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v496 = Objects.requireNonNull(arg2);
        v497 = arg0;
        v498 = arg1;
        if (((int)(NativeSupport.raw(86158, v494))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v176 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v178 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v178[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v178[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v178[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v185 = MethodType.methodType();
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
            v176.findStatic();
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
            v193 = new Class[4];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v199 = GetStaticObjectField(Integer.class);
            v193[0] = v199;
            v201 = env;
            NativeSupport.raw(a1, v193, 1, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v193[2] = Long.TYPE;
            v193[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v210 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v212 = new Object[3];
            v212[0] = v176;
            v212[1] = "\u00a3";
            v212[2] = v210;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v494 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v494 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v218 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 86158, v218);
        }
        v30 = new Object[4];
        v35 = Integer.valueOf();
        v30[0] = v35;
        v36 = Integer.valueOf();
        v30[1] = v36;
        v41 = Long.valueOf();
        v30[2] = v41;
        v42 = Long.valueOf();
        v30[3] = v42;
        v46 = InternalUtil.invokeSpread();
        v497 = v46.longValue();
        if (((int)(NativeSupport.raw(86160, v494))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v220 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v222 = new Class[1];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v226 = env;
            v227 = NativeSupport.raw(a1, Long.class);
            v222[0] = v227;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v504 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cv.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_4;
            }
            if (List.class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v237 = new Class[1];
            v237[0] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v481 = (int)(((int)(v237 >>> 32)) >>> 32);
            v240 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v481 = 6;
            v505 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v242 = new Class[1];
            v242[0] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v501 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CallSite.class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v246 = new Class[6];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v246[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v246[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v246[2] = MethodType.class;
            v246[3] = MethodType.class;
            if (MethodHandle.class == 0) {
                // goto LABEL_4;
            }
            v246[4] = MethodHandle.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v246[5] = MethodType.class;
            v254 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v502 = v220.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v483 = new Class[0];
            v260 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v264 = new Object[6];
            v264[0] = v220;
            v264[1] = "apply";
            v264[2] = v260;
            v264[3] = v504;
            v264[4] = v505;
            v264[5] = v501;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v494 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v494 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v268 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 86160, v268);
        }
        v49 = new Object[0];
        v53 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(86163, v494))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v270 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v272 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v272[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v272[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v272[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v279 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cv.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v501 = v270.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v287 = new Class[5];
            v288 = env;
            NativeSupport.raw(a1, v287, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v287[1] = Long.TYPE;
            v287[2] = Object.class;
            v287[3] = Long.TYPE;
            v287[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v298 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v299 = new Object[3];
            v299[0] = v270;
            v299[1] = "\u00da";
            v299[2] = v298;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v494 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v494 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v303 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 86163, v303);
        }
        v55 = new Object[5];
        v55[0] = self.E;
        v60 = Long.valueOf();
        v55[1] = v60;
        v55[2] = v53;
        v62 = Long.valueOf();
        v55[3] = v62;
        v63 = Long.valueOf();
        v55[4] = v63;
        v67 = InternalUtil.invokeSpread();
        if ((v67 instanceof List) == 0) {
            // label LABEL_393:
            // goto LABEL_4;
        }
        v495 = 0;
        if (List.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v502 = 0;
            v505 = 0;
            if (self.size == 0) {
                // goto LABEL_4;
            }
            if (v67 == 0) {
                // goto LABEL_392;
            }
            v496 = v67.size();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v495) >= ((int)v496)) {
                if (List.class == 0) {
                    // goto LABEL_4;
                }
                if (self.add == 0) {
                    // goto LABEL_4;
                }
                if (v67 != 0) {
                    v495 = v67.add(arg2);
                    // goto LABEL_4;
                }
                // goto LABEL_392;
            }
            if (v24 != 0) {
                // goto LABEL_4;
            }
            v496 = (int)v502;
            if (List.class == 0) {
                // goto LABEL_256;
            }
            if (self.get == 0) {
                // goto LABEL_256;
            }
            if (v67 == 0) {
                break;
            }
            v495 = v67.get(v496);
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (C0x.class == 0) {
                // goto LABEL_256;
            }
            if ((v495 instanceof C0x) == 0) {
                // goto LABEL_254;
            }
            if (((int)(NativeSupport.raw(86167, v494))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_256;
                }
                if (lookup == 0) {
                    // goto LABEL_256;
                }
                v80 = Object.lookup();
                // goto LABEL_256;
                v82 = env;
                if (Class.class == 0) {
                    // goto LABEL_258;
                }
                v83 = NativeSupport.raw(a1, 3, Class.class, 0);
                v82 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_258;
                }
                NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
                v82 = env;
                if (String.class == 0) {
                    // goto LABEL_258;
                }
                NativeSupport.raw(a1, v83, 1, String.class);
                v82 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_258;
                }
                NativeSupport.raw(a1, v83, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_256;
                }
                v90 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_256;
                }
                // goto LABEL_256;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_256;
                }
                v92 = env;
                if (self.findStatic == 0) {
                    v312 = NativeSupport.raw(a1);
                    // goto LABEL_311;
                }
                NativeSupport.raw(a1, "a");
                v508 = v80.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_256;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_256;
                }
                v98 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_310;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v82 = env;
                // label LABEL_258:
                v312 = NativeSupport.raw(a1);
                // goto LABEL_311;
                NativeSupport.raw(a1, v100, 0, v101);
                v100[1] = v101;
                if (Long.class == 0) {
                    // goto LABEL_256;
                }
                v98 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_310;
                }
                v107 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v100[2] = v107;
                v100[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_256;
                }
                v110 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_256;
                }
                v82 = env;
                if (Object.class == 0) {
                    // goto LABEL_258;
                }
                v112 = NativeSupport.raw(a1, 3, Object.class, 0, v100, v90);
                v112[0] = v80;
                v112[1] = "\u00da";
                v112[2] = v110;
                if (InternalUtil.class == 0) {
                    // goto LABEL_256;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_256;
                }
                v494 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_256;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_256;
                }
                v494 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_256;
                }
                v118 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 86167, v118);
            }
            v82 = env;
            if (Object.class == 0) {
                // goto LABEL_258;
            }
            v120 = NativeSupport.raw(a1, 4, Object.class, 0);
            v120[0] = v495;
            v120[1] = arg2;
            if (Long.class == 0) {
                // goto LABEL_256;
            }
            if (Long.class == 0) {
                // goto LABEL_256;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_256;
            }
            v126 = Long.valueOf();
            v120[2] = v126;
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            v127 = Long.valueOf();
            v120[3] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_256;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_256;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_256;
            }
            v131 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (Boolean.class == 0) {
                // goto LABEL_256;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_256;
            }
            v495 = (int)(v131.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (((int)v495) != 0) {
                v496 = v502;
                v498 = v502;
                if (List.class == 0) {
                    // goto LABEL_413;
                }
                if (self.get == 0) {
                    // goto LABEL_413;
                }
                if (v67 == 0) {
                    // goto LABEL_410;
                }
                v497 = v67.get(v498);
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (C0x.class == 0) {
                    // goto LABEL_413;
                }
                if ((v497 instanceof C0x) == 0) {
                    // goto LABEL_411;
                }
                if (((int)(NativeSupport.raw(86173, v494))) != 0) {
                    // goto LABEL_294;
                }
                // label LABEL_413:
                v408 = NativeSupport.exceptionOccurred();
                // goto LABEL_415;
                v318 = env;
                if (Class.class == 0) {
                    // goto LABEL_409;
                }
                v319 = NativeSupport.raw(a1, 3, Class.class, 0);
                v318 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_409;
                }
                NativeSupport.raw(a1, v319, 0, MethodHandles.Lookup.class);
                v318 = env;
                if (String.class == 0) {
                    // goto LABEL_409;
                }
                NativeSupport.raw(a1, v319, 1, String.class);
                v318 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_409;
                }
                NativeSupport.raw(a1, v319, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_413;
                }
                v326 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                // goto LABEL_413;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_413;
                }
                v328 = env;
                v486 = NativeSupport.raw(a1, "a");
                v316.findStatic();
                // goto LABEL_413;
                v318 = env;
                v332 = NativeSupport.raw(a1, 4, Class.class, 0, v486, v326);
                v318 = env;
                NativeSupport.raw(a1, v332, 0, Object.class);
                v332[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_413;
                }
                v338 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_414;
                }
                v340 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v332[2] = v340;
                v332[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_413;
                }
                v343 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v318 = env;
                v345 = NativeSupport.raw(a1, 3, Object.class, 0, v332);
                v345[0] = v316;
                v345[1] = "\u00da";
                v345[2] = v343;
                if (InternalUtil.class == 0) {
                    // goto LABEL_413;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_413;
                }
                v494 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_413;
                }
                v494 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v351 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 86173, v351);
                // label LABEL_294:
                v318 = env;
                v353 = NativeSupport.raw(a1, 4, Object.class, 0);
                v353[0] = v497;
                v353[1] = arg2;
                if (Long.class == 0) {
                    // goto LABEL_413;
                }
                if (Long.class == 0) {
                    // goto LABEL_413;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_413;
                }
                v359 = Long.valueOf();
                v353[2] = v359;
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v360 = Long.valueOf();
                v353[3] = v360;
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_413;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_413;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_413;
                }
                v364 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (List.class == 0) {
                    // goto LABEL_413;
                }
                if (self.set == 0) {
                    // goto LABEL_413;
                }
                if (v67 != 0) {
                    v495 = v67.set(v496);
                    // goto LABEL_4;
                    // goto LABEL_413;
                }
                // label LABEL_410:
                // label LABEL_411:
                v338 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_413;
                // label LABEL_414:
                v408 = NativeSupport.raw(a1);
                // label LABEL_415:
                v476 = env;
                if (Pl.class != 0) {
                    v407 = NativeSupport.raw(a1, v408, Pl.class);
                    // label LABEL_417:
                    if (v407 != 0) {
                        // label LABEL_352:
                        if (((int)(NativeSupport.raw(86175, v494))) == 0) {
                            v415 = Object.lookup();
                            v417 = new Class[3];
                            v417[0] = MethodHandles.Lookup.class;
                            v417[1] = String.class;
                            v417[2] = MethodType.class;
                            v424 = MethodType.methodType();
                            v415.findStatic();
                            v429 = new Class[3];
                            v429[0] = Object.class;
                            v429[1] = Long.TYPE;
                            v429[2] = Long.TYPE;
                            v438 = MethodType.methodType();
                            v440 = new Object[3];
                            v440[0] = v415;
                            v440[1] = "\u00a3";
                            v440[2] = v438;
                            v494 = InternalUtil.invokeMethodHandle();
                            v494 = InternalUtil.spreadOf();
                            v446 = NewGlobalRef(v494);
                            v494 = sub_46EF4360ED20(a1, 86175, v446);
                            // goto LABEL_381;
                            // goto LABEL_4;
                        }
                        // label LABEL_381:
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v448 = new Object[3];
                        v448[0] = v408;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v453 = Long.valueOf();
                        v448[1] = v453;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v454 = Long.valueOf();
                        v448[2] = v454;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v458 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v458 != 0) {
                            Throw();
                            // goto LABEL_4;
                        }
                        // label LABEL_392:
                        // goto LABEL_393;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_420:
                Throw(v408);
                // goto LABEL_4;
                // label LABEL_409:
                v408 = NativeSupport.raw(a1);
                // goto LABEL_415;
                // label LABEL_345:
                v408 = NativeSupport.raw(a1);
                // goto LABEL_415;
            }
            if (((int)v505) >= 0xFF) {
                v495 = *((&0) + 1);
            } else {
                v133 = v505 + 1;
            }
            v140 = v502 + 1;
            v495 = v502 + 1;
            if (List.class == 0) {
                // goto LABEL_4;
            }
        }
        // label LABEL_254:
        v98 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_256:
            v312 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_310:
            v312 = NativeSupport.raw(a1);
        }
        // label LABEL_311:
        v368 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v312, Pl.class)) == 0) {
                v407 = v312 instanceof Pl;
                // goto LABEL_417;
            }
            if (((int)(NativeSupport.raw(86170, v494))) != 0) {
                // goto LABEL_396;
            }
            if (Object.class == 0) {
                // goto LABEL_413;
            }
            if (lookup == 0) {
                // goto LABEL_413;
            }
            v371 = Object.lookup();
            // goto LABEL_413;
            v318 = env;
            if (Class.class == 0) {
                // goto LABEL_409;
            }
            v373 = NativeSupport.raw(a1, 3, Class.class, 0);
            v318 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_409;
            }
            NativeSupport.raw(a1, v373, 0, MethodHandles.Lookup.class);
            v318 = env;
            if (String.class == 0) {
                // goto LABEL_409;
            }
            NativeSupport.raw(a1, v373, 1, String.class);
            v318 = env;
            if (MethodType.class == 0) {
                // goto LABEL_409;
            }
            NativeSupport.raw(a1, v373, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_413;
            }
            v380 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            // goto LABEL_413;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_413;
            }
            v328 = env;
            if (self.findStatic == 0) {
                // goto LABEL_345;
            }
            v487 = NativeSupport.raw(a1, "a");
            v371.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            v387 = env;
            v388 = NativeSupport.raw(a1, 3, Class.class, 0, v487, v380);
            v387 = env;
            NativeSupport.raw(a1, v388, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_341;
            }
            v393 = env;
            if (Long.TYPE == 0) {
                v406 = NativeSupport.raw(a1);
                // goto LABEL_350;
            }
            v395 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v388[1] = v395;
            v388[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_341;
            }
            v398 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            v387 = env;
            v400 = NativeSupport.raw(a1, 3, Object.class, 0, v388);
            v400[0] = v371;
            v400[1] = "\u00a3";
            v400[2] = v398;
            // label LABEL_341:
            v406 = NativeSupport.exceptionOccurred();
            // label LABEL_350:
            if ((v406 instanceof Pl) != 0) {
                // goto LABEL_352;
            }
            Throw(v406);
            // goto LABEL_4;
            v460 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 86170, v460);
            // label LABEL_396:
            v318 = env;
            v462 = NativeSupport.raw(a1, 3, Object.class, 0);
            v462[0] = v406;
            if (Long.class == 0) {
                // goto LABEL_413;
            }
            if (Long.class == 0) {
                // goto LABEL_413;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_413;
            }
            v468 = Long.valueOf();
            v462[1] = v468;
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            v469 = Long.valueOf();
            v462[2] = v469;
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_413;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_413;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_413;
            }
            v473 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            if (v473 != 0) {
                Throw();
                // goto LABEL_413;
            }
            // goto LABEL_410;
            // goto LABEL_409;
            v406 = NativeSupport.raw(a1);
            // goto LABEL_350;
            v366 = NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_420;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37d0aa70  ((J)Ljava/util/List;)
    // lift confidence: medium
    public List I(long arg0) {
            long v8;
            long v13;
            long v14;
            long v22;
            long v27;
            long v29;
            long v30;
            long v40;
            long v43;
            long v51;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v75;
            long v77;
            long v80;
            long v85;
            long v93;
            long v94;
            long v104;
            long v105;
            long v111;
            long v117;
            long v119;
            int v122;

        if (((int)(NativeSupport.raw(86176, v117))) == 0) {
            v40 = Object.lookup();
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v51 = MethodType.methodType();
            v119 = v40.findStatic();
            return null;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v40;
            v66[1] = "\u00a3";
            v66[2] = v64;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 86176, v72);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        *((v122) + 1) = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(86178, v117))) == 0) {
            v75 = Object.lookup();
            return null;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v85 = MethodType.methodType();
            v119 = v75.findStatic();
            v93 = new Class[4];
            v94 = env;
            NativeSupport.raw(a1, v93, 0, Object.class);
            v93[1] = Long.TYPE;
            v93[2] = Long.TYPE;
            v93[3] = Long.TYPE;
            v104 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v75;
            v105[1] = "\u00da";
            v105[2] = v104;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 86178, v111);
        }
        v22 = new Object[4];
        v22[0] = self.E;
        v27 = Long.valueOf();
        v22[1] = v27;
        v29 = Long.valueOf();
        v22[2] = v29;
        v30 = Long.valueOf();
        v22[3] = v30;
        v122 = InternalUtil.invokeSpread();
        if ((v122 instanceof List) != 0) {
            if (v122 == 0) {
                List.of();
            }
        }
    }

    // native EA: 0x46ef37d0bde0  (()V)
    // lift confidence: medium
    public void X() {
            long v11;
            long v16;
            long v17;
            long v23;
            long v25;
            long v32;
            long v40;
            long v43;
            long v52;
            long v54;
            long v60;
            long v64;

        if (((int)(NativeSupport.raw(86177, v64))) == 0) {
            v23 = Object.lookup();
            return;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            return;
            v23.findStatic();
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, Object.class);
            v40[1] = Long.TYPE;
            v40[2] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v23;
            v54[1] = "\u00da";
            v54[2] = v52;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 86177, v60);
        }
        v11 = new Object[3];
        v11[0] = self.E;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37d0c7f0  ((J)Ljava/util/List;)
    // lift confidence: low
    private static List lambda$add$0(long arg0) {
            long v4;

        v4 = new ArrayList();
        if (v4 != 0) {
            super.<init>();
        }
            return v4 = new ArrayList();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37d0c8d0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37d0c8e0  ((JJ)I)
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
        if (Cv.class == 0) {
            // goto LABEL_138;
        }
        if (Cv.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Cv.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Cv.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Cv.c[0] != 0) {
            // goto LABEL_7;
        }
        if (Cv.class == 0) {
            // goto LABEL_138;
        }
        if (Cv.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Cv.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Cv.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Cv.b[0] != 0) && ((Cv.b[0] instanceof String) != 0)) {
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
                    v62 = ((-29) + ((v5 >> 35) & 0x7F)) + ((((-29) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Cv.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Cv.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Cv.b[0].toCharArray();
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
                        if (Cv.class == 0) {
                            break;
                        }
                        if (Cv.c == 0) {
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
                        if (Cv.c == 0) {
                            // goto LABEL_135;
                        }
                        Cv.c[(int)v6] = v50;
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

    // native EA: 0x46ef37d0d900  (()V)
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
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            Object[] v170 = new Object[3];
            Object[] v172 = new Object[3];
            Object[] v174 = new Object[4];
            Object[] v176 = new Object[4];
            Object[] v178 = new Object[7];
            Object[] v181 = new Object[5];
            Object[] v183 = new Object[8];
            Object[] v186 = new Object[8];
            Object[] v199 = new Object[4];
            Object[] v200 = new Object[8];
            Object[] v202 = new Object[6];
            Object[] v203 = new Object[11];
            Object[] v205 = new Object[11];

        if (((int)(NativeSupport.raw(86181, v139))) != 0) {
            if (Cv.b == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x60002800130068);
            v139 = v38.intern();
            v40 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 86181, v40);
            if (Cv.b == 0) {
                // goto LABEL_65;
            }
        }
        Cv.b[0] = v139;
        Cv.b[1] = Void.TYPE;
        if (((int)(NativeSupport.raw(86183, v138))) != 0) {
            if (Cv.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v138 = v42.intern();
            v44 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 86183, v44);
            if (Cv.c == 0) {
                // goto LABEL_65;
            }
        }
        Cv.c[1] = v138;
        if (((int)(NativeSupport.raw(86184, v137))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x150041004A002F);
            v137 = v45.intern();
            v47 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 86184, v47);
        }
        Cv.b[2] = v137;
        if (((int)(NativeSupport.raw(86185, v136))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&6750291);
            v136 = v48.intern();
            v50 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 86185, v50);
        }
        Cv.b[3] = v136;
        if (((int)(NativeSupport.raw(86186, v135))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x62007F00620052);
            v135 = v51.intern();
            v53 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 86186, v53);
        }
        Cv.b[4] = v135;
        if (((int)(NativeSupport.raw(86188, v134))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x4B004500310062);
            v134 = v54.intern();
            v56 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 86188, v56);
        }
        Cv.b[5] = v134;
        if (((int)(NativeSupport.raw(86189, v133))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&3211343);
            v133 = v57.intern();
            v59 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 86189, v59);
        }
        Cv.b[6] = v133;
        Cv.b[7] = Integer.TYPE;
        if (((int)(NativeSupport.raw(86191, v132))) != 0) {
            if (Cv.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v132 = v60.intern();
            v62 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 86191, v62);
            if (Cv.c == 0) {
                // goto LABEL_65;
            }
        }
        Cv.c[7] = v132;
        Cv.b[8] = Long.TYPE;
        if (((int)(NativeSupport.raw(86193, v131))) == 0) {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v131 = v63.intern();
            v65 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 86193, v65);
            if (Cv.c == 0) {
                // goto LABEL_65;
            }
            // goto LABEL_52;
        }
        if (Cv.c != 0) {
            // label LABEL_52:
            Cv.c[8] = v131;
            if (((int)(NativeSupport.raw(86194, v130))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v66 = NativeSupport.newString(stack);
                v130 = v66.intern();
                v68 = NewGlobalRef(v130);
                v130 = sub_46EF4360ED20(env, 86194, v68);
            }
            Cv.b[9] = v130;
            if (((int)(NativeSupport.raw(86196, v129))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v69 = NativeSupport.newString(stack);
                v129 = v69.intern();
                v71 = NewGlobalRef(v129);
                v129 = sub_46EF4360ED20(env, 86196, v71);
            }
            Cv.b[10] = v129;
            if (((int)(NativeSupport.raw(86198, v128))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v72 = NativeSupport.newString(&0x5C0045004F006A);
                v128 = v72.intern();
                v74 = NewGlobalRef(v128);
                v128 = sub_46EF4360ED20(env, 86198, v74);
            }
            Cv.b[11] = v128;
            Cv.b[12] = Boolean.TYPE;
            if (((int)(NativeSupport.raw(86199, v127))) == 0) {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v83 = NativeSupport.newString(stack);
                v127 = v83.intern();
                v85 = NewGlobalRef(v127);
                v127 = sub_46EF4360ED20(env, 86199, v85);
            }
            if (Cv.c != 0) {
                Cv.c[12] = v127;
                if (((int)(NativeSupport.raw(86201, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v87 = NativeSupport.newString(stack);
                    v126 = v87.intern();
                    v89 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 86201, v89);
                }
                Cv.b[13] = v126;
                if (((int)(NativeSupport.raw(86202, v125))) != 0) {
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
                    v91 = NativeSupport.newString(stack);
                    v125 = v91.intern();
                    v93 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 86202, v93);
                }
                Cv.b[14] = v125;
                if (((int)(NativeSupport.raw(86205, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v95 = NativeSupport.newString(stack);
                    v124 = v95.intern();
                    v97 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 86205, v97);
                }
                Cv.b[15] = v124;
                if (((int)(NativeSupport.raw(86207, v123))) != 0) {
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
                    v99 = NativeSupport.newString(stack);
                    v123 = v99.intern();
                    v101 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 86207, v101);
                }
                Cv.b[16] = v123;
                if (((int)(NativeSupport.raw(86210, v122))) != 0) {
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
                    v103 = NativeSupport.newString(&0x7D0034002F006D);
                    v122 = v103.intern();
                    v105 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 86210, v105);
                }
                Cv.b[17] = v122;
                if (((int)(NativeSupport.raw(86212, v121))) != 0) {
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
                    v107 = NativeSupport.newString(stack);
                    v121 = v107.intern();
                    v109 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 86212, v109);
                }
                Cv.b[18] = v121;
                if (((int)(NativeSupport.raw(86213, v120))) != 0) {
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
                    v111 = NativeSupport.newString(stack);
                    v120 = v111.intern();
                    v113 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 86213, v113);
                }
                Cv.b[19] = v120;
                if (((int)(NativeSupport.raw(86215, v119))) != 0) {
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
                    v115 = NativeSupport.newString(stack);
                    v119 = v115.intern();
                    v117 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 86215, v117);
                }
                Cv.b[20] = v119;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef37d0ffd0  ((JJ)Ljava/lang/Class;)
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

        v53 = Cv.a(arg0);
        v54 = v53;
        if (Cv.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Cv.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Cv.b[0] == 0) || (v15 = Cv.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Cv.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Cv.class == 0) {
            // goto LABEL_41;
        }
        if (Cv.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Cv.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Cv.class, Cv.c);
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
        if (Cv.class == 0) {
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
        if (Cv.class == 0) {
            // goto LABEL_41;
        }
        if (Cv.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Cv.class, Cv.b);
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

    // native EA: 0x46ef37d107b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37d10c30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Cv.class == 0) {
            // goto LABEL_4;
        }
        if (Cv.a == 0) {
            // goto LABEL_4;
        }
        v30 = Cv.a(arg0);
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
                if (Cv.class == 0) {
                    // goto LABEL_4;
                }
                if (Cv.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Cv.b(v30);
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

    // native EA: 0x46ef37d11010  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Cv.class == 0) {
            // goto LABEL_4;
        }
        if (Cv.a == 0) {
            // goto LABEL_4;
        }
        v150 = Cv.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cv.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Cv.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Cv.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Cv.b[0] != 0) {
            v16 = Cv.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Cv.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Cv.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Cv.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Cv.c[0] != 0) {
                        v150 = Cv.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Cv.c[0] != 0) {
                            v150 = Cv.c[0].substring(v151);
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
                            if (Cv.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Cv.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Cv.b(v150);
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
                            if (Cv.c[0] != 0) {
                                v150 = Cv.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Cv.c[0] != 0) {
                                    v150 = Cv.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Cv.c[0] != 0) {
                                        v150 = Cv.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Cv.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Cv.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Cv.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Cv.b == 0) {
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
                                                if (Cv.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Cv.b[(int)v151] = v124;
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
                                                        if (Cv.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Cv.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Cv.b(v150);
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
                                            if (Cv.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Cv.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(86206, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 86206, v94);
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
                                                if (((int)(NativeSupport.raw(86208, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 86208, v148);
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
                                            if (Cv.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Cv.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Cv.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Cv.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cv.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Cv.b(&0x2AC4D355A8A8D);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Cv.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Cv.class == 0) {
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
        v108 = Cv.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Cv.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Cv.b[0].getKey();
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

    // native EA: 0x46ef37d12ff0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37d13770  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Cv.class == 0) {
            // goto LABEL_4;
        }
        if (Cv.a == 0) {
            // goto LABEL_4;
        }
        v37 = Cv.a(arg0);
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
                if (Cv.class == 0) {
                    // goto LABEL_4;
                }
                if (Cv.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Cv.b(v37);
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

    // native EA: 0x46ef37d13bd0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Cv.class == 0) {
            // goto LABEL_4;
        }
        if (Cv.a == 0) {
            // goto LABEL_4;
        }
        v315 = Cv.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cv.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Cv.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Cv.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Cv.b[0] == 0) || (v16 = Cv.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Cv.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Cv.b[0] != 0) {
                v315 = Cv.b[0].getKey();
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
        if (Cv.class == 0) {
            // goto LABEL_4;
        }
        if (Cv.b == 0) {
            // goto LABEL_4;
        }
        v315 = Cv.b(v315);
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
                if (Cv.class == 0) {
                    // goto LABEL_4;
                }
                if (Cv.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Cv.b(v315);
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
        if (Cv.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Cv.a == 0) {
                // goto LABEL_4;
            }
            v315 = Cv.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(86255, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 86255, v105);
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
                v315 = Cv.b(&0x2AC4D355A8A8D);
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
                            if (Cv.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Cv.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Cv.b(v315);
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
                        if (Cv.b == 0) {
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
                        if (Cv.b == 0) {
                            // goto LABEL_289;
                        }
                        Cv.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(86256, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 86256, v172);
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
                        if (((int)(NativeSupport.raw(86257, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 86257, v197);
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
                        if (Cv.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Cv.b[0].getName();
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
                        if (Cv.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Cv.b[0].getName();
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
                                if (((int)(NativeSupport.raw(86258, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 86258, v223);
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
                        if (Cv.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Cv.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Cv.b(&0x2AC4D355A8A8D);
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
            if (Cv.class == 0) {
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

    // native EA: 0x46ef37d170f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 199)) > 0x29) || (, !(_bittest64(&0x20000200001, (int)(v139 + 57))))) {
            if (((int)v139) != 79) {
                if (Cv.class == 0) {
                    // goto LABEL_19;
                }
                if (Cv.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Cv.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Cv.class, Cv.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Cv.b == 0) {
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
                v139 = NativeSupport.raw(a1, Cv.class, Cv.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Cv.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Cv.class, Cv.a, arg4);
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
                                    if (v139 == 163) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 218) {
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
        if (Cv.class == 0) {
            // goto LABEL_19;
        }
        if (Cv.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Cv.class, Cv.c, arg4);
        v20 = env;
        if (Cv.b == 0) {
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
        v139 = NativeSupport.raw(a1, Cv.class, Cv.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Cv.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Cv.class, Cv.a, arg4);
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
                            case 79:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 220:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 240:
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
        if (((int)(NativeSupport.raw(86228, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 86228, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(86230, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 86230, v111);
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
        if (((int)(NativeSupport.raw(86231, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 86231, v114);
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

    // native EA: 0x46ef37d18f10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Cv.a(arg0);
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

    // native EA: 0x46ef37d19590  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Cv.class == 0) {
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
        if (Cv.class == 0) {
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
        if (((int)(NativeSupport.raw(86236, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 86236, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(86237, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 86237, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(86238, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 86238, v79);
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
            super.<init>(v86, Cv.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37d1a740  (()V)
    // lift confidence: high
    private static void _11a0ff76b5a1d867423f811f824f7075() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            Cv.a = odd.cg(v5.lookupClass());
            Cv.b = new Object[(int)21];
            Cv.c = new String[(int)21];
            Cv.a();
        }
    }

}
