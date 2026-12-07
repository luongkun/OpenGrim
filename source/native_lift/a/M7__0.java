package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/M7
public class M7 {

    private oN k; // La/oN;
    private List T; // Ljava/util/List;
    private gp w; // La/gp;
    private boolean Y; // Z
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public M7(oN arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bec2490  (()Ljava/util/List;)
    // lift confidence: low
    public static List m() {
        // assembly fallback; JNI calls observed: AllocObject x21, CallStaticObjectMethodA x1, ExceptionCheck x204, GetStaticLongField x1, GetStaticObjectField x48, NewGlobalRef x16, NewObjectArray x65, NewStringUTF x32, SetObjectArrayElement x181, ThrowNew x2
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3beccf50  (()La/gp;)
    // lift confidence: high
    public gp U() {
            return self.w;
    }

    // native EA: 0x46ef3becd050  (()Ljava/util/List;)
    // lift confidence: high
    public List T() {
            return self.T;
    }

    public UI l(Class arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3becd150  (()V)
    // lift confidence: low
    public void a() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v48;
            long v49;
            long v55;
            long v56;
            long v60;
            long v62;
            long v68;
            long v69;
            long v73;
            long v75;
            long v80;
            long v81;
            long v87;
            long v89;
            long v91;
            long v98;
            long v103;
            long v112;
            long v114;
            long v120;
            long v122;
            long v127;
            long v128;
            long v131;
            long v133;
            long v135;
            long v142;
            long v150;
            long v159;
            long v161;
            long v165;
            long v167;
            long v172;
            long v173;
            long v176;
            long v180;
            long v182;
            long v189;
            long v196;
            long v205;
            long v207;
            long v211;
            long v213;
            long v218;
            long v219;
            long v223;
            float v228;
            float v229;
            long v231;
            long v233;
            long v240;
            long v248;
            long v263;
            long v265;
            long v271;
            long v273;
            long v278;
            long v279;
            long v284;
            long v285;
            long v291;
            long v293;
            long v300;
            long v305;
            long v313;
            long v315;
            long v321;
            long v324;
            long v326;
            long v333;
            long v338;
            long v344;
            long v347;
            long v349;
            long v355;
            long v357;
            long v359;
            long v365;
            long v370;
            long v373;
            long v381;
            long v383;
            long v387;
            long v389;
            long v390;
            long v391;
            long v393;
            long v396;
            long v398;
            long v405;
            long v413;
            long v422;
            long v424;
            long v430;
            long v432;
            long v433;
            long v440;
            long v442;
            long v446;
            long v447;
            long v451;
            long v452;
            long v456;
            long v458;
            long v464;
            long v467;
            long v469;
            long v475;
            long v477;
            long v481;
            long v485;
            long v487;
            long v490;
            long v492;
            long v498;
            long v499;
            long v501;
            long v504;
            long v505;
            long v511;
            long v512;
            long v516;
            long v518;
            long v519;
            byte v520;
            long v522;
            long v525;
            long v529;
            long v531;
            long v537;
            long v538;
            long v543;
            long v545;
            long v548;
            long v550;
            long v556;
            long v558;
            long v560;
            long v565;
            long v566;
            long v570;
            long v572;
            long v574;
            long v581;
            long v586;
            long v595;
            long v597;
            long v603;
            long v606;
            long v609;
            long v619;
            long v621;
            long v622;
            long v630;
            long v631;
            long v632;
            long v636;
            long v637;
            long v639;
            long v640;
            long v641;

        v7 = M7.a ^ 0x5076CB7571E3;
        if (((int)(NativeSupport.raw(78367, v630))) == 0) {
            v291 = Object.lookup();
            return;
            v293 = new Class[3];
            v293[0] = MethodHandles.Lookup.class;
            v293[1] = String.class;
            v293[2] = MethodType.class;
            v300 = MethodType.methodType();
            v640 = v291.findStatic();
            return;
            v305 = new Class[2];
            v305[0] = Long.TYPE;
            v305[1] = Long.TYPE;
            v313 = MethodType.methodType();
            v315 = new Object[3];
            v315[0] = v291;
            v315[1] = "\u00e3";
            v315[2] = v313;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v321 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(a1, 78367, v321);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(78368, v630))) == 0) {
            v324 = Object.lookup();
            return;
            v326 = new Class[3];
            v326[0] = MethodHandles.Lookup.class;
            v326[1] = String.class;
            v326[2] = MethodType.class;
            v333 = MethodType.methodType();
            return;
            v637 = v324.findStatic();
            return;
            v338 = new Class[2];
            v344 = GetStaticObjectField(Long.class);
            v338[0] = v344;
            v338[1] = Long.TYPE;
            v347 = MethodType.methodType();
            v349 = new Object[3];
            v349[0] = v324;
            v349[1] = "\u00e3";
            v349[2] = v347;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v355 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(a1, 78368, v355);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78369, v630))) == 0) {
            v357 = Object.lookup();
            return;
            v359 = new Class[3];
            v359[0] = MethodHandles.Lookup.class;
            v359[1] = String.class;
            v359[2] = MethodType.class;
            v365 = MethodType.methodType();
            return;
            v357.findStatic();
            return;
            v370 = new Class[3];
            v373 = env;
            NativeSupport.raw(a1, v370, 0, Object.class);
            v370[1] = Long.TYPE;
            v370[2] = Long.TYPE;
            v381 = MethodType.methodType();
            v383 = new Object[3];
            v383[0] = v357;
            v383[1] = "\u00c4";
            v383[2] = v381;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v387 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(a1, 78369, v387);
        }
        v35 = new Object[3];
        v35[0] = v33;
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        return;
        if (v19 == 0) {
            // goto LABEL_67;
        }
        if (((int)(NativeSupport.raw(78371, v630))) != 0) {
            // goto LABEL_42;
        }
        if (Object.class == 0) {
            // goto LABEL_339;
        }
        if (lookup == 0) {
            // goto LABEL_339;
        }
        v389 = Object.lookup();
        // goto LABEL_339;
        v432 = env;
        if (Class.class == 0) {
            // goto LABEL_400;
        }
        v433 = NativeSupport.raw(a1, 3, Class.class, 0);
        v432 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_400;
        }
        NativeSupport.raw(a1, v433, 0, MethodHandles.Lookup.class);
        v432 = env;
        if (String.class == 0) {
            // goto LABEL_400;
        }
        NativeSupport.raw(a1, v433, 1, String.class);
        v432 = env;
        if (MethodType.class == 0) {
            // goto LABEL_400;
        }
        NativeSupport.raw(a1, v433, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_339;
        }
        v440 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        // goto LABEL_339;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_339;
        }
        v442 = env;
        if (self.findStatic == 0) {
            v390 = NativeSupport.raw(a1);
            // goto LABEL_340;
        }
        v619 = NativeSupport.raw(a1, aBxes);
        v389.findStatic();
        // goto LABEL_339;
        v432 = env;
        // label LABEL_400:
        v390 = NativeSupport.raw(a1);
        // goto LABEL_340;
        NativeSupport.raw(a1, v446, 0, v447);
        if (Long.class == 0) {
            // goto LABEL_339;
        }
        v451 = env;
        if (Long.TYPE == 0) {
            v390 = NativeSupport.raw(a1);
            // label LABEL_340:
            v393 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_374;
            }
            if ((NativeSupport.raw(a1, v390, Pl.class)) == 0) {
                if ((v390 instanceof Pl) != 0) {
                    // label LABEL_486:
                    // goto LABEL_487;
                }
                // label LABEL_374:
                Throw(v390);
                return;
            }
            // goto LABEL_436;
        }
        v452 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v446[1] = v452;
        v446[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_339;
        }
        v456 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        v432 = env;
        if (Object.class == 0) {
            // goto LABEL_400;
        }
        v458 = NativeSupport.raw(a1, 3, Object.class, 0, v446);
        v458[0] = v389;
        v458[1] = "\u00c4";
        v458[2] = v456;
        if (InternalUtil.class == 0) {
            // goto LABEL_339;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_339;
        }
        v630 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_339;
        }
        v630 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        v464 = NewGlobalRef(v630);
        v630 = sub_46EF4360ED20(a1, 78371, v464);
        // label LABEL_42:
        v48 = env;
        if (Object.class == 0) {
            // goto LABEL_433;
        }
        v49 = NativeSupport.raw(a1, 3, Object.class, 0, v35);
        v49[0] = v390;
        if (Long.class == 0) {
            // goto LABEL_432;
        }
        if (Long.class == 0) {
            // goto LABEL_432;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_432;
        }
        v55 = Long.valueOf();
        v49[1] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        v56 = Long.valueOf();
        v49[2] = v56;
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_432;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_432;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_432;
        }
        v60 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        if (((int)(NativeSupport.raw(78372, v630))) != 0) {
            // goto LABEL_54;
        }
        if (Object.class == 0) {
            // goto LABEL_432;
        }
        if (lookup == 0) {
            // goto LABEL_432;
        }
        v467 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        // goto LABEL_432;
        v48 = env;
        if (Class.class == 0) {
            // goto LABEL_433;
        }
        v469 = NativeSupport.raw(a1, 3, Class.class, 0);
        v48 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_433;
        }
        NativeSupport.raw(a1, v469, 0, MethodHandles.Lookup.class);
        v48 = env;
        if (String.class == 0) {
            // goto LABEL_433;
        }
        NativeSupport.raw(a1, v469, 1, String.class);
        v48 = env;
        if (MethodType.class == 0) {
            // goto LABEL_433;
        }
        NativeSupport.raw(a1, v469, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_432;
        }
        v475 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        // goto LABEL_432;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_432;
        }
        v477 = env;
        if (self.findStatic == 0) {
            v499 = NativeSupport.raw(a1);
            // goto LABEL_434;
        }
        v621 = NativeSupport.raw(a1, aBxes);
        v637 = v467.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        // goto LABEL_432;
        v48 = env;
        if (Class.class == 0) {
            // goto LABEL_433;
        }
        v481 = NativeSupport.raw(a1, 2, Class.class, 0, v621, v475, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_432;
        }
        v485 = env;
        if (Long.TYPE == 0) {
            v499 = NativeSupport.raw(a1);
            // goto LABEL_434;
        }
        v487 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v481[0] = v487;
        v481[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_432;
        }
        v490 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_339;
        }
        v48 = env;
        if (Object.class == 0) {
            // goto LABEL_433;
        }
        v492 = NativeSupport.raw(a1, 3, Object.class, 0, v481);
        v492[0] = v467;
        v492[1] = "\u00f0";
        v492[2] = v490;
        if (InternalUtil.class == 0) {
            // goto LABEL_432;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_432;
        }
        v630 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // label LABEL_339:
            v390 = NativeSupport.exceptionOccurred();
            // goto LABEL_340;
        }
        v630 = InternalUtil.spreadOf();
        v498 = NewGlobalRef(v630);
        v630 = sub_46EF4360ED20(a1, 78372, v498);
        // label LABEL_54:
        v48 = env;
        v62 = NativeSupport.raw(a1, 2, Object.class, 0, v49);
        v68 = Long.valueOf();
        v62[0] = v68;
        v69 = Long.valueOf();
        v62[1] = v69;
        v73 = InternalUtil.invokeSpread();
        if (v60 != v73) {
            return;
        }
        // label LABEL_67:
        if (((int)(NativeSupport.raw(78375, v630))) == 0) {
            v396 = Object.lookup();
            return;
            v398 = new Class[3];
            v398[0] = MethodHandles.Lookup.class;
            v398[1] = String.class;
            v398[2] = MethodType.class;
            v405 = MethodType.methodType();
            return;
            v396.findStatic();
            v413 = new Class[3];
            v413[0] = Object.class;
            v413[1] = Long.TYPE;
            v413[2] = Long.TYPE;
            v422 = MethodType.methodType();
            v424 = new Object[3];
            v424[0] = v396;
            v424[1] = "\u00c4";
            v424[2] = v422;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v430 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(a1, 78375, v430);
        }
        v75 = new Object[3];
        v75[0] = v45;
        v80 = Long.valueOf();
        v75[1] = v80;
        v81 = Long.valueOf();
        v75[2] = v81;
        InternalUtil.invokeSpread();
        v87 = env;
        v631 = NativeSupport.raw(a1, self);
        if (((int)(NativeSupport.raw(78376, v630))) == 0) {
            v89 = Object.lookup();
            return;
            v91 = new Class[3];
            v91[0] = MethodHandles.Lookup.class;
            v91[1] = String.class;
            v91[2] = MethodType.class;
            v98 = MethodType.methodType();
            return;
            v636 = v89.findStatic();
            return;
            v103 = new Class[3];
            v103[0] = Object.class;
            v103[1] = Long.TYPE;
            v103[2] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v89;
            v114[1] = "\u00c4";
            v114[2] = v112;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(a1, 78376, v120);
        }
        v122 = new Object[3];
        v122[0] = v631;
        v127 = Long.valueOf();
        v122[1] = v127;
        v128 = Long.valueOf();
        v122[2] = v128;
        v131 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(78377, v630))) == 0) {
            v133 = Object.lookup();
            return;
            v135 = new Class[3];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v142 = MethodType.methodType();
            return;
            v641 = v133.findStatic();
            v150 = new Class[3];
            v150[0] = Object.class;
            v150[1] = Long.TYPE;
            v150[2] = Long.TYPE;
            v159 = MethodType.methodType();
            v161 = new Object[3];
            v161[0] = v133;
            v161[1] = "\u00c4";
            v161[2] = v159;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(a1, 78377, v165);
        }
        v167 = new Object[3];
        v167[0] = v131;
        v172 = Long.valueOf();
        v167[1] = v172;
        v173 = Long.valueOf();
        v167[2] = v173;
        v176 = InternalUtil.invokeSpread();
        v631 = v176.floatValue();
        if (((int)(NativeSupport.raw(78378, v630))) == 0) {
            v180 = Object.lookup();
            return;
            v182 = new Class[3];
            v182[0] = MethodHandles.Lookup.class;
            v182[1] = String.class;
            v182[2] = MethodType.class;
            v189 = MethodType.methodType();
            return;
            v639 = v180.findStatic();
            v196 = new Class[3];
            v196[0] = Object.class;
            v196[1] = Long.TYPE;
            v196[2] = Long.TYPE;
            v205 = MethodType.methodType();
            v207 = new Object[3];
            v207[0] = v180;
            v207[1] = "\u00c4";
            v207[2] = v205;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v211 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(a1, 78378, v211);
        }
        v213 = new Object[3];
        v213[0] = v131;
        v218 = Long.valueOf();
        v213[1] = v218;
        v219 = Long.valueOf();
        v213[2] = v219;
        v223 = InternalUtil.invokeSpread();
        v631 = v223.floatValue();
        v632 = 1082130432;
        if (self == 0) {
        }
        v228 = ((float)(v631 + (-180.0))) * 0.5;
        v229 = v631 * 0.25;
        v632 = v228;
        v7 = v229;
        if (((int)(NativeSupport.raw(78379, v630))) == 0) {
            v231 = Object.lookup();
            return;
            v233 = new Class[3];
            v233[0] = MethodHandles.Lookup.class;
            v233[1] = String.class;
            v233[2] = MethodType.class;
            v240 = MethodType.methodType();
            return;
            v231.findStatic();
            v248 = new Class[5];
            v248[0] = Object.class;
            v248[1] = Float.TYPE;
            v248[2] = Float.TYPE;
            v248[3] = Long.TYPE;
            v248[4] = Long.TYPE;
            v263 = MethodType.methodType();
            v265 = new Object[3];
            v265[0] = v231;
            v265[1] = "\u00c4";
            v265[2] = v263;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v271 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(a1, 78379, v271);
        }
        v273 = new Object[5];
        v273[0] = self.k;
        v278 = Float.valueOf();
        v273[1] = v278;
        v279 = Float.valueOf();
        v273[2] = v279;
        v284 = Long.valueOf();
        v273[3] = v284;
        v285 = Long.valueOf();
        v273[4] = v285;
        InternalUtil.invokeSpread();
        v632 = v228;
        v7 = v229;
        if (self.w != 0) {
            self.w.Y(v632);
            return;
        }
        // goto LABEL_530;
        return;
        // goto LABEL_432;
        // label LABEL_433:
        v499 = NativeSupport.raw(a1);
        // goto LABEL_434;
        // goto LABEL_339;
        // label LABEL_432:
        v499 = NativeSupport.exceptionOccurred();
        // label LABEL_434:
        v501 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_455:
            // goto LABEL_374;
        }
        if ((NativeSupport.raw(a1, v499, Pl.class)) == 0) {
            v520 = v499 instanceof Pl;
            // label LABEL_485:
            if (v520 != 0) {
                // goto LABEL_486;
            }
            // goto LABEL_374;
        }
        // label LABEL_436:
        if (((int)(NativeSupport.raw(78373, v630))) != 0) {
            // goto LABEL_437;
        }
        // label LABEL_453:
        v519 = NativeSupport.exceptionOccurred();
        // label LABEL_483:
        v558 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_374;
        }
        v520 = NativeSupport.raw(a1, v519, Pl.class);
        // goto LABEL_485;
        v504 = env;
        if (Class.class == 0) {
            // goto LABEL_482;
        }
        v522 = NativeSupport.raw(a1, 3, Class.class, 0);
        v504 = env;
        // label LABEL_482:
        v519 = NativeSupport.raw(a1);
        // goto LABEL_483;
        NativeSupport.raw(a1, v522, 2, v525);
        if (methodType == 0) {
            // goto LABEL_453;
        }
        v529 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_453;
        }
        // goto LABEL_453;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_453;
        }
        v531 = env;
        if (self.findStatic == 0) {
            v519 = NativeSupport.raw(a1);
            // goto LABEL_483;
        }
        v622 = NativeSupport.raw(a1, aBxes);
        v518.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_453;
        }
        if (Pl.class == 0) {
            v391 = NativeSupport.exceptionOccurred();
            // goto LABEL_455;
        }
        v537 = env;
        if (Class.class == 0) {
            // goto LABEL_534;
        }
        v538 = NativeSupport.raw(a1, 3, Class.class, 0, v622, v529, MethodHandles.Lookup.class);
        v537 = env;
        if (Object.class == 0) {
            // goto LABEL_534;
        }
        NativeSupport.raw(a1, v538, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_481;
        }
        v543 = env;
        if (Long.TYPE == 0) {
            v556 = NativeSupport.raw(a1);
            // goto LABEL_542;
        }
        v545 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v538[1] = v545;
        v538[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_481;
        }
        v548 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        v537 = env;
        if (Object.class == 0) {
            // label LABEL_534:
            v556 = NativeSupport.raw(a1);
            // goto LABEL_542;
        }
        v550 = NativeSupport.raw(a1, 3, Object.class, 0, v538);
        v550[0] = v518;
        v550[1] = "\u00e3";
        v550[2] = v548;
        v630 = InternalUtil.invokeMethodHandle();
        v630 = InternalUtil.spreadOf();
        v609 = NewGlobalRef(v630);
        v630 = sub_46EF4360ED20(a1, 78373, v609);
        // label LABEL_437:
        v504 = env;
        v505 = NativeSupport.raw(a1, 3, Object.class, 0);
        v505[0] = v499;
        v511 = Long.valueOf();
        v505[1] = v511;
        v512 = Long.valueOf();
        v505[2] = v512;
        v516 = InternalUtil.invokeSpread();
        if (v516 != 0) {
            Throw();
        } else {
            v606 = env;
            if (NullPointerException.class == 0) {
                v519 = NativeSupport.raw(a1);
                // goto LABEL_483;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_453;
        // goto LABEL_482;
        // label LABEL_481:
        v556 = NativeSupport.exceptionOccurred();
        // label LABEL_542:
        if ((v556 instanceof Pl) == 0) {
            Throw(v556);
            return;
        }
        // label LABEL_487:
        if (((int)(NativeSupport.raw(78374, v630))) == 0) {
            v572 = Object.lookup();
            return;
            v574 = new Class[3];
            v574[0] = MethodHandles.Lookup.class;
            v574[1] = String.class;
            v574[2] = MethodType.class;
            v581 = MethodType.methodType();
            return;
            v572.findStatic();
            return;
            v586 = new Class[3];
            v586[0] = Object.class;
            v586[1] = Long.TYPE;
            v586[2] = Long.TYPE;
            v595 = MethodType.methodType();
            v597 = new Object[3];
            v597[0] = v572;
            v597[1] = "\u00e3";
            v597[2] = v595;
            v630 = InternalUtil.invokeMethodHandle();
            v630 = InternalUtil.spreadOf();
            v603 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(a1, 78374, v603);
        }
        v560 = new Object[3];
        v560[0] = v556;
        v565 = Long.valueOf();
        v560[1] = v565;
        v566 = Long.valueOf();
        v560[2] = v566;
        v570 = InternalUtil.invokeSpread();
        if (v570 != 0) {
            Throw();
            return;
        }
        // label LABEL_530:
    }

    private void L(long arg0) {
        // non-native method; body present in original jar bytecode
    }

    public void s(Y5 arg0) {
        // non-native method; body present in original jar bytecode
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bed4290  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bed42a0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3bed4a30  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x32F2;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (M7.d == 0) {
            // goto LABEL_206;
        }
        v158 = M7.d.get(v9);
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
        if (M7.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= M7.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(M7.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(M7.c, v40, 2);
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
        if (M7.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = M7.e.get(v158);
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
            if (((int)(NativeSupport.raw(78380, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 78380, v119);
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
            if (((int)(NativeSupport.raw(78381, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 78381, v125);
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
                        if (((int)(NativeSupport.raw(78382, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x37004D002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 78382, v155);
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
            if (M7.class == 0) {
                // goto LABEL_185;
            }
            if (M7.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (M7.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, M7.class, M7.e);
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
        if (M7.d == 0) {
            // goto LABEL_206;
        }
        v158 = M7.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3bed6d40  ((IJIIJ)I)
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

    // native EA: 0x46ef3bed6e10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = M7.a(v73);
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

    // native EA: 0x46ef3bed7a10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (M7.class == 0) {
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
        if (((int)(NativeSupport.raw(78383, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 78383, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(78384, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 78384, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(78385, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 78385, v86);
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

    // native EA: 0x46ef3bed8c80  ((JJ)I)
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
        if (M7.class == 0) {
            // goto LABEL_138;
        }
        if (M7.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (M7.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= M7.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (M7.g[0] != 0) {
            // goto LABEL_7;
        }
        if (M7.class == 0) {
            // goto LABEL_138;
        }
        if (M7.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (M7.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= M7.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((M7.f[0] != 0) && ((M7.f[0] instanceof String) != 0)) {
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
                    v62 = ((-22) + ((v5 >> 35) & 0x7F)) + ((((-22) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = M7.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (M7.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = M7.f[0].toCharArray();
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
                        if (M7.class == 0) {
                            break;
                        }
                        if (M7.g == 0) {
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
                        if (M7.g == 0) {
                            // goto LABEL_135;
                        }
                        M7.g[(int)v6] = v50;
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

    // native EA: 0x46ef3bed9b40  (()V)
    // lift confidence: low
    private static void b() {
            long v35;
            long v37;
            long v39;
            long v41;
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
            long v75;
            long v77;
            long v78;
            long v80;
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
            long v114;
            long v115;
            long v116;
            long v117;
            long v118;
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
            Object[] v167 = new Object[3];
            Object[] v170 = new Object[4];
            Object[] v173 = new Object[3];
            Object[] v175 = new Object[5];
            Object[] v178 = new Object[4];
            Object[] v179 = new Object[8];
            Object[] v181 = new Object[6];
            Object[] v182 = new Object[6];
            Object[] v183 = new Object[6];
            Object[] v184 = new Object[6];
            Object[] v185 = new Object[6];
            Object[] v186 = new Object[6];
            Object[] v187 = new Object[6];
            Object[] v188 = new Object[6];
            Object[] v189 = new Object[11];

        if (((int)(NativeSupport.raw(78386, v135))) != 0) {
            if (M7.f == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x35000900420021);
            v135 = v35.intern();
            v37 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 78386, v37);
            if (M7.f == 0) {
                // goto LABEL_70;
            }
        }
        M7.f[0] = v135;
        if (((int)(NativeSupport.raw(78387, v134))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x2A00290005003E);
            v134 = v39.intern();
            v41 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 78387, v41);
        }
        M7.f[1] = v134;
        if (((int)(NativeSupport.raw(78388, v133))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x4F00410018004E);
            v133 = v42.intern();
            v44 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 78388, v44);
        }
        M7.f[2] = v133;
        if (((int)(NativeSupport.raw(78389, v132))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v132 = v45.intern();
            v47 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 78389, v47);
        }
        M7.f[3] = v132;
        if (((int)(NativeSupport.raw(78390, v131))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x620048001F004B);
            v131 = v48.intern();
            v50 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 78390, v50);
        }
        M7.f[4] = v131;
        if (((int)(NativeSupport.raw(78391, v130))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x36002300580003);
            v130 = v51.intern();
            v53 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 78391, v53);
        }
        M7.f[5] = v130;
        if (((int)(NativeSupport.raw(78392, v129))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x59002D0014007F);
            v129 = v54.intern();
            v56 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 78392, v56);
        }
        M7.f[6] = v129;
        if (((int)(NativeSupport.raw(78393, v128))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x34000600330057);
            v128 = v57.intern();
            v59 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 78393, v59);
        }
        M7.f[7] = v128;
        M7.f[8] = Float.TYPE;
        if (((int)(NativeSupport.raw(78394, v127))) != 0) {
            if (M7.g == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v127 = v60.intern();
            v62 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(env, 78394, v62);
            if (M7.g == 0) {
                // goto LABEL_70;
            }
        }
        M7.g[8] = v127;
        M7.f[9] = Void.TYPE;
        if (((int)(NativeSupport.raw(78395, v126))) != 0) {
            if (M7.g != 0) {
                // goto LABEL_48;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v126 = v63.intern();
            v65 = NewGlobalRef(v126);
            v126 = sub_46EF4360ED20(env, 78395, v65);
            if (M7.g != 0) {
                // label LABEL_48:
                M7.g[9] = v126;
                if (((int)(NativeSupport.raw(78396, v125))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x7500760003004B);
                    v125 = v66.intern();
                    v68 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 78396, v68);
                }
                M7.f[10] = v125;
                if (((int)(NativeSupport.raw(78397, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v124 = v69.intern();
                    v71 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 78397, v71);
                }
                M7.f[11] = v124;
                if (((int)(NativeSupport.raw(78398, v123))) != 0) {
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
                    v123 = v72.intern();
                    v74 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 78398, v74);
                }
                M7.f[12] = v123;
                if (((int)(NativeSupport.raw(78399, v122))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v122 = v75.intern();
                    v77 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 78399, v77);
                }
                M7.f[13] = v122;
                if (((int)(NativeSupport.raw(78400, v121))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v121 = v78.intern();
                    v80 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 78400, v80);
                }
                M7.f[14] = v121;
                if (((int)(NativeSupport.raw(78401, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v120 = v81.intern();
                    v83 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 78401, v83);
                }
                M7.f[15] = v120;
                if (((int)(NativeSupport.raw(78402, v119))) != 0) {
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
                    v85 = NativeSupport.newString(stack);
                    v119 = v85.intern();
                    v87 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 78402, v87);
                }
                M7.f[16] = v119;
                if (((int)(NativeSupport.raw(78403, v118))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v118 = v89.intern();
                    v91 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 78403, v91);
                }
                M7.f[17] = v118;
                if (((int)(NativeSupport.raw(78404, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v117 = v93.intern();
                    v95 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 78404, v95);
                }
                M7.f[18] = v117;
                if (((int)(NativeSupport.raw(78405, v116))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v116 = v97.intern();
                    v99 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 78405, v99);
                }
                M7.f[19] = v116;
                if (((int)(NativeSupport.raw(78406, v115))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v101 = NativeSupport.newString(stack);
                    v115 = v101.intern();
                    v103 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 78406, v103);
                }
                M7.f[20] = v115;
                if (((int)(NativeSupport.raw(78407, v114))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v114 = v105.intern();
                    v107 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 78407, v107);
                }
                M7.f[21] = v114;
                if (((int)(NativeSupport.raw(78408, v113))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(stack);
                    v113 = v109.intern();
                    v111 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 78408, v111);
                }
                M7.f[22] = v113;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3bedc170  ((JJ)Ljava/lang/Class;)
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

        v53 = M7.a(arg0);
        v54 = v53;
        if (M7.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= M7.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((M7.f[0] == 0) || (v15 = M7.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((M7.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (M7.class == 0) {
            // goto LABEL_41;
        }
        if (M7.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (M7.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, M7.class, M7.g);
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
        if (M7.class == 0) {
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
        if (M7.class == 0) {
            // goto LABEL_41;
        }
        if (M7.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, M7.class, M7.f);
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

    // native EA: 0x46ef3bedc950  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bedcdd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (M7.class == 0) {
            // goto LABEL_4;
        }
        if (M7.a == 0) {
            // goto LABEL_4;
        }
        v30 = M7.a(arg0);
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
                if (M7.class == 0) {
                    // goto LABEL_4;
                }
                if (M7.b == 0) {
                    // goto LABEL_4;
                }
                v30 = M7.b(v30);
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

    // native EA: 0x46ef3bedd1b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (M7.class == 0) {
            // goto LABEL_4;
        }
        if (M7.a == 0) {
            // goto LABEL_4;
        }
        v150 = M7.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (M7.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (M7.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= M7.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (M7.f[0] != 0) {
            v16 = M7.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (M7.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (M7.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < M7.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (M7.g[0] != 0) {
                        v150 = M7.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (M7.g[0] != 0) {
                            v150 = M7.g[0].substring(v151);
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
                            if (M7.class == 0) {
                                // goto LABEL_4;
                            }
                            if (M7.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = M7.b(v150);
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
                            if (M7.g[0] != 0) {
                                v150 = M7.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (M7.g[0] != 0) {
                                    v150 = M7.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (M7.g[0] != 0) {
                                        v150 = M7.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = M7.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (M7.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = M7.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (M7.f == 0) {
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
                                                if (M7.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                M7.f[(int)v151] = v124;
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
                                                        if (M7.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (M7.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = M7.b(v150);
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
                                            if (M7.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = M7.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(78409, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 78409, v94);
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
                                                if (((int)(NativeSupport.raw(78410, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 78410, v148);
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
                                            if (M7.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = M7.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = M7.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (M7.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (M7.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = M7.b(&0x2EFF99FC73917);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = M7.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (M7.class == 0) {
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
        v108 = M7.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (M7.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = M7.f[0].getKey();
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

    // native EA: 0x46ef3bedf190  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bedf910  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (M7.class == 0) {
            // goto LABEL_4;
        }
        if (M7.a == 0) {
            // goto LABEL_4;
        }
        v37 = M7.a(arg0);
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
                if (M7.class == 0) {
                    // goto LABEL_4;
                }
                if (M7.b == 0) {
                    // goto LABEL_4;
                }
                v37 = M7.b(v37);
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

    // native EA: 0x46ef3bedfd70  ((JJ)Ljava/lang/reflect/Method;)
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

        if (M7.class == 0) {
            // goto LABEL_4;
        }
        if (M7.a == 0) {
            // goto LABEL_4;
        }
        v315 = M7.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (M7.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (M7.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= M7.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((M7.f[0] == 0) || (v16 = M7.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = M7.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (M7.f[0] != 0) {
                v315 = M7.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
        if (M7.class == 0) {
            // goto LABEL_4;
        }
        if (M7.b == 0) {
            // goto LABEL_4;
        }
        v315 = M7.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
                if (M7.class == 0) {
                    // goto LABEL_4;
                }
                if (M7.b == 0) {
                    // goto LABEL_4;
                }
                v315 = M7.b(v315);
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
        if (M7.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (M7.a == 0) {
                // goto LABEL_4;
            }
            v315 = M7.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(78411, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 78411, v105);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = M7.b(&0x2EFF99FC73917);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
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
                            if (M7.class == 0) {
                                // goto LABEL_4;
                            }
                            if (M7.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = M7.b(v315);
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
                        if (M7.f == 0) {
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
                        if (M7.f == 0) {
                            // goto LABEL_289;
                        }
                        M7.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(78412, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 78412, v172);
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
                        if (((int)(NativeSupport.raw(78413, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 78413, v197);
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
                        if (M7.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = M7.f[0].getName();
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
                        if (M7.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = M7.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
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
                                if (((int)(NativeSupport.raw(78414, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 78414, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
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
                        if (M7.class == 0) {
                            // goto LABEL_4;
                        }
                        if (M7.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = M7.b(&0x2EFF99FC73917);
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
            if (M7.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3bee3290  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 239) {
            if ((((int)v138) != 69) && (((int)v138) != 112)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 248) || (((int)v138) == 240)) {
            // label LABEL_11:
            if (M7.class == 0) {
                // goto LABEL_22;
            }
            if (M7.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (M7.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, M7.class, M7.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (M7.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, M7.class, M7.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (M7.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, M7.class, M7.a, arg4);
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
                        case 69:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 240:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 248:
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
        if (M7.class == 0) {
            // goto LABEL_22;
        }
        if (M7.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, M7.class, M7.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (M7.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, M7.class, M7.f);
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
        if (M7.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, M7.class, M7.a, arg4);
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
                                if (v138 == 227) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 196) {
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
        if (((int)(NativeSupport.raw(78415, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 78415, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(78416, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 78416, v110);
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
        if (((int)(NativeSupport.raw(78417, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 78417, v113);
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

    // native EA: 0x46ef3bee50b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = M7.a(arg0);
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

    // native EA: 0x46ef3bee5730  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (M7.class == 0) {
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
        if (M7.class == 0) {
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
        if (((int)(NativeSupport.raw(78418, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 78418, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(78419, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 78419, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(78420, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 78420, v79);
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
            super.<init>(v86, M7.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bee68e0  (()V)
    // lift confidence: low
    private static void _839f781114de7fe34ea3b114e8874715() {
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
            Object[] v383 = new Object[4];
            Object[] v385 = new Object[4];
            Object[] v386 = new Object[4];
            Object[] v387 = new Object[6];
            Object[] v388 = new Object[39];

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
        if (odd.EE == 0) {
            // goto LABEL_4;
        }
        v293 = odd.EE(v293);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (M7.class == 0) {
            // goto LABEL_4;
        }
        if (M7.a == 0) {
            // goto LABEL_4;
        }
        M7.a = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v293 = 23;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v293 = new Object[(int)v293];
        if (v293 == 0) {
            // goto LABEL_4;
        }
        if (M7.f == 0) {
            // goto LABEL_4;
        }
        M7.f = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v293 = 23;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v293 = new String[(int)v293];
        if (v293 == 0) {
            // goto LABEL_4;
        }
        if (M7.g == 0) {
            // goto LABEL_4;
        }
        M7.g = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (M7.b == 0) {
            // goto LABEL_4;
        }
        M7.b();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (M7.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = M7.a ^ 0x5C075D89E893;
        if (((int)(NativeSupport.raw(78421, v326))) != 0) {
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
            v24 = sub_46EF4360ED20(env, 78421, v44);
        }
        v293 = Cipher.getInstance(v24);
        v294 = (int)(((int)(v293 >>> 32)) >>> 32);
        v294 = 2;
        if (((int)(NativeSupport.raw(78422, v325))) != 0) {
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
            v29 = sub_46EF4360ED20(env, 78422, v47);
        }
        v295.m256i_i64[0] = v29;
        v295.m256i_i64[0] = SecretKeyFactory.getInstance(v295);
        v295.m256i_i32[2] = 8;
        v33 = new byte[8];
        v295.m256i_i64[1] = v33;
        if (v33 != 0) {
            v295.m256i_i64[2] = v33;
            v295.m256i_i32[6] = 0;
            v35 = HIBYTE(M7.a);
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
            if (((int)(NativeSupport.raw(78424, v324))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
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
                v64 = sub_46EF4360ED20(env, 78424, v79);
            }
            v294 = -1;
            if (((int)(NativeSupport.raw(78425, v323))) != 0) {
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
                v65 = sub_46EF4360ED20(env, 78425, v82);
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
            if (M7.class == 0) {
                // goto LABEL_4;
            }
            if (M7.a == 0) {
                // goto LABEL_4;
            }
            v294 = M7.a(v294);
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
            if (M7.class == 0) {
                // goto LABEL_4;
            }
            if (M7.b == 0) {
                // goto LABEL_4;
            }
            M7.b = v294;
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
            if (M7.class == 0) {
                // goto LABEL_4;
            }
            if (M7.e == 0) {
                // goto LABEL_4;
            }
            M7.e = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(78427, v322))) != 0) {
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
                v95 = sub_46EF4360ED20(env, 78427, v98);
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
            if (((int)(NativeSupport.raw(78429, v321))) != 0) {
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
                v103 = sub_46EF4360ED20(env, 78429, v106);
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
            v293 = 17;
            v138 = new long[17];
            if (v138 == 0) {
                // goto LABEL_4;
            }
            v293 = 0;
            if (((int)(NativeSupport.raw(78430, v320))) != 0) {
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
                v140 = sub_46EF4360ED20(env, 78430, v143);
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
            if (((int)(NativeSupport.raw(78431, v319))) != 0) {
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
                v154 = sub_46EF4360ED20(env, 78431, v157);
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
                                                                if (((int)(NativeSupport.raw(78432, v318))) != 0) {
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
                                                                    v240 = sub_46EF4360ED20(env, 78432, v247);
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
                                                                    M7.c = v138;
                                                                    v286 = new ConcurrentHashMap();
                                                                    if (v286 != 0) {
                                                                        if (v286 == 0) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        super.<init>();
                                                                        M7.d = v286;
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
                                                            if (((int)(NativeSupport.raw(78433, v317))) != 0) {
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
                                                                v249 = sub_46EF4360ED20(env, 78433, v252);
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
