package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/rF
public class rF {

    private static int S; // I
    private static long v; // J
    private static int F; // I
    private ExecutorService r; // Ljava/util/concurrent/ExecutorService;
    private List e; // Ljava/util/List;
    private Queue X; // Ljava/util/Queue;
    private ArrayDeque B; // Ljava/util/ArrayDeque;
    private PN E; // La/PN;
    private LongConsumer s; // Ljava/util/function/LongConsumer;
    private static boolean O; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public rF() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3fd22a40  ((La/tb;)V)
    // lift confidence: low
    public void S(tb arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x2, CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x198, ExceptionClear x23, ExceptionOccurred x49, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x39, IsInstanceOf x22, IsSameObject x1, NewGlobalRef x18, NewObjectArray x74, NewStringUTF x37, PopLocalFrame x1, SetObjectArrayElement x206, Throw x7, Thro
        return;
    }

    // native EA: 0x46ef3fd2e0b0  ((La/tb;)V)
    // lift confidence: low
    public void t(tb arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v26;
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
            long v66;
            long v68;
            long v70;
            long v71;
            long v77;
            long v78;
            long v82;
            long v84;
            long v85;
            long v87;
            long v90;
            long v95;
            long v96;
            long v100;
            long v101;
            long v104;
            long v105;
            long v111;
            long v112;
            long v114;
            long v116;
            long v118;
            long v124;
            long v125;
            long v129;
            long v131;
            long v137;
            long v138;
            long v142;
            long v150;
            long v152;
            long v161;
            long v166;
            long v169;
            long v172;
            long v180;
            long v186;
            long v189;
            long v193;
            long v199;
            long v201;
            long v205;
            long v213;
            long v215;
            long v227;
            long v232;
            long v233;
            long v235;
            long v237;
            long v239;
            long v247;
            long v253;
            long v256;
            long v259;
            long v265;
            long v267;
            long v271;
            long v274;
            long v276;
            long v283;
            long v288;
            long v297;
            long v299;
            long v305;
            long v308;
            long v309;
            long v316;
            long v318;
            long v324;
            long v325;
            long v330;
            long v332;
            long v335;
            long v336;
            long v338;
            long v339;
            long v341;
            long v343;
            long v345;
            long v348;
            long v349;
            long v356;
            long v360;
            long v363;
            long v367;
            long v370;
            long v373;
            long v375;
            long v381;
            long v384;
            long v386;
            long v388;
            long v394;
            long v399;
            long v404;
            long v408;
            long v410;
            long v416;
            long v418;
            long v424;
            long v428;
            long v430;
            long v438;
            long v447;
            long v448;
            long v453;
            long v456;
            long v458;
            long v464;
            long v467;
            long v468;
            long v474;
            long v476;
            long v480;
            long v484;
            long v486;
            long v489;
            long v491;
            long v497;
            long v499;
            long v505;
            long v506;
            long v510;
            long v512;
            long v514;
            long v517;
            long v520;
            long v526;
            long v532;
            long v535;
            long v537;
            long v543;
            long v545;
            long v547;
            long v553;
            long v554;
            long v558;
            long v573;
            long v576;
            long v581;
            long v583;
            long v585;
            long v593;
            long v599;
            long v602;
            long v606;
            long v612;
            long v614;
            long v616;
            long v620;
            long v623;
            long v627;
            long v629;
            long v630;
            long v632;
            long v635;
            long v637;
            long v638;
            long v645;
            long v647;
            long v648;
            long v650;
            long v651;
            long v652;
            long v654;
            long v655;
            long v656;
            long v657;

        v9 = rF.a ^ 0x61F7EFF32D06;
        if (((int)(NativeSupport.raw(21365, v650))) == 0) {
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
            v59[1] = "\u00d3";
            v59[2] = v57;
            v650 = InternalUtil.invokeMethodHandle();
            v650 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 21365, v65);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v647 = (int)(v21.booleanValue());
        v66 = NativeSupport.exceptionOccurred();
        // label LABEL_52:
        v68 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_496;
        }
        if ((NativeSupport.raw(a1, v66, RuntimeException.class)) == 0) {
            // goto LABEL_497;
        }
        // goto LABEL_54;
        v26 = env;
        if (Boolean.requireNonNull == 0) {
            v66 = NativeSupport.raw(a1);
            // goto LABEL_52;
        }
        v648 = NativeSupport.raw(a1, v24, Boolean.requireNonNull, arg0);
        if (NativeSupport.hasException()) {
            v27 = NativeSupport.exceptionOccurred();
            v29 = env;
            if ((NativeSupport.raw(a1, v27, RuntimeException.class)) == 0) {
                // goto LABEL_285;
            }
            // goto LABEL_54;
            NativeSupport.raw(a1);
            // goto LABEL_285;
        }
        if (((int)v647) != 0) {
            return;
        }
        if (((int)(NativeSupport.raw(21366, v650))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_308;
            }
            if (lookup == 0) {
                // goto LABEL_308;
            }
            v338 = Object.lookup();
            // goto LABEL_308;
            v348 = env;
            if (Class.class == 0) {
                // goto LABEL_421;
            }
            v349 = NativeSupport.raw(a1, 3, Class.class, 0);
            v348 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_421;
            }
            NativeSupport.raw(a1, v349, 0, MethodHandles.Lookup.class);
            v348 = env;
            if (String.class == 0) {
                // goto LABEL_421;
            }
            NativeSupport.raw(a1, v349, 1, String.class);
            v348 = env;
            if (MethodType.class == 0) {
                // goto LABEL_421;
            }
            NativeSupport.raw(a1, v349, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_308;
            }
            v356 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            if (rF.class == 0) {
                // goto LABEL_308;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_308;
            }
            v360 = env;
            if (self.findStatic == 0) {
                // goto LABEL_422;
            }
            v629 = NativeSupport.raw(a1, "c");
            v651 = v338.findStatic();
            // goto LABEL_308;
            v348 = env;
            if (Class.class == 0) {
                // goto LABEL_421;
            }
            v363 = NativeSupport.raw(a1, 2, Class.class, 0, v629, v356);
            if (Long.class == 0) {
                // goto LABEL_308;
            }
            v367 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_423;
            }
            v370 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v363[0] = v370;
            v363[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_308;
            }
            v373 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            v348 = env;
            if (Object.class == 0) {
                // goto LABEL_421;
            }
            v375 = NativeSupport.raw(a1, 3, Object.class, 0, v363);
            v375[0] = v338;
            v375[1] = "\u00d3";
            v375[2] = v373;
            if (InternalUtil.class == 0) {
                // goto LABEL_308;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_308;
            }
            v650 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_308;
            }
            v650 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            v381 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 21366, v381);
        }
        v104 = env;
        if (Object.class == 0) {
            // label LABEL_315:
            v343 = NativeSupport.raw(a1);
            // goto LABEL_316;
        }
        v105 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_313;
        }
        if (Long.class == 0) {
            // goto LABEL_313;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_313;
        }
        v111 = Long.valueOf();
        v105[0] = v111;
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        v112 = Long.valueOf();
        v105[1] = v112;
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        // label LABEL_313:
        v343 = NativeSupport.exceptionOccurred();
        // label LABEL_316:
        v345 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_321;
        }
        if ((NativeSupport.raw(a1, v343, RuntimeException.class)) == 0) {
            if ((v343 instanceof RuntimeException) != 0) {
                // goto LABEL_75;
            }
            // goto LABEL_497;
        }
        // label LABEL_54:
        if (((int)(NativeSupport.raw(21369, v650))) != 0) {
            // label LABEL_55:
            v70 = env;
            if (Object.class == 0) {
                v27 = NativeSupport.raw(a1);
                v68 = env;
                if ((NativeSupport.raw(a1, v27, RuntimeException.class)) != 0) {
                    // goto LABEL_75;
                }
                // goto LABEL_497;
                // label LABEL_496:
                NativeSupport.raw(a1);
                // goto LABEL_497;
            }
            v71 = NativeSupport.raw(a1, 3, Object.class, 0);
            v71[0] = v343;
            if (Long.class == 0) {
                // goto LABEL_71;
            }
            if (Long.class == 0) {
                // goto LABEL_71;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_71;
            }
            v77 = Long.valueOf();
            v71[1] = v77;
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            v78 = Long.valueOf();
            v71[2] = v78;
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_71;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_71;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_71;
            }
            v82 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (v82 != 0) {
                Throw();
                // label LABEL_71:
                v85 = env;
                // label LABEL_72:
                v87 = NativeSupport.raw(a1);
                // goto LABEL_73;
            }
            v384 = env;
            // label LABEL_349:
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_71;
            v87 = NativeSupport.raw(a1);
            // label LABEL_73:
            v68 = env;
            if ((NativeSupport.raw(a1, v87, RuntimeException.class)) != 0) {
                // label LABEL_75:
                // goto LABEL_76;
            }
            // label LABEL_497:
            v101 = env;
            // goto LABEL_498;
            // goto LABEL_496;
        }
        if (Object.class == 0) {
            // goto LABEL_71;
        }
        if (lookup == 0) {
            // goto LABEL_71;
        }
        v84 = Object.lookup();
        // goto LABEL_71;
        v308 = env;
        v309 = NativeSupport.raw(a1, 3, Class.class, 0);
        v308 = env;
        NativeSupport.raw(a1, v309, 0, MethodHandles.Lookup.class);
        v308 = env;
        NativeSupport.raw(a1, v309, 1, String.class);
        v308 = env;
        NativeSupport.raw(a1, v309, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_71;
        }
        v316 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        // goto LABEL_71;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_71;
        }
        v318 = env;
        v627 = NativeSupport.raw(a1, "c");
        v84.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        v324 = env;
        v325 = NativeSupport.raw(a1, 3, Class.class, 0, v627, v316);
        v324 = env;
        NativeSupport.raw(a1, v325, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_304;
        }
        v330 = env;
        if (Long.TYPE == 0) {
            v336 = NativeSupport.raw(a1);
            // goto LABEL_389;
        }
        v332 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v325[1] = v332;
        v325[2] = Long.TYPE;
        // label LABEL_304:
        // label LABEL_389:
        if ((v336 instanceof RuntimeException) == 0) {
            v101 = env;
            // goto LABEL_498;
        }
        // goto LABEL_76;
        v324 = env;
        v418 = NativeSupport.raw(a1, 3, Object.class, 0, v325);
        v418[0] = v84;
        v418[1] = "\u00d3";
        v418[2] = v335;
        v650 = InternalUtil.invokeMethodHandle();
        v650 = InternalUtil.spreadOf();
        v424 = NewGlobalRef(v650);
        v650 = sub_46EF4360ED20(a1, 21369, v424);
        // goto LABEL_55;
        // goto LABEL_304;
        v336 = NativeSupport.raw(a1);
        // goto LABEL_389;
        NativeSupport.exceptionOccurred();
        // label LABEL_321:
        // goto LABEL_497;
        // label LABEL_568:
        v87 = NativeSupport.raw(a1);
        // goto LABEL_73;
        // goto LABEL_567;
        v116 = v114.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (((int)(NativeSupport.raw(21367, v650))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_308;
            }
            if (lookup == 0) {
                // goto LABEL_308;
            }
            v386 = Object.lookup();
            // goto LABEL_308;
            v348 = env;
            if (Class.class == 0) {
                // goto LABEL_421;
            }
            v388 = NativeSupport.raw(a1, 3, Class.class, 0);
            v348 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_421;
            }
            NativeSupport.raw(a1, v388, 0, MethodHandles.Lookup.class);
            v348 = env;
            if (String.class == 0) {
                // goto LABEL_421;
            }
            NativeSupport.raw(a1, v388, 1, String.class);
            v348 = env;
            if (MethodType.class == 0) {
                // goto LABEL_421;
            }
            NativeSupport.raw(a1, v388, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_308;
            }
            v394 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            // goto LABEL_308;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_308;
            }
            v360 = env;
            v630 = NativeSupport.raw(a1, "c");
            v386.findStatic();
            // goto LABEL_308;
            v348 = env;
            if (Class.class == 0) {
                // goto LABEL_421;
            }
            v399 = NativeSupport.raw(a1, 3, Class.class, 0, v630, v394);
            v348 = env;
            if (Object.class == 0) {
                // goto LABEL_421;
            }
            NativeSupport.raw(a1, v399, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_308;
            }
            v367 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_423;
            }
            v404 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v399[1] = v404;
            v399[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_308;
            }
            v408 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            v348 = env;
            if (Object.class == 0) {
                // goto LABEL_421;
            }
            v410 = NativeSupport.raw(a1, 3, Object.class, 0, v399);
            v410[0] = v386;
            v410[1] = "\u00c6";
            v410[2] = v408;
            if (InternalUtil.class == 0) {
                // goto LABEL_308;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_308;
            }
            v650 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_308;
            }
            v650 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            v416 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 21367, v416);
            // goto LABEL_103;
            // label LABEL_422:
            v339 = NativeSupport.raw(a1);
            // goto LABEL_309;
        }
        // label LABEL_103:
        v104 = env;
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        v118 = NativeSupport.raw(a1, 3, Object.class, 0, v105);
        v118[0] = v116;
        if (Long.class == 0) {
            // goto LABEL_313;
        }
        if (Long.class == 0) {
            // goto LABEL_313;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_313;
        }
        v124 = Long.valueOf();
        v118[1] = v124;
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        v125 = Long.valueOf();
        v118[2] = v125;
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_313;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_313;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_313;
        }
        v129 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (((int)(NativeSupport.raw(21368, v650))) != 0) {
            // goto LABEL_115;
        }
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        if (lookup == 0) {
            // goto LABEL_308;
        }
        v428 = Object.lookup();
        // goto LABEL_308;
        v348 = env;
        if (Class.class == 0) {
            // goto LABEL_421;
        }
        v430 = NativeSupport.raw(a1, 3, Class.class, 0);
        v348 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, v430, 0, MethodHandles.Lookup.class);
        v348 = env;
        if (String.class == 0) {
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, v430, 1, String.class);
        v348 = env;
        if (MethodType.class == 0) {
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, v430, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_308;
        }
        v438 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (rF.class == 0) {
            // goto LABEL_308;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_308;
        }
        v360 = env;
        if (self.findStatic == 0) {
            // goto LABEL_422;
        }
        NativeSupport.raw(a1, "c");
        v651 = v428.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (Boolean.class == 0) {
            // goto LABEL_308;
        }
        v367 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_423:
            v339 = NativeSupport.raw(a1);
            // label LABEL_309:
            v341 = env;
            if (RuntimeException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_285;
            }
            if ((NativeSupport.raw(a1, v339, RuntimeException.class)) != 0) {
                // goto LABEL_54;
            }
            if ((v339 instanceof RuntimeException) == 0) {
                // label LABEL_285:
                Throw(v339);
                return;
            }
            // label LABEL_312:
            // label LABEL_76:
            if (((int)(NativeSupport.raw(21373, v650))) == 0) {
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
                v299[1] = "\u00d3";
                v299[2] = v297;
                v650 = InternalUtil.invokeMethodHandle();
                v650 = InternalUtil.spreadOf();
                v305 = NewGlobalRef(v650);
                v650 = sub_46EF4360ED20(a1, 21373, v305);
            }
            v90 = new Object[3];
            v90[0] = v339;
            v95 = Long.valueOf();
            v90[1] = v95;
            v96 = Long.valueOf();
            v90[2] = v96;
            v100 = InternalUtil.invokeSpread();
            if (v100 != 0) {
                v101 = env;
                // label LABEL_498:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_346:
            return;
        }
        v654 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v348 = env;
        // label LABEL_421:
        v339 = NativeSupport.raw(a1);
        // goto LABEL_309;
        NativeSupport.raw(a1, v447, 0, v448);
        if (Long.class == 0) {
            // goto LABEL_308;
        }
        v367 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_423;
        }
        v453 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v447[1] = v453;
        v447[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_308;
        }
        v456 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        v348 = env;
        if (Object.class == 0) {
            // goto LABEL_421;
        }
        v458 = NativeSupport.raw(a1, 3, Object.class, 0, v447, v438);
        v458[0] = v428;
        v458[1] = "\u00c6";
        v458[2] = v456;
        if (InternalUtil.class == 0) {
            // goto LABEL_308;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_308;
        }
        v650 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_308;
        }
        v650 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        v464 = NewGlobalRef(v650);
        v650 = sub_46EF4360ED20(a1, 21368, v464);
        // label LABEL_115:
        v104 = env;
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        v131 = NativeSupport.raw(a1, 3, Object.class, 0, v118);
        v131[0] = v100;
        if (Long.class == 0) {
            // goto LABEL_313;
        }
        if (Long.class == 0) {
            // goto LABEL_313;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_313;
        }
        v137 = Long.valueOf();
        v131[1] = v137;
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        v138 = Long.valueOf();
        v131[2] = v138;
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_313;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_313;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_313;
        }
        v142 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_308:
            v339 = NativeSupport.exceptionOccurred();
            // goto LABEL_309;
        }
        if (Boolean.class == 0) {
            // goto LABEL_313;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_313;
        }
        v647 = (int)(v142.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (((int)v647) == 0) {
            if (((int)(NativeSupport.raw(21370, v650))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_491;
                }
                if (lookup == 0) {
                    // goto LABEL_491;
                }
                v651 = Object.lookup();
                // goto LABEL_491;
                v467 = env;
                if (Class.class == 0) {
                    // goto LABEL_492;
                }
                v468 = NativeSupport.raw(a1, 3, Class.class, 0);
                v467 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_492;
                }
                NativeSupport.raw(a1, v468, 0, MethodHandles.Lookup.class);
                v467 = env;
                if (String.class == 0) {
                    // goto LABEL_492;
                }
                NativeSupport.raw(a1, v468, 1, String.class);
                v467 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_492;
                }
                NativeSupport.raw(a1, v468, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_491;
                }
                v474 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_491;
                }
                v476 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_499;
                }
                v632 = NativeSupport.raw(a1, "c");
                v651 = v651.findStatic();
                // goto LABEL_491;
                v467 = env;
                if (Class.class == 0) {
                    // goto LABEL_492;
                }
                v480 = NativeSupport.raw(a1, 2, Class.class, 0, v632, v474);
                if (Long.class == 0) {
                    // goto LABEL_491;
                }
                v484 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_500;
                }
                v486 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v480[0] = v486;
                v480[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_491;
                }
                v489 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v467 = env;
                if (Object.class == 0) {
                    // goto LABEL_492;
                }
                v491 = NativeSupport.raw(a1, 3, Object.class, 0, v480);
                v491[0] = v651;
                v491[1] = "\u00d3";
                v491[2] = v489;
                if (InternalUtil.class == 0) {
                    // goto LABEL_491;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_491;
                }
                v650 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_491;
                }
                v650 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v497 = NewGlobalRef(v650);
                v650 = sub_46EF4360ED20(a1, 21370, v497);
            }
            v308 = env;
            if (Object.class == 0) {
                // goto LABEL_567;
            }
            v499 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_71;
            }
            if (Long.class == 0) {
                // goto LABEL_71;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_71;
            }
            v505 = Long.valueOf();
            v499[0] = v505;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v506 = Long.valueOf();
            v499[1] = v506;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_71;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_71;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_71;
            }
            v510 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (((int)(NativeSupport.raw(21371, v650))) != 0) {
                // goto LABEL_502;
            }
            if (Object.class == 0) {
                // goto LABEL_491;
            }
            if (lookup == 0) {
                // goto LABEL_491;
            }
            v512 = Object.lookup();
            // goto LABEL_491;
            v467 = env;
            if (Class.class == 0) {
                // goto LABEL_492;
            }
            v514 = NativeSupport.raw(a1, 3, Class.class, 0);
            v467 = env;
            // label LABEL_492:
            v543 = NativeSupport.raw(a1);
            // goto LABEL_493;
            NativeSupport.raw(a1, v514, 2, v517);
            if (methodType == 0) {
                // goto LABEL_491;
            }
            v520 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            // goto LABEL_491;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_491;
            }
            v476 = env;
            v635 = NativeSupport.raw(a1, "c");
            v651 = v512.findStatic();
            // goto LABEL_491;
            v467 = env;
            if (Class.class == 0) {
                // goto LABEL_492;
            }
            v526 = NativeSupport.raw(a1, 3, Class.class, 0, v635, v520);
            v467 = env;
            if (Object.class == 0) {
                // goto LABEL_492;
            }
            NativeSupport.raw(a1, v526, 0, Object.class);
            v484 = env;
            v532 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v526[1] = v532;
            v526[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_491;
            }
            v535 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v467 = env;
            v537 = NativeSupport.raw(a1, 3, Object.class, 0, v526);
            v537[0] = v512;
            v537[1] = "\u00c6";
            v537[2] = v535;
            if (InternalUtil.class == 0) {
                // goto LABEL_491;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_491;
            }
            v650 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_491;
            }
            v650 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v545 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 21371, v545);
            // label LABEL_502:
            v308 = env;
            if (Object.class == 0) {
                // goto LABEL_567;
            }
            v547 = NativeSupport.raw(a1, 3, Object.class, 0, v499);
            v547[0] = v510;
            if (Long.class == 0) {
                // goto LABEL_71;
            }
            if (Long.class == 0) {
                // goto LABEL_71;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_71;
            }
            v553 = Long.valueOf();
            v547[1] = v553;
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            v554 = Long.valueOf();
            v547[2] = v554;
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_71;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_71;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_71;
            }
            v558 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (((int)(NativeSupport.raw(21372, v650))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_71;
                }
                if (lookup == 0) {
                    // goto LABEL_71;
                }
                v656 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_71;
                }
                if (Void.class == 0) {
                    // goto LABEL_71;
                }
                v384 = env;
                if (Void.TYPE == 0) {
                    // label LABEL_570:
                    // goto LABEL_571;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v308 = env;
                if (Class.class == 0) {
                    // goto LABEL_567;
                }
                NativeSupport.raw(a1, 0, Class.class, 0);
                if (MethodType.class == 0) {
                    // goto LABEL_71;
                }
                if (MethodType.methodType == 0) {
                    // goto LABEL_71;
                }
                v657 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_71;
                }
                if (rF.class == 0) {
                    // goto LABEL_71;
                }
                if (MethodHandleNatives.class == 0) {
                    // goto LABEL_71;
                }
                v85 = env;
                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                    // goto LABEL_72;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v308 = env;
                if (Class.class == 0) {
                    // goto LABEL_567;
                }
                v573 = NativeSupport.raw(a1, 1, Class.class, 0);
                v308 = env;
                if (tb.class == 0) {
                    // goto LABEL_567;
                }
                NativeSupport.raw(a1, v573, 0, tb.class);
                if (MethodType.class == 0) {
                    // goto LABEL_71;
                }
                v637 = (int)(((int)(v573 >>> 32)) >>> 32);
                v576 = MethodType.methodType();
                v318 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_568;
                }
                v645 = NativeSupport.raw(a1, "lambda$detach$0");
                v637 = 5;
                v655 = MethodHandleNatives.linkMethodHandleConstant();
                v384 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_571:
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_73;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v308 = env;
                if (Class.class == 0) {
                    // goto LABEL_567;
                }
                v581 = NativeSupport.raw(a1, 0, Class.class, 0, v637, rF.class, v645, v576);
                if (MethodType.class == 0) {
                    // goto LABEL_71;
                }
                v583 = MethodType.methodType();
                // goto LABEL_71;
                v308 = env;
                if (Class.class == 0) {
                    // goto LABEL_567;
                }
                v585 = NativeSupport.raw(a1, 6, Class.class, 0, v581);
                v308 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_567;
                }
                NativeSupport.raw(a1, v585, 0, MethodHandles.Lookup.class);
                v308 = env;
                if (String.class == 0) {
                    // goto LABEL_567;
                }
                NativeSupport.raw(a1, v585, 1, String.class);
                v308 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_567;
                }
                NativeSupport.raw(a1, v585, 2, MethodType.class);
                v585[3] = MethodType.class;
                v308 = env;
                if (MethodHandle.class == 0) {
                    // goto LABEL_567;
                }
                NativeSupport.raw(a1, v585, 4, MethodHandle.class);
                v308 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_567;
                }
                NativeSupport.raw(a1, v585, 5, MethodType.class);
                v593 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_71;
                }
                // goto LABEL_71;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_71;
                }
                v318 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_568;
                }
                v638 = NativeSupport.raw(a1, "metafactory");
                v652 = v656.findStatic();
                // goto LABEL_71;
                v308 = env;
                if (Class.class == 0) {
                    // goto LABEL_567;
                }
                v599 = NativeSupport.raw(a1, 2, Class.class, 0, v638, v593);
                v599[0] = rF.class;
                v308 = env;
                if (tb.class == 0) {
                    // goto LABEL_567;
                }
                NativeSupport.raw(a1, v599, 1, tb.class);
                if (MethodType.class == 0) {
                    // goto LABEL_71;
                }
                v602 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_71;
                }
                v308 = env;
                if (Object.class == 0) {
                    // label LABEL_567:
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_73;
                }
                v606 = NativeSupport.raw(a1, 6, Object.class, 0, v599);
                v606[0] = v656;
                v606[1] = "run";
                v606[2] = v602;
                v606[3] = v657;
                v606[4] = v655;
                v606[5] = v583;
                if (InternalUtil.class == 0) {
                    // goto LABEL_71;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_71;
                }
                v650 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_71;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_71;
                }
                v650 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_71;
                }
                v612 = NewGlobalRef(v650);
                v650 = sub_46EF4360ED20(a1, 21372, v612);
            }
            v308 = env;
            if (Object.class == 0) {
                // goto LABEL_567;
            }
            v614 = NativeSupport.raw(a1, 2, Object.class, 0, v547);
            v614[0] = self;
            v614[1] = arg0;
            if (InternalUtil.class == 0) {
                // goto LABEL_71;
            }
            v616 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (jp.class == 0) {
                // goto LABEL_71;
            }
            if (self.execute == 0) {
                // goto LABEL_71;
            }
            if (v558 != 0) {
                v558.execute(v616);
                return;
                // goto LABEL_71;
            }
            v384 = env;
            // goto LABEL_349;
            // goto LABEL_570;
            // goto LABEL_492;
            // label LABEL_500:
            v543 = NativeSupport.raw(a1);
            // goto LABEL_493;
            // label LABEL_491:
            v543 = NativeSupport.exceptionOccurred();
            // label LABEL_493:
            v68 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_496;
            }
            if ((NativeSupport.raw(a1, v543, RuntimeException.class)) == 0) {
                // goto LABEL_497;
            }
            // goto LABEL_312;
            // label LABEL_499:
            v543 = NativeSupport.raw(a1);
            // goto LABEL_493;
        }
        if (((int)(NativeSupport.raw(21374, v650))) == 0) {
            v654 = Object.lookup();
            v150 = env;
            NativeSupport.raw(a1, Boolean.class);
            v152 = new Class[1];
            v152[0] = Object.class;
            v657 = MethodType.methodType();
            v161 = new Class[2];
            v161[0] = tb.class;
            v161[1] = IU.class;
            v620 = (int)(((int)(v161 >>> 32)) >>> 32);
            v166 = MethodType.methodType();
            v620 = 6;
            v656 = MethodHandleNatives.linkMethodHandleConstant();
            v169 = new Class[1];
            v169[0] = IU.class;
            v655 = MethodType.methodType();
            return;
            v172 = new Class[6];
            v172[0] = MethodHandles.Lookup.class;
            v172[1] = String.class;
            v172[2] = MethodType.class;
            v172[3] = MethodType.class;
            v172[4] = MethodHandle.class;
            v172[5] = MethodType.class;
            v180 = MethodType.methodType();
            return;
            v651 = v654.findStatic();
            return;
            v186 = new Class[1];
            v186[0] = tb.class;
            v189 = MethodType.methodType();
            v193 = new Object[6];
            v193[0] = v654;
            v193[1] = "test";
            v193[2] = v189;
            v193[3] = v657;
            v193[4] = v656;
            v193[5] = v655;
            v650 = InternalUtil.invokeMethodHandle();
            v650 = InternalUtil.spreadOf();
            v199 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 21374, v199);
        }
        v201 = new Object[1];
        v201[0] = arg0;
        v205 = InternalUtil.invokeSpread();
        if (self.e == 0) {
            // goto LABEL_346;
        }
        v647 = self.e.removeIf(v205);
        if (((int)(NativeSupport.raw(21375, v650))) == 0) {
            v654 = Object.lookup();
            v213 = env;
            NativeSupport.raw(a1, Boolean.class);
            v215 = new Class[1];
            v215[0] = Object.class;
            v657 = MethodType.methodType();
            v227 = new Class[2];
            v227[0] = tb.class;
            v227[1] = IV.class;
            v623 = (int)(((int)(v227 >>> 32)) >>> 32);
            v232 = MethodType.methodType();
            v623 = 6;
            v233 = MethodHandleNatives.linkMethodHandleConstant();
            v235 = new Class[1];
            v235[0] = IV.class;
            v237 = MethodType.methodType();
            return;
            v239 = new Class[6];
            v239[0] = MethodHandles.Lookup.class;
            v239[1] = String.class;
            v239[2] = MethodType.class;
            v239[3] = MethodType.class;
            v239[4] = MethodHandle.class;
            v239[5] = MethodType.class;
            v247 = MethodType.methodType();
            return;
            v651 = v654.findStatic();
            return;
            v253 = new Class[1];
            v253[0] = tb.class;
            v256 = MethodType.methodType();
            v259 = new Object[6];
            v259[0] = v654;
            v259[1] = "test";
            v259[2] = v256;
            v259[3] = v657;
            v259[4] = v233;
            v259[5] = v237;
            v650 = InternalUtil.invokeMethodHandle();
            v650 = InternalUtil.spreadOf();
            v265 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 21375, v265);
        }
        v267 = new Object[1];
        v267[0] = arg0;
        v271 = InternalUtil.invokeSpread();
        if (self.B != 0) {
            v647 = self.B.removeIf(v271);
            return;
        }
        // goto LABEL_346;
    }

    // native EA: 0x46ef3fd35510  ((La/YD;)V)
    // lift confidence: low
    public void Z(YD arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticObjectMethodA x2, CallVoidMethodA x1, ExceptionCheck x164, ExceptionClear x17, ExceptionOccurred x27, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x41, IsInstanceOf x13, NewGlobalRef x15, NewObjectArray x62, NewStringUTF x31, SetObjectArrayElement x187, Throw x6, ThrowNew x7
        return;
    }

    // native EA: 0x46ef3fd3eb30  ((La/Yt;)V)
    // lift confidence: low
    public void Y(Yt arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v26;
            long v32;
            long v33;
            long v35;
            long v37;
            long v39;
            long v45;
            long v46;
            long v50;
            long v52;
            long v58;
            long v59;
            long v63;
            long v69;
            long v71;
            long v78;
            long v83;
            long v92;
            long v94;
            long v100;
            long v102;
            long v107;
            long v108;
            long v111;
            long v113;
            long v115;
            long v122;
            long v130;
            long v139;
            long v141;
            long v145;
            long v147;
            long v152;
            long v153;
            long v157;
            long v160;
            long v162;
            long v169;
            long v174;
            long v183;
            long v185;
            long v189;
            long v191;
            long v196;
            long v197;
            long v201;
            long v203;
            long v205;
            long v212;
            long v220;
            long v229;
            long v231;
            long v235;
            long v237;
            long v242;
            long v243;
            long v247;
            long v250;
            long v252;
            long v259;
            long v268;
            long v273;
            long v275;
            long v279;
            long v281;
            long v286;
            long v287;
            long v291;
            long v295;
            long v297;
            long v304;
            long v312;
            long v318;
            long v321;
            long v323;
            long v329;
            long v331;
            long v332;
            long v333;
            long v335;
            long v336;
            long v338;
            long v340;
            long v341;
            long v347;
            long v348;
            long v352;
            long v354;
            long v355;
            long v357;
            long v358;
            long v365;
            long v369;
            long v372;
            long v376;
            long v379;
            long v382;
            long v384;
            long v390;
            long v392;
            long v395;
            long v399;
            long v401;
            long v406;
            long v407;
            long v412;
            long v414;
            long v417;
            long v418;
            long v421;
            long v422;
            long v428;
            long v429;
            long v433;
            long v435;
            long v436;
            long v438;
            long v445;
            long v447;
            long v453;
            long v454;
            long v459;
            long v461;
            long v464;
            long v465;
            long v468;
            long v473;
            long v474;
            long v478;
            long v480;
            long v482;
            long v489;
            long v494;
            long v503;
            long v505;
            long v511;
            long v513;
            long v515;
            long v521;
            long v526;
            long v531;
            long v535;
            long v537;
            long v543;
            long v545;
            long v547;
            long v550;
            long v556;
            long v560;
            long v566;
            long v569;
            long v571;
            long v574;
            long v577;
            long v585;
            long v590;
            long v593;
            long v595;
            long v601;
            long v603;
            long v604;
            long v612;
            long v613;
            long v615;
            long v618;
            long v627;
            long v628;
            long v629;
            long v630;
            long v631;
            long v633;
            long v634;
            long v635;

        v9 = rF.a ^ 0x36BE548E2A3B;
        if (((int)(NativeSupport.raw(21377, v627))) == 0) {
            v295 = Object.lookup();
            return;
            v297 = new Class[3];
            v297[0] = MethodHandles.Lookup.class;
            v297[1] = String.class;
            v297[2] = MethodType.class;
            v304 = MethodType.methodType();
            v295.findStatic();
            v312 = new Class[2];
            v318 = GetStaticObjectField(Long.class);
            v312[0] = v318;
            v312[1] = Long.TYPE;
            v321 = MethodType.methodType();
            v323 = new Object[3];
            v323[0] = v295;
            v323[1] = "\u00d3";
            v323[2] = v321;
            v627 = InternalUtil.invokeMethodHandle();
            v627 = InternalUtil.spreadOf();
            v329 = NewGlobalRef(v627);
            v627 = sub_46EF4360ED20(a1, 21377, v329);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v628 = (int)(v21.booleanValue());
        if (((int)(NativeSupport.raw(21379, v627))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            if (lookup == 0) {
                // goto LABEL_294;
            }
            v331 = Object.lookup();
            // goto LABEL_294;
            v357 = env;
            if (Class.class == 0) {
                // goto LABEL_541;
            }
            v358 = NativeSupport.raw(a1, 3, Class.class, 0);
            v357 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_541;
            }
            NativeSupport.raw(a1, v358, 0, MethodHandles.Lookup.class);
            v357 = env;
            if (String.class == 0) {
                // goto LABEL_541;
            }
            NativeSupport.raw(a1, v358, 1, String.class);
            v357 = env;
            if (MethodType.class == 0) {
                // goto LABEL_541;
            }
            NativeSupport.raw(a1, v358, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_294;
            }
            v365 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (rF.class == 0) {
                // goto LABEL_294;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_294;
            }
            v369 = env;
            if (self.findStatic == 0) {
                // goto LABEL_542;
            }
            v612 = NativeSupport.raw(a1, "c");
            v633 = v331.findStatic();
            // goto LABEL_294;
            v357 = env;
            if (Class.class == 0) {
                // goto LABEL_541;
            }
            v372 = NativeSupport.raw(a1, 2, Class.class, 0, v612, v365, MethodHandles.Lookup.class, v627);
            if (Long.class == 0) {
                // goto LABEL_294;
            }
            v376 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_543;
            }
            v379 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v372[0] = v379;
            v372[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_294;
            }
            v382 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            v357 = env;
            if (Object.class == 0) {
                // goto LABEL_541;
            }
            v384 = NativeSupport.raw(a1, 3, Object.class, 0, v372);
            v384[0] = v331;
            v384[1] = "\u00d3";
            v384[2] = v382;
            if (InternalUtil.class == 0) {
                // goto LABEL_294;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_294;
            }
            v627 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_294;
            }
            v627 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            v390 = NewGlobalRef(v627);
            v627 = sub_46EF4360ED20(a1, 21379, v390);
        }
        v25 = env;
        if (Object.class == 0) {
            // label LABEL_299:
            v336 = NativeSupport.raw(a1);
            // goto LABEL_300;
        }
        v26 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_298;
        }
        v32 = Long.valueOf();
        v26[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v33 = Long.valueOf();
        v26[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        // label LABEL_298:
        v336 = NativeSupport.exceptionOccurred();
        // label LABEL_300:
        v338 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_420;
        }
        if ((NativeSupport.raw(a1, v336, RuntimeException.class)) == 0) {
            // goto LABEL_551;
        }
        // label LABEL_302:
        if (((int)(NativeSupport.raw(21384, v627))) != 0) {
            // goto LABEL_303;
        }
        // label LABEL_319:
        v355 = NativeSupport.exceptionOccurred();
        // label LABEL_364:
        v338 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_420;
        }
        if ((NativeSupport.raw(a1, v355, RuntimeException.class)) == 0) {
            // goto LABEL_551;
        }
        // goto LABEL_367;
        v340 = env;
        if (Class.class == 0) {
            // goto LABEL_363;
        }
        v392 = NativeSupport.raw(a1, 3, Class.class, 0);
        v340 = env;
        // label LABEL_363:
        v355 = NativeSupport.raw(a1);
        // goto LABEL_364;
        NativeSupport.raw(a1, v392, 2, v395);
        if (methodType == 0) {
            // goto LABEL_319;
        }
        v399 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        // goto LABEL_319;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_319;
        }
        v401 = env;
        if (self.findStatic == 0) {
            v355 = NativeSupport.raw(a1);
            // goto LABEL_364;
        }
        v613 = NativeSupport.raw(a1, "c");
        v354.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        if (RuntimeException.class == 0) {
            // goto LABEL_482;
        }
        v406 = env;
        v407 = NativeSupport.raw(a1, 3, Class.class, 0, v613, v399, MethodHandles.Lookup.class);
        v406 = env;
        NativeSupport.raw(a1, v407, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_362;
        }
        v412 = env;
        if (Long.TYPE == 0) {
            v418 = NativeSupport.raw(a1);
            // goto LABEL_498;
        }
        v414 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v407[1] = v414;
        v407[2] = Long.TYPE;
        // label LABEL_362:
        // label LABEL_498:
        if ((v418 instanceof RuntimeException) == 0) {
            // goto LABEL_511;
        }
        // label LABEL_367:
        if (((int)(NativeSupport.raw(21387, v627))) != 0) {
            // goto LABEL_368;
        }
        if (Object.class == 0) {
            // goto LABEL_384;
        }
        if (lookup == 0) {
            // goto LABEL_384;
        }
        v435 = Object.lookup();
        // goto LABEL_384;
        v421 = env;
        if (Class.class == 0) {
            // goto LABEL_404;
        }
        v438 = NativeSupport.raw(a1, 3, Class.class, 0);
        v421 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_404;
        }
        NativeSupport.raw(a1, v438, 0, MethodHandles.Lookup.class);
        v421 = env;
        if (String.class == 0) {
            // goto LABEL_404;
        }
        NativeSupport.raw(a1, v438, 1, String.class);
        v421 = env;
        if (MethodType.class == 0) {
            // goto LABEL_404;
        }
        NativeSupport.raw(a1, v438, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_384;
        }
        v445 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        // goto LABEL_384;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_384;
        }
        v447 = env;
        if (self.findStatic == 0) {
            v436 = NativeSupport.raw(a1);
            // goto LABEL_405;
        }
        v615 = NativeSupport.raw(a1, "c");
        v435.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        v453 = env;
        v454 = NativeSupport.raw(a1, 3, Class.class, 0, v615, v445, MethodHandles.Lookup.class);
        v453 = env;
        NativeSupport.raw(a1, v454, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_403:
            v465 = NativeSupport.exceptionOccurred();
            // goto LABEL_509;
        }
        v459 = env;
        if (Long.TYPE == 0) {
            v465 = NativeSupport.raw(a1);
            // goto LABEL_509;
        }
        v461 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v454[1] = v461;
        v454[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_403;
        }
        v464 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_403;
        }
        v453 = env;
        v560 = NativeSupport.raw(a1, 3, Object.class, 0, v454);
        v560[0] = v435;
        v560[1] = "\u00d3";
        v560[2] = v464;
        v627 = InternalUtil.invokeMethodHandle();
        v627 = InternalUtil.spreadOf();
        v566 = NewGlobalRef(v627);
        v627 = sub_46EF4360ED20(a1, 21387, v566);
        // label LABEL_368:
        v421 = env;
        v422 = NativeSupport.raw(a1, 3, Object.class, 0);
        v422[0] = v418;
        if (Long.class == 0) {
            // goto LABEL_384;
        }
        if (Long.class == 0) {
            // goto LABEL_384;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_384;
        }
        v428 = Long.valueOf();
        v422[1] = v428;
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        v429 = Long.valueOf();
        v422[2] = v429;
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_384;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_384;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_384;
        }
        v433 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (v433 != 0) {
            Throw();
            // label LABEL_384:
            v436 = NativeSupport.exceptionOccurred();
            // goto LABEL_405;
        }
        v547 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_384;
        v436 = NativeSupport.raw(a1);
        // label LABEL_405:
        v338 = env;
        if ((NativeSupport.raw(a1, v436, RuntimeException.class)) != 0) {
            // label LABEL_407:
            // label LABEL_408:
            if (((int)(NativeSupport.raw(21529, v627))) == 0) {
                v480 = Object.lookup();
                return;
                v482 = new Class[3];
                v482[0] = MethodHandles.Lookup.class;
                v482[1] = String.class;
                v482[2] = MethodType.class;
                v489 = MethodType.methodType();
                return;
                v480.findStatic();
                return;
                v494 = new Class[3];
                v494[0] = Object.class;
                v494[1] = Long.TYPE;
                v494[2] = Long.TYPE;
                v503 = MethodType.methodType();
                v505 = new Object[3];
                v505[0] = v480;
                v505[1] = "\u00d3";
                v505[2] = v503;
                v627 = InternalUtil.invokeMethodHandle();
                v627 = InternalUtil.spreadOf();
                v511 = NewGlobalRef(v627);
                v627 = sub_46EF4360ED20(a1, 21529, v511);
            }
            v468 = new Object[3];
            v468[0] = v436;
            v473 = Long.valueOf();
            v468[1] = v473;
            v474 = Long.valueOf();
            v468[2] = v474;
            v478 = InternalUtil.invokeSpread();
            if (v478 != 0) {
                Throw();
                return;
            }
            // label LABEL_485:
            return;
        }
        // label LABEL_551:
        Throw(v436);
        return;
        // label LABEL_420:
        NativeSupport.raw(a1);
        // goto LABEL_551;
        // label LABEL_404:
        v436 = NativeSupport.raw(a1);
        // goto LABEL_405;
        // goto LABEL_403;
        v465 = NativeSupport.raw(a1);
        // label LABEL_509:
        if ((v465 instanceof RuntimeException) != 0) {
            // goto LABEL_408;
        }
        // label LABEL_511:
        Throw(v465);
        return;
        // label LABEL_482:
        v333 = NativeSupport.exceptionOccurred();
        // goto LABEL_551;
        v406 = env;
        v550 = NativeSupport.raw(a1, 3, Object.class, 0, v407);
        v550[0] = v354;
        v550[1] = "\u00d3";
        v550[2] = v417;
        v627 = InternalUtil.invokeMethodHandle();
        v627 = InternalUtil.spreadOf();
        v556 = NewGlobalRef(v627);
        v627 = sub_46EF4360ED20(a1, 21384, v556);
        // label LABEL_303:
        v340 = env;
        v341 = NativeSupport.raw(a1, 3, Object.class, 0);
        v341[0] = v465;
        v347 = Long.valueOf();
        v341[1] = v347;
        v348 = Long.valueOf();
        v341[2] = v348;
        v352 = InternalUtil.invokeSpread();
        if (v352 != 0) {
            Throw();
        } else {
            v545 = env;
            if (NullPointerException.class == 0) {
                v355 = NativeSupport.raw(a1);
                // goto LABEL_364;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_319;
        // goto LABEL_363;
        // goto LABEL_362;
        v418 = NativeSupport.raw(a1);
        // goto LABEL_498;
        v37 = v35.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (((int)(NativeSupport.raw(21381, v627))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            if (lookup == 0) {
                // goto LABEL_294;
            }
            v513 = Object.lookup();
            // goto LABEL_294;
            v357 = env;
            if (Class.class == 0) {
                // goto LABEL_541;
            }
            v515 = NativeSupport.raw(a1, 3, Class.class, 0);
            v357 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_541;
            }
            NativeSupport.raw(a1, v515, 0, MethodHandles.Lookup.class);
            v357 = env;
            if (String.class == 0) {
                // goto LABEL_541;
            }
            NativeSupport.raw(a1, v515, 1, String.class);
            v357 = env;
            if (MethodType.class == 0) {
                // goto LABEL_541;
            }
            NativeSupport.raw(a1, v515, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_294;
            }
            v521 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            // goto LABEL_294;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_294;
            }
            v369 = env;
            if (self.findStatic == 0) {
                // goto LABEL_542;
            }
            v618 = NativeSupport.raw(a1, "c");
            v513.findStatic();
            // goto LABEL_294;
            v357 = env;
            if (Class.class == 0) {
                // goto LABEL_541;
            }
            v526 = NativeSupport.raw(a1, 3, Class.class, 0, v618, v521, MethodHandles.Lookup.class);
            v357 = env;
            if (Object.class == 0) {
                // goto LABEL_541;
            }
            NativeSupport.raw(a1, v526, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_294;
            }
            v376 = env;
            v531 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v526[1] = v531;
            v526[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_294;
            }
            v535 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            v357 = env;
            if (Object.class == 0) {
                // goto LABEL_541;
            }
            v537 = NativeSupport.raw(a1, 3, Object.class, 0, v526);
            v537[0] = v513;
            v537[1] = "\u00c6";
            v537[2] = v535;
            if (InternalUtil.class == 0) {
                // goto LABEL_294;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_294;
            }
            v627 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_294;
            }
            v627 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            v543 = NewGlobalRef(v627);
            v627 = sub_46EF4360ED20(a1, 21381, v543);
            // goto LABEL_30;
            // label LABEL_543:
            v332 = NativeSupport.raw(a1);
            // goto LABEL_295;
        }
        // label LABEL_30:
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_299;
        }
        v39 = NativeSupport.raw(a1, 3, Object.class, 0, v26);
        v39[0] = v37;
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_298;
        }
        v45 = Long.valueOf();
        v39[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v46 = Long.valueOf();
        v39[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_298;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_298;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_298;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (((int)(NativeSupport.raw(21383, v627))) != 0) {
            // goto LABEL_42;
        }
        if (Object.class == 0) {
            // goto LABEL_294;
        }
        if (lookup == 0) {
            // goto LABEL_294;
        }
        v569 = Object.lookup();
        // goto LABEL_294;
        v357 = env;
        if (Class.class == 0) {
            // goto LABEL_541;
        }
        v571 = NativeSupport.raw(a1, 3, Class.class, 0);
        v357 = env;
        // label LABEL_541:
        v332 = NativeSupport.raw(a1);
        // goto LABEL_295;
        NativeSupport.raw(a1, v571, 2, v574);
        if (methodType == 0) {
            // goto LABEL_294;
        }
        v577 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        // goto LABEL_294;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_294;
        }
        v369 = env;
        if (self.findStatic == 0) {
            // label LABEL_542:
            v332 = NativeSupport.raw(a1);
            // goto LABEL_295;
        }
        NativeSupport.raw(a1, "c");
        v569.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (Boolean.class == 0) {
            // goto LABEL_294;
        }
        v376 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_543;
        }
        v635 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v357 = env;
        if (Class.class == 0) {
            // goto LABEL_541;
        }
        v585 = NativeSupport.raw(a1, 3, Class.class, 0);
        v357 = env;
        if (Object.class == 0) {
            // goto LABEL_541;
        }
        NativeSupport.raw(a1, v585, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_294;
        }
        v376 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_543;
        }
        v590 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v585[1] = v590;
        v585[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_294;
        }
        v593 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v357 = env;
        if (Object.class == 0) {
            // goto LABEL_541;
        }
        v595 = NativeSupport.raw(a1, 3, Object.class, 0, v585, v577);
        v595[0] = v569;
        v595[1] = "\u00c6";
        v595[2] = v593;
        if (InternalUtil.class == 0) {
            // goto LABEL_294;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_294;
        }
        v627 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_294;
        }
        v627 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v601 = NewGlobalRef(v627);
        v627 = sub_46EF4360ED20(a1, 21383, v601);
        // label LABEL_42:
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_299;
        }
        v52 = NativeSupport.raw(a1, 3, Object.class, 0, v39);
        v52[0] = v50;
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_298;
        }
        v58 = Long.valueOf();
        v52[1] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v59 = Long.valueOf();
        v52[2] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_298;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_298;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_298;
        }
        v63 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_294:
            v332 = NativeSupport.exceptionOccurred();
            // label LABEL_295:
            v335 = env;
            if (RuntimeException.class == 0) {
                // label LABEL_550:
                NativeSupport.raw(a1);
                // goto LABEL_551;
            }
            if ((NativeSupport.raw(a1, v332, RuntimeException.class)) == 0) {
                // goto LABEL_551;
            }
            // goto LABEL_302;
        }
        if (Boolean.class == 0) {
            // goto LABEL_298;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_298;
        }
        v628 = (int)(v63.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v629 = v628;
        if (v628 == 0) {
            // goto LABEL_61;
        }
        if (((int)v628) == 0) {
            return;
        }
        if (rF.class == 0) {
            // goto LABEL_546;
        }
        if (self.x == 0) {
            // goto LABEL_546;
        }
        if (self == 0) {
            v603 = env;
            if (NullPointerException.class == 0) {
                v604 = NativeSupport.raw(a1);
                // label LABEL_547:
                v335 = env;
                if ((NativeSupport.raw(a1, v604, RuntimeException.class)) == 0) {
                    // goto LABEL_551;
                }
                // goto LABEL_407;
                // goto LABEL_550;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_546:
            v604 = NativeSupport.exceptionOccurred();
            // goto LABEL_547;
        }
        v628 = (int)(self.x());
        if (NativeSupport.hasException()) {
            // goto LABEL_546;
        }
        // label LABEL_61:
        if (((int)v628) != 0) {
            if (((int)(NativeSupport.raw(21531, v627))) == 0) {
                v69 = Object.lookup();
                return;
                v71 = new Class[3];
                v71[0] = MethodHandles.Lookup.class;
                v71[1] = String.class;
                v71[2] = MethodType.class;
                v78 = MethodType.methodType();
                return;
                v633 = v69.findStatic();
                return;
                v83 = new Class[3];
                v83[0] = Object.class;
                v83[1] = Long.TYPE;
                v83[2] = Long.TYPE;
                v92 = MethodType.methodType();
                v94 = new Object[3];
                v94[0] = v69;
                v94[1] = "\u00c6";
                v94[2] = v92;
                v627 = InternalUtil.invokeMethodHandle();
                v627 = InternalUtil.spreadOf();
                v100 = NewGlobalRef(v627);
                v627 = sub_46EF4360ED20(a1, 21531, v100);
            }
            v102 = new Object[3];
            v102[0] = arg0;
            v107 = Long.valueOf();
            v102[1] = v107;
            v108 = Long.valueOf();
            v102[2] = v108;
            v111 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(21532, v627))) == 0) {
                v113 = Object.lookup();
                return;
                v115 = new Class[3];
                v115[0] = MethodHandles.Lookup.class;
                v115[1] = String.class;
                v115[2] = MethodType.class;
                v122 = MethodType.methodType();
                return;
                v635 = v113.findStatic();
                v130 = new Class[3];
                v130[0] = Object.class;
                v130[1] = Long.TYPE;
                v130[2] = Long.TYPE;
                v139 = MethodType.methodType();
                v141 = new Object[3];
                v141[0] = v113;
                v141[1] = "\u00c6";
                v141[2] = v139;
                v627 = InternalUtil.invokeMethodHandle();
                v627 = InternalUtil.spreadOf();
                v145 = NewGlobalRef(v627);
                v627 = sub_46EF4360ED20(a1, 21532, v145);
            }
            v147 = new Object[3];
            v147[0] = v111;
            v152 = Long.valueOf();
            v147[1] = v152;
            v153 = Long.valueOf();
            v147[2] = v153;
            v157 = InternalUtil.invokeSpread();
            v629 = v157.intValue();
            v629 = ((int)v629) >> 4;
            if (((int)(NativeSupport.raw(21533, v627))) == 0) {
                v160 = Object.lookup();
                return;
                v162 = new Class[3];
                v162[0] = MethodHandles.Lookup.class;
                v162[1] = String.class;
                v162[2] = MethodType.class;
                v169 = MethodType.methodType();
                return;
                v633 = v160.findStatic();
                return;
                v174 = new Class[3];
                v174[0] = Object.class;
                v174[1] = Long.TYPE;
                v174[2] = Long.TYPE;
                v183 = MethodType.methodType();
                v185 = new Object[3];
                v185[0] = v160;
                v185[1] = "\u00c6";
                v185[2] = v183;
                v627 = InternalUtil.invokeMethodHandle();
                v627 = InternalUtil.spreadOf();
                v189 = NewGlobalRef(v627);
                v627 = sub_46EF4360ED20(a1, 21533, v189);
            }
            v191 = new Object[3];
            v191[0] = arg0;
            v196 = Long.valueOf();
            v191[1] = v196;
            v197 = Long.valueOf();
            v191[2] = v197;
            v201 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(21534, v627))) == 0) {
                v203 = Object.lookup();
                return;
                v205 = new Class[3];
                v205[0] = MethodHandles.Lookup.class;
                v205[1] = String.class;
                v205[2] = MethodType.class;
                v212 = MethodType.methodType();
                return;
                v633 = v203.findStatic();
                v220 = new Class[3];
                v220[0] = Object.class;
                v220[1] = Long.TYPE;
                v220[2] = Long.TYPE;
                v229 = MethodType.methodType();
                v231 = new Object[3];
                v231[0] = v203;
                v231[1] = "\u00c6";
                v231[2] = v229;
                v627 = InternalUtil.invokeMethodHandle();
                v627 = InternalUtil.spreadOf();
                v235 = NewGlobalRef(v627);
                v627 = sub_46EF4360ED20(a1, 21534, v235);
            }
            v237 = new Object[3];
            v237[0] = v201;
            v242 = Long.valueOf();
            v237[1] = v242;
            v243 = Long.valueOf();
            v237[2] = v243;
            v247 = InternalUtil.invokeSpread();
            v630 = v247.intValue();
            v630 = ((int)v630) >> 4;
            if (((int)(NativeSupport.raw(21535, v627))) == 0) {
                v250 = Object.lookup();
                return;
                v252 = new Class[3];
                v252[0] = MethodHandles.Lookup.class;
                v252[1] = String.class;
                v252[2] = MethodType.class;
                v259 = MethodType.methodType();
                return;
                v634 = v250.findStatic();
                v268 = new Class[2];
                v268[0] = Long.TYPE;
                v268[1] = Long.TYPE;
                v273 = MethodType.methodType();
                v275 = new Object[3];
                v275[0] = v250;
                v275[1] = "\u00d3";
                v275[2] = v273;
                v627 = InternalUtil.invokeMethodHandle();
                v627 = InternalUtil.spreadOf();
                v279 = NewGlobalRef(v627);
                v627 = sub_46EF4360ED20(a1, 21535, v279);
            }
            v281 = new Object[2];
            v286 = Long.valueOf();
            v281[0] = v286;
            v287 = Long.valueOf();
            v281[1] = v287;
            v291 = InternalUtil.invokeSpread();
            v631 = v291.longValue();
            if (self.E != 0) {
                self.E.z(v629);
                return;
            }
            // goto LABEL_485;
        }
    }

    // native EA: 0x46ef3fd45bb0  ((La/Y5;)V)
    // lift confidence: low
    public void t(Y5 arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v24;
            int v26;
            long v34;
            long v40;
            long v43;
            long v48;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v73;
            long v75;
            long v77;
            long v83;
            long v84;
            long v88;
            long v95;
            long v100;
            long v101;
            long v105;
            long v111;
            long v113;
            long v119;
            long v124;
            long v127;
            long v135;
            long v137;
            long v143;
            long v145;
            long v147;
            long v154;
            long v163;
            long v168;
            long v170;
            long v176;
            long v183;
            long v184;
            long v185;
            long v188;
            long v189;
            long v190;

        if (rF.class == 0) {
            // goto LABEL_4;
        }
        if (rF.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = rF.a ^ 0x677BF8841DFE;
        if (((int)(NativeSupport.raw(21397, v183))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v184 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v40 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v43 = env;
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v40[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v40[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v48 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v184.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v55 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v64 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Object[3];
            v66[0] = v184;
            v66[1] = "\u00d3";
            v66[2] = v64;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v183 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v183 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v72 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 21397, v72);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v24 = v22.booleanValue();
        v188 = v24;
        LOBYTE(MethodType.methodType) = v24;
        while (1) {
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (rF.class == 0) {
                // goto LABEL_4;
            }
            if (self.X == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Queue.class == 0) {
                // goto LABEL_4;
            }
            if (self.poll == 0) {
                // goto LABEL_4;
            }
            if (self.X == 0) {
                // goto LABEL_108;
            }
            v34 = self.X.poll();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Runnable.class == 0) {
                // goto LABEL_4;
            }
            if ((v34 instanceof Runnable) == 0) {
                // goto LABEL_109;
            }
            if (v34 == 0) {
                break;
            }
            v188 = v24;
            // goto LABEL_4;
            v73 = NativeSupport.exceptionOccurred();
            v75 = env;
            if (RuntimeException.class != 0) {
                if ((NativeSupport.raw(a1, v73, RuntimeException.class)) != 0) {
                    if (((int)(NativeSupport.raw(21398, v183))) != 0) {
                        // label LABEL_69:
                        v77 = new Object[3];
                        v77[0] = v73;
                        v83 = Long.valueOf();
                        v77[1] = v83;
                        v84 = Long.valueOf();
                        v77[2] = v84;
                        v88 = InternalUtil.invokeSpread();
                        if (v88 != 0) {
                            Throw(v88);
                            // goto LABEL_4;
                        }
                        // label LABEL_108:
                        // label LABEL_109:
                    } else {
                        v111 = Object.lookup();
                        v113 = new Class[3];
                        v113[0] = MethodHandles.Lookup.class;
                        v113[1] = String.class;
                        v113[2] = MethodType.class;
                        v119 = MethodType.methodType();
                        v111.findStatic();
                        v124 = new Class[3];
                        v127 = env;
                        NativeSupport.raw(a1, v124, 0, Object.class);
                        v124[1] = Long.TYPE;
                        v124[2] = Long.TYPE;
                        v135 = MethodType.methodType();
                        v137 = new Object[3];
                        v137[0] = v111;
                        v137[1] = "\u00d3";
                        v137[2] = v135;
                        v183 = InternalUtil.invokeMethodHandle();
                        v183 = InternalUtil.spreadOf();
                        v143 = NewGlobalRef(v183);
                        v183 = sub_46EF4360ED20(a1, 21398, v143);
                        // goto LABEL_69;
                    }
                    // goto LABEL_4;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v73);
            // goto LABEL_4;
            v188 = 0;
            v26 = 0 + 1;
            if (0 >= 0xFF) {
            }
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_108;
        }
        MethodType.methodType.E();
        if (((int)(NativeSupport.raw(21399, v183))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v145 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v147 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v147[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v147[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v147[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v154 = MethodType.methodType();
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
            v185 = v145.findStatic();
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
            v163 = new Class[2];
            v163[0] = Long.TYPE;
            v163[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v168 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v170 = new Object[3];
            v170[0] = v145;
            v170[1] = "\u00d3";
            v170[2] = v168;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v183 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v183 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v176 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 21399, v176);
        }
        v95 = new Object[2];
        v100 = Long.valueOf();
        v95[0] = v100;
        v101 = Long.valueOf();
        v95[1] = v101;
        v105 = InternalUtil.invokeSpread();
        v189 = v105.longValue();
        v190 = 4;
        if (MethodType.methodType.E == 0) {
            // goto LABEL_108;
        }
        MethodType.methodType.E.l(v189);
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3fd47ca0  ((La/Yr;)V)
    // lift confidence: high
    public void a(Yr arg0) {
        if (self != 0) {
            self.k();
        }
    }

    // native EA: 0x46ef3fd47d70  ((La/Ya;)V)
    // lift confidence: high
    public void G(Ya arg0) {
        if (self != 0) {
            self.k();
        }
    }

    // native EA: 0x46ef3fd47e40  (()V)
    // lift confidence: low
    private void E() {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x182, ExceptionClear x16, ExceptionOccurred x21, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x45, IsInstanceOf x13, NewGlobalRef x17, NewObjectArray x67, NewStringUTF x34, PopLocalFrame x1, SetObjectArrayElement x205, Throw x6, ThrowNew x7
        return;
    }

    // native EA: 0x46ef3fd52530  ((J)V)
    // lift confidence: low
    private void p(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v42;
            long v43;
            long v47;
            long v50;
            long v55;
            long v56;
            long v60;
            long v63;
            long v68;
            long v70;
            long v71;
            long v75;
            long v79;
            long v81;
            long v82;
            long v89;
            long v91;
            long v97;
            long v99;
            long v105;
            long v111;
            long v114;
            long v116;
            long v122;
            long v124;
            long v125;
            long v131;
            long v132;
            long v138;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v156;
            long v161;
            long v167;
            long v170;
            long v172;
            long v178;
            long v180;
            long v182;
            long v188;
            long v193;
            long v196;
            long v204;
            long v206;
            long v210;
            long v212;
            long v214;
            long v220;
            long v228;
            long v234;
            long v238;
            long v240;
            long v244;
            long v246;
            long v248;
            long v254;
            long v262;
            long v268;
            long v271;
            long v273;
            long v277;
            long v279;
            long v281;
            long v287;
            long v295;
            long v305;
            long v307;
            long v311;
            long v312;
            long v314;
            long v315;
            long v317;
            long v319;
            long v321;
            long v328;
            long v333;
            long v342;
            long v344;
            long v350;
            long v354;
            int v368;
            long v381;
            long v383;
            long v384;
            long v391;
            long v393;
            long v397;
            long v402;
            long v404;
            long v410;
            long v413;
            long v415;
            long v421;
            long v423;
            long v424;
            long v430;
            long v431;
            long v437;
            long v438;
            long v442;
            long v444;
            long v446;
            long v453;
            long v458;
            long v465;
            long v468;
            long v470;
            long v476;
            long v482;
            long v483;
            long v484;
            long v486;
            long v492;
            long v493;
            long v497;
            long v500;
            long v503;
            long v505;
            long v506;
            long v509;
            long v513;
            long v515;
            long v521;
            long v522;
            long v523;
            long v527;
            long v529;
            long v532;
            long v534;
            long v540;
            byte v541;
            long v542;
            long v544;
            long v545;
            long v548;
            long v550;
            long v556;
            long v557;
            long v561;
            long v564;
            long v566;
            long v573;
            long v578;
            long v587;
            long v589;
            long v596;
            long v601;
            long v602;
            long v606;
            long v608;
            long v612;
            long v614;
            long v615;
            long v622;
            long v624;
            long v630;
            long v631;
            long v636;
            long v638;
            long v641;
            long v643;
            long v649;
            long v650;
            long v653;
            long v655;
            long v662;
            long v667;
            long v676;
            long v678;
            long v684;
            long v686;
            long v691;
            long v692;
            long v696;
            long v697;
            long v699;
            long v705;
            long v706;
            long v710;
            long v712;
            long v722;
            long v724;
            long v725;
            long v728;
            long v736;
            long v737;
            long v738;
            long v739;
            long v740;
            long v741;
            long v744;
            long v746;
            long v748;
            long v749;
            long v755;

        if (rF.class == 0) {
            // goto LABEL_4;
        }
        if (rF.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = rF.a ^ 0x442050E1E695;
        if (((int)(NativeSupport.raw(21418, v736))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v147 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v149 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v149[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v149[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v149[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v744 = v147.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v161 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v167 = GetStaticObjectField(Long.class);
            v161[0] = v167;
            v161[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v170 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v172 = new Object[3];
            v172[0] = v147;
            v172[1] = "S";
            v172[2] = v170;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v736 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v736 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v178 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 21418, v178);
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
        if (((int)(NativeSupport.raw(21419, v736))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v180 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v182 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v182[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v182[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v182[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v188 = MethodType.methodType();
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
            v180.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v193 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v196 = env;
            NativeSupport.raw(a1, v193, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v193[1] = Long.TYPE;
            v193[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v204 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v206 = new Object[3];
            v206[0] = v180;
            v206[1] = "\u00c6";
            v206[2] = v204;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v736 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v736 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v210 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 21419, v210);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v23 = new Object[3];
        v23[0] = v21;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v28 = Long.valueOf();
        v23[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = Long.valueOf();
        v23[2] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(21420, v736))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v212 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v214 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v214[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v214[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v214[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v220 = MethodType.methodType();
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
            v212.findStatic();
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
            v228 = new Class[3];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v234 = GetStaticObjectField(Long.class);
            v228[0] = v234;
            v228[1] = Long.TYPE;
            v228[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v238 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v240 = new Object[3];
            v240[0] = v212;
            v240[1] = "\u00d3";
            v240[2] = v238;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v736 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v736 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v244 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 21420, v244);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v35 = new Object[3];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v40 = Long.valueOf();
        v35[0] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v42 = Long.valueOf();
        v35[1] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v43 = Long.valueOf();
        v35[2] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v47 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v737 = v47.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v749 = v737;
        if (((int)(NativeSupport.raw(21421, v736))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v246 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v248 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v248[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v248[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v248[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v254 = MethodType.methodType();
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
            v246.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v262 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v268 = GetStaticObjectField(Long.class);
            v262[0] = v268;
            v262[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v271 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v273 = new Object[3];
            v273[0] = v246;
            v273[1] = "\u00d3";
            v273[2] = v271;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v736 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v736 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v277 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 21421, v277);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v50 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v55 = Long.valueOf();
        v50[0] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v56 = Long.valueOf();
        v50[1] = v56;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v60 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v737 = (int)(v60.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(21422, v736))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v279 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v281 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v281[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v281[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v281[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v287 = MethodType.methodType();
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
            v746 = v279.findStatic();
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
            v295 = new Class[3];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v295[0] = Long.TYPE;
            v295[1] = Long.TYPE;
            v295[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v305 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v307 = new Object[3];
            v307[0] = v279;
            v307[1] = "\u00d3";
            v307[2] = v305;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v736 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v736 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v311 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 21422, v311);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v63 = new Object[3];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v68 = Long.valueOf();
        v63[0] = v68;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v70 = Long.valueOf();
        v63[1] = v70;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v71 = Long.valueOf();
        v63[2] = v71;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v75 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v738 = v75.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v748 = v738;
        v738 = v737;
        v746 = v737;
        if ((v737 != 0) && (v33 == 0)) {
            // goto LABEL_4;
        }
        v738 = v749;
        v739 = v748;
        if (((int)(NativeSupport.raw(21424, v736))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_117;
            }
            if (lookup == 0) {
                // goto LABEL_117;
            }
            v79 = Object.lookup();
            // goto LABEL_117;
            v81 = env;
            v82 = NativeSupport.raw(a1, 3, Class.class, 0);
            v81 = env;
            NativeSupport.raw(a1, v82, 0, MethodHandles.Lookup.class);
            v81 = env;
            NativeSupport.raw(a1, v82, 1, String.class);
            v81 = env;
            NativeSupport.raw(a1, v82, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_117;
            }
            v89 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            // goto LABEL_117;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_117;
            }
            v91 = env;
            if (self.findStatic == 0) {
                v145 = NativeSupport.raw(a1);
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, "c");
            v755 = v79.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (Boolean.class == 0) {
                // goto LABEL_117;
            }
            v97 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_253;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v81 = env;
            if (Class.class == 0) {
                // goto LABEL_254;
            }
            v99 = NativeSupport.raw(a1, 5, Class.class, 0);
            v81 = env;
            if (Object.class == 0) {
                // goto LABEL_254;
            }
            NativeSupport.raw(a1, v99, 0, Object.class);
            if (Integer.class == 0) {
                // goto LABEL_117;
            }
            v97 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_253;
            }
            v105 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v99[1] = v105;
            v99[2] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            v97 = env;
            if (Long.TYPE == 0) {
                // label LABEL_253:
                v145 = NativeSupport.raw(a1);
                // goto LABEL_255;
            }
            v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v99[3] = v111;
            v99[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_117;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v81 = env;
            v116 = NativeSupport.raw(a1, 3, Object.class, 0, v99, v89);
            v116[0] = v79;
            v116[1] = "\u00c6";
            v116[2] = v114;
            if (InternalUtil.class == 0) {
                // goto LABEL_117;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_117;
            }
            v736 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_117;
            }
            v736 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v122 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 21424, v122);
            // goto LABEL_99;
            // label LABEL_254:
            v145 = NativeSupport.raw(a1);
            // goto LABEL_255;
        }
        // label LABEL_99:
        v124 = env;
        if (Object.class == 0) {
            v315 = NativeSupport.raw(a1);
            // goto LABEL_260;
        }
        v125 = NativeSupport.raw(a1, 5, Object.class, 0);
        v125[0] = v33;
        if (Integer.class == 0) {
            // goto LABEL_259;
        }
        if (Integer.class == 0) {
            // goto LABEL_259;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_259;
        }
        v131 = Integer.valueOf();
        v125[1] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        v132 = Integer.valueOf();
        v125[2] = v132;
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (Long.class == 0) {
            // goto LABEL_259;
        }
        if (Long.class == 0) {
            // goto LABEL_259;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_259;
        }
        v138 = Long.valueOf();
        v125[3] = v138;
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        v139 = Long.valueOf();
        v125[4] = v139;
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        // label LABEL_259:
        v315 = NativeSupport.exceptionOccurred();
        // label LABEL_260:
        v317 = env;
        if (RuntimeException.class == 0) {
            // label LABEL_560:
            NativeSupport.raw(a1);
            // goto LABEL_561;
        }
        if ((NativeSupport.raw(a1, v315, RuntimeException.class)) == 0) {
            // label LABEL_561:
            Throw(v315);
            // goto LABEL_4;
        }
        // goto LABEL_262;
        v143 = v141.method();
        v737 = (int)(v143.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (((int)v737) == 0) {
            // goto LABEL_4;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v354 = new ArrayList();
        if (v354 == 0) {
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
        if (rF.class == 0) {
            // goto LABEL_4;
        }
        if (self.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.size == 0) {
            // goto LABEL_4;
        }
        if (self.e == 0) {
            // goto LABEL_562;
        }
        v739 = self.e.size();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v354 == 0) {
            // goto LABEL_562;
        }
        super.<init>(v739);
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (self.e == 0) {
            // label LABEL_562:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_563;
        }
        v737 = self.e.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v737 == 0) {
                // goto LABEL_562;
            }
            v737 = (int)(v737.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v737) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v737 == 0) {
                // goto LABEL_646;
            }
            v737 = v737.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IU.class == 0) {
                // goto LABEL_4;
            }
            if ((v737 instanceof IU) == 0) {
                // goto LABEL_647;
            }
            v737 = v746;
            if (((int)v746) == 0) {
                // goto LABEL_4;
            }
            if (IU.class == 0) {
                // goto LABEL_437;
            }
            if (self.C == 0) {
                // goto LABEL_437;
            }
            if (v737 == 0) {
                // goto LABEL_435;
            }
            v737 = v737.C();
            if (NativeSupport.hasException()) {
                // goto LABEL_437;
            }
            if (tb.class == 0) {
                // goto LABEL_437;
            }
            if (self.d == 0) {
                // goto LABEL_437;
            }
            if (v737 == 0) {
                // label LABEL_435:
                v482 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_437:
                    v483 = NativeSupport.exceptionOccurred();
                } else {
                    v483 = NativeSupport.raw(a1);
                }
                v500 = env;
                if (RuntimeException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_600;
                }
                if ((NativeSupport.raw(a1, v483, RuntimeException.class)) == 0) {
                    v541 = v483 instanceof RuntimeException;
                    // goto LABEL_567;
                }
                if (((int)(NativeSupport.raw(21426, v736))) != 0) {
                    // goto LABEL_499;
                }
                // label LABEL_559:
                v545 = NativeSupport.exceptionOccurred();
                // goto LABEL_565;
                v505 = env;
                if (Class.class == 0) {
                    // goto LABEL_512;
                }
                v506 = NativeSupport.raw(a1, 3, Class.class, 0);
                v505 = env;
                // label LABEL_512:
                v545 = NativeSupport.raw(a1);
                // goto LABEL_565;
                NativeSupport.raw(a1, v506, 2, v509);
                if (methodType == 0) {
                    // goto LABEL_559;
                }
                v513 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                // goto LABEL_559;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_559;
                }
                v515 = env;
                if (self.findStatic == 0) {
                    v545 = NativeSupport.raw(a1);
                    // goto LABEL_565;
                }
                v725 = NativeSupport.raw(a1, "c");
                v503.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_559;
                }
                if (RuntimeException.class == 0) {
                    // goto LABEL_599;
                }
                v521 = env;
                NativeSupport.raw(a1, v522, 0, v523);
                if (Long.class == 0) {
                    // goto LABEL_486;
                }
                v527 = env;
                if (Long.TYPE != 0) {
                    v529 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v522[1] = v529;
                    v522[2] = Long.TYPE;
                    v532 = Object.methodType();
                    v521 = env;
                    v534 = NativeSupport.raw(a1, 3, Object.class, 0, v522);
                    v534[0] = v503;
                    v534[1] = "\u00d3";
                    v534[2] = v532;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_486;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_486;
                    }
                    v736 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_486;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_486;
                    }
                    v736 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_486;
                    }
                    v548 = NewGlobalRef(v736);
                    v736 = sub_46EF4360ED20(a1, 21426, v548);
                    // label LABEL_499:
                    v505 = env;
                    v550 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v550[0] = v483;
                    v556 = Long.valueOf();
                    v550[1] = v556;
                    v557 = Long.valueOf();
                    v550[2] = v557;
                    v561 = InternalUtil.invokeSpread();
                    if (v561 != 0) {
                        Throw();
                        // goto LABEL_559;
                    }
                    v608 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_559;
                    v545 = NativeSupport.raw(a1);
                    // label LABEL_565:
                    v314 = env;
                    if (RuntimeException.class == 0) {
                        // goto LABEL_671;
                    }
                    v541 = NativeSupport.raw(a1, v545, RuntimeException.class);
                    // label LABEL_567:
                    if (v541 == 0) {
                        // goto LABEL_561;
                    }
                    // label LABEL_569:
                    if (((int)(NativeSupport.raw(21427, v736))) != 0) {
                        // goto LABEL_650;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_665;
                    }
                    if (lookup == 0) {
                        // goto LABEL_665;
                    }
                    v612 = Object.lookup();
                    // goto LABEL_665;
                    v614 = env;
                    if (Class.class == 0) {
                        // goto LABEL_667;
                    }
                    v615 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v614 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_667;
                    }
                    NativeSupport.raw(a1, v615, 0, MethodHandles.Lookup.class);
                    v614 = env;
                    if (String.class == 0) {
                        // goto LABEL_667;
                    }
                    NativeSupport.raw(a1, v615, 1, String.class);
                    v614 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_667;
                    }
                    NativeSupport.raw(a1, v615, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_665;
                    }
                    v622 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_665;
                    }
                    // goto LABEL_665;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_665;
                    }
                    v624 = env;
                    if (self.findStatic == 0) {
                        v650 = NativeSupport.raw(a1);
                        // goto LABEL_668;
                    }
                    v728 = NativeSupport.raw(a1, "c");
                    v612.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_665;
                    }
                    v630 = env;
                    if (Class.class == 0) {
                        // goto LABEL_598;
                    }
                    v631 = NativeSupport.raw(a1, 3, Class.class, 0, v728, v622, MethodHandles.Lookup.class);
                    v630 = env;
                    if (Object.class == 0) {
                        // goto LABEL_598;
                    }
                    NativeSupport.raw(a1, v631, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_597;
                    }
                    v636 = env;
                    if (Long.TYPE != 0) {
                        v638 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v631[1] = v638;
                        v631[2] = Long.TYPE;
                        if ((MethodType.class == 0) || (, v641 = MethodType.methodType(), NativeSupport.hasException())) {
                            // label LABEL_597:
                        } else {
                            v630 = env;
                            v643 = NativeSupport.raw(a1, 3, Object.class, 0, v631);
                            v643[0] = v612;
                            v643[1] = "\u00d3";
                            v643[2] = v641;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_597;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_597;
                            }
                            v736 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_597;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_597;
                            }
                            v736 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_597;
                            }
                            v697 = NewGlobalRef(v736);
                            v736 = sub_46EF4360ED20(a1, 21427, v697);
                            // label LABEL_650:
                            v614 = env;
                            v699 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v699[0] = v545;
                            v705 = Long.valueOf();
                            v699[1] = v705;
                            v706 = Long.valueOf();
                            v699[2] = v706;
                            v710 = InternalUtil.invokeSpread();
                            if (v710 != 0) {
                                Throw();
                                // goto LABEL_665;
                            }
                            // label LABEL_663:
                            v712 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_665;
                            v650 = NativeSupport.raw(a1);
                            // label LABEL_668:
                            v314 = env;
                            if ((NativeSupport.raw(a1, v650, RuntimeException.class)) != 0) {
                                // label LABEL_605:
                                if (((int)(NativeSupport.raw(21428, v736))) == 0) {
                                    v653 = Object.lookup();
                                    v655 = new Class[3];
                                    v655[0] = MethodHandles.Lookup.class;
                                    v655[1] = String.class;
                                    v655[2] = MethodType.class;
                                    v662 = MethodType.methodType();
                                    v653.findStatic();
                                    v667 = new Class[3];
                                    v667[0] = Object.class;
                                    v667[1] = Long.TYPE;
                                    v667[2] = Long.TYPE;
                                    v676 = MethodType.methodType();
                                    v678 = new Object[3];
                                    v678[0] = v653;
                                    v678[1] = "\u00d3";
                                    v678[2] = v676;
                                    v736 = InternalUtil.invokeMethodHandle();
                                    v736 = InternalUtil.spreadOf();
                                    v684 = NewGlobalRef(v736);
                                    v736 = sub_46EF4360ED20(a1, 21428, v684);
                                    // goto LABEL_634;
                                    // goto LABEL_4;
                                }
                                // label LABEL_634:
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v686 = new Object[3];
                                v686[0] = v650;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v691 = Long.valueOf();
                                v686[1] = v691;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v692 = Long.valueOf();
                                v686[2] = v692;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_4;
                                }
                                v696 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (v696 != 0) {
                                    // label LABEL_556:
                                    Throw();
                                    // goto LABEL_4;
                                }
                                // label LABEL_646:
                                // label LABEL_647:
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_4;
                                }
                                // label LABEL_563:
                                // goto LABEL_4;
                            }
                            // goto LABEL_561;
                            // label LABEL_671:
                            NativeSupport.raw(a1);
                            // goto LABEL_561;
                            // label LABEL_665:
                            v650 = NativeSupport.exceptionOccurred();
                            // goto LABEL_668;
                            // label LABEL_667:
                            v650 = NativeSupport.raw(a1);
                            // goto LABEL_668;
                            // label LABEL_598:
                            v649 = NativeSupport.raw(a1);
                        }
                    } else {
                        v649 = NativeSupport.raw(a1);
                    }
                    if ((v649 instanceof RuntimeException) != 0) {
                        // goto LABEL_605;
                    }
                    // label LABEL_645:
                    Throw(v649);
                    // goto LABEL_4;
                    // label LABEL_599:
                    v312 = NativeSupport.exceptionOccurred();
                    // label LABEL_600:
                    // goto LABEL_561;
                    // goto LABEL_559;
                    // goto LABEL_512;
                    // goto LABEL_495;
                    // label LABEL_486:
                    v540 = NativeSupport.exceptionOccurred();
                } else {
                    v540 = NativeSupport.raw(a1);
                }
                if ((v540 instanceof RuntimeException) != 0) {
                    // goto LABEL_569;
                }
                // goto LABEL_645;
            }
            v737 = (int)(v540.d());
            if (NativeSupport.hasException()) {
                // goto LABEL_437;
            }
            v738 = v746;
            if (((int)v737) != 0) {
                if (List.class == 0) {
                    // goto LABEL_665;
                }
                if (self.add == 0) {
                    // goto LABEL_665;
                }
                if (v354 == 0) {
                    // goto LABEL_663;
                }
                v737 = v354.add(v737);
                if (NativeSupport.hasException()) {
                    // goto LABEL_665;
                }
            }
            v737 = v746;
            if (0 >= 0xFF) {
            } else {
                ++v368;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (List.class == 0) {
            // goto LABEL_492;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_492;
        }
        if (v354 == 0) {
            // label LABEL_490:
            v544 = env;
            if (NullPointerException.class == 0) {
                v542 = NativeSupport.raw(a1);
                // label LABEL_514:
                v317 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_560;
                }
                if ((NativeSupport.raw(a1, v542, RuntimeException.class)) == 0) {
                    // goto LABEL_561;
                }
                // goto LABEL_516;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_492:
            v542 = NativeSupport.exceptionOccurred();
            // goto LABEL_514;
        }
        v737 = (int)(v354.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (((int)v737) != 0) {
            // goto LABEL_4;
        }
        v740 = v749;
        v741 = v748;
        if (((int)(NativeSupport.raw(21429, v736))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_427;
            }
            if (lookup == 0) {
                // goto LABEL_427;
            }
            v381 = Object.lookup();
            // goto LABEL_427;
            v383 = env;
            if (Class.class == 0) {
                // goto LABEL_430;
            }
            v384 = NativeSupport.raw(a1, 3, Class.class, 0);
            v383 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, v384, 0, MethodHandles.Lookup.class);
            v383 = env;
            if (String.class == 0) {
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, v384, 1, String.class);
            v383 = env;
            if (MethodType.class == 0) {
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, v384, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_427;
            }
            v391 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            // goto LABEL_427;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_427;
            }
            v393 = env;
            if (self.findStatic == 0) {
                // goto LABEL_428;
            }
            v722 = NativeSupport.raw(a1, "c");
            v381.findStatic();
            // goto LABEL_427;
            v383 = env;
            if (Class.class == 0) {
                // goto LABEL_430;
            }
            v397 = NativeSupport.raw(a1, 5, Class.class, 0, v722, v391, MethodHandles.Lookup.class);
            v383 = env;
            if (Object.class == 0) {
                // goto LABEL_430;
            }
            NativeSupport.raw(a1, v397, 0, Object.class);
            if (Integer.class == 0) {
                // goto LABEL_427;
            }
            v402 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_429;
            }
            v404 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v397[1] = v404;
            v397[2] = Integer.TYPE;
            if (Long.class == 0) {
                // label LABEL_427:
                v476 = NativeSupport.exceptionOccurred();
                // goto LABEL_431;
            }
            v402 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_429;
            }
            v410 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v397[3] = v410;
            v397[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_427;
            }
            v413 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            v383 = env;
            if (Object.class == 0) {
                // label LABEL_430:
                v476 = NativeSupport.raw(a1);
                // label LABEL_431:
                v314 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_671;
                }
                if ((NativeSupport.raw(a1, v476, RuntimeException.class)) == 0) {
                    // goto LABEL_561;
                }
                // label LABEL_516:
                if (((int)(NativeSupport.raw(21431, v736))) != 0) {
                    // goto LABEL_546;
                }
                v564 = Object.lookup();
                v566 = new Class[3];
                v566[0] = MethodHandles.Lookup.class;
                v566[1] = String.class;
                v566[2] = MethodType.class;
                v573 = MethodType.methodType();
                v564.findStatic();
                v578 = new Class[3];
                v578[0] = Object.class;
                v578[1] = Long.TYPE;
                v578[2] = Long.TYPE;
                v587 = MethodType.methodType();
                v589 = new Object[3];
                v589[0] = v564;
                v589[1] = "\u00d3";
                v589[2] = v587;
                v736 = InternalUtil.invokeMethodHandle();
                v736 = InternalUtil.spreadOf();
                v350 = NewGlobalRef(v736);
                // goto LABEL_545;
                // goto LABEL_4;
            }
            v415 = NativeSupport.raw(a1, 3, Object.class, 0, v397);
            v415[0] = v381;
            v415[1] = "\u00c6";
            v415[2] = v413;
            if (InternalUtil.class == 0) {
                // goto LABEL_427;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_427;
            }
            v736 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_427;
            }
            v736 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            v421 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 21429, v421);
        }
        v423 = env;
        if (Object.class == 0) {
            // goto LABEL_489;
        }
        v424 = NativeSupport.raw(a1, 5, Object.class, 0);
        v424[0] = v9;
        if (Integer.class == 0) {
            // goto LABEL_492;
        }
        if (Integer.class == 0) {
            // goto LABEL_492;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_492;
        }
        v430 = Integer.valueOf();
        v424[1] = v430;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v431 = Integer.valueOf();
        v424[2] = v431;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_492;
        }
        v437 = Long.valueOf();
        v424[3] = v437;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v438 = Long.valueOf();
        v424[4] = v438;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_492;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_492;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_492;
        }
        v442 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (((int)(NativeSupport.raw(21430, v736))) != 0) {
            // label LABEL_439:
            v423 = env;
            v486 = NativeSupport.raw(a1, 4, Object.class, 0, v424);
            v486[0] = 0x4F33C5102AB6F628;
            v486[1] = v442;
            if (Long.class == 0) {
                // goto LABEL_492;
            }
            if (Long.class == 0) {
                // goto LABEL_492;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_492;
            }
            v492 = Long.valueOf();
            v486[2] = v492;
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            v493 = Long.valueOf();
            v486[3] = v493;
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_492;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_492;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_492;
            }
            v497 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            if (rF.class == 0) {
                // goto LABEL_492;
            }
            if (self.J == 0) {
                // goto LABEL_492;
            }
            if (v476 != 0) {
                v476.J(v497);
                // goto LABEL_4;
                // goto LABEL_492;
            }
            // goto LABEL_490;
            // label LABEL_489:
            v542 = NativeSupport.raw(a1);
            // goto LABEL_514;
        }
        if (Object.class == 0) {
            // goto LABEL_492;
        }
        if (lookup == 0) {
            // goto LABEL_427;
        }
        v444 = Object.lookup();
        // goto LABEL_427;
        v383 = env;
        if (Class.class == 0) {
            // goto LABEL_430;
        }
        v446 = NativeSupport.raw(a1, 3, Class.class, 0);
        v383 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_430;
        }
        NativeSupport.raw(a1, v446, 0, MethodHandles.Lookup.class);
        v383 = env;
        if (String.class == 0) {
            // goto LABEL_430;
        }
        NativeSupport.raw(a1, v446, 1, String.class);
        v383 = env;
        if (MethodType.class == 0) {
            // goto LABEL_430;
        }
        NativeSupport.raw(a1, v446, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_427;
        }
        v453 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        // goto LABEL_427;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_427;
        }
        v393 = env;
        v724 = NativeSupport.raw(a1, "c");
        v444.findStatic();
        // goto LABEL_427;
        v383 = env;
        v458 = NativeSupport.raw(a1, 4, Class.class, 0, v724, v453, MethodHandles.Lookup.class);
        v383 = env;
        NativeSupport.raw(a1, v458, 0, Object.class);
        v458[1] = Object.class;
        v402 = env;
        v465 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v458[2] = v465;
        v458[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_427;
        }
        v468 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v383 = env;
        v470 = NativeSupport.raw(a1, 3, Object.class, 0, v458);
        v470[0] = v444;
        v470[1] = "\u00d3";
        v470[2] = v468;
        if (InternalUtil.class == 0) {
            // goto LABEL_427;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_427;
        }
        v736 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_427;
        }
        v736 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v484 = NewGlobalRef(v736);
        v736 = sub_46EF4360ED20(a1, 21430, v484);
        // goto LABEL_439;
        // goto LABEL_430;
        // label LABEL_429:
        v476 = NativeSupport.raw(a1);
        // goto LABEL_431;
        // goto LABEL_427;
        // goto LABEL_430;
        // label LABEL_428:
        v476 = NativeSupport.raw(a1);
        // goto LABEL_431;
        // goto LABEL_259;
        // label LABEL_117:
        v145 = NativeSupport.exceptionOccurred();
        // label LABEL_255:
        v314 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_671;
        }
        if ((NativeSupport.raw(a1, v145, RuntimeException.class)) == 0) {
            // goto LABEL_561;
        }
        // label LABEL_262:
        if (((int)(NativeSupport.raw(21425, v736))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v319 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v321 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v321[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v321[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v321[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v328 = MethodType.methodType();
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
            v319.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v333 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v333[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v333[1] = Long.TYPE;
            v333[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v342 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v344 = new Object[3];
            v344[0] = v319;
            v344[1] = "\u00d3";
            v344[2] = v342;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v736 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v736 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v350 = NewGlobalRef(v736);
            // label LABEL_545:
            v736 = sub_46EF4360ED20(a1, 21425, v350);
        }
        // label LABEL_546:
        v596 = new Object[3];
        v596[0] = v145;
        v601 = Long.valueOf();
        v596[1] = v601;
        v602 = Long.valueOf();
        v596[2] = v602;
        v606 = InternalUtil.invokeSpread();
        if (v606 != 0) {
            // goto LABEL_556;
        }
        // goto LABEL_562;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3fd5a950  (()Z)
    // lift confidence: low
    private boolean x() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            int v22;
            int v23;
            long v30;
            byte v34;
            long v39;
            long v41;
            long v48;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v78;
            long v79;
            long v81;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v98;
            long v100;
            long v107;
            long v109;
            long v114;
            long v115;
            long v120;
            long v122;
            long v126;
            long v127;
            long v130;
            long v135;
            long v136;
            long v140;
            long v143;
            long v145;
            long v152;
            long v157;
            long v166;
            long v168;
            long v174;
            long v176;
            long v178;
            long v184;
            long v188;
            long v193;
            long v194;
            long v196;

        if (rF.class == 0) {
            // goto LABEL_4;
        }
        if (rF.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v7 = rF.a ^ 0x6D60693C0EC9;
        if (((int)(NativeSupport.raw(21432, v196))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v39 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v41 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v41[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v41[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v41[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v48 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v39.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v56 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v67 = new Object[3];
            v67[0] = v39;
            v67[1] = "\u00d3";
            v67[2] = v65;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v196 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v196 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v73 = NewGlobalRef(v196);
            v196 = sub_46EF4360ED20(a1, 21432, v73);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v9 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v14 = Long.valueOf();
        v9[0] = v14;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v9[1] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v19 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v193 = (int)(v19.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        while (1) {
            v193 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (rF.class == 0) {
                // goto LABEL_4;
            }
            if (self.e == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (List.class == 0) {
                // goto LABEL_4;
            }
            if (self.size == 0) {
                // goto LABEL_4;
            }
            if (self.e == 0) {
                // goto LABEL_152;
            }
            v194 = self.e.size();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v193) >= ((int)v194)) {
                v193 = 0;
                // label LABEL_86:
                if (0 == 0) {
                    return false;
                }
                // label LABEL_114:
                PopLocalFrame(0);
                return false;
            }
            if (self == 0) {
                v30 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_112;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_91;
                }
            }
            if (rF.class == 0) {
                // goto LABEL_91;
            }
            if (self.e == 0) {
                // goto LABEL_91;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            v194 = 0;
            if (List.class == 0) {
                // goto LABEL_91;
            }
            if (self.get == 0) {
                // goto LABEL_91;
            }
            if (self.e == 0) {
                // goto LABEL_84;
            }
            v193 = self.e.get(v194);
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            if (IU.class == 0) {
                // goto LABEL_91;
            }
            v34 = v193 instanceof IU;
            if (v34 == 0) {
                break;
            }
            if (IU.class == 0) {
                // goto LABEL_91;
            }
            if (self.C == 0) {
                // goto LABEL_91;
            }
            if (v193 == 0) {
                // goto LABEL_84;
            }
            v193 = v193.C();
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            if (tb.class == 0) {
                // goto LABEL_91;
            }
            if (self.d == 0) {
                // goto LABEL_91;
            }
            if (v193 == 0) {
                // label LABEL_84:
                // goto LABEL_89;
            }
            v193 = (int)(v193.d());
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            v194 = v193;
            if (v193 == 0) {
                // goto LABEL_86;
            }
            if (((int)v193) != 0) {
                v193 = 1;
                if (0 == 0) {
                    return false;
                }
                // goto LABEL_114;
            }
            v193 = v193;
            if (0 >= 0xFF) {
            } else {
                ++v23;
            }
            v22 = 0 + 1;
        }
        // label LABEL_89:
        v30 = env;
        if (ClassCastException.class != 0) {
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_91:
            v78 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_112:
            v78 = NativeSupport.raw(a1);
        }
        v81 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_150;
        }
        if ((NativeSupport.raw(a1, v78, RuntimeException.class)) == 0) {
            // label LABEL_151:
            Throw(v78);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(21433, v196))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_111;
            }
            if (lookup == 0) {
                // goto LABEL_111;
            }
            v97 = Object.lookup();
            // goto LABEL_111;
            v83 = env;
            if (Class.class == 0) {
                // goto LABEL_134;
            }
            v100 = NativeSupport.raw(a1, 3, Class.class, 0);
            v83 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_134;
            }
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v83 = env;
            if (String.class == 0) {
                // goto LABEL_134;
            }
            NativeSupport.raw(a1, v100, 1, String.class);
            v83 = env;
            if (MethodType.class == 0) {
                // goto LABEL_134;
            }
            NativeSupport.raw(a1, v100, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_111;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            // goto LABEL_111;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_111;
            }
            v109 = env;
            if (self.findStatic == 0) {
                v98 = NativeSupport.raw(a1);
                // goto LABEL_135;
            }
            v188 = NativeSupport.raw(a1, "c");
            v97.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (RuntimeException.class == 0) {
                v79 = NativeSupport.exceptionOccurred();
                // goto LABEL_151;
            }
            v114 = env;
            v115 = NativeSupport.raw(a1, 3, Class.class, 0, v188, v107);
            v114 = env;
            NativeSupport.raw(a1, v115, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            v120 = env;
            if (Long.TYPE == 0) {
                v127 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v115[1] = v122;
            v115[2] = Long.TYPE;
            // label LABEL_133:
            // label LABEL_197:
            if ((v127 instanceof RuntimeException) == 0) {
                Throw(v127);
                // goto LABEL_4;
            }
            // goto LABEL_138;
            v114 = env;
            v178 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
            v178[0] = v97;
            v178[1] = "\u00d3";
            v178[2] = v126;
            v196 = InternalUtil.invokeMethodHandle();
            v196 = InternalUtil.spreadOf();
            v184 = NewGlobalRef(v196);
            v196 = sub_46EF4360ED20(a1, 21433, v184);
            // goto LABEL_95;
            // goto LABEL_133;
            v127 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        // label LABEL_95:
        v83 = env;
        if (Object.class == 0) {
            // label LABEL_134:
            v98 = NativeSupport.raw(a1);
            // goto LABEL_135;
        }
        v84 = NativeSupport.raw(a1, 3, Object.class, 0);
        v84[0] = v127;
        if (Long.class == 0) {
            // goto LABEL_111;
        }
        if (Long.class == 0) {
            // goto LABEL_111;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_111;
        }
        v90 = Long.valueOf();
        v84[1] = v90;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v91 = Long.valueOf();
        v84[2] = v91;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_111;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_111;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_111;
        }
        v95 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (v95 != 0) {
            Throw();
            // label LABEL_111:
            v98 = NativeSupport.exceptionOccurred();
            // goto LABEL_135;
        }
        v176 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_111;
        v98 = NativeSupport.raw(a1);
        // label LABEL_135:
        v81 = env;
        if (RuntimeException.class == 0) {
            // label LABEL_150:
            NativeSupport.raw(a1);
            // goto LABEL_151;
        }
        if ((NativeSupport.raw(a1, v98, RuntimeException.class)) == 0) {
            // goto LABEL_151;
        }
        // label LABEL_138:
        if (((int)(NativeSupport.raw(21434, v196))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v143 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v145 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v145[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v145[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v145[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v152 = MethodType.methodType();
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
            v143.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v157 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v157[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v157[1] = Long.TYPE;
            v157[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v166 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v168 = new Object[3];
            v168[0] = v143;
            v168[1] = "\u00d3";
            v168[2] = v166;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v196 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v196 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v174 = NewGlobalRef(v196);
            v196 = sub_46EF4360ED20(a1, 21434, v174);
        }
        v130 = new Object[3];
        v130[0] = v98;
        v135 = Long.valueOf();
        v130[1] = v135;
        v136 = Long.valueOf();
        v130[2] = v136;
        v140 = InternalUtil.invokeSpread();
        if (v140 != 0) {
            Throw();
        } else {
            // label LABEL_152:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3fd5cbe0  ((La/y8;Ljava/util/List;)V)
    // lift confidence: medium
    private void J(y8 arg0, List arg1) {
            long v11;
            long v15;
            long v22;
            long v27;
            long v32;
            long v36;
            long v39;
            long v42;
            long v50;
            long v57;
            long v61;
            long v64;
            long v70;
            long v72;
            long v79;
            long v80;
            long v81;
            long v83;

        if (((int)(NativeSupport.raw(21435, v79))) == 0) {
            v81 = Object.lookup();
            v22 = env;
            NativeSupport.raw(a1, Void.class);
            new Class[0];
            v27 = MethodType.methodType();
            v32 = new Class[2];
            v32[0] = List.class;
            v32[1] = y8.class;
            v72 = (int)(((int)(v32 >>> 32)) >>> 32);
            v36 = MethodType.methodType();
            v72 = 5;
            v83 = MethodHandleNatives.linkMethodHandleConstant();
            v39 = new Class[0];
            v80 = MethodType.methodType();
            return;
            v42 = new Class[6];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v42[3] = MethodType.class;
            v42[4] = MethodHandle.class;
            v42[5] = MethodType.class;
            v50 = MethodType.methodType();
            v81 = v81.findStatic();
            return;
            v57 = new Class[3];
            v57[0] = rF.class;
            v57[1] = List.class;
            v57[2] = y8.class;
            v61 = MethodType.methodType();
            v64 = new Object[6];
            v64[0] = v81;
            v64[1] = "run";
            v64[2] = v61;
            v64[3] = v27;
            v64[4] = v83;
            v64[5] = v80;
            v79 = InternalUtil.invokeMethodHandle();
            v79 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(a1, 21435, v70);
        }
        v11 = new Object[3];
        v11[0] = self;
        v11[1] = arg1;
        v11[2] = arg0;
        v15 = InternalUtil.invokeSpread();
        if (self.r != 0) {
            self.r.execute(v15);
        }
    }

    // native EA: 0x46ef3fd5da20  ((La/IU;La/y8;)V)
    // lift confidence: low
    private void d(IU arg0, y8 arg1) {
            long v10;
            long v12;
            long v14;
            long v15;
            long v17;
            long v22;
            long v23;
            long v29;
            long v33;

        if (IU.class == 0) {
            v10 = NativeSupport.exceptionOccurred();
            v12 = env;
            if (RuntimeException.class != 0) {
                if ((NativeSupport.raw(a1, v10, RuntimeException.class)) != 0) {
                    // goto LABEL_23;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v10);
            return;
        }
        if (self.t == 0) {
            // goto LABEL_20;
        }
        if (arg0 == 0) {
            v14 = env;
            if (NullPointerException.class == 0) {
                v15 = NativeSupport.raw(a1);
                // goto LABEL_21;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_20:
            v15 = NativeSupport.exceptionOccurred();
            // label LABEL_21:
            v17 = env;
            if (RuntimeException.class == 0) {
                // label LABEL_39:
                NativeSupport.raw(a1);
                // goto LABEL_40;
            }
            if ((NativeSupport.raw(a1, v15, RuntimeException.class)) == 0) {
                // label LABEL_40:
                v29 = env;
                // goto LABEL_41;
            }
            // label LABEL_23:
            H9.y(v15);
            return;
        }
        v33 = v15.t(arg1);
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (v33 == 0) {
            return;
        }
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_47;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_31:
                v23 = NativeSupport.exceptionOccurred();
                // goto LABEL_32;
            }
        }
        if (rF.class == 0) {
            // goto LABEL_31;
        }
        if (self.X == 0) {
            // goto LABEL_31;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        if (Queue.class == 0) {
            // goto LABEL_31;
        }
        if (self.add == 0) {
            // goto LABEL_31;
        }
        if (self.X != 0) {
            v33 = self.X.add(v33);
            return;
            // goto LABEL_31;
        }
        v22 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_31;
        // label LABEL_47:
        v23 = NativeSupport.raw(a1);
        // label LABEL_32:
        v17 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_39;
        }
        if ((NativeSupport.raw(a1, v23, RuntimeException.class)) == 0) {
            // goto LABEL_40;
        }
        v33 = rF.a(v23);
        if (v33 != 0) {
            v29 = env;
            // label LABEL_41:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef3fd5dfc0  (()V)
    // lift confidence: medium
    private void k() {
            long v19;
            long v27;
            long v31;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
            long v54;
            long v57;
            long v65;
            long v68;
            long v72;
            long v78;
            long v79;
            long v81;
            long v85;
            long v86;
            long v87;
            long v91;

        if (self.B == 0) {
            // goto LABEL_42;
        }
        self.B.clear();
        if (self == 0) {
        }
        if (self.E == 0) {
            // goto LABEL_42;
        }
        self.E.a();
        if (self == 0) {
        }
        if (self.X == 0) {
            // label LABEL_42:
            return;
        }
        self.X.clear();
        if (((int)(NativeSupport.raw(21436, v86))) == 0) {
            v27 = Object.lookup();
            v31 = new Class[1];
            v31[0] = Object.class;
            v91 = MethodType.methodType();
            v45 = new Class[1];
            v46 = env;
            NativeSupport.raw(a1, v45, 0, IU.class);
            v79 = (int)(((int)(v45 >>> 32)) >>> 32);
            v48 = MethodType.methodType();
            v79 = 6;
            v49 = MethodHandleNatives.linkMethodHandleConstant();
            v51 = new Class[1];
            v51[0] = IU.class;
            v87 = MethodType.methodType();
            return;
            v54 = new Class[6];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v54[3] = MethodType.class;
            v54[4] = MethodHandle.class;
            v54[5] = MethodType.class;
            v65 = MethodType.methodType();
            return;
            v85 = v27.findStatic();
            return;
            v81 = new Class[0];
            v68 = MethodType.methodType();
            v72 = new Object[6];
            v72[0] = v27;
            v72[1] = "apply";
            v72[2] = v68;
            v72[3] = v91;
            v72[4] = v49;
            v72[5] = v87;
            v86 = InternalUtil.invokeMethodHandle();
            v86 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(a1, 21436, v78);
        }
        new Object[0];
        v19 = InternalUtil.invokeSpread();
        if (self.e != 0) {
            self.e.replaceAll(v19);
            return;
        }
        // goto LABEL_42;
    }

    // native EA: 0x46ef3fd5f070  ((La/IU;)La/IU;)
    // lift confidence: low
    private static IU lambda$reset$0(IU arg0) {
            long v7;

        if (arg0 != 0) {
            arg0.t();
            v7 = new IU();
            if (v7 != 0) {
                super.<init>(arg0.C());
            }
        }
            return v7 = new IU();
    }

    // native EA: 0x46ef3fd5f250  ((Ljava/util/List;La/y8;)V)
    // lift confidence: low
    private void lambda$submit$0(List arg0, y8 arg1) {
            long v13;
            long v18;
            long v19;
            long v23;
            int v25;
            long v27;
            int v31;
            long v42;
            long v45;
            long v51;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v84;
            long v86;
            long v87;
            long v90;

        if (rF.class == 0) {
            // goto LABEL_4;
        }
        if (rF.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v87 = rF.a ^ 0x33A4BE54AE30;
        if (((int)(NativeSupport.raw(21437, v84))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v90 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v42 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v42[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v42[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v51 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v90.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v58 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v67 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v69 = new Object[3];
            v69[0] = v90;
            v69[1] = "\u00d3";
            v69[2] = v67;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v84 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v84 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v75 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(a1, 21437, v75);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v25 = (int)(v23.booleanValue());
        v86 = v25;
        if (arg0 != 0) {
            v27 = arg0.iterator();
            while (1) {
                if (self.hasNext == 0) {
                    break;
                }
                if (v27 == 0) {
                    // goto LABEL_71;
                }
                v86 = (int)(v27.hasNext());
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)v86) == 0) {
                    break;
                }
                if (self.next == 0) {
                    break;
                }
                if (v27 == 0) {
                    // goto LABEL_71;
                }
                v86 = v27.next();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (IU.class == 0) {
                    break;
                }
                if ((v86 instanceof IU) == 0) {
                    // goto LABEL_72;
                }
                v86 = v25;
                if (self == 0) {
                    // goto LABEL_71;
                }
                self.d(v86, arg1);
                if (0 >= 0xFF) {
                } else {
                    ++v31;
                }
                continue;
                break;
            }
        } else {
            // label LABEL_71:
            // label LABEL_72:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3fd5ffe0  ((La/oH;La/IV;)Z)
    // lift confidence: medium
    private static boolean lambda$onChunkReceived$0(oH arg0, IV arg1) {
            long v11;
            long v17;
            long v18;
            long v22;
            long v24;
            long v30;
            long v31;
            long v35;
            long v38;
            long v43;
            long v44;
            long v48;
            long v51;
            long v54;
            long v62;
            long v66;
            long v69;
            long v77;
            long v79;
            long v85;
            long v87;
            long v89;
            long v92;
            long v97;
            long v103;
            long v106;
            long v114;
            long v116;
            long v120;
            long v122;
            long v124;
            long v127;
            long v132;
            long v142;
            long v145;
            long v154;
            long v156;
            long v160;
            long v170;
            long v171;

        if (((int)(NativeSupport.raw(21438, v170))) == 0) {
            v51 = Object.lookup();
            v54 = new Class[3];
            v54[0] = MethodHandles.Lookup.class;
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v62 = MethodType.methodType();
            v51.findStatic();
            return false;
            v66 = new Class[3];
            v69 = env;
            NativeSupport.raw(a1, v66, 0, Object.class);
            v66[1] = Long.TYPE;
            v66[2] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v51;
            v79[1] = "\u00c6";
            v79[2] = v77;
            v170 = InternalUtil.invokeMethodHandle();
            v170 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v170);
            v170 = sub_46EF4360ED20(a1, 21438, v85);
        }
        v11 = new Object[3];
        v11[0] = arg1;
        v17 = Long.valueOf();
        v11[1] = v17;
        v18 = Long.valueOf();
        v11[2] = v18;
        v22 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21439, v170))) == 0) {
            v87 = Object.lookup();
            return false;
            v89 = new Class[3];
            v92 = env;
            NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v97 = MethodType.methodType();
            v87.findStatic();
            return false;
            v103 = new Class[3];
            v106 = env;
            NativeSupport.raw(a1, v103, 0, Object.class);
            v103[1] = Long.TYPE;
            v103[2] = Long.TYPE;
            v114 = MethodType.methodType();
            v116 = new Object[3];
            v116[0] = v87;
            v116[1] = "\u00c6";
            v116[2] = v114;
            v170 = InternalUtil.invokeMethodHandle();
            v170 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v170);
            v170 = sub_46EF4360ED20(a1, 21439, v120);
        }
        v24 = new Object[3];
        v24[0] = arg0;
        v30 = Long.valueOf();
        v24[1] = v30;
        v31 = Long.valueOf();
        v24[2] = v31;
        v35 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21440, v170))) == 0) {
            v122 = Object.lookup();
            return false;
            v124 = new Class[3];
            v127 = env;
            NativeSupport.raw(a1, v124, 0, MethodHandles.Lookup.class);
            v124[1] = String.class;
            v124[2] = MethodType.class;
            v132 = MethodType.methodType();
            v171 = v122.findStatic();
            v142 = new Class[4];
            v142[0] = Object.class;
            v145 = env;
            NativeSupport.raw(a1, v142, 1, Object.class);
            v142[2] = Long.TYPE;
            v142[3] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v122;
            v156[1] = "\u00c6";
            v156[2] = v154;
            v170 = InternalUtil.invokeMethodHandle();
            v170 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v170);
            v170 = sub_46EF4360ED20(a1, 21440, v160);
        }
        v38 = new Object[4];
        v38[0] = v22;
        v38[1] = v35;
        v43 = Long.valueOf();
        v38[2] = v43;
        v44 = Long.valueOf();
        v38[3] = v44;
        v48 = InternalUtil.invokeSpread();
        v48.booleanValue();
    }

    // native EA: 0x46ef3fd61a90  ((La/tb;La/IV;)Z)
    // lift confidence: low
    private static boolean lambda$detach$2(tb arg0, IV arg1) {
            long v11;
            long v12;
            long v18;
            long v19;
            long v23;
            long v25;
            long v26;
            long v28;
            long v30;
            long v37;
            long v41;
            long v44;
            long v48;
            long v50;
            long v53;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v73;
            long v77;
            long v78;
            long v82;
            long v84;
            long v91;
            long v96;
            long v99;
            long v107;
            long v109;
            long v115;
            long v117;
            long v121;
            long v125;
            long v126;

        if (((int)(NativeSupport.raw(21441, v125))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (lookup == 0) {
                // goto LABEL_19;
            }
            v28 = Object.lookup();
            // goto LABEL_19;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_45;
            }
            v30 = NativeSupport.raw(a1, 3, Class.class, 0);
            v11 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_45;
            }
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v11 = env;
            if (String.class == 0) {
                // goto LABEL_45;
            }
            NativeSupport.raw(a1, v30, 1, String.class);
            v11 = env;
            if (MethodType.class == 0) {
                // goto LABEL_45;
            }
            NativeSupport.raw(a1, v30, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_19;
            }
            v37 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (rF.class == 0) {
                // goto LABEL_19;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_19;
            }
            v41 = env;
            if (self.findStatic == 0) {
                v26 = NativeSupport.raw(a1);
                // goto LABEL_46;
            }
            v121 = NativeSupport.raw(a1, "c");
            v126 = v28.findStatic();
            // goto LABEL_19;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_45;
            }
            v44 = NativeSupport.raw(a1, 3, Class.class, 0, v121, v37, MethodHandles.Lookup.class);
            v11 = env;
            if (Object.class == 0) {
                // goto LABEL_45;
            }
            NativeSupport.raw(a1, v44, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_19:
                v26 = NativeSupport.exceptionOccurred();
                // goto LABEL_46;
            }
            v48 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_103;
            }
            v50 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v44[1] = v50;
            v44[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_19;
            }
            v53 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v11 = env;
            if (Object.class == 0) {
                // label LABEL_45:
                v26 = NativeSupport.raw(a1);
                // goto LABEL_46;
            }
            v55 = NativeSupport.raw(a1, 3, Object.class, 0, v44);
            v55[0] = v28;
            v55[1] = "\u00c6";
            v55[2] = v53;
            if (InternalUtil.class == 0) {
                // goto LABEL_19;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_19;
            }
            v125 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_19;
            }
            v125 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v61 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(a1, 21441, v61);
        }
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_45;
        }
        v12 = NativeSupport.raw(a1, 3, Object.class, 0);
        v12[0] = arg1;
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v19 = Long.valueOf();
        v12[2] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_19;
        }
        v23 = InternalUtil.invokeSpread();
        v25 = env;
        if (NativeSupport.hasException()) {
            v26 = NativeSupport.raw(a1);
            // goto LABEL_46;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_19;
        }
        if (IU.class == 0) {
            // goto LABEL_19;
        }
        if (self.C == 0) {
            // goto LABEL_19;
        }
        if (v23 != 0) {
            v117 = v23.C();
            v48 = env;
            NativeSupport.raw(a1, v117, arg0);
            return false;
            // goto LABEL_103;
        }
        v48 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_19;
        // label LABEL_103:
        v26 = NativeSupport.raw(a1);
        // label LABEL_46:
        v64 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_61;
        }
        if ((NativeSupport.raw(a1, v26, RuntimeException.class)) == 0) {
            // label LABEL_61:
            v78 = env;
            // goto LABEL_62;
        }
        if (((int)(NativeSupport.raw(21442, v125))) == 0) {
            v82 = Object.lookup();
            return false;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v91 = MethodType.methodType();
            return false;
            v82.findStatic();
            return false;
            v96 = new Class[3];
            v99 = env;
            NativeSupport.raw(a1, v96, 0, Object.class);
            v96[1] = Long.TYPE;
            v96[2] = Long.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[3];
            v109[0] = v82;
            v109[1] = "\u00d3";
            v109[2] = v107;
            v125 = InternalUtil.invokeMethodHandle();
            v125 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(a1, 21442, v115);
        }
        v66 = new Object[3];
        v66[0] = v26;
        v72 = Long.valueOf();
        v66[1] = v72;
        v73 = Long.valueOf();
        v66[2] = v73;
        v77 = InternalUtil.invokeSpread();
        if (v77 != 0) {
            v78 = env;
            // label LABEL_62:
            NativeSupport.raw(a1, v77);
            return false;
        }
    }

    // native EA: 0x46ef3fd62e30  ((La/tb;La/IU;)Z)
    // lift confidence: low
    private static boolean lambda$detach$1(tb arg0, IU arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            byte v23;
            long v25;
            long v27;
            long v28;
            long v30;
            long v33;
            long v41;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v69;
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            long v86;
            long v87;
            long v88;
            byte v92;
            long v94;
            long v97;
            long v100;
            long v104;
            long v106;
            long v111;
            long v112;
            long v117;
            long v119;
            long v123;
            long v124;
            long v126;
            long v128;
            long v134;
            long v135;
            long v139;
            long v140;
            long v144;
            long v146;
            long v153;
            long v158;
            long v161;
            long v169;
            long v171;
            long v177;
            long v180;
            long v182;
            long v188;
            long v191;
            long v198;

        if (((int)(NativeSupport.raw(21443, v198))) == 0) {
            v30 = Object.lookup();
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v41 = MethodType.methodType();
            v30.findStatic();
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v30;
            v59[1] = "\u00d3";
            v59[2] = v57;
            v198 = InternalUtil.invokeMethodHandle();
            v198 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v198);
            v198 = sub_46EF4360ED20(a1, 21443, v65);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v23 = v21.booleanValue();
        if (v23 == 0) {
            // goto LABEL_75;
        }
        v25 = arg1.C();
        v27 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_22:
            v28 = NativeSupport.raw(a1);
            // goto LABEL_53;
        }
        if ((NativeSupport.raw(a1, v25, arg0)) == 0) {
            return false;
        }
        // label LABEL_75:
        arg1.t();
        return false;
        // goto LABEL_146;
        v27 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_22;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v28 = NativeSupport.exceptionOccurred();
        // label LABEL_53:
        v69 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_144;
        }
        if ((NativeSupport.raw(a1, v28, RuntimeException.class)) == 0) {
            v88 = env;
            // label LABEL_69:
            v92 = NativeSupport.raw(a1, v28, RuntimeException.class);
            // label LABEL_102:
            if (v92 != 0) {
                if (((int)(NativeSupport.raw(21445, v198))) == 0) {
                    v144 = Object.lookup();
                    return false;
                    v146 = new Class[3];
                    v146[0] = MethodHandles.Lookup.class;
                    v146[1] = String.class;
                    v146[2] = MethodType.class;
                    v153 = MethodType.methodType();
                    return false;
                    v144.findStatic();
                    return false;
                    v158 = new Class[3];
                    v161 = env;
                    NativeSupport.raw(a1, v158, 0, Object.class);
                    v158[1] = Long.TYPE;
                    v158[2] = Long.TYPE;
                    v169 = MethodType.methodType();
                    v171 = new Object[3];
                    v171[0] = v144;
                    v171[1] = "\u00d3";
                    v171[2] = v169;
                    v198 = InternalUtil.invokeMethodHandle();
                    v198 = InternalUtil.spreadOf();
                    v177 = NewGlobalRef(v198);
                    v198 = sub_46EF4360ED20(a1, 21445, v177);
                }
                v128 = new Object[3];
                v128[0] = v28;
                v134 = Long.valueOf();
                v128[1] = v134;
                v135 = Long.valueOf();
                v128[2] = v135;
                v139 = InternalUtil.invokeSpread();
                if (v139 != 0) {
                    // goto LABEL_114;
                }
                // label LABEL_146:
                return false;
            }
            // label LABEL_144:
            v140 = env;
            // goto LABEL_145;
        }
        if (((int)(NativeSupport.raw(21444, v198))) != 0) {
            // goto LABEL_56;
        }
        if (Object.class == 0) {
            // goto LABEL_73;
        }
        if (lookup == 0) {
            // goto LABEL_73;
        }
        v94 = Object.lookup();
        // goto LABEL_73;
        v72 = env;
        if (Class.class == 0) {
            // goto LABEL_99;
        }
        v97 = NativeSupport.raw(a1, 3, Class.class, 0);
        v72 = env;
        // label LABEL_99:
        v87 = NativeSupport.raw(a1);
        // goto LABEL_100;
        NativeSupport.raw(a1, v97, 2, v100);
        if (methodType == 0) {
            // goto LABEL_73;
        }
        v104 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        // goto LABEL_73;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_73;
        }
        v106 = env;
        if (self.findStatic == 0) {
            v87 = NativeSupport.raw(a1);
            // goto LABEL_100;
        }
        v191 = NativeSupport.raw(a1, "c");
        v94.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (RuntimeException.class == 0) {
            v139 = NativeSupport.exceptionOccurred();
            // label LABEL_114:
            v140 = env;
            // label LABEL_145:
            NativeSupport.raw(a1, v139);
            return false;
        }
        v111 = env;
        v112 = NativeSupport.raw(a1, 3, Class.class, 0, v191, v104);
        v111 = env;
        NativeSupport.raw(a1, v112, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_98;
        }
        v117 = env;
        if (Long.TYPE == 0) {
            v124 = NativeSupport.raw(a1);
            // goto LABEL_165;
        }
        v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v112[1] = v119;
        v112[2] = Long.TYPE;
        // label LABEL_98:
        // label LABEL_165:
        v88 = env;
        // goto LABEL_69;
        v111 = env;
        v182 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
        v182[0] = v94;
        v182[1] = "\u00d3";
        v182[2] = v123;
        v198 = InternalUtil.invokeMethodHandle();
        v198 = InternalUtil.spreadOf();
        v188 = NewGlobalRef(v198);
        v198 = sub_46EF4360ED20(a1, 21444, v188);
        // label LABEL_56:
        v72 = env;
        v73 = NativeSupport.raw(a1, 3, Object.class, 0);
        v73[0] = v124;
        v79 = Long.valueOf();
        v73[1] = v79;
        v80 = Long.valueOf();
        v73[2] = v80;
        v84 = InternalUtil.invokeSpread();
        v86 = env;
        if (NativeSupport.hasException()) {
            v87 = NativeSupport.raw(a1);
            // label LABEL_100:
            v126 = env;
            if (RuntimeException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_144;
            }
            v92 = NativeSupport.raw(a1, v87, RuntimeException.class);
            // goto LABEL_102;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v84 != 0) {
                Throw(v84);
            } else {
                v180 = env;
                if (NullPointerException.class == 0) {
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_100;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_73:
        v87 = NativeSupport.exceptionOccurred();
        // goto LABEL_100;
        // goto LABEL_99;
        // goto LABEL_98;
        v124 = NativeSupport.raw(a1);
        // goto LABEL_165;
    }

    // native EA: 0x46ef3fd64c70  ((La/tb;)V)
    // lift confidence: high
    private void lambda$detach$0(tb arg0) {
        if (self != 0) {
            self.t(arg0);
        }
    }

    // native EA: 0x46ef3fd64d50  ((La/tb;)V)
    // lift confidence: high
    private void lambda$attach$0(tb arg0) {
        if (self != 0) {
            self.S(arg0);
        }
    }

    // native EA: 0x46ef3fd64e30  ((Ljava/lang/Runnable;)Ljava/lang/Thread;)
    // lift confidence: low
    private static Thread lambda$new$0(Runnable arg0) {
            long v7;
            long v14;

        v7 = new Thread();
        if (v7 != 0) {
            super.<init>(arg0);
            v14 = 1;
            if (v7 != 0) {
                v7.setDaemon(v14);
        }
        }
            return v14 = 1;
    }

    public static void r(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean O() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean P() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3fd64fc0  ((Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;)
    // lift confidence: high
    private static RuntimeException a(RuntimeException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3fd64fd0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x72C0;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (rF.c == 0) {
            // goto LABEL_206;
        }
        v158 = rF.c.get(v9);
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
        if (rF.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= rF.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(rF.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(rF.b, v40, 2);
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
        if (rF.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = rF.d.get(v158);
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
            if (((int)(NativeSupport.raw(21446, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 21446, v119);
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
            if (((int)(NativeSupport.raw(21447, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 21447, v125);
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
                        if (((int)(NativeSupport.raw(21448, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460072002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 21448, v155);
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
            if (rF.class == 0) {
                // goto LABEL_185;
            }
            if (rF.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (rF.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, rF.class, rF.d);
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
        if (rF.c == 0) {
            // goto LABEL_206;
        }
        v158 = rF.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3fd67410  ((IJIIJ)I)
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

    // native EA: 0x46ef3fd853e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = rF.a(v73);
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

    // native EA: 0x46ef3fd67510  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (rF.class == 0) {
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
        if (((int)(NativeSupport.raw(21471, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 21471, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(21472, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 21472, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(21473, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 21473, v86);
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

    // native EA: 0x46ef3fd68780  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5718;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (rF.g == 0) {
            // goto LABEL_214;
        }
        v166 = rF.g.get(v9);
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
        if (rF.f == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= rF.f.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(rF.f, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(rF.f, v40, 2);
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
        if (rF.h == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = rF.h.get(v166);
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
            if (((int)(NativeSupport.raw(21474, v191))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 21474, v127);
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
            if (((int)(NativeSupport.raw(21475, v190))) != 0) {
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
                v130 = sub_46EF4360ED20(a1, 21475, v133);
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
                        if (((int)(NativeSupport.raw(21476, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x460072002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 21476, v163);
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
            if (rF.class == 0) {
                // goto LABEL_193;
            }
            if (rF.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (rF.h == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, rF.class, rF.h);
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
        if (rF.g == 0) {
            // goto LABEL_214;
        }
        v166 = rF.g.putIfAbsent(v9);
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

    // native EA: 0x46ef3fd6ac60  ((IJJIJ)J)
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

    // native EA: 0x46ef3fd6ad30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = rF.b(v73);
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

    // native EA: 0x46ef3fd6b930  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (rF.class == 0) {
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
        if (((int)(NativeSupport.raw(21477, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 21477, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(21478, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 21478, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(21479, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 21479, v86);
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

    // native EA: 0x46ef3fd6cba0  ((JJ)I)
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
        if (rF.class == 0) {
            // goto LABEL_138;
        }
        if (rF.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (rF.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= rF.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (rF.j[0] != 0) {
            // goto LABEL_7;
        }
        if (rF.class == 0) {
            // goto LABEL_138;
        }
        if (rF.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (rF.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= rF.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((rF.i[0] != 0) && ((rF.i[0] instanceof String) != 0)) {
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
                    v62 = ((-23) + ((v5 >> 35) & 0x7F)) + ((((-23) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = rF.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (rF.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = rF.i[0].toCharArray();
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
                        if (rF.class == 0) {
                            break;
                        }
                        if (rF.j == 0) {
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
                        if (rF.j == 0) {
                            // goto LABEL_135;
                        }
                        rF.j[(int)v6] = v50;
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

    // native EA: 0x46ef3fd6da60  (()V)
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
            long v276;
            long v277;
            long v278;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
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
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            Object[] v418 = new Object[3];
            Object[] v420 = new Object[3];
            Object[] v422 = new Object[3];
            Object[] v424 = new Object[4];
            Object[] v426 = new Object[4];
            Object[] v428 = new Object[6];
            Object[] v430 = new Object[6];
            Object[] v432 = new Object[6];
            Object[] v434 = new Object[6];
            Object[] v436 = new Object[5];
            Object[] v438 = new Object[8];
            Object[] v441 = new Object[8];
            Object[] v444 = new Object[8];
            Object[] v447 = new Object[8];
            Object[] v450 = new Object[8];
            Object[] v453 = new Object[8];
            Object[] v456 = new Object[4];
            Object[] v457 = new Object[6];
            Object[] v459 = new Object[6];
            Object[] v460 = new Object[6];
            Object[] v461 = new Object[6];
            Object[] v462 = new Object[6];
            Object[] v463 = new Object[6];
            Object[] v464 = new Object[6];
            Object[] v465 = new Object[6];
            Object[] v466 = new Object[6];
            Object[] v467 = new Object[6];
            Object[] v468 = new Object[6];
            Object[] v469 = new Object[6];
            Object[] v470 = new Object[6];
            Object[] v471 = new Object[6];
            Object[] v472 = new Object[6];
            Object[] v473 = new Object[6];
            Object[] v474 = new Object[6];
            Object[] v475 = new Object[6];
            Object[] v476 = new Object[11];
            Object[] v478 = new Object[11];
            Object[] v480 = new Object[11];
            Object[] v482 = new Object[15];

        if (((int)(NativeSupport.raw(21480, v334))) != 0) {
            if (rF.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x16000B00280021);
            v334 = v38.intern();
            v40 = NewGlobalRef(v334);
            v334 = sub_46EF4360ED20(env, 21480, v40);
            if (rF.i != 0) {
                // label LABEL_7:
                rF.i[0] = v334;
                if (((int)(NativeSupport.raw(21481, v333))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x3D007F0040003B);
                    v333 = v42.intern();
                    v44 = NewGlobalRef(v333);
                    v333 = sub_46EF4360ED20(env, 21481, v44);
                }
                rF.i[1] = v333;
                if (((int)(NativeSupport.raw(21482, v332))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x1D002D00170031);
                    v332 = v45.intern();
                    v47 = NewGlobalRef(v332);
                    v332 = sub_46EF4360ED20(env, 21482, v47);
                }
                rF.i[2] = v332;
                rF.i[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(21483, v331))) != 0) {
                    if (rF.j != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v331 = v48.intern();
                    v50 = NewGlobalRef(v331);
                    v331 = sub_46EF4360ED20(env, 21483, v50);
                    if (rF.j != 0) {
                        // label LABEL_23:
                        rF.j[3] = v331;
                        if (((int)(NativeSupport.raw(21484, v330))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x72001900530029);
                            v330 = v51.intern();
                            v53 = NewGlobalRef(v330);
                            v330 = sub_46EF4360ED20(env, 21484, v53);
                        }
                        rF.i[4] = v330;
                        if (((int)(NativeSupport.raw(21485, v329))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x4C0021002F0067);
                            v329 = v54.intern();
                            v56 = NewGlobalRef(v329);
                            v329 = sub_46EF4360ED20(env, 21485, v56);
                        }
                        rF.i[5] = v329;
                        if (((int)(NativeSupport.raw(21486, v328))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x7100640047006D);
                            v328 = v57.intern();
                            v59 = NewGlobalRef(v328);
                            v328 = sub_46EF4360ED20(env, 21486, v59);
                        }
                        rF.i[6] = v328;
                        if (((int)(NativeSupport.raw(21487, v327))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x7E007700680062);
                            v327 = v60.intern();
                            v62 = NewGlobalRef(v327);
                            v327 = sub_46EF4360ED20(env, 21487, v62);
                        }
                        rF.i[7] = v327;
                        rF.i[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(21488, v326))) != 0) {
                            if (rF.j != 0) {
                                // goto LABEL_45;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v326 = v63.intern();
                            v65 = NewGlobalRef(v326);
                            v326 = sub_46EF4360ED20(env, 21488, v65);
                            if (rF.j != 0) {
                                // label LABEL_45:
                                rF.j[8] = v326;
                                if (((int)(NativeSupport.raw(21489, v325))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&2949135);
                                    v325 = v66.intern();
                                    v68 = NewGlobalRef(v325);
                                    v325 = sub_46EF4360ED20(env, 21489, v68);
                                }
                                rF.i[9] = v325;
                                rF.i[10] = Long.TYPE;
                                if (((int)(NativeSupport.raw(21490, v324))) != 0) {
                                    if (rF.j != 0) {
                                        // label LABEL_58:
                                        rF.j[10] = v324;
                                        if (((int)(NativeSupport.raw(21491, v323))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v72 = NativeSupport.newString(stack);
                                            v323 = v72.intern();
                                            v74 = NewGlobalRef(v323);
                                            v323 = sub_46EF4360ED20(env, 21491, v74);
                                        }
                                        rF.i[11] = v323;
                                        if (((int)(NativeSupport.raw(21492, v322))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x54005C0047001B);
                                            v322 = v76.intern();
                                            v78 = NewGlobalRef(v322);
                                            v322 = sub_46EF4360ED20(env, 21492, v78);
                                        }
                                        rF.i[12] = v322;
                                        if (((int)(NativeSupport.raw(21493, v321))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0xC0003000E0070);
                                            v321 = v80.intern();
                                            v82 = NewGlobalRef(v321);
                                            v321 = sub_46EF4360ED20(env, 21493, v82);
                                        }
                                        rF.i[13] = v321;
                                        if (((int)(NativeSupport.raw(21494, v320))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x3A003A00270017);
                                            v320 = v84.intern();
                                            v86 = NewGlobalRef(v320);
                                            v320 = sub_46EF4360ED20(env, 21494, v86);
                                        }
                                        rF.i[14] = v320;
                                        if (((int)(NativeSupport.raw(21495, v319))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x3A001900110026);
                                            v319 = v88.intern();
                                            v90 = NewGlobalRef(v319);
                                            v319 = sub_46EF4360ED20(env, 21495, v90);
                                        }
                                        rF.i[15] = v319;
                                        if (((int)(NativeSupport.raw(21496, v318))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x5E004300470009);
                                            v318 = v92.intern();
                                            v94 = NewGlobalRef(v318);
                                            v318 = sub_46EF4360ED20(env, 21496, v94);
                                        }
                                        rF.i[16] = v318;
                                        if (((int)(NativeSupport.raw(21497, v317))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&0x6A005200070005);
                                            v317 = v96.intern();
                                            v98 = NewGlobalRef(v317);
                                            v317 = sub_46EF4360ED20(env, 21497, v98);
                                        }
                                        rF.i[17] = v317;
                                        if (((int)(NativeSupport.raw(21498, v316))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&0x6900460032003A);
                                            v316 = v100.intern();
                                            v102 = NewGlobalRef(v316);
                                            v316 = sub_46EF4360ED20(env, 21498, v102);
                                        }
                                        rF.i[18] = v316;
                                        if (((int)(NativeSupport.raw(21499, v315))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v104 = NativeSupport.newString(stack);
                                            v315 = v104.intern();
                                            v106 = NewGlobalRef(v315);
                                            v315 = sub_46EF4360ED20(env, 21499, v106);
                                        }
                                        rF.i[19] = v315;
                                        if (((int)(NativeSupport.raw(21500, v314))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v108 = NativeSupport.newString(&0x7B0010000C006E);
                                            v314 = v108.intern();
                                            v110 = NewGlobalRef(v314);
                                            v314 = sub_46EF4360ED20(env, 21500, v110);
                                        }
                                        rF.i[20] = v314;
                                        if (((int)(NativeSupport.raw(21501, v313))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v112 = NativeSupport.newString(&0x57000100440058);
                                            v313 = v112.intern();
                                            v114 = NewGlobalRef(v313);
                                            v313 = sub_46EF4360ED20(env, 21501, v114);
                                        }
                                        rF.i[21] = v313;
                                        if (((int)(NativeSupport.raw(21502, v312))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v116 = NativeSupport.newString(stack);
                                            v312 = v116.intern();
                                            v118 = NewGlobalRef(v312);
                                            v312 = sub_46EF4360ED20(env, 21502, v118);
                                        }
                                        rF.i[22] = v312;
                                        if (((int)(NativeSupport.raw(21503, v311))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v120 = NativeSupport.newString(&0x1D004E00210037);
                                            v311 = v120.intern();
                                            v122 = NewGlobalRef(v311);
                                            v311 = sub_46EF4360ED20(env, 21503, v122);
                                        }
                                        rF.i[23] = v311;
                                        if (((int)(NativeSupport.raw(21504, v310))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v124 = NativeSupport.newString(&0x1B001A0060005C);
                                            v310 = v124.intern();
                                            v126 = NewGlobalRef(v310);
                                            v310 = sub_46EF4360ED20(env, 21504, v126);
                                        }
                                        rF.i[24] = v310;
                                        rF.i[25] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(21505, v309))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v309 = v135.intern();
                                            v137 = NewGlobalRef(v309);
                                            v309 = sub_46EF4360ED20(env, 21505, v137);
                                        }
                                        if (rF.j != 0) {
                                            rF.j[25] = v309;
                                            if (((int)(NativeSupport.raw(21506, v308))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v139 = NativeSupport.newString(&0x7B005D00190077);
                                                v308 = v139.intern();
                                                v141 = NewGlobalRef(v308);
                                                v308 = sub_46EF4360ED20(env, 21506, v141);
                                            }
                                            rF.i[26] = v308;
                                            if (((int)(NativeSupport.raw(21507, v307))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v143 = NativeSupport.newString(&0x27000700720020);
                                                v307 = v143.intern();
                                                v145 = NewGlobalRef(v307);
                                                v307 = sub_46EF4360ED20(env, 21507, v145);
                                            }
                                            rF.i[27] = v307;
                                            if (((int)(NativeSupport.raw(21508, v306))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v306 = v147.intern();
                                                v149 = NewGlobalRef(v306);
                                                v306 = sub_46EF4360ED20(env, 21508, v149);
                                            }
                                            rF.i[28] = v306;
                                            if (((int)(NativeSupport.raw(21509, v305))) != 0) {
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
                                                v151 = NativeSupport.newString(stack);
                                                v305 = v151.intern();
                                                v153 = NewGlobalRef(v305);
                                                v305 = sub_46EF4360ED20(env, 21509, v153);
                                            }
                                            rF.i[29] = v305;
                                            if (((int)(NativeSupport.raw(21510, v304))) != 0) {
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
                                                v155 = NativeSupport.newString(stack);
                                                v304 = v155.intern();
                                                v157 = NewGlobalRef(v304);
                                                v304 = sub_46EF4360ED20(env, 21510, v157);
                                            }
                                            rF.i[30] = v304;
                                            if (((int)(NativeSupport.raw(21511, v303))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(stack);
                                                v303 = v159.intern();
                                                v161 = NewGlobalRef(v303);
                                                v303 = sub_46EF4360ED20(env, 21511, v161);
                                            }
                                            rF.i[31] = v303;
                                            if (((int)(NativeSupport.raw(21512, v302))) != 0) {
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
                                                v163 = NativeSupport.newString(stack);
                                                v302 = v163.intern();
                                                v165 = NewGlobalRef(v302);
                                                v302 = sub_46EF4360ED20(env, 21512, v165);
                                            }
                                            rF.i[32] = v302;
                                            if (((int)(NativeSupport.raw(21513, v301))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v167 = NativeSupport.newString(stack);
                                                v301 = v167.intern();
                                                v169 = NewGlobalRef(v301);
                                                v301 = sub_46EF4360ED20(env, 21513, v169);
                                            }
                                            rF.i[33] = v301;
                                            if (((int)(NativeSupport.raw(21514, v300))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v171 = NativeSupport.newString(stack);
                                                v300 = v171.intern();
                                                v173 = NewGlobalRef(v300);
                                                v300 = sub_46EF4360ED20(env, 21514, v173);
                                            }
                                            rF.i[34] = v300;
                                            if (((int)(NativeSupport.raw(21515, v299))) != 0) {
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
                                                v175 = NativeSupport.newString(stack);
                                                v299 = v175.intern();
                                                v177 = NewGlobalRef(v299);
                                                v299 = sub_46EF4360ED20(env, 21515, v177);
                                            }
                                            rF.i[35] = v299;
                                            if (((int)(NativeSupport.raw(21516, v298))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v179 = NativeSupport.newString(stack);
                                                v298 = v179.intern();
                                                v181 = NewGlobalRef(v298);
                                                v298 = sub_46EF4360ED20(env, 21516, v181);
                                            }
                                            rF.i[36] = v298;
                                            if (((int)(NativeSupport.raw(21517, v297))) != 0) {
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
                                                v183 = NativeSupport.newString(stack);
                                                v297 = v183.intern();
                                                v185 = NewGlobalRef(v297);
                                                v297 = sub_46EF4360ED20(env, 21517, v185);
                                            }
                                            rF.i[37] = v297;
                                            if (((int)(NativeSupport.raw(21518, v296))) != 0) {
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
                                                v187 = NativeSupport.newString(stack);
                                                v296 = v187.intern();
                                                v189 = NewGlobalRef(v296);
                                                v296 = sub_46EF4360ED20(env, 21518, v189);
                                            }
                                            rF.i[38] = v296;
                                            if (((int)(NativeSupport.raw(21519, v295))) != 0) {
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
                                                v295 = v191.intern();
                                                v193 = NewGlobalRef(v295);
                                                v295 = sub_46EF4360ED20(env, 21519, v193);
                                            }
                                            rF.i[39] = v295;
                                            if (((int)(NativeSupport.raw(21520, v294))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v195 = NativeSupport.newString(stack);
                                                v294 = v195.intern();
                                                v197 = NewGlobalRef(v294);
                                                v294 = sub_46EF4360ED20(env, 21520, v197);
                                            }
                                            rF.i[40] = v294;
                                            if (((int)(NativeSupport.raw(21521, v293))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v199 = NativeSupport.newString(stack);
                                                v293 = v199.intern();
                                                v201 = NewGlobalRef(v293);
                                                v293 = sub_46EF4360ED20(env, 21521, v201);
                                            }
                                            rF.i[41] = v293;
                                            if (((int)(NativeSupport.raw(21522, v292))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v203 = NativeSupport.newString(stack);
                                                v292 = v203.intern();
                                                v205 = NewGlobalRef(v292);
                                                v292 = sub_46EF4360ED20(env, 21522, v205);
                                            }
                                            rF.i[42] = v292;
                                            if (((int)(NativeSupport.raw(21523, v291))) != 0) {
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
                                                v207 = NativeSupport.newString(stack);
                                                v291 = v207.intern();
                                                v209 = NewGlobalRef(v291);
                                                v291 = sub_46EF4360ED20(env, 21523, v209);
                                            }
                                            rF.i[43] = v291;
                                            if (((int)(NativeSupport.raw(21524, v290))) != 0) {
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
                                                v290 = v211.intern();
                                                v213 = NewGlobalRef(v290);
                                                v290 = sub_46EF4360ED20(env, 21524, v213);
                                            }
                                            rF.i[44] = v290;
                                            if (((int)(NativeSupport.raw(21525, v289))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v215 = NativeSupport.newString(stack);
                                                v289 = v215.intern();
                                                v217 = NewGlobalRef(v289);
                                                v289 = sub_46EF4360ED20(env, 21525, v217);
                                            }
                                            rF.i[45] = v289;
                                            if (((int)(NativeSupport.raw(21526, v288))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v219 = NativeSupport.newString(stack);
                                                v288 = v219.intern();
                                                v221 = NewGlobalRef(v288);
                                                v288 = sub_46EF4360ED20(env, 21526, v221);
                                            }
                                            rF.i[46] = v288;
                                            if (((int)(NativeSupport.raw(21527, v287))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v223 = NativeSupport.newString(stack);
                                                v287 = v223.intern();
                                                v225 = NewGlobalRef(v287);
                                                v287 = sub_46EF4360ED20(env, 21527, v225);
                                            }
                                            rF.i[47] = v287;
                                            if (((int)(NativeSupport.raw(21528, v286))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v227 = NativeSupport.newString(stack);
                                                v286 = v227.intern();
                                                v229 = NewGlobalRef(v286);
                                                v286 = sub_46EF4360ED20(env, 21528, v229);
                                            }
                                            rF.i[48] = v286;
                                            if (((int)(NativeSupport.raw(21530, v285))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v231 = NativeSupport.newString(stack);
                                                v285 = v231.intern();
                                                v233 = NewGlobalRef(v285);
                                                v285 = sub_46EF4360ED20(env, 21530, v233);
                                            }
                                            rF.i[49] = v285;
                                            if (((int)(NativeSupport.raw(21536, v284))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v235 = NativeSupport.newString(stack);
                                                v284 = v235.intern();
                                                v237 = NewGlobalRef(v284);
                                                v284 = sub_46EF4360ED20(env, 21536, v237);
                                            }
                                            rF.i[50] = v284;
                                            if (((int)(NativeSupport.raw(21537, v283))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v239 = NativeSupport.newString(stack);
                                                v283 = v239.intern();
                                                v241 = NewGlobalRef(v283);
                                                v283 = sub_46EF4360ED20(env, 21537, v241);
                                            }
                                            rF.i[51] = v283;
                                            if (((int)(NativeSupport.raw(21538, v282))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v243 = NativeSupport.newString(stack);
                                                v282 = v243.intern();
                                                v245 = NewGlobalRef(v282);
                                                v282 = sub_46EF4360ED20(env, 21538, v245);
                                            }
                                            rF.i[52] = v282;
                                            if (((int)(NativeSupport.raw(21539, v281))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v247 = NativeSupport.newString(stack);
                                                v281 = v247.intern();
                                                v249 = NewGlobalRef(v281);
                                                v281 = sub_46EF4360ED20(env, 21539, v249);
                                            }
                                            rF.i[53] = v281;
                                            if (((int)(NativeSupport.raw(21540, v280))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v251 = NativeSupport.newString(stack);
                                                v280 = v251.intern();
                                                v253 = NewGlobalRef(v280);
                                                v280 = sub_46EF4360ED20(env, 21540, v253);
                                            }
                                            rF.i[54] = v280;
                                            if (((int)(NativeSupport.raw(21541, v279))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v255 = NativeSupport.newString(stack);
                                                v279 = v255.intern();
                                                v257 = NewGlobalRef(v279);
                                                v279 = sub_46EF4360ED20(env, 21541, v257);
                                            }
                                            rF.i[55] = v279;
                                            if (((int)(NativeSupport.raw(21542, v278))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v259 = NativeSupport.newString(stack);
                                                v278 = v259.intern();
                                                v261 = NewGlobalRef(v278);
                                                v278 = sub_46EF4360ED20(env, 21542, v261);
                                            }
                                            rF.i[56] = v278;
                                            if (((int)(NativeSupport.raw(21543, v277))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v263 = NativeSupport.newString(stack);
                                                v277 = v263.intern();
                                                v265 = NewGlobalRef(v277);
                                                v277 = sub_46EF4360ED20(env, 21543, v265);
                                            }
                                            rF.i[57] = v277;
                                            if (((int)(NativeSupport.raw(21544, v276))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v267 = NativeSupport.newString(stack);
                                                v276 = v267.intern();
                                                v269 = NewGlobalRef(v276);
                                                v276 = sub_46EF4360ED20(env, 21544, v269);
                                            }
                                            rF.i[58] = v276;
                                            if (((int)(NativeSupport.raw(21545, v275))) != 0) {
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
                                                v271 = NativeSupport.newString(stack);
                                                v275 = v271.intern();
                                                v273 = NewGlobalRef(v275);
                                                v275 = sub_46EF4360ED20(env, 21545, v273);
                                            }
                                            rF.i[59] = v275;
                                            return;
                                        }
                                        // label LABEL_226:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v324 = v69.intern();
                                    v71 = NewGlobalRef(v324);
                                    v324 = sub_46EF4360ED20(env, 21490, v71);
                                    if (rF.j != 0) {
                                        // goto LABEL_58;
                                    }
                                }
                                // goto LABEL_226;
                            }
                        }
                        // goto LABEL_226;
                    }
                }
                // goto LABEL_226;
            }
        }
        // goto LABEL_226;
    }

    // native EA: 0x46ef3fd73e50  ((JJ)Ljava/lang/Class;)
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

        v53 = rF.a(arg0);
        v54 = v53;
        if (rF.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= rF.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((rF.i[0] == 0) || (v15 = rF.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((rF.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (rF.class == 0) {
            // goto LABEL_41;
        }
        if (rF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (rF.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, rF.class, rF.j);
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
        if (rF.class == 0) {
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
        if (rF.class == 0) {
            // goto LABEL_41;
        }
        if (rF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, rF.class, rF.i);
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

    // native EA: 0x46ef3fd74630  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3fd74ab0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (rF.class == 0) {
            // goto LABEL_4;
        }
        if (rF.a == 0) {
            // goto LABEL_4;
        }
        v30 = rF.a(arg0);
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
                if (rF.class == 0) {
                    // goto LABEL_4;
                }
                if (rF.b == 0) {
                    // goto LABEL_4;
                }
                v30 = rF.b(v30);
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

    // native EA: 0x46ef3fd74e90  ((JJ)Ljava/lang/reflect/Field;)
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

        if (rF.class == 0) {
            // goto LABEL_4;
        }
        if (rF.a == 0) {
            // goto LABEL_4;
        }
        v150 = rF.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rF.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (rF.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= rF.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (rF.i[0] != 0) {
            v16 = rF.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (rF.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (rF.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < rF.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (rF.j[0] != 0) {
                        v150 = rF.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (rF.j[0] != 0) {
                            v150 = rF.j[0].substring(v151);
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
                            if (rF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (rF.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = rF.b(v150);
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
                            if (rF.j[0] != 0) {
                                v150 = rF.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (rF.j[0] != 0) {
                                    v150 = rF.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (rF.j[0] != 0) {
                                        v150 = rF.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = rF.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (rF.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = rF.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (rF.i == 0) {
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
                                                if (rF.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                rF.i[(int)v151] = v124;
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
                                                        if (rF.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (rF.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = rF.b(v150);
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
                                            if (rF.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = rF.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(21546, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 21546, v94);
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
                                                if (((int)(NativeSupport.raw(21547, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 21547, v148);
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
                                            if (rF.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = rF.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = rF.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (rF.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (rF.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = rF.b(&0x4C922A84D318D);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = rF.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (rF.class == 0) {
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
        v108 = rF.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (rF.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = rF.i[0].getKey();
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

    // native EA: 0x46ef3fd76e70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3fd775f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (rF.class == 0) {
            // goto LABEL_4;
        }
        if (rF.a == 0) {
            // goto LABEL_4;
        }
        v37 = rF.a(arg0);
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
                if (rF.class == 0) {
                    // goto LABEL_4;
                }
                if (rF.b == 0) {
                    // goto LABEL_4;
                }
                v37 = rF.b(v37);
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

    // native EA: 0x46ef3fd77a50  ((JJ)Ljava/lang/reflect/Method;)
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

        if (rF.class == 0) {
            // goto LABEL_4;
        }
        if (rF.a == 0) {
            // goto LABEL_4;
        }
        v315 = rF.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rF.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (rF.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= rF.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((rF.i[0] == 0) || (v16 = rF.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = rF.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (rF.i[0] != 0) {
                v315 = rF.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (rF.class == 0) {
            // goto LABEL_4;
        }
        if (rF.b == 0) {
            // goto LABEL_4;
        }
        v315 = rF.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (rF.class == 0) {
                    // goto LABEL_4;
                }
                if (rF.b == 0) {
                    // goto LABEL_4;
                }
                v315 = rF.b(v315);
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
        if (rF.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (rF.a == 0) {
                // goto LABEL_4;
            }
            v315 = rF.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(21548, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 21548, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = rF.b(&0x4C922A84D318D);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (rF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (rF.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = rF.b(v315);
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
                        if (rF.i == 0) {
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
                        if (rF.i == 0) {
                            // goto LABEL_289;
                        }
                        rF.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(21549, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 21549, v172);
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
                        if (((int)(NativeSupport.raw(21550, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 21550, v197);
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
                        if (rF.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = rF.i[0].getName();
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
                        if (rF.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = rF.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(21552, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 21552, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (rF.class == 0) {
                            // goto LABEL_4;
                        }
                        if (rF.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = rF.b(&0x4C922A84D318D);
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
            if (rF.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3fd7af70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 195)) > 0x28) || (, !(_bittest64(&0x10000080001, (int)(v139 + 61))))) {
            if (((int)v139) != 83) {
                if (rF.class == 0) {
                    // goto LABEL_19;
                }
                if (rF.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (rF.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, rF.class, rF.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (rF.i == 0) {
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
                v139 = NativeSupport.raw(a1, rF.class, rF.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (rF.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, rF.class, rF.a, arg4);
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
                                    if (v139 == 211) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 198) {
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
        if (rF.class == 0) {
            // goto LABEL_19;
        }
        if (rF.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, rF.class, rF.c, arg4);
        v20 = env;
        if (rF.i == 0) {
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
        v139 = NativeSupport.raw(a1, rF.class, rF.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (rF.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, rF.class, rF.a, arg4);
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
                            case 83:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 235:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 214:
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
        if (((int)(NativeSupport.raw(21551, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 21551, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(21553, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 21553, v111);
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
        if (((int)(NativeSupport.raw(21554, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 21554, v114);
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

    // native EA: 0x46ef3fd7cd90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = rF.a(arg0);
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

    // native EA: 0x46ef3fd7d410  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (rF.class == 0) {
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
        if (rF.class == 0) {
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
        if (((int)(NativeSupport.raw(21555, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 21555, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(21556, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 21556, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(21557, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 21557, v79);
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
            super.<init>(v86, rF.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3fd7e5c0  (()V)
    // lift confidence: low
    private static void _da83495a7dbde69854741568f99b379a() {
            long v13;
            long v24;
            long v30;
            long v34;
            long v39;
            long v40;
            long v44;
            long v49;
            long v53;
            int v58;
            long v62;
            long v64;
            long v71;
            long v79;
            long v84;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            int v108;
            int v111;
            long v118;
            long v123;
            long v125;
            long v126;
            long v128;
            int v130;
            long v134;
            long v135;
            long v137;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            int v161;
            int v163;
            long v165;
            int v166;
            long v168;
            int v169;
            long v171;
            int v172;
            long v174;
            int v175;
            int v177;
            int v181;
            long v182;
            int v183;
            long v184;
            int v185;
            long v186;
            int v187;
            long v188;
            int v189;
            long v190;
            int v191;
            long v192;
            int v193;
            long v194;
            int v195;
            long v196;
            int v197;
            int v206;
            long v212;
            long v218;
            long v220;
            long v227;
            long v236;
            long v243;
            long v245;
            long v251;
            long v253;
            long v257;
            long v261;
            long v265;
            long v271;
            long v273;
            long v280;
            long v289;
            long v296;
            long v298;
            long v304;
            long v306;
            long v310;
            long v314;
            long v318;
            long v325;
            long v330;
            long v331;
            long v333;
            long v338;
            long v339;
            long v341;
            long v345;
            long v349;
            int v350;
            int v361;
            int v362;
            long v374;
            long v379;
            long v381;
            long v382;
            long v384;
            int v392;
            long v396;
            long v397;
            long v399;
            long v403;
            long v405;
            long v407;
            long v409;
            long v411;
            long v413;
            long v415;
            long v417;
            long v419;
            int v423;
            int v425;
            long v427;
            int v428;
            long v430;
            int v431;
            long v433;
            int v434;
            long v436;
            int v437;
            int v439;
            int v443;
            long v444;
            int v445;
            long v446;
            int v447;
            long v448;
            int v449;
            long v450;
            int v451;
            long v452;
            int v453;
            long v454;
            int v455;
            long v456;
            int v457;
            long v458;
            int v468;
            int v476;
            int v479;
            long v488;
            long v494;
            long v496;
            long v503;
            long v511;
            long v521;
            long v523;
            long v529;
            long v531;
            long v535;
            long v539;
            long v543;
            long v554;
            long v555;
            long v556;
            long v557;
            long v560;
            long v561;
            long v562;
            long v563;
            long v565;
            long v586;
            long v587;
            long v588;
            long v589;
            long v592;
            long v593;
            long v594;
            long v595;
            long v596;
            long v597;
            long v598;
            long v599;
            int v649;
            int v657;
            Object[] v658 = new Object[2];
            Object[] v660 = new Object[2];
            Object[] v662 = new Object[4];
            Object[] v664 = new Object[4];
            Object[] v666 = new Object[4];
            Object[] v667 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v554 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v554 == 0) {
            // goto LABEL_517;
        }
        v554 = v554.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.yg == 0) {
            // goto LABEL_4;
        }
        v554 = odd.yg(v554);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rF.class == 0) {
            // goto LABEL_4;
        }
        if (rF.a == 0) {
            // goto LABEL_4;
        }
        rF.a = v554;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v13 = rF.a ^ 0x77F4F115F812;
        v554 = (int)(((rF.a ^ 0x77F4F115F812) >> 32) >>> 32);
        v554 = 60;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v554 = new Object[(int)v554];
        if (v554 == 0) {
            // goto LABEL_4;
        }
        if (rF.i == 0) {
            // goto LABEL_4;
        }
        rF.i = v554;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v554 = 60;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v554 = new String[(int)v554];
        if (v554 == 0) {
            // goto LABEL_4;
        }
        if (rF.j == 0) {
            // goto LABEL_4;
        }
        rF.j = v554;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rF.a == 0) {
            // goto LABEL_4;
        }
        rF.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v554 = 1;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v24 = new HashMap();
        if (v24 == 0) {
            // goto LABEL_4;
        }
        v556.m256i_i64[0] = v24;
        v556.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v556.m256i_i64[0] == 0) {
            // goto LABEL_517;
        }
        super.<init>(v556.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rF.class == 0) {
            // goto LABEL_4;
        }
        if (rF.d == 0) {
            // goto LABEL_4;
        }
        rF.d = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v556.m256i_i64[0] = v13;
        if (((int)(NativeSupport.raw(21572, v560))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v62 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v64 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v64[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v64[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v71 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v62.findStatic();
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
            v79 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v84 = env;
            NativeSupport.raw(a1, v79, 0, Boolean.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v79[1] = Long.TYPE;
            v79[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Object[3];
            v95[0] = v62;
            v95[1] = "\u00d3";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v560 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v560 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v560);
            v560 = sub_46EF4360ED20(a1, 21572, v101);
        }
        v30 = new Object[3];
        v34 = Boolean.valueOf();
        v30[0] = v34;
        v39 = Long.valueOf();
        v30[1] = v39;
        v40 = Long.valueOf();
        v30[2] = v40;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21573, v599))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v102 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v599 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v599);
            v44 = sub_46EF4360ED20(a1, 21573, v104);
        }
        v554 = Cipher.getInstance(v44);
        v555 = (int)(((int)(v554 >>> 32)) >>> 32);
        v555 = 2;
        if (((int)(NativeSupport.raw(21576, v598))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v598 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v598);
            v49 = sub_46EF4360ED20(a1, 21576, v107);
        }
        v556.m256i_i64[0] = v49;
        v556.m256i_i64[0] = SecretKeyFactory.getInstance(v556);
        v556.m256i_i32[2] = 8;
        v53 = new byte[8];
        v556.m256i_i64[1] = v53;
        if (v53 != 0) {
            v556.m256i_i64[2] = v53;
            v556.m256i_i32[6] = 0;
            v563 = HIBYTE(rF.a);
            v586 = SHIBYTE(rF.a);
            v557 = (int)(SHIBYTE(rF.a));
            if ((v556.m256i_i32[6] >= v53.length) || (v556.m256i_i32[6] < 0)) {
                // label LABEL_459:
                // goto LABEL_518;
            }
            NativeSupport.setByteArrayRegion(v53, v556.m256i_u32[6], 1, v557);
            while (1) {
                v556.m256i_i64[2] = v556.m256i_i64[1];
                v556.m256i_i32[6] = 1;
                v557 = (int)((byte)(((long)(v13 << 8)) >> 56));
                if (v556.m256i_i64[1] == 0) {
                    break;
                }
                v111 = v556.m256i_i64[1].length;
                if ((v556.m256i_i32[6] >= v111) || (v556.m256i_i32[6] < 0)) {
                    // goto LABEL_459;
                }
                NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v557);
                if (0 < 0xFF) {
                    v108 = 0 + 1;
                } else {
                    v657 = *v556.m256i_i8;
                    *v556.m256i_i8 = v657;
                }
                v556.m256i_i32[4] = ++v58;
                v556.m256i_i32[6] = 8;
                if (8 == 64) {
                    v556.m256i_i64[2] = new DESKeySpec();
                    if (v556.m256i_i64[2] != 0) {
                        *(v556.m256i_u64[2]) = *(v556.m256i_u64[1]);
                        v556.m256i_i64[1] = v556.m256i_i64[3];
                        v556.m256i_i64[2] = v556.m256i_i64[3];
                        v556.m256i_i64[3] = v556.m256i_i64[2];
                        if (v556.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v556.m256i_u64[3]);
                        if (v556.m256i_i64[0] == 0) {
                            break;
                        }
                        v556.m256i_i64[0] = v556.m256i_i64[0].generateSecret(v556.m256i_u64[1]);
                        v118 = new IvParameterSpec();
                        v556.m256i_i64[1] = v118;
                        if (v118 != 0) {
                            v556.m256i_i64[2] = v118;
                            v556.m256i_i32[6] = 8;
                            v556.m256i_i64[3] = new byte[8];
                            if (v556.m256i_i64[3] != 0) {
                                if (v556.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v556.m256i_u64[3]);
                                if (v554 == 0) {
                                    break;
                                }
                                v554.init(v555);
                                v554 = 3;
                                v123 = new long[3];
                                if (v123 != 0) {
                                    v554 = 0;
                                    if (((int)(NativeSupport.raw(21578, v597))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v126 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v597 = v126.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v128 = NewGlobalRef(v597);
                                        v125 = sub_46EF4360ED20(a1, 21578, v128);
                                    }
                                    v554 = sub_46EF4360F510(a1, v125);
                                    v555 = 0;
                                    v556.m256i_i32[0] = 8;
                                    while (1) {
                                        v589 = 0;
                                        v562 = 0;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v125 == 0) {
                                            // goto LABEL_517;
                                        }
                                        v554 = v125.substring(v555);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(21581, v596))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v596 = v135.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v137 = NewGlobalRef(v596);
                                            v134 = sub_46EF4360ED20(a1, 21581, v137);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v554 == 0) {
                                            // goto LABEL_517;
                                        }
                                        v554 = v554.getBytes(v134);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v555 = v589;
                                        v556.m256i_i64[0] = v554;
                                        v556.m256i_i32[2] = 0;
                                        if (v554 == 0) {
                                            // goto LABEL_517;
                                        }
                                        if (v556.m256i_i32[2] >= v554.length) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[2] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v554, 0);
                                        v556.m256i_i32[0] = *(v141 + v556.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v554, v141, 2);
                                        v556.m256i_i64[0] = ((long)v556.m256i_u32[0]) << 56;
                                        v556.m256i_i64[1] = v554;
                                        v556.m256i_i32[4] = 1;
                                        if (v556.m256i_i32[4] >= v554.length) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[4] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v554, 0);
                                        v556.m256i_i32[2] = *(v143 + v556.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v554, v143, 2);
                                        v556.m256i_i64[2] = 2;
                                        v556.m256i_i64[0] = ((long)v556.m256i_u8[8]) << 48;
                                        v556.m256i_i64[1] = v554;
                                        if (v556.m256i_i32[4] >= v554.length) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[4] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v145 = GetPrimitiveArrayCritical(v554, 0);
                                        v556.m256i_i32[2] = *(v145 + v556.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v554, v145, 2);
                                        v556.m256i_i64[2] = 3;
                                        v556.m256i_i64[0] = ((long)v556.m256i_u8[8]) << 40;
                                        v556.m256i_i64[1] = v554;
                                        if (v556.m256i_i32[4] >= v554.length) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[4] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v147 = GetPrimitiveArrayCritical(v554, 0);
                                        v556.m256i_i32[2] = *(v147 + v556.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v554, v147, 2);
                                        v556.m256i_i64[2] = 4;
                                        v556.m256i_i64[0] = ((long)v556.m256i_u8[8]) << 32;
                                        v556.m256i_i64[1] = v554;
                                        if (v556.m256i_i32[4] >= v554.length) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[4] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v149 = GetPrimitiveArrayCritical(v554, 0);
                                        v556.m256i_i32[2] = *(v149 + v556.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v554, v149, 2);
                                        v556.m256i_i64[2] = 5;
                                        v556.m256i_i64[0] = (int)(v556.m256i_i32[2] << 24);
                                        v556.m256i_i64[1] = v554;
                                        if (v556.m256i_i32[4] >= v554.length) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[4] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v151 = GetPrimitiveArrayCritical(v554, 0);
                                        v556.m256i_i32[2] = *(v151 + v556.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v554, v151, 2);
                                        v556.m256i_i64[2] = 6;
                                        v556.m256i_i64[0] = v556.m256i_u8[8] << 16;
                                        v556.m256i_i64[1] = v554;
                                        if (v556.m256i_i32[4] >= v554.length) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[4] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v153 = GetPrimitiveArrayCritical(v554, 0);
                                        v556.m256i_i32[2] = *(v153 + v556.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v554, v153, 2);
                                        v556.m256i_i64[2] = 7;
                                        v556.m256i_i64[0] = (int)(v556.m256i_i16[4] << 8);
                                        v556.m256i_i64[1] = v554;
                                        if ((v556.m256i_i32[4] >= v554.length) || (v556.m256i_i32[4] < 0)) {
                                            // goto LABEL_459;
                                        }
                                        v155 = GetPrimitiveArrayCritical(v554, 0);
                                        v556.m256i_i32[2] = *(v155 + v556.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v554, v155, 2);
                                        v556.m256i_i64[0] = v556.m256i_u8[8];
                                        v556.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v556.m256i_u64[1]) = *v556.m256i_i8;
                                        v556.m256i_i64[0] = v556.m256i_i64[2];
                                        v556.m256i_i32[2] = 8;
                                        v157 = new byte[8];
                                        v556.m256i_i64[1] = v157;
                                        if (v157 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v556.m256i_i64[2] = v157;
                                        v556.m256i_i32[6] = 0;
                                        v557 = (int)(SHIBYTE(v556.m256i_u64[1]));
                                        if (v556.m256i_i32[6] >= v157.length) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        NativeSupport.setByteArrayRegion(v157, v556.m256i_u32[6], 1, v557);
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v556.m256i_i32[6] = 1;
                                        v557 = (int)(SBYTE6(v556.m256i_u64[1]));
                                        v161 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[6] >= v161) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v557);
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v556.m256i_i32[6] = 2;
                                        v557 = (int)(SBYTE5(v556.m256i_u64[1]));
                                        v163 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[6] >= v163) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v557);
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v556.m256i_i32[6] = 3;
                                        v165 = (int)(v556.m256i_u64[1] >>> 32);
                                        v165 = SBYTE4(v556.m256i_u64[1]);
                                        v166 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[6] >= v166) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v165);
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v556.m256i_i32[6] = 4;
                                        v168 = v556.m256i_u64[1] >> 24;
                                        v168 = SBYTE3(v556.m256i_u64[1]);
                                        v169 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[6] >= v169) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v168);
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v556.m256i_i32[6] = 5;
                                        v171 = v556.m256i_u64[1] >> 16;
                                        v171 = SBYTE2(v556.m256i_u64[1]);
                                        v172 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[6] >= v172) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v171);
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v556.m256i_i32[6] = 6;
                                        v174 = v556.m256i_u64[1] >> 8;
                                        v174 = SBYTE1(v556.m256i_u64[1]);
                                        v175 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[6] >= v175) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v174);
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v556.m256i_i32[6] = 7;
                                        v557 = (int)(((int)(v556.m256i_u64[1] >>> 32)) >>> 32);
                                        v557 = (byte)v556.m256i_u64[1];
                                        v177 = v556.m256i_i64[1].length;
                                        if ((v556.m256i_i32[6] >= v177) || (v556.m256i_i32[6] < 0)) {
                                            // goto LABEL_459;
                                        }
                                        NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v557);
                                        v556.m256i_i64[1] = v554;
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v556.m256i_i64[1] == 0) {
                                            // goto LABEL_517;
                                        }
                                        v556.m256i_i64[1] = v556.m256i_i64[1].doFinal(v556.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v556.m256i_i32[4] = 0;
                                        if (v556.m256i_i64[1] == 0) {
                                            // goto LABEL_517;
                                        }
                                        v181 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[4] >= v181) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[4] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v182 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                        v556.m256i_i32[2] = *(v182 + v556.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v182, 2);
                                        v556.m256i_i64[1] = ((long)v556.m256i_u32[2]) << 56;
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v556.m256i_i32[6] = 1;
                                        v183 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[6] >= v183) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v184 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                        v556.m256i_i32[4] = *(v184 + v556.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v184, 2);
                                        v556.m256i_i64[3] = 2;
                                        v556.m256i_i64[1] = ((long)v556.m256i_u8[16]) << 48;
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v185 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[6] >= v185) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v186 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                        v556.m256i_i32[4] = *(v186 + v556.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v186, 2);
                                        v556.m256i_i64[3] = 3;
                                        v556.m256i_i64[1] = ((long)v556.m256i_u8[16]) << 40;
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v187 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[6] >= v187) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v188 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                        v556.m256i_i32[4] = *(v188 + v556.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v188, 2);
                                        v556.m256i_i64[3] = 4;
                                        v556.m256i_i64[1] = ((long)v556.m256i_u8[16]) << 32;
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v189 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[6] >= v189) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v190 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                        v556.m256i_i32[4] = *(v190 + v556.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v190, 2);
                                        v556.m256i_i64[3] = 5;
                                        v556.m256i_i64[1] = (int)(v556.m256i_i32[4] << 24);
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v191 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[6] >= v191) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v192 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                        v556.m256i_i32[4] = *(v192 + v556.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v192, 2);
                                        v556.m256i_i64[3] = 6;
                                        v556.m256i_i64[1] = v556.m256i_u8[16] << 16;
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v193 = v556.m256i_i64[1].length;
                                        if (v556.m256i_i32[6] >= v193) {
                                            // goto LABEL_459;
                                        }
                                        if (v556.m256i_i32[6] < 0) {
                                            // goto LABEL_459;
                                        }
                                        v194 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                        v556.m256i_i32[4] = *(v194 + v556.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v194, 2);
                                        v556.m256i_i64[3] = 7;
                                        v556.m256i_i64[1] = (int)(v556.m256i_i16[8] << 8);
                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                        v195 = v556.m256i_i64[1].length;
                                        if ((v556.m256i_i32[6] >= v195) || (v556.m256i_i32[6] < 0)) {
                                            // goto LABEL_459;
                                        }
                                        v196 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                        v556.m256i_i32[4] = *(v196 + v556.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v196, 2);
                                        v556.m256i_i64[3] = 255;
                                        v556.m256i_i64[1] = v556.m256i_u8[16];
                                        *(v556.m256i_u64[1]) = *v556.m256i_i8;
                                        v556.m256i_i64[0] = v556.m256i_i64[2];
                                        v197 = v562 + 1;
                                        if (((int)(v562 + 1)) < 0x100) {
        }
                                        v587 = 0;
                                        if (v123 == 0) {
                                            // goto LABEL_517;
                                        }
                                        if ((((int)v555) >= v123.length) || (((int)v555) < 0)) {
                                            // goto LABEL_459;
                                        }
                                        SetLongArrayRegion(v123, (int)v555, 1, v556.m256i_i64[0]);
                                        v554 = 8;
                                        v555 = v554;
                                        if (8 >= v554) {
                                            rF.b = v123;
                                            v212 = new ConcurrentHashMap();
                                            if (v212 != 0) {
                                                if (v212 == 0) {
                                                    // goto LABEL_517;
                                                }
                                                super.<init>();
                                                rF.c = v212;
                                                v554 = 24535;
                                                v556.m256i_i64[0] = 0xBC233B8859B7CAB;
                                                v555 = rF.a ^ 0xBC2444C748E84B9;
                                                if (((int)(NativeSupport.raw(21585, v560))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v218 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v220 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v220[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v220[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v220[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v227 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v589 = v218.findStatic();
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
                                                    v236 = new Class[2];
                                                    v236[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v236[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v243 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v245 = new Object[3];
                                                    v245[0] = v218;
                                                    v245[1] = "v";
                                                    v245[2] = v243;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v560 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v560 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v251 = NewGlobalRef(v560);
                                                    v560 = sub_46EF4360ED20(a1, 21585, v251);
                                                }
                                                v253 = new Object[2];
                                                v257 = Integer.valueOf();
                                                v253[0] = v257;
                                                v261 = Long.valueOf();
                                                v253[1] = v261;
                                                v265 = InternalUtil.invokeSpread();
                                                v554 = v265.intValue();
                                                rF.S = (int)v554;
                                                v554 = 10108;
                                                v556.m256i_i64[0] = 0x39D49F10D65D8403;
                                                v555 = rF.a ^ 0x39D4E8E427487C11;
                                                if (((int)(NativeSupport.raw(21588, v560))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v271 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v273 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v273[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v273[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v273[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v280 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v589 = v271.findStatic();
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
                                                    v289 = new Class[2];
                                                    v289[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v289[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v296 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v298 = new Object[3];
                                                    v298[0] = v271;
                                                    v298[1] = "v";
                                                    v298[2] = v296;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v560 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v560 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v304 = NewGlobalRef(v560);
                                                    v560 = sub_46EF4360ED20(a1, 21588, v304);
                                                }
                                                v306 = new Object[2];
                                                v310 = Integer.valueOf();
                                                v306[0] = v310;
                                                v314 = Long.valueOf();
                                                v306[1] = v314;
                                                v318 = InternalUtil.invokeSpread();
                                                v554 = v318.intValue();
                                                rF.F = (int)v554;
                                                v325 = new HashMap();
                                                if (v325 != 0) {
                                                    v556.m256i_i32[0] = 13;
                                                    if (v325 == 0) {
                                                        // goto LABEL_517;
                                                    }
                                                    super.<init>(v556);
                                                    rF.h = v325;
                                                    if (((int)(NativeSupport.raw(21594, v595))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v331 = NativeSupport.newString(stack);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v595 = v331.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v333 = NewGlobalRef(v595);
                                                        v330 = sub_46EF4360ED20(a1, 21594, v333);
                                                    }
                                                    if (Cipher.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Cipher.getInstance == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v554 = Cipher.getInstance(v330);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v555 = (int)(((int)(v554 >>> 32)) >>> 32);
                                                    v555 = 2;
                                                    if (((int)(NativeSupport.raw(21597, v594))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v339 = NativeSupport.newString(&4522052);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v594 = v339.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v341 = NewGlobalRef(v594);
                                                        v338 = sub_46EF4360ED20(a1, 21597, v341);
                                                    }
                                                    v556.m256i_i64[0] = v338;
                                                    if (SecretKeyFactory.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (SecretKeyFactory.getInstance == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v556.m256i_i64[0] = SecretKeyFactory.getInstance(v556);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v556.m256i_i32[2] = 8;
                                                    v345 = new byte[8];
                                                    v556.m256i_i64[1] = v345;
                                                    if (v345 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v556.m256i_i64[2] = v345;
                                                    v556.m256i_i32[6] = 0;
                                                    v557 = __PAIR64__((int)(v563 >>> 32), v586);
                                                    if ((v556.m256i_i32[6] >= v345.length) || (v556.m256i_i32[6] < 0)) {
                                                        // goto LABEL_459;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v345, v556.m256i_u32[6], 1, v557);
                                                    while (1) {
                                                        v562 = v587;
                                                        v556.m256i_i64[2] = v556.m256i_i64[1];
                                                        v561 = 1;
                                                        v556.m256i_i32[6] = 1;
                                                        v557 = (int)((byte)(((long)(v13 << 8)) >> 56));
                                                        if (v556.m256i_i64[1] == 0) {
                                                            // goto LABEL_517;
                                                        }
                                                        v361 = v556.m256i_i64[1].length;
                                                        if ((v556.m256i_i32[6] >= v361) || (v556.m256i_i32[6] < 0)) {
                                                            // goto LABEL_459;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v557);
                                                        v362 = v562 + 1;
                                                        if (((int)(v562 + 1)) >= 0x100) {
                                                            v649 = *v556.m256i_i8;
                                                            *v556.m256i_i8 = v649;
        }
                                                        v350 = v561 + 1;
                                                        v556.m256i_i32[4] = v561 + 1;
                                                        v556.m256i_i32[6] = 8;
                                                        v349 = 8 + 8;
                                                        v562 = 0;
                                                        if (v349 == 64) {
                                                            v556.m256i_i64[2] = new DESKeySpec();
                                                            if (v556.m256i_i64[2] != 0) {
                                                                *(v556.m256i_u64[2]) = *(v556.m256i_u64[1]);
                                                                v556.m256i_i64[1] = v556.m256i_i64[3];
                                                                v556.m256i_i64[2] = v556.m256i_i64[3];
                                                                v556.m256i_i64[3] = v556.m256i_i64[2];
                                                                if (v556.m256i_i64[2] == 0) {
                                                                    // goto LABEL_517;
                                                                }
                                                                super.<init>(v556.m256i_u64[3]);
                                                                if (v556.m256i_i64[0] == 0) {
                                                                    // goto LABEL_517;
                                                                }
                                                                v556.m256i_i64[0] = v556.m256i_i64[0].generateSecret(v556.m256i_u64[1]);
                                                                v374 = new IvParameterSpec();
                                                                v556.m256i_i64[1] = v374;
                                                                if (v374 != 0) {
                                                                    v556.m256i_i64[2] = v374;
                                                                    v556.m256i_i32[6] = 8;
                                                                    v556.m256i_i64[3] = new byte[8];
                                                                    if (v556.m256i_i64[3] != 0) {
                                                                        if (v556.m256i_i64[2] == 0) {
                                                                            // goto LABEL_517;
                                                                        }
                                                                        super.<init>(v556.m256i_u64[3]);
                                                                        if (v554 == 0) {
                                                                            // goto LABEL_517;
                                                                        }
                                                                        v554.init(v555);
                                                                        v554 = 2;
                                                                        v379 = new long[2];
                                                                        if (v379 != 0) {
                                                                            v554 = 0;
                                                                            if (((int)(NativeSupport.raw(21601, v593))) != 0) {
                                                                            } else {
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                v382 = NativeSupport.newString(stack);
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.intern == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v593 = v382.intern();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v384 = NewGlobalRef(v593);
                                                                                v381 = sub_46EF4360ED20(a1, 21601, v384);
                                                                            }
                                                                            v554 = sub_46EF4360F510(a1, v381);
                                                                            v589 = v554;
                                                                            v555 = 0;
                                                                            v556.m256i_i32[0] = 8;
                                                                            while (1) {
                                                                                v586 = 0;
                                                                                v565 = 8;
                                                                                if (self.substring == 0) {
                                                                                    break;
                                                                                }
                                                                                if (v381 == 0) {
                                                                                    // goto LABEL_517;
                                                                                }
                                                                                v554 = v381.substring(v555);
                                                                                if (NativeSupport.hasException()) {
                                                                                    break;
                                                                                }
                                                                                if (((int)(NativeSupport.raw(21602, v592))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    v397 = NativeSupport.newString(stack);
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v592 = v397.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v399 = NewGlobalRef(v592);
                                                                                    v396 = sub_46EF4360ED20(a1, 21602, v399);
                                                                                }
                                                                                if (self.getBytes == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v554 == 0) {
                                                                                    // goto LABEL_517;
                                                                                }
                                                                                v554 = v554.getBytes(v396);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v555 = v586;
                                                                                v556.m256i_i64[0] = v554;
                                                                                v556.m256i_i32[2] = 0;
                                                                                if (v554 == 0) {
                                                                                    // goto LABEL_517;
                                                                                }
                                                                                if (v556.m256i_i32[2] >= v554.length) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[2] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v403 = GetPrimitiveArrayCritical(v554, 0);
                                                                                v556.m256i_i32[0] = *(v403 + v556.m256i_i32[2]);
                                                                                ReleasePrimitiveArrayCritical(v554, v403, 2);
                                                                                v556.m256i_i64[0] = ((long)v556.m256i_u32[0]) << 56;
                                                                                v556.m256i_i64[1] = v554;
                                                                                v556.m256i_i32[4] = 1;
                                                                                if (v556.m256i_i32[4] >= v554.length) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v405 = GetPrimitiveArrayCritical(v554, 0);
                                                                                v556.m256i_i32[2] = *(v405 + v556.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v554, v405, 2);
                                                                                v556.m256i_i64[2] = 2;
                                                                                v556.m256i_i64[0] = ((long)v556.m256i_u8[8]) << 48;
                                                                                v556.m256i_i64[1] = v554;
                                                                                if (v556.m256i_i32[4] >= v554.length) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v407 = GetPrimitiveArrayCritical(v554, 0);
                                                                                v556.m256i_i32[2] = *(v407 + v556.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v554, v407, 2);
                                                                                v556.m256i_i64[2] = 3;
                                                                                v556.m256i_i64[0] = ((long)v556.m256i_u8[8]) << 40;
                                                                                v556.m256i_i64[1] = v554;
                                                                                if (v556.m256i_i32[4] >= v554.length) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v409 = GetPrimitiveArrayCritical(v554, 0);
                                                                                v556.m256i_i32[2] = *(v409 + v556.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v554, v409, 2);
                                                                                v556.m256i_i64[2] = 4;
                                                                                v556.m256i_i64[0] = ((long)v556.m256i_u8[8]) << 32;
                                                                                v556.m256i_i64[1] = v554;
                                                                                if (v556.m256i_i32[4] >= v554.length) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v411 = GetPrimitiveArrayCritical(v554, 0);
                                                                                v556.m256i_i32[2] = *(v411 + v556.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v554, v411, 2);
                                                                                v556.m256i_i64[2] = 5;
                                                                                v556.m256i_i64[0] = (int)(v556.m256i_i32[2] << 24);
                                                                                v556.m256i_i64[1] = v554;
                                                                                if (v556.m256i_i32[4] >= v554.length) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v413 = GetPrimitiveArrayCritical(v554, 0);
                                                                                v556.m256i_i32[2] = *(v413 + v556.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v554, v413, 2);
                                                                                v556.m256i_i64[2] = 6;
                                                                                v556.m256i_i64[0] = v556.m256i_u8[8] << 16;
                                                                                v556.m256i_i64[1] = v554;
                                                                                if (v556.m256i_i32[4] >= v554.length) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v415 = GetPrimitiveArrayCritical(v554, 0);
                                                                                v556.m256i_i32[2] = *(v415 + v556.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v554, v415, 2);
                                                                                v556.m256i_i64[2] = 7;
                                                                                v556.m256i_i64[0] = (int)(v556.m256i_i16[4] << 8);
                                                                                v556.m256i_i64[1] = v554;
                                                                                if ((v556.m256i_i32[4] >= v554.length) || (v556.m256i_i32[4] < 0)) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v417 = GetPrimitiveArrayCritical(v554, 0);
                                                                                v556.m256i_i32[2] = *(v417 + v556.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v554, v417, 2);
                                                                                v556.m256i_i64[0] = v556.m256i_u8[8];
                                                                                v556.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v556.m256i_u64[1]) = *v556.m256i_i8;
                                                                                v556.m256i_i64[0] = v556.m256i_i64[2];
                                                                                v556.m256i_i32[2] = 8;
                                                                                v419 = new byte[8];
                                                                                v556.m256i_i64[1] = v419;
                                                                                if (v419 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v556.m256i_i64[2] = v419;
                                                                                v556.m256i_i32[6] = 0;
                                                                                v557 = (int)(SHIBYTE(v556.m256i_u64[1]));
                                                                                if (v556.m256i_i32[6] >= v419.length) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v419, v556.m256i_u32[6], 1, v557);
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v556.m256i_i32[6] = 1;
                                                                                v557 = (int)(SBYTE6(v556.m256i_u64[1]));
                                                                                v423 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[6] >= v423) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v557);
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v556.m256i_i32[6] = 2;
                                                                                v557 = (int)(SBYTE5(v556.m256i_u64[1]));
                                                                                v425 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[6] >= v425) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v557);
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v556.m256i_i32[6] = 3;
                                                                                v427 = (int)(v556.m256i_u64[1] >>> 32);
                                                                                v427 = SBYTE4(v556.m256i_u64[1]);
                                                                                v428 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[6] >= v428) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v427);
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v556.m256i_i32[6] = 4;
                                                                                v430 = v556.m256i_u64[1] >> 24;
                                                                                v430 = SBYTE3(v556.m256i_u64[1]);
                                                                                v431 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[6] >= v431) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v430);
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v556.m256i_i32[6] = 5;
                                                                                v433 = v556.m256i_u64[1] >> 16;
                                                                                v433 = SBYTE2(v556.m256i_u64[1]);
                                                                                v434 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[6] >= v434) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v433);
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v556.m256i_i32[6] = 6;
                                                                                v436 = v556.m256i_u64[1] >> 8;
                                                                                v436 = SBYTE1(v556.m256i_u64[1]);
                                                                                v437 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[6] >= v437) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v436);
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v556.m256i_i32[6] = 7;
                                                                                v557 = (int)(((int)(v556.m256i_u64[1] >>> 32)) >>> 32);
                                                                                v557 = (byte)v556.m256i_u64[1];
                                                                                v439 = v556.m256i_i64[1].length;
                                                                                if ((v556.m256i_i32[6] >= v439) || (v556.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v556.m256i_i64[1], v556.m256i_u32[6], 1, v557);
                                                                                v556.m256i_i64[1] = v554;
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                if (Cipher.class == 0) {
                                                                                    break;
                                                                                }
                                                                                if (self.doFinal == 0) {
                                                                                    break;
                                                                                }
                                                                                if (v556.m256i_i64[1] == 0) {
                                                                                    // goto LABEL_517;
                                                                                }
                                                                                v556.m256i_i64[1] = v556.m256i_i64[1].doFinal(v556.m256i_u64[2]);
                                                                                if (NativeSupport.hasException()) {
                                                                                    break;
                                                                                }
                                                                                v556.m256i_i32[4] = 0;
                                                                                if (v556.m256i_i64[1] == 0) {
                                                                                    // goto LABEL_517;
                                                                                }
                                                                                v443 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[4] >= v443) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v444 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                                                                v556.m256i_i32[2] = *(v444 + v556.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v444, 2);
                                                                                v556.m256i_i64[1] = ((long)v556.m256i_u32[2]) << 56;
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v556.m256i_i32[6] = 1;
                                                                                v445 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[6] >= v445) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v446 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                                                                v556.m256i_i32[4] = *(v446 + v556.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v446, 2);
                                                                                v556.m256i_i64[3] = 2;
                                                                                v556.m256i_i64[1] = ((long)v556.m256i_u8[16]) << 48;
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v447 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[6] >= v447) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v448 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                                                                v556.m256i_i32[4] = *(v448 + v556.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v448, 2);
                                                                                v556.m256i_i64[3] = 3;
                                                                                v556.m256i_i64[1] = ((long)v556.m256i_u8[16]) << 40;
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v449 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[6] >= v449) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v450 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                                                                v556.m256i_i32[4] = *(v450 + v556.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v450, 2);
                                                                                v556.m256i_i64[3] = 4;
                                                                                v556.m256i_i64[1] = ((long)v556.m256i_u8[16]) << 32;
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v451 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[6] >= v451) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v452 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                                                                v556.m256i_i32[4] = *(v452 + v556.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v452, 2);
                                                                                v556.m256i_i64[3] = 5;
                                                                                v556.m256i_i64[1] = (int)(v556.m256i_i32[4] << 24);
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v453 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[6] >= v453) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v454 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                                                                v556.m256i_i32[4] = *(v454 + v556.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v454, 2);
                                                                                v556.m256i_i64[3] = 6;
                                                                                v556.m256i_i64[1] = v556.m256i_u8[16] << 16;
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v455 = v556.m256i_i64[1].length;
                                                                                if (v556.m256i_i32[6] >= v455) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                if (v556.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v456 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                                                                v556.m256i_i32[4] = *(v456 + v556.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v456, 2);
                                                                                v556.m256i_i64[3] = 7;
                                                                                v556.m256i_i64[1] = (int)(v556.m256i_i16[8] << 8);
                                                                                v556.m256i_i64[2] = v556.m256i_i64[1];
                                                                                v457 = v556.m256i_i64[1].length;
                                                                                if ((v556.m256i_i32[6] >= v457) || (v556.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                v458 = GetPrimitiveArrayCritical(v556.m256i_i64[1], 0);
                                                                                v556.m256i_i32[4] = *(v458 + v556.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v556.m256i_i64[1], v458, 2);
                                                                                v556.m256i_i64[3] = 255;
                                                                                v556.m256i_i64[1] = v556.m256i_u8[16];
                                                                                *(v556.m256i_u64[1]) = *v556.m256i_i8;
                                                                                v556.m256i_i64[0] = v556.m256i_i64[2];
                                                                                if (v562 < 0xFF) {
                                                                                    v468 = v562 + 1;
        }
                                                                                if (v379 == 0) {
                                                                                    // goto LABEL_517;
                                                                                }
                                                                                if ((((int)v555) >= v379.length) || (((int)v555) < 0)) {
                                                                                    // goto LABEL_459;
                                                                                }
                                                                                SetLongArrayRegion(v379, (int)v555, 1, v556.m256i_i64[0]);
                                                                                v554 = v565;
                                                                                v555 = v589;
                                                                                if (((int)v565) >= ((int)v589)) {
                                                                                    rF.f = v379;
                                                                                    v488 = new ConcurrentHashMap();
                                                                                    if (v488 != 0) {
                                                                                        if (v488 == 0) {
                                                                                            // goto LABEL_517;
                                                                                        }
                                                                                        super.<init>();
                                                                                        rF.g = v488;
                                                                                        v554 = 5706;
                                                                                        v556.m256i_i64[0] = 0x1B7863CF50FC10EE;
                                                                                        v555 = rF.a ^ 0x1B78143BA1E9E8FC;
                                                                                        if (((int)(NativeSupport.raw(21608, v560))) == 0) {
                                                                                            if (Object.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (lookup == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v494 = Object.lookup();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            // goto LABEL_4;
                                                                                            if (Class.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v496 = new Class[3];
                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v496[0] = MethodHandles.Lookup.class;
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v496[1] = String.class;
                                                                                            if (MethodType.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v496[2] = MethodType.class;
                                                                                            if (MethodType.methodType == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v503 = MethodType.methodType();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.findStatic == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v494.findStatic();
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
                                                                                            v511 = new Class[2];
                                                                                            if (Integer.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Integer.TYPE == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v511[0] = Integer.TYPE;
                                                                                            if (Long.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Long.TYPE == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v511[1] = Long.TYPE;
                                                                                            if (MethodType.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v521 = MethodType.methodType();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Object.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v523 = new Object[3];
                                                                                            v523[0] = v494;
                                                                                            v523[1] = "v";
                                                                                            v523[2] = v521;
                                                                                            if (InternalUtil.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v560 = InternalUtil.invokeMethodHandle();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v560 = InternalUtil.spreadOf();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v529 = NewGlobalRef(v560);
                                                                                            v560 = sub_46EF4360ED20(a1, 21608, v529);
                                                                                        }
                                                                                        v531 = new Object[2];
                                                                                        v535 = Integer.valueOf();
                                                                                        v531[0] = v535;
                                                                                        v539 = Long.valueOf();
                                                                                        v531[1] = v539;
                                                                                        v543 = InternalUtil.invokeSpread();
                                                                                        v554 = v543.longValue();
                                                                                        rF.v = v554;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (0 == 255) {
                                                                                } else {
                                                                                    v476 = 0 + 1;
                                                                                }
                                                                                v588 = v476;
                                                                                v555 = v565;
                                                                                v479 = v565 + 8;
                                                                                v556.m256i_i32[0] = v565 + 8;
                                                                                v392 = v586 + 1;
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
                                        if (((int)v123) == 255) {
                                        } else {
                                            v108 = v123 + 1;
                                        }
                                        v555 = 8;
                                        v206 = 8 + 8;
                                        v556.m256i_i32[0] = v206;
                                        v130 = v589 + 1;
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
            // label LABEL_517:
            // label LABEL_518:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
