package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C0h
public class C0h implements ST {

    private t4 u; // La/t4;
    private wH d; // La/wH;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public C0h(t4 arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36b22a70  (()La/mz;)
    // lift confidence: medium
    public mz A() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v43;
            long v45;
            long v52;
            long v57;
            long v65;
            long v67;
            long v73;
            long v75;
            long v77;
            long v83;
            long v88;
            long v91;
            long v99;
            long v101;
            long v105;
            long v107;
            long v109;
            long v115;
            long v120;
            long v123;
            long v131;
            long v133;
            long v137;
            long v146;
            long v148;

        if (((int)(NativeSupport.raw(93591, v146))) == 0) {
            v43 = Object.lookup();
            return null;
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v52 = MethodType.methodType();
            v148 = v43.findStatic();
            return null;
            v57 = new Class[2];
            v57[0] = Long.TYPE;
            v57[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v43;
            v67[1] = "X";
            v67[2] = v65;
            v146 = InternalUtil.invokeMethodHandle();
            v146 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(a1, 93591, v73);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93592, v146))) == 0) {
            v75 = Object.lookup();
            return null;
            v77 = new Class[3];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v83 = MethodType.methodType();
            return null;
            v75.findStatic();
            return null;
            v88 = new Class[3];
            v91 = env;
            NativeSupport.raw(a1, v88, 0, Object.class);
            v88[1] = Long.TYPE;
            v88[2] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v75;
            v101[1] = "\u00db";
            v101[2] = v99;
            v146 = InternalUtil.invokeMethodHandle();
            v146 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(a1, 93592, v105);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93593, v146))) == 0) {
            v107 = Object.lookup();
            return null;
            v109 = new Class[3];
            v109[0] = MethodHandles.Lookup.class;
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v115 = MethodType.methodType();
            return null;
            v107.findStatic();
            return null;
            v120 = new Class[3];
            v123 = env;
            NativeSupport.raw(a1, v120, 0, Object.class);
            v120[1] = Long.TYPE;
            v120[2] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v107;
            v133[1] = "\u00db";
            v133[2] = v131;
            v146 = InternalUtil.invokeMethodHandle();
            v146 = InternalUtil.spreadOf();
            v137 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(a1, 93593, v137);
        }
        v32 = new Object[3];
        v32[0] = v29;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36b24410  (()La/wX;)
    // lift confidence: low
    public wX j() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v45;
            long v50;
            long v51;
            long v53;
            long v55;
            long v62;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v88;
            long v95;
            long v100;
            long v103;
            long v111;
            long v113;
            long v117;
            long v119;
            long v121;
            long v128;
            long v133;
            long v136;
            long v144;
            long v146;
            long v150;
            long v152;
            long v154;
            long v161;
            long v166;
            long v172;
            long v175;
            long v177;
            long v181;
            long v185;
            long v187;
            long v192;
            long v193;
            long v197;
            long v199;
            long v201;
            long v207;
            long v215;
            long v224;
            long v226;
            long v230;
            long v232;
            long v237;
            long v238;
            long v242;
            long v245;
            long v247;
            long v249;
            long v256;
            long v261;
            long v269;
            long v271;
            long v277;
            long v279;
            long v284;
            long v285;
            long v288;
            long v290;
            long v292;
            long v299;
            long v304;
            long v313;
            long v315;
            long v319;
            long v321;
            long v326;
            long v327;
            long v331;
            long v338;
            long v340;
            long v347;
            long v352;
            long v367;
            long v369;
            long v375;
            long v377;
            long v381;
            long v386;
            long v387;
            long v391;
            long v393;
            long v395;
            long v402;
            long v408;
            long v417;
            long v419;
            long v423;
            long v443;
            long v444;
            long v445;
            long v446;
            long v448;

        v7 = C0h.a ^ 0x7F08EF8FEC03;
        if (((int)(NativeSupport.raw(93596, v443))) == 0) {
            v53 = Object.lookup();
            return null;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v445 = v53.findStatic();
            return null;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "X";
            v78[2] = v76;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 93596, v84);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93599, v443))) == 0) {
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
            v100 = new Class[3];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, Object.class);
            v100[1] = Long.TYPE;
            v100[2] = Long.TYPE;
            v111 = MethodType.methodType();
            v113 = new Object[3];
            v113[0] = v86;
            v113[1] = "\u00db";
            v113[2] = v111;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 93599, v117);
        }
        v21 = new Object[3];
        v21[0] = v19;
        v26 = Long.valueOf();
        v21[1] = v26;
        v27 = Long.valueOf();
        v21[2] = v27;
        v31 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93601, v443))) == 0) {
            v119 = Object.lookup();
            return null;
            v121 = new Class[3];
            v121[0] = MethodHandles.Lookup.class;
            v121[1] = String.class;
            v121[2] = MethodType.class;
            v128 = MethodType.methodType();
            return null;
            v119.findStatic();
            return null;
            v133 = new Class[3];
            v136 = env;
            NativeSupport.raw(a1, v133, 0, Object.class);
            v133[1] = Long.TYPE;
            v133[2] = Long.TYPE;
            v144 = MethodType.methodType();
            v146 = new Object[3];
            v146[0] = v119;
            v146[1] = "\u00db";
            v146[2] = v144;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v150 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 93601, v150);
        }
        v33 = new Object[3];
        v33[0] = v31;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93603, v443))) == 0) {
            v152 = Object.lookup();
            return null;
            v154 = new Class[3];
            v154[0] = MethodHandles.Lookup.class;
            v154[1] = String.class;
            v154[2] = MethodType.class;
            v161 = MethodType.methodType();
            return null;
            v444 = v152.findStatic();
            return null;
            v166 = new Class[2];
            v172 = GetStaticObjectField(Long.class);
            v166[0] = v172;
            v166[1] = Long.TYPE;
            v175 = MethodType.methodType();
            v177 = new Object[3];
            v177[0] = v152;
            v177[1] = "X";
            v177[2] = v175;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v181 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 93603, v181);
        }
        v45 = new Object[2];
        v50 = Long.valueOf();
        v45[0] = v50;
        v51 = Long.valueOf();
        v45[1] = v51;
        v185 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93604, v443))) == 0) {
            v393 = Object.lookup();
            return null;
            v395 = new Class[3];
            v395[0] = MethodHandles.Lookup.class;
            v395[1] = String.class;
            v395[2] = MethodType.class;
            v402 = MethodType.methodType();
            return null;
            v444 = v393.findStatic();
            return null;
            v408 = new Class[3];
            v408[0] = Object.class;
            v408[1] = Long.TYPE;
            v408[2] = Long.TYPE;
            v417 = MethodType.methodType();
            v419 = new Object[3];
            v419[0] = v393;
            v419[1] = "\u00db";
            v419[2] = v417;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v423 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 93604, v423);
        }
        v187 = new Object[3];
        v187[0] = v185;
        v192 = Long.valueOf();
        v187[1] = v192;
        v193 = Long.valueOf();
        v187[2] = v193;
        v197 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93606, v443))) == 0) {
            v199 = Object.lookup();
            return null;
            v201 = new Class[3];
            v201[0] = MethodHandles.Lookup.class;
            v201[1] = String.class;
            v201[2] = MethodType.class;
            v207 = MethodType.methodType();
            return null;
            v444 = v199.findStatic();
            v215 = new Class[3];
            v215[0] = Object.class;
            v215[1] = Long.TYPE;
            v215[2] = Long.TYPE;
            v224 = MethodType.methodType();
            v226 = new Object[3];
            v226[0] = v199;
            v226[1] = "\u00db";
            v226[2] = v224;
            v443 = InternalUtil.invokeMethodHandle();
            v443 = InternalUtil.spreadOf();
            v230 = NewGlobalRef(v443);
            v443 = sub_46EF4360ED20(a1, 93606, v230);
        }
        v232 = new Object[3];
        v232[0] = v197;
        v237 = Long.valueOf();
        v232[1] = v237;
        v238 = Long.valueOf();
        v232[2] = v238;
        v242 = InternalUtil.invokeSpread();
        v448 = (int)(v242.booleanValue());
        v245 = new KQ();
        if (v245 != 0) {
            if (((int)(NativeSupport.raw(93608, v443))) == 0) {
                v247 = Object.lookup();
                return null;
                v249 = new Class[3];
                v249[0] = MethodHandles.Lookup.class;
                v249[1] = String.class;
                v249[2] = MethodType.class;
                v256 = MethodType.methodType();
                return null;
                v444 = v247.findStatic();
                return null;
                v261 = new Class[2];
                v261[0] = Long.TYPE;
                v261[1] = Long.TYPE;
                v269 = MethodType.methodType();
                v271 = new Object[3];
                v271[0] = v247;
                v271[1] = "X";
                v271[2] = v269;
                v443 = InternalUtil.invokeMethodHandle();
                v443 = InternalUtil.spreadOf();
                v277 = NewGlobalRef(v443);
                v443 = sub_46EF4360ED20(a1, 93608, v277);
            }
            v279 = new Object[2];
            v284 = Long.valueOf();
            v279[0] = v284;
            v285 = Long.valueOf();
            v279[1] = v285;
            v288 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(93610, v443))) == 0) {
                v290 = Object.lookup();
                return null;
                v292 = new Class[3];
                v292[0] = MethodHandles.Lookup.class;
                v292[1] = String.class;
                v292[2] = MethodType.class;
                v299 = MethodType.methodType();
                return null;
                v446 = v290.findStatic();
                return null;
                v304 = new Class[3];
                v304[0] = Object.class;
                v304[1] = Long.TYPE;
                v304[2] = Long.TYPE;
                v313 = MethodType.methodType();
                v315 = new Object[3];
                v315[0] = v290;
                v315[1] = "\u00db";
                v315[2] = v313;
                v443 = InternalUtil.invokeMethodHandle();
                v443 = InternalUtil.spreadOf();
                v319 = NewGlobalRef(v443);
                v443 = sub_46EF4360ED20(a1, 93610, v319);
            }
            v321 = new Object[3];
            v321[0] = v288;
            v326 = Long.valueOf();
            v321[1] = v326;
            v327 = Long.valueOf();
            v321[2] = v327;
            v331 = InternalUtil.invokeSpread();
            if (v245 != 0) {
                super.<init>(v331);
                if (((int)(NativeSupport.raw(93619, v443))) == 0) {
                    v338 = Object.lookup();
                    return null;
                    v340 = new Class[3];
                    v340[0] = MethodHandles.Lookup.class;
                    v340[1] = String.class;
                    v340[2] = MethodType.class;
                    v347 = MethodType.methodType();
                    return null;
                    v338.findStatic();
                    return null;
                    v352 = new Class[6];
                    v352[0] = Object.class;
                    v352[1] = Boolean.TYPE;
                    v352[2] = Object.class;
                    v352[3] = Object.class;
                    v352[4] = Long.TYPE;
                    v352[5] = Long.TYPE;
                    v367 = MethodType.methodType();
                    v369 = new Object[3];
                    v369[0] = v338;
                    v369[1] = "S";
                    v369[2] = v367;
                    v443 = InternalUtil.invokeMethodHandle();
                    v443 = InternalUtil.spreadOf();
                    v375 = NewGlobalRef(v443);
                    v443 = sub_46EF4360ED20(a1, 93619, v375);
                }
                v377 = new Object[6];
                v377[0] = v43;
                v381 = Boolean.valueOf();
                v377[1] = v381;
                v377[2] = v245;
                v377[3] = self.d;
                v386 = Long.valueOf();
                v377[4] = v386;
                v387 = Long.valueOf();
                v377[5] = v387;
                v391 = InternalUtil.invokeSpread();
        }
        }
    }

    // native EA: 0x46ef36b29450  (()Z)
    // lift confidence: low
    public boolean B() {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, ExceptionCheck x279, ExceptionClear x759, ExceptionOccurred x756, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x65, IsInstanceOf x747, NewGlobalRef x27, NewObjectArray x108, NewStringUTF x54, SetObjectArrayElement x322, Throw x2, ThrowNew x3
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef36b49ea0  (()I)
    // lift confidence: medium
    public int t() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v42;
            long v45;
            long v47;
            long v54;
            long v59;
            long v67;
            long v69;
            long v75;
            long v77;
            long v79;
            long v85;
            long v90;
            long v93;
            long v101;
            long v103;
            long v107;
            long v109;
            long v111;
            long v117;
            long v125;
            long v128;
            long v137;
            long v139;
            long v143;
            long v152;
            long v153;

        if (((int)(NativeSupport.raw(93621, v152))) == 0) {
            v45 = Object.lookup();
            return 0;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v153 = v45.findStatic();
            return 0;
            v59 = new Class[2];
            v59[0] = Long.TYPE;
            v59[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v45;
            v69[1] = "X";
            v69[2] = v67;
            v152 = InternalUtil.invokeMethodHandle();
            v152 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(a1, 93621, v75);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93623, v152))) == 0) {
            v77 = Object.lookup();
            return 0;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v85 = MethodType.methodType();
            return 0;
            v77.findStatic();
            return 0;
            v90 = new Class[3];
            v93 = env;
            NativeSupport.raw(a1, v90, 0, Object.class);
            v90[1] = Long.TYPE;
            v90[2] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v77;
            v103[1] = "\u00db";
            v103[2] = v101;
            v152 = InternalUtil.invokeMethodHandle();
            v152 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(a1, 93623, v107);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93624, v152))) == 0) {
            v109 = Object.lookup();
            return 0;
            v111 = new Class[3];
            v111[0] = MethodHandles.Lookup.class;
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v117 = MethodType.methodType();
            return 0;
            v109.findStatic();
            v125 = new Class[3];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, Object.class);
            v125[1] = Long.TYPE;
            v125[2] = Long.TYPE;
            v137 = MethodType.methodType();
            v139 = new Object[3];
            v139[0] = v109;
            v139[1] = "\u00db";
            v139[2] = v137;
            v152 = InternalUtil.invokeMethodHandle();
            v152 = InternalUtil.spreadOf();
            v143 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(a1, 93624, v143);
        }
        v32 = new Object[3];
        v32[0] = v29;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        v42.intValue();
    }

    // native EA: 0x46ef36b4b8e0  (()Z)
    // lift confidence: medium
    public boolean L() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v42;
            long v45;
            long v47;
            long v54;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v86;
            long v91;
            long v94;
            long v102;
            long v104;
            long v108;
            long v110;
            long v112;
            long v118;
            long v126;
            long v129;
            long v138;
            long v140;
            long v144;
            long v153;

        if (((int)(NativeSupport.raw(93625, v153))) == 0) {
            v45 = Object.lookup();
            return false;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v45.findStatic();
            return false;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "X";
            v70[2] = v68;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 93625, v76);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93626, v153))) == 0) {
            v78 = Object.lookup();
            return false;
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v86 = MethodType.methodType();
            return false;
            v78.findStatic();
            return false;
            v91 = new Class[3];
            v94 = env;
            NativeSupport.raw(a1, v91, 0, Object.class);
            v91[1] = Long.TYPE;
            v91[2] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v78;
            v104[1] = "\u00db";
            v104[2] = v102;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 93626, v108);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93627, v153))) == 0) {
            v110 = Object.lookup();
            return false;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v118 = MethodType.methodType();
            return false;
            v110.findStatic();
            v126 = new Class[3];
            v129 = env;
            NativeSupport.raw(a1, v126, 0, Object.class);
            v126[1] = Long.TYPE;
            v126[2] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v110;
            v140[1] = "\u00db";
            v140[2] = v138;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 93627, v144);
        }
        v32 = new Object[3];
        v32[0] = v29;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        v42.booleanValue();
    }

    // native EA: 0x46ef36b4d2b0  (()D)
    // lift confidence: medium
    public double a() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v42;
            long v45;
            long v47;
            long v54;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v86;
            long v91;
            long v94;
            long v102;
            long v104;
            long v108;
            long v110;
            long v112;
            long v118;
            long v126;
            long v129;
            long v138;
            long v140;
            long v144;
            long v153;

        if (((int)(NativeSupport.raw(93629, v153))) == 0) {
            v45 = Object.lookup();
            return 0.0;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v45.findStatic();
            return 0.0;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "X";
            v70[2] = v68;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 93629, v76);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93630, v153))) == 0) {
            v78 = Object.lookup();
            return 0.0;
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v86 = MethodType.methodType();
            return 0.0;
            v78.findStatic();
            return 0.0;
            v91 = new Class[3];
            v94 = env;
            NativeSupport.raw(a1, v91, 0, Object.class);
            v91[1] = Long.TYPE;
            v91[2] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v78;
            v104[1] = "\u00db";
            v104[2] = v102;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 93630, v108);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93631, v153))) == 0) {
            v110 = Object.lookup();
            return 0.0;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v118 = MethodType.methodType();
            return 0.0;
            v110.findStatic();
            v126 = new Class[3];
            v129 = env;
            NativeSupport.raw(a1, v126, 0, Object.class);
            v126[1] = Long.TYPE;
            v126[2] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v110;
            v140[1] = "\u00db";
            v140[2] = v138;
            v153 = InternalUtil.invokeMethodHandle();
            v153 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v153);
            v153 = sub_46EF4360ED20(a1, 93631, v144);
        }
        v32 = new Object[3];
        v32[0] = v29;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        v42.doubleValue();
    }

    // native EA: 0x46ef36b4ecb0  ((La/CNH;)Z)
    // lift confidence: high
    public boolean r(CNH arg0) {
            long v12;

        if (self.u != 0) {
            v12 = self.u.J(arg0);
        }
            return (v12 = self.u.J(arg0) != 0);
    }

    // native EA: 0x46ef36b4ee90  ((La/CNH;)Z)
    // lift confidence: high
    public boolean F(CNH arg0) {
            long v12;

        if (self.u != 0) {
            v12 = self.u.V(arg0);
        }
            return (v12 = self.u.V(arg0) != 0);
    }

    // native EA: 0x46ef36b4f070  ((La/CNH;)I)
    // lift confidence: high
    public int M(CNH arg0) {
            long v12;

        if (self.u != 0) {
            v12 = self.u.w(arg0);
        }
            return v12 = self.u.w(arg0);
    }

    // native EA: 0x46ef36b4f260  (()I)
    // lift confidence: medium
    public int n() {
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

        if (((int)(NativeSupport.raw(93639, v66))) == 0) {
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
            v56[1] = "\u00db";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 93639, v62);
        }
        v11 = new Object[3];
        v11[0] = self.u;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.intValue();
    }

    // native EA: 0x46ef36b4fd20  (()La/Ow;)
    // lift confidence: high
    public Ow t() {
        if (self.u != 0) {
            self.u.h();
        }
            return self.u.h();
    }

    // native EA: 0x46ef36b4fee0  ((La/Pg;)Z)
    // lift confidence: high
    public boolean A(Pg arg0) {
            long v12;

        if (self.u != 0) {
            v12 = self.u.G(arg0);
        }
            return (v12 = self.u.G(arg0) != 0);
    }

    // native EA: 0x46ef36b500c0  ((La/wX;)Z)
    // lift confidence: medium
    public boolean k(wX arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v41;
            long v42;
            long v46;
            long v49;
            long v51;
            long v58;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v84;
            long v87;
            long v92;
            long v98;
            long v101;
            long v109;
            long v111;
            long v115;
            long v117;
            long v119;
            long v122;
            long v127;
            long v137;
            long v140;
            long v149;
            long v151;
            long v155;
            long v164;
            long v165;
            long v166;

        if (((int)(NativeSupport.raw(93642, v164))) == 0) {
            v49 = Object.lookup();
            return false;
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v58 = MethodType.methodType();
            v165 = v49.findStatic();
            return false;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v49;
            v74[1] = "X";
            v74[2] = v72;
            v164 = InternalUtil.invokeMethodHandle();
            v164 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(a1, 93642, v80);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93643, v164))) == 0) {
            v82 = Object.lookup();
            return false;
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v92 = MethodType.methodType();
            v82.findStatic();
            return false;
            v98 = new Class[3];
            v101 = env;
            NativeSupport.raw(a1, v98, 0, Object.class);
            v98[1] = Long.TYPE;
            v98[2] = Long.TYPE;
            v109 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v82;
            v111[1] = "\u00db";
            v111[2] = v109;
            v164 = InternalUtil.invokeMethodHandle();
            v164 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(a1, 93643, v115);
        }
        v22 = new Object[3];
        v22[0] = v19;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93645, v164))) == 0) {
            v117 = Object.lookup();
            return false;
            v119 = new Class[3];
            v122 = env;
            NativeSupport.raw(a1, v119, 0, MethodHandles.Lookup.class);
            v119[1] = String.class;
            v119[2] = MethodType.class;
            v127 = MethodType.methodType();
            v166 = v117.findStatic();
            v137 = new Class[4];
            v137[0] = Object.class;
            v140 = env;
            NativeSupport.raw(a1, v137, 1, Object.class);
            v137[2] = Long.TYPE;
            v137[3] = Long.TYPE;
            v149 = MethodType.methodType();
            v151 = new Object[3];
            v151[0] = v117;
            v151[1] = "\u00db";
            v151[2] = v149;
            v164 = InternalUtil.invokeMethodHandle();
            v164 = InternalUtil.spreadOf();
            v155 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(a1, 93645, v155);
        }
        v35 = new Object[4];
        v35[0] = v32;
        v35[1] = arg0;
        v41 = Long.valueOf();
        v35[2] = v41;
        v42 = Long.valueOf();
        v35[3] = v42;
        v46 = InternalUtil.invokeSpread();
        v46.booleanValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36b51b10  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36b51b20  ((JJ)I)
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
        if (C0h.class == 0) {
            // goto LABEL_138;
        }
        if (C0h.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0h.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= C0h.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (C0h.c[0] != 0) {
            // goto LABEL_7;
        }
        if (C0h.class == 0) {
            // goto LABEL_138;
        }
        if (C0h.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0h.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= C0h.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((C0h.b[0] != 0) && ((C0h.b[0] instanceof String) != 0)) {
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
                    v62 = ((-42) + ((v5 >> 35) & 0x7F)) + ((((-42) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = C0h.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (C0h.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = C0h.b[0].toCharArray();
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
                        if (C0h.class == 0) {
                            break;
                        }
                        if (C0h.c == 0) {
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
                        if (C0h.c == 0) {
                            // goto LABEL_135;
                        }
                        C0h.c[(int)v6] = v50;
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

    // native EA: 0x46ef36b52b40  (()V)
    // lift confidence: low
    private static void b() {
            long v39;
            long v41;
            long v50;
            long v52;
            long v54;
            long v56;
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
            long v88;
            long v90;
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
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;
            long v212;
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v227;
            long v228;
            long v229;
            Object[] v284 = new Object[3];
            Object[] v287 = new Object[4];
            Object[] v290 = new Object[4];
            Object[] v292 = new Object[4];
            Object[] v294 = new Object[6];
            Object[] v296 = new Object[5];
            Object[] v298 = new Object[8];
            Object[] v301 = new Object[8];
            Object[] v304 = new Object[4];
            Object[] v305 = new Object[4];
            Object[] v306 = new Object[6];
            Object[] v307 = new Object[6];
            Object[] v308 = new Object[6];
            Object[] v309 = new Object[6];
            Object[] v310 = new Object[6];
            Object[] v311 = new Object[6];
            Object[] v312 = new Object[6];
            Object[] v313 = new Object[6];
            Object[] v314 = new Object[6];
            Object[] v315 = new Object[6];
            Object[] v316 = new Object[6];
            Object[] v317 = new Object[6];
            Object[] v318 = new Object[6];
            Object[] v319 = new Object[6];
            Object[] v320 = new Object[30];
            Object[] v323 = new Object[21];

        if (((int)(NativeSupport.raw(93650, v229))) != 0) {
            if (C0h.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x4D004300600079);
            v229 = v54.intern();
            v56 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(env, 93650, v56);
            if (C0h.b != 0) {
                // label LABEL_7:
                C0h.b[0] = v229;
                if (((int)(NativeSupport.raw(93651, v228))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x5A0021002C0077);
                    v228 = v58.intern();
                    v60 = NewGlobalRef(v228);
                    v228 = sub_46EF4360ED20(env, 93651, v60);
                }
                C0h.b[1] = v228;
                if (((int)(NativeSupport.raw(93652, v227))) != 0) {
                } else {
                    __rdtsc();
                    v61 = NativeSupport.newString(&0x4B003200270024);
                    v227 = v61.intern();
                    v63 = NewGlobalRef(v227);
                    v227 = sub_46EF4360ED20(env, 93652, v63);
                }
                C0h.b[2] = v227;
                C0h.b[3] = Double.TYPE;
                if (((int)(NativeSupport.raw(93654, v226))) != 0) {
                    if (C0h.c != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v226 = v64.intern();
                    v66 = NewGlobalRef(v226);
                    v226 = sub_46EF4360ED20(env, 93654, v66);
                    if (C0h.c != 0) {
                        // label LABEL_23:
                        C0h.c[3] = v226;
                        if (((int)(NativeSupport.raw(93655, v225))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x7002B0009003F);
                            v225 = v67.intern();
                            v69 = NewGlobalRef(v225);
                            v225 = sub_46EF4360ED20(env, 93655, v69);
                        }
                        C0h.b[4] = v225;
                        if (((int)(NativeSupport.raw(93656, v224))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x2D0045001A0043);
                            v224 = v70.intern();
                            v72 = NewGlobalRef(v224);
                            v224 = sub_46EF4360ED20(env, 93656, v72);
                        }
                        C0h.b[5] = v224;
                        C0h.b[6] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(93658, v223))) != 0) {
                            if (C0h.c != 0) {
                                // label LABEL_39:
                                C0h.c[6] = v223;
                                if (((int)(NativeSupport.raw(93659, v222))) != 0) {
                                } else {
                                    __rdtsc();
                                    v76 = NativeSupport.newString(&0x7E0052006C0033);
                                    v222 = v76.intern();
                                    v78 = NewGlobalRef(v222);
                                    v222 = sub_46EF4360ED20(env, 93659, v78);
                                }
                                C0h.b[7] = v222;
                                if (((int)(NativeSupport.raw(93660, v221))) != 0) {
                                } else {
                                    __rdtsc();
                                    v79 = NativeSupport.newString(&0x4C003C00510008);
                                    v221 = v79.intern();
                                    v81 = NewGlobalRef(v221);
                                    v221 = sub_46EF4360ED20(env, 93660, v81);
                                }
                                C0h.b[8] = v221;
                                if (((int)(NativeSupport.raw(93661, v220))) != 0) {
                                } else {
                                    __rdtsc();
                                    v82 = NativeSupport.newString(&0x43003E00610042);
                                    v220 = v82.intern();
                                    v84 = NewGlobalRef(v220);
                                    v220 = sub_46EF4360ED20(env, 93661, v84);
                                }
                                C0h.b[9] = v220;
                                if (((int)(NativeSupport.raw(93662, v219))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x6A0053001A006C);
                                    v219 = v85.intern();
                                    v87 = NewGlobalRef(v219);
                                    v219 = sub_46EF4360ED20(env, 93662, v87);
                                }
                                C0h.b[10] = v219;
                                if (((int)(NativeSupport.raw(93663, v218))) != 0) {
                                } else {
                                    __rdtsc();
                                    v88 = NativeSupport.newString(&0x59004C000E000C);
                                    v218 = v88.intern();
                                    v90 = NewGlobalRef(v218);
                                    v218 = sub_46EF4360ED20(env, 93663, v90);
                                }
                                C0h.b[11] = v218;
                                C0h.b[12] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(93664, v217))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v217 = v39.intern();
                                    v41 = NewGlobalRef(v217);
                                    v217 = sub_46EF4360ED20(env, 93664, v41);
                                }
                                if (C0h.c != 0) {
                                    C0h.c[12] = v217;
                                    C0h.b[13] = Float.TYPE;
                                    if (((int)(NativeSupport.raw(93665, v216))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v50 = NativeSupport.newString(stack);
                                        v216 = v50.intern();
                                        v52 = NewGlobalRef(v216);
                                        v216 = sub_46EF4360ED20(env, 93665, v52);
                                    }
                                    if (C0h.c != 0) {
                                        C0h.c[13] = v216;
                                        if (((int)(NativeSupport.raw(93666, v215))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v91 = NativeSupport.newString(&0x470007006D0066);
                                            v215 = v91.intern();
                                            v93 = NewGlobalRef(v215);
                                            v215 = sub_46EF4360ED20(env, 93666, v93);
                                        }
                                        C0h.b[14] = v215;
                                        if (((int)(NativeSupport.raw(93667, v214))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v95 = NativeSupport.newString(&0x6000560070007A);
                                            v214 = v95.intern();
                                            v97 = NewGlobalRef(v214);
                                            v214 = sub_46EF4360ED20(env, 93667, v97);
                                        }
                                        C0h.b[15] = v214;
                                        if (((int)(NativeSupport.raw(93668, v213))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v99 = NativeSupport.newString(&0x670003001C007F);
                                            v213 = v99.intern();
                                            v101 = NewGlobalRef(v213);
                                            v213 = sub_46EF4360ED20(env, 93668, v101);
                                        }
                                        C0h.b[16] = v213;
                                        if (((int)(NativeSupport.raw(93669, v212))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v103 = NativeSupport.newString(stack);
                                            v212 = v103.intern();
                                            v105 = NewGlobalRef(v212);
                                            v212 = sub_46EF4360ED20(env, 93669, v105);
                                        }
                                        C0h.b[17] = v212;
                                        if (((int)(NativeSupport.raw(93670, v211))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v107 = NativeSupport.newString(stack);
                                            v211 = v107.intern();
                                            v109 = NewGlobalRef(v211);
                                            v211 = sub_46EF4360ED20(env, 93670, v109);
                                        }
                                        C0h.b[18] = v211;
                                        if (((int)(NativeSupport.raw(93671, v210))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v111 = NativeSupport.newString(stack);
                                            v210 = v111.intern();
                                            v113 = NewGlobalRef(v210);
                                            v210 = sub_46EF4360ED20(env, 93671, v113);
                                        }
                                        C0h.b[19] = v210;
                                        if (((int)(NativeSupport.raw(93672, v209))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(stack);
                                            v209 = v115.intern();
                                            v117 = NewGlobalRef(v209);
                                            v209 = sub_46EF4360ED20(env, 93672, v117);
                                        }
                                        C0h.b[20] = v209;
                                        if (((int)(NativeSupport.raw(93673, v208))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v119 = NativeSupport.newString(stack);
                                            v208 = v119.intern();
                                            v121 = NewGlobalRef(v208);
                                            v208 = sub_46EF4360ED20(env, 93673, v121);
                                        }
                                        C0h.b[21] = v208;
                                        if (((int)(NativeSupport.raw(93674, v207))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v123 = NativeSupport.newString(stack);
                                            v207 = v123.intern();
                                            v125 = NewGlobalRef(v207);
                                            v207 = sub_46EF4360ED20(env, 93674, v125);
                                        }
                                        C0h.b[22] = v207;
                                        if (((int)(NativeSupport.raw(93675, v206))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(stack);
                                            v206 = v127.intern();
                                            v129 = NewGlobalRef(v206);
                                            v206 = sub_46EF4360ED20(env, 93675, v129);
                                        }
                                        C0h.b[23] = v206;
                                        if (((int)(NativeSupport.raw(93676, v205))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v131 = NativeSupport.newString(stack);
                                            v205 = v131.intern();
                                            v133 = NewGlobalRef(v205);
                                            v205 = sub_46EF4360ED20(env, 93676, v133);
                                        }
                                        C0h.b[24] = v205;
                                        if (((int)(NativeSupport.raw(93677, v204))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v204 = v135.intern();
                                            v137 = NewGlobalRef(v204);
                                            v204 = sub_46EF4360ED20(env, 93677, v137);
                                        }
                                        C0h.b[25] = v204;
                                        if (((int)(NativeSupport.raw(93679, v203))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v139 = NativeSupport.newString(stack);
                                            v203 = v139.intern();
                                            v141 = NewGlobalRef(v203);
                                            v203 = sub_46EF4360ED20(env, 93679, v141);
                                        }
                                        C0h.b[26] = v203;
                                        if (((int)(NativeSupport.raw(93681, v202))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(stack);
                                            v202 = v143.intern();
                                            v145 = NewGlobalRef(v202);
                                            v202 = sub_46EF4360ED20(env, 93681, v145);
                                        }
                                        C0h.b[27] = v202;
                                        if (((int)(NativeSupport.raw(93682, v201))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v201 = v147.intern();
                                            v149 = NewGlobalRef(v201);
                                            v201 = sub_46EF4360ED20(env, 93682, v149);
                                        }
                                        C0h.b[28] = v201;
                                        if (((int)(NativeSupport.raw(93683, v200))) != 0) {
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
                                            v151 = NativeSupport.newString(stack);
                                            v200 = v151.intern();
                                            v153 = NewGlobalRef(v200);
                                            v200 = sub_46EF4360ED20(env, 93683, v153);
                                        }
                                        C0h.b[29] = v200;
                                        if (((int)(NativeSupport.raw(93684, v199))) != 0) {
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
                                            v155 = NativeSupport.newString(stack);
                                            v199 = v155.intern();
                                            v157 = NewGlobalRef(v199);
                                            v199 = sub_46EF4360ED20(env, 93684, v157);
                                        }
                                        C0h.b[30] = v199;
                                        if (((int)(NativeSupport.raw(93685, v198))) != 0) {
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
                                            v159 = NativeSupport.newString(stack);
                                            v198 = v159.intern();
                                            v161 = NewGlobalRef(v198);
                                            v198 = sub_46EF4360ED20(env, 93685, v161);
                                        }
                                        C0h.b[31] = v198;
                                        if (((int)(NativeSupport.raw(93686, v197))) != 0) {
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
                                            v197 = v163.intern();
                                            v165 = NewGlobalRef(v197);
                                            v197 = sub_46EF4360ED20(env, 93686, v165);
                                        }
                                        C0h.b[32] = v197;
                                        if (((int)(NativeSupport.raw(93687, v196))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(stack);
                                            v196 = v167.intern();
                                            v169 = NewGlobalRef(v196);
                                            v196 = sub_46EF4360ED20(env, 93687, v169);
                                        }
                                        C0h.b[33] = v196;
                                        if (((int)(NativeSupport.raw(93688, v195))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v171 = NativeSupport.newString(stack);
                                            v195 = v171.intern();
                                            v173 = NewGlobalRef(v195);
                                            v195 = sub_46EF4360ED20(env, 93688, v173);
                                        }
                                        C0h.b[34] = v195;
                                        if (((int)(NativeSupport.raw(93689, v194))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(stack);
                                            v194 = v175.intern();
                                            v177 = NewGlobalRef(v194);
                                            v194 = sub_46EF4360ED20(env, 93689, v177);
                                        }
                                        C0h.b[35] = v194;
                                        if (((int)(NativeSupport.raw(93691, v193))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v179 = NativeSupport.newString(stack);
                                            v193 = v179.intern();
                                            v181 = NewGlobalRef(v193);
                                            v193 = sub_46EF4360ED20(env, 93691, v181);
                                        }
                                        C0h.b[36] = v193;
                                        if (((int)(NativeSupport.raw(93693, v192))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v192 = v183.intern();
                                            v185 = NewGlobalRef(v192);
                                            v192 = sub_46EF4360ED20(env, 93693, v185);
                                        }
                                        C0h.b[37] = v192;
                                        if (((int)(NativeSupport.raw(93694, v191))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v187 = NativeSupport.newString(stack);
                                            v191 = v187.intern();
                                            v189 = NewGlobalRef(v191);
                                            v191 = sub_46EF4360ED20(env, 93694, v189);
                                        }
                                        C0h.b[38] = v191;
                                        return;
                                    }
        }
                                // label LABEL_142:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v73 = NativeSupport.newString(stack);
                            v223 = v73.intern();
                            v75 = NewGlobalRef(v223);
                            v223 = sub_46EF4360ED20(env, 93658, v75);
                            if (C0h.c != 0) {
                                // goto LABEL_39;
                            }
                        }
                        // goto LABEL_142;
                    }
                }
                // goto LABEL_142;
            }
        }
        // goto LABEL_142;
    }

    // native EA: 0x46ef36b56fd0  ((JJ)Ljava/lang/Class;)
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

        v53 = C0h.a(arg0);
        v54 = v53;
        if (C0h.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= C0h.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((C0h.b[0] == 0) || (v15 = C0h.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((C0h.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (C0h.class == 0) {
            // goto LABEL_41;
        }
        if (C0h.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (C0h.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, C0h.class, C0h.c);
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
        if (C0h.class == 0) {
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
        if (C0h.class == 0) {
            // goto LABEL_41;
        }
        if (C0h.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, C0h.class, C0h.b);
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

    // native EA: 0x46ef36b577b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36b57c30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (C0h.class == 0) {
            // goto LABEL_4;
        }
        if (C0h.a == 0) {
            // goto LABEL_4;
        }
        v30 = C0h.a(arg0);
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
                if (C0h.class == 0) {
                    // goto LABEL_4;
                }
                if (C0h.b == 0) {
                    // goto LABEL_4;
                }
                v30 = C0h.b(v30);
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

    // native EA: 0x46ef36b58010  ((JJ)Ljava/lang/reflect/Field;)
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

        if (C0h.class == 0) {
            // goto LABEL_4;
        }
        if (C0h.a == 0) {
            // goto LABEL_4;
        }
        v150 = C0h.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0h.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (C0h.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= C0h.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (C0h.b[0] != 0) {
            v16 = C0h.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (C0h.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (C0h.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < C0h.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (C0h.c[0] != 0) {
                        v150 = C0h.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (C0h.c[0] != 0) {
                            v150 = C0h.c[0].substring(v151);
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
                            if (C0h.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0h.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = C0h.b(v150);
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
                            if (C0h.c[0] != 0) {
                                v150 = C0h.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (C0h.c[0] != 0) {
                                    v150 = C0h.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (C0h.c[0] != 0) {
                                        v150 = C0h.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = C0h.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (C0h.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = C0h.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (C0h.b == 0) {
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
                                                if (C0h.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                C0h.b[(int)v151] = v124;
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
                                                        if (C0h.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (C0h.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = C0h.b(v150);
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
                                            if (C0h.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0h.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(93678, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 93678, v94);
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
                                                if (((int)(NativeSupport.raw(93680, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 93680, v148);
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
                                            if (C0h.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0h.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = C0h.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (C0h.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (C0h.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = C0h.b(&0x4883B57B243F9);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = C0h.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (C0h.class == 0) {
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
        v108 = C0h.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (C0h.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = C0h.b[0].getKey();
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

    // native EA: 0x46ef36b5a020  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36b5a7a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (C0h.class == 0) {
            // goto LABEL_4;
        }
        if (C0h.a == 0) {
            // goto LABEL_4;
        }
        v37 = C0h.a(arg0);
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
                if (C0h.class == 0) {
                    // goto LABEL_4;
                }
                if (C0h.b == 0) {
                    // goto LABEL_4;
                }
                v37 = C0h.b(v37);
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

    // native EA: 0x46ef36b5ac00  ((JJ)Ljava/lang/reflect/Method;)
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

        if (C0h.class == 0) {
            // goto LABEL_4;
        }
        if (C0h.a == 0) {
            // goto LABEL_4;
        }
        v315 = C0h.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0h.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (C0h.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= C0h.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((C0h.b[0] == 0) || (v16 = C0h.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = C0h.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (C0h.b[0] != 0) {
                v315 = C0h.b[0].getKey();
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
        if (C0h.class == 0) {
            // goto LABEL_4;
        }
        if (C0h.b == 0) {
            // goto LABEL_4;
        }
        v315 = C0h.b(v315);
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
                if (C0h.class == 0) {
                    // goto LABEL_4;
                }
                if (C0h.b == 0) {
                    // goto LABEL_4;
                }
                v315 = C0h.b(v315);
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
        if (C0h.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (C0h.a == 0) {
                // goto LABEL_4;
            }
            v315 = C0h.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(93690, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 93690, v105);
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
                v315 = C0h.b(&0x4883B57B243F9);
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
                            if (C0h.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0h.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = C0h.b(v315);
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
                        if (C0h.b == 0) {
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
                        if (C0h.b == 0) {
                            // goto LABEL_289;
                        }
                        C0h.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(93692, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 93692, v172);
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
                        if (((int)(NativeSupport.raw(93695, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 93695, v197);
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
                        if (C0h.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0h.b[0].getName();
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
                        if (C0h.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0h.b[0].getName();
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
                                if (((int)(NativeSupport.raw(93696, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 93696, v223);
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
                        if (C0h.class == 0) {
                            // goto LABEL_4;
                        }
                        if (C0h.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = C0h.b(&0x4883B57B243F9);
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
            if (C0h.class == 0) {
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

    // native EA: 0x46ef36b5e120  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 36)) > 0x34) || (, !(_bittest64(&0x10004000000001, (int)(v139 - 36))))) {
            if (((int)v139) != 244) {
                if (C0h.class == 0) {
                    // goto LABEL_19;
                }
                if (C0h.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (C0h.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, C0h.class, C0h.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (C0h.b == 0) {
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
                v139 = NativeSupport.raw(a1, C0h.class, C0h.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (C0h.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, C0h.class, C0h.a, arg4);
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
                                    if (v139 == 83) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 219) {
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
        if (C0h.class == 0) {
            // goto LABEL_19;
        }
        if (C0h.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, C0h.class, C0h.c, arg4);
        v20 = env;
        if (C0h.b == 0) {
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
        v139 = NativeSupport.raw(a1, C0h.class, C0h.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (C0h.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, C0h.class, C0h.a, arg4);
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
                            case 244:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 88:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 36:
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
        if (((int)(NativeSupport.raw(93700, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 93700, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(93701, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 93701, v111);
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
        if (((int)(NativeSupport.raw(93702, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 93702, v114);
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

    // native EA: 0x46ef36b5ff30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = C0h.a(arg0);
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

    // native EA: 0x46ef36b605e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (C0h.class == 0) {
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
        if (C0h.class == 0) {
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
        if (((int)(NativeSupport.raw(93697, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x300043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 93697, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(93698, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 93698, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(93699, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 93699, v79);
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
            super.<init>(v86, C0h.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36b617a0  (()V)
    // lift confidence: high
    private static void _889530ec177e4d74f42bf72bf0b68ae4() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            C0h.a = odd.nl(v5.lookupClass());
            C0h.b = new Object[(int)39];
            C0h.c = new String[(int)39];
            C0h.b();
        }
    }

}
