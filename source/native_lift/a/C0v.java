package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C0v
public class C0v {

    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public C0v() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36c25f90  (()La/le;)
    // lift confidence: low
    public le i() {
            long v6;
            long v8;
            long v12;
            long v16;
            long v20;
            long v25;
            long v29;
            long v33;
            long v37;
            long v40;
            long v44;
            long v48;
            long v52;
            long v54;
            long v61;
            long v66;
            long v76;
            long v78;
            long v84;
            long v86;
            long v88;
            long v95;
            long v100;
            long v110;
            long v112;
            long v118;
            long v126;
            long v137;
            long v144;
            long v146;
            long v148;
            long v153;
            long v156;
            long v164;
            long v171;
            long v177;
            long v181;
            long v182;
            long v185;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v201;
            long v203;

        v6 = C0v.a ^ 0x75B381E98323;
        v196 = (int)(((C0v.a ^ 0x75B381E98323) >> 32) >>> 32);
        v196 = 9594;
        v197 = C0v.a ^ 0x4D2B0F7A5A594;
        if (((int)(NativeSupport.raw(93167, v194))) == 0) {
            v52 = Object.lookup();
            return null;
            v54 = new Class[3];
            v54[0] = MethodHandles.Lookup.class;
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v61 = MethodType.methodType();
            v195 = v52.findStatic();
            return null;
            v66 = new Class[2];
            v66[0] = Integer.TYPE;
            v66[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v52;
            v78[1] = "g";
            v78[2] = v76;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 93167, v84);
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v196 = QX.E(v20);
        v197 = 4300;
        v198 = C0v.a ^ 0x1BB86288FE491023;
        if (((int)(NativeSupport.raw(93168, v194))) == 0) {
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
            v100 = new Class[2];
            v100[0] = Integer.TYPE;
            v100[1] = Long.TYPE;
            v110 = MethodType.methodType();
            v112 = new Object[3];
            v112[0] = v86;
            v112[1] = "g";
            v112[2] = v110;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v118 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 93168, v118);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (v196 == 0) {
            // goto LABEL_109;
        }
        v196 = v196.x(v37);
        v197 = C0v.a ^ 0xFA76F0CB809;
        if (((int)(NativeSupport.raw(93169, v194))) == 0) {
            v195 = Object.lookup();
            v126 = new Class[1];
            v126[0] = sv.class;
            v203 = MethodType.methodType();
            v137 = new Class[2];
            v137[0] = Long.TYPE;
            v144 = env;
            NativeSupport.raw(a1, v137, 1);
            v146 = MethodType.methodType();
            v148 = MethodHandleNatives.linkMethodHandleConstant();
            v153 = new Class[1];
            v153[0] = sv.class;
            v201 = MethodType.methodType();
            return null;
            v156 = new Class[6];
            v156[0] = MethodHandles.Lookup.class;
            v156[1] = String.class;
            v156[2] = MethodType.class;
            v156[3] = MethodType.class;
            v156[4] = MethodHandle.class;
            v156[5] = MethodType.class;
            v164 = MethodType.methodType();
            v195 = v195.findStatic();
            return null;
            v171 = new Class[1];
            v171[0] = Long.TYPE;
            v177 = MethodType.methodType();
            v181 = new Object[6];
            v181[0] = v195;
            v182 = &aBxes[2];
            v181[1] = v182;
            v181[2] = v177;
            v181[3] = v203;
            v181[4] = v148;
            v181[5] = v201;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v185 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 93169, v185);
        }
        v40 = new Object[1];
        v44 = Long.valueOf();
        v40[0] = v44;
        v48 = InternalUtil.invokeSpread();
        if (v196 == 0) {
            // label LABEL_109:
            // label LABEL_110:
            return null;
        }
        v196 = v196.Y(v48);
        if (v196 != 0) {
            v196 = v196.t();
            return null;
        }
        // goto LABEL_110;
    }

    // native EA: 0x46ef36c282a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void l(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallIntMethodA x1, CallNonvirtualVoidMethodA x1, CallStaticObjectMethodA x2, CallStaticVoidMethodA x2, ExceptionCheck x1661, ExceptionClear x3478, ExceptionOccurred x3456, GetArrayLength x85, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x485, IsInstanceOf x3453, NewGlobalRef x165, NewIntArray x3, NewObjectArray x661, NewStringUTF x330, SetIntArrayRegion x84
        return;
    }

    // native EA: 0x46ef36cdeaa0  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List Y(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v48;
            long v49;
            long v55;
            long v56;
            long v58;
            long v60;
            long v62;
            long v64;
            long v65;
            long v72;
            long v74;
            long v78;
            long v82;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v103;
            long v104;
            long v108;
            long v112;
            long v114;
            long v121;
            long v126;
            long v134;
            long v136;
            long v142;
            long v144;
            long v149;
            long v150;
            long v154;
            int v160;
            long v164;
            long v166;
            long v167;
            long v170;
            long v174;
            long v176;
            long v181;
            long v185;
            long v187;
            long v190;
            long v192;
            long v198;
            long v200;
            long v201;
            long v207;
            long v208;
            long v212;
            long v214;
            long v216;
            long v223;
            long v228;
            long v235;
            long v238;
            long v240;
            long v246;
            long v248;
            long v254;
            long v255;
            long v259;
            int v261;
            long v268;
            long v270;
            long v277;
            long v285;
            long v293;
            long v295;
            long v301;
            long v303;
            long v305;
            long v312;
            long v317;
            long v325;
            long v327;
            long v333;
            long v335;
            long v336;
            long v337;
            long v339;
            long v340;
            long v342;
            long v344;
            long v349;
            long v350;
            long v354;
            long v357;
            long v359;
            long v366;
            long v371;
            long v380;
            long v382;
            long v388;
            long v392;
            long v399;
            long v404;
            long v409;
            long v412;
            long v414;
            long v420;
            long v421;
            long v427;
            long v429;
            long v436;
            long v441;
            long v450;
            long v452;
            long v459;
            long v461;
            long v463;
            long v466;
            long v470;
            long v471;
            long v472;
            long v473;
            long v474;
            long v476;
            long v478;
            long v486;

        v473 = 0;
        if (arg0 == 0) {
            // goto LABEL_326;
        }
        if (arg0.length <= 0) {
            // label LABEL_247:
            // goto LABEL_327;
        }
        if (Long.class == 0) {
            // goto LABEL_329;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_327;
        }
        if (Long.class == 0) {
            // goto LABEL_329;
        }
        if (self.longValue == 0) {
            // goto LABEL_329;
        }
        if (arg0[0] == 0) {
            // goto LABEL_326;
        }
        v472 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (C0v.class == 0) {
            // goto LABEL_329;
        }
        if (C0v.a == 0) {
            // goto LABEL_329;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        v14 = C0v.a ^ v472;
        if (((int)(NativeSupport.raw(93188, v470))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            if (lookup == 0) {
                // goto LABEL_329;
            }
            v268 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            // goto LABEL_329;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v270 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_329;
            }
            v270[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_329;
            }
            v270[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_329;
            }
            v270[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_329;
            }
            v277 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_329;
            }
            if (self.findStatic == 0) {
                // goto LABEL_329;
            }
            v268.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            if (Boolean.class == 0) {
                // goto LABEL_329;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_329;
            }
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v285 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_329;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_329;
            }
            v285[0] = Long.TYPE;
            v285[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_329;
            }
            v293 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            v295 = new Object[3];
            v295[0] = v268;
            v295[1] = "\u00ca";
            v295[2] = v293;
            if (InternalUtil.class == 0) {
                // goto LABEL_329;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_329;
            }
            v470 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_329;
            }
            v470 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            v301 = NewGlobalRef(v470);
            v470 = sub_46EF4360ED20(a1, 93188, v301);
        }
        if (Object.class == 0) {
            // goto LABEL_329;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_329;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_329;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_329;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_329;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (Boolean.class == 0) {
            // goto LABEL_329;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_329;
        }
        v471 = (int)(v26.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_329;
        }
        v29 = new ArrayList();
        if (v29 == 0) {
            // goto LABEL_329;
        }
        if (((int)(NativeSupport.raw(93189, v470))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            if (lookup == 0) {
                // goto LABEL_329;
            }
            v303 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            // goto LABEL_329;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v305 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_329;
            }
            v305[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_329;
            }
            v305[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_329;
            }
            v305[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_329;
            }
            v312 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            // goto LABEL_329;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_329;
            }
            if (self.findStatic == 0) {
                // goto LABEL_329;
            }
            v478 = v303.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            // goto LABEL_329;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v317 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_329;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_329;
            }
            v317[0] = Long.TYPE;
            v317[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_329;
            }
            v325 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            v327 = new Object[3];
            v327[0] = v303;
            v327[1] = "\u00ca";
            v327[2] = v325;
            if (InternalUtil.class == 0) {
                // goto LABEL_329;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_329;
            }
            v470 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_329;
            }
            v470 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            v333 = NewGlobalRef(v470);
            v470 = sub_46EF4360ED20(a1, 93189, v333);
        }
        if (Object.class == 0) {
            // goto LABEL_329;
        }
        v31 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_329;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_329;
        }
        v36 = Long.valueOf();
        v31[0] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        v37 = Long.valueOf();
        v31[1] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_329;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_329;
        }
        v41 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (gt.class == 0) {
            // goto LABEL_329;
        }
        if (self.L == 0) {
            // goto LABEL_329;
        }
        if (v41 == 0) {
            // goto LABEL_326;
        }
        v474 = v41.L();
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (Map.class == 0) {
            // goto LABEL_329;
        }
        if (self.values == 0) {
            // goto LABEL_329;
        }
        if (v474 == 0) {
            // goto LABEL_326;
        }
        v474 = v474.values();
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_329;
        }
        if (self. >= init>) {
            // goto LABEL_329;
        }
        if (v29 == 0) {
            // label LABEL_326:
            // label LABEL_327:
            // goto LABEL_329;
        }
        super.<init>(v474);
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (((int)(NativeSupport.raw(93190, v470))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_306;
            }
            if (lookup == 0) {
                // goto LABEL_306;
            }
            v335 = Object.lookup();
            // goto LABEL_306;
            v64 = env;
            if (Class.class == 0) {
                // goto LABEL_384;
            }
            v392 = NativeSupport.raw(a1, 3, Class.class, 0);
            v64 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_384;
            }
            NativeSupport.raw(a1, v392, 0, MethodHandles.Lookup.class);
            v64 = env;
            if (String.class == 0) {
                // goto LABEL_384;
            }
            NativeSupport.raw(a1, v392, 1, String.class);
            v64 = env;
            if (MethodType.class == 0) {
                // goto LABEL_384;
            }
            NativeSupport.raw(a1, v392, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_306;
            }
            v399 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            // goto LABEL_306;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_306;
            }
            v74 = env;
            if (self.findStatic == 0) {
                // goto LABEL_439;
            }
            v466 = NativeSupport.raw(a1, "c");
            v476 = v335.findStatic();
            // goto LABEL_306;
            v64 = env;
            if (Class.class == 0) {
                // goto LABEL_384;
            }
            v404 = NativeSupport.raw(a1, 2, Class.class, 0, v466, v399, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_306;
            }
            v82 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_390;
            }
            v409 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v404[0] = v409;
            v404[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_306;
            }
            v412 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            v64 = env;
            if (Object.class == 0) {
                // label LABEL_384:
                v336 = NativeSupport.raw(a1);
                // goto LABEL_307;
            }
            v414 = NativeSupport.raw(a1, 3, Object.class, 0, v404);
            v414[0] = v335;
            v414[1] = "\u00ca";
            v414[2] = v412;
            if (InternalUtil.class == 0) {
                // goto LABEL_306;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_306;
            }
            v470 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_306;
            }
            v470 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            v420 = NewGlobalRef(v470);
            v470 = sub_46EF4360ED20(a1, 93190, v420);
        }
        v48 = env;
        if (Object.class == 0) {
            v340 = NativeSupport.raw(a1);
            // label LABEL_312:
            v342 = env;
            if (Pl.class == 0) {
                // label LABEL_395:
                NativeSupport.raw(a1);
                // goto LABEL_396;
            }
            if ((NativeSupport.raw(a1, v340, Pl.class)) == 0) {
                // label LABEL_396:
                Throw(v340);
                // goto LABEL_329;
            }
            // goto LABEL_314;
        }
        v49 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_310;
        }
        if (Long.class == 0) {
            // goto LABEL_310;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_310;
        }
        v55 = Long.valueOf();
        v49[0] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        v56 = Long.valueOf();
        v49[1] = v56;
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        // label LABEL_310:
        v340 = NativeSupport.exceptionOccurred();
        // goto LABEL_312;
        v60 = v58.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        if (v60 == 0) {
            // goto LABEL_108;
        }
        if (((int)(NativeSupport.raw(93191, v470))) != 0) {
            // goto LABEL_89;
        }
        if (Object.class == 0) {
            // goto LABEL_306;
        }
        if (lookup == 0) {
            // goto LABEL_306;
        }
        v62 = Object.lookup();
        // goto LABEL_306;
        v64 = env;
        if (Class.class == 0) {
            // goto LABEL_384;
        }
        v65 = NativeSupport.raw(a1, 3, Class.class, 0);
        v64 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_384;
        }
        NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
        v64 = env;
        if (String.class == 0) {
            // goto LABEL_384;
        }
        NativeSupport.raw(a1, v65, 1, String.class);
        v64 = env;
        if (MethodType.class == 0) {
            // goto LABEL_384;
        }
        NativeSupport.raw(a1, v65, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_306;
        }
        v72 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        // goto LABEL_306;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_306;
        }
        v74 = env;
        if (self.findStatic == 0) {
            // label LABEL_439:
            v336 = NativeSupport.raw(a1);
            // label LABEL_307:
            v339 = env;
            if (Pl.class == 0) {
                // label LABEL_434:
                NativeSupport.raw(a1);
                // goto LABEL_396;
            }
            if ((NativeSupport.raw(a1, v336, Pl.class)) == 0) {
                // goto LABEL_396;
            }
            // label LABEL_314:
            if (((int)(NativeSupport.raw(93192, v470))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_329;
                }
                if (lookup == 0) {
                    // goto LABEL_329;
                }
                v357 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_329;
                }
                // goto LABEL_329;
                if (Class.class == 0) {
                    // goto LABEL_329;
                }
                v359 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_329;
                }
                v359[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_329;
                }
                v359[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_329;
                }
                v359[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_329;
                }
                v366 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_329;
                }
                // goto LABEL_329;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_329;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_329;
                }
                v357.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_329;
                }
                // goto LABEL_329;
                if (Class.class == 0) {
                    // goto LABEL_329;
                }
                v371 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_329;
                }
                v371[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_329;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_329;
                }
                v371[1] = Long.TYPE;
                v371[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_329;
                }
                v380 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_329;
                }
                if (Object.class == 0) {
                    // goto LABEL_329;
                }
                v382 = new Object[3];
                v382[0] = v357;
                v382[1] = "\u00ca";
                v382[2] = v380;
                if (InternalUtil.class == 0) {
                    // goto LABEL_329;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_329;
                }
                v470 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_329;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_329;
                }
                v470 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_329;
                }
                v388 = NewGlobalRef(v470);
                // label LABEL_433:
                v470 = sub_46EF4360ED20(a1, 93192, v388);
            }
            // label LABEL_315:
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            v344 = new Object[3];
            v344[0] = v336;
            if (Long.class == 0) {
                // goto LABEL_329;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_329;
            }
            v349 = Long.valueOf();
            v344[1] = v349;
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            v350 = Long.valueOf();
            v344[2] = v350;
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_329;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_329;
            }
            v354 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            if (v354 != 0) {
                Throw();
                // goto LABEL_329;
            }
            // goto LABEL_326;
        }
        v459 = NativeSupport.raw(a1, "c");
        v476 = v62.findStatic();
        // goto LABEL_306;
        v64 = env;
        if (Class.class == 0) {
            // goto LABEL_384;
        }
        v78 = NativeSupport.raw(a1, 2, Class.class, 0, v459, v72, InternalUtil.class);
        if (Long.class == 0) {
            // label LABEL_306:
            v336 = NativeSupport.exceptionOccurred();
            // goto LABEL_307;
        }
        v82 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_390;
        }
        v84 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v78[0] = v84;
        v78[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_306;
        }
        v87 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        v64 = env;
        if (Object.class == 0) {
            // goto LABEL_384;
        }
        v89 = NativeSupport.raw(a1, 3, Object.class, 0, v78);
        v89[0] = v62;
        v89[1] = "\u00ca";
        v89[2] = v87;
        if (InternalUtil.class == 0) {
            // goto LABEL_306;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_306;
        }
        v470 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_306;
        }
        v470 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        v95 = NewGlobalRef(v470);
        v470 = sub_46EF4360ED20(a1, 93191, v95);
        // label LABEL_89:
        v64 = env;
        if (Object.class == 0) {
            // goto LABEL_384;
        }
        v97 = NativeSupport.raw(a1, 2, Object.class, 0, v49);
        if (Long.class == 0) {
            // goto LABEL_306;
        }
        if (Long.class == 0) {
            // goto LABEL_306;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_306;
        }
        v103 = Long.valueOf();
        v97[0] = v103;
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        v104 = Long.valueOf();
        v97[1] = v104;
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
        v108 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        if (M7.class == 0) {
            // goto LABEL_306;
        }
        if (self.T == 0) {
            // goto LABEL_306;
        }
        if (v108 == 0) {
            // goto LABEL_388;
        }
        v472 = v108.T();
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        if (List.class == 0) {
            // goto LABEL_306;
        }
        if (self.addAll == 0) {
            // goto LABEL_306;
        }
        if (v354 == 0) {
            // label LABEL_388:
            v82 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_306;
            // label LABEL_390:
            v336 = NativeSupport.raw(a1);
            // goto LABEL_307;
        }
        v471 = v354.addAll(v472);
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        // label LABEL_108:
        if (((int)(NativeSupport.raw(93193, v470))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            if (lookup == 0) {
                // goto LABEL_329;
            }
            v112 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            // goto LABEL_329;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v114 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_329;
            }
            v114[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_329;
            }
            v114[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_329;
            }
            v114[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_329;
            }
            v121 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            // goto LABEL_329;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_329;
            }
            if (self.findStatic == 0) {
                // goto LABEL_329;
            }
            v476 = v112.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            // goto LABEL_329;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v126 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_329;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_329;
            }
            v126[0] = Long.TYPE;
            v126[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_329;
            }
            v134 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            v136 = new Object[3];
            v136[0] = v112;
            v136[1] = "\u00ca";
            v136[2] = v134;
            if (InternalUtil.class == 0) {
                // goto LABEL_329;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_329;
            }
            v470 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_329;
            }
            v470 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            v142 = NewGlobalRef(v470);
            v470 = sub_46EF4360ED20(a1, 93193, v142);
        }
        if (Object.class == 0) {
            // goto LABEL_329;
        }
        v144 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_329;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_329;
        }
        v149 = Long.valueOf();
        v144[0] = v149;
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        v150 = Long.valueOf();
        v144[1] = v150;
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_329;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_329;
        }
        v154 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (v154 != 0) {
            v471 = nx.values();
            if (v471 != 0) {
                v472 = v471.length;
                if (((int)v472) > 0) {
                    while (1) {
                        v472 = 0;
                        if (v471 == 0) {
                            // goto LABEL_326;
                        }
                        if ((((int)v472) >= v471.length) || (((int)v472) < 0)) {
                            // goto LABEL_247;
                        }
                        v486 = v471[v472];
                        if (v14 < 0) {
                            v471 = v471;
                            if (v471 != 0) {
                                v472 = __PAIR64__((int)(v14 >>> 32), v471);
                                // goto LABEL_437;
                            }
                        } else {
                            v472 = v471;
                            if (v471 != 0) {
                                // goto LABEL_437;
                            }
                            if (((int)(NativeSupport.raw(93194, v470))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_400;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_400;
                                }
                                v164 = Object.lookup();
                                // goto LABEL_400;
                                v166 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_387;
                                }
                                v167 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v166 = env;
                                // label LABEL_387:
                                v421 = NativeSupport.raw(a1);
                                // goto LABEL_402;
                                NativeSupport.raw(a1, v167, 2, v170);
                                if (methodType == 0) {
                                    // goto LABEL_400;
                                }
                                v174 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_400;
                                }
                                // goto LABEL_400;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_400;
                                }
                                v176 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_397;
                                }
                                v461 = NativeSupport.raw(a1, "c");
                                v164.findStatic();
                                // goto LABEL_400;
                                v166 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_387;
                                }
                                v181 = NativeSupport.raw(a1, 2, Class.class, 0, v461, v174, MethodHandles.Lookup.class);
                                if (Long.class == 0) {
                                    // goto LABEL_400;
                                }
                                v185 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_401;
                                }
                                v187 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v181[0] = v187;
                                v181[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_400;
                                }
                                v190 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_400;
                                }
                                v166 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_387;
                                }
                                v192 = NativeSupport.raw(a1, 3, Object.class, 0, v181);
                                v192[0] = v164;
                                v192[1] = "\u00ca";
                                v192[2] = v190;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_400;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_400;
                                }
                                v470 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_400;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_400;
                                }
                                v470 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_400;
                                }
                                v198 = NewGlobalRef(v470);
                                v470 = sub_46EF4360ED20(a1, 93194, v198);
                            }
                            v200 = env;
                            if (Object.class == 0) {
                                v337 = NativeSupport.raw(a1);
                                v342 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_395;
                                }
                                if ((NativeSupport.raw(a1, v337, Pl.class)) == 0) {
                                    // goto LABEL_396;
                                }
                                // goto LABEL_404;
                            }
                            v201 = NativeSupport.raw(a1, 2, Object.class, 0);
                            if (Long.class == 0) {
                                // goto LABEL_400;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_400;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_400;
                            }
                            v207 = Long.valueOf();
                            v201[0] = v207;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_400;
                            }
                            v208 = Long.valueOf();
                            v201[1] = v208;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_400;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_400;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_400;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_400;
                            }
                            v212 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_400;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_400;
                            }
                            if (((int)(NativeSupport.raw(93195, v470))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_400;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_400;
                                }
                                v214 = Object.lookup();
                                // goto LABEL_400;
                                v166 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_387;
                                }
                                v216 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v166 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_387;
                                }
                                NativeSupport.raw(a1, v216, 0, MethodHandles.Lookup.class);
                                v166 = env;
                                if (String.class == 0) {
                                    // goto LABEL_387;
                                }
                                NativeSupport.raw(a1, v216, 1, String.class);
                                v166 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_387;
                                }
                                NativeSupport.raw(a1, v216, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_400;
                                }
                                v223 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_400;
                                }
                                // goto LABEL_400;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_400;
                                }
                                v176 = env;
                                if (self.findStatic == 0) {
                                    // label LABEL_397:
                                    v421 = NativeSupport.raw(a1);
                                    // goto LABEL_402;
                                }
                                v463 = NativeSupport.raw(a1, "c");
                                v214.findStatic();
                                // goto LABEL_400;
                                v166 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_387;
                                }
                                v228 = NativeSupport.raw(a1, 4, Class.class, 0, v463, v223, MethodHandles.Lookup.class);
                                v166 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_387;
                                }
                                NativeSupport.raw(a1, v228, 0, Object.class);
                                v228[1] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_400;
                                }
                                v185 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_401;
                                }
                                v235 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v228[2] = v235;
                                v228[3] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_400;
                                }
                                v238 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_400;
                                }
                                v166 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_387;
                                }
                                v240 = NativeSupport.raw(a1, 3, Object.class, 0, v228);
                                v240[0] = v214;
                                v240[1] = "O";
                                v240[2] = v238;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_400;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_400;
                                }
                                v470 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_400;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_400;
                                }
                                v470 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_400;
                                }
                                v246 = NewGlobalRef(v470);
                                v470 = sub_46EF4360ED20(a1, 93195, v246);
                            }
                            v166 = env;
                            if (Object.class == 0) {
                                // goto LABEL_387;
                            }
                            v248 = NativeSupport.raw(a1, 4, Object.class, 0, v201);
                            v248[0] = v212;
                            v248[1] = v486;
                            if (Long.class == 0) {
                                // goto LABEL_400;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_400;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_400;
                            }
                            v254 = Long.valueOf();
                            v248[2] = v254;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_400;
                            }
                            v255 = Long.valueOf();
                            v248[3] = v255;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_400;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_400;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_400;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_400;
                            }
                            v259 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_400;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_400;
                            }
                            if (List.class == 0) {
                                // goto LABEL_400;
                            }
                            if (self.addAll == 0) {
                                // goto LABEL_400;
                            }
                            if (v29 == 0) {
                                v185 = env;
                                if (NullPointerException.class != 0) {
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // label LABEL_400:
                                    v421 = NativeSupport.exceptionOccurred();
                                } else {
                                    // label LABEL_401:
                                    v421 = NativeSupport.raw(a1);
                                }
                                // label LABEL_402:
                                v339 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_434;
                                }
                                if ((NativeSupport.raw(a1, v421, Pl.class)) == 0) {
                                    // goto LABEL_396;
                                }
                                // label LABEL_404:
                                if (((int)(NativeSupport.raw(93196, v470))) != 0) {
                                    // goto LABEL_315;
                                }
                                v427 = Object.lookup();
                                v429 = new Class[3];
                                v429[0] = MethodHandles.Lookup.class;
                                v429[1] = String.class;
                                v429[2] = MethodType.class;
                                v436 = MethodType.methodType();
                                v427.findStatic();
                                v441 = new Class[3];
                                v441[0] = Object.class;
                                v441[1] = Long.TYPE;
                                v441[2] = Long.TYPE;
                                v450 = MethodType.methodType();
                                v452 = new Object[3];
                                v452[0] = v427;
                                v452[1] = "\u00ca";
                                v452[2] = v450;
                                v470 = InternalUtil.invokeMethodHandle();
                                v470 = InternalUtil.spreadOf();
                                v388 = NewGlobalRef(v470);
                                // goto LABEL_433;
                                // goto LABEL_329;
                            }
                            v471 = v421.addAll(&0xECD16A6586DEFB16);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_400;
                            }
                            v471 = v471;
                        }
                        if (0 >= 0xFF) {
                        } else {
                            v261 = 0 + 1;
                        }
                        v471 = 0 + 1;
                        v160 = 0 + 1;
                        v472 = v472;
                        if (v472 == (0 + 1)) {
                            // goto LABEL_386;
                        }
                    }
                }
                // goto LABEL_385;
            }
            // goto LABEL_326;
            // label LABEL_329:
            if (0 != 0) {
                PopLocalFrame(0);
            }
            return null;
        }
        // label LABEL_385:
        // label LABEL_386:
        // label LABEL_437:
        if (0 != 0) {
            PopLocalFrame();
        }
    }

    // native EA: 0x46ef36ce4100  ((JLa/sv;)V)
    // lift confidence: low
    private static void lambda$command$0(long arg0, sv arg1) {
            long v13;

        v13 = Long.valueOf((arg0 ^ C0v.a) ^ 0x6628B7A46E9C);
        // [invalid target] (arg0 ^ C0v.a) ^ 0x6628B7A46E9C[0] = /*value unresolved*/ null;
        C0v.l((arg0 ^ C0v.a) ^ 0x6628B7A46E9C);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36ce4380  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36ce4390  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef36ce4b20  ((IJ)Ljava/lang/String;)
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
            Object[] v133 = new Object[3];
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x22F4;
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
        if (C0v.class == 0) {
            // goto LABEL_186;
        }
        if (C0v.c == 0) {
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
        if (C0v.c == 0) {
            // goto LABEL_183;
        }
        v129 = C0v.c.get(v9);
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
        if (C0v.class == 0) {
            // goto LABEL_23;
        }
        if (C0v.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (C0v.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, C0v.class, C0v.d);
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
        if (((int)(NativeSupport.raw(93197, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 93197, v84);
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
        if (((int)(NativeSupport.raw(93198, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 93198, v108);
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
            // goto LABEL_23;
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
                super.<init>(stack, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, C0v.class, C0v.d);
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
                                    if ((((int)2) >= v129.length) || (((int)2) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v129[2] instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (C0v.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= C0v.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(93200, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 93200, v112);
                                    }
                                    if (C0v.b[0] == 0) {
                                        break;
                                    }
                                    v129 = C0v.b[0].getBytes(v106);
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
                                    v129 = C0v.a(v129);
                                    if (C0v.c == 0) {
                                        break;
                                    }
                                    v129 = C0v.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(93199, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x300043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 93199, v58);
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

    // native EA: 0x46ef36ce6830  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef36ce6930  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = C0v.a(v67);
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

    // native EA: 0x46ef36ce7470  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (C0v.class == 0) {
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
        if (C0v.class == 0) {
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
        if (((int)(NativeSupport.raw(93201, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x300043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 93201, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(93202, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 93202, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(93203, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 93203, v82);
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
            super.<init>(v89, C0v.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef36ce8630  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xE7B;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (C0v.f == 0) {
            // goto LABEL_206;
        }
        v158 = C0v.f.get(v9);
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
        if (C0v.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= C0v.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(C0v.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(C0v.e, v40, 2);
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
        if (C0v.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = C0v.g.get(v158);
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
            if (((int)(NativeSupport.raw(93204, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 93204, v119);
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
            if (((int)(NativeSupport.raw(93205, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 93205, v125);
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
                        if (((int)(NativeSupport.raw(93206, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x300043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 93206, v155);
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
            if (C0v.class == 0) {
                // goto LABEL_185;
            }
            if (C0v.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (C0v.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, C0v.class, C0v.g);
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
        if (C0v.f == 0) {
            // goto LABEL_206;
        }
        v158 = C0v.f.putIfAbsent(v9);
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

    // native EA: 0x46ef36cea920  ((IJIIJ)I)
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

    // native EA: 0x46ef36cea9f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = C0v.b(v73);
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

    // native EA: 0x46ef36ceb5f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (C0v.class == 0) {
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
        if (((int)(NativeSupport.raw(93207, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x300043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 93207, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(93208, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 93208, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(93209, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 93209, v86);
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

    // native EA: 0x46ef36cec860  ((JJ)I)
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
        if (C0v.class == 0) {
            // goto LABEL_138;
        }
        if (C0v.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0v.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= C0v.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (C0v.i[0] != 0) {
            // goto LABEL_7;
        }
        if (C0v.class == 0) {
            // goto LABEL_138;
        }
        if (C0v.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0v.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= C0v.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((C0v.h[0] != 0) && ((C0v.h[0] instanceof String) != 0)) {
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
                    v62 = ((-46) + ((v5 >> 35) & 0x7F)) + ((((-46) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = C0v.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (C0v.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = C0v.h[0].toCharArray();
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
                        if (C0v.class == 0) {
                            break;
                        }
                        if (C0v.i == 0) {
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
                        if (C0v.i == 0) {
                            // goto LABEL_135;
                        }
                        C0v.i[(int)v6] = v50;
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

    // native EA: 0x46ef36ced720  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
            long v39;
            long v41;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
            long v81;
            long v82;
            long v84;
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
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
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
            Object[] v248 = new Object[3];
            Object[] v250 = new Object[4];
            Object[] v252 = new Object[4];
            Object[] v254 = new Object[5];
            Object[] v287 = new Object[8];
            Object[] v290 = new Object[4];
            Object[] v291 = new Object[8];
            Object[] v293 = new Object[6];
            Object[] v294 = new Object[6];
            Object[] v295 = new Object[6];
            Object[] v296 = new Object[6];
            Object[] v297 = new Object[6];
            Object[] v298 = new Object[6];
            Object[] v299 = new Object[6];
            Object[] v300 = new Object[6];
            Object[] v301 = new Object[11];

        if (((int)(NativeSupport.raw(93210, v195))) != 0) {
            if (C0v.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x250012005A0033);
            v195 = v39.intern();
            v41 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(env, 93210, v41);
            if (C0v.h != 0) {
                // label LABEL_7:
                C0v.h[0] = v195;
                if (((int)(NativeSupport.raw(93211, v194))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x20005F006E0075);
                    v194 = v43.intern();
                    v45 = NewGlobalRef(v194);
                    v194 = sub_46EF4360ED20(env, 93211, v45);
                }
                C0v.h[1] = v194;
                if (((int)(NativeSupport.raw(93212, v193))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v46 = NativeSupport.newString(stack);
                    v193 = v46.intern();
                    v48 = NewGlobalRef(v193);
                    v193 = sub_46EF4360ED20(env, 93212, v48);
                }
                C0v.h[2] = v193;
                if (((int)(NativeSupport.raw(93213, v192))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x49003C000B0007);
                    v192 = v49.intern();
                    v51 = NewGlobalRef(v192);
                    v192 = sub_46EF4360ED20(env, 93213, v51);
                }
                C0v.h[3] = v192;
                if (((int)(NativeSupport.raw(93214, v191))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x1B001B00500042);
                    v191 = v52.intern();
                    v54 = NewGlobalRef(v191);
                    v191 = sub_46EF4360ED20(env, 93214, v54);
                }
                C0v.h[4] = v191;
                if (((int)(NativeSupport.raw(93215, v190))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x7A001B007C0050);
                    v190 = v55.intern();
                    v57 = NewGlobalRef(v190);
                    v190 = sub_46EF4360ED20(env, 93215, v57);
                }
                C0v.h[5] = v190;
                if (((int)(NativeSupport.raw(93216, v189))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0xC0070004B004B);
                    v189 = v58.intern();
                    v60 = NewGlobalRef(v189);
                    v189 = sub_46EF4360ED20(env, 93216, v60);
                }
                C0v.h[6] = v189;
                if (((int)(NativeSupport.raw(93217, v188))) != 0) {
                } else {
                    __rdtsc();
                    v61 = NativeSupport.newString(&0x56000900280010);
                    v188 = v61.intern();
                    v63 = NewGlobalRef(v188);
                    v188 = sub_46EF4360ED20(env, 93217, v63);
                }
                C0v.h[7] = v188;
                if (((int)(NativeSupport.raw(93218, v187))) != 0) {
                } else {
                    __rdtsc();
                    v64 = NativeSupport.newString(&0x6D00760055000A);
                    v187 = v64.intern();
                    v66 = NewGlobalRef(v187);
                    v187 = sub_46EF4360ED20(env, 93218, v66);
                }
                C0v.h[8] = v187;
                C0v.h[9] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(93219, v186))) != 0) {
                    if (C0v.i != 0) {
                        // label LABEL_41:
                        C0v.i[9] = v186;
                        if (((int)(NativeSupport.raw(93220, v185))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x6A002500230076);
                            v185 = v70.intern();
                            v72 = NewGlobalRef(v185);
                            v185 = sub_46EF4360ED20(env, 93220, v72);
                        }
                        C0v.h[10] = v185;
                        if (((int)(NativeSupport.raw(93221, v184))) != 0) {
                        } else {
                            __rdtsc();
                            v73 = NativeSupport.newString(&4849718);
                            v184 = v73.intern();
                            v75 = NewGlobalRef(v184);
                            v184 = sub_46EF4360ED20(env, 93221, v75);
                        }
                        C0v.h[11] = v184;
                        if (((int)(NativeSupport.raw(93222, v183))) != 0) {
                        } else {
                            __rdtsc();
                            v76 = NativeSupport.newString(&0x56007E001F0003);
                            v183 = v76.intern();
                            v78 = NewGlobalRef(v183);
                            v183 = sub_46EF4360ED20(env, 93222, v78);
                        }
                        C0v.h[12] = v183;
                        if (((int)(NativeSupport.raw(93223, v182))) != 0) {
                        } else {
                            __rdtsc();
                            v79 = NativeSupport.newString(&458850);
                            v182 = v79.intern();
                            v81 = NewGlobalRef(v182);
                            v182 = sub_46EF4360ED20(env, 93223, v81);
                        }
                        C0v.h[13] = v182;
                        if (((int)(NativeSupport.raw(93224, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v82 = NativeSupport.newString(&0xE0070006D001D);
                            v181 = v82.intern();
                            v84 = NewGlobalRef(v181);
                            v181 = sub_46EF4360ED20(env, 93224, v84);
                        }
                        C0v.h[14] = v181;
                        C0v.h[15] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(93225, v180))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v35 = NativeSupport.newString(stack);
                            v180 = v35.intern();
                            v37 = NewGlobalRef(v180);
                            v180 = sub_46EF4360ED20(env, 93225, v37);
                        }
                        if (C0v.i != 0) {
                            C0v.i[15] = v180;
                            if (((int)(NativeSupport.raw(93227, v179))) != 0) {
                            } else {
                                __rdtsc();
                                v85 = NativeSupport.newString(&1507410);
                                v179 = v85.intern();
                                v87 = NewGlobalRef(v179);
                                v179 = sub_46EF4360ED20(env, 93227, v87);
                            }
                            C0v.h[16] = v179;
                            if (((int)(NativeSupport.raw(93228, v178))) != 0) {
                            } else {
                                __rdtsc();
                                v89 = NativeSupport.newString(&0x5E00340052000A);
                                v178 = v89.intern();
                                v91 = NewGlobalRef(v178);
                                v178 = sub_46EF4360ED20(env, 93228, v91);
                            }
                            C0v.h[17] = v178;
                            if (((int)(NativeSupport.raw(93229, v177))) != 0) {
                            } else {
                                __rdtsc();
                                v93 = NativeSupport.newString(&0x7D003F0042000D);
                                v177 = v93.intern();
                                v95 = NewGlobalRef(v177);
                                v177 = sub_46EF4360ED20(env, 93229, v95);
                            }
                            C0v.h[18] = v177;
                            if (((int)(NativeSupport.raw(93231, v176))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v97 = NativeSupport.newString(stack);
                                v176 = v97.intern();
                                v99 = NewGlobalRef(v176);
                                v176 = sub_46EF4360ED20(env, 93231, v99);
                            }
                            C0v.h[19] = v176;
                            if (((int)(NativeSupport.raw(93232, v175))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v101 = NativeSupport.newString(stack);
                                v175 = v101.intern();
                                v103 = NewGlobalRef(v175);
                                v175 = sub_46EF4360ED20(env, 93232, v103);
                            }
                            C0v.h[20] = v175;
                            if (((int)(NativeSupport.raw(93233, v174))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v105 = NativeSupport.newString(stack);
                                v174 = v105.intern();
                                v107 = NewGlobalRef(v174);
                                v174 = sub_46EF4360ED20(env, 93233, v107);
                            }
                            C0v.h[21] = v174;
                            if (((int)(NativeSupport.raw(93234, v173))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v109 = NativeSupport.newString(stack);
                                v173 = v109.intern();
                                v111 = NewGlobalRef(v173);
                                v173 = sub_46EF4360ED20(env, 93234, v111);
                            }
                            C0v.h[22] = v173;
                            if (((int)(NativeSupport.raw(93235, v172))) != 0) {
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
                                v113 = NativeSupport.newString(stack);
                                v172 = v113.intern();
                                v115 = NewGlobalRef(v172);
                                v172 = sub_46EF4360ED20(env, 93235, v115);
                            }
                            C0v.h[23] = v172;
                            if (((int)(NativeSupport.raw(93236, v171))) != 0) {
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
                                v117 = NativeSupport.newString(stack);
                                v171 = v117.intern();
                                v119 = NewGlobalRef(v171);
                                v171 = sub_46EF4360ED20(env, 93236, v119);
                            }
                            C0v.h[24] = v171;
                            if (((int)(NativeSupport.raw(93237, v170))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v121 = NativeSupport.newString(stack);
                                v170 = v121.intern();
                                v123 = NewGlobalRef(v170);
                                v170 = sub_46EF4360ED20(env, 93237, v123);
                            }
                            C0v.h[25] = v170;
                            if (((int)(NativeSupport.raw(93238, v169))) != 0) {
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
                                v125 = NativeSupport.newString(&0x67000F0069004E);
                                v169 = v125.intern();
                                v127 = NewGlobalRef(v169);
                                v169 = sub_46EF4360ED20(env, 93238, v127);
                            }
                            C0v.h[26] = v169;
                            if (((int)(NativeSupport.raw(93239, v168))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v129 = NativeSupport.newString(stack);
                                v168 = v129.intern();
                                v131 = NewGlobalRef(v168);
                                v168 = sub_46EF4360ED20(env, 93239, v131);
                            }
                            C0v.h[27] = v168;
                            if (((int)(NativeSupport.raw(93240, v167))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v133 = NativeSupport.newString(stack);
                                v167 = v133.intern();
                                v135 = NewGlobalRef(v167);
                                v167 = sub_46EF4360ED20(env, 93240, v135);
                            }
                            C0v.h[28] = v167;
                            if (((int)(NativeSupport.raw(93241, v166))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v137 = NativeSupport.newString(stack);
                                v166 = v137.intern();
                                v139 = NewGlobalRef(v166);
                                v166 = sub_46EF4360ED20(env, 93241, v139);
                            }
                            C0v.h[29] = v166;
                            if (((int)(NativeSupport.raw(93242, v165))) != 0) {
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
                                v141 = NativeSupport.newString(&0x23000600000024);
                                v165 = v141.intern();
                                v143 = NewGlobalRef(v165);
                                v165 = sub_46EF4360ED20(env, 93242, v143);
                            }
                            C0v.h[30] = v165;
                            if (((int)(NativeSupport.raw(93243, v164))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v145 = NativeSupport.newString(stack);
                                v164 = v145.intern();
                                v147 = NewGlobalRef(v164);
                                v164 = sub_46EF4360ED20(env, 93243, v147);
                            }
                            C0v.h[31] = v164;
                            if (((int)(NativeSupport.raw(93244, v163))) != 0) {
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
                                v149 = NativeSupport.newString(&0x55006E00230056);
                                v163 = v149.intern();
                                v151 = NewGlobalRef(v163);
                                v163 = sub_46EF4360ED20(env, 93244, v151);
                            }
                            C0v.h[32] = v163;
                            if (((int)(NativeSupport.raw(93246, v162))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v153 = NativeSupport.newString(stack);
                                v162 = v153.intern();
                                v155 = NewGlobalRef(v162);
                                v162 = sub_46EF4360ED20(env, 93246, v155);
                            }
                            C0v.h[33] = v162;
                            if (((int)(NativeSupport.raw(93248, v161))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v157 = NativeSupport.newString(stack);
                                v161 = v157.intern();
                                v159 = NewGlobalRef(v161);
                                v161 = sub_46EF4360ED20(env, 93248, v159);
                            }
                            C0v.h[34] = v161;
                            return;
                        }
                        // label LABEL_138:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v67 = NativeSupport.newString(stack);
                    v186 = v67.intern();
                    v69 = NewGlobalRef(v186);
                    v186 = sub_46EF4360ED20(env, 93219, v69);
                    if (C0v.i != 0) {
                        // goto LABEL_41;
                    }
                }
                // goto LABEL_138;
            }
        }
        // goto LABEL_138;
    }

    // native EA: 0x46ef36cf0e90  ((JJ)Ljava/lang/Class;)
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

        v53 = C0v.a(arg0);
        v54 = v53;
        if (C0v.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= C0v.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((C0v.h[0] == 0) || (v15 = C0v.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((C0v.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (C0v.class == 0) {
            // goto LABEL_41;
        }
        if (C0v.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (C0v.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, C0v.class, C0v.i);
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
        if (C0v.class == 0) {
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
        if (C0v.class == 0) {
            // goto LABEL_41;
        }
        if (C0v.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, C0v.class, C0v.h);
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

    // native EA: 0x46ef36cf1670  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36cf1af0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (C0v.class == 0) {
            // goto LABEL_4;
        }
        if (C0v.a == 0) {
            // goto LABEL_4;
        }
        v30 = C0v.a(arg0);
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
                if (C0v.class == 0) {
                    // goto LABEL_4;
                }
                if (C0v.b == 0) {
                    // goto LABEL_4;
                }
                v30 = C0v.b(v30);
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

    // native EA: 0x46ef36cf1ed0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (C0v.class == 0) {
            // goto LABEL_4;
        }
        if (C0v.a == 0) {
            // goto LABEL_4;
        }
        v150 = C0v.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0v.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (C0v.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= C0v.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (C0v.h[0] != 0) {
            v16 = C0v.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (C0v.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (C0v.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < C0v.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (C0v.i[0] != 0) {
                        v150 = C0v.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (C0v.i[0] != 0) {
                            v150 = C0v.i[0].substring(v151);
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
                            if (C0v.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0v.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = C0v.b(v150);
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
                            if (C0v.i[0] != 0) {
                                v150 = C0v.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (C0v.i[0] != 0) {
                                    v150 = C0v.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (C0v.i[0] != 0) {
                                        v150 = C0v.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = C0v.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (C0v.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = C0v.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (C0v.h == 0) {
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
                                                if (C0v.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                C0v.h[(int)v151] = v124;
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
                                                        if (C0v.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (C0v.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = C0v.b(v150);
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
                                            if (C0v.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0v.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(93255, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 93255, v94);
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
                                                if (((int)(NativeSupport.raw(93257, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 93257, v148);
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
                                            if (C0v.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0v.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = C0v.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (C0v.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (C0v.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = C0v.b(&0x4F2E1FB4EEFBE);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = C0v.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (C0v.class == 0) {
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
        v108 = C0v.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (C0v.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = C0v.h[0].getKey();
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

    // native EA: 0x46ef36cf3eb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36cf4630  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (C0v.class == 0) {
            // goto LABEL_4;
        }
        if (C0v.a == 0) {
            // goto LABEL_4;
        }
        v37 = C0v.a(arg0);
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
                if (C0v.class == 0) {
                    // goto LABEL_4;
                }
                if (C0v.b == 0) {
                    // goto LABEL_4;
                }
                v37 = C0v.b(v37);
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

    // native EA: 0x46ef36cf4a90  ((JJ)Ljava/lang/reflect/Method;)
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

        if (C0v.class == 0) {
            // goto LABEL_4;
        }
        if (C0v.a == 0) {
            // goto LABEL_4;
        }
        v315 = C0v.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0v.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (C0v.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= C0v.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((C0v.h[0] == 0) || (v16 = C0v.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = C0v.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (C0v.h[0] != 0) {
                v315 = C0v.h[0].getKey();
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
        if (C0v.class == 0) {
            // goto LABEL_4;
        }
        if (C0v.b == 0) {
            // goto LABEL_4;
        }
        v315 = C0v.b(v315);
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
                if (C0v.class == 0) {
                    // goto LABEL_4;
                }
                if (C0v.b == 0) {
                    // goto LABEL_4;
                }
                v315 = C0v.b(v315);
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
        if (C0v.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (C0v.a == 0) {
                // goto LABEL_4;
            }
            v315 = C0v.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(93267, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 93267, v105);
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
                v315 = C0v.b(&0x4F2E1FB4EEFBE);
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
                            if (C0v.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0v.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = C0v.b(v315);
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
                        if (C0v.h == 0) {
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
                        if (C0v.h == 0) {
                            // goto LABEL_289;
                        }
                        C0v.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(93269, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 93269, v172);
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
                        if (((int)(NativeSupport.raw(93271, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 93271, v197);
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
                        if (C0v.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0v.h[0].getName();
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
                        if (C0v.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0v.h[0].getName();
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
                                if (((int)(NativeSupport.raw(93273, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 93273, v223);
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
                        if (C0v.class == 0) {
                            // goto LABEL_4;
                        }
                        if (C0v.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = C0v.b(&0x4F2E1FB4EEFBE);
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
            if (C0v.class == 0) {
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

    // native EA: 0x46ef36cf7fb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 196) {
            if ((((int)v138) != 88) && (((int)v138) != 113)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 244) || (((int)v138) == 197)) {
            // label LABEL_11:
            if (C0v.class == 0) {
                // goto LABEL_22;
            }
            if (C0v.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (C0v.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, C0v.class, C0v.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (C0v.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, C0v.class, C0v.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (C0v.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, C0v.class, C0v.a, arg4);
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
                        case 88:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 197:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 113:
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
        if (C0v.class == 0) {
            // goto LABEL_22;
        }
        if (C0v.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, C0v.class, C0v.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (C0v.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, C0v.class, C0v.h);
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
        if (C0v.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, C0v.class, C0v.a, arg4);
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
                                    if (v138 == 79) {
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
        if (((int)(NativeSupport.raw(93283, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 93283, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(93284, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 93284, v110);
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
        if (((int)(NativeSupport.raw(93285, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 93285, v113);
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

    // native EA: 0x46ef36cf9dd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = C0v.a(arg0);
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

    // native EA: 0x46ef36cfa450  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (C0v.class == 0) {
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
        if (C0v.class == 0) {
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
        if (((int)(NativeSupport.raw(93290, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x300043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 93290, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(93292, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 93292, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(93293, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 93293, v79);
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
            super.<init>(v86, C0v.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36cfb610  (()V)
    // lift confidence: low
    private static void _9eebdd5de285d1a13c261454f1df99b6() {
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
            int v82;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            int v106;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v147;
            int v148;
            int v149;
            long v155;
            int v156;
            int v159;
            long v166;
            long v171;
            long v173;
            long v174;
            long v176;
            long v187;
            long v188;
            long v190;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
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
            long v273;
            long v280;
            long v282;
            long v284;
            long v285;
            long v287;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            int v313;
            long v322;
            long v329;
            long v330;
            long v331;
            long v332;
            long v336;
            long v337;
            long v339;
            long v340;
            long v341;
            long v354;
            int v355;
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
            int v427;
            int v430;
            Object[] v431 = new Object[2];
            Object[] v433 = new Object[2];
            Object[] v435 = new Object[2];
            Object[] v437 = new Object[4];
            Object[] v439 = new Object[4];
            Object[] v440 = new Object[6];
            Object[] v441 = new Object[44];
            Object[] v443 = new Object[113];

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
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v329 == 0) {
            // goto LABEL_351;
        }
        v329 = v329.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.mx == 0) {
            // goto LABEL_4;
        }
        v329 = odd.mx(v329);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0v.class == 0) {
            // goto LABEL_4;
        }
        if (C0v.a == 0) {
            // goto LABEL_4;
        }
        C0v.a = v329;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v329 = 35;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v329 = new Object[(int)v329];
        if (v329 == 0) {
            // goto LABEL_4;
        }
        if (C0v.h == 0) {
            // goto LABEL_4;
        }
        C0v.h = v329;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v329 = 35;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v329 = new String[(int)v329];
        if (v329 == 0) {
            // goto LABEL_4;
        }
        if (C0v.i == 0) {
            // goto LABEL_4;
        }
        C0v.i = v329;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0v.a == 0) {
            // goto LABEL_4;
        }
        C0v.a();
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
        v331.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v331);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0v.class == 0) {
            // goto LABEL_4;
        }
        if (C0v.d == 0) {
            // goto LABEL_4;
        }
        C0v.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0v.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = C0v.a ^ 0x21B87BC1E8B5;
        if (((int)(NativeSupport.raw(93301, v365))) != 0) {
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
            v365 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v365);
            v31 = sub_46EF4360ED20(env, 93301, v51);
        }
        v329 = Cipher.getInstance(v31);
        v330 = (int)(((int)(v329 >>> 32)) >>> 32);
        v330 = 2;
        if (((int)(NativeSupport.raw(93303, v364))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v364 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v364);
            v36 = sub_46EF4360ED20(env, 93303, v54);
        }
        v331.m256i_i64[0] = v36;
        v331.m256i_i64[0] = SecretKeyFactory.getInstance(v331);
        v331.m256i_i32[2] = 8;
        v40 = new byte[8];
        v331.m256i_i64[1] = v40;
        if (v40 != 0) {
            v331.m256i_i64[2] = v40;
            v331.m256i_i32[6] = 0;
            v42 = HIBYTE(C0v.a);
            v332 = (int)(((int)(v42 >>> 32)) >>> 32);
            v339 = (byte)v42;
            v332 = (byte)v42;
            if ((v331.m256i_i32[6] >= v40.length) || (v331.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v331.m256i_u32[6], 1, v332);
            do {
                v331.m256i_i64[2] = v331.m256i_i64[1];
                v331.m256i_i32[6] = 1;
                v332 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v331.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v331.m256i_i64[1].length;
                if ((v331.m256i_i32[6] >= v58) || (v331.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v331.m256i_i64[1], v331.m256i_u32[6], 1, v332);
                if (0 >= 0xFF) {
                    v430 = *v331.m256i_i8;
                    *v331.m256i_i8 = v430;
                } else {
                    v56 = 0 + 1;
                }
                v331.m256i_i32[4] = ++v46;
                v331.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v331.m256i_i64[2] = new DESKeySpec();
            if (v331.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v331.m256i_u64[2]) = *(v331.m256i_u64[1]);
            v331.m256i_i64[1] = v331.m256i_i64[3];
            v331.m256i_i64[2] = v331.m256i_i64[3];
            v331.m256i_i64[3] = v331.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v331.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v331.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v331.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v331.m256i_i64[0] = v331.m256i_i64[0].generateSecret(v331.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v331.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v331.m256i_i64[2] = v65;
            v331.m256i_i32[6] = 8;
            v331.m256i_i64[3] = new byte[8];
            if (v331.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v331.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v331.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v329 == 0) {
                // goto LABEL_351;
            }
            v329.init(v330);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v329 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v329];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v329 = 0;
            if (((int)(NativeSupport.raw(93305, v363))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v363 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v363);
                v74 = sub_46EF4360ED20(env, 93305, v77);
            }
            v329 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v354 = v329;
            while (1) {
                v337 = v56;
                v341 = 0;
                v83 = (-1) + 1;
                v330 = v83;
                v84 = (int)(((int)(v330 >>> 32)) >>> 32);
                v331.m256i_i32[2] = 40;
                v84 = 40 + v83;
                v331.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v329 = v74.substring(v330);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v330 = -1;
                if (((int)(NativeSupport.raw(93309, v362))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v362 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v362);
                    v87 = sub_46EF4360ED20(env, 93309, v90);
                }
                v331.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v329 == 0) {
                    // goto LABEL_351;
                }
                v330 = v329.getBytes(v331);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v331.m256i_i64[0] = v330;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v329 == 0) {
                    // goto LABEL_351;
                }
                v330 = v329.doFinal(v331);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (C0v.class == 0) {
                    // goto LABEL_4;
                }
                if (C0v.a == 0) {
                    // goto LABEL_4;
                }
                v330 = C0v.a(v330);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v330 == 0) {
                    // goto LABEL_351;
                }
                v330 = v330.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v337) < 0xFF) {
                    v104 = v337 + 1;
        }
                v336 = 0;
                v331.m256i_i32[0] = v341;
                v331.m256i_i64[0] = v330;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v341] = v330;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v329 = 40 + v83;
                v106 = 40 + v83;
                v330 = __PAIR64__((int)(v329 >>> 32), v354);
                if ((40 + v83) >= ((int)v354)) {
                    break;
                }
                v330 = v106;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v329 = v74.charAt(v330);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v336) == 255) {
                } else {
                    v109 = v336 + 1;
                }
                v82 = v341 + 1;
            }
            if (C0v.class == 0) {
                // goto LABEL_4;
            }
            if (C0v.b == 0) {
                // goto LABEL_4;
            }
            C0v.b = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v116 = new ConcurrentHashMap();
            if (v116 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v116 == 0) {
                // goto LABEL_351;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C0v.class == 0) {
                // goto LABEL_4;
            }
            if (C0v.c == 0) {
                // goto LABEL_4;
            }
            C0v.c = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v123 = new HashMap();
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v331.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v331);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C0v.class == 0) {
                // goto LABEL_4;
            }
            if (C0v.g == 0) {
                // goto LABEL_4;
            }
            C0v.g = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(93311, v361))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v129 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v361 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v361);
                v128 = sub_46EF4360ED20(env, 93311, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v329 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v330 = (int)(((int)(v329 >>> 32)) >>> 32);
            v330 = 2;
            if (((int)(NativeSupport.raw(93312, v360))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v360 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v360);
                v136 = sub_46EF4360ED20(env, 93312, v139);
            }
            v331.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v331.m256i_i64[0] = SecretKeyFactory.getInstance(v331);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v331.m256i_i32[2] = 8;
            v143 = new byte[8];
            v331.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v331.m256i_i64[2] = v143;
            v331.m256i_i32[6] = 0;
            v332 = __PAIR64__((int)(v42 >>> 32), v339);
            if ((v331.m256i_i32[6] >= v143.length) || (v331.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v331.m256i_u32[6], 1, v332);
            do {
                v331.m256i_i64[2] = v331.m256i_i64[1];
                v336 = 1;
                v331.m256i_i32[6] = 1;
                v155 = ((long)(v30 << 8)) >> 56;
                v332 = (int)(((int)(v155 >>> 32)) >>> 32);
                v332 = (byte)v155;
                if (v331.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v156 = v331.m256i_i64[1].length;
                if ((v331.m256i_i32[6] >= v156) || (v331.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v331.m256i_i64[1], v331.m256i_u32[6], 1, v332);
                if (v336 >= 0xFF) {
                    v427 = *v331.m256i_i8;
                    *v331.m256i_i8 = v427;
                } else {
                    ++v149;
                }
                v148 = v336 + 1;
                v331.m256i_i32[4] = v336 + 1;
                v331.m256i_i32[6] = 8;
                v147 = 8 + 8;
            } while (v147 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v331.m256i_i64[2] = new DESKeySpec();
            if (v331.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v331.m256i_u64[2]) = *(v331.m256i_u64[1]);
            v331.m256i_i64[1] = v331.m256i_i64[3];
            v331.m256i_i64[2] = v331.m256i_i64[3];
            v331.m256i_i64[3] = v331.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v331.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v331.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v331.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v331.m256i_i64[0] = v331.m256i_i64[0].generateSecret(v331.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v166 = new IvParameterSpec();
            v331.m256i_i64[1] = v166;
            if (v166 == 0) {
                // goto LABEL_4;
            }
            v331.m256i_i64[2] = v166;
            v331.m256i_i32[6] = 8;
            v331.m256i_i64[3] = new byte[8];
            if (v331.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v331.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v331.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v329 == 0) {
                // goto LABEL_351;
            }
            v329.init(v330);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v329 = 54;
            v171 = new long[54];
            if (v171 == 0) {
                // goto LABEL_4;
            }
            v329 = 0;
            if (((int)(NativeSupport.raw(93314, v359))) != 0) {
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
                v174 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v359 = v174.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v176 = NewGlobalRef(v359);
                v173 = sub_46EF4360ED20(env, 93314, v176);
            }
            v329 = sub_46EF4360F510(env, v173);
            v330 = 0;
            v331.m256i_i32[0] = 8;
            // label LABEL_212:
            v340 = v329;
            v336 = 8;
            if (v173 == 0) {
                // goto LABEL_351;
            }
            v329 = v173.substring(v330);
            if (((int)(NativeSupport.raw(93321, v358))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v358 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v190 = NewGlobalRef(v358);
                v187 = sub_46EF4360ED20(env, 93321, v190);
            }
            if (v329 != 0) {
                v329 = v329.getBytes(v187);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v330 = 0;
                v331.m256i_i64[0] = v329;
                v331.m256i_i32[2] = 0;
                if (v329 != 0) {
                    if ((v331.m256i_i32[2] < v329.length) && (v331.m256i_i32[2] >= 0)) {
                        v194 = GetPrimitiveArrayCritical(v329, 0);
                        v331.m256i_i32[0] = *(v194 + v331.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v329, v194, 2);
                        v331.m256i_i64[0] = ((long)v331.m256i_u32[0]) << 56;
                        v331.m256i_i64[1] = v329;
                        v331.m256i_i32[4] = 1;
                        if ((v331.m256i_i32[4] < v329.length) && (v331.m256i_i32[4] >= 0)) {
                            v196 = GetPrimitiveArrayCritical(v329, 0);
                            v331.m256i_i32[2] = *(v196 + v331.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v329, v196, 2);
                            v331.m256i_i64[2] = 2;
                            v331.m256i_i64[0] = ((long)v331.m256i_u8[8]) << 48;
                            v331.m256i_i64[1] = v329;
                            if ((v331.m256i_i32[4] < v329.length) && (v331.m256i_i32[4] >= 0)) {
                                v198 = GetPrimitiveArrayCritical(v329, 0);
                                v331.m256i_i32[2] = *(v198 + v331.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v329, v198, 2);
                                v331.m256i_i64[2] = 3;
                                v331.m256i_i64[0] = ((long)v331.m256i_u8[8]) << 40;
                                v331.m256i_i64[1] = v329;
                                if ((v331.m256i_i32[4] < v329.length) && (v331.m256i_i32[4] >= 0)) {
                                    v200 = GetPrimitiveArrayCritical(v329, 0);
                                    v331.m256i_i32[2] = *(v200 + v331.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v329, v200, 2);
                                    v331.m256i_i64[2] = 4;
                                    v331.m256i_i64[0] = ((long)v331.m256i_u8[8]) << 32;
                                    v331.m256i_i64[1] = v329;
                                    if ((v331.m256i_i32[4] < v329.length) && (v331.m256i_i32[4] >= 0)) {
                                        v202 = GetPrimitiveArrayCritical(v329, 0);
                                        v331.m256i_i32[2] = *(v202 + v331.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v329, v202, 2);
                                        v331.m256i_i64[2] = 5;
                                        v331.m256i_i64[0] = (int)(v331.m256i_i32[2] << 24);
                                        v331.m256i_i64[1] = v329;
                                        if ((v331.m256i_i32[4] < v329.length) && (v331.m256i_i32[4] >= 0)) {
                                            v204 = GetPrimitiveArrayCritical(v329, 0);
                                            v331.m256i_i32[2] = *(v204 + v331.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v329, v204, 2);
                                            v331.m256i_i64[2] = 6;
                                            v331.m256i_i64[0] = v331.m256i_u8[8] << 16;
                                            v331.m256i_i64[1] = v329;
                                            if ((v331.m256i_i32[4] < v329.length) && (v331.m256i_i32[4] >= 0)) {
                                                v206 = GetPrimitiveArrayCritical(v329, 0);
                                                v331.m256i_i32[2] = *(v206 + v331.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v329, v206, 2);
                                                v331.m256i_i64[2] = 7;
                                                v331.m256i_i64[0] = (int)(v331.m256i_i16[4] << 8);
                                                v331.m256i_i64[1] = v329;
                                                if ((v331.m256i_i32[4] < v329.length) && (v331.m256i_i32[4] >= 0)) {
                                                    v208 = GetPrimitiveArrayCritical(v329, 0);
                                                    v331.m256i_i32[2] = *(v208 + v331.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v329, v208, 2);
                                                    v331.m256i_i64[0] = v331.m256i_u8[8];
                                                    v331.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v331.m256i_u64[1]) = *v331.m256i_i8;
                                                    v331.m256i_i64[0] = v331.m256i_i64[2];
                                                    v331.m256i_i32[2] = 8;
                                                    v210 = new byte[8];
                                                    v331.m256i_i64[1] = v210;
                                                    if (v210 != 0) {
                                                        v355 = 0 + 1;
                                                        while (1) {
                                                            v339 = v336;
                                                            v340 = v340;
                                                            v331.m256i_i64[2] = v210;
                                                            v331.m256i_i32[6] = 0;
                                                            v332 = (int)(SHIBYTE(v331.m256i_i64[1]));
                                                            if (v331.m256i_i32[6] >= v210.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v210, v331.m256i_u32[6], 1, v332, String.class);
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v331.m256i_i32[6] = 1;
                                                            v332 = (int)(SBYTE6(v331.m256i_i64[1]));
                                                            v226 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[6] >= v226) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v331.m256i_i64[1], v331.m256i_u32[6], 1, v332);
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v331.m256i_i32[6] = 2;
                                                            v332 = (int)(SBYTE5(v331.m256i_i64[1]));
                                                            v228 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[6] >= v228) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v331.m256i_i64[1], v331.m256i_u32[6], 1, v332);
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v331.m256i_i32[6] = 3;
                                                            v230 = (int)(v331.m256i_i64[1] >>> 32);
                                                            v230 = SBYTE4(v331.m256i_i64[1]);
                                                            v231 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[6] >= v231) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v331.m256i_i64[1], v331.m256i_u32[6], 1, v230);
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v331.m256i_i32[6] = 4;
                                                            v233 = v331.m256i_i64[1] >> 24;
                                                            v233 = SBYTE3(v331.m256i_i64[1]);
                                                            v234 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[6] >= v234) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v331.m256i_i64[1], v331.m256i_u32[6], 1, v233);
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v331.m256i_i32[6] = 5;
                                                            v236 = v331.m256i_i64[1] >> 16;
                                                            v236 = SBYTE2(v331.m256i_i64[1]);
                                                            v237 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[6] >= v237) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v331.m256i_i64[1], v331.m256i_u32[6], 1, v236);
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v331.m256i_i32[6] = 6;
                                                            v239 = v331.m256i_i64[1] >> 8;
                                                            v239 = SBYTE1(v331.m256i_i64[1]);
                                                            v240 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[6] >= v240) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v331.m256i_i64[1], v331.m256i_u32[6], 1, v239);
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v331.m256i_i32[6] = 7;
                                                            v332 = (int)(((int)(v331.m256i_i64[1] >>> 32)) >>> 32);
                                                            v332 = (byte)v331.m256i_i64[1];
                                                            v242 = v331.m256i_i64[1].length;
                                                            if ((v331.m256i_i32[6] >= v242) || (v331.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v331.m256i_i64[1], v331.m256i_u32[6], 1, v332);
                                                            v331.m256i_i64[1] = v329;
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v331.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v331.m256i_i64[1] = v331.m256i_i64[1].doFinal(v331.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v331.m256i_i32[4] = 0;
                                                            if (v331.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v246 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[4] >= v246) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v247 = GetPrimitiveArrayCritical(v331.m256i_i64[1], 0);
                                                            v331.m256i_i32[2] = *(v247 + v331.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v331.m256i_i64[1], v247, 2);
                                                            v331.m256i_i64[1] = ((long)v331.m256i_u32[2]) << 56;
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v331.m256i_i32[6] = 1;
                                                            v248 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[6] >= v248) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v249 = GetPrimitiveArrayCritical(v331.m256i_i64[1], 0);
                                                            v331.m256i_i32[4] = *(v249 + v331.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v331.m256i_i64[1], v249, 2);
                                                            v331.m256i_i64[3] = 2;
                                                            v331.m256i_i64[1] = ((long)v331.m256i_u8[16]) << 48;
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v250 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[6] >= v250) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v251 = GetPrimitiveArrayCritical(v331.m256i_i64[1], 0);
                                                            v331.m256i_i32[4] = *(v251 + v331.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v331.m256i_i64[1], v251, 2);
                                                            v331.m256i_i64[3] = 3;
                                                            v331.m256i_i64[1] = ((long)v331.m256i_u8[16]) << 40;
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v252 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[6] >= v252) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v253 = GetPrimitiveArrayCritical(v331.m256i_i64[1], 0);
                                                            v331.m256i_i32[4] = *(v253 + v331.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v331.m256i_i64[1], v253, 2);
                                                            v331.m256i_i64[3] = 4;
                                                            v331.m256i_i64[1] = ((long)v331.m256i_u8[16]) << 32;
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v254 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[6] >= v254) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v331.m256i_i64[1], 0);
                                                            v331.m256i_i32[4] = *(v255 + v331.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v331.m256i_i64[1], v255, 2);
                                                            v331.m256i_i64[3] = 5;
                                                            v331.m256i_i64[1] = (int)(v331.m256i_i32[4] << 24);
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v256 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[6] >= v256) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v331.m256i_i64[1], 0);
                                                            v331.m256i_i32[4] = *(v257 + v331.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v331.m256i_i64[1], v257, 2);
                                                            v331.m256i_i64[3] = 6;
                                                            v331.m256i_i64[1] = v331.m256i_u8[16] << 16;
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v258 = v331.m256i_i64[1].length;
                                                            if (v331.m256i_i32[6] >= v258) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v259 = GetPrimitiveArrayCritical(v331.m256i_i64[1], 0);
                                                            v331.m256i_i32[4] = *(v259 + v331.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v331.m256i_i64[1], v259, 2);
                                                            v331.m256i_i64[3] = 7;
                                                            v331.m256i_i64[1] = (int)(v331.m256i_i16[8] << 8);
                                                            v331.m256i_i64[2] = v331.m256i_i64[1];
                                                            v260 = v331.m256i_i64[1].length;
                                                            if ((v331.m256i_i32[6] >= v260) || (v331.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v261 = GetPrimitiveArrayCritical(v331.m256i_i64[1], 0);
                                                            v331.m256i_i32[4] = *(v261 + v331.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v331.m256i_i64[1], v261, 2);
                                                            v331.m256i_i64[3] = 255;
                                                            v331.m256i_i64[1] = v331.m256i_u8[16];
                                                            *(v331.m256i_u64[1]) = *v331.m256i_i8;
                                                            v331.m256i_i64[0] = v331.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v262 = 0 + 1;
                                                            }
                                                            if (v331.m256i_i32[2] != 0) {
                                                                if (v171 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v330) >= v171.length) || (((int)v330) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v330, 1, v331.m256i_i64[0], Cipher.class);
                                                                v329 = v339;
                                                                v330 = v340;
                                                                if (((int)v339) < ((int)v340)) {
                                                                    if (v262 == 255) {
                                                                    } else {
                                                                        v159 = v262 + 1;
                                                                    }
                                                                    v330 = v339;
                                                                    v313 = v339 + 8;
                                                                    v331.m256i_i32[0] = v339 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(93323, v357))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v280 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v357 = v280.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v282 = NewGlobalRef(v357);
                                                                    v273 = sub_46EF4360ED20(env, 93323, v282);
                                                                }
                                                                v329 = sub_46EF4360F510(env, v273);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v329 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v273) >= v329.length) || (((int)v273) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v273, 1, v331.m256i_i64[0], String.class);
                                                                v329 = v339;
                                                                v330 = v340;
                                                                if (((int)v339) >= ((int)v340)) {
                                                                    C0v.e = v171;
                                                                    v322 = new ConcurrentHashMap();
                                                                    if (v322 != 0) {
                                                                        if (v322 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        C0v.f = v322;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v262 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v262;
                                                            }
                                                            // label LABEL_303:
                                                            v337 = 0;
                                                            v340 = v340;
                                                            v330 = v339;
                                                            v341 = v339 + 8;
                                                            v331.m256i_i32[0] = v339 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v173 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v329 = v173.substring(v330);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(93324, v356))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v285 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v356 = v285.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v287 = NewGlobalRef(v356);
                                                                v284 = sub_46EF4360ED20(env, 93324, v287);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v329 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v329 = v329.getBytes(v284);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v330 = v355;
                                                            v331.m256i_i64[0] = v329;
                                                            v331.m256i_i32[2] = 0;
                                                            if (v329 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v331.m256i_i32[2] >= v329.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v290 = GetPrimitiveArrayCritical(v329, 0);
                                                            v331.m256i_i32[0] = *(v290 + v331.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v329, v290, 2);
                                                            v331.m256i_i64[0] = ((long)v331.m256i_u32[0]) << 56;
                                                            v331.m256i_i64[1] = v329;
                                                            v331.m256i_i32[4] = 1;
                                                            if (v331.m256i_i32[4] >= v329.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v292 = GetPrimitiveArrayCritical(v329, 0);
                                                            v331.m256i_i32[2] = *(v292 + v331.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v329, v292, 2);
                                                            v331.m256i_i64[2] = 2;
                                                            v331.m256i_i64[0] = ((long)v331.m256i_u8[8]) << 48;
                                                            v331.m256i_i64[1] = v329;
                                                            if (v331.m256i_i32[4] >= v329.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v294 = GetPrimitiveArrayCritical(v329, 0);
                                                            v331.m256i_i32[2] = *(v294 + v331.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v329, v294, 2);
                                                            v331.m256i_i64[2] = 3;
                                                            v331.m256i_i64[0] = ((long)v331.m256i_u8[8]) << 40;
                                                            v331.m256i_i64[1] = v329;
                                                            if (v331.m256i_i32[4] >= v329.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v296 = GetPrimitiveArrayCritical(v329, 0);
                                                            v331.m256i_i32[2] = *(v296 + v331.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v329, v296, 2);
                                                            v331.m256i_i64[2] = 4;
                                                            v331.m256i_i64[0] = ((long)v331.m256i_u8[8]) << 32;
                                                            v331.m256i_i64[1] = v329;
                                                            if (v331.m256i_i32[4] >= v329.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v298 = GetPrimitiveArrayCritical(v329, 0);
                                                            v331.m256i_i32[2] = *(v298 + v331.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v329, v298, 2);
                                                            v331.m256i_i64[2] = 5;
                                                            v331.m256i_i64[0] = (int)(v331.m256i_i32[2] << 24);
                                                            v331.m256i_i64[1] = v329;
                                                            if (v331.m256i_i32[4] >= v329.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v300 = GetPrimitiveArrayCritical(v329, 0);
                                                            v331.m256i_i32[2] = *(v300 + v331.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v329, v300, 2);
                                                            v331.m256i_i64[2] = 6;
                                                            v331.m256i_i64[0] = v331.m256i_u8[8] << 16;
                                                            v331.m256i_i64[1] = v329;
                                                            if (v331.m256i_i32[4] >= v329.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v331.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v302 = GetPrimitiveArrayCritical(v329, 0);
                                                            v331.m256i_i32[2] = *(v302 + v331.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v329, v302, 2);
                                                            v331.m256i_i64[2] = 7;
                                                            v331.m256i_i64[0] = (int)(v331.m256i_i16[4] << 8);
                                                            v331.m256i_i64[1] = v329;
                                                            if ((v331.m256i_i32[4] >= v329.length) || (v331.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v304 = GetPrimitiveArrayCritical(v329, 0);
                                                            v331.m256i_i32[2] = *(v304 + v331.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v329, v304, 2);
                                                            *v331.m256i_i8 = v331.m256i_u8[8] | ((int)v331.m256i_u64[0]);
                                                            *(v331.m256i_u64[1]) = *v331.m256i_i8;
                                                            v331.m256i_i64[0] = v331.m256i_i64[2];
                                                            v331.m256i_i32[2] = 8;
                                                            v331.m256i_i64[1] = new byte[8];
                                                            ++v355;
                                                            if (v331.m256i_i64[1] == 0) {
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
                    // goto LABEL_339;
                }
            }
            // label LABEL_351:
            // label LABEL_352:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
