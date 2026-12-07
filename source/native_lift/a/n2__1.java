package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/n2
public class n2 {

    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public n2() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3cef3f60  (()La/le;)
    // lift confidence: low
    public le B() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v24;
            long v28;
            long v32;
            long v36;
            long v41;
            long v43;
            long v47;
            long v51;
            long v55;
            long v97;
            long v103;
            long v105;
            long v108;
            long v112;
            long v114;
            long v120;
            long v122;
            long v127;
            long v130;
            long v132;
            long v138;
            long v140;
            long v146;
            long v147;
            long v151;
            long v154;
            long v156;
            long v163;
            long v171;
            long v183;
            long v185;
            long v191;
            long v193;
            long v197;
            long v202;
            long v203;
            long v208;
            long v210;
            long v217;
            long v225;
            long v231;
            long v234;
            long v236;
            long v242;
            long v244;
            long v245;
            long v248;
            long v249;
            long v251;
            long v258;
            long v263;
            long v267;
            long v271;
            long v273;
            long v275;
            long v281;
            long v283;
            long v285;
            long v292;
            long v297;
            long v301;
            long v305;
            long v307;
            long v309;
            long v315;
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
            long v351;
            long v352;
            long v357;
            long v359;
            long v362;
            long v363;
            long v367;
            long v372;
            long v373;
            long v377;
            long v378;
            long v381;
            long v383;
            long v390;
            long v395;
            long v404;
            long v406;
            long v412;
            long v414;
            long v417;
            long v423;
            long v429;
            long v430;
            long v431;
            long v438;
            long v439;
            long v440;
            long v442;
            long v443;
            long v445;

        v8 = n2.a ^ 0x2A2D85B0E9FC;
        v440.m256i_i64[0] = 0x7C32EE450BA5;
        if (((int)(NativeSupport.raw(28600, v442))) == 0) {
            v208 = Object.lookup();
            return null;
            v210 = new Class[3];
            v210[0] = MethodHandles.Lookup.class;
            v210[1] = String.class;
            v210[2] = MethodType.class;
            v217 = MethodType.methodType();
            v208.findStatic();
            v225 = new Class[2];
            v231 = GetStaticObjectField(Long.class);
            v225[0] = v231;
            v225[1] = Long.TYPE;
            v234 = MethodType.methodType();
            v236 = new Object[3];
            v236[0] = v208;
            v236[1] = "\u00ca";
            v236[2] = v234;
            v442 = InternalUtil.invokeMethodHandle();
            v442 = InternalUtil.spreadOf();
            v242 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 28600, v242);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v438 = (int)(v20.booleanValue());
        v443 = v438;
        v438 = 25534;
        v440.m256i_i64[0] = v8;
        v439 = n2.a ^ 0x18B69D6F8DDC88C;
        if (((int)(NativeSupport.raw(28602, v442))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_271;
            }
            if (lookup == 0) {
                // goto LABEL_271;
            }
            v244 = Object.lookup();
            // goto LABEL_271;
            v97 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v251 = NativeSupport.raw(a1, 3, Class.class, 0);
            v97 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v251, 0, MethodHandles.Lookup.class);
            v97 = env;
            if (String.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v251, 1, String.class);
            v97 = env;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v251, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_271;
            }
            v258 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            // goto LABEL_271;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_271;
            }
            v114 = env;
            if (self.findStatic == 0) {
                // goto LABEL_332;
            }
            v429 = NativeSupport.raw(a1, "a");
            v445 = v244.findStatic();
            // goto LABEL_271;
            v97 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v263 = NativeSupport.raw(a1, 2, Class.class, 0, v429, v258);
            if (Integer.class == 0) {
                // goto LABEL_271;
            }
            v120 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_443;
            }
            v267 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v263[0] = v267;
            if (Long.class == 0) {
                // goto LABEL_271;
            }
            v120 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_443;
            }
            v271 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v263[1] = v271;
            if (MethodType.class == 0) {
                // goto LABEL_271;
            }
            v273 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            v97 = env;
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            v275 = NativeSupport.raw(a1, 3, Object.class, 0, v263);
            v275[0] = v244;
            v275[1] = "o";
            v275[2] = v273;
            if (InternalUtil.class == 0) {
                // goto LABEL_271;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_271;
            }
            v442 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_271;
            }
            v442 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            v281 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 28602, v281);
        }
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_275;
        }
        v24 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_335;
        }
        if (Integer.class == 0) {
            // goto LABEL_335;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_335;
        }
        v28 = Integer.valueOf();
        v24[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_335;
        }
        v32 = Long.valueOf();
        v24[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_335;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_335;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_335;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (QX.class == 0) {
            // goto LABEL_335;
        }
        if (QX.class == 0) {
            // goto LABEL_335;
        }
        v23 = env;
        if (QX.E == 0) {
            // goto LABEL_275;
        }
        v438 = NativeSupport.raw(a1, QX.class, QX.E, v36);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v439 = 1;
        if (String.class == 0) {
            // goto LABEL_335;
        }
        v41 = new String[(int)v439];
        if (v41 == 0) {
            // goto LABEL_335;
        }
        v440.m256i_i64[0] = v41;
        v440.m256i_i32[2] = 0;
        v440.m256i_i32[4] = 19048;
        v440.m256i_i64[3] = n2.a ^ 0xA21E4AF98C7E158;
        if (((int)(NativeSupport.raw(28604, v442))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_271;
            }
            if (lookup == 0) {
                // goto LABEL_271;
            }
            v283 = Object.lookup();
            // goto LABEL_271;
            v97 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v285 = NativeSupport.raw(a1, 3, Class.class, 0);
            v97 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v285, 0, MethodHandles.Lookup.class);
            v97 = env;
            if (String.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v285, 1, String.class);
            v97 = env;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v285, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_271;
            }
            v292 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            // goto LABEL_271;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_271;
            }
            v114 = env;
            if (self.findStatic == 0) {
                // goto LABEL_332;
            }
            v430 = NativeSupport.raw(a1, "a");
            v445 = v283.findStatic();
            // goto LABEL_271;
            v97 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v297 = NativeSupport.raw(a1, 2, Class.class, 0, v430, v292);
            if (Integer.class == 0) {
                // goto LABEL_271;
            }
            v120 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_443;
            }
            v301 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v297[0] = v301;
            if (Long.class == 0) {
                // goto LABEL_271;
            }
            v120 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_443;
            }
            v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v297[1] = v305;
            if (MethodType.class == 0) {
                // goto LABEL_271;
            }
            v307 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            v97 = env;
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            v309 = NativeSupport.raw(a1, 3, Object.class, 0, v297);
            v309[0] = v283;
            v309[1] = "o";
            v309[2] = v307;
            if (InternalUtil.class == 0) {
                // goto LABEL_271;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_271;
            }
            v442 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_271;
            }
            v442 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            v315 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 28604, v315);
        }
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_275;
        }
        v43 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_335;
        }
        if (Integer.class == 0) {
            // goto LABEL_335;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_335;
        }
        v47 = Integer.valueOf();
        v43[0] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_335;
        }
        v51 = Long.valueOf();
        v43[1] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_335;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_335;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_335;
        }
        v55 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i64[2] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i64[0][v440.m256i_u32[2]] = v440.m256i_i64[2];
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (QX.class == 0) {
            // goto LABEL_335;
        }
        if (self.o == 0) {
            // goto LABEL_335;
        }
        if (v438 == 0) {
            // goto LABEL_333;
        }
        v438 = v438.o(v41);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (self.b == 0) {
            // goto LABEL_335;
        }
        if (v438 == 0) {
            // goto LABEL_333;
        }
        v438 = v438.b();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i64[0] = n2.a ^ 0x479AA70E1656;
        v440.m256i_i32[2] = 1;
        if (Object.class == 0) {
            // goto LABEL_335;
        }
        v440.m256i_i64[1] = new Object[v440.m256i_u32[2]];
        if (v440.m256i_i64[1] == 0) {
            // goto LABEL_335;
        }
        *(v440.m256i_u64[1]) = *v440.m256i_i8;
        v440.m256i_i64[0] = v440.m256i_i64[2];
        *(v440.m256i_u64[2]) = *(v440.m256i_u64[1]);
        v440.m256i_i64[1] = v440.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        v23 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_275;
        }
        v440.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v440.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i32[6] = 0;
        v440.m256i_i64[2] = v440.m256i_i64[3];
        v440.m256i_i64[3] = v440.m256i_i64[2];
        v440.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (n2.class == 0) {
            // goto LABEL_335;
        }
        if (self.f == 0) {
            // goto LABEL_335;
        }
        if (self == 0) {
            // goto LABEL_333;
        }
        v439 = self.f(v440);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (QX.class == 0) {
            // goto LABEL_335;
        }
        if (self.M == 0) {
            // goto LABEL_335;
        }
        if (v438 == 0) {
            // goto LABEL_333;
        }
        v438 = v438.M(v439);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i64[0] = n2.a ^ 0x4FF88A8CE186;
        v440.m256i_i32[2] = 1;
        if (Object.class == 0) {
            // goto LABEL_335;
        }
        v440.m256i_i64[1] = new Object[v440.m256i_u32[2]];
        if (v440.m256i_i64[1] == 0) {
            // goto LABEL_335;
        }
        *(v440.m256i_u64[1]) = *v440.m256i_i8;
        v440.m256i_i64[0] = v440.m256i_i64[2];
        *(v440.m256i_u64[2]) = *(v440.m256i_u64[1]);
        v440.m256i_i64[1] = v440.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        v23 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_275;
        }
        v440.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v440.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i32[6] = 0;
        v440.m256i_i64[2] = v440.m256i_i64[3];
        v440.m256i_i64[3] = v440.m256i_i64[2];
        v440.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (n2.class == 0) {
            // goto LABEL_335;
        }
        if (self.D == 0) {
            // goto LABEL_335;
        }
        if (self == 0) {
            // goto LABEL_333;
        }
        v439 = self.D(v440);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (QX.class == 0) {
            // goto LABEL_335;
        }
        if (self.M == 0) {
            // goto LABEL_335;
        }
        if (v438 == 0) {
            // goto LABEL_333;
        }
        v438 = v438.M(v439);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i64[0] = n2.a ^ 0x561F6BF5E259;
        v440.m256i_i32[2] = 1;
        if (Object.class == 0) {
            // goto LABEL_335;
        }
        v440.m256i_i64[1] = new Object[v440.m256i_u32[2]];
        if (v440.m256i_i64[1] == 0) {
            // goto LABEL_335;
        }
        *(v440.m256i_u64[1]) = *v440.m256i_i8;
        v440.m256i_i64[0] = v440.m256i_i64[2];
        *(v440.m256i_u64[2]) = *(v440.m256i_u64[1]);
        v440.m256i_i64[1] = v440.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        v23 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_275;
        }
        v440.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v440.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i32[6] = 0;
        v440.m256i_i64[2] = v440.m256i_i64[3];
        v440.m256i_i64[3] = v440.m256i_i64[2];
        v440.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (n2.class == 0) {
            // goto LABEL_335;
        }
        if (self.Q == 0) {
            // goto LABEL_335;
        }
        if (self == 0) {
            // goto LABEL_333;
        }
        v439 = self.Q(v440);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (QX.class == 0) {
            // goto LABEL_335;
        }
        if (self.M == 0) {
            // goto LABEL_335;
        }
        if (v438 == 0) {
            // goto LABEL_333;
        }
        v438 = v438.M(v439);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i64[0] = n2.a ^ 0x558294E7D017;
        v440.m256i_i32[2] = 1;
        if (Object.class == 0) {
            // goto LABEL_335;
        }
        v440.m256i_i64[1] = new Object[v440.m256i_u32[2]];
        if (v440.m256i_i64[1] == 0) {
            // goto LABEL_335;
        }
        *(v440.m256i_u64[1]) = *v440.m256i_i8;
        v440.m256i_i64[0] = v440.m256i_i64[2];
        *(v440.m256i_u64[2]) = *(v440.m256i_u64[1]);
        v440.m256i_i64[1] = v440.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        v23 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_275;
        }
        v440.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v440.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i32[6] = 0;
        v440.m256i_i64[2] = v440.m256i_i64[3];
        v440.m256i_i64[3] = v440.m256i_i64[2];
        v440.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        // label LABEL_335:
        v249 = NativeSupport.exceptionOccurred();
        // goto LABEL_336;
        if (self == 0) {
            // goto LABEL_333;
        }
        v439 = self.method(v440);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (QX.class == 0) {
            // goto LABEL_335;
        }
        if (self.M == 0) {
            // goto LABEL_335;
        }
        if (v438 == 0) {
            // label LABEL_333:
            v120 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_446:
                v249 = NativeSupport.raw(a1);
                // goto LABEL_336;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_335;
        }
        v438 = v438.M(v439);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i64[0] = n2.a ^ 0x1099E2C29A7A;
        v440.m256i_i32[2] = 1;
        if (Object.class == 0) {
            // goto LABEL_335;
        }
        v440.m256i_i64[1] = new Object[v440.m256i_u32[2]];
        if (v440.m256i_i64[1] == 0) {
            // goto LABEL_335;
        }
        *(v440.m256i_u64[1]) = *v440.m256i_i8;
        v440.m256i_i64[0] = v440.m256i_i64[2];
        *(v440.m256i_u64[2]) = *(v440.m256i_u64[1]);
        v440.m256i_i64[1] = v440.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        if (Long.class == 0) {
            // goto LABEL_335;
        }
        v23 = env;
        if (Long.valueOf == 0) {
            // label LABEL_275:
            v249 = NativeSupport.raw(a1);
            // label LABEL_336:
            v248 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_392;
            }
            if ((NativeSupport.raw(a1, v249, IllegalArgumentException.class)) == 0) {
                // goto LABEL_393;
            }
            // goto LABEL_339;
        }
        v440.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v440.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i32[6] = 0;
        v440.m256i_i64[2] = v440.m256i_i64[3];
        v440.m256i_i64[3] = v440.m256i_i64[2];
        v440.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (n2.class == 0) {
            // goto LABEL_335;
        }
        if (self.J == 0) {
            // goto LABEL_335;
        }
        if (self == 0) {
            // goto LABEL_333;
        }
        v439 = self.J(v440);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (QX.class == 0) {
            // goto LABEL_335;
        }
        if (self.M == 0) {
            // goto LABEL_335;
        }
        if (v249 == 0) {
            v120 = env;
            // label LABEL_445:
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_271;
            // goto LABEL_446;
        }
        v438 = v249.M(v439);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i64[0] = n2.a ^ 0x42317011D5C6;
        v440.m256i_i32[2] = 1;
        if (Object.class == 0) {
            // goto LABEL_271;
        }
        v440.m256i_i64[1] = new Object[v440.m256i_u32[2]];
        if (v440.m256i_i64[1] == 0) {
            // goto LABEL_271;
        }
        *(v440.m256i_u64[1]) = *v440.m256i_i8;
        v440.m256i_i64[0] = v440.m256i_i64[2];
        *(v440.m256i_u64[2]) = *(v440.m256i_u64[1]);
        v440.m256i_i64[1] = v440.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_271;
        }
        if (Long.class == 0) {
            // goto LABEL_271;
        }
        v97 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_331;
        }
        v440.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v440.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i32[6] = 0;
        v440.m256i_i64[2] = v440.m256i_i64[3];
        v440.m256i_i64[3] = v440.m256i_i64[2];
        v440.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (n2.class == 0) {
            // goto LABEL_271;
        }
        if (self.m == 0) {
            // goto LABEL_271;
        }
        if (self == 0) {
            // goto LABEL_442;
        }
        v439 = self.m(v440);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (QX.class == 0) {
            // goto LABEL_271;
        }
        if (self.M == 0) {
            // goto LABEL_271;
        }
        if (v438 == 0) {
            // goto LABEL_442;
        }
        v438 = v438.M(v439);
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (self.t == 0) {
            // goto LABEL_271;
        }
        if (v438 == 0) {
            // label LABEL_442:
            v120 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_443;
            }
            // goto LABEL_445;
        }
        v438 = v438.t();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v440.m256i_i64[0] = v8;
        if (((int)(NativeSupport.raw(28610, v442))) != 0) {
            // goto LABEL_183;
        }
        if (Object.class == 0) {
            // goto LABEL_271;
        }
        if (lookup == 0) {
            // goto LABEL_271;
        }
        v103 = Object.lookup();
        // goto LABEL_271;
        v97 = env;
        if (Class.class == 0) {
            // goto LABEL_331;
        }
        v105 = NativeSupport.raw(a1, 3, Class.class, 0);
        v97 = env;
        // label LABEL_331:
        v245 = NativeSupport.raw(a1);
        // goto LABEL_272;
        NativeSupport.raw(a1, v105, 2, v108);
        if (methodType == 0) {
            // goto LABEL_271;
        }
        v112 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        // goto LABEL_271;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_271;
        }
        v114 = env;
        if (self.findStatic == 0) {
            // label LABEL_332:
            v245 = NativeSupport.raw(a1);
            // goto LABEL_272;
        }
        NativeSupport.raw(a1, "c");
        v103.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (Boolean.class == 0) {
            // goto LABEL_271;
        }
        v120 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_443:
            v245 = NativeSupport.raw(a1);
            // goto LABEL_272;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v97 = env;
        if (Class.class == 0) {
            // goto LABEL_331;
        }
        v122 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_271:
            v245 = NativeSupport.exceptionOccurred();
            // label LABEL_272:
            v248 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_392;
            }
            if ((NativeSupport.raw(a1, v245, IllegalArgumentException.class)) == 0) {
                // goto LABEL_393;
            }
            // label LABEL_339:
            v440.m256i_i64[0] = v8;
            if (((int)(NativeSupport.raw(28623, v442))) != 0) {
                // goto LABEL_340;
            }
            if (Object.class == 0) {
                // goto LABEL_356;
            }
            if (lookup == 0) {
                // goto LABEL_356;
            }
            v334 = Object.lookup();
            // goto LABEL_356;
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_376;
            }
            v337 = NativeSupport.raw(a1, 3, Class.class, 0);
            v320 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v337, 0, MethodHandles.Lookup.class);
            v320 = env;
            if (String.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v337, 1, String.class);
            v320 = env;
            if (MethodType.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v337, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_356;
            }
            v344 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            // goto LABEL_356;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_356;
            }
            v346 = env;
            if (self.findStatic == 0) {
                v335 = NativeSupport.raw(a1);
                // goto LABEL_377;
            }
            v431 = NativeSupport.raw(a1, "c");
            v334.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            if (IllegalArgumentException.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_393;
            }
            v351 = env;
            v352 = NativeSupport.raw(a1, 3, Class.class, 0, v431, v344);
            v351 = env;
            NativeSupport.raw(a1, v352, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_375;
            }
            v357 = env;
            if (Long.TYPE == 0) {
                v363 = NativeSupport.raw(a1);
                // goto LABEL_439;
            }
            v359 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v352[1] = v359;
            v352[2] = Long.TYPE;
            // label LABEL_375:
            // label LABEL_439:
            if ((v363 instanceof IllegalArgumentException) == 0) {
                v378 = env;
                // goto LABEL_394;
            }
            // goto LABEL_380;
            v351 = env;
            v417 = NativeSupport.raw(a1, 3, Object.class, 0, v352);
            v417[0] = v334;
            v417[1] = "\u00ca";
            v417[2] = v362;
            v442 = InternalUtil.invokeMethodHandle();
            v442 = InternalUtil.spreadOf();
            v423 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 28623, v423);
            // label LABEL_340:
            v320 = env;
            v321 = NativeSupport.raw(a1, 3, Object.class, 0);
            v321[0] = v363;
            if (Long.class == 0) {
                // goto LABEL_356;
            }
            if (Long.class == 0) {
                // goto LABEL_356;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_356;
            }
            v327 = Long.valueOf();
            v321[1] = v327;
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            v328 = Long.valueOf();
            v321[2] = v328;
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_356;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_356;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_356;
            }
            v332 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            if (v332 != 0) {
                Throw();
                // label LABEL_356:
                v335 = NativeSupport.exceptionOccurred();
                // goto LABEL_377;
            }
            v414 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_356;
            v335 = NativeSupport.raw(a1);
            // label LABEL_377:
            v248 = env;
            if ((NativeSupport.raw(a1, v335, IllegalArgumentException.class)) != 0) {
                // label LABEL_380:
                v440.m256i_i64[0] = v8;
                if (((int)(NativeSupport.raw(28627, v442))) == 0) {
                    v381 = Object.lookup();
                    return null;
                    v383 = new Class[3];
                    v383[0] = MethodHandles.Lookup.class;
                    v383[1] = String.class;
                    v383[2] = MethodType.class;
                    v390 = MethodType.methodType();
                    return null;
                    v381.findStatic();
                    return null;
                    v395 = new Class[3];
                    v395[0] = Object.class;
                    v395[1] = Long.TYPE;
                    v395[2] = Long.TYPE;
                    v404 = MethodType.methodType();
                    v406 = new Object[3];
                    v406[0] = v381;
                    v406[1] = "\u00ca";
                    v406[2] = v404;
                    v442 = InternalUtil.invokeMethodHandle();
                    v442 = InternalUtil.spreadOf();
                    v412 = NewGlobalRef(v442);
                    v442 = sub_46EF4360ED20(a1, 28627, v412);
                }
                v367 = new Object[3];
                v367[0] = v335;
                v372 = Long.valueOf();
                v367[1] = v372;
                v373 = Long.valueOf();
                v367[2] = v373;
                v377 = InternalUtil.invokeSpread();
                if (v377 == 0) {
                    return null;
                }
                v378 = env;
                // label LABEL_394:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_393:
            v378 = env;
            // goto LABEL_394;
            // label LABEL_392:
            NativeSupport.raw(a1);
            // goto LABEL_393;
            // label LABEL_376:
            v335 = NativeSupport.raw(a1);
            // goto LABEL_377;
            // goto LABEL_375;
            v363 = NativeSupport.raw(a1);
            // goto LABEL_439;
        }
        v120 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_443;
        }
        v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v122[0] = v127;
        v122[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_271;
        }
        v130 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v97 = env;
        if (Object.class == 0) {
            // goto LABEL_331;
        }
        v132 = NativeSupport.raw(a1, 3, Object.class, 0, v122, v112);
        v132[0] = v103;
        v132[1] = "\u00ca";
        v132[2] = v130;
        if (InternalUtil.class == 0) {
            // goto LABEL_271;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_271;
        }
        v442 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_271;
        }
        v442 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v138 = NewGlobalRef(v442);
        v442 = sub_46EF4360ED20(a1, 28610, v138);
        // label LABEL_183:
        v97 = env;
        if (Object.class == 0) {
            // goto LABEL_331;
        }
        v140 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_271;
        }
        if (Long.class == 0) {
            // goto LABEL_271;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_271;
        }
        v146 = Long.valueOf();
        v140[0] = v146;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v147 = Long.valueOf();
        v140[1] = v147;
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_271;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_271;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_271;
        }
        v151 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (Boolean.class == 0) {
            // goto LABEL_271;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_271;
        }
        v439 = (int)(v151.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (((int)v439) != 0) {
            return null;
        }
        v439 = IllegalArgumentException.class == 0;
        v440.m256i_i64[0] = 0x8E1ED4A3C0673CEC;
        v440.m256i_i64[1] = v8;
        if (((int)(NativeSupport.raw(28628, v442))) == 0) {
            v154 = Object.lookup();
            return null;
            v156 = new Class[3];
            v156[0] = MethodHandles.Lookup.class;
            v156[1] = String.class;
            v156[2] = MethodType.class;
            v163 = MethodType.methodType();
            return null;
            v154.findStatic();
            v171 = new Class[3];
            v171[0] = Boolean.TYPE;
            v171[1] = Long.TYPE;
            v171[2] = Long.TYPE;
            v183 = MethodType.methodType();
            v185 = new Object[3];
            v185[0] = v154;
            v185[1] = "\u00ca";
            v185[2] = v183;
            v442 = InternalUtil.invokeMethodHandle();
            v442 = InternalUtil.spreadOf();
            v191 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 28628, v191);
        }
        v193 = new Object[3];
        v197 = Boolean.valueOf();
        v193[0] = v197;
        v202 = Long.valueOf();
        v193[1] = v202;
        v203 = Long.valueOf();
        v193[2] = v203;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3cef9960  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le f(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v20;
            long v24;
            long v28;
            long v33;
            long v37;
            long v41;
            long v46;
            long v50;
            long v55;
            long v58;
            long v65;
            long v70;
            long v80;
            long v82;
            long v88;
            long v90;
            long v92;
            long v99;
            long v104;
            long v114;
            long v116;
            long v122;
            long v124;
            long v129;
            long v131;
            long v142;
            long v145;
            long v147;
            long v149;
            long v152;
            long v160;
            long v165;
            long v170;
            long v174;
            long v176;
            long v181;
            long v183;
            long v184;
            long v186;
            long v188;
            long v193;
            long v195;
            long v206;
            long v209;
            long v211;
            long v213;
            long v216;
            long v224;
            long v228;
            long v233;
            long v237;
            long v238;
            long v240;
            long v245;
            long v247;
            long v258;
            long v262;
            long v264;
            long v267;
            long v275;
            long v281;
            long v286;
            long v290;
            long v294;
            long v296;
            long v298;
            long v300;
            long v305;
            long v307;
            long v319;
            long v323;
            long v325;
            long v327;
            long v329;
            long v337;
            long v343;
            long v347;
            long v351;
            long v355;
            long v363;
            long v375;
            long v383;
            long v388;
            long v390;
            long v392;
            long v400;
            long v406;
            long v412;
            long v416;
            long v417;
            long v420;
            long v422;
            long v426;
            long v430;
            long v436;
            long v438;
            long v439;
            long v441;
            long v442;
            long v444;
            long v445;
            long v447;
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
            long v472;
            long v473;
            long v474;
            long v475;
            long v476;

        v466 = 0;
        if (arg0 == 0) {
            // goto LABEL_391;
        }
        if (arg0.length <= 0) {
            // goto LABEL_392;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_392;
        }
        if (arg0[0] == 0) {
            // goto LABEL_391;
        }
        v465 = arg0[0].longValue();
        v14 = n2.a ^ v465;
        v464 = (int)(((n2.a ^ ((long)v465)) >> 32) >>> 32);
        v464 = 10480;
        v465 = v14 ^ 0xA3409071914F27B;
        if (((int)(NativeSupport.raw(28603, v457))) == 0) {
            v55 = Object.lookup();
            return null;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            v55.findStatic();
            return null;
            v70 = new Class[2];
            v70[0] = Integer.TYPE;
            v70[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v55;
            v82[1] = "o";
            v82[2] = v80;
            v457 = InternalUtil.invokeMethodHandle();
            v457 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 28603, v88);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v464 = QX.E(v28);
        v465 = 9058;
        v466 = v14 ^ 0x1AE4209FA1DBF9F6;
        if (((int)(NativeSupport.raw(28605, v457))) == 0) {
            v90 = Object.lookup();
            return null;
            v92 = new Class[3];
            v92[0] = MethodHandles.Lookup.class;
            v92[1] = String.class;
            v92[2] = MethodType.class;
            v99 = MethodType.methodType();
            return null;
            v90.findStatic();
            return null;
            v104 = new Class[2];
            v104[0] = Integer.TYPE;
            v104[1] = Long.TYPE;
            v114 = MethodType.methodType();
            v116 = new Object[3];
            v116[0] = v90;
            v116[1] = "o";
            v116[2] = v114;
            v457 = InternalUtil.invokeMethodHandle();
            v457 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 28605, v122);
        }
        v33 = new Object[2];
        v37 = Integer.valueOf();
        v33[0] = v37;
        v41 = Long.valueOf();
        v33[1] = v41;
        v46 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(28607, v457))) == 0) {
            v124 = Object.lookup();
            v129 = env;
            NativeSupport.raw(a1, Void.class);
            v131 = new Class[1];
            v131[0] = Object.class;
            v459 = MethodType.methodType();
            v142 = new Class[1];
            v145 = env;
            NativeSupport.raw(a1, v142, 0);
            v436 = (int)(((int)(v142 >>> 32)) >>> 32);
            v147 = MethodType.methodType();
            v436 = 6;
            v460 = MethodHandleNatives.linkMethodHandleConstant();
            v149 = new Class[1];
            v149[0] = CFz.class;
            v458 = MethodType.methodType();
            return null;
            v152 = new Class[6];
            v152[0] = MethodHandles.Lookup.class;
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v152[3] = MethodType.class;
            v152[4] = MethodHandle.class;
            v152[5] = MethodType.class;
            v160 = MethodType.methodType();
            return null;
            v462 = v124.findStatic();
            return null;
            v438 = new Class[0];
            v165 = MethodType.methodType();
            v170 = new Object[6];
            v170[0] = v124;
            v170[1] = "accept";
            v170[2] = v165;
            v170[3] = v459;
            v170[4] = v460;
            v170[5] = v458;
            v457 = InternalUtil.invokeMethodHandle();
            v457 = InternalUtil.spreadOf();
            v174 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 28607, v174);
        }
        new Object[0];
        v50 = InternalUtil.invokeSpread();
        if (v464 == 0) {
            // goto LABEL_268;
        }
        v464 = v464.u(v46);
        if (((int)(NativeSupport.raw(28613, v475))) != 0) {
        } else {
            __rdtsc();
            v184 = NativeSupport.newString(&120);
            v475 = v184.intern();
            v186 = NewGlobalRef(v475);
            v176 = sub_46EF4360ED20(a1, 28613, v186);
        }
        if (((int)(NativeSupport.raw(28614, v457))) == 0) {
            v188 = Object.lookup();
            v193 = env;
            NativeSupport.raw(a1, Void.class);
            v195 = new Class[1];
            v195[0] = Object.class;
            v460 = MethodType.methodType();
            v206 = new Class[1];
            v209 = env;
            NativeSupport.raw(a1, v206, 0);
            v439 = (int)(((int)(v206 >>> 32)) >>> 32);
            v211 = MethodType.methodType();
            v439 = 6;
            v462 = MethodHandleNatives.linkMethodHandleConstant();
            v213 = new Class[1];
            v213[0] = CFz.class;
            v461 = MethodType.methodType();
            return null;
            v216 = new Class[6];
            v216[0] = MethodHandles.Lookup.class;
            v216[1] = String.class;
            v216[2] = MethodType.class;
            v216[3] = MethodType.class;
            v216[4] = MethodHandle.class;
            v216[5] = MethodType.class;
            v224 = MethodType.methodType();
            return null;
            v458 = v188.findStatic();
            return null;
            v441 = new Class[0];
            v228 = MethodType.methodType();
            v233 = new Object[6];
            v233[0] = v188;
            v233[1] = "accept";
            v233[2] = v228;
            v233[3] = v460;
            v233[4] = v462;
            v233[5] = v461;
            v457 = InternalUtil.invokeMethodHandle();
            v457 = InternalUtil.spreadOf();
            v237 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 28614, v237);
        }
        new Object[0];
        v181 = InternalUtil.invokeSpread();
        if (v464 == 0) {
            // goto LABEL_268;
        }
        v464 = v464.u(v176);
        if (((int)(NativeSupport.raw(28615, v474))) != 0) {
        } else {
            __rdtsc();
            v238 = NativeSupport.newString(&121);
            v474 = v238.intern();
            v240 = NewGlobalRef(v474);
            v183 = sub_46EF4360ED20(a1, 28615, v240);
        }
        if (((int)(NativeSupport.raw(28616, v457))) == 0) {
            v462 = Object.lookup();
            v245 = env;
            NativeSupport.raw(a1, Void.class);
            v247 = new Class[1];
            v247[0] = Object.class;
            v463 = MethodType.methodType();
            v258 = new Class[1];
            v258[0] = CFz.class;
            v442 = (int)(((int)(v258 >>> 32)) >>> 32);
            v262 = MethodType.methodType();
            v442 = 6;
            v461 = MethodHandleNatives.linkMethodHandleConstant();
            v264 = new Class[1];
            v264[0] = CFz.class;
            v476 = MethodType.methodType();
            return null;
            v267 = new Class[6];
            v267[0] = MethodHandles.Lookup.class;
            v267[1] = String.class;
            v267[2] = MethodType.class;
            v267[3] = MethodType.class;
            v267[4] = MethodHandle.class;
            v267[5] = MethodType.class;
            v275 = MethodType.methodType();
            return null;
            v459 = v462.findStatic();
            return null;
            v444 = new Class[0];
            v281 = MethodType.methodType();
            v286 = new Object[6];
            v286[0] = v462;
            v286[1] = "accept";
            v286[2] = v281;
            v286[3] = v463;
            v286[4] = v461;
            v286[5] = v476;
            v457 = InternalUtil.invokeMethodHandle();
            v457 = InternalUtil.spreadOf();
            v290 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 28616, v290);
        }
        new Object[0];
        v294 = InternalUtil.invokeSpread();
        if (v464 == 0) {
            // label LABEL_268:
            // label LABEL_393:
            return null;
            return null;
        }
        v464 = v464.u(v183);
        if (((int)(NativeSupport.raw(28617, v473))) != 0) {
        } else {
            __rdtsc();
            v298 = NativeSupport.newString(&122);
            v473 = v298.intern();
            v300 = NewGlobalRef(v473);
            v296 = sub_46EF4360ED20(a1, 28617, v300);
        }
        if (((int)(NativeSupport.raw(28618, v457))) == 0) {
            v463 = Object.lookup();
            v305 = env;
            NativeSupport.raw(a1, Void.class);
            v307 = new Class[1];
            v307[0] = Object.class;
            v461 = MethodType.methodType();
            v319 = new Class[1];
            v319[0] = CFz.class;
            v445 = (int)(((int)(v319 >>> 32)) >>> 32);
            v323 = MethodType.methodType();
            v445 = 6;
            v476 = MethodHandleNatives.linkMethodHandleConstant();
            v325 = new Class[1];
            v325[0] = CFz.class;
            v327 = MethodType.methodType();
            return null;
            v329 = new Class[6];
            v329[0] = MethodHandles.Lookup.class;
            v329[1] = String.class;
            v329[2] = MethodType.class;
            v329[3] = MethodType.class;
            v329[4] = MethodHandle.class;
            v329[5] = MethodType.class;
            v337 = MethodType.methodType();
            return null;
            v460 = v463.findStatic();
            return null;
            v447 = new Class[0];
            v343 = MethodType.methodType();
            v347 = new Object[6];
            v347[0] = v463;
            v347[1] = "accept";
            v347[2] = v343;
            v347[3] = v461;
            v347[4] = v476;
            v347[5] = v327;
            v457 = InternalUtil.invokeMethodHandle();
            v457 = InternalUtil.spreadOf();
            v351 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 28618, v351);
        }
        new Object[0];
        v355 = InternalUtil.invokeSpread();
        if (v464 == 0) {
            // goto LABEL_391;
        }
        v464 = v464.u(v296);
        v466 = v14 ^ 0x6BB5648BF90B;
        if (((int)(NativeSupport.raw(28625, v457))) == 0) {
            v459 = Object.lookup();
            v363 = new Class[1];
            v363[0] = sv.class;
            v472 = MethodType.methodType();
            v375 = new Class[2];
            v375[0] = Long.TYPE;
            v375[1] = sv.class;
            v383 = MethodType.methodType();
            v460 = MethodHandleNatives.linkMethodHandleConstant();
            v388 = new Class[1];
            v388[0] = sv.class;
            v390 = MethodType.methodType();
            return null;
            v392 = new Class[6];
            v392[0] = MethodHandles.Lookup.class;
            v392[1] = String.class;
            v392[2] = MethodType.class;
            v392[3] = MethodType.class;
            v392[4] = MethodHandle.class;
            v392[5] = MethodType.class;
            v400 = MethodType.methodType();
            return null;
            v459 = v459.findStatic();
            return null;
            v406 = new Class[2];
            v406[0] = n2.class;
            v406[1] = Long.TYPE;
            v412 = MethodType.methodType();
            v416 = new Object[6];
            v416[0] = v459;
            v417 = &aBxes[2];
            v416[1] = v417;
            v416[2] = v412;
            v416[3] = v472;
            v416[4] = v460;
            v416[5] = v390;
            v457 = InternalUtil.invokeMethodHandle();
            v457 = InternalUtil.spreadOf();
            v420 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 28625, v420);
        }
        v422 = new Object[2];
        v422[0] = self;
        v426 = Long.valueOf();
        v422[1] = v426;
        v430 = InternalUtil.invokeSpread();
        if (v464 == 0) {
            // label LABEL_391:
            // label LABEL_392:
            // goto LABEL_393;
        }
        v464 = v464.Y(v430);
        if (v464 != 0) {
            v464 = v464.t();
            return null;
        }
        // goto LABEL_391;
    }

    // native EA: 0x46ef3cefef80  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le D(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v35;
            long v37;
            long v41;
            long v45;
            long v49;
            long v72;
            long v74;
            long v81;
            long v86;
            long v96;
            long v98;
            long v104;
            long v106;
            long v108;
            long v113;
            long v118;
            long v128;
            long v130;
            long v136;
            long v141;
            long v142;
            long v143;
            long v144;
            long v146;

        v144.m256i_i32[0] = 0;
        if (arg0 == 0) {
            // goto LABEL_80;
        }
        if (arg0.length <= 0) {
            // goto LABEL_83;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_83:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_80;
        }
        v143 = arg0[0].longValue();
        v15 = n2.a ^ v143;
        v142 = (int)(((int)(v15 >>> 32)) >>> 32);
        v142 = 10986;
        v144.m256i_i64[0] = v15;
        v143 = v15 ^ 0x30B8DD2ED22B87B3;
        if (((int)(NativeSupport.raw(28611, v141))) == 0) {
            v72 = Object.lookup();
            return null;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            v146 = v72.findStatic();
            return null;
            v86 = new Class[2];
            v86[0] = Integer.TYPE;
            v86[1] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v72;
            v98[1] = "o";
            v98[2] = v96;
            v141 = InternalUtil.invokeMethodHandle();
            v141 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(env, 28611, v104);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v142 = QX.E(v29);
        v143 = 1;
        v35 = new String[(int)v143];
        if (v35 == 0) {
            return null;
        }
        v144.m256i_i64[0] = v35;
        v144.m256i_i32[2] = 0;
        v144.m256i_i32[4] = 14021;
        v144.m256i_i64[3] = v15 ^ 0x485428DC4F8A1B9A;
        if (((int)(NativeSupport.raw(28612, v141))) == 0) {
            v106 = Object.lookup();
            return null;
            v108 = new Class[3];
            v108[0] = MethodHandles.Lookup.class;
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v113 = MethodType.methodType();
            return null;
            v106.findStatic();
            v118 = new Class[2];
            v118[0] = Integer.TYPE;
            v118[1] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v106;
            v130[1] = "o";
            v130[2] = v128;
            v141 = InternalUtil.invokeMethodHandle();
            v141 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(env, 28612, v136);
        }
        v37 = new Object[2];
        v41 = Integer.valueOf();
        v37[0] = v41;
        v45 = Long.valueOf();
        v37[1] = v45;
        v49 = InternalUtil.invokeSpread();
        v144.m256i_i64[2] = v49;
        v144.m256i_i64[0][v144.m256i_u32[2]] = v144.m256i_i64[2];
        if (v142 == 0) {
            // goto LABEL_80;
        }
        v142 = v142.o(v35);
        if (v142 == 0) {
            // goto LABEL_80;
        }
        v142 = v142.b();
        v144.m256i_i64[0] = v15 ^ 0x39DB1837C4F9;
        v144.m256i_i32[2] = 1;
        v144.m256i_i64[1] = new Object[v144.m256i_u32[2]];
        if (v144.m256i_i64[1] == 0) {
            return null;
        }
        *(v144.m256i_u64[1]) = *v144.m256i_i8;
        v144.m256i_i64[0] = v144.m256i_i64[2];
        *(v144.m256i_u64[2]) = *(v144.m256i_u64[1]);
        v144.m256i_i64[1] = v144.m256i_i64[3];
        v144.m256i_i64[2] = Long.valueOf(v144.m256i_u64[2]);
        v144.m256i_i32[6] = 0;
        v144.m256i_i64[2] = v144.m256i_i64[3];
        v144.m256i_i64[3] = v144.m256i_i64[2];
        v144.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_80;
        }
        v143 = self.P(v144);
        if (v142 == 0) {
            // goto LABEL_80;
        }
        v142 = v142.M(v143);
        v144.m256i_i64[0] = v15 ^ 0x7690D096F50F;
        v144.m256i_i32[2] = 1;
        v144.m256i_i64[1] = new Object[v144.m256i_u32[2]];
        if (v144.m256i_i64[1] == 0) {
            return null;
        }
        *(v144.m256i_u64[1]) = *v144.m256i_i8;
        v144.m256i_i64[0] = v144.m256i_i64[2];
        *(v144.m256i_u64[2]) = *(v144.m256i_u64[1]);
        v144.m256i_i64[1] = v144.m256i_i64[3];
        v144.m256i_i64[2] = Long.valueOf(v144.m256i_u64[2]);
        v144.m256i_i32[6] = 0;
        v144.m256i_i64[2] = v144.m256i_i64[3];
        v144.m256i_i64[3] = v144.m256i_i64[2];
        v144.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_80;
        }
        v143 = self.p(v144);
        if (v142 == 0) {
            // label LABEL_80:
            // goto LABEL_83;
        }
        v142 = v142.M(v143);
        if (v142 != 0) {
            v142 = v142.t();
            return null;
        }
        // goto LABEL_80;
    }

    // native EA: 0x46ef3cf00b30  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le P(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v20;
            long v24;
            long v28;
            long v34;
            long v36;
            long v40;
            long v44;
            long v48;
            long v50;
            long v55;
            long v60;
            long v63;
            long v70;
            long v75;
            long v85;
            long v87;
            long v93;
            long v95;
            long v97;
            long v103;
            long v108;
            long v118;
            long v120;
            long v126;
            long v127;
            long v129;
            long v131;
            long v136;
            long v138;
            long v149;
            long v152;
            long v154;
            long v156;
            long v159;
            long v167;
            long v172;
            long v177;
            long v181;
            long v183;
            long v184;
            long v186;
            long v191;
            long v193;
            long v204;
            long v208;
            long v210;
            long v213;
            long v221;
            long v227;
            long v232;
            long v236;
            long v240;
            long v242;
            long v243;
            long v245;
            long v250;
            long v252;
            long v264;
            long v268;
            long v270;
            long v272;
            long v274;
            long v282;
            long v288;
            long v292;
            long v296;
            long v300;
            long v308;
            long v320;
            long v328;
            long v333;
            long v335;
            long v337;
            long v345;
            long v351;
            long v357;
            long v361;
            long v362;
            long v365;
            long v367;
            long v371;
            long v375;
            long v382;
            long v384;
            long v385;
            long v387;
            long v388;
            long v390;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v410;
            long v411;
            long v412;
            long v414;
            long v415;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;

        v412 = 0;
        if (arg0 == 0) {
            // goto LABEL_343;
        }
        if (arg0.length <= 0) {
            // goto LABEL_344;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_344;
        }
        if (arg0[0] == 0) {
            // goto LABEL_343;
        }
        v411 = arg0[0].longValue();
        v14 = n2.a ^ v411;
        v410 = (int)(((n2.a ^ ((long)v411)) >> 32) >>> 32);
        v410 = 2460;
        v411 = v14 ^ 0x73EB6CE13A6E87DC;
        if (((int)(NativeSupport.raw(28619, v399))) == 0) {
            v60 = Object.lookup();
            return null;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            v60.findStatic();
            return null;
            v75 = new Class[2];
            v75[0] = Integer.TYPE;
            v75[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v60;
            v87[1] = "o";
            v87[2] = v85;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 28619, v93);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v410 = QX.E(v28);
        v411 = 1;
        v34 = new String[(int)v411];
        if (v34 == 0) {
            return null;
        }
        v414 = 13926;
        v415 = v14 ^ 0xEB525EECDB73828;
        if (((int)(NativeSupport.raw(28620, v399))) == 0) {
            v95 = Object.lookup();
            return null;
            v97 = new Class[3];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v103 = MethodType.methodType();
            return null;
            v95.findStatic();
            v108 = new Class[2];
            v108[0] = Integer.TYPE;
            v108[1] = Long.TYPE;
            v118 = MethodType.methodType();
            v120 = new Object[3];
            v120[0] = v95;
            v120[1] = "o";
            v120[2] = v118;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 28620, v126);
        }
        v36 = new Object[2];
        v40 = Integer.valueOf();
        v36[0] = v40;
        v44 = Long.valueOf();
        v36[1] = v44;
        v48 = InternalUtil.invokeSpread();
        v34[0] = v48;
        if (v410 == 0) {
            // goto LABEL_343;
        }
        v410 = v410.o(v34);
        if (((int)(NativeSupport.raw(28621, v420))) != 0) {
        } else {
            __rdtsc();
            v127 = NativeSupport.newString(&120);
            v420 = v127.intern();
            v129 = NewGlobalRef(v420);
            v50 = sub_46EF4360ED20(a1, 28621, v129);
        }
        if (((int)(NativeSupport.raw(28622, v399))) == 0) {
            v131 = Object.lookup();
            v136 = env;
            NativeSupport.raw(a1, Void.class);
            v138 = new Class[1];
            v138[0] = Object.class;
            v402 = MethodType.methodType();
            v149 = new Class[1];
            v152 = env;
            NativeSupport.raw(a1, v149, 0);
            v382 = (int)(((int)(v149 >>> 32)) >>> 32);
            v154 = MethodType.methodType();
            v382 = 6;
            v404 = MethodHandleNatives.linkMethodHandleConstant();
            v156 = new Class[1];
            v156[0] = CFz.class;
            v401 = MethodType.methodType();
            return null;
            v159 = new Class[6];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v159[3] = MethodType.class;
            v159[4] = MethodHandle.class;
            v159[5] = MethodType.class;
            v167 = MethodType.methodType();
            return null;
            v405 = v131.findStatic();
            return null;
            v384 = new Class[0];
            v172 = MethodType.methodType();
            v177 = new Object[6];
            v177[0] = v131;
            v177[1] = "accept";
            v177[2] = v172;
            v177[3] = v402;
            v177[4] = v404;
            v177[5] = v401;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v181 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 28622, v181);
        }
        new Object[0];
        v55 = InternalUtil.invokeSpread();
        if (v410 == 0) {
            // goto LABEL_347;
        }
        v410 = v410.u(v50);
        if (((int)(NativeSupport.raw(28624, v419))) != 0) {
        } else {
            __rdtsc();
            v184 = NativeSupport.newString(&121);
            v419 = v184.intern();
            v186 = NewGlobalRef(v419);
            v183 = sub_46EF4360ED20(a1, 28624, v186);
        }
        if (((int)(NativeSupport.raw(28626, v399))) == 0) {
            v404 = Object.lookup();
            v191 = env;
            NativeSupport.raw(a1, Void.class);
            v193 = new Class[1];
            v193[0] = Object.class;
            v405 = MethodType.methodType();
            v204 = new Class[1];
            v204[0] = CFz.class;
            v385 = (int)(((int)(v204 >>> 32)) >>> 32);
            v208 = MethodType.methodType();
            v385 = 6;
            v403 = MethodHandleNatives.linkMethodHandleConstant();
            v210 = new Class[1];
            v210[0] = CFz.class;
            v421 = MethodType.methodType();
            return null;
            v213 = new Class[6];
            v213[0] = MethodHandles.Lookup.class;
            v213[1] = String.class;
            v213[2] = MethodType.class;
            v213[3] = MethodType.class;
            v213[4] = MethodHandle.class;
            v213[5] = MethodType.class;
            v221 = MethodType.methodType();
            return null;
            v400 = v404.findStatic();
            return null;
            v387 = new Class[0];
            v227 = MethodType.methodType();
            v232 = new Object[6];
            v232[0] = v404;
            v232[1] = "accept";
            v232[2] = v227;
            v232[3] = v405;
            v232[4] = v403;
            v232[5] = v421;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v236 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 28626, v236);
        }
        new Object[0];
        v240 = InternalUtil.invokeSpread();
        if (v410 == 0) {
            // goto LABEL_347;
        }
        v410 = v410.u(v183);
        if (((int)(NativeSupport.raw(28667, v418))) != 0) {
        } else {
            __rdtsc();
            v243 = NativeSupport.newString(&122);
            v418 = v243.intern();
            v245 = NewGlobalRef(v418);
            v242 = sub_46EF4360ED20(a1, 28667, v245);
        }
        if (((int)(NativeSupport.raw(28668, v399))) == 0) {
            v405 = Object.lookup();
            v250 = env;
            NativeSupport.raw(a1, Void.class);
            v252 = new Class[1];
            v252[0] = Object.class;
            v403 = MethodType.methodType();
            v264 = new Class[1];
            v264[0] = CFz.class;
            v388 = (int)(((int)(v264 >>> 32)) >>> 32);
            v268 = MethodType.methodType();
            v388 = 6;
            v421 = MethodHandleNatives.linkMethodHandleConstant();
            v270 = new Class[1];
            v270[0] = CFz.class;
            v272 = MethodType.methodType();
            return null;
            v274 = new Class[6];
            v274[0] = MethodHandles.Lookup.class;
            v274[1] = String.class;
            v274[2] = MethodType.class;
            v274[3] = MethodType.class;
            v274[4] = MethodHandle.class;
            v274[5] = MethodType.class;
            v282 = MethodType.methodType();
            return null;
            v402 = v405.findStatic();
            return null;
            v390 = new Class[0];
            v288 = MethodType.methodType();
            v292 = new Object[6];
            v292[0] = v405;
            v292[1] = "accept";
            v292[2] = v288;
            v292[3] = v403;
            v292[4] = v421;
            v292[5] = v272;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v296 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 28668, v296);
        }
        new Object[0];
        v300 = InternalUtil.invokeSpread();
        if (v410 == 0) {
            // label LABEL_347:
            // label LABEL_345:
            return null;
        }
        v410 = v410.u(v242);
        v412 = v14 ^ 0x656FCAA225DF;
        if (((int)(NativeSupport.raw(28671, v399))) == 0) {
            v400 = Object.lookup();
            v308 = new Class[1];
            v308[0] = sv.class;
            v417 = MethodType.methodType();
            v320 = new Class[2];
            v320[0] = Long.TYPE;
            v320[1] = sv.class;
            v328 = MethodType.methodType();
            v402 = MethodHandleNatives.linkMethodHandleConstant();
            v333 = new Class[1];
            v333[0] = sv.class;
            v335 = MethodType.methodType();
            return null;
            v337 = new Class[6];
            v337[0] = MethodHandles.Lookup.class;
            v337[1] = String.class;
            v337[2] = MethodType.class;
            v337[3] = MethodType.class;
            v337[4] = MethodHandle.class;
            v337[5] = MethodType.class;
            v345 = MethodType.methodType();
            return null;
            v400 = v400.findStatic();
            return null;
            v351 = new Class[2];
            v351[0] = n2.class;
            v351[1] = Long.TYPE;
            v357 = MethodType.methodType();
            v361 = new Object[6];
            v361[0] = v400;
            v362 = &aBxes[2];
            v361[1] = v362;
            v361[2] = v357;
            v361[3] = v417;
            v361[4] = v402;
            v361[5] = v335;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v365 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 28671, v365);
        }
        v367 = new Object[2];
        v367[0] = self;
        v371 = Long.valueOf();
        v367[1] = v371;
        v375 = InternalUtil.invokeSpread();
        if (v410 == 0) {
            // label LABEL_343:
            // label LABEL_344:
            // goto LABEL_345;
        }
        v410 = v410.Y(v375);
        if (v410 != 0) {
            v410 = v410.t();
            return null;
        }
        // goto LABEL_343;
    }

    // native EA: 0x46ef3cf056a0  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le p(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v35;
            long v37;
            long v41;
            long v45;
            long v49;
            long v51;
            long v55;
            long v59;
            long v63;
            long v66;
            long v68;
            long v75;
            long v80;
            long v90;
            long v92;
            long v96;
            long v98;
            long v102;
            long v106;
            long v109;
            long v114;
            long v116;
            long v128;
            long v132;
            long v134;
            long v136;
            long v138;
            long v146;
            long v152;
            long v154;
            long v158;
            long v162;
            long v164;
            long v166;
            long v174;
            long v187;
            long v195;
            long v200;
            long v202;
            long v204;
            long v212;
            long v218;
            long v224;
            long v229;
            long v230;
            long v233;
            long v235;
            long v239;
            long v243;
            long v251;
            long v253;
            long v260;
            long v265;
            long v275;
            long v277;
            long v283;
            long v285;
            long v287;
            long v293;
            long v298;
            long v308;
            long v310;
            long v316;
            long v318;
            long v320;
            long v327;
            long v332;
            long v337;
            long v343;
            long v345;
            long v349;
            long v354;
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
            long v382;
            long v383;
            long v384;

        v375 = 0;
        if (arg0 == 0) {
            // goto LABEL_216;
        }
        if (arg0.length <= 0) {
            // goto LABEL_219;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_219:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_216;
        }
        v374 = arg0[0].longValue();
        v15 = n2.a ^ v374;
        v373 = (int)(((int)(v15 >>> 32)) >>> 32);
        v373 = 25592;
        v374 = v15 ^ 0x8259FD051B05C42;
        if (((int)(NativeSupport.raw(28629, v368))) == 0) {
            v251 = Object.lookup();
            return null;
            v253 = new Class[3];
            v253[0] = MethodHandles.Lookup.class;
            v253[1] = String.class;
            v253[2] = MethodType.class;
            v260 = MethodType.methodType();
            v371 = v251.findStatic();
            return null;
            v265 = new Class[2];
            v265[0] = Integer.TYPE;
            v265[1] = Long.TYPE;
            v275 = MethodType.methodType();
            v277 = new Object[3];
            v277[0] = v251;
            v277[1] = "o";
            v277[2] = v275;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v283 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 28629, v283);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v373 = QX.E(v29);
        v374 = 2;
        v35 = new String[(int)v374];
        if (v35 == 0) {
            return null;
        }
        v376 = 0;
        v377 = 11246;
        v378 = v15 ^ 0x4F31791642921443;
        if (((int)(NativeSupport.raw(28641, v368))) == 0) {
            v285 = Object.lookup();
            return null;
            v287 = new Class[3];
            v287[0] = MethodHandles.Lookup.class;
            v287[1] = String.class;
            v287[2] = MethodType.class;
            v293 = MethodType.methodType();
            return null;
            v285.findStatic();
            v298 = new Class[2];
            v298[0] = Integer.TYPE;
            v298[1] = Long.TYPE;
            v308 = MethodType.methodType();
            v310 = new Object[3];
            v310[0] = v285;
            v310[1] = "o";
            v310[2] = v308;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v316 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 28641, v316);
        }
        v37 = new Object[2];
        v41 = Integer.valueOf();
        v37[0] = v41;
        v45 = Long.valueOf();
        v37[1] = v45;
        v49 = InternalUtil.invokeSpread();
        v35[(int)v376] = v49;
        v376 = 1;
        v377 = 10045;
        v378 = v15 ^ 0x1645EBD2F706988D;
        if (((int)(NativeSupport.raw(28644, v368))) == 0) {
            v318 = Object.lookup();
            return null;
            v320 = new Class[3];
            v320[0] = MethodHandles.Lookup.class;
            v320[1] = String.class;
            v320[2] = MethodType.class;
            v327 = MethodType.methodType();
            return null;
            v369 = v318.findStatic();
            return null;
            v332 = new Class[2];
            v337 = env;
            NativeSupport.raw(a1, v332, 0, Integer.TYPE);
            v332[1] = Long.TYPE;
            v343 = MethodType.methodType();
            v345 = new Object[3];
            v345[0] = v318;
            v345[1] = "o";
            v345[2] = v343;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v349 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 28644, v349);
        }
        v51 = new Object[2];
        v55 = Integer.valueOf();
        v51[0] = v55;
        v59 = Long.valueOf();
        v51[1] = v59;
        v63 = InternalUtil.invokeSpread();
        v35[(int)v376] = v63;
        if (v373 == 0) {
            // goto LABEL_216;
        }
        v373 = v373.o(v35);
        v374 = 1305;
        v375 = v15 ^ 0x6B6CAB3C93153AAD;
        if (((int)(NativeSupport.raw(28645, v368))) == 0) {
            v66 = Object.lookup();
            return null;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v75 = MethodType.methodType();
            return null;
            v369 = v66.findStatic();
            return null;
            v80 = new Class[2];
            v80[0] = Integer.TYPE;
            v80[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v66;
            v92[1] = "o";
            v92[2] = v90;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 28645, v96);
        }
        v98 = new Object[2];
        v102 = Integer.valueOf();
        v98[0] = v102;
        v106 = Long.valueOf();
        v98[1] = v106;
        v109 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(28646, v368))) == 0) {
            v384 = Object.lookup();
            v114 = env;
            NativeSupport.raw(a1, Void.class);
            v116 = new Class[1];
            v116[0] = Object.class;
            v383 = MethodType.methodType();
            v128 = new Class[1];
            v128[0] = CFz.class;
            v354 = (int)(((int)(v128 >>> 32)) >>> 32);
            v132 = MethodType.methodType();
            v354 = 5;
            v382 = MethodHandleNatives.linkMethodHandleConstant();
            v134 = new Class[1];
            v134[0] = CFz.class;
            v136 = MethodType.methodType();
            return null;
            v138 = new Class[6];
            v138[0] = MethodHandles.Lookup.class;
            v138[1] = String.class;
            v138[2] = MethodType.class;
            v138[3] = MethodType.class;
            v138[4] = MethodHandle.class;
            v138[5] = MethodType.class;
            v146 = MethodType.methodType();
            return null;
            v372 = v384.findStatic();
            return null;
            v152 = new Class[1];
            v152[0] = n2.class;
            v154 = MethodType.methodType();
            v158 = new Object[6];
            v158[0] = v384;
            v158[1] = "accept";
            v158[2] = v154;
            v158[3] = v383;
            v158[4] = v382;
            v158[5] = v136;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 28646, v162);
        }
        v164 = new Object[1];
        v164[0] = self;
        v166 = InternalUtil.invokeSpread();
        if (v373 == 0) {
            // goto LABEL_216;
        }
        v373 = v373.u(v109);
        v375 = v15 ^ 0x5CE2339D7C06;
        if (((int)(NativeSupport.raw(28650, v368))) == 0) {
            v370 = Object.lookup();
            v174 = new Class[1];
            v174[0] = sv.class;
            v371 = MethodType.methodType();
            v187 = new Class[2];
            v187[0] = Long.TYPE;
            v187[1] = sv.class;
            v195 = MethodType.methodType();
            v372 = MethodHandleNatives.linkMethodHandleConstant();
            v200 = new Class[1];
            v200[0] = sv.class;
            v202 = MethodType.methodType();
            return null;
            v204 = new Class[6];
            v204[0] = MethodHandles.Lookup.class;
            v204[1] = String.class;
            v204[2] = MethodType.class;
            v204[3] = MethodType.class;
            v204[4] = MethodHandle.class;
            v204[5] = MethodType.class;
            v212 = MethodType.methodType();
            return null;
            v370.findStatic();
            return null;
            v218 = new Class[2];
            v218[0] = n2.class;
            v218[1] = Long.TYPE;
            v224 = MethodType.methodType();
            v229 = new Object[6];
            v229[0] = v370;
            v230 = &aBxes[2];
            v229[1] = v230;
            v229[2] = v224;
            v229[3] = v371;
            v229[4] = v372;
            v229[5] = v202;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v233 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 28650, v233);
        }
        v235 = new Object[2];
        v235[0] = self;
        v239 = Long.valueOf();
        v235[1] = v239;
        v243 = InternalUtil.invokeSpread();
        if (v373 == 0) {
            // label LABEL_216:
            // goto LABEL_219;
        }
        v373 = v373.Y(v243);
        if (v373 != 0) {
            v373 = v373.t();
            return null;
        }
        // goto LABEL_216;
    }

    // native EA: 0x46ef3cf09900  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le J(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v35;
            long v37;
            long v41;
            long v45;
            long v49;
            long v51;
            long v55;
            long v59;
            long v63;
            long v66;
            long v68;
            long v75;
            long v80;
            long v90;
            long v92;
            long v96;
            long v98;
            long v102;
            long v106;
            long v109;
            long v114;
            long v116;
            long v128;
            long v132;
            long v134;
            long v136;
            long v138;
            long v146;
            long v152;
            long v157;
            long v161;
            long v164;
            long v172;
            long v185;
            long v193;
            long v198;
            long v200;
            long v202;
            long v210;
            long v216;
            long v222;
            long v227;
            long v228;
            long v231;
            long v233;
            long v237;
            long v241;
            long v249;
            long v251;
            long v258;
            long v263;
            long v273;
            long v275;
            long v281;
            long v283;
            long v285;
            long v291;
            long v296;
            long v306;
            long v308;
            long v314;
            long v316;
            long v318;
            long v325;
            long v330;
            long v335;
            long v341;
            long v343;
            long v347;
            long v352;
            long v354;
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
            long v378;
            long v379;
            long v380;

        v372 = 0;
        if (arg0 == 0) {
            // goto LABEL_215;
        }
        if (arg0.length <= 0) {
            // goto LABEL_218;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_218:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_215;
        }
        v371 = arg0[0].longValue();
        v15 = n2.a ^ v371;
        v370 = (int)(((int)(v15 >>> 32)) >>> 32);
        v370 = 20480;
        v371 = v15 ^ 0x5934FFCAA3F586AB;
        if (((int)(NativeSupport.raw(28630, v365))) == 0) {
            v249 = Object.lookup();
            return null;
            v251 = new Class[3];
            v251[0] = MethodHandles.Lookup.class;
            v251[1] = String.class;
            v251[2] = MethodType.class;
            v258 = MethodType.methodType();
            v368 = v249.findStatic();
            return null;
            v263 = new Class[2];
            v263[0] = Integer.TYPE;
            v263[1] = Long.TYPE;
            v273 = MethodType.methodType();
            v275 = new Object[3];
            v275[0] = v249;
            v275[1] = "o";
            v275[2] = v273;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v281 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 28630, v281);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v370 = QX.E(v29);
        v371 = 2;
        v35 = new String[(int)v371];
        if (v35 == 0) {
            return null;
        }
        v373 = 0;
        v374 = 14687;
        v375 = v15 ^ 0x99E5BEAD72CEFFB;
        if (((int)(NativeSupport.raw(28631, v365))) == 0) {
            v283 = Object.lookup();
            return null;
            v285 = new Class[3];
            v285[0] = MethodHandles.Lookup.class;
            v285[1] = String.class;
            v285[2] = MethodType.class;
            v291 = MethodType.methodType();
            return null;
            v283.findStatic();
            v296 = new Class[2];
            v296[0] = Integer.TYPE;
            v296[1] = Long.TYPE;
            v306 = MethodType.methodType();
            v308 = new Object[3];
            v308[0] = v283;
            v308[1] = "o";
            v308[2] = v306;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v314 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 28631, v314);
        }
        v37 = new Object[2];
        v41 = Integer.valueOf();
        v37[0] = v41;
        v45 = Long.valueOf();
        v37[1] = v45;
        v49 = InternalUtil.invokeSpread();
        v35[(int)v373] = v49;
        v373 = 1;
        v374 = 5213;
        v375 = v15 ^ 0x6D13617EBB2242F4;
        if (((int)(NativeSupport.raw(28632, v365))) == 0) {
            v316 = Object.lookup();
            return null;
            v318 = new Class[3];
            v318[0] = MethodHandles.Lookup.class;
            v318[1] = String.class;
            v318[2] = MethodType.class;
            v325 = MethodType.methodType();
            return null;
            v366 = v316.findStatic();
            return null;
            v330 = new Class[2];
            v335 = env;
            NativeSupport.raw(a1, v330, 0, Integer.TYPE);
            v330[1] = Long.TYPE;
            v341 = MethodType.methodType();
            v343 = new Object[3];
            v343[0] = v316;
            v343[1] = "o";
            v343[2] = v341;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v347 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 28632, v347);
        }
        v51 = new Object[2];
        v55 = Integer.valueOf();
        v51[0] = v55;
        v59 = Long.valueOf();
        v51[1] = v59;
        v63 = InternalUtil.invokeSpread();
        v35[(int)v373] = v63;
        if (v370 == 0) {
            // goto LABEL_215;
        }
        v370 = v370.o(v35);
        v371 = 9058;
        v372 = v15 ^ 0x1AE4779CE41775DA;
        if (((int)(NativeSupport.raw(28633, v365))) == 0) {
            v66 = Object.lookup();
            return null;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v75 = MethodType.methodType();
            return null;
            v366 = v66.findStatic();
            return null;
            v80 = new Class[2];
            v80[0] = Integer.TYPE;
            v80[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v66;
            v92[1] = "o";
            v92[2] = v90;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 28633, v96);
        }
        v98 = new Object[2];
        v102 = Integer.valueOf();
        v98[0] = v102;
        v106 = Long.valueOf();
        v98[1] = v106;
        v109 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(28634, v365))) == 0) {
            v380 = Object.lookup();
            v114 = env;
            NativeSupport.raw(a1, Void.class);
            v116 = new Class[1];
            v116[0] = Object.class;
            v379 = MethodType.methodType();
            v128 = new Class[1];
            v128[0] = CFz.class;
            v352 = (int)(((int)(v128 >>> 32)) >>> 32);
            v132 = MethodType.methodType();
            v352 = 6;
            v378 = MethodHandleNatives.linkMethodHandleConstant();
            v134 = new Class[1];
            v134[0] = CFz.class;
            v136 = MethodType.methodType();
            return null;
            v138 = new Class[6];
            v138[0] = MethodHandles.Lookup.class;
            v138[1] = String.class;
            v138[2] = MethodType.class;
            v138[3] = MethodType.class;
            v138[4] = MethodHandle.class;
            v138[5] = MethodType.class;
            v146 = MethodType.methodType();
            return null;
            v369 = v380.findStatic();
            return null;
            v354 = new Class[0];
            v152 = MethodType.methodType();
            v157 = new Object[6];
            v157[0] = v380;
            v157[1] = "accept";
            v157[2] = v152;
            v157[3] = v379;
            v157[4] = v378;
            v157[5] = v136;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 28634, v161);
        }
        new Object[0];
        v164 = InternalUtil.invokeSpread();
        if (v370 == 0) {
            // goto LABEL_215;
        }
        v370 = v370.u(v109);
        v372 = v15 ^ 0x5D9156997BAA;
        if (((int)(NativeSupport.raw(28635, v365))) == 0) {
            v367 = Object.lookup();
            v172 = new Class[1];
            v172[0] = sv.class;
            v368 = MethodType.methodType();
            v185 = new Class[2];
            v185[0] = Long.TYPE;
            v185[1] = sv.class;
            v193 = MethodType.methodType();
            v369 = MethodHandleNatives.linkMethodHandleConstant();
            v198 = new Class[1];
            v198[0] = sv.class;
            v200 = MethodType.methodType();
            return null;
            v202 = new Class[6];
            v202[0] = MethodHandles.Lookup.class;
            v202[1] = String.class;
            v202[2] = MethodType.class;
            v202[3] = MethodType.class;
            v202[4] = MethodHandle.class;
            v202[5] = MethodType.class;
            v210 = MethodType.methodType();
            return null;
            v367.findStatic();
            return null;
            v216 = new Class[2];
            v216[0] = n2.class;
            v216[1] = Long.TYPE;
            v222 = MethodType.methodType();
            v227 = new Object[6];
            v227[0] = v367;
            v228 = &aBxes[2];
            v227[1] = v228;
            v227[2] = v222;
            v227[3] = v368;
            v227[4] = v369;
            v227[5] = v200;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v231 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 28635, v231);
        }
        v233 = new Object[2];
        v233[0] = self;
        v237 = Long.valueOf();
        v233[1] = v237;
        v241 = InternalUtil.invokeSpread();
        if (v370 == 0) {
            // label LABEL_215:
            // goto LABEL_218;
        }
        v370 = v370.Y(v241);
        if (v370 != 0) {
            v370 = v370.t();
            return null;
        }
        // goto LABEL_215;
    }

    // native EA: 0x46ef3cf0daf0  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le Q(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v34;
            long v38;
            long v42;
            long v47;
            long v51;
            long v54;
            long v58;
            long v62;
            long v70;
            long v72;
            long v79;
            long v84;
            long v94;
            long v96;
            long v102;
            long v104;
            long v106;
            long v113;
            long v118;
            long v128;
            long v130;
            long v136;
            long v142;
            long v144;
            long v153;
            long v156;
            long v158;
            long v160;
            long v163;
            long v171;
            long v178;
            long v181;
            long v185;
            long v192;
            long v202;
            long v210;
            long v217;
            long v220;
            long v228;
            long v234;
            long v240;
            long v245;
            long v246;
            long v249;
            long v253;
            long v255;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;

        v270 = 0;
        if (arg0 == 0) {
            // goto LABEL_64;
        }
        if (arg0.length <= 0) {
            // goto LABEL_67;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_67:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_64;
        }
        v269 = arg0[0].longValue();
        v15 = n2.a ^ v269;
        v268 = (int)(((int)(v15 >>> 32)) >>> 32);
        v268 = 27929;
        v269 = v15 ^ 0x71101934D7C5439B;
        if (((int)(NativeSupport.raw(28636, v262))) == 0) {
            v70 = Object.lookup();
            return null;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            v264 = v70.findStatic();
            return null;
            v84 = new Class[2];
            v84[0] = Integer.TYPE;
            v84[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v70;
            v96[1] = "o";
            v96[2] = v94;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 28636, v102);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v268 = QX.E(v29);
        v269 = 9058;
        v270 = v15 ^ 0x1AE4311A6D200DF9;
        if (((int)(NativeSupport.raw(28637, v262))) == 0) {
            v104 = Object.lookup();
            return null;
            v106 = new Class[3];
            v106[0] = MethodHandles.Lookup.class;
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v113 = MethodType.methodType();
            return null;
            v264 = v104.findStatic();
            return null;
            v118 = new Class[2];
            v118[0] = Integer.TYPE;
            v118[1] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v104;
            v130[1] = "o";
            v130[2] = v128;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 28637, v136);
        }
        v34 = new Object[2];
        v38 = Integer.valueOf();
        v34[0] = v38;
        v42 = Long.valueOf();
        v34[1] = v42;
        v47 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(28638, v262))) == 0) {
            v264 = Object.lookup();
            v142 = env;
            v263 = NativeSupport.raw(a1, Void.class);
            v144 = new Class[1];
            v144[0] = Object.class;
            v266 = MethodType.methodType();
            v153 = new Class[1];
            v156 = env;
            NativeSupport.raw(a1, v153, 0);
            v253 = (int)(((int)(v153 >>> 32)) >>> 32);
            v158 = MethodType.methodType();
            v253 = 6;
            v265 = MethodHandleNatives.linkMethodHandleConstant();
            v160 = new Class[1];
            v160[0] = CFz.class;
            v267 = MethodType.methodType();
            return null;
            v163 = new Class[6];
            v163[0] = MethodHandles.Lookup.class;
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v163[3] = MethodType.class;
            v163[4] = MethodHandle.class;
            v163[5] = MethodType.class;
            v171 = MethodType.methodType();
            v264 = v264.findStatic();
            return null;
            v255 = new Class[0];
            v178 = MethodType.methodType();
            v181 = new Object[6];
            v181[0] = v264;
            v181[1] = "accept";
            v181[2] = v178;
            v181[3] = v266;
            v181[4] = v265;
            v181[5] = v267;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v185 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 28638, v185);
        }
        new Object[0];
        v51 = InternalUtil.invokeSpread();
        if (v268 == 0) {
            // goto LABEL_64;
        }
        v268 = v268.u(v47);
        v270 = v15 ^ 0x2E36C1DB6968;
        if (((int)(NativeSupport.raw(28639, v262))) == 0) {
            v264 = Object.lookup();
            v192 = new Class[1];
            v192[0] = sv.class;
            v267 = MethodType.methodType();
            v202 = new Class[2];
            v202[0] = Long.TYPE;
            v202[1] = sv.class;
            v210 = MethodType.methodType();
            v266 = MethodHandleNatives.linkMethodHandleConstant();
            v217 = new Class[1];
            v217[0] = sv.class;
            v265 = MethodType.methodType();
            return null;
            v220 = new Class[6];
            v220[0] = MethodHandles.Lookup.class;
            v220[1] = String.class;
            v220[2] = MethodType.class;
            v220[3] = MethodType.class;
            v220[4] = MethodHandle.class;
            v220[5] = MethodType.class;
            v228 = MethodType.methodType();
            return null;
            v264 = v264.findStatic();
            return null;
            v234 = new Class[2];
            v234[0] = n2.class;
            v234[1] = Long.TYPE;
            v240 = MethodType.methodType();
            v245 = new Object[6];
            v245[0] = v264;
            v246 = &aBxes[2];
            v245[1] = v246;
            v245[2] = v240;
            v245[3] = v267;
            v245[4] = v266;
            v245[5] = v265;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v249 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 28639, v249);
        }
        v54 = new Object[2];
        v54[0] = self;
        v58 = Long.valueOf();
        v54[1] = v58;
        v62 = InternalUtil.invokeSpread();
        if (v268 == 0) {
            // label LABEL_64:
            // goto LABEL_67;
        }
        v268 = v268.Y(v62);
        if (v268 != 0) {
            v268 = v268.t();
            return null;
        }
        // goto LABEL_64;
    }

    // native EA: 0x46ef3cf10a80  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le I(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v34;
            long v38;
            long v42;
            long v47;
            long v51;
            long v54;
            long v58;
            long v62;
            long v70;
            long v72;
            long v79;
            long v84;
            long v94;
            long v96;
            long v102;
            long v104;
            long v106;
            long v113;
            long v118;
            long v128;
            long v130;
            long v136;
            long v142;
            long v144;
            long v153;
            long v156;
            long v158;
            long v160;
            long v163;
            long v171;
            long v178;
            long v181;
            long v185;
            long v192;
            long v202;
            long v210;
            long v217;
            long v220;
            long v228;
            long v234;
            long v240;
            long v245;
            long v246;
            long v249;
            long v253;
            long v255;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;

        v270 = 0;
        if (arg0 == 0) {
            // goto LABEL_64;
        }
        if (arg0.length <= 0) {
            // goto LABEL_67;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_67:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_64;
        }
        v269 = arg0[0].longValue();
        v15 = n2.a ^ v269;
        v268 = (int)(((int)(v15 >>> 32)) >>> 32);
        v268 = 8089;
        v269 = v15 ^ 0x1F12CA27DE36835E;
        if (((int)(NativeSupport.raw(28640, v262))) == 0) {
            v70 = Object.lookup();
            return null;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            v264 = v70.findStatic();
            return null;
            v84 = new Class[2];
            v84[0] = Integer.TYPE;
            v84[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v70;
            v96[1] = "o";
            v96[2] = v94;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 28640, v102);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v268 = QX.E(v29);
        v269 = 9058;
        v270 = v15 ^ 0x1AE4328792323FB7;
        if (((int)(NativeSupport.raw(28642, v262))) == 0) {
            v104 = Object.lookup();
            return null;
            v106 = new Class[3];
            v106[0] = MethodHandles.Lookup.class;
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v113 = MethodType.methodType();
            return null;
            v264 = v104.findStatic();
            return null;
            v118 = new Class[2];
            v118[0] = Integer.TYPE;
            v118[1] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v104;
            v130[1] = "o";
            v130[2] = v128;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 28642, v136);
        }
        v34 = new Object[2];
        v38 = Integer.valueOf();
        v34[0] = v38;
        v42 = Long.valueOf();
        v34[1] = v42;
        v47 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(28643, v262))) == 0) {
            v264 = Object.lookup();
            v142 = env;
            v263 = NativeSupport.raw(a1, Void.class);
            v144 = new Class[1];
            v144[0] = Object.class;
            v266 = MethodType.methodType();
            v153 = new Class[1];
            v156 = env;
            NativeSupport.raw(a1, v153, 0);
            v253 = (int)(((int)(v153 >>> 32)) >>> 32);
            v158 = MethodType.methodType();
            v253 = 6;
            v265 = MethodHandleNatives.linkMethodHandleConstant();
            v160 = new Class[1];
            v160[0] = CFz.class;
            v267 = MethodType.methodType();
            return null;
            v163 = new Class[6];
            v163[0] = MethodHandles.Lookup.class;
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v163[3] = MethodType.class;
            v163[4] = MethodHandle.class;
            v163[5] = MethodType.class;
            v171 = MethodType.methodType();
            v264 = v264.findStatic();
            return null;
            v255 = new Class[0];
            v178 = MethodType.methodType();
            v181 = new Object[6];
            v181[0] = v264;
            v181[1] = "accept";
            v181[2] = v178;
            v181[3] = v266;
            v181[4] = v265;
            v181[5] = v267;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v185 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 28643, v185);
        }
        new Object[0];
        v51 = InternalUtil.invokeSpread();
        if (v268 == 0) {
            // goto LABEL_64;
        }
        v268 = v268.u(v47);
        v270 = v15 ^ 0x594E2CC67B7D;
        if (((int)(NativeSupport.raw(28647, v262))) == 0) {
            v264 = Object.lookup();
            v192 = new Class[1];
            v192[0] = sv.class;
            v267 = MethodType.methodType();
            v202 = new Class[2];
            v202[0] = Long.TYPE;
            v202[1] = sv.class;
            v210 = MethodType.methodType();
            v266 = MethodHandleNatives.linkMethodHandleConstant();
            v217 = new Class[1];
            v217[0] = sv.class;
            v265 = MethodType.methodType();
            return null;
            v220 = new Class[6];
            v220[0] = MethodHandles.Lookup.class;
            v220[1] = String.class;
            v220[2] = MethodType.class;
            v220[3] = MethodType.class;
            v220[4] = MethodHandle.class;
            v220[5] = MethodType.class;
            v228 = MethodType.methodType();
            return null;
            v264 = v264.findStatic();
            return null;
            v234 = new Class[2];
            v234[0] = n2.class;
            v234[1] = Long.TYPE;
            v240 = MethodType.methodType();
            v245 = new Object[6];
            v245[0] = v264;
            v246 = &aBxes[2];
            v245[1] = v246;
            v245[2] = v240;
            v245[3] = v267;
            v245[4] = v266;
            v245[5] = v265;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v249 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 28647, v249);
        }
        v54 = new Object[2];
        v54[0] = self;
        v58 = Long.valueOf();
        v54[1] = v58;
        v62 = InternalUtil.invokeSpread();
        if (v268 == 0) {
            // label LABEL_64:
            // goto LABEL_67;
        }
        v268 = v268.Y(v62);
        if (v268 != 0) {
            v268 = v268.t();
            return null;
        }
        // goto LABEL_64;
    }

    // native EA: 0x46ef3cf13a10  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le m(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v21;
            long v25;
            long v29;
            long v34;
            long v38;
            long v42;
            long v50;
            long v52;
            long v59;
            long v64;
            long v74;
            long v76;
            long v82;
            long v84;
            long v90;
            long v103;
            long v110;
            long v112;
            long v113;
            long v118;
            long v121;
            long v129;
            long v135;
            long v141;
            long v145;
            long v146;
            long v151;
            long v158;
            long v159;
            long v160;
            long v161;
            long v163;
            long v164;

        v161 = 0;
        if (arg0 == 0) {
            // goto LABEL_43;
        }
        if (arg0.length <= 0) {
            // goto LABEL_46;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_46:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_43;
        }
        v160 = arg0[0].longValue();
        v15 = n2.a ^ v160;
        v159 = (int)(((int)(v15 >>> 32)) >>> 32);
        v159 = 16101;
        v160 = v15 ^ 0xC4740AEEE2FA7F1;
        if (((int)(NativeSupport.raw(28648, v158))) == 0) {
            v50 = Object.lookup();
            return null;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            v164 = v50.findStatic();
            return null;
            v64 = new Class[2];
            v64[0] = Integer.TYPE;
            v64[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v50;
            v76[1] = "o";
            v76[2] = v74;
            v158 = InternalUtil.invokeMethodHandle();
            v158 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(a1, 28648, v82);
        }
        v17 = new Object[2];
        v21 = Integer.valueOf();
        v17[0] = v21;
        v25 = Long.valueOf();
        v17[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v159 = QX.E(v29);
        v161 = v15 ^ 0x238AA6B4E502;
        if (((int)(NativeSupport.raw(28649, v158))) == 0) {
            v84 = Object.lookup();
            v90 = new Class[1];
            v90[0] = sv.class;
            v164 = MethodType.methodType();
            v103 = new Class[2];
            v103[0] = Long.TYPE;
            v110 = env;
            NativeSupport.raw(a1, v103, 1);
            v112 = MethodType.methodType();
            v113 = MethodHandleNatives.linkMethodHandleConstant();
            v118 = new Class[1];
            v118[0] = sv.class;
            v163 = MethodType.methodType();
            return null;
            v121 = new Class[6];
            v121[0] = MethodHandles.Lookup.class;
            v121[1] = String.class;
            v121[2] = MethodType.class;
            v121[3] = MethodType.class;
            v121[4] = MethodHandle.class;
            v121[5] = MethodType.class;
            v129 = MethodType.methodType();
            return null;
            v84.findStatic();
            return null;
            v135 = new Class[2];
            v135[0] = n2.class;
            v135[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v145 = new Object[6];
            v145[0] = v84;
            v146 = &aBxes[2];
            v145[1] = v146;
            v145[2] = v141;
            v145[3] = v164;
            v145[4] = v113;
            v145[5] = v163;
            v158 = InternalUtil.invokeMethodHandle();
            v158 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v158);
            v158 = sub_46EF4360ED20(a1, 28649, v151);
        }
        v34 = new Object[2];
        v34[0] = self;
        v38 = Long.valueOf();
        v34[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (v159 == 0) {
            // label LABEL_43:
            // goto LABEL_46;
        }
        v159 = v159.Y(v42);
        if (v159 != 0) {
            v159 = v159.t();
            return null;
        }
        // goto LABEL_43;
    }

    // native EA: 0x46ef3cf154b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean s(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x399, ExceptionClear x1224, ExceptionOccurred x1239, GetArrayLength x19, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x112, IsInstanceOf x1190, NewGlobalRef x40, NewIntArray x1, NewObjectArray x159, NewStringUTF x80, SetIntArrayRegion x18, SetObjectArrayElement x409, Throw x2, ThrowNew x20
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3cf49db0  (([Ljava/lang/Object;)La/v8;)
    // lift confidence: low
    private v8 Q(Object[] arg0) {
            long v6;

        v6 = new Mx();
        if (v6 != 0) {
            super.<init>(self);
        }
            return v6 = new Mx();
    }

    // native EA: 0x46ef3cf49e90  (([Ljava/lang/Object;)La/SI;)
    // lift confidence: low
    private SI v(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallStaticObjectMethodA x1, ExceptionCheck x256, ExceptionClear x25, ExceptionOccurred x52, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x56, IsInstanceOf x23, NewGlobalRef x25, NewObjectArray x100, NewStringUTF x50, PopLocalFrame x2, SetObjectArrayElement x276, Throw x10, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3cf59120  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean z(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x6, CallObjectMethodA x1, CallStaticObjectMethodA x3, ExceptionCheck x193, ExceptionClear x28, ExceptionOccurred x79, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x40, IsInstanceOf x33, NewGlobalRef x19, NewObjectArray x74, NewStringUTF x38, SetObjectArrayElement x219, Throw x8, ThrowNew x14
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3cf64d30  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String w(Object[] arg0) {
            byte v7;
            byte v16;
            long v21;
            long v26;
            long v27;
            long v31;
            byte v33;
            long v35;
            long v41;
            long v42;
            long v46;
            long v49;
            long v54;
            long v55;
            long v61;
            long v64;
            long v69;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v97;
            long v104;
            long v109;
            long v112;
            long v120;
            long v122;
            long v128;
            long v132;
            long v138;
            long v139;
            long v143;
            long v146;
            long v151;
            long v152;
            long v209;
            long v211;
            long v218;
            long v223;
            long v226;
            long v234;
            long v236;
            long v242;
            long v244;
            long v246;
            long v252;
            long v257;
            long v260;
            long v268;
            long v270;
            long v274;
            long v276;
            long v278;
            long v284;
            long v289;
            long v292;
            long v300;
            long v302;
            long v306;
            long v322;
            long v323;

        if (arg0 == 0) {
            // goto LABEL_142;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_143;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_49;
        }
        if (arg0[0] == 0) {
            // goto LABEL_142;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v16 = arg0[1] instanceof SI;
        if (v16 == 0) {
            // label LABEL_49:
            // label LABEL_50:
            // goto LABEL_143;
        }
        if (((int)(NativeSupport.raw(28705, v322))) == 0) {
            v323 = Object.lookup();
            return null;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v69 = MethodType.methodType();
            v323.findStatic();
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v323;
            v87[1] = "\u00ca";
            v87[2] = v85;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 28705, v93);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v33 = v31.booleanValue();
        if (v33 != 0) {
            // goto LABEL_29;
        }
        if ((arg0[1] != 0) && ((arg0[1] instanceof CEs) != 0)) {
            if ((arg0[1] instanceof CEs) != 0) {
                if (((int)(NativeSupport.raw(28709, v322))) == 0) {
                    v209 = Object.lookup();
                    return null;
                    v211 = new Class[3];
                    v211[0] = MethodHandles.Lookup.class;
                    v211[1] = String.class;
                    v211[2] = MethodType.class;
                    v218 = MethodType.methodType();
                    return null;
                    v209.findStatic();
                    return null;
                    v223 = new Class[3];
                    v226 = env;
                    NativeSupport.raw(a1, v223, 0, Object.class);
                    v223[1] = Long.TYPE;
                    v223[2] = Long.TYPE;
                    v234 = MethodType.methodType();
                    v236 = new Object[3];
                    v236[0] = v209;
                    v236[1] = "T";
                    v236[2] = v234;
                    v322 = InternalUtil.invokeMethodHandle();
                    v322 = InternalUtil.spreadOf();
                    v242 = NewGlobalRef(v322);
                    v322 = sub_46EF4360ED20(a1, 28709, v242);
                }
                v132 = new Object[3];
                v132[0] = arg0[1];
                v138 = Long.valueOf();
                v132[1] = v138;
                v139 = Long.valueOf();
                v132[2] = v139;
                v143 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(28710, v322))) == 0) {
                    v276 = Object.lookup();
                    return null;
                    v278 = new Class[3];
                    v278[0] = MethodHandles.Lookup.class;
                    v278[1] = String.class;
                    v278[2] = MethodType.class;
                    v284 = MethodType.methodType();
                    return null;
                    v276.findStatic();
                    return null;
                    v289 = new Class[3];
                    v292 = env;
                    NativeSupport.raw(a1, v289, 0, Object.class);
                    v289[1] = Long.TYPE;
                    v289[2] = Long.TYPE;
                    v300 = MethodType.methodType();
                    v302 = new Object[3];
                    v302[0] = v276;
                    v302[1] = "T";
                    v302[2] = v300;
                    v322 = InternalUtil.invokeMethodHandle();
                    v322 = InternalUtil.spreadOf();
                    v306 = NewGlobalRef(v322);
                    v322 = sub_46EF4360ED20(a1, 28710, v306);
                }
                v146 = new Object[3];
                v146[0] = v143;
                v151 = Long.valueOf();
                v146[1] = v151;
                v152 = Long.valueOf();
                v146[2] = v152;
                // goto LABEL_45;
            }
            // goto LABEL_50;
        }
        // label LABEL_29:
        if (((int)(NativeSupport.raw(28712, v322))) == 0) {
            v95 = Object.lookup();
            return null;
            v97 = new Class[3];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v104 = MethodType.methodType();
            return null;
            v95.findStatic();
            return null;
            v109 = new Class[3];
            v112 = env;
            NativeSupport.raw(a1, v109, 0, Object.class);
            v109[1] = Long.TYPE;
            v109[2] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v95;
            v122[1] = "T";
            v122[2] = v120;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 28712, v128);
        }
        v35 = new Object[3];
        v35[0] = arg0[1];
        v41 = Long.valueOf();
        v35[1] = v41;
        v42 = Long.valueOf();
        v35[2] = v42;
        v46 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(28713, v322))) == 0) {
            v244 = Object.lookup();
            return null;
            v246 = new Class[3];
            v246[0] = MethodHandles.Lookup.class;
            v246[1] = String.class;
            v246[2] = MethodType.class;
            v252 = MethodType.methodType();
            return null;
            v244.findStatic();
            return null;
            v257 = new Class[3];
            v260 = env;
            NativeSupport.raw(a1, v257, 0, Object.class);
            v257[1] = Long.TYPE;
            v257[2] = Long.TYPE;
            v268 = MethodType.methodType();
            v270 = new Object[3];
            v270[0] = v244;
            v270[1] = "T";
            v270[2] = v268;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v274 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 28713, v274);
        }
        v49 = new Object[3];
        v49[0] = v46;
        v54 = Long.valueOf();
        v49[1] = v54;
        v55 = Long.valueOf();
        v49[2] = v55;
        // label LABEL_45:
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3cf68330  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean W(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            byte v31;
            int v35;
            int v37;
            byte v45;
            long v52;
            long v54;
            long v57;
            long v62;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v91;
            long v92;
            long v93;
            long v95;
            long v97;
            long v98;
            long v104;
            long v105;
            long v109;
            long v111;
            long v112;
            long v114;
            long v121;
            long v123;
            long v128;
            long v129;
            long v134;
            long v136;
            long v140;
            long v141;
            long v144;
            long v149;
            long v150;
            long v154;
            long v157;
            long v159;
            long v166;
            long v171;
            long v180;
            long v182;
            long v188;
            long v190;
            long v192;
            long v198;
            long v201;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;

        v210 = 0;
        if (arg0 == 0) {
            // goto LABEL_164;
        }
        if (arg0.length <= 0) {
            // goto LABEL_66;
        }
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_67;
        }
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        if (self.longValue == 0) {
            // goto LABEL_167;
        }
        if (arg0[0] == 0) {
            // label LABEL_164:
            // label LABEL_165:
            // goto LABEL_167;
        }
        v209 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (n2.class == 0) {
            // goto LABEL_167;
        }
        if (n2.a == 0) {
            // goto LABEL_167;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        v15 = n2.a ^ v209;
        if (((int)(NativeSupport.raw(28717, v207))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_167;
            }
            if (lookup == 0) {
                // goto LABEL_167;
            }
            v52 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            // goto LABEL_167;
            if (Class.class == 0) {
                // goto LABEL_167;
            }
            v54 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_167;
            }
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_167;
            }
            v54[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_167;
            }
            v54[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_167;
            }
            v62 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_167;
            }
            if (self.findStatic == 0) {
                // goto LABEL_167;
            }
            v52.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (Boolean.class == 0) {
                // goto LABEL_167;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_167;
            }
            if (Class.class == 0) {
                // goto LABEL_167;
            }
            v69 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_167;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_167;
            }
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_167;
            }
            v78 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (Object.class == 0) {
                // goto LABEL_167;
            }
            v80 = new Object[3];
            v80[0] = v52;
            v80[1] = "\u00ca";
            v80[2] = v78;
            if (InternalUtil.class == 0) {
                // goto LABEL_167;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_167;
            }
            v207 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_167;
            }
            v207 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v86 = NewGlobalRef(v207);
            v207 = sub_46EF4360ED20(a1, 28717, v86);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v208 = (int)(v27.booleanValue());
        v210 = 1;
        if ((((int)v210) < arg0.length) && (((int)v210) >= 0)) {
            v209 = arg0[v210];
            if (List.class == 0) {
                // goto LABEL_167;
            }
            v31 = v209 instanceof List;
            if (v31 != 0) {
                if (List.class == 0) {
                    // goto LABEL_167;
                }
                if (self.iterator == 0) {
                    // goto LABEL_167;
                }
                if (v209 != 0) {
                    v209 = v209.iterator();
                    if (v15 >= 0) {
                        v35 = -(v15 != 0);
                    }
                    v206 = v35;
                    while (1) {
                        if (self.hasNext == 0) {
                            // goto LABEL_167;
                        }
                        if (v209 == 0) {
                            // goto LABEL_164;
                        }
                        v208 = (int)(v209.hasNext());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_167;
                        }
                        if (((int)v208) == 0) {
                            v208 = 0;
                            // label LABEL_126:
                            if (0 != 0) {
                                PopLocalFrame(0);
                            }
                            return false;
                        }
                        if (self.next == 0) {
                            // goto LABEL_167;
                        }
                        if (v209 == 0) {
                            // goto LABEL_164;
                        }
                        v208 = v209.next();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_167;
                        }
                        if (String.class == 0) {
                            // goto LABEL_167;
                        }
                        if ((v208 instanceof String) == 0) {
                            // goto LABEL_68;
                        }
                        v210 = 2;
                        if (arg0 == 0) {
                            // label LABEL_96:
                            // goto LABEL_101;
                        }
                        if ((((int)v210) >= arg0.length) || (((int)v210) < 0)) {
                            // goto LABEL_101;
                        }
                        v209 = arg0[v210];
                        if (String.class == 0) {
                            // goto LABEL_103;
                        }
                        v45 = v209 instanceof String;
                        if (v45 == 0) {
                            break;
                        }
                        if (String.class == 0) {
                            // goto LABEL_103;
                        }
                        if (self.equalsIgnoreCase == 0) {
                            // goto LABEL_103;
                        }
                        if (v208 == 0) {
                            // goto LABEL_96;
                        }
                        v208 = v208.equalsIgnoreCase(v209);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_103;
                        }
                        v209 = v208;
                        v210 = (int)v206;
                        if (v15 < 0) {
                            if (v208 != 0) {
                                // goto LABEL_126;
                            }
                            if (((int)v208) != 0) {
                                // label LABEL_125:
                                v208 = 1;
                                // goto LABEL_126;
                            }
                            v208 = 0;
                        } else {
                            if (v208 != 0) {
                                // goto LABEL_126;
                            }
                            v209 = 0;
                            if (((int)v208) != 0) {
                                // goto LABEL_125;
                            }
                            v208 = 0;
                        }
                        if (0 >= 0xFF) {
                        } else {
                            ++v37;
                        }
                        if (Iterator.class == 0) {
                            // goto LABEL_167;
                        }
                    }
                    // label LABEL_101:
                    v91 = env;
                    if (ClassCastException.class != 0) {
                        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                        // label LABEL_103:
                        v92 = NativeSupport.exceptionOccurred();
                    } else {
                        v92 = NativeSupport.raw(a1);
                    }
                    v95 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_170;
                    }
                    if ((NativeSupport.raw(a1, v92, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_171;
                    }
                    if (((int)(NativeSupport.raw(28718, v207))) != 0) {
                        // goto LABEL_107;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_123;
                    }
                    if (lookup == 0) {
                        // goto LABEL_123;
                    }
                    v111 = Object.lookup();
                    // goto LABEL_123;
                    v97 = env;
                    if (Class.class == 0) {
                        // goto LABEL_148;
                    }
                    v114 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v97 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_148;
                    }
                    NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
                    v97 = env;
                    if (String.class == 0) {
                        // goto LABEL_148;
                    }
                    NativeSupport.raw(a1, v114, 1, String.class);
                    v97 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_148;
                    }
                    NativeSupport.raw(a1, v114, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_123;
                    }
                    v121 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    // goto LABEL_123;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_123;
                    }
                    v123 = env;
                    if (self.findStatic == 0) {
                        v112 = NativeSupport.raw(a1);
                        // goto LABEL_149;
                    }
                    v201 = NativeSupport.raw(a1, "c");
                    v111.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_123;
                    }
                    if (IllegalArgumentException.class == 0) {
                        v93 = NativeSupport.exceptionOccurred();
                        // goto LABEL_171;
                    }
                    v128 = env;
                    v129 = NativeSupport.raw(a1, 3, Class.class, 0, v201, v121);
                    v128 = env;
                    NativeSupport.raw(a1, v129, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_147;
                    }
                    v134 = env;
                    if (Long.TYPE == 0) {
                        v141 = NativeSupport.raw(a1);
                        // label LABEL_214:
                        if ((v141 instanceof IllegalArgumentException) == 0) {
                            Throw(v141);
                            // goto LABEL_167;
                        }
                        // label LABEL_152:
                        if (((int)(NativeSupport.raw(28720, v207))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_167;
                            }
                            if (lookup == 0) {
                                // goto LABEL_167;
                            }
                            v157 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            // goto LABEL_167;
                            if (Class.class == 0) {
                                // goto LABEL_167;
                            }
                            v159 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_167;
                            }
                            v159[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_167;
                            }
                            v159[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_167;
                            }
                            v159[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_167;
                            }
                            v166 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            // goto LABEL_167;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_167;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_167;
                            }
                            v157.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            // goto LABEL_167;
                            if (Class.class == 0) {
                                // goto LABEL_167;
                            }
                            v171 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_167;
                            }
                            v171[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_167;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_167;
                            }
                            v171[1] = Long.TYPE;
                            v171[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_167;
                            }
                            v180 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_167;
                            }
                            v182 = new Object[3];
                            v182[0] = v157;
                            v182[1] = "\u00ca";
                            v182[2] = v180;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_167;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_167;
                            }
                            v207 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_167;
                            }
                            v207 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            v188 = NewGlobalRef(v207);
                            v207 = sub_46EF4360ED20(a1, 28720, v188);
                        }
                        v144 = new Object[3];
                        v144[0] = v141;
                        v149 = Long.valueOf();
                        v144[1] = v149;
                        v150 = Long.valueOf();
                        v144[2] = v150;
                        v154 = InternalUtil.invokeSpread();
                        if (v154 == 0) {
                            // goto LABEL_164;
                        }
                        Throw();
                        // goto LABEL_167;
                    }
                    v136 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v129[1] = v136;
                    v129[2] = Long.TYPE;
                    // label LABEL_147:
                    // goto LABEL_214;
                    v128 = env;
                    v192 = NativeSupport.raw(a1, 3, Object.class, 0, v129);
                    v192[0] = v111;
                    v192[1] = "\u00ca";
                    v192[2] = v140;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_147;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_147;
                    }
                    v207 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_147;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_147;
                    }
                    v207 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_147;
                    }
                    v198 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(a1, 28718, v198);
                    // label LABEL_107:
                    v97 = env;
                    v98 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v98[0] = v154;
                    v104 = Long.valueOf();
                    v98[1] = v104;
                    v105 = Long.valueOf();
                    v98[2] = v105;
                    v109 = InternalUtil.invokeSpread();
                    if (v109 != 0) {
                        Throw();
                        // goto LABEL_123;
                    }
                    v190 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_123;
                    v112 = NativeSupport.raw(a1);
                    // label LABEL_149:
                    v95 = env;
                    if ((NativeSupport.raw(a1, v112, IllegalArgumentException.class)) != 0) {
                        // goto LABEL_152;
                    }
                    // label LABEL_171:
                    Throw(v112);
                    // goto LABEL_167;
                    // label LABEL_170:
                    NativeSupport.raw(a1);
                    // goto LABEL_171;
                    // label LABEL_123:
                    v112 = NativeSupport.exceptionOccurred();
                    // goto LABEL_149;
                    // label LABEL_148:
                    v112 = NativeSupport.raw(a1);
                    // goto LABEL_149;
                    v141 = NativeSupport.raw(a1);
                    // goto LABEL_214;
                    // goto LABEL_167;
                }
                // goto LABEL_164;
            }
            // label LABEL_67:
            // label LABEL_68:
            // goto LABEL_165;
        }
        // label LABEL_66:
        // goto LABEL_165;
        // label LABEL_167:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3cf6a720  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String b(Object[] arg0) {
            byte v10;
            long v13;
            byte v16;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            int v35;
            long v38;
            long v41;
            long v46;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v75;
            long v77;
            long v79;
            long v81;
            long v87;
            long v88;
            long v92;
            long v93;
            long v98;
            long v100;
            long v106;
            long v111;
            long v114;
            long v122;
            long v124;
            long v130;
            long v131;
            long v137;
            long v139;
            long v141;
            long v142;
            long v143;
            long v144;

        if (arg0 == 0) {
            // goto LABEL_84;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_85;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_32;
        }
        if (arg0[1] == 0) {
            // label LABEL_84:
            // label LABEL_85:
            return null;
        }
        v13 = arg0[1].longValue();
        v144 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v16 = arg0[0] instanceof String;
        if (v16 == 0) {
            // label LABEL_32:
            // goto LABEL_85;
        }
        v21 = v13 ^ n2.a;
        if (((int)(NativeSupport.raw(28725, v137))) == 0) {
            v139 = Object.lookup();
            return null;
            v38 = new Class[3];
            v41 = env;
            NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            v139.findStatic();
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v139;
            v64[1] = "\u00ca";
            v64[2] = v62;
            v137 = InternalUtil.invokeMethodHandle();
            v137 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(a1, 28725, v70);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v35 = v33.booleanValue();
        v143 = v35;
        if ((v35 != 0) || (arg0[0] != 0)) {
            if (arg0[0] != 0) {
                v142 = arg0[0].toLowerCase(&Locale.ROOT);
                return null;
            }
            // goto LABEL_84;
        }
        if (((int)(NativeSupport.raw(28728, v141))) != 0) {
            return null;
        }
        v75 = NativeSupport.newString(0);
        v141 = v75.intern();
        v131 = NewGlobalRef(v141);
        sub_46EF4360ED20(a1, 28728, v131);
        return null;
        v77 = NativeSupport.exceptionOccurred();
        v79 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_89;
        }
        if ((NativeSupport.raw(a1, v77, IllegalArgumentException.class)) == 0) {
            // label LABEL_89:
            v93 = env;
            // goto LABEL_90;
        }
        if (((int)(NativeSupport.raw(28729, v137))) == 0) {
            v98 = Object.lookup();
            return null;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v106 = MethodType.methodType();
            return null;
            v98.findStatic();
            return null;
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, Object.class);
            v111[1] = Long.TYPE;
            v111[2] = Long.TYPE;
            v122 = MethodType.methodType();
            v124 = new Object[3];
            v124[0] = v98;
            v124[1] = "\u00ca";
            v124[2] = v122;
            v137 = InternalUtil.invokeMethodHandle();
            v137 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(a1, 28729, v130);
        }
        v81 = new Object[3];
        v81[0] = v77;
        v87 = Long.valueOf();
        v81[1] = v87;
        v88 = Long.valueOf();
        v81[2] = v88;
        v92 = InternalUtil.invokeSpread();
        if (v92 != 0) {
            v93 = env;
            // label LABEL_90:
            NativeSupport.raw(a1, v92);
            return null;
        }
        // goto LABEL_84;
    }

    // native EA: 0x46ef3cf6be00  (([Ljava/lang/Object;)La/RD;)
    // lift confidence: medium
    private RD W(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v29;
            long v31;
            long v38;
            long v43;
            long v49;
            long v52;
            long v54;
            long v60;
            Object[] v63 = new Object[10];

        if (arg0 == 0) {
            // label LABEL_22:
            // goto LABEL_25;
        }
        if (arg0.length <= 0) {
            // goto LABEL_25;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_25:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_22;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(28730, stack))) == 0) {
            v29 = Object.lookup();
            return null;
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v38 = MethodType.methodType();
            return null;
            v43 = new Class[2];
            v49 = GetStaticObjectField(Long.class);
            v43[0] = v49;
            v43[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v29;
            v54[1] = "\u00ca";
            v54[2] = v52;
            v60 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3cf6c810  ((JLa/sv;)V)
    // lift confidence: low
    private void lambda$clearCommand$0(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticObjectMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x306, GetArrayLength x17, GetStaticLongField x1, GetStaticObjectField x89, NewGlobalRef x30, NewIntArray x1, NewObjectArray x121, NewStringUTF x60, SetIntArrayRegion x17, SetObjectArrayElement x303, ThrowNew x20
        return;
    }

    // native EA: 0x46ef3cf7e450  ((JLa/sv;)V)
    // lift confidence: low
    private void lambda$showCommand$1(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x1, CallStaticVoidMethodA x2, ExceptionCheck x739, GetArrayLength x38, GetStaticLongField x1, GetStaticObjectField x208, IsInstanceOf x1, NewGlobalRef x73, NewIntArray x3, NewObjectArray x293, NewStringUTF x146, SetIntArrayRegion x38, SetObjectArrayElement x759, ThrowNew x46
        return;
    }

    // native EA: 0x46ef3cfab970  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$showCommand$0(CFz arg0) {
        return;
    }

    // native EA: 0x46ef3cfab980  ((JLa/sv;)V)
    // lift confidence: low
    private void lambda$hideCommand$1(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x1, CallStaticVoidMethodA x2, ExceptionCheck x759, GetArrayLength x39, GetStaticLongField x1, GetStaticObjectField x214, IsInstanceOf x1, NewGlobalRef x75, NewIntArray x3, NewObjectArray x301, NewStringUTF x150, SetIntArrayRegion x39, SetObjectArrayElement x779, ThrowNew x47
        return;
    }

    // native EA: 0x46ef3cfda260  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$hideCommand$0(CFz arg0) {
        return;
    }

    // native EA: 0x46ef3cfda270  ((JLa/sv;)V)
    // lift confidence: low
    private void lambda$removeCommand$1(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x1, CallStaticVoidMethodA x2, ExceptionCheck x779, GetArrayLength x40, GetStaticLongField x1, GetStaticObjectField x220, IsInstanceOf x1, NewGlobalRef x77, NewIntArray x3, NewObjectArray x309, NewStringUTF x154, SetIntArrayRegion x40, SetObjectArrayElement x799, ThrowNew x48
        return;
    }

    // native EA: 0x46ef3d009f10  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$removeCommand$0(CFz arg0) {
        return;
    }

    // native EA: 0x46ef3d009f20  ((JLa/sv;)V)
    // lift confidence: low
    private void lambda$dynamicEntityCommand$1(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x3, CallStaticObjectMethodA x3, CallStaticVoidMethodA x2, ExceptionCheck x887, ExceptionClear x98, ExceptionOccurred x50, GetArrayLength x44, GetStaticLongField x1, GetStaticObjectField x248, IsInstanceOf x60, NewGlobalRef x87, NewIntArray x3, NewObjectArray x351, NewStringUTF x174, SetIntArrayRegion x44, SetObjectArrayElement x906, Throw x52, ThrowNew x58
        return;
    }

    // native EA: 0x46ef3d041f80  ((La/CFz;)V)
    // lift confidence: medium
    private void lambda$dynamicEntityCommand$0(CFz arg0) {
            long v10;
            long v11;

        v11 = self.Q(new Object[0]);
        v10 = arg0.N(v11);
        return;
        // goto LABEL_11;
    }

    // native EA: 0x46ef3d042140  ((JLa/sv;)V)
    // lift confidence: low
    private void lambda$dynamicPositionCommand$3(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x5, CallStaticObjectMethodA x2, CallStaticVoidMethodA x2, ExceptionCheck x1672, ExceptionClear x98, ExceptionOccurred x50, GetArrayLength x81, GetStaticLongField x1, GetStaticObjectField x478, IsInstanceOf x62, NewGlobalRef x165, NewIntArray x3, NewObjectArray x662, NewStringUTF x330, SetIntArrayRegion x81, SetO
        return;
    }

    // native EA: 0x46ef3d0aa670  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$dynamicPositionCommand$2(CFz arg0) {
            long v6;
            long v12;

        v6 = arg0.o();
        if (v6 != 0) {
            v12 = v6.N(CFz.Y);
            return;
        }
        // goto LABEL_10;
    }

    // native EA: 0x46ef3d0aa820  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$dynamicPositionCommand$1(CFz arg0) {
            long v6;
            long v12;

        v6 = arg0.o();
        if (v6 != 0) {
            v12 = v6.N(CFz.Y);
            return;
        }
        // goto LABEL_10;
    }

    // native EA: 0x46ef3d0aa9d0  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$dynamicPositionCommand$0(CFz arg0) {
            long v6;
            long v12;

        v6 = arg0.o();
        if (v6 != 0) {
            v12 = v6.N(CFz.Y);
            return;
        }
        // goto LABEL_10;
    }

    // native EA: 0x46ef3d0aab80  ((JLa/sv;)V)
    // lift confidence: low
    private void lambda$addCommand$4(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x6, CallStaticObjectMethodA x2, CallStaticVoidMethodA x2, ExceptionCheck x1253, ExceptionClear x126, ExceptionOccurred x64, GetArrayLength x61, GetStaticLongField x1, GetStaticObjectField x349, IsInstanceOf x77, NewGlobalRef x123, NewIntArray x4, NewObjectArray x494, NewStringUTF x246, SetIntArrayRegion x61, Set
        return;
    }

    // native EA: 0x46ef3d0f9b30  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$addCommand$3(CFz arg0) {
            long v6;
            long v12;

        v6 = arg0.o();
        if (v6 != 0) {
            v12 = v6.N(CFz.Y);
            return;
        }
        // goto LABEL_10;
    }

    // native EA: 0x46ef3d0f9ce0  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$addCommand$2(CFz arg0) {
            long v6;
            long v12;

        v6 = arg0.o();
        if (v6 != 0) {
            v12 = v6.N(CFz.Y);
            return;
        }
        // goto LABEL_10;
    }

    // native EA: 0x46ef3d0f9e90  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$addCommand$1(CFz arg0) {
            long v6;
            long v12;

        v6 = arg0.o();
        if (v6 != 0) {
            v12 = v6.N(CFz.Y);
            return;
        }
        // goto LABEL_10;
    }

    // native EA: 0x46ef3d0fa040  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$addCommand$0(CFz arg0) {
        return;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d0fa050  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d0fa060  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3d0fa7f0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4CD0;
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
        if (n2.class == 0) {
            // goto LABEL_186;
        }
        if (n2.c == 0) {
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
        if (n2.c == 0) {
            // goto LABEL_183;
        }
        v129 = n2.c.get(v9);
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
        if (n2.class == 0) {
            // goto LABEL_23;
        }
        if (n2.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (n2.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, n2.class, n2.d);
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
        if (((int)(NativeSupport.raw(29151, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 29151, v84);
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
        if (((int)(NativeSupport.raw(29209, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 29209, v108);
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
                    v129 = NativeSupport.raw(a1, n2.class, n2.d);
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
                                    if (n2.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= n2.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(29228, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 29228, v112);
                                    }
                                    if (n2.b[0] == 0) {
                                        break;
                                    }
                                    v129 = n2.b[0].getBytes(v106);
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
                                    v129 = n2.a(v129);
                                    if (n2.c == 0) {
                                        break;
                                    }
                                    v129 = n2.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(29218, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x32006E002F0061);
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
                v30 = sub_46EF4360ED20(a1, 29218, v58);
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

    // native EA: 0x46ef3d0fc4f0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3d0fc5f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = n2.a(v67);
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

    // native EA: 0x46ef3d0fd130  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (n2.class == 0) {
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
        if (n2.class == 0) {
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
        if (((int)(NativeSupport.raw(29258, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 29258, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(29261, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 29261, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(29265, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 29265, v82);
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
            super.<init>(v89, n2.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3d0fe2e0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7FC1;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (n2.f == 0) {
            // goto LABEL_206;
        }
        v158 = n2.f.get(v9);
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
        if (n2.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= n2.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(n2.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(n2.e, v40, 2);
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
        if (n2.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = n2.g.get(v158);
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
            if (((int)(NativeSupport.raw(29277, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 29277, v119);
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
            if (((int)(NativeSupport.raw(29282, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 29282, v125);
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
                        if (((int)(NativeSupport.raw(29292, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x32006E002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 29292, v155);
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
            if (n2.class == 0) {
                // goto LABEL_185;
            }
            if (n2.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (n2.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, n2.class, n2.g);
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
        if (n2.f == 0) {
            // goto LABEL_206;
        }
        v158 = n2.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3d1005c0  ((IJIIJ)I)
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

    // native EA: 0x46ef3d100690  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = n2.b(v73);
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

    // native EA: 0x46ef3d101290  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (n2.class == 0) {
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
        if (((int)(NativeSupport.raw(29310, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 29310, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(29312, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 29312, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(29315, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 29315, v86);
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

    // native EA: 0x46ef3d102500  ((JJ)I)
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
        if (n2.class == 0) {
            // goto LABEL_138;
        }
        if (n2.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (n2.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= n2.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (n2.i[0] != 0) {
            // goto LABEL_7;
        }
        if (n2.class == 0) {
            // goto LABEL_138;
        }
        if (n2.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (n2.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= n2.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((n2.h[0] != 0) && ((n2.h[0] instanceof String) != 0)) {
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
                        v26 = n2.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (n2.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = n2.h[0].toCharArray();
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
                        if (n2.class == 0) {
                            break;
                        }
                        if (n2.i == 0) {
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
                        if (n2.i == 0) {
                            // goto LABEL_135;
                        }
                        n2.i[(int)v6] = v50;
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

    // native EA: 0x46ef3d1033c0  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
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
            long v83;
            long v85;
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
            long v113;
            long v115;
            long v117;
            long v119;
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
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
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
            Object[] v368 = new Object[3];
            Object[] v370 = new Object[3];
            Object[] v372 = new Object[4];
            Object[] v374 = new Object[4];
            Object[] v376 = new Object[5];
            Object[] v379 = new Object[5];
            Object[] v382 = new Object[5];
            Object[] v385 = new Object[4];
            Object[] v387 = new Object[5];
            Object[] v389 = new Object[8];
            Object[] v402 = new Object[8];
            Object[] v405 = new Object[4];
            Object[] v406 = new Object[4];
            Object[] v407 = new Object[8];
            Object[] v409 = new Object[8];
            Object[] v411 = new Object[6];
            Object[] v412 = new Object[6];
            Object[] v413 = new Object[6];
            Object[] v414 = new Object[6];
            Object[] v415 = new Object[6];
            Object[] v416 = new Object[6];
            Object[] v417 = new Object[6];
            Object[] v418 = new Object[6];
            Object[] v419 = new Object[6];
            Object[] v420 = new Object[6];
            Object[] v421 = new Object[6];
            Object[] v422 = new Object[6];
            Object[] v423 = new Object[6];
            Object[] v424 = new Object[6];
            Object[] v425 = new Object[6];
            Object[] v426 = new Object[6];
            Object[] v427 = new Object[13];

        if (((int)(NativeSupport.raw(29349, v292))) != 0) {
            if (n2.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x4D007900520075);
            v292 = v31.intern();
            v33 = NewGlobalRef(v292);
            v292 = sub_46EF4360ED20(env, 29349, v33);
            if (n2.h != 0) {
                // label LABEL_7:
                n2.h[0] = v292;
                if (((int)(NativeSupport.raw(29352, v291))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v35 = NativeSupport.newString(stack);
                    v291 = v35.intern();
                    v37 = NewGlobalRef(v291);
                    v291 = sub_46EF4360ED20(env, 29352, v37);
                }
                n2.h[1] = v291;
                if (((int)(NativeSupport.raw(29355, v290))) != 0) {
                } else {
                    __rdtsc();
                    v38 = NativeSupport.newString(&655480);
                    v290 = v38.intern();
                    v40 = NewGlobalRef(v290);
                    v290 = sub_46EF4360ED20(env, 29355, v40);
                }
                n2.h[2] = v290;
                if (((int)(NativeSupport.raw(29357, v289))) != 0) {
                } else {
                    __rdtsc();
                    v41 = NativeSupport.newString(&0x720051001F0078);
                    v289 = v41.intern();
                    v43 = NewGlobalRef(v289);
                    v289 = sub_46EF4360ED20(env, 29357, v43);
                }
                n2.h[3] = v289;
                if (((int)(NativeSupport.raw(29359, v288))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&3211267);
                    v288 = v44.intern();
                    v46 = NewGlobalRef(v288);
                    v288 = sub_46EF4360ED20(env, 29359, v46);
                }
                n2.h[4] = v288;
                if (((int)(NativeSupport.raw(29361, v287))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x4300430061004E);
                    v287 = v47.intern();
                    v49 = NewGlobalRef(v287);
                    v287 = sub_46EF4360ED20(env, 29361, v49);
                }
                n2.h[5] = v287;
                n2.h[6] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(29363, v286))) != 0) {
                    if (n2.i != 0) {
                        // label LABEL_32:
                        n2.i[6] = v286;
                        if (((int)(NativeSupport.raw(29366, v285))) != 0) {
                        } else {
                            __rdtsc();
                            v53 = NativeSupport.newString(&5570646);
                            v285 = v53.intern();
                            v55 = NewGlobalRef(v285);
                            v285 = sub_46EF4360ED20(env, 29366, v55);
                        }
                        n2.h[7] = v285;
                        if (((int)(NativeSupport.raw(29368, v284))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x59002C00710023);
                            v284 = v56.intern();
                            v58 = NewGlobalRef(v284);
                            v284 = sub_46EF4360ED20(env, 29368, v58);
                        }
                        n2.h[8] = v284;
                        if (((int)(NativeSupport.raw(29370, v283))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0xA006F00250065);
                            v283 = v59.intern();
                            v61 = NewGlobalRef(v283);
                            v283 = sub_46EF4360ED20(env, 29370, v61);
                        }
                        n2.h[9] = v283;
                        if (((int)(NativeSupport.raw(29372, v282))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0xC004000660065);
                            v282 = v62.intern();
                            v64 = NewGlobalRef(v282);
                            v282 = sub_46EF4360ED20(env, 29372, v64);
                        }
                        n2.h[10] = v282;
                        if (((int)(NativeSupport.raw(29374, v281))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x1B0022004E004E);
                            v281 = v65.intern();
                            v67 = NewGlobalRef(v281);
                            v281 = sub_46EF4360ED20(env, 29374, v67);
                        }
                        n2.h[11] = v281;
                        if (((int)(NativeSupport.raw(29376, v280))) != 0) {
                        } else {
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x46003D0036005E);
                            v280 = v68.intern();
                            v70 = NewGlobalRef(v280);
                            v280 = sub_46EF4360ED20(env, 29376, v70);
                        }
                        n2.h[12] = v280;
                        if (((int)(NativeSupport.raw(29380, v279))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x2A006A00300008);
                            v279 = v71.intern();
                            v73 = NewGlobalRef(v279);
                            v279 = sub_46EF4360ED20(env, 29380, v73);
                        }
                        n2.h[13] = v279;
                        if (((int)(NativeSupport.raw(29382, v278))) != 0) {
                        } else {
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x5004800380071);
                            v278 = v74.intern();
                            v76 = NewGlobalRef(v278);
                            v278 = sub_46EF4360ED20(env, 29382, v76);
                        }
                        n2.h[14] = v278;
                        if (((int)(NativeSupport.raw(29384, v277))) != 0) {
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
                            v77 = NativeSupport.newString(stack);
                            v277 = v77.intern();
                            v79 = NewGlobalRef(v277);
                            v277 = sub_46EF4360ED20(env, 29384, v79);
                        }
                        n2.h[15] = v277;
                        if (((int)(NativeSupport.raw(29389, v276))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v80 = NativeSupport.newString(&0x2A00380078001D);
                            v276 = v80.intern();
                            v82 = NewGlobalRef(v276);
                            v276 = sub_46EF4360ED20(env, 29389, v82);
                        }
                        n2.h[16] = v276;
                        if (((int)(NativeSupport.raw(29391, v275))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v83 = NativeSupport.newString(stack);
                            v275 = v83.intern();
                            v85 = NewGlobalRef(v275);
                            v275 = sub_46EF4360ED20(env, 29391, v85);
                        }
                        n2.h[17] = v275;
                        if (((int)(NativeSupport.raw(29394, v274))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v86 = NativeSupport.newString(&0x1000230015001C);
                            v274 = v86.intern();
                            v88 = NewGlobalRef(v274);
                            v274 = sub_46EF4360ED20(env, 29394, v88);
                        }
                        n2.h[18] = v274;
                        if (((int)(NativeSupport.raw(29396, v273))) != 0) {
                        } else {
                            __rdtsc();
                            v90 = NativeSupport.newString(&0x6E0055001B0054);
                            v273 = v90.intern();
                            v92 = NewGlobalRef(v273);
                            v273 = sub_46EF4360ED20(env, 29396, v92);
                        }
                        n2.h[19] = v273;
                        if (((int)(NativeSupport.raw(29398, v272))) != 0) {
                        } else {
                            __rdtsc();
                            v94 = NativeSupport.newString(&0x71002000210043);
                            v272 = v94.intern();
                            v96 = NewGlobalRef(v272);
                            v272 = sub_46EF4360ED20(env, 29398, v96);
                        }
                        n2.h[20] = v272;
                        if (((int)(NativeSupport.raw(29400, v271))) != 0) {
                        } else {
                            __rdtsc();
                            v98 = NativeSupport.newString(&0x1E007E000F0060);
                            v271 = v98.intern();
                            v100 = NewGlobalRef(v271);
                            v271 = sub_46EF4360ED20(env, 29400, v100);
                        }
                        n2.h[21] = v271;
                        if (((int)(NativeSupport.raw(29402, v270))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v102 = NativeSupport.newString(stack);
                            v270 = v102.intern();
                            v104 = NewGlobalRef(v270);
                            v270 = sub_46EF4360ED20(env, 29402, v104);
                        }
                        n2.h[22] = v270;
                        n2.h[23] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(29405, v269))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v113 = NativeSupport.newString(stack);
                            v269 = v113.intern();
                            v115 = NewGlobalRef(v269);
                            v269 = sub_46EF4360ED20(env, 29405, v115);
                        }
                        if (n2.i != 0) {
                            n2.i[23] = v269;
                            if (((int)(NativeSupport.raw(29408, v268))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v117 = NativeSupport.newString(stack);
                                v268 = v117.intern();
                                v119 = NewGlobalRef(v268);
                                v268 = sub_46EF4360ED20(env, 29408, v119);
                            }
                            n2.h[24] = v268;
                            n2.h[25] = Void.TYPE;
                            if (((int)(NativeSupport.raw(29411, v267))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v128 = NativeSupport.newString(stack);
                                v267 = v128.intern();
                                v130 = NewGlobalRef(v267);
                                v267 = sub_46EF4360ED20(env, 29411, v130);
                            }
                            if (n2.i != 0) {
                                n2.i[25] = v267;
                                if (((int)(NativeSupport.raw(29414, v266))) != 0) {
                                } else {
                                    __rdtsc();
                                    v132 = NativeSupport.newString(&0x5F0052000D006C);
                                    v266 = v132.intern();
                                    v134 = NewGlobalRef(v266);
                                    v266 = sub_46EF4360ED20(env, 29414, v134);
                                }
                                n2.h[26] = v266;
                                if (((int)(NativeSupport.raw(29417, v265))) != 0) {
                                } else {
                                    __rdtsc();
                                    v136 = NativeSupport.newString(&0x6A004A004F0063);
                                    v265 = v136.intern();
                                    v138 = NewGlobalRef(v265);
                                    v265 = sub_46EF4360ED20(env, 29417, v138);
                                }
                                n2.h[27] = v265;
                                if (((int)(NativeSupport.raw(29418, v264))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v140 = NativeSupport.newString(stack);
                                    v264 = v140.intern();
                                    v142 = NewGlobalRef(v264);
                                    v264 = sub_46EF4360ED20(env, 29418, v142);
                                }
                                n2.h[28] = v264;
                                if (((int)(NativeSupport.raw(29421, v263))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v144 = NativeSupport.newString(stack);
                                    v263 = v144.intern();
                                    v146 = NewGlobalRef(v263);
                                    v263 = sub_46EF4360ED20(env, 29421, v146);
                                }
                                n2.h[29] = v263;
                                if (((int)(NativeSupport.raw(29424, v262))) != 0) {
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
                                    v148 = NativeSupport.newString(stack);
                                    v262 = v148.intern();
                                    v150 = NewGlobalRef(v262);
                                    v262 = sub_46EF4360ED20(env, 29424, v150);
                                }
                                n2.h[30] = v262;
                                if (((int)(NativeSupport.raw(29429, v261))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v152 = NativeSupport.newString(stack);
                                    v261 = v152.intern();
                                    v154 = NewGlobalRef(v261);
                                    v261 = sub_46EF4360ED20(env, 29429, v154);
                                }
                                n2.h[31] = v261;
                                if (((int)(NativeSupport.raw(29432, v260))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v156 = NativeSupport.newString(stack);
                                    v260 = v156.intern();
                                    v158 = NewGlobalRef(v260);
                                    v260 = sub_46EF4360ED20(env, 29432, v158);
                                }
                                n2.h[32] = v260;
                                if (((int)(NativeSupport.raw(29435, v259))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v160 = NativeSupport.newString(stack);
                                    v259 = v160.intern();
                                    v162 = NewGlobalRef(v259);
                                    v259 = sub_46EF4360ED20(env, 29435, v162);
                                }
                                n2.h[33] = v259;
                                if (((int)(NativeSupport.raw(29438, v258))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v164 = NativeSupport.newString(stack);
                                    v258 = v164.intern();
                                    v166 = NewGlobalRef(v258);
                                    v258 = sub_46EF4360ED20(env, 29438, v166);
                                }
                                n2.h[34] = v258;
                                if (((int)(NativeSupport.raw(29440, v257))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v168 = NativeSupport.newString(stack);
                                    v257 = v168.intern();
                                    v170 = NewGlobalRef(v257);
                                    v257 = sub_46EF4360ED20(env, 29440, v170);
                                }
                                n2.h[35] = v257;
                                if (((int)(NativeSupport.raw(29442, v256))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v172 = NativeSupport.newString(stack);
                                    v256 = v172.intern();
                                    v174 = NewGlobalRef(v256);
                                    v256 = sub_46EF4360ED20(env, 29442, v174);
                                }
                                n2.h[36] = v256;
                                if (((int)(NativeSupport.raw(29444, v255))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v176 = NativeSupport.newString(stack);
                                    v255 = v176.intern();
                                    v178 = NewGlobalRef(v255);
                                    v255 = sub_46EF4360ED20(env, 29444, v178);
                                }
                                n2.h[37] = v255;
                                if (((int)(NativeSupport.raw(29445, v254))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v180 = NativeSupport.newString(stack);
                                    v254 = v180.intern();
                                    v182 = NewGlobalRef(v254);
                                    v254 = sub_46EF4360ED20(env, 29445, v182);
                                }
                                n2.h[38] = v254;
                                if (((int)(NativeSupport.raw(29448, v253))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v184 = NativeSupport.newString(stack);
                                    v253 = v184.intern();
                                    v186 = NewGlobalRef(v253);
                                    v253 = sub_46EF4360ED20(env, 29448, v186);
                                }
                                n2.h[39] = v253;
                                if (((int)(NativeSupport.raw(29450, v252))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v188 = NativeSupport.newString(stack);
                                    v252 = v188.intern();
                                    v190 = NewGlobalRef(v252);
                                    v252 = sub_46EF4360ED20(env, 29450, v190);
                                }
                                n2.h[40] = v252;
                                if (((int)(NativeSupport.raw(29454, v251))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v192 = NativeSupport.newString(stack);
                                    v251 = v192.intern();
                                    v194 = NewGlobalRef(v251);
                                    v251 = sub_46EF4360ED20(env, 29454, v194);
                                }
                                n2.h[41] = v251;
                                if (((int)(NativeSupport.raw(29457, v250))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v196 = NativeSupport.newString(stack);
                                    v250 = v196.intern();
                                    v198 = NewGlobalRef(v250);
                                    v250 = sub_46EF4360ED20(env, 29457, v198);
                                }
                                n2.h[42] = v250;
                                if (((int)(NativeSupport.raw(29459, v249))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v200 = NativeSupport.newString(stack);
                                    v249 = v200.intern();
                                    v202 = NewGlobalRef(v249);
                                    v249 = sub_46EF4360ED20(env, 29459, v202);
                                }
                                n2.h[43] = v249;
                                if (((int)(NativeSupport.raw(29460, v248))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v204 = NativeSupport.newString(stack);
                                    v248 = v204.intern();
                                    v206 = NewGlobalRef(v248);
                                    v248 = sub_46EF4360ED20(env, 29460, v206);
                                }
                                n2.h[44] = v248;
                                if (((int)(NativeSupport.raw(29462, v247))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v208 = NativeSupport.newString(stack);
                                    v247 = v208.intern();
                                    v210 = NewGlobalRef(v247);
                                    v247 = sub_46EF4360ED20(env, 29462, v210);
                                }
                                n2.h[45] = v247;
                                if (((int)(NativeSupport.raw(29463, v246))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v212 = NativeSupport.newString(stack);
                                    v246 = v212.intern();
                                    v214 = NewGlobalRef(v246);
                                    v246 = sub_46EF4360ED20(env, 29463, v214);
                                }
                                n2.h[46] = v246;
                                if (((int)(NativeSupport.raw(29464, v245))) != 0) {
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
                                    v216 = NativeSupport.newString(stack);
                                    v245 = v216.intern();
                                    v218 = NewGlobalRef(v245);
                                    v245 = sub_46EF4360ED20(env, 29464, v218);
                                }
                                n2.h[47] = v245;
                                if (((int)(NativeSupport.raw(29465, v244))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v220 = NativeSupport.newString(stack);
                                    v244 = v220.intern();
                                    v222 = NewGlobalRef(v244);
                                    v244 = sub_46EF4360ED20(env, 29465, v222);
                                }
                                n2.h[48] = v244;
                                if (((int)(NativeSupport.raw(29466, v243))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v224 = NativeSupport.newString(stack);
                                    v243 = v224.intern();
                                    v226 = NewGlobalRef(v243);
                                    v243 = sub_46EF4360ED20(env, 29466, v226);
                                }
                                n2.h[49] = v243;
                                if (((int)(NativeSupport.raw(29467, v242))) != 0) {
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
                                    v228 = NativeSupport.newString(&0x7F0069006E0034);
                                    v242 = v228.intern();
                                    v230 = NewGlobalRef(v242);
                                    v242 = sub_46EF4360ED20(env, 29467, v230);
                                }
                                n2.h[50] = v242;
                                if (((int)(NativeSupport.raw(29468, v241))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v232 = NativeSupport.newString(stack);
                                    v241 = v232.intern();
                                    v234 = NewGlobalRef(v241);
                                    v241 = sub_46EF4360ED20(env, 29468, v234);
                                }
                                n2.h[51] = v241;
                                if (((int)(NativeSupport.raw(29470, v240))) != 0) {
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
                                    v236 = NativeSupport.newString(stack);
                                    v240 = v236.intern();
                                    v238 = NewGlobalRef(v240);
                                    v240 = sub_46EF4360ED20(env, 29470, v238);
                                }
                                n2.h[52] = v240;
                                return;
                            }
        }
                        // label LABEL_217:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v286 = v50.intern();
                    v52 = NewGlobalRef(v286);
                    v286 = sub_46EF4360ED20(env, 29363, v52);
                    if (n2.i != 0) {
                        // goto LABEL_32;
                    }
                }
                // goto LABEL_217;
            }
        }
        // goto LABEL_217;
    }

    // native EA: 0x46ef3d1088d0  ((JJ)Ljava/lang/Class;)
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

        v53 = n2.a(arg0);
        v54 = v53;
        if (n2.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= n2.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((n2.h[0] == 0) || (v15 = n2.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((n2.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (n2.class == 0) {
            // goto LABEL_41;
        }
        if (n2.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (n2.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, n2.class, n2.i);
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
        if (n2.class == 0) {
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
        if (n2.class == 0) {
            // goto LABEL_41;
        }
        if (n2.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, n2.class, n2.h);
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

    // native EA: 0x46ef3d1090b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d109530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (n2.class == 0) {
            // goto LABEL_4;
        }
        if (n2.a == 0) {
            // goto LABEL_4;
        }
        v30 = n2.a(arg0);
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
                if (n2.class == 0) {
                    // goto LABEL_4;
                }
                if (n2.b == 0) {
                    // goto LABEL_4;
                }
                v30 = n2.b(v30);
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

    // native EA: 0x46ef3d109910  ((JJ)Ljava/lang/reflect/Field;)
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

        if (n2.class == 0) {
            // goto LABEL_4;
        }
        if (n2.a == 0) {
            // goto LABEL_4;
        }
        v150 = n2.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n2.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (n2.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= n2.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (n2.h[0] != 0) {
            v16 = n2.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (n2.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (n2.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < n2.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (n2.i[0] != 0) {
                        v150 = n2.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (n2.i[0] != 0) {
                            v150 = n2.i[0].substring(v151);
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
                            if (n2.class == 0) {
                                // goto LABEL_4;
                            }
                            if (n2.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = n2.b(v150);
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
                            if (n2.i[0] != 0) {
                                v150 = n2.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (n2.i[0] != 0) {
                                    v150 = n2.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (n2.i[0] != 0) {
                                        v150 = n2.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = n2.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (n2.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = n2.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (n2.h == 0) {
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
                                                if (n2.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                n2.h[(int)v151] = v124;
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
                                                        if (n2.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (n2.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = n2.b(v150);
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
                                            if (n2.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = n2.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(29458, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 29458, v94);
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
                                                if (((int)(NativeSupport.raw(29461, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 29461, v148);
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
                                            if (n2.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = n2.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = n2.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (n2.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (n2.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = n2.b(&0x739359D022FD0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = n2.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (n2.class == 0) {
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
        v108 = n2.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (n2.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = n2.h[0].getKey();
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

    // native EA: 0x46ef3d10b8f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d10c070  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (n2.class == 0) {
            // goto LABEL_4;
        }
        if (n2.a == 0) {
            // goto LABEL_4;
        }
        v37 = n2.a(arg0);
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
                if (n2.class == 0) {
                    // goto LABEL_4;
                }
                if (n2.b == 0) {
                    // goto LABEL_4;
                }
                v37 = n2.b(v37);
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

    // native EA: 0x46ef3d10c4d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (n2.class == 0) {
            // goto LABEL_4;
        }
        if (n2.a == 0) {
            // goto LABEL_4;
        }
        v315 = n2.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n2.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (n2.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= n2.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((n2.h[0] == 0) || (v16 = n2.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = n2.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (n2.h[0] != 0) {
                v315 = n2.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (n2.class == 0) {
            // goto LABEL_4;
        }
        if (n2.b == 0) {
            // goto LABEL_4;
        }
        v315 = n2.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (n2.class == 0) {
                    // goto LABEL_4;
                }
                if (n2.b == 0) {
                    // goto LABEL_4;
                }
                v315 = n2.b(v315);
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
        if (n2.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (n2.a == 0) {
                // goto LABEL_4;
            }
            v315 = n2.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(29469, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 29469, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = n2.b(&0x739359D022FD0);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (n2.class == 0) {
                                // goto LABEL_4;
                            }
                            if (n2.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = n2.b(v315);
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
                        if (n2.h == 0) {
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
                        if (n2.h == 0) {
                            // goto LABEL_289;
                        }
                        n2.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(29471, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 29471, v172);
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
                        if (((int)(NativeSupport.raw(29472, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 29472, v197);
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
                        if (n2.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = n2.h[0].getName();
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
                        if (n2.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = n2.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(29473, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 29473, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (n2.class == 0) {
                            // goto LABEL_4;
                        }
                        if (n2.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = n2.b(&0x739359D022FD0);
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
            if (n2.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3d10f9f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 238) {
            if ((((int)v138) != 67) && (((int)v138) != 102)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 251) || (((int)v138) == 239)) {
            // label LABEL_11:
            if (n2.class == 0) {
                // goto LABEL_22;
            }
            if (n2.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (n2.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, n2.class, n2.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (n2.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, n2.class, n2.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (n2.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, n2.class, n2.a, arg4);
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
                        case 67:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 239:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 102:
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
        if (n2.class == 0) {
            // goto LABEL_22;
        }
        if (n2.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, n2.class, n2.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (n2.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, n2.class, n2.h);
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
        if (n2.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, n2.class, n2.a, arg4);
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
                                if (v138 == 202) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 84) {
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
        if (((int)(NativeSupport.raw(29477, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 29477, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(29478, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 29478, v110);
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
        if (((int)(NativeSupport.raw(29479, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 29479, v113);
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

    // native EA: 0x46ef3d111810  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = n2.a(arg0);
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

    // native EA: 0x46ef3d111e90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (n2.class == 0) {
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
        if (n2.class == 0) {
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
        if (((int)(NativeSupport.raw(29474, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 29474, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(29475, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 29475, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(29476, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 29476, v79);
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
            super.<init>(v86, n2.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d113040  (()V)
    // lift confidence: low
    private static void _8a84af957f0372021b1ca98dbcf83ec5() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v46;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v81;
            int v84;
            int v88;
            long v89;
            int v93;
            long v99;
            long v100;
            long v102;
            long v111;
            int v113;
            int v116;
            int v117;
            int v124;
            long v125;
            long v127;
            int v130;
            long v131;
            int v136;
            long v143;
            long v150;
            long v155;
            long v156;
            long v158;
            long v163;
            long v164;
            long v166;
            long v170;
            long v174;
            int v175;
            int v176;
            long v183;
            int v184;
            long v193;
            long v198;
            long v200;
            long v201;
            long v203;
            long v217;
            long v218;
            long v220;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            int v256;
            int v258;
            long v260;
            int v261;
            long v263;
            int v264;
            long v266;
            int v267;
            long v269;
            int v270;
            int v272;
            int v276;
            long v277;
            int v278;
            long v279;
            int v280;
            long v281;
            int v282;
            long v283;
            int v284;
            long v285;
            int v286;
            long v287;
            int v288;
            long v289;
            int v290;
            long v291;
            int v292;
            long v304;
            long v311;
            long v313;
            long v315;
            long v316;
            long v318;
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            int v342;
            int v345;
            long v354;
            long v361;
            long v362;
            long v363;
            long v364;
            long v367;
            long v368;
            long v369;
            long v370;
            long v372;
            long v373;
            long v374;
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
            int v465;
            int v468;
            Object[] v469 = new Object[2];
            Object[] v471 = new Object[2];
            Object[] v473 = new Object[2];
            Object[] v475 = new Object[4];
            Object[] v477 = new Object[4];
            Object[] v478 = new Object[8];
            Object[] v480 = new Object[6];
            Object[] v481 = new Object[84];
            Object[] v483 = new Object[143];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v361 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v361 == 0) {
            // goto LABEL_374;
        }
        v361 = v361.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.qx == 0) {
            // goto LABEL_4;
        }
        v361 = odd.qx(v361);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n2.class == 0) {
            // goto LABEL_4;
        }
        if (n2.a == 0) {
            // goto LABEL_4;
        }
        n2.a = v361;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v361 = 53;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v361 = new Object[(int)v361];
        if (v361 == 0) {
            // goto LABEL_4;
        }
        if (n2.h == 0) {
            // goto LABEL_4;
        }
        n2.h = v361;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v361 = 53;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v361 = new String[(int)v361];
        if (v361 == 0) {
            // goto LABEL_4;
        }
        if (n2.i == 0) {
            // goto LABEL_4;
        }
        n2.i = v361;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n2.a == 0) {
            // goto LABEL_4;
        }
        n2.a();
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
        v363.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_374;
        }
        super.<init>(v363);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n2.class == 0) {
            // goto LABEL_4;
        }
        if (n2.d == 0) {
            // goto LABEL_4;
        }
        n2.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n2.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = n2.a ^ 0xCBA8AEDAB5B;
        if (((int)(NativeSupport.raw(29483, v399))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v399 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v399);
            v31 = sub_46EF4360ED20(env, 29483, v51);
        }
        v361 = Cipher.getInstance(v31);
        v362 = (int)(((int)(v361 >>> 32)) >>> 32);
        v362 = 2;
        if (((int)(NativeSupport.raw(29484, v398))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v398 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v398);
            v36 = sub_46EF4360ED20(env, 29484, v54);
        }
        v363.m256i_i64[0] = v36;
        v363.m256i_i64[0] = SecretKeyFactory.getInstance(v363);
        v363.m256i_i32[2] = 8;
        v40 = new byte[8];
        v363.m256i_i64[1] = v40;
        if (v40 != 0) {
            v363.m256i_i64[2] = v40;
            v363.m256i_i32[6] = 0;
            v42 = HIBYTE(n2.a);
            v364 = (int)(((int)(v42 >>> 32)) >>> 32);
            v373 = (byte)v42;
            v364 = (byte)v42;
            if ((v363.m256i_i32[6] >= v40.length) || (v363.m256i_i32[6] < 0)) {
                // goto LABEL_362;
            }
            NativeSupport.setByteArrayRegion(v40, v363.m256i_u32[6], 1, v364);
            do {
                v363.m256i_i64[2] = v363.m256i_i64[1];
                v363.m256i_i32[6] = 1;
                v364 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v363.m256i_i64[1] == 0) {
                    // goto LABEL_374;
                }
                v58 = v363.m256i_i64[1].length;
                if ((v363.m256i_i32[6] >= v58) || (v363.m256i_i32[6] < 0)) {
                    // goto LABEL_362;
                }
                NativeSupport.setByteArrayRegion(v363.m256i_i64[1], v363.m256i_u32[6], 1, v364);
                if (0 >= 0xFF) {
                    v468 = *v363.m256i_i8;
                    *v363.m256i_i8 = v468;
                } else {
                    v56 = 0 + 1;
                }
                v363.m256i_i32[4] = ++v46;
                v363.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v363.m256i_i64[2] = new DESKeySpec();
            if (v363.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v363.m256i_u64[2]) = *(v363.m256i_u64[1]);
            v363.m256i_i64[1] = v363.m256i_i64[3];
            v363.m256i_i64[2] = v363.m256i_i64[3];
            v363.m256i_i64[3] = v363.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v363.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v363.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v363.m256i_i64[0] == 0) {
                // goto LABEL_374;
            }
            v363.m256i_i64[0] = v363.m256i_i64[0].generateSecret(v363.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v363.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v363.m256i_i64[2] = v65;
            v363.m256i_i32[6] = 8;
            v363.m256i_i64[3] = new byte[8];
            if (v363.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v363.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v363.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v361 == 0) {
                // goto LABEL_374;
            }
            v361.init(v362);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v361 = 20;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v361];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v361 = 0;
            if (((int)(NativeSupport.raw(29486, v397))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v397 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v397);
                v74 = sub_46EF4360ED20(env, 29486, v77);
            }
            v361 = sub_46EF4360F510(env, v74);
            // label LABEL_95:
            v367 = v56;
            v88 = (-1) + 1;
            v362 = (-1) + 1;
            v89 = (int)(((int)(v362 >>> 32)) >>> 32);
            v363.m256i_i32[2] = 16;
            v89 = (16 + (-1)) + 1;
            v363.m256i_i64[0] = v89;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v74 == 0) {
                // goto LABEL_374;
            }
            v361 = v74.substring(v362);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v369 = v367;
                v388 = 0;
                v370 = v361;
                v362 = -1;
                if (((int)(NativeSupport.raw(29502, v395))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v100 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v395 = v100.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v102 = NewGlobalRef(v395);
                    v99 = sub_46EF4360ED20(env, 29502, v102);
                }
                v363.m256i_i64[0] = v99;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v361 == 0) {
                    // goto LABEL_374;
                }
                v362 = v361.getBytes(v363);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v363.m256i_i64[0] = v362;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v361 == 0) {
                    // goto LABEL_374;
                }
                v362 = v361.doFinal(v363);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (n2.class == 0) {
                    // goto LABEL_4;
                }
                if (n2.a == 0) {
                    // goto LABEL_4;
                }
                v362 = n2.a(v362);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v362 == 0) {
                    // goto LABEL_374;
                }
                v362 = v362.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v369) >= 0xFF) {
                    v111 = v362;
                } else {
                    v113 = v369 + 1;
                }
                v372 = v113;
                v363.m256i_i32[0] = v388;
                v363.m256i_i64[0] = v362;
                if (((int)v111) == 0) {
                    break;
                }
                if (v72 == 0) {
                    // goto LABEL_374;
                }
                v72[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v361 = v88 + 16;
                v116 = v88 + 16;
                v362 = __PAIR64__((int)(v361 >>> 32), v370);
                if ((v88 + 16) < ((int)v370)) {
                    v362 = v116;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v74 == 0) {
                        // goto LABEL_374;
                    }
                    v361 = v74.charAt(v362);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v136 = v388 + 1;
                    v81 = v372 + 1;
                    v84 = v388 + 1;
                    if (((int)v372) == 255) {
                    }
                    // goto LABEL_95;
                }
                if (((int)(NativeSupport.raw(29492, v396))) != 0) {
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
                    v125 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v396 = v125.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v127 = NewGlobalRef(v396);
                    v74 = sub_46EF4360ED20(env, 29492, v127);
                }
                v361 = sub_46EF4360F510(env, v74);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_146:
                v367 = v372;
                v130 = (-1) + 1;
                v362 = v130;
                v131 = (int)(((int)(v362 >>> 32)) >>> 32);
                v363.m256i_i32[2] = 16;
                v131 = 16 + v130;
                v363.m256i_i64[0] = v131;
                if (v74 == 0) {
                    // goto LABEL_374;
                }
                v361 = v74.substring(v362);
                v93 = v388 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v367 == 0) {
                // goto LABEL_374;
            }
            v367[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v361 = v88 + 16;
            v117 = v88 + 16;
            v362 = __PAIR64__((int)(v361 >>> 32), v370);
            if ((v88 + 16) < ((int)v370)) {
                v362 = v117;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v361 == 0) {
                    // goto LABEL_374;
                }
                v361 = v361.charAt(v362);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v372) == 255) {
                } else {
                    v124 = v372 + 1;
                }
                // goto LABEL_146;
            }
            n2.b = v367;
            v143 = new ConcurrentHashMap();
            if (v143 != 0) {
                if (v143 == 0) {
                    // goto LABEL_374;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (n2.class == 0) {
                    // goto LABEL_4;
                }
                if (n2.c == 0) {
                    // goto LABEL_4;
                }
                n2.c = v143;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v150 = new HashMap();
                if (v150 == 0) {
                    // goto LABEL_4;
                }
                v363.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v150 == 0) {
                    // goto LABEL_374;
                }
                super.<init>(v363);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (n2.class == 0) {
                    // goto LABEL_4;
                }
                if (n2.g == 0) {
                    // goto LABEL_4;
                }
                n2.g = v150;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(29505, v394))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v156 = NativeSupport.newString(stack);
                    v394 = v156.intern();
                    v158 = NewGlobalRef(v394);
                    v155 = sub_46EF4360ED20(env, 29505, v158);
                    // goto LABEL_182;
                    // goto LABEL_4;
                }
                // label LABEL_182:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v361 = Cipher.getInstance(v155);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v362 = (int)(((int)(v361 >>> 32)) >>> 32);
                v362 = 2;
                if (((int)(NativeSupport.raw(29507, v393))) == 0) {
                    __rdtsc();
                    v164 = NativeSupport.newString(&4522052);
                    v393 = v164.intern();
                    v166 = NewGlobalRef(v393);
                    v163 = sub_46EF4360ED20(env, 29507, v166);
                    // goto LABEL_191;
                    // goto LABEL_4;
                }
                // label LABEL_191:
                v363.m256i_i64[0] = v163;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v363.m256i_i64[0] = SecretKeyFactory.getInstance(v363);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v363.m256i_i32[2] = 8;
                v170 = new byte[8];
                v363.m256i_i64[1] = v170;
                if (v170 == 0) {
                    // goto LABEL_4;
                }
                v363.m256i_i64[2] = v170;
                v363.m256i_i32[6] = 0;
                v364 = __PAIR64__((int)(v42 >>> 32), v373);
                if ((v363.m256i_i32[6] < v170.length) && (v363.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v170, v363.m256i_u32[6], 1, v364);
                    do {
                        v363.m256i_i64[2] = v363.m256i_i64[1];
                        v368 = 1;
                        v363.m256i_i32[6] = 1;
                        v183 = ((long)(v30 << 8)) >> 56;
                        v364 = (int)(((int)(v183 >>> 32)) >>> 32);
                        v364 = (byte)v183;
                        if (v363.m256i_i64[1] == 0) {
                            // goto LABEL_374;
                        }
                        v184 = v363.m256i_i64[1].length;
                        if ((v363.m256i_i32[6] >= v184) || (v363.m256i_i32[6] < 0)) {
                            // goto LABEL_362;
                        }
                        NativeSupport.setByteArrayRegion(v363.m256i_i64[1], v363.m256i_u32[6], 1, v364);
                        if (v372 >= 0xFF) {
                            v465 = *v363.m256i_i8;
                            *v363.m256i_i8 = v465;
                        } else {
                            ++v176;
                        }
                        v175 = v368 + 1;
                        v363.m256i_i32[4] = v368 + 1;
                        v363.m256i_i32[6] = 8;
                        v174 = 8 + 8;
                        v370 = 0;
                    } while (v174 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v363.m256i_i64[2] = new DESKeySpec();
                    if (v363.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v363.m256i_u64[2]) = *(v363.m256i_u64[1]);
                    v363.m256i_i64[1] = v363.m256i_i64[3];
                    v363.m256i_i64[2] = v363.m256i_i64[3];
                    v363.m256i_i64[3] = v363.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v363.m256i_i64[2] != 0) {
                        super.<init>(v363.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v363.m256i_i64[0] != 0) {
                            v363.m256i_i64[0] = v363.m256i_i64[0].generateSecret(v363.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v193 = new IvParameterSpec();
                            v363.m256i_i64[1] = v193;
                            if (v193 == 0) {
                                // goto LABEL_4;
                            }
                            v363.m256i_i64[2] = v193;
                            v363.m256i_i32[6] = 8;
                            v363.m256i_i64[3] = new byte[8];
                            if (v363.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v363.m256i_i64[2] != 0) {
                                super.<init>(v363.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v361 != 0) {
                                    v361.init(v362);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v361 = 69;
                                    v198 = new long[69];
                                    if (v198 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v361 = 0;
                                    if (((int)(NativeSupport.raw(29511, v392))) != 0) {
                                        // goto LABEL_232;
                                    }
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
                                    v201 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v392 = v201.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v203 = NewGlobalRef(v392);
                                    v200 = sub_46EF4360ED20(env, 29511, v203);
                                    // label LABEL_232:
                                    v361 = sub_46EF4360F510(env, v200);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v362 = 0;
                                    v363.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_235:
                                    v374 = v361;
                                    v368 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v200 != 0) {
                                        v361 = v200.substring(v362);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(29533, v391))) != 0) {
                                            // goto LABEL_243;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v218 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v391 = v218.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v220 = NewGlobalRef(v391);
                                        v217 = sub_46EF4360ED20(env, 29533, v220);
                                        // label LABEL_243:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v361 != 0) {
                                            v361 = v361.getBytes(v217);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v362 = 0;
                                            v363.m256i_i64[0] = v361;
                                            v363.m256i_i32[2] = 0;
                                            if (v361 != 0) {
                                                if ((v363.m256i_i32[2] < v361.length) && (v363.m256i_i32[2] >= 0)) {
                                                    v224 = GetPrimitiveArrayCritical(v361, 0);
                                                    v363.m256i_i32[0] = *(v224 + v363.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v361, v224, 2);
                                                    v363.m256i_i64[0] = ((long)v363.m256i_u32[0]) << 56;
                                                    v363.m256i_i64[1] = v361;
                                                    v363.m256i_i32[4] = 1;
                                                    if ((v363.m256i_i32[4] < v361.length) && (v363.m256i_i32[4] >= 0)) {
                                                        v226 = GetPrimitiveArrayCritical(v361, 0);
                                                        v363.m256i_i32[2] = *(v226 + v363.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v361, v226, 2);
                                                        v363.m256i_i64[2] = 2;
                                                        v363.m256i_i64[0] = ((long)v363.m256i_u8[8]) << 48;
                                                        v363.m256i_i64[1] = v361;
                                                        if ((v363.m256i_i32[4] < v361.length) && (v363.m256i_i32[4] >= 0)) {
                                                            v228 = GetPrimitiveArrayCritical(v361, 0);
                                                            v363.m256i_i32[2] = *(v228 + v363.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v361, v228, 2);
                                                            v363.m256i_i64[2] = 3;
                                                            v363.m256i_i64[0] = ((long)v363.m256i_u8[8]) << 40;
                                                            v363.m256i_i64[1] = v361;
                                                            if ((v363.m256i_i32[4] < v361.length) && (v363.m256i_i32[4] >= 0)) {
                                                                v230 = GetPrimitiveArrayCritical(v361, 0);
                                                                v363.m256i_i32[2] = *(v230 + v363.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v361, v230, 2);
                                                                v363.m256i_i64[2] = 4;
                                                                v363.m256i_i64[0] = ((long)v363.m256i_u8[8]) << 32;
                                                                v363.m256i_i64[1] = v361;
                                                                if ((v363.m256i_i32[4] < v361.length) && (v363.m256i_i32[4] >= 0)) {
                                                                    v232 = GetPrimitiveArrayCritical(v361, 0);
                                                                    v363.m256i_i32[2] = *(v232 + v363.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v361, v232, 2);
                                                                    v363.m256i_i64[2] = 5;
                                                                    v363.m256i_i64[0] = (int)(v363.m256i_i32[2] << 24);
                                                                    v363.m256i_i64[1] = v361;
                                                                    if ((v363.m256i_i32[4] < v361.length) && (v363.m256i_i32[4] >= 0)) {
                                                                        v234 = GetPrimitiveArrayCritical(v361, 0);
                                                                        v363.m256i_i32[2] = *(v234 + v363.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v361, v234, 2);
                                                                        v363.m256i_i64[2] = 6;
                                                                        v363.m256i_i64[0] = v363.m256i_u8[8] << 16;
                                                                        v363.m256i_i64[1] = v361;
                                                                        if ((v363.m256i_i32[4] < v361.length) && (v363.m256i_i32[4] >= 0)) {
                                                                            v236 = GetPrimitiveArrayCritical(v361, 0);
                                                                            v363.m256i_i32[2] = *(v236 + v363.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v361, v236, 2);
                                                                            v363.m256i_i64[2] = 7;
                                                                            v363.m256i_i64[0] = (int)(v363.m256i_i16[4] << 8);
                                                                            v363.m256i_i64[1] = v361;
                                                                            if ((v363.m256i_i32[4] < v361.length) && (v363.m256i_i32[4] >= 0)) {
                                                                                v238 = GetPrimitiveArrayCritical(v361, 0);
                                                                                v363.m256i_i32[2] = *(v238 + v363.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v361, v238, 2);
                                                                                v363.m256i_i64[0] = v363.m256i_u8[8];
                                                                                v363.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v363.m256i_u64[1]) = *v363.m256i_i8;
                                                                                v363.m256i_i64[0] = v363.m256i_i64[2];
                                                                                v363.m256i_i32[2] = 8;
                                                                                v240 = new byte[8];
                                                                                v363.m256i_i64[1] = v240;
                                                                                if (v240 != 0) {
                                                                                    v387 = 0 + 1;
                                                                                    while (1) {
                                                                                        v373 = v368;
                                                                                        v374 = v374;
                                                                                        v363.m256i_i64[2] = v240;
                                                                                        v363.m256i_i32[6] = 0;
                                                                                        v364 = (int)(SHIBYTE(v363.m256i_i64[1]));
                                                                                        if (v363.m256i_i32[6] >= v240.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v240, v363.m256i_u32[6], 1, v364, String.class);
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v363.m256i_i32[6] = 1;
                                                                                        v364 = (int)(SBYTE6(v363.m256i_i64[1]));
                                                                                        v256 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[6] >= v256) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v363.m256i_i64[1], v363.m256i_u32[6], 1, v364);
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v363.m256i_i32[6] = 2;
                                                                                        v364 = (int)(SBYTE5(v363.m256i_i64[1]));
                                                                                        v258 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[6] >= v258) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v363.m256i_i64[1], v363.m256i_u32[6], 1, v364);
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v363.m256i_i32[6] = 3;
                                                                                        v260 = (int)(v363.m256i_i64[1] >>> 32);
                                                                                        v260 = SBYTE4(v363.m256i_i64[1]);
                                                                                        v261 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[6] >= v261) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v363.m256i_i64[1], v363.m256i_u32[6], 1, v260);
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v363.m256i_i32[6] = 4;
                                                                                        v263 = v363.m256i_i64[1] >> 24;
                                                                                        v263 = SBYTE3(v363.m256i_i64[1]);
                                                                                        v264 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[6] >= v264) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v363.m256i_i64[1], v363.m256i_u32[6], 1, v263);
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v363.m256i_i32[6] = 5;
                                                                                        v266 = v363.m256i_i64[1] >> 16;
                                                                                        v266 = SBYTE2(v363.m256i_i64[1]);
                                                                                        v267 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[6] >= v267) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v363.m256i_i64[1], v363.m256i_u32[6], 1, v266);
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v363.m256i_i32[6] = 6;
                                                                                        v269 = v363.m256i_i64[1] >> 8;
                                                                                        v269 = SBYTE1(v363.m256i_i64[1]);
                                                                                        v270 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[6] >= v270) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v363.m256i_i64[1], v363.m256i_u32[6], 1, v269);
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v363.m256i_i32[6] = 7;
                                                                                        v364 = (int)(((int)(v363.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v364 = (byte)v363.m256i_i64[1];
                                                                                        v272 = v363.m256i_i64[1].length;
                                                                                        if ((v363.m256i_i32[6] >= v272) || (v363.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v363.m256i_i64[1], v363.m256i_u32[6], 1, v364);
                                                                                        v363.m256i_i64[1] = v361;
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v363.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v363.m256i_i64[1] = v363.m256i_i64[1].doFinal(v363.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v363.m256i_i32[4] = 0;
                                                                                        if (v363.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v276 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[4] >= v276) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v277 = GetPrimitiveArrayCritical(v363.m256i_i64[1], 0);
                                                                                        v363.m256i_i32[2] = *(v277 + v363.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v363.m256i_i64[1], v277, 2);
                                                                                        v363.m256i_i64[1] = ((long)v363.m256i_u32[2]) << 56;
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v363.m256i_i32[6] = 1;
                                                                                        v278 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[6] >= v278) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v279 = GetPrimitiveArrayCritical(v363.m256i_i64[1], 0);
                                                                                        v363.m256i_i32[4] = *(v279 + v363.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v363.m256i_i64[1], v279, 2);
                                                                                        v363.m256i_i64[3] = 2;
                                                                                        v363.m256i_i64[1] = ((long)v363.m256i_u8[16]) << 48;
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v280 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[6] >= v280) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v281 = GetPrimitiveArrayCritical(v363.m256i_i64[1], 0);
                                                                                        v363.m256i_i32[4] = *(v281 + v363.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v363.m256i_i64[1], v281, 2);
                                                                                        v363.m256i_i64[3] = 3;
                                                                                        v363.m256i_i64[1] = ((long)v363.m256i_u8[16]) << 40;
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v282 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[6] >= v282) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v283 = GetPrimitiveArrayCritical(v363.m256i_i64[1], 0);
                                                                                        v363.m256i_i32[4] = *(v283 + v363.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v363.m256i_i64[1], v283, 2);
                                                                                        v363.m256i_i64[3] = 4;
                                                                                        v363.m256i_i64[1] = ((long)v363.m256i_u8[16]) << 32;
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v284 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[6] >= v284) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v285 = GetPrimitiveArrayCritical(v363.m256i_i64[1], 0);
                                                                                        v363.m256i_i32[4] = *(v285 + v363.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v363.m256i_i64[1], v285, 2);
                                                                                        v363.m256i_i64[3] = 5;
                                                                                        v363.m256i_i64[1] = (int)(v363.m256i_i32[4] << 24);
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v286 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[6] >= v286) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v287 = GetPrimitiveArrayCritical(v363.m256i_i64[1], 0);
                                                                                        v363.m256i_i32[4] = *(v287 + v363.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v363.m256i_i64[1], v287, 2);
                                                                                        v363.m256i_i64[3] = 6;
                                                                                        v363.m256i_i64[1] = v363.m256i_u8[16] << 16;
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v288 = v363.m256i_i64[1].length;
                                                                                        if (v363.m256i_i32[6] >= v288) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v289 = GetPrimitiveArrayCritical(v363.m256i_i64[1], 0);
                                                                                        v363.m256i_i32[4] = *(v289 + v363.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v363.m256i_i64[1], v289, 2);
                                                                                        v363.m256i_i64[3] = 7;
                                                                                        v363.m256i_i64[1] = (int)(v363.m256i_i16[8] << 8);
                                                                                        v363.m256i_i64[2] = v363.m256i_i64[1];
                                                                                        v290 = v363.m256i_i64[1].length;
                                                                                        if ((v363.m256i_i32[6] >= v290) || (v363.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v291 = GetPrimitiveArrayCritical(v363.m256i_i64[1], 0);
                                                                                        v363.m256i_i32[4] = *(v291 + v363.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v363.m256i_i64[1], v291, 2);
                                                                                        v363.m256i_i64[3] = 255;
                                                                                        v363.m256i_i64[1] = v363.m256i_u8[16];
                                                                                        *(v363.m256i_u64[1]) = *v363.m256i_i8;
                                                                                        v363.m256i_i64[0] = v363.m256i_i64[2];
                                                                                        if (v370 >= 0xFF) {
                                                                                        } else {
                                                                                            v292 = v370 + 1;
                                                                                        }
                                                                                        if (v363.m256i_i32[2] != 0) {
                                                                                            if (v198 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v362) >= v198.length) || (((int)v362) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v198, (int)v362, 1, v363.m256i_i64[0], Cipher.class);
                                                                                            v361 = v373;
                                                                                            v362 = v374;
                                                                                            if (((int)v373) < ((int)v374)) {
                                                                                                if (v292 == 255) {
                                                                                                } else {
                                                                                                    v342 = v292 + 1;
                                                                                                }
                                                                                                v362 = v373;
                                                                                                v345 = v373 + 8;
                                                                                                v363.m256i_i32[0] = v373 + 8;
                                                                                                // goto LABEL_235;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(29536, v390))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v311 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v390 = v311.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v313 = NewGlobalRef(v390);
                                                                                                v304 = sub_46EF4360ED20(env, 29536, v313);
                                                                                            }
                                                                                            v361 = sub_46EF4360F510(env, v304);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v361 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v304) >= v361.length) || (((int)v304) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v198, (int)v304, 1, v363.m256i_i64[0], String.class);
                                                                                            v361 = v373;
                                                                                            v362 = v374;
                                                                                            if (((int)v373) >= ((int)v374)) {
                                                                                                n2.e = v198;
                                                                                                v354 = new ConcurrentHashMap();
                                                                                                if (v354 != 0) {
                                                                                                    if (v354 == 0) {
                                                                                                        // goto LABEL_374;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    n2.f = v354;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v292 == 255) {
                                                                                                // goto LABEL_326;
                                                                                            }
                                                                                            ++v292;
                                                                                        }
                                                                                        // label LABEL_326:
                                                                                        v369 = 0;
                                                                                        v374 = v374;
                                                                                        v362 = v373;
                                                                                        v370 = v373 + 8;
                                                                                        v363.m256i_i32[0] = v373 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v200 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v361 = v200.substring(v362);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(29538, v389))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v316 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v389 = v316.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v318 = NewGlobalRef(v389);
                                                                                            v315 = sub_46EF4360ED20(env, 29538, v318);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v361 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v361 = v361.getBytes(v315);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v362 = v387;
                                                                                        v363.m256i_i64[0] = v361;
                                                                                        v363.m256i_i32[2] = 0;
                                                                                        if (v361 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        if (v363.m256i_i32[2] >= v361.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v321 = GetPrimitiveArrayCritical(v361, 0);
                                                                                        v363.m256i_i32[0] = *(v321 + v363.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v361, v321, 2);
                                                                                        v363.m256i_i64[0] = ((long)v363.m256i_u32[0]) << 56;
                                                                                        v363.m256i_i64[1] = v361;
                                                                                        v363.m256i_i32[4] = 1;
                                                                                        if (v363.m256i_i32[4] >= v361.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v323 = GetPrimitiveArrayCritical(v361, 0);
                                                                                        v363.m256i_i32[2] = *(v323 + v363.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v361, v323, 2);
                                                                                        v363.m256i_i64[2] = 2;
                                                                                        v363.m256i_i64[0] = ((long)v363.m256i_u8[8]) << 48;
                                                                                        v363.m256i_i64[1] = v361;
                                                                                        if (v363.m256i_i32[4] >= v361.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v325 = GetPrimitiveArrayCritical(v361, 0);
                                                                                        v363.m256i_i32[2] = *(v325 + v363.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v361, v325, 2);
                                                                                        v363.m256i_i64[2] = 3;
                                                                                        v363.m256i_i64[0] = ((long)v363.m256i_u8[8]) << 40;
                                                                                        v363.m256i_i64[1] = v361;
                                                                                        if (v363.m256i_i32[4] >= v361.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v327 = GetPrimitiveArrayCritical(v361, 0);
                                                                                        v363.m256i_i32[2] = *(v327 + v363.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v361, v327, 2);
                                                                                        v363.m256i_i64[2] = 4;
                                                                                        v363.m256i_i64[0] = ((long)v363.m256i_u8[8]) << 32;
                                                                                        v363.m256i_i64[1] = v361;
                                                                                        if (v363.m256i_i32[4] >= v361.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v329 = GetPrimitiveArrayCritical(v361, 0);
                                                                                        v363.m256i_i32[2] = *(v329 + v363.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v361, v329, 2);
                                                                                        v363.m256i_i64[2] = 5;
                                                                                        v363.m256i_i64[0] = (int)(v363.m256i_i32[2] << 24);
                                                                                        v363.m256i_i64[1] = v361;
                                                                                        if (v363.m256i_i32[4] >= v361.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v331 = GetPrimitiveArrayCritical(v361, 0);
                                                                                        v363.m256i_i32[2] = *(v331 + v363.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v361, v331, 2);
                                                                                        v363.m256i_i64[2] = 6;
                                                                                        v363.m256i_i64[0] = v363.m256i_u8[8] << 16;
                                                                                        v363.m256i_i64[1] = v361;
                                                                                        if (v363.m256i_i32[4] >= v361.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v363.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v333 = GetPrimitiveArrayCritical(v361, 0);
                                                                                        v363.m256i_i32[2] = *(v333 + v363.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v361, v333, 2);
                                                                                        v363.m256i_i64[2] = 7;
                                                                                        v363.m256i_i64[0] = (int)(v363.m256i_i16[4] << 8);
                                                                                        v363.m256i_i64[1] = v361;
                                                                                        if ((v363.m256i_i32[4] >= v361.length) || (v363.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v335 = GetPrimitiveArrayCritical(v361, 0);
                                                                                        v363.m256i_i32[2] = *(v335 + v363.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v361, v335, 2);
                                                                                        *v363.m256i_i8 = v363.m256i_u8[8] | ((int)v363.m256i_u64[0]);
                                                                                        *(v363.m256i_u64[1]) = *v363.m256i_i8;
                                                                                        v363.m256i_i64[0] = v363.m256i_i64[2];
                                                                                        v363.m256i_i32[2] = 8;
                                                                                        v363.m256i_i64[1] = new byte[8];
                                                                                        v387 = v387 + 1;
                                                                                        if (v363.m256i_i64[1] == 0) {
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
                                                // goto LABEL_362;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_374:
                    // label LABEL_375:
                    // goto LABEL_4;
                }
                // label LABEL_362:
                // goto LABEL_375;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
