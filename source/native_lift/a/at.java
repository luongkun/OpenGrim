package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/at
public class at {

    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public at() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef35f160b0  (()La/le;)
    // lift confidence: low
    public le l() {
            long v6;
            long v8;
            long v12;
            long v16;
            long v20;
            long v25;
            long v29;
            long v33;
            long v37;
            long v39;
            long v43;
            long v45;
            long v47;
            long v54;
            long v59;
            long v69;
            long v71;
            long v72;
            long v77;
            long v79;
            long v81;
            long v88;
            long v93;
            long v103;
            long v105;
            long v106;
            long v111;
            long v118;
            long v130;
            long v146;
            long v147;
            long v152;
            long v155;
            long v163;
            long v170;
            long v184;
            long v189;
            long v193;
            long v197;
            long v201;
            long v205;
            long v208;
            long v212;
            long v216;
            long v219;
            long v224;
            long v226;
            long v238;
            long v242;
            long v244;
            long v246;
            long v248;
            long v256;
            long v262;
            long v266;
            long v270;
            long v273;
            long v281;
            long v293;
            long v301;
            long v302;
            long v307;
            long v309;
            long v311;
            long v319;
            long v325;
            long v331;
            long v334;
            long v335;
            long v338;
            long v340;
            long v344;
            long v348;
            long v353;
            long v355;
            long v362;
            long v367;
            long v377;
            long v379;
            long v380;
            long v383;
            long v390;
            long v392;
            long v404;
            long v405;
            long v406;
            long v407;
            long v408;
            long v410;
            long v411;
            long v412;
            long v413;
            int v414;
            long v415;
            long v416;
            long v417;

        v6 = at.a ^ 0x17B8821F6291;
        v410 = (int)(((at.a ^ 0x17B8821F6291) >> 32) >>> 32);
        v413 = 48;
        v410 = 31969;
        v411 = at.a ^ 0x291B5E643CFF1D6B;
        if (((int)(NativeSupport.raw(58231, v404))) == 0) {
            v45 = Object.lookup();
            return null;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v407 = v45.findStatic();
            return null;
            v59 = new Class[2];
            v59[0] = Integer.TYPE;
            v59[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v45;
            v72 = &aBxes[3];
            v71[1] = v72;
            v71[2] = v69;
            v404 = InternalUtil.invokeMethodHandle();
            v404 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 58231, v77);
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v410 = QX.E(v20);
        v411 = 504;
        v412 = at.a ^ 0x73F8CC742576073;
        if (((int)(NativeSupport.raw(58232, v404))) == 0) {
            v79 = Object.lookup();
            return null;
            v81 = new Class[3];
            v81[0] = MethodHandles.Lookup.class;
            v81[1] = String.class;
            v81[2] = MethodType.class;
            v88 = MethodType.methodType();
            return null;
            v79.findStatic();
            return null;
            v93 = new Class[2];
            v93[0] = Integer.TYPE;
            v93[1] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v79;
            v106 = &aBxes[3];
            v105[1] = v106;
            v105[2] = v103;
            v404 = InternalUtil.invokeMethodHandle();
            v404 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 58232, v111);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v412 = (at.a ^ 0x23067D303F25) >> 32;
        v413 = ((int)(at.a ^ 0x7D303F25)) >> 16;
        v414 = ((int)at.a) ^ 0x3F25;
        if (((int)(NativeSupport.raw(58233, v404))) == 0) {
            v405 = Object.lookup();
            v118 = new Class[1];
            v118[0] = Object.class;
            v408 = MethodType.methodType();
            v130 = new Class[4];
            v130[0] = Integer.TYPE;
            v130[1] = Short.TYPE;
            v130[2] = Character.TYPE;
            v130[3] = CFz.class;
            v146 = MethodType.methodType();
            v147 = MethodHandleNatives.linkMethodHandleConstant();
            v152 = new Class[1];
            v152[0] = CFz.class;
            v406 = MethodType.methodType();
            return null;
            v155 = new Class[6];
            v155[0] = MethodHandles.Lookup.class;
            v155[1] = String.class;
            v155[2] = MethodType.class;
            v155[3] = MethodType.class;
            v155[4] = MethodHandle.class;
            v155[5] = MethodType.class;
            v163 = MethodType.methodType();
            v405 = v405.findStatic();
            return null;
            v170 = new Class[3];
            v170[0] = Integer.TYPE;
            v170[1] = Short.TYPE;
            v170[2] = Character.TYPE;
            v184 = MethodType.methodType();
            v189 = new Object[6];
            v189[0] = v405;
            v189[1] = "accept";
            v189[2] = v184;
            v189[3] = v408;
            v189[4] = v147;
            v189[5] = v406;
            v404 = InternalUtil.invokeMethodHandle();
            v404 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 58233, v193);
        }
        v39 = new Object[3];
        v43 = Integer.valueOf();
        v39[0] = v43;
        v197 = Short.valueOf();
        v39[1] = v197;
        v201 = Character.valueOf();
        v39[2] = v201;
        v205 = InternalUtil.invokeSpread();
        if (v410 == 0) {
            // goto LABEL_294;
        }
        v410 = v410.u(v37);
        v411 = 17011;
        v412 = at.a ^ 0x544A57E24576A3FC;
        if (((int)(NativeSupport.raw(58234, v404))) == 0) {
            v353 = Object.lookup();
            return null;
            v355 = new Class[3];
            v355[0] = MethodHandles.Lookup.class;
            v355[1] = String.class;
            v355[2] = MethodType.class;
            v362 = MethodType.methodType();
            return null;
            v405 = v353.findStatic();
            return null;
            v367 = new Class[2];
            v367[0] = Integer.TYPE;
            v367[1] = Long.TYPE;
            v377 = MethodType.methodType();
            v379 = new Object[3];
            v379[0] = v353;
            v380 = &aBxes[3];
            v379[1] = v380;
            v379[2] = v377;
            v404 = InternalUtil.invokeMethodHandle();
            v404 = InternalUtil.spreadOf();
            v383 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 58234, v383);
        }
        v208 = new Object[2];
        v212 = Integer.valueOf();
        v208[0] = v212;
        v216 = Long.valueOf();
        v208[1] = v216;
        v219 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(58235, v404))) == 0) {
            v417 = Object.lookup();
            v224 = env;
            NativeSupport.raw(a1, Void.class);
            v226 = new Class[1];
            v226[0] = Object.class;
            v416 = MethodType.methodType();
            v238 = new Class[1];
            v238[0] = CFz.class;
            v390 = (int)(((int)(v238 >>> 32)) >>> 32);
            v242 = MethodType.methodType();
            v390 = 6;
            v415 = MethodHandleNatives.linkMethodHandleConstant();
            v244 = new Class[1];
            v244[0] = CFz.class;
            v246 = MethodType.methodType();
            return null;
            v248 = new Class[6];
            v248[0] = MethodHandles.Lookup.class;
            v248[1] = String.class;
            v248[2] = MethodType.class;
            v248[3] = MethodType.class;
            v248[4] = MethodHandle.class;
            v248[5] = MethodType.class;
            v256 = MethodType.methodType();
            return null;
            v406 = v417.findStatic();
            return null;
            v392 = new Class[0];
            v262 = MethodType.methodType();
            v266 = new Object[6];
            v266[0] = v417;
            v266[1] = "accept";
            v266[2] = v262;
            v266[3] = v416;
            v266[4] = v415;
            v266[5] = v246;
            v404 = InternalUtil.invokeMethodHandle();
            v404 = InternalUtil.spreadOf();
            v270 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 58235, v270);
        }
        new Object[0];
        v273 = InternalUtil.invokeSpread();
        if (v410 != 0) {
            v410 = v410.u(v219);
            v411 = at.a ^ 0x724167C535EB;
            if (((int)(NativeSupport.raw(58236, v404))) == 0) {
                v406 = Object.lookup();
                v281 = new Class[1];
                v281[0] = sv.class;
                v408 = MethodType.methodType();
                v293 = new Class[2];
                v293[0] = Long.TYPE;
                v293[1] = sv.class;
                v301 = MethodType.methodType();
                v302 = MethodHandleNatives.linkMethodHandleConstant();
                v307 = new Class[1];
                v307[0] = sv.class;
                v309 = MethodType.methodType();
                return null;
                v311 = new Class[6];
                v311[0] = MethodHandles.Lookup.class;
                v311[1] = String.class;
                v311[2] = MethodType.class;
                v311[3] = MethodType.class;
                v311[4] = MethodHandle.class;
                v311[5] = MethodType.class;
                v319 = MethodType.methodType();
                return null;
                v406 = v406.findStatic();
                return null;
                v325 = new Class[1];
                v325[0] = Long.TYPE;
                v331 = MethodType.methodType();
                v334 = new Object[6];
                v334[0] = v406;
                v335 = &aBxes[2];
                v334[1] = v335;
                v334[2] = v331;
                v334[3] = v408;
                v334[4] = v302;
                v334[5] = v309;
                v404 = InternalUtil.invokeMethodHandle();
                v404 = InternalUtil.spreadOf();
                v338 = NewGlobalRef(v404);
                v404 = sub_46EF4360ED20(a1, 58236, v338);
            }
            v340 = new Object[1];
            v344 = Long.valueOf();
            v340[0] = v344;
            v348 = InternalUtil.invokeSpread();
            if (v410 != 0) {
                v410 = v410.Y(v348);
                if (v410 != 0) {
                    v410 = v410.t();
                    return null;
                }
            }
        } else {
            // label LABEL_294:
        }
    }

    // native EA: 0x46ef35f1a970  ((JLa/sv;)V)
    // lift confidence: low
    private static void lambda$command$2(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallObjectMethodA x5, CallStaticVoidMethodA x2, ExceptionCheck x1528, ExceptionClear x2912, ExceptionOccurred x2920, GetArrayLength x60, GetStaticLongField x1, GetStaticObjectField x433, IsInstanceOf x2880, NewGlobalRef x151, NewIntArray x2, NewObjectArray x612, NewStringUTF x305, PopLocalFrame x1, SetIntArrayRegion x60, SetObjectArrayElement x1603, Throw x35, ThrowNew x43
        return;
    }

    // native EA: 0x46ef35fc8c90  ((Ljava/lang/String;IILjava/lang/Boolean;)V)
    // lift confidence: low
    private static void lambda$command$5(String arg0, int arg1, int arg2, Boolean arg3) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x2, ExceptionCheck x990, ExceptionClear x1970, ExceptionOccurred x1965, GetArrayLength x52, GetStaticLongField x1, GetStaticObjectField x288, IsInstanceOf x1942, NewGlobalRef x99, NewIntArray x3, NewObjectArray x395, NewStringUTF x198, SetIntArrayRegion x52, SetObjectArrayElement x1009, Throw x3, ThrowNew x32
        return;
    }

    // native EA: 0x46ef3603c090  ((Ljava/lang/String;JLjava/lang/Boolean;)V)
    // lift confidence: low
    private static void lambda$command$4(String arg0, long arg1, Boolean arg2) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x2, ExceptionCheck x814, ExceptionClear x1519, ExceptionOccurred x1516, GetArrayLength x43, GetStaticLongField x1, GetStaticObjectField x234, IsInstanceOf x1496, NewGlobalRef x81, NewIntArray x3, NewObjectArray x324, NewStringUTF x162, SetIntArrayRegion x43, SetObjectArrayElement x832, Throw x5, ThrowNew x24
        return;
    }

    // native EA: 0x46ef36091230  ((JLjava/lang/String;Ljava/lang/Boolean;)V)
    // lift confidence: low
    private static void lambda$command$3(long arg0, String arg1, Boolean arg2) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x503, GetArrayLength x25, GetStaticLongField x1, GetStaticObjectField x145, NewGlobalRef x50, NewIntArray x1, NewObjectArray x200, NewStringUTF x100, SetIntArrayRegion x25, SetObjectArrayElement x512, ThrowNew x27
        return;
    }

    // native EA: 0x46ef360af830  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$command$1(CFz arg0) {
            long v9;
            long v12;
            long v26;
            long v27;
            long v29;
            long v32;
            long v35;
            long v43;
            long v48;
            long v52;
            long v58;
            long v60;
            long v62;
            long v68;
            long v69;
            long v70;
            long v72;

        if (((int)(NativeSupport.raw(58588, v68))) == 0) {
            v12 = Object.lookup();
            return;
            new Class[0];
            v72 = MethodType.methodType();
            return;
            v69 = new Class[0];
            v60 = (int)(((int)(v69 >>> 32)) >>> 32);
            v26 = MethodType.methodType();
            return;
            v60 = 6;
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return;
            v29 = new Class[0];
            v69 = MethodType.methodType();
            return;
            v32 = new Class[6];
            v35 = env;
            NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v32[3] = MethodType.class;
            v32[4] = MethodHandle.class;
            v32[5] = MethodType.class;
            v43 = MethodType.methodType();
            return;
            return;
            v62 = new Class[0];
            v48 = MethodType.methodType();
            v52 = new Object[6];
            v52[0] = v12;
            v52[1] = "get";
            v52[2] = v48;
            v52[3] = v72;
            v52[4] = v27;
            v52[5] = v69;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(a1, 58588, v58);
        }
        new Object[0];
        v9 = InternalUtil.invokeSpread();
        if (arg0 != 0) {
            v70 = arg0.m(v9);
        }
    }

    // native EA: 0x46ef360b03c0  ((ISCLa/CFz;)V)
    // lift confidence: medium
    private static void lambda$command$0(int arg0, short arg1, char arg2, CFz arg3) {
            long v8;
            long v15;
            int v16;
            long v17;
            long v19;
            long v23;
            long v27;
            long v31;
            long v33;
            long v37;
            long v41;
            long v45;
            long v47;
            long v51;
            long v55;
            long v59;
            long v61;
            long v65;
            long v69;
            long v73;
            long v76;
            long v78;
            long v83;
            long v87;
            long v97;
            long v99;
            long v100;
            long v105;
            long v107;
            long v109;
            long v115;
            long v119;
            long v129;
            long v131;
            long v132;
            long v135;
            long v137;
            long v139;
            long v145;
            long v149;
            long v159;
            long v161;
            long v162;
            long v165;
            long v167;
            long v169;
            long v176;
            long v180;
            long v190;
            long v192;
            long v193;
            long v196;
            long v204;
            long v205;
            long v207;
            long v208;
            long v210;
            long v212;
            long v213;

        v8 = ((long)arg1) << 48;
        v210 = 32;
        v15 = new String[4];
        if (v15 != 0) {
            *((v16) + 1) = arg0;
            v16 = v8;
            v17 = (arg2 | ((long)(v16 >> 32))) ^ at.a;
            v212 = 18976;
            v213 = v17 ^ 0x2428982A47D0CCE0;
            if (((int)(NativeSupport.raw(58592, v204))) == 0) {
                v76 = Object.lookup();
                return;
                v78 = new Class[3];
                v78[0] = MethodHandles.Lookup.class;
                v78[1] = String.class;
                v78[2] = MethodType.class;
                v83 = MethodType.methodType();
                return;
                v76.findStatic();
                v87 = new Class[2];
                v87[0] = Integer.TYPE;
                v87[1] = Long.TYPE;
                v97 = MethodType.methodType();
                v99 = new Object[3];
                v99[0] = v76;
                v100 = &aBxes[3];
                v99[1] = v100;
                v99[2] = v97;
                v204 = InternalUtil.invokeMethodHandle();
                v204 = InternalUtil.spreadOf();
                v105 = NewGlobalRef(v204);
                v204 = sub_46EF4360ED20(env, 58592, v105);
            }
            v19 = new Object[2];
            v23 = Integer.valueOf();
            v19[0] = v23;
            v27 = Long.valueOf();
            v19[1] = v27;
            v31 = InternalUtil.invokeSpread();
            v15[0] = v31;
            v212 = 25077;
            v213 = v17 ^ 0x75AD310267846732;
            if (((int)(NativeSupport.raw(58595, v204))) == 0) {
                v107 = Object.lookup();
                return;
                v109 = new Class[3];
                v109[0] = MethodHandles.Lookup.class;
                v109[1] = String.class;
                v109[2] = MethodType.class;
                v115 = MethodType.methodType();
                return;
                v207 = v107.findStatic();
                return;
                v119 = new Class[2];
                v119[0] = Integer.TYPE;
                v119[1] = Long.TYPE;
                v129 = MethodType.methodType();
                v131 = new Object[3];
                v131[0] = v107;
                v132 = &aBxes[3];
                v131[1] = v132;
                v131[2] = v129;
                v204 = InternalUtil.invokeMethodHandle();
                v204 = InternalUtil.spreadOf();
                v135 = NewGlobalRef(v204);
                v204 = sub_46EF4360ED20(env, 58595, v135);
            }
            v33 = new Object[2];
            v37 = Integer.valueOf();
            v33[0] = v37;
            v41 = Long.valueOf();
            v33[1] = v41;
            v45 = InternalUtil.invokeSpread();
            v15[1] = v45;
            v212 = 18691;
            v213 = v17 ^ 0x67AB4464A20CCFC1;
            if (((int)(NativeSupport.raw(58597, v204))) == 0) {
                v137 = Object.lookup();
                return;
                v139 = new Class[3];
                v139[0] = MethodHandles.Lookup.class;
                v139[1] = String.class;
                v139[2] = MethodType.class;
                v145 = MethodType.methodType();
                return;
                v207 = v137.findStatic();
                return;
                v149 = new Class[2];
                v149[0] = Integer.TYPE;
                v149[1] = Long.TYPE;
                v159 = MethodType.methodType();
                v161 = new Object[3];
                v161[0] = v137;
                v162 = &aBxes[3];
                v161[1] = v162;
                v161[2] = v159;
                v204 = InternalUtil.invokeMethodHandle();
                v204 = InternalUtil.spreadOf();
                v165 = NewGlobalRef(v204);
                v204 = sub_46EF4360ED20(env, 58597, v165);
            }
            v47 = new Object[2];
            v51 = Integer.valueOf();
            v47[0] = v51;
            v55 = Long.valueOf();
            v47[1] = v55;
            v59 = InternalUtil.invokeSpread();
            v15[2] = v59;
            v212 = 10173;
            v213 = v17 ^ 0x4655C0219B1CA17E;
            if (((int)(NativeSupport.raw(58599, v204))) == 0) {
                v167 = Object.lookup();
                return;
                v169 = new Class[3];
                v169[0] = MethodHandles.Lookup.class;
                v169[1] = String.class;
                v169[2] = MethodType.class;
                v176 = MethodType.methodType();
                return;
                v205 = v167.findStatic();
                return;
                v180 = new Class[2];
                v180[0] = Integer.TYPE;
                v180[1] = Long.TYPE;
                v190 = MethodType.methodType();
                v192 = new Object[3];
                v192[0] = v167;
                v193 = &aBxes[3];
                v192[1] = v193;
                v192[2] = v190;
                v204 = InternalUtil.invokeMethodHandle();
                v204 = InternalUtil.spreadOf();
                v196 = NewGlobalRef(v204);
                v204 = sub_46EF4360ED20(env, 58599, v196);
            }
            v61 = new Object[2];
            v65 = Integer.valueOf();
            v61[0] = v65;
            v69 = Long.valueOf();
            v61[1] = v69;
            v73 = InternalUtil.invokeSpread();
            v15[3] = v73;
            if (arg3 != 0) {
                v208 = arg3.G(v15);
        }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef360b2990  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef360b29a0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef360b3130  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x39E4;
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
        if (at.class == 0) {
            // goto LABEL_186;
        }
        if (at.c == 0) {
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
        if (at.c == 0) {
            // goto LABEL_183;
        }
        v129 = at.c.get(v9);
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
        if (at.class == 0) {
            // goto LABEL_23;
        }
        if (at.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (at.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, at.class, at.d);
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
        if (((int)(NativeSupport.raw(58614, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 58614, v84);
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
        if (((int)(NativeSupport.raw(58618, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 58618, v108);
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
                    v129 = NativeSupport.raw(a1, at.class, at.d);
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
                                    if (at.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= at.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(58626, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 58626, v112);
                                    }
                                    if (at.b[0] == 0) {
                                        break;
                                    }
                                    v129 = at.b[0].getBytes(v106);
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
                                    v129 = at.a(v129);
                                    if (at.c == 0) {
                                        break;
                                    }
                                    v129 = at.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(58622, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x740061002F0061);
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
                v30 = sub_46EF4360ED20(a1, 58622, v58);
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

    // native EA: 0x46ef360b4e60  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef360b4f60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = at.a(v67);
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

    // native EA: 0x46ef360b5aa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (at.class == 0) {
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
        if (at.class == 0) {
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
        if (((int)(NativeSupport.raw(58628, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 58628, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(58629, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 58629, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(58630, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 58630, v82);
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
            super.<init>(v89, at.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef360b6c50  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3F37;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (at.f == 0) {
            // goto LABEL_206;
        }
        v158 = at.f.get(v9);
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
        if (at.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= at.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(at.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(at.e, v40, 2);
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
        if (at.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = at.g.get(v158);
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
            if (((int)(NativeSupport.raw(58631, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 58631, v119);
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
            if (((int)(NativeSupport.raw(58632, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 58632, v125);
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
                        if (((int)(NativeSupport.raw(58634, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x740061002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 58634, v155);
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
            if (at.class == 0) {
                // goto LABEL_185;
            }
            if (at.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (at.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, at.class, at.g);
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
        if (at.f == 0) {
            // goto LABEL_206;
        }
        v158 = at.f.putIfAbsent(v9);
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

    // native EA: 0x46ef360b8f30  ((IJIIJ)I)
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

    // native EA: 0x46ef360b9000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = at.b(v73);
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

    // native EA: 0x46ef360b9c00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (at.class == 0) {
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
        if (((int)(NativeSupport.raw(58633, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 58633, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(58635, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 58635, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(58636, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 58636, v86);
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

    // native EA: 0x46ef360bae70  ((JJ)I)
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
        if (at.class == 0) {
            // goto LABEL_138;
        }
        if (at.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (at.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= at.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (at.i[0] != 0) {
            // goto LABEL_7;
        }
        if (at.class == 0) {
            // goto LABEL_138;
        }
        if (at.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (at.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= at.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((at.h[0] != 0) && ((at.h[0] instanceof String) != 0)) {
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
                    v62 = ((-2) + ((v5 >> 35) & 0x7F)) + ((((-2) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = at.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (at.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = at.h[0].toCharArray();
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
                        if (at.class == 0) {
                            break;
                        }
                        if (at.i == 0) {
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
                        if (at.i == 0) {
                            // goto LABEL_135;
                        }
                        at.i[(int)v6] = v50;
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

    // native EA: 0x46ef360bbd30  (()V)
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
            long v106;
            long v108;
            long v110;
            long v112;
            long v114;
            long v116;
            long v118;
            long v120;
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
            long v140;
            long v141;
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;
            long v148;
            Object[] v151 = new Object[28];
            Object[] v159 = new Object[4];
            Object[] v161 = new Object[5];
            Object[] v164 = new Object[5];
            Object[] v167 = new Object[5];
            Object[] v169 = new Object[8];
            Object[] v172 = new Object[8];
            Object[] v185 = new Object[8];
            Object[] v188 = new Object[8];
            Object[] v191 = new Object[8];
            Object[] v194 = new Object[4];
            Object[] v195 = new Object[4];
            Object[] v196 = new Object[8];
            Object[] v198 = new Object[6];
            Object[] v199 = new Object[6];
            Object[] v200 = new Object[9];
            Object[] v202 = new Object[13];

        if (((int)(NativeSupport.raw(58637, v148))) != 0) {
            if (at.h == 0) {
                // goto LABEL_72;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x78001E0016005E);
            v148 = v31.intern();
            v33 = NewGlobalRef(v148);
            v148 = sub_46EF4360ED20(env, 58637, v33);
            if (at.h == 0) {
                // goto LABEL_72;
            }
        }
        at.h[0] = v148;
        if (((int)(NativeSupport.raw(58638, v147))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(stack);
            v147 = v35.intern();
            v37 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(env, 58638, v37);
        }
        at.h[1] = v147;
        if (((int)(NativeSupport.raw(58639, v146))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(stack);
            v146 = v38.intern();
            v40 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(env, 58639, v40);
        }
        at.h[2] = v146;
        if (((int)(NativeSupport.raw(58640, v145))) != 0) {
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(&0x17001F0051005B);
            v145 = v41.intern();
            v43 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(env, 58640, v43);
        }
        at.h[3] = v145;
        if (((int)(NativeSupport.raw(58641, v144))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4653131);
            v144 = v44.intern();
            v46 = NewGlobalRef(v144);
            v144 = sub_46EF4360ED20(env, 58641, v46);
        }
        at.h[4] = v144;
        if (((int)(NativeSupport.raw(58642, v143))) != 0) {
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0x1D001C005B004E);
            v143 = v47.intern();
            v49 = NewGlobalRef(v143);
            v143 = sub_46EF4360ED20(env, 58642, v49);
        }
        at.h[5] = v143;
        at.h[6] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(58643, v142))) != 0) {
            if (at.i != 0) {
                // goto LABEL_32;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v50 = NativeSupport.newString(stack);
            v142 = v50.intern();
            v52 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(env, 58643, v52);
            if (at.i != 0) {
                // label LABEL_32:
                at.i[6] = v142;
                if (((int)(NativeSupport.raw(58644, v141))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&3080291);
                    v141 = v53.intern();
                    v55 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 58644, v55);
                }
                at.h[7] = v141;
                if (((int)(NativeSupport.raw(58645, v140))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x2F002300340078);
                    v140 = v56.intern();
                    v58 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 58645, v58);
                }
                at.h[8] = v140;
                if (((int)(NativeSupport.raw(58646, v139))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x170040005F0071);
                    v139 = v59.intern();
                    v61 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(env, 58646, v61);
                }
                at.h[9] = v139;
                if (((int)(NativeSupport.raw(58647, v138))) != 0) {
                } else {
                    __rdtsc();
                    v62 = NativeSupport.newString(&0x130061003F003E);
                    v138 = v62.intern();
                    v64 = NewGlobalRef(v138);
                    v138 = sub_46EF4360ED20(env, 58647, v64);
                }
                at.h[10] = v138;
                if (((int)(NativeSupport.raw(58648, v137))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(stack);
                    v137 = v65.intern();
                    v67 = NewGlobalRef(v137);
                    v137 = sub_46EF4360ED20(env, 58648, v67);
                }
                at.h[11] = v137;
                if (((int)(NativeSupport.raw(58649, v136))) != 0) {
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
                    v68 = NativeSupport.newString(stack);
                    v136 = v68.intern();
                    v70 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(env, 58649, v70);
                }
                at.h[12] = v136;
                if (((int)(NativeSupport.raw(58650, v135))) != 0) {
                } else {
                    __rdtsc();
                    v71 = NativeSupport.newString(&0x48002700550025);
                    v135 = v71.intern();
                    v73 = NewGlobalRef(v135);
                    v135 = sub_46EF4360ED20(env, 58650, v73);
                }
                at.h[13] = v135;
                if (((int)(NativeSupport.raw(58651, v134))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v74 = NativeSupport.newString(stack);
                    v134 = v74.intern();
                    v76 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(env, 58651, v76);
                }
                at.h[14] = v134;
                if (((int)(NativeSupport.raw(58652, v133))) != 0) {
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
                    v133 = v77.intern();
                    v79 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 58652, v79);
                }
                at.h[15] = v133;
                if (((int)(NativeSupport.raw(58653, v132))) != 0) {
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
                    v132 = v80.intern();
                    v82 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 58653, v82);
                }
                at.h[16] = v132;
                if (((int)(NativeSupport.raw(58654, v131))) != 0) {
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
                    v83 = NativeSupport.newString(stack);
                    v131 = v83.intern();
                    v85 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 58654, v85);
                }
                at.h[17] = v131;
                if (((int)(NativeSupport.raw(58655, v130))) != 0) {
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
                    v86 = NativeSupport.newString(stack);
                    v130 = v86.intern();
                    v88 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 58655, v88);
                }
                at.h[18] = v130;
                if (((int)(NativeSupport.raw(58656, v129))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v90 = NativeSupport.newString(stack);
                    v129 = v90.intern();
                    v92 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 58656, v92);
                }
                at.h[19] = v129;
                if (((int)(NativeSupport.raw(58658, v128))) != 0) {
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
                    v94 = NativeSupport.newString(&0x38003B00410034);
                    v128 = v94.intern();
                    v96 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 58658, v96);
                }
                at.h[20] = v128;
                if (((int)(NativeSupport.raw(58660, v127))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v98 = NativeSupport.newString(stack);
                    v127 = v98.intern();
                    v100 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 58660, v100);
                }
                at.h[21] = v127;
                if (((int)(NativeSupport.raw(58661, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v102 = NativeSupport.newString(stack);
                    v126 = v102.intern();
                    v104 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 58661, v104);
                }
                at.h[22] = v126;
                if (((int)(NativeSupport.raw(58662, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v106 = NativeSupport.newString(stack);
                    v125 = v106.intern();
                    v108 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 58662, v108);
                }
                at.h[23] = v125;
                if (((int)(NativeSupport.raw(58663, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v110 = NativeSupport.newString(stack);
                    v124 = v110.intern();
                    v112 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 58663, v112);
                }
                at.h[24] = v124;
                if (((int)(NativeSupport.raw(58664, v123))) != 0) {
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
                    v114 = NativeSupport.newString(stack);
                    v123 = v114.intern();
                    v116 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 58664, v116);
                }
                at.h[25] = v123;
                if (((int)(NativeSupport.raw(58665, v122))) != 0) {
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
                    v118 = NativeSupport.newString(stack);
                    v122 = v118.intern();
                    v120 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 58665, v120);
                }
                at.h[26] = v122;
                return;
            }
        }
        // label LABEL_72:
    }

    // native EA: 0x46ef360be950  ((JJ)Ljava/lang/Class;)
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

        v53 = at.a(arg0);
        v54 = v53;
        if (at.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= at.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((at.h[0] == 0) || (v15 = at.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((at.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (at.class == 0) {
            // goto LABEL_41;
        }
        if (at.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (at.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, at.class, at.i);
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
        if (at.class == 0) {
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
        if (at.class == 0) {
            // goto LABEL_41;
        }
        if (at.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, at.class, at.h);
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

    // native EA: 0x46ef360bf130  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef360bf5b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (at.class == 0) {
            // goto LABEL_4;
        }
        if (at.a == 0) {
            // goto LABEL_4;
        }
        v30 = at.a(arg0);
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
                if (at.class == 0) {
                    // goto LABEL_4;
                }
                if (at.b == 0) {
                    // goto LABEL_4;
                }
                v30 = at.b(v30);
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

    // native EA: 0x46ef360bf990  ((JJ)Ljava/lang/reflect/Field;)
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

        if (at.class == 0) {
            // goto LABEL_4;
        }
        if (at.a == 0) {
            // goto LABEL_4;
        }
        v150 = at.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (at.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (at.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= at.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (at.h[0] != 0) {
            v16 = at.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (at.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (at.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < at.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (at.i[0] != 0) {
                        v150 = at.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (at.i[0] != 0) {
                            v150 = at.i[0].substring(v151);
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
                            if (at.class == 0) {
                                // goto LABEL_4;
                            }
                            if (at.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = at.b(v150);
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
                            if (at.i[0] != 0) {
                                v150 = at.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (at.i[0] != 0) {
                                    v150 = at.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (at.i[0] != 0) {
                                        v150 = at.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = at.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (at.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = at.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (at.h == 0) {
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
                                                if (at.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                at.h[(int)v151] = v124;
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
                                                        if (at.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (at.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = at.b(v150);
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
                                            if (at.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = at.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(58657, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 58657, v94);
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
                                                if (((int)(NativeSupport.raw(58659, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 58659, v148);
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
                                            if (at.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = at.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = at.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (at.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (at.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = at.b(&0x3BF327649A301);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = at.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (at.class == 0) {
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
        v108 = at.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (at.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = at.h[0].getKey();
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

    // native EA: 0x46ef360c1970  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef360c20f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (at.class == 0) {
            // goto LABEL_4;
        }
        if (at.a == 0) {
            // goto LABEL_4;
        }
        v37 = at.a(arg0);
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
                if (at.class == 0) {
                    // goto LABEL_4;
                }
                if (at.b == 0) {
                    // goto LABEL_4;
                }
                v37 = at.b(v37);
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

    // native EA: 0x46ef360c2550  ((JJ)Ljava/lang/reflect/Method;)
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

        if (at.class == 0) {
            // goto LABEL_4;
        }
        if (at.a == 0) {
            // goto LABEL_4;
        }
        v315 = at.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (at.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (at.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= at.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((at.h[0] == 0) || (v16 = at.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = at.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (at.h[0] != 0) {
                v315 = at.h[0].getKey();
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
        if (at.class == 0) {
            // goto LABEL_4;
        }
        if (at.b == 0) {
            // goto LABEL_4;
        }
        v315 = at.b(v315);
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
                if (at.class == 0) {
                    // goto LABEL_4;
                }
                if (at.b == 0) {
                    // goto LABEL_4;
                }
                v315 = at.b(v315);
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
        if (at.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (at.a == 0) {
                // goto LABEL_4;
            }
            v315 = at.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(58666, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 58666, v105);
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
                v315 = at.b(&0x3BF327649A301);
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
                            if (at.class == 0) {
                                // goto LABEL_4;
                            }
                            if (at.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = at.b(v315);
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
                        if (at.h == 0) {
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
                        if (at.h == 0) {
                            // goto LABEL_289;
                        }
                        at.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(58667, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 58667, v172);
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
                        if (((int)(NativeSupport.raw(58668, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 58668, v197);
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
                        if (at.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = at.h[0].getName();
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
                        if (at.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = at.h[0].getName();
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
                                if (((int)(NativeSupport.raw(58669, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 58669, v223);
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
                        if (at.class == 0) {
                            // goto LABEL_4;
                        }
                        if (at.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = at.b(&0x3BF327649A301);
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
            if (at.class == 0) {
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

    // native EA: 0x46ef360c5a70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 196)) > 0x26) || (, !(_bittest64(&0x4000000005, (int)(v139 + 60))))) {
            if (((int)v139) != 65) {
                if (at.class == 0) {
                    // goto LABEL_19;
                }
                if (at.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (at.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, at.class, at.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (at.h == 0) {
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
                v139 = NativeSupport.raw(a1, at.class, at.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (at.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, at.class, at.a, arg4);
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
                                    if (v139 == 112) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 99) {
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
        if (at.class == 0) {
            // goto LABEL_19;
        }
        if (at.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, at.class, at.c, arg4);
        v20 = env;
        if (at.h == 0) {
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
        v139 = NativeSupport.raw(a1, at.class, at.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (at.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, at.class, at.a, arg4);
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
                            case 234:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 198:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 196:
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
        if (((int)(NativeSupport.raw(58670, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 58670, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(58671, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 58671, v111);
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
        if (((int)(NativeSupport.raw(58686, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 58686, v114);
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

    // native EA: 0x46ef360c7880  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = at.a(arg0);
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

    // native EA: 0x46ef360c7f00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (at.class == 0) {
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
        if (at.class == 0) {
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
        if (((int)(NativeSupport.raw(58672, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 58672, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(58673, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 58673, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(58674, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 58674, v79);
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
            super.<init>(v86, at.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef360c90b0  (()V)
    // lift confidence: low
    private static void _9ebb1b2fc3f54eb3a708ac698b99d109() {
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
            int v85;
            int v90;
            long v91;
            int v95;
            long v101;
            long v102;
            long v104;
            long v113;
            int v115;
            long v119;
            int v127;
            long v128;
            long v130;
            int v132;
            long v133;
            int v138;
            long v146;
            long v153;
            long v158;
            long v159;
            long v161;
            long v166;
            long v167;
            long v169;
            long v173;
            long v177;
            int v178;
            int v179;
            long v186;
            int v187;
            long v196;
            long v201;
            long v203;
            long v204;
            long v206;
            long v220;
            long v221;
            long v223;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            int v259;
            int v261;
            long v263;
            int v264;
            long v266;
            int v267;
            long v269;
            int v270;
            long v272;
            int v273;
            int v275;
            int v279;
            long v280;
            int v281;
            long v282;
            int v283;
            long v284;
            int v285;
            long v286;
            int v287;
            long v288;
            int v289;
            long v290;
            int v291;
            long v292;
            int v293;
            long v294;
            int v295;
            long v307;
            long v314;
            long v316;
            long v318;
            long v319;
            long v321;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            int v345;
            int v348;
            long v357;
            long v364;
            long v365;
            long v366;
            long v367;
            long v370;
            long v371;
            long v372;
            long v373;
            int v375;
            long v376;
            long v377;
            long v391;
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;
            long v401;
            long v402;
            int v468;
            int v471;
            Object[] v472 = new Object[2];
            Object[] v474 = new Object[2];
            Object[] v476 = new Object[2];
            Object[] v478 = new Object[4];
            Object[] v480 = new Object[4];
            Object[] v481 = new Object[8];
            Object[] v483 = new Object[6];
            Object[] v484 = new Object[22];
            Object[] v485 = new Object[111];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v364 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v364 == 0) {
            // goto LABEL_374;
        }
        v364 = v364.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.dx == 0) {
            // goto LABEL_4;
        }
        v364 = odd.dx(v364);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (at.class == 0) {
            // goto LABEL_4;
        }
        if (at.a == 0) {
            // goto LABEL_4;
        }
        at.a = v364;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v364 = 27;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v364 = new Object[(int)v364];
        if (v364 == 0) {
            // goto LABEL_4;
        }
        if (at.h == 0) {
            // goto LABEL_4;
        }
        at.h = v364;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v364 = 27;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v364 = new String[(int)v364];
        if (v364 == 0) {
            // goto LABEL_4;
        }
        if (at.i == 0) {
            // goto LABEL_4;
        }
        at.i = v364;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (at.a == 0) {
            // goto LABEL_4;
        }
        at.a();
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
        v366.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_374;
        }
        super.<init>(v366);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (at.class == 0) {
            // goto LABEL_4;
        }
        if (at.d == 0) {
            // goto LABEL_4;
        }
        at.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (at.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = at.a ^ 0x41F79B29B35D;
        if (((int)(NativeSupport.raw(58675, v402))) != 0) {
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
            v402 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v402);
            v31 = sub_46EF4360ED20(env, 58675, v51);
        }
        v364 = Cipher.getInstance(v31);
        v365 = (int)(((int)(v364 >>> 32)) >>> 32);
        v365 = 2;
        if (((int)(NativeSupport.raw(58676, v401))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v401 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v401);
            v36 = sub_46EF4360ED20(env, 58676, v54);
        }
        v366.m256i_i64[0] = v36;
        v366.m256i_i64[0] = SecretKeyFactory.getInstance(v366);
        v366.m256i_i32[2] = 8;
        v40 = new byte[8];
        v366.m256i_i64[1] = v40;
        if (v40 != 0) {
            v366.m256i_i64[2] = v40;
            v366.m256i_i32[6] = 0;
            v42 = HIBYTE(at.a);
            v367 = (int)(((int)(v42 >>> 32)) >>> 32);
            v376 = (byte)v42;
            v367 = (byte)v42;
            if ((v366.m256i_i32[6] >= v40.length) || (v366.m256i_i32[6] < 0)) {
                // goto LABEL_362;
            }
            NativeSupport.setByteArrayRegion(v40, v366.m256i_u32[6], 1, v367);
            do {
                v366.m256i_i64[2] = v366.m256i_i64[1];
                v366.m256i_i32[6] = 1;
                v367 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v366.m256i_i64[1] == 0) {
                    // goto LABEL_374;
                }
                v58 = v366.m256i_i64[1].length;
                if ((v366.m256i_i32[6] >= v58) || (v366.m256i_i32[6] < 0)) {
                    // goto LABEL_362;
                }
                NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v367);
                if (0 >= 0xFF) {
                    v471 = *v366.m256i_i8;
                    *v366.m256i_i8 = v471;
                } else {
                    v56 = 0 + 1;
                }
                v366.m256i_i32[4] = ++v46;
                v366.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v366.m256i_i64[2] = new DESKeySpec();
            if (v366.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v366.m256i_u64[2]) = *(v366.m256i_u64[1]);
            v366.m256i_i64[1] = v366.m256i_i64[3];
            v366.m256i_i64[2] = v366.m256i_i64[3];
            v366.m256i_i64[3] = v366.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v366.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v366.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v366.m256i_i64[0] == 0) {
                // goto LABEL_374;
            }
            v366.m256i_i64[0] = v366.m256i_i64[0].generateSecret(v366.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v366.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v366.m256i_i64[2] = v65;
            v366.m256i_i32[6] = 8;
            v366.m256i_i64[3] = new byte[8];
            if (v366.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v366.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v366.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v364 == 0) {
                // goto LABEL_374;
            }
            v364.init(v365);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v364 = 7;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v364];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v364 = 0;
            if (((int)(NativeSupport.raw(58677, v400))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v400 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v400);
                v74 = sub_46EF4360ED20(env, 58677, v77);
            }
            v364 = sub_46EF4360F510(env, v74);
            // label LABEL_95:
            v370 = v56;
            v90 = (-1) + 1;
            v365 = (-1) + 1;
            v91 = (int)(((int)(v365 >>> 32)) >>> 32);
            v366.m256i_i32[2] = 16;
            v91 = (16 + (-1)) + 1;
            v366.m256i_i64[0] = v91;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v74 == 0) {
                // goto LABEL_374;
            }
            v364 = v74.substring(v365);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v372 = v370;
                v373 = v364;
                v391 = 16;
                v365 = -1;
                if (((int)(NativeSupport.raw(58679, v398))) != 0) {
                } else {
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
                    v398 = v102.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v104 = NewGlobalRef(v398);
                    v101 = sub_46EF4360ED20(env, 58679, v104);
                }
                v366.m256i_i64[0] = v101;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v364 == 0) {
                    // goto LABEL_374;
                }
                v365 = v364.getBytes(v366);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v366.m256i_i64[0] = v365;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v364 == 0) {
                    // goto LABEL_374;
                }
                v365 = v364.doFinal(v366);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (at.class == 0) {
                    // goto LABEL_4;
                }
                if (at.a == 0) {
                    // goto LABEL_4;
                }
                v365 = at.a(v365);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v365 == 0) {
                    // goto LABEL_374;
                }
                v365 = v365.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v372) >= 0xFF) {
                    v113 = v365;
                } else {
                    v115 = v372 + 1;
                }
                v366.m256i_i32[0] = 0;
                v366.m256i_i64[0] = v365;
                if (((int)v113) == 0) {
                    break;
                }
                if (v72 == 0) {
                    // goto LABEL_374;
                }
                v72[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v364 = v90 + v391;
                v365 = __PAIR64__((int)(v364 >>> 32), v373);
                if ((v90 + ((int)v391)) < ((int)v373)) {
                    v365 = v90 + v391;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v74 == 0) {
                        // goto LABEL_374;
                    }
                    v364 = v74.charAt(v365);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v138 = 0 + 1;
                    v82 = v115 + 1;
                    v85 = 0 + 1;
                    if (v115 == 255) {
                    }
                    // goto LABEL_95;
                }
                if (((int)(NativeSupport.raw(58678, v399))) != 0) {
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
                    v128 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v399 = v128.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v130 = NewGlobalRef(v399);
                    v119 = sub_46EF4360ED20(env, 58678, v130);
                }
                v364 = sub_46EF4360F510(env, v119);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_146:
                v370 = v115;
                v132 = (-1) + 1;
                v365 = (-1) + 1;
                v133 = (int)(((int)(v365 >>> 32)) >>> 32);
                v366.m256i_i32[2] = 16;
                v133 = (16 + (-1)) + 1;
                v366.m256i_i64[0] = v133;
                if (v119 == 0) {
                    // goto LABEL_374;
                }
                v364 = v119.substring(v365);
                v95 = 0 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v370 == 0) {
                // goto LABEL_374;
            }
            v370[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v364 = v90 + v391;
            v365 = __PAIR64__((int)(v364 >>> 32), v373);
            if ((v90 + ((int)v391)) < ((int)v373)) {
                v365 = v90 + v391;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v364 == 0) {
                    // goto LABEL_374;
                }
                v364 = v364.charAt(v365);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v115 == 255) {
                } else {
                    v127 = v115 + 1;
                }
                // goto LABEL_146;
            }
            at.b = v370;
            v146 = new ConcurrentHashMap();
            if (v146 != 0) {
                if (v146 == 0) {
                    // goto LABEL_374;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (at.class == 0) {
                    // goto LABEL_4;
                }
                if (at.c == 0) {
                    // goto LABEL_4;
                }
                at.c = v146;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v153 = new HashMap();
                if (v153 == 0) {
                    // goto LABEL_4;
                }
                v366.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v153 == 0) {
                    // goto LABEL_374;
                }
                super.<init>(v366);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (at.class == 0) {
                    // goto LABEL_4;
                }
                if (at.g == 0) {
                    // goto LABEL_4;
                }
                at.g = v153;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(58680, v397))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v159 = NativeSupport.newString(stack);
                    v397 = v159.intern();
                    v161 = NewGlobalRef(v397);
                    v158 = sub_46EF4360ED20(env, 58680, v161);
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
                v364 = Cipher.getInstance(v158);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v365 = (int)(((int)(v364 >>> 32)) >>> 32);
                v365 = 2;
                if (((int)(NativeSupport.raw(58681, v396))) == 0) {
                    __rdtsc();
                    v167 = NativeSupport.newString(&4522052);
                    v396 = v167.intern();
                    v169 = NewGlobalRef(v396);
                    v166 = sub_46EF4360ED20(env, 58681, v169);
                    // goto LABEL_191;
                    // goto LABEL_4;
                }
                // label LABEL_191:
                v366.m256i_i64[0] = v166;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v366.m256i_i64[0] = SecretKeyFactory.getInstance(v366);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v366.m256i_i32[2] = 8;
                v173 = new byte[8];
                v366.m256i_i64[1] = v173;
                if (v173 == 0) {
                    // goto LABEL_4;
                }
                v366.m256i_i64[2] = v173;
                v366.m256i_i32[6] = 0;
                v367 = __PAIR64__((int)(v42 >>> 32), v376);
                if ((v366.m256i_i32[6] < v173.length) && (v366.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v173, v366.m256i_u32[6], 1, v367);
                    do {
                        v366.m256i_i64[2] = v366.m256i_i64[1];
                        v371 = 1;
                        v366.m256i_i32[6] = 1;
                        v186 = ((long)(v30 << 8)) >> 56;
                        v367 = (int)(((int)(v186 >>> 32)) >>> 32);
                        v367 = (byte)v186;
                        if (v366.m256i_i64[1] == 0) {
                            // goto LABEL_374;
                        }
                        v187 = v366.m256i_i64[1].length;
                        if ((v366.m256i_i32[6] >= v187) || (v366.m256i_i32[6] < 0)) {
                            // goto LABEL_362;
                        }
                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v367);
                        if (v115 >= 0xFF) {
                            v468 = *v366.m256i_i8;
                            *v366.m256i_i8 = v468;
                        } else {
                            ++v179;
                        }
                        v178 = v371 + 1;
                        v366.m256i_i32[4] = v371 + 1;
                        v366.m256i_i32[6] = 8;
                        v177 = 8 + 8;
                        v373 = 0;
                    } while (v177 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v366.m256i_i64[2] = new DESKeySpec();
                    if (v366.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v366.m256i_u64[2]) = *(v366.m256i_u64[1]);
                    v366.m256i_i64[1] = v366.m256i_i64[3];
                    v366.m256i_i64[2] = v366.m256i_i64[3];
                    v366.m256i_i64[3] = v366.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v366.m256i_i64[2] != 0) {
                        super.<init>(v366.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v366.m256i_i64[0] != 0) {
                            v366.m256i_i64[0] = v366.m256i_i64[0].generateSecret(v366.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v196 = new IvParameterSpec();
                            v366.m256i_i64[1] = v196;
                            if (v196 == 0) {
                                // goto LABEL_4;
                            }
                            v366.m256i_i64[2] = v196;
                            v366.m256i_i32[6] = 8;
                            v366.m256i_i64[3] = new byte[8];
                            if (v366.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v366.m256i_i64[2] != 0) {
                                super.<init>(v366.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v364 != 0) {
                                    v364.init(v365);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v364 = 53;
                                    v201 = new long[53];
                                    if (v201 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v364 = 0;
                                    if (((int)(NativeSupport.raw(58682, v395))) != 0) {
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
                                    v204 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v395 = v204.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v206 = NewGlobalRef(v395);
                                    v203 = sub_46EF4360ED20(env, 58682, v206);
                                    // label LABEL_232:
                                    v364 = sub_46EF4360F510(env, v203);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v365 = 0;
                                    v366.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_235:
                                    v377 = v364;
                                    v371 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v203 != 0) {
                                        v364 = v203.substring(v365);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(58683, v394))) != 0) {
                                            // goto LABEL_243;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v221 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v394 = v221.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v223 = NewGlobalRef(v394);
                                        v220 = sub_46EF4360ED20(env, 58683, v223);
                                        // label LABEL_243:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v364 != 0) {
                                            v364 = v364.getBytes(v220);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v365 = 0;
                                            v366.m256i_i64[0] = v364;
                                            v366.m256i_i32[2] = 0;
                                            if (v364 != 0) {
                                                if ((v366.m256i_i32[2] < v364.length) && (v366.m256i_i32[2] >= 0)) {
                                                    v227 = GetPrimitiveArrayCritical(v364, 0);
                                                    v366.m256i_i32[0] = *(v227 + v366.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v364, v227, 2);
                                                    v366.m256i_i64[0] = ((long)v366.m256i_u32[0]) << 56;
                                                    v366.m256i_i64[1] = v364;
                                                    v366.m256i_i32[4] = 1;
                                                    if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                        v229 = GetPrimitiveArrayCritical(v364, 0);
                                                        v366.m256i_i32[2] = *(v229 + v366.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v364, v229, 2);
                                                        v366.m256i_i64[2] = 2;
                                                        v366.m256i_i64[0] = ((long)v366.m256i_u8[8]) << 48;
                                                        v366.m256i_i64[1] = v364;
                                                        if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                            v231 = GetPrimitiveArrayCritical(v364, 0);
                                                            v366.m256i_i32[2] = *(v231 + v366.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v364, v231, 2);
                                                            v366.m256i_i64[2] = 3;
                                                            v366.m256i_i64[0] = ((long)v366.m256i_u8[8]) << 40;
                                                            v366.m256i_i64[1] = v364;
                                                            if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                                v233 = GetPrimitiveArrayCritical(v364, 0);
                                                                v366.m256i_i32[2] = *(v233 + v366.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v364, v233, 2);
                                                                v366.m256i_i64[2] = 4;
                                                                v366.m256i_i64[0] = ((long)v366.m256i_u8[8]) << 32;
                                                                v366.m256i_i64[1] = v364;
                                                                if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                                    v235 = GetPrimitiveArrayCritical(v364, 0);
                                                                    v366.m256i_i32[2] = *(v235 + v366.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v364, v235, 2);
                                                                    v366.m256i_i64[2] = 5;
                                                                    v366.m256i_i64[0] = (int)(v366.m256i_i32[2] << 24);
                                                                    v366.m256i_i64[1] = v364;
                                                                    if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                                        v237 = GetPrimitiveArrayCritical(v364, 0);
                                                                        v366.m256i_i32[2] = *(v237 + v366.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v364, v237, 2);
                                                                        v366.m256i_i64[2] = 6;
                                                                        v366.m256i_i64[0] = v366.m256i_u8[8] << 16;
                                                                        v366.m256i_i64[1] = v364;
                                                                        if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                                            v239 = GetPrimitiveArrayCritical(v364, 0);
                                                                            v366.m256i_i32[2] = *(v239 + v366.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v364, v239, 2);
                                                                            v366.m256i_i64[2] = 7;
                                                                            v366.m256i_i64[0] = (int)(v366.m256i_i16[4] << 8);
                                                                            v366.m256i_i64[1] = v364;
                                                                            if ((v366.m256i_i32[4] < v364.length) && (v366.m256i_i32[4] >= 0)) {
                                                                                v241 = GetPrimitiveArrayCritical(v364, 0);
                                                                                v366.m256i_i32[2] = *(v241 + v366.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v364, v241, 2);
                                                                                v366.m256i_i64[0] = v366.m256i_u8[8];
                                                                                v366.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v366.m256i_u64[1]) = *v366.m256i_i8;
                                                                                v366.m256i_i64[0] = v366.m256i_i64[2];
                                                                                v366.m256i_i32[2] = 8;
                                                                                v243 = new byte[8];
                                                                                v366.m256i_i64[1] = v243;
                                                                                if (v243 != 0) {
                                                                                    v375 = 0 + 1;
                                                                                    while (1) {
                                                                                        v376 = v371;
                                                                                        v377 = v377;
                                                                                        v366.m256i_i64[2] = v243;
                                                                                        v366.m256i_i32[6] = 0;
                                                                                        v367 = (int)(SHIBYTE(v366.m256i_i64[1]));
                                                                                        if (v366.m256i_i32[6] >= v243.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v243, v366.m256i_u32[6], 1, v367, String.class);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 1;
                                                                                        v367 = (int)(SBYTE6(v366.m256i_i64[1]));
                                                                                        v259 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v259) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v367);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 2;
                                                                                        v367 = (int)(SBYTE5(v366.m256i_i64[1]));
                                                                                        v261 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v261) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v367);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 3;
                                                                                        v263 = (int)(v366.m256i_i64[1] >>> 32);
                                                                                        v263 = SBYTE4(v366.m256i_i64[1]);
                                                                                        v264 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v264) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v263);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 4;
                                                                                        v266 = v366.m256i_i64[1] >> 24;
                                                                                        v266 = SBYTE3(v366.m256i_i64[1]);
                                                                                        v267 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v267) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v266);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 5;
                                                                                        v269 = v366.m256i_i64[1] >> 16;
                                                                                        v269 = SBYTE2(v366.m256i_i64[1]);
                                                                                        v270 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v270) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v269);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 6;
                                                                                        v272 = v366.m256i_i64[1] >> 8;
                                                                                        v272 = SBYTE1(v366.m256i_i64[1]);
                                                                                        v273 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v273) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v272);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 7;
                                                                                        v367 = (int)(((int)(v366.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v367 = (byte)v366.m256i_i64[1];
                                                                                        v275 = v366.m256i_i64[1].length;
                                                                                        if ((v366.m256i_i32[6] >= v275) || (v366.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v366.m256i_i64[1], v366.m256i_u32[6], 1, v367);
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v366.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v366.m256i_i64[1] = v366.m256i_i64[1].doFinal(v366.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v366.m256i_i32[4] = 0;
                                                                                        if (v366.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v279 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[4] >= v279) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v280 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[2] = *(v280 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v280, 2);
                                                                                        v366.m256i_i64[1] = ((long)v366.m256i_u32[2]) << 56;
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v366.m256i_i32[6] = 1;
                                                                                        v281 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v281) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v282 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v282 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v282, 2);
                                                                                        v366.m256i_i64[3] = 2;
                                                                                        v366.m256i_i64[1] = ((long)v366.m256i_u8[16]) << 48;
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v283 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v283) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v284 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v284 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v284, 2);
                                                                                        v366.m256i_i64[3] = 3;
                                                                                        v366.m256i_i64[1] = ((long)v366.m256i_u8[16]) << 40;
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v285 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v285) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v286 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v286 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v286, 2);
                                                                                        v366.m256i_i64[3] = 4;
                                                                                        v366.m256i_i64[1] = ((long)v366.m256i_u8[16]) << 32;
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v287 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v287) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v288 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v288 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v288, 2);
                                                                                        v366.m256i_i64[3] = 5;
                                                                                        v366.m256i_i64[1] = (int)(v366.m256i_i32[4] << 24);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v289 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v289) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v290 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v290 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v290, 2);
                                                                                        v366.m256i_i64[3] = 6;
                                                                                        v366.m256i_i64[1] = v366.m256i_u8[16] << 16;
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v291 = v366.m256i_i64[1].length;
                                                                                        if (v366.m256i_i32[6] >= v291) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v292 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v292 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v292, 2);
                                                                                        v366.m256i_i64[3] = 7;
                                                                                        v366.m256i_i64[1] = (int)(v366.m256i_i16[8] << 8);
                                                                                        v366.m256i_i64[2] = v366.m256i_i64[1];
                                                                                        v293 = v366.m256i_i64[1].length;
                                                                                        if ((v366.m256i_i32[6] >= v293) || (v366.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v294 = GetPrimitiveArrayCritical(v366.m256i_i64[1], 0);
                                                                                        v366.m256i_i32[4] = *(v294 + v366.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v366.m256i_i64[1], v294, 2);
                                                                                        v366.m256i_i64[3] = 255;
                                                                                        v366.m256i_i64[1] = v366.m256i_u8[16];
                                                                                        *(v366.m256i_u64[1]) = *v366.m256i_i8;
                                                                                        v366.m256i_i64[0] = v366.m256i_i64[2];
                                                                                        if (v373 >= 0xFF) {
                                                                                        } else {
                                                                                            v295 = v373 + 1;
                                                                                        }
                                                                                        if (v366.m256i_i32[2] != 0) {
                                                                                            if (v201 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v365) >= v201.length) || (((int)v365) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v201, (int)v365, 1, v366.m256i_i64[0], Cipher.class);
                                                                                            v364 = v376;
                                                                                            v365 = v377;
                                                                                            if (((int)v376) < ((int)v377)) {
                                                                                                if (v295 == 255) {
                                                                                                } else {
                                                                                                    v345 = v295 + 1;
                                                                                                }
                                                                                                v365 = v376;
                                                                                                v348 = v376 + 8;
                                                                                                v366.m256i_i32[0] = v376 + 8;
                                                                                                // goto LABEL_235;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(58684, v393))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v314 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v393 = v314.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v316 = NewGlobalRef(v393);
                                                                                                v307 = sub_46EF4360ED20(env, 58684, v316);
                                                                                            }
                                                                                            v364 = sub_46EF4360F510(env, v307);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v364 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v307) >= v364.length) || (((int)v307) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v201, (int)v307, 1, v366.m256i_i64[0], String.class);
                                                                                            v364 = v376;
                                                                                            v365 = v377;
                                                                                            if (((int)v376) >= ((int)v377)) {
                                                                                                at.e = v201;
                                                                                                v357 = new ConcurrentHashMap();
                                                                                                if (v357 != 0) {
                                                                                                    if (v357 == 0) {
                                                                                                        // goto LABEL_374;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    at.f = v357;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v295 == 255) {
                                                                                                // goto LABEL_326;
                                                                                            }
                                                                                            ++v295;
                                                                                        }
                                                                                        // label LABEL_326:
                                                                                        v372 = 0;
                                                                                        v377 = v377;
                                                                                        v365 = v376;
                                                                                        v373 = v376 + 8;
                                                                                        v366.m256i_i32[0] = v376 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v203 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v364 = v203.substring(v365);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(58685, v392))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v319 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v392 = v319.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v321 = NewGlobalRef(v392);
                                                                                            v318 = sub_46EF4360ED20(env, 58685, v321);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v364 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v364 = v364.getBytes(v318);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v365 = v375;
                                                                                        v366.m256i_i64[0] = v364;
                                                                                        v366.m256i_i32[2] = 0;
                                                                                        if (v364 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        if (v366.m256i_i32[2] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v324 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[0] = *(v324 + v366.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v324, 2);
                                                                                        v366.m256i_i64[0] = ((long)v366.m256i_u32[0]) << 56;
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        v366.m256i_i32[4] = 1;
                                                                                        if (v366.m256i_i32[4] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v326 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v326 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v326, 2);
                                                                                        v366.m256i_i64[2] = 2;
                                                                                        v366.m256i_i64[0] = ((long)v366.m256i_u8[8]) << 48;
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        if (v366.m256i_i32[4] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v328 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v328 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v328, 2);
                                                                                        v366.m256i_i64[2] = 3;
                                                                                        v366.m256i_i64[0] = ((long)v366.m256i_u8[8]) << 40;
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        if (v366.m256i_i32[4] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v330 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v330 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v330, 2);
                                                                                        v366.m256i_i64[2] = 4;
                                                                                        v366.m256i_i64[0] = ((long)v366.m256i_u8[8]) << 32;
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        if (v366.m256i_i32[4] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v332 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v332 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v332, 2);
                                                                                        v366.m256i_i64[2] = 5;
                                                                                        v366.m256i_i64[0] = (int)(v366.m256i_i32[2] << 24);
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        if (v366.m256i_i32[4] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v334 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v334 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v334, 2);
                                                                                        v366.m256i_i64[2] = 6;
                                                                                        v366.m256i_i64[0] = v366.m256i_u8[8] << 16;
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        if (v366.m256i_i32[4] >= v364.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v366.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v336 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v336 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v336, 2);
                                                                                        v366.m256i_i64[2] = 7;
                                                                                        v366.m256i_i64[0] = (int)(v366.m256i_i16[4] << 8);
                                                                                        v366.m256i_i64[1] = v364;
                                                                                        if ((v366.m256i_i32[4] >= v364.length) || (v366.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v338 = GetPrimitiveArrayCritical(v364, 0);
                                                                                        v366.m256i_i32[2] = *(v338 + v366.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v364, v338, 2);
                                                                                        *v366.m256i_i8 = v366.m256i_u8[8] | ((int)v366.m256i_u64[0]);
                                                                                        *(v366.m256i_u64[1]) = *v366.m256i_i8;
                                                                                        v366.m256i_i64[0] = v366.m256i_i64[2];
                                                                                        v366.m256i_i32[2] = 8;
                                                                                        v366.m256i_i64[1] = new byte[8];
                                                                                        ++v375;
                                                                                        if (v366.m256i_i64[1] == 0) {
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
