package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/KX
public class KX {

    private static long Z; // J
    private static long U; // J
    private Set z; // Ljava/util/Set;
    private boolean k; // Z
    private boolean T; // Z
    private boolean I; // Z
    private boolean E; // Z
    private boolean B; // Z
    private long C; // J
    private long u; // J
    private long x; // J
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public KX() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bc70d70  (([Ljava/lang/Object;)Z)
    // lift confidence: high
     boolean c(Object[] arg0) {
            return (self.k != 0);
    }

    // native EA: 0x46ef3bc70e70  (([Ljava/lang/Object;)La/CPL;)
    // lift confidence: low
     CPL Y(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x8, CallVoidMethodA x6, ExceptionCheck x299, ExceptionClear x185, ExceptionOccurred x237, GetArrayLength x3, GetBooleanField x1, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x61, IsInstanceOf x273, IsSameObject x2, NewGlobalRef x27, NewObjectArray x114, NewStringUTF x54, SetBooleanField x3, SetObjectArrayElement x310, Throw x7, ThrowNew x15
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3bc863a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void a(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, ExceptionCheck x231, ExceptionClear x189, ExceptionOccurred x216, GetArrayLength x5, GetBooleanField x2, GetLongField x1, GetObjectArrayElement x5, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x51, IsInstanceOf x189, IsSameObject x3, NewGlobalRef x20, NewObjectArray x78, NewStringUTF x40, SetBooleanField x5, SetLongField x5, SetObjectArrayElement x216, Thro
        return;
    }

    // native EA: 0x46ef3bc97260  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void r(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, ExceptionCheck x190, ExceptionClear x42, ExceptionOccurred x78, GetArrayLength x3, GetBooleanField x4, GetLongField x1, GetObjectArrayElement x3, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x35, IsInstanceOf x44, NewGlobalRef x17, NewObjectArray x67, NewStringUTF x34, SetLongField x2, SetObjectArrayElement x197, Throw x16, ThrowNew x21
        return;
    }

    // native EA: 0x46ef3bca26c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void V(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x5, CallVoidMethodA x4, ExceptionCheck x527, ExceptionClear x162, ExceptionOccurred x245, GetArrayLength x3, GetBooleanField x5, GetLongField x4, GetObjectArrayElement x3, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x104, IsInstanceOf x175, IsSameObject x2, NewGlobalRef x49, NewObjectArray x200, NewStringUTF x98, SetBooleanField x2, SetObjectArrayElement 
        return;
    }

    // native EA: 0x46ef3bcc2d10  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void W(Object[] arg0) {
            byte v8;
            long v11;
            long v20;
            long v24;
            long v28;
            long v32;
            int v34;
            long v37;
            long v41;
            long v45;
            long v49;
            int v51;
            long v54;
            long v58;
            long v62;
            long v66;
            int v68;
            long v72;
            long v74;
            long v81;
            long v90;
            long v97;
            long v99;
            long v105;
            long v107;
            long v111;
            long v115;
            long v119;
            int v121;
            long v125;
            long v127;
            long v134;
            long v143;
            long v150;
            long v152;
            long v158;
            long v160;
            long v164;
            long v168;
            long v172;
            int v174;
            long v178;
            long v180;
            long v187;
            long v195;
            long v205;
            long v207;
            long v213;
            long v215;
            long v219;
            long v223;
            long v227;
            long v229;
            long v233;
            long v235;
            long v242;
            long v249;
            long v259;
            long v261;
            long v267;
            long v269;
            long v273;
            long v277;
            long v281;
            long v283;
            long v287;
            long v289;
            long v296;
            long v303;
            long v313;
            long v315;
            long v321;
            long v323;
            long v327;
            long v331;
            long v335;
            long v337;
            long v346;
            long v348;
            long v354;
            long v363;
            long v371;
            long v373;
            long v379;
            long v382;
            long v384;
            long v391;
            long v400;
            long v407;
            long v409;
            long v415;
            long v418;
            long v420;
            long v427;
            long v436;
            long v443;
            long v445;
            long v451;
            long v460;
            long v461;
            long v462;

        if (arg0 == 0) {
            // goto LABEL_324;
        }
        if (arg0.length <= 0) {
            // goto LABEL_324;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_324:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_326;
        }
        v11 = arg0[0].longValue();
        if (self == 0) {
        }
        if (self.z != 0) {
            self.z.clear();
            if (((int)(NativeSupport.raw(78953, v460))) == 0) {
                v346 = Object.lookup();
                return;
                v348 = new Class[3];
                v348[0] = MethodHandles.Lookup.class;
                v348[1] = String.class;
                v348[2] = MethodType.class;
                v354 = MethodType.methodType();
                return;
                v346.findStatic();
                v363 = new Class[2];
                v363[0] = Integer.TYPE;
                v363[1] = Long.TYPE;
                v371 = MethodType.methodType();
                v373 = new Object[3];
                v373[0] = v346;
                v373[1] = "g";
                v373[2] = v371;
                v460 = InternalUtil.invokeMethodHandle();
                v460 = InternalUtil.spreadOf();
                v379 = NewGlobalRef(v460);
                v460 = sub_46EF4360ED20(env, 78953, v379);
            }
            v20 = new Object[2];
            v24 = Integer.valueOf();
            v20[0] = v24;
            v462 = v11 ^ KX.a;
            v28 = Long.valueOf();
            v20[1] = v28;
            v32 = InternalUtil.invokeSpread();
            v34 = v32.intValue();
            self.k = v34;
            if (((int)(NativeSupport.raw(78954, v460))) == 0) {
                v382 = Object.lookup();
                return;
                v384 = new Class[3];
                v384[0] = MethodHandles.Lookup.class;
                v384[1] = String.class;
                v384[2] = MethodType.class;
                v391 = MethodType.methodType();
                return;
                v382.findStatic();
                v400 = new Class[2];
                v400[0] = Integer.TYPE;
                v400[1] = Long.TYPE;
                v407 = MethodType.methodType();
                v409 = new Object[3];
                v409[0] = v382;
                v409[1] = "g";
                v409[2] = v407;
                v460 = InternalUtil.invokeMethodHandle();
                v460 = InternalUtil.spreadOf();
                v415 = NewGlobalRef(v460);
                v460 = sub_46EF4360ED20(env, 78954, v415);
            }
            v37 = new Object[2];
            v41 = Integer.valueOf();
            v37[0] = v41;
            v45 = Long.valueOf();
            v37[1] = v45;
            v49 = InternalUtil.invokeSpread();
            v51 = v49.intValue();
            self.T = v51;
            if (((int)(NativeSupport.raw(78955, v460))) == 0) {
                v418 = Object.lookup();
                return;
                v420 = new Class[3];
                v420[0] = MethodHandles.Lookup.class;
                v420[1] = String.class;
                v420[2] = MethodType.class;
                v427 = MethodType.methodType();
                return;
                v461 = v418.findStatic();
                v436 = new Class[2];
                v436[0] = Integer.TYPE;
                v436[1] = Long.TYPE;
                v443 = MethodType.methodType();
                v445 = new Object[3];
                v445[0] = v418;
                v445[1] = "g";
                v445[2] = v443;
                v460 = InternalUtil.invokeMethodHandle();
                v460 = InternalUtil.spreadOf();
                v451 = NewGlobalRef(v460);
                v460 = sub_46EF4360ED20(env, 78955, v451);
            }
            v54 = new Object[2];
            v58 = Integer.valueOf();
            v54[0] = v58;
            v62 = Long.valueOf();
            v54[1] = v62;
            v66 = InternalUtil.invokeSpread();
            v68 = v66.intValue();
            self.I = v68;
            if (((int)(NativeSupport.raw(78956, v460))) == 0) {
                v72 = Object.lookup();
                return;
                v74 = new Class[3];
                v74[0] = MethodHandles.Lookup.class;
                v74[1] = String.class;
                v74[2] = MethodType.class;
                v81 = MethodType.methodType();
                return;
                v461 = v72.findStatic();
                v90 = new Class[2];
                v90[0] = Integer.TYPE;
                v90[1] = Long.TYPE;
                v97 = MethodType.methodType();
                v99 = new Object[3];
                v99[0] = v72;
                v99[1] = "g";
                v99[2] = v97;
                v460 = InternalUtil.invokeMethodHandle();
                v460 = InternalUtil.spreadOf();
                v105 = NewGlobalRef(v460);
                v460 = sub_46EF4360ED20(env, 78956, v105);
            }
            v107 = new Object[2];
            v111 = Integer.valueOf();
            v107[0] = v111;
            v115 = Long.valueOf();
            v107[1] = v115;
            v119 = InternalUtil.invokeSpread();
            v121 = v119.intValue();
            self.E = v121;
            if (((int)(NativeSupport.raw(78957, v460))) == 0) {
                v125 = Object.lookup();
                return;
                v127 = new Class[3];
                v127[0] = MethodHandles.Lookup.class;
                v127[1] = String.class;
                v127[2] = MethodType.class;
                v134 = MethodType.methodType();
                return;
                v461 = v125.findStatic();
                v143 = new Class[2];
                v143[0] = Integer.TYPE;
                v143[1] = Long.TYPE;
                v150 = MethodType.methodType();
                v152 = new Object[3];
                v152[0] = v125;
                v152[1] = "g";
                v152[2] = v150;
                v460 = InternalUtil.invokeMethodHandle();
                v460 = InternalUtil.spreadOf();
                v158 = NewGlobalRef(v460);
                v460 = sub_46EF4360ED20(env, 78957, v158);
            }
            v160 = new Object[2];
            v164 = Integer.valueOf();
            v160[0] = v164;
            v168 = Long.valueOf();
            v160[1] = v168;
            v172 = InternalUtil.invokeSpread();
            v174 = v172.intValue();
            self.B = v174;
            if (((int)(NativeSupport.raw(78958, v460))) == 0) {
                v178 = Object.lookup();
                return;
                v180 = new Class[3];
                v180[0] = MethodHandles.Lookup.class;
                v180[1] = String.class;
                v180[2] = MethodType.class;
                v187 = MethodType.methodType();
                return;
                v178.findStatic();
                v195 = new Class[2];
                v195[0] = Integer.TYPE;
                v195[1] = Long.TYPE;
                v205 = MethodType.methodType();
                v207 = new Object[3];
                v207[0] = v178;
                v207[1] = "t";
                v207[2] = v205;
                v460 = InternalUtil.invokeMethodHandle();
                v460 = InternalUtil.spreadOf();
                v213 = NewGlobalRef(v460);
                v460 = sub_46EF4360ED20(env, 78958, v213);
            }
            v215 = new Object[2];
            v219 = Integer.valueOf();
            v215[0] = v219;
            v461 = v462 ^ 0x6C411FA579724EA;
            v223 = Long.valueOf();
            v215[1] = v223;
            v227 = InternalUtil.invokeSpread();
            v229 = v227.longValue();
            self.C = v229;
            if (((int)(NativeSupport.raw(78959, v460))) == 0) {
                v233 = Object.lookup();
                return;
                v235 = new Class[3];
                v235[0] = MethodHandles.Lookup.class;
                v235[1] = String.class;
                v235[2] = MethodType.class;
                v242 = MethodType.methodType();
                return;
                v233.findStatic();
                v249 = new Class[2];
                v249[0] = Integer.TYPE;
                v249[1] = Long.TYPE;
                v259 = MethodType.methodType();
                v261 = new Object[3];
                v261[0] = v233;
                v261[1] = "t";
                v261[2] = v259;
                v460 = InternalUtil.invokeMethodHandle();
                v460 = InternalUtil.spreadOf();
                v267 = NewGlobalRef(v460);
                v460 = sub_46EF4360ED20(env, 78959, v267);
            }
            v269 = new Object[2];
            v273 = Integer.valueOf();
            v269[0] = v273;
            v277 = Long.valueOf();
            v269[1] = v277;
            v281 = InternalUtil.invokeSpread();
            v283 = v281.longValue();
            self.u = v283;
            if (((int)(NativeSupport.raw(78960, v460))) == 0) {
                v287 = Object.lookup();
                return;
                v289 = new Class[3];
                v289[0] = MethodHandles.Lookup.class;
                v289[1] = String.class;
                v289[2] = MethodType.class;
                v296 = MethodType.methodType();
                return;
                v287.findStatic();
                v303 = new Class[2];
                v303[0] = Integer.TYPE;
                v303[1] = Long.TYPE;
                v313 = MethodType.methodType();
                v315 = new Object[3];
                v315[0] = v287;
                v315[1] = "t";
                v315[2] = v313;
                v460 = InternalUtil.invokeMethodHandle();
                v460 = InternalUtil.spreadOf();
                v321 = NewGlobalRef(v460);
                v460 = sub_46EF4360ED20(env, 78960, v321);
            }
            v323 = new Object[2];
            v327 = Integer.valueOf();
            v323[0] = v327;
            v331 = Long.valueOf();
            v323[1] = v331;
            v335 = InternalUtil.invokeSpread();
            v337 = v335.longValue();
            self.x = v337;
        } else {
            // label LABEL_326:
        }
    }

    // native EA: 0x46ef3bcc81c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void N(Object[] arg0) {
            byte v11;
            long v18;
            long v23;
            long v27;
            long v31;
            long v35;
            long v39;
            long v43;
            long v47;
            long v51;
            long v55;
            long v59;
            long v63;
            long v67;
            long v72;
            long v74;
            long v80;
            long v88;
            long v98;
            long v100;
            long v106;
            long v108;
            long v112;
            long v116;
            long v120;
            long v125;
            long v127;
            long v134;
            long v142;
            long v152;
            long v154;
            long v160;
            long v162;
            long v166;
            long v170;
            long v174;
            long v184;
            long v186;
            long v192;
            long v201;
            long v208;
            long v210;
            long v216;
            long v219;
            long v221;
            long v228;
            long v237;
            long v244;
            long v246;
            long v252;
            long v255;
            long v257;
            long v263;
            long v272;
            long v282;
            long v284;
            long v290;
            long v297;
            long v298;
            long v299;
            long v300;
            long v302;
            long v303;

        v300 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_182;
        }
        v299 = arg0[1].longValue();
        v18 = KX.a ^ v299;
        if (self == 0) {
        }
        v300 = 0;
        if ((((int)v300) >= arg0.length) || (((int)v300) < 0)) {
            // label LABEL_183:
            return;
        }
        v299 = arg0[v300];
        if (self.z == 0) {
            // label LABEL_182:
            // goto LABEL_183;
        }
        v298 = self.z.add(v299);
        v299 = 24580;
        v300 = v18 ^ 0x39AC7C9882C961C4;
        if (((int)(NativeSupport.raw(78961, v297))) == 0) {
            v184 = Object.lookup();
            return;
            v186 = new Class[3];
            v186[0] = MethodHandles.Lookup.class;
            v186[1] = String.class;
            v186[2] = MethodType.class;
            v192 = MethodType.methodType();
            return;
            v303 = v184.findStatic();
            v201 = new Class[2];
            v201[0] = Integer.TYPE;
            v201[1] = Long.TYPE;
            v208 = MethodType.methodType();
            v210 = new Object[3];
            v210[0] = v184;
            v210[1] = "g";
            v210[2] = v208;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v216 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(env, 78961, v216);
        }
        v23 = new Object[2];
        v27 = Integer.valueOf();
        v23[0] = v27;
        v31 = Long.valueOf();
        v23[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v299 = v35.intValue();
        self.E = (int)v299;
        v299 = 24580;
        v300 = v18 ^ 0x39AC7C9882C961C4;
        if (((int)(NativeSupport.raw(78962, v297))) == 0) {
            v219 = Object.lookup();
            return;
            v221 = new Class[3];
            v221[0] = MethodHandles.Lookup.class;
            v221[1] = String.class;
            v221[2] = MethodType.class;
            v228 = MethodType.methodType();
            return;
            v219.findStatic();
            v237 = new Class[2];
            v237[0] = Integer.TYPE;
            v237[1] = Long.TYPE;
            v244 = MethodType.methodType();
            v246 = new Object[3];
            v246[0] = v219;
            v246[1] = "g";
            v246[2] = v244;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v252 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(env, 78962, v252);
        }
        v39 = new Object[2];
        v43 = Integer.valueOf();
        v39[0] = v43;
        v47 = Long.valueOf();
        v39[1] = v47;
        v51 = InternalUtil.invokeSpread();
        v299 = v51.intValue();
        self.B = (int)v299;
        v299 = 29249;
        v300 = v18 ^ 0x6C443045B7A75D9;
        if (((int)(NativeSupport.raw(78963, v297))) == 0) {
            v255 = Object.lookup();
            return;
            v257 = new Class[3];
            v257[0] = MethodHandles.Lookup.class;
            v257[1] = String.class;
            v257[2] = MethodType.class;
            v263 = MethodType.methodType();
            return;
            v302 = v255.findStatic();
            v272 = new Class[2];
            v272[0] = Integer.TYPE;
            v272[1] = Long.TYPE;
            v282 = MethodType.methodType();
            v284 = new Object[3];
            v284[0] = v255;
            v284[1] = "t";
            v284[2] = v282;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v290 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(env, 78963, v290);
        }
        v55 = new Object[2];
        v59 = Integer.valueOf();
        v55[0] = v59;
        v63 = Long.valueOf();
        v55[1] = v63;
        v67 = InternalUtil.invokeSpread();
        v299 = v67.longValue();
        self.C = v299;
        v299 = 14379;
        v300 = v18 ^ 0x51430874C30BFB0;
        if (((int)(NativeSupport.raw(78964, v297))) == 0) {
            v72 = Object.lookup();
            return;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v80 = MethodType.methodType();
            return;
            v302 = v72.findStatic();
            v88 = new Class[2];
            v88[0] = Integer.TYPE;
            v88[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v72;
            v100[1] = "t";
            v100[2] = v98;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(env, 78964, v106);
        }
        v108 = new Object[2];
        v112 = Integer.valueOf();
        v108[0] = v112;
        v116 = Long.valueOf();
        v108[1] = v116;
        v120 = InternalUtil.invokeSpread();
        v299 = v120.longValue();
        self.u = v299;
        v299 = 29249;
        v300 = v18 ^ 0x6C443045B7A75D9;
        if (((int)(NativeSupport.raw(78965, v297))) == 0) {
            v125 = Object.lookup();
            return;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v134 = MethodType.methodType();
            return;
            v125.findStatic();
            v142 = new Class[2];
            v142[0] = Integer.TYPE;
            v142[1] = Long.TYPE;
            v152 = MethodType.methodType();
            v154 = new Object[3];
            v154[0] = v125;
            v154[1] = "t";
            v154[2] = v152;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(env, 78965, v160);
        }
        v162 = new Object[2];
        v166 = Integer.valueOf();
        v162[0] = v166;
        v170 = Long.valueOf();
        v162[1] = v170;
        v174 = InternalUtil.invokeSpread();
        v299 = v174.longValue();
        self.x = v299;
    }

    // native EA: 0x46ef3bccb9f0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void R(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            long v30;
            long v34;
            long v38;
            long v42;
            long v44;
            long v50;
            long v52;
            long v55;
            long v61;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            byte v84;
            long v86;
            long v90;
            long v94;
            long v98;
            int v100;
            long v103;
            long v107;
            long v111;
            long v115;
            int v117;
            long v121;
            long v123;
            long v129;
            long v138;
            long v145;
            long v147;
            long v153;
            long v155;
            long v159;
            long v163;
            long v167;
            int v169;
            long v173;
            long v175;
            long v181;
            long v190;
            long v197;
            long v199;
            long v205;
            long v207;
            long v211;
            long v215;
            long v219;
            int v221;
            long v225;
            long v227;
            long v233;
            long v242;
            long v249;
            long v251;
            long v257;
            long v259;
            long v263;
            long v267;
            long v271;
            int v273;
            long v277;
            long v279;
            long v286;
            long v294;
            long v304;
            long v306;
            long v312;
            long v314;
            long v318;
            long v322;
            long v326;
            long v328;
            long v332;
            long v334;
            long v341;
            long v349;
            long v359;
            long v361;
            long v367;
            long v369;
            long v373;
            long v377;
            long v381;
            long v383;
            long v387;
            long v389;
            long v396;
            long v404;
            long v414;
            long v416;
            long v422;
            long v424;
            long v425;
            long v427;
            long v429;
            byte v462;
            long v543;
            long v545;
            long v552;
            long v561;
            long v568;
            long v570;
            long v576;
            long v592;
            long v594;
            long v601;
            long v610;
            long v617;
            long v619;
            long v625;
            long v643;
            long v644;
            long v645;

        if (arg0 == 0) {
            // goto LABEL_44;
        }
        if (arg0.length <= 0) {
            // goto LABEL_44;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_44:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_448;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(78966, v643))) == 0) {
            v50 = Object.lookup();
            return;
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v61 = MethodType.methodType();
            v644 = v50.findStatic();
            return;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "y";
            v75[2] = v73;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 78966, v81);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ KX.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (v28 != 0) {
            // goto LABEL_23;
        }
        if (self == 0) {
            v424 = env;
            if (NullPointerException.class == 0) {
                v425 = NativeSupport.raw(a1);
                v427 = env;
                if (Pl.class == 0) {
                    // goto LABEL_425;
                }
                if ((NativeSupport.raw(a1, v425, Pl.class)) == 0) {
                    v462 = v425 instanceof Pl;
                    // goto LABEL_435;
                }
                // goto LABEL_405;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_392:
                v425 = NativeSupport.exceptionOccurred();
                v427 = env;
                if ((NativeSupport.raw(a1, v425, Pl.class)) == 0) {
                    if ((v425 instanceof Pl) == 0) {
                        // goto LABEL_426;
                    }
                    // goto LABEL_436;
                }
                // goto LABEL_405;
                // label LABEL_425:
                NativeSupport.raw(a1);
                // label LABEL_426:
                Throw(v425);
                return;
            }
        }
        v83 = env;
        if (self.k == 0) {
            v429 = NativeSupport.raw(a1);
            // goto LABEL_398;
        }
        v84 = NativeSupport.raw(a1, self, self.k);
        if (NativeSupport.hasException()) {
            // goto LABEL_392;
        }
        if (v84 != 0) {
            return;
        }
        if (((int)(NativeSupport.raw(78969, v643))) == 0) {
            v543 = Object.lookup();
            return;
            v545 = new Class[3];
            v545[0] = MethodHandles.Lookup.class;
            v545[1] = String.class;
            v545[2] = MethodType.class;
            v552 = MethodType.methodType();
            return;
            v543.findStatic();
            v561 = new Class[2];
            v561[0] = Integer.TYPE;
            v561[1] = Long.TYPE;
            v568 = MethodType.methodType();
            v570 = new Object[3];
            v570[0] = v543;
            v570[1] = "g";
            v570[2] = v568;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v576 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 78969, v576);
        }
        v86 = new Object[2];
        v90 = Integer.valueOf();
        v86[0] = v90;
        v94 = Long.valueOf();
        v86[1] = v94;
        v98 = InternalUtil.invokeSpread();
        v100 = v98.intValue();
        self.k = v100;
        if (((int)(NativeSupport.raw(78970, v643))) == 0) {
            v592 = Object.lookup();
            return;
            v594 = new Class[3];
            v594[0] = MethodHandles.Lookup.class;
            v594[1] = String.class;
            v594[2] = MethodType.class;
            v601 = MethodType.methodType();
            return;
            v644 = v592.findStatic();
            v610 = new Class[2];
            v610[0] = Integer.TYPE;
            v610[1] = Long.TYPE;
            v617 = MethodType.methodType();
            v619 = new Object[3];
            v619[0] = v592;
            v619[1] = "g";
            v619[2] = v617;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v625 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 78970, v625);
        }
        v103 = new Object[2];
        v107 = Integer.valueOf();
        v103[0] = v107;
        v111 = Long.valueOf();
        v103[1] = v111;
        v115 = InternalUtil.invokeSpread();
        v117 = v115.intValue();
        self.T = v117;
        if (((int)(NativeSupport.raw(78971, v643))) == 0) {
            v121 = Object.lookup();
            return;
            v123 = new Class[3];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v129 = MethodType.methodType();
            return;
            v644 = v121.findStatic();
            v138 = new Class[2];
            v138[0] = Integer.TYPE;
            v138[1] = Long.TYPE;
            v145 = MethodType.methodType();
            v147 = new Object[3];
            v147[0] = v121;
            v147[1] = "g";
            v147[2] = v145;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v153 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 78971, v153);
        }
        v155 = new Object[2];
        v159 = Integer.valueOf();
        v155[0] = v159;
        v163 = Long.valueOf();
        v155[1] = v163;
        v167 = InternalUtil.invokeSpread();
        v169 = v167.intValue();
        self.I = v169;
        if (((int)(NativeSupport.raw(78972, v643))) == 0) {
            v173 = Object.lookup();
            return;
            v175 = new Class[3];
            v175[0] = MethodHandles.Lookup.class;
            v175[1] = String.class;
            v175[2] = MethodType.class;
            v181 = MethodType.methodType();
            return;
            v644 = v173.findStatic();
            v190 = new Class[2];
            v190[0] = Integer.TYPE;
            v190[1] = Long.TYPE;
            v197 = MethodType.methodType();
            v199 = new Object[3];
            v199[0] = v173;
            v199[1] = "g";
            v199[2] = v197;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v205 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 78972, v205);
        }
        v207 = new Object[2];
        v211 = Integer.valueOf();
        v207[0] = v211;
        v215 = Long.valueOf();
        v207[1] = v215;
        v219 = InternalUtil.invokeSpread();
        v221 = v219.intValue();
        self.E = v221;
        if (((int)(NativeSupport.raw(78973, v643))) == 0) {
            v225 = Object.lookup();
            return;
            v227 = new Class[3];
            v227[0] = MethodHandles.Lookup.class;
            v227[1] = String.class;
            v227[2] = MethodType.class;
            v233 = MethodType.methodType();
            return;
            v644 = v225.findStatic();
            v242 = new Class[2];
            v242[0] = Integer.TYPE;
            v242[1] = Long.TYPE;
            v249 = MethodType.methodType();
            v251 = new Object[3];
            v251[0] = v225;
            v251[1] = "g";
            v251[2] = v249;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v257 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 78973, v257);
        }
        v259 = new Object[2];
        v263 = Integer.valueOf();
        v259[0] = v263;
        v267 = Long.valueOf();
        v259[1] = v267;
        v271 = InternalUtil.invokeSpread();
        v273 = v271.intValue();
        self.B = v273;
        if (((int)(NativeSupport.raw(78974, v643))) == 0) {
            v277 = Object.lookup();
            return;
            v279 = new Class[3];
            v279[0] = MethodHandles.Lookup.class;
            v279[1] = String.class;
            v279[2] = MethodType.class;
            v286 = MethodType.methodType();
            return;
            v644 = v277.findStatic();
            v294 = new Class[2];
            v294[0] = Integer.TYPE;
            v294[1] = Long.TYPE;
            v304 = MethodType.methodType();
            v306 = new Object[3];
            v306[0] = v277;
            v306[1] = "t";
            v306[2] = v304;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v312 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 78974, v312);
        }
        v314 = new Object[2];
        v318 = Integer.valueOf();
        v314[0] = v318;
        v644 = v23 ^ 0x6C42291244112C6;
        v322 = Long.valueOf();
        v314[1] = v322;
        v326 = InternalUtil.invokeSpread();
        v328 = v326.longValue();
        self.C = v328;
        if (((int)(NativeSupport.raw(78975, v643))) == 0) {
            v332 = Object.lookup();
            return;
            v334 = new Class[3];
            v334[0] = MethodHandles.Lookup.class;
            v334[1] = String.class;
            v334[2] = MethodType.class;
            v341 = MethodType.methodType();
            return;
            v645 = v332.findStatic();
            v349 = new Class[2];
            v349[0] = Integer.TYPE;
            v349[1] = Long.TYPE;
            v359 = MethodType.methodType();
            v361 = new Object[3];
            v361[0] = v332;
            v361[1] = "t";
            v361[2] = v359;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v367 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 78975, v367);
        }
        v369 = new Object[2];
        v373 = Integer.valueOf();
        v369[0] = v373;
        v377 = Long.valueOf();
        v369[1] = v377;
        v381 = InternalUtil.invokeSpread();
        v383 = v381.longValue();
        self.u = v383;
        // label LABEL_23:
        if (((int)(NativeSupport.raw(78976, v643))) == 0) {
            v387 = Object.lookup();
            return;
            v389 = new Class[3];
            v389[0] = MethodHandles.Lookup.class;
            v389[1] = String.class;
            v389[2] = MethodType.class;
            v396 = MethodType.methodType();
            return;
            v387.findStatic();
            v404 = new Class[2];
            v404[0] = Integer.TYPE;
            v404[1] = Long.TYPE;
            v414 = MethodType.methodType();
            v416 = new Object[3];
            v416[0] = v387;
            v416[1] = "t";
            v416[2] = v414;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v422 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 78976, v422);
        }
        v30 = new Object[2];
        v34 = Integer.valueOf();
        v30[0] = v34;
        v38 = Long.valueOf();
        v30[1] = v38;
        v42 = InternalUtil.invokeSpread();
        v44 = v42.longValue();
        self.x = v44;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bcd2b00  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bcd2b10  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4FE0;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (KX.c == 0) {
            // goto LABEL_206;
        }
        v158 = KX.c.get(v9);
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
        if (KX.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= KX.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(KX.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(KX.b, v40, 2);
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
        if (KX.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = KX.d.get(v158);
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
            if (((int)(NativeSupport.raw(78977, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 78977, v119);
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
            if (((int)(NativeSupport.raw(78978, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 78978, v125);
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
                        if (((int)(NativeSupport.raw(78979, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x58004B002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 78979, v155);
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
            if (KX.class == 0) {
                // goto LABEL_185;
            }
            if (KX.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (KX.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, KX.class, KX.d);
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
        if (KX.c == 0) {
            // goto LABEL_206;
        }
        v158 = KX.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3bcd4df0  ((IJIIJ)I)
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

    // native EA: 0x46ef3bcd4ef0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = KX.a(v73);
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

    // native EA: 0x46ef3bcd5af0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (KX.class == 0) {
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
        if (((int)(NativeSupport.raw(78980, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 78980, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(78981, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 78981, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(78982, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 78982, v86);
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

    // native EA: 0x46ef3bcd6d60  ((IJ)J)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x49B9;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (KX.f == 0) {
            // goto LABEL_214;
        }
        v166 = KX.f.get(v9);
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
        if (KX.e == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= KX.e.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(KX.e, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(KX.e, v40, 2);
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
        if (KX.g == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = KX.g.get(v166);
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
            if (((int)(NativeSupport.raw(78983, v191))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 78983, v127);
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
            if (((int)(NativeSupport.raw(78984, v190))) != 0) {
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
                v130 = sub_46EF4360ED20(a1, 78984, v133);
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
                        if (((int)(NativeSupport.raw(78985, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x58004B002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 78985, v163);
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
            if (KX.class == 0) {
                // goto LABEL_193;
            }
            if (KX.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (KX.g == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, KX.class, KX.g);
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
        if (KX.f == 0) {
            // goto LABEL_214;
        }
        v166 = KX.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3bcd9240  ((IJJIJ)J)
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

    // native EA: 0x46ef3bcd9310  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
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
        v73 = KX.b(v73);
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

    // native EA: 0x46ef3bcd9f10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (KX.class == 0) {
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
        if (((int)(NativeSupport.raw(78986, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 78986, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(78987, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 78987, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(78988, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 78988, v86);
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

    // native EA: 0x46ef3bcdb180  ((JJ)I)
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
        if (KX.class == 0) {
            // goto LABEL_138;
        }
        if (KX.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (KX.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= KX.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (KX.i[0] != 0) {
            // goto LABEL_7;
        }
        if (KX.class == 0) {
            // goto LABEL_138;
        }
        if (KX.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (KX.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= KX.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((KX.h[0] != 0) && ((KX.h[0] instanceof String) != 0)) {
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
                    v62 = ((-43) + ((v5 >> 35) & 0x7F)) + ((((-43) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = KX.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (KX.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = KX.h[0].toCharArray();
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
                        if (KX.class == 0) {
                            break;
                        }
                        if (KX.i == 0) {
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
                        if (KX.i == 0) {
                            // goto LABEL_135;
                        }
                        KX.i[(int)v6] = v50;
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

    // native EA: 0x46ef3bcdc040  (()V)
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
            long v140;
            long v141;
            long v142;
            long v143;
            Object[] v184 = new Object[3];
            Object[] v186 = new Object[5];
            Object[] v189 = new Object[5];
            Object[] v192 = new Object[5];
            Object[] v195 = new Object[8];
            Object[] v198 = new Object[4];
            Object[] v199 = new Object[6];
            Object[] v200 = new Object[6];
            Object[] v201 = new Object[6];
            Object[] v202 = new Object[6];
            Object[] v203 = new Object[6];
            Object[] v204 = new Object[6];
            Object[] v205 = new Object[6];
            Object[] v206 = new Object[13];

        if (((int)(NativeSupport.raw(78989, v143))) != 0) {
            if (KX.h == 0) {
                // goto LABEL_72;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x790020007C0055);
            v143 = v31.intern();
            v33 = NewGlobalRef(v143);
            v143 = sub_46EF4360ED20(env, 78989, v33);
            if (KX.h == 0) {
                // goto LABEL_72;
            }
        }
        KX.h[0] = v143;
        if (((int)(NativeSupport.raw(78990, v142))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x9000E00210021);
            v142 = v35.intern();
            v37 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(env, 78990, v37);
        }
        KX.h[1] = v142;
        if (((int)(NativeSupport.raw(78991, v141))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x75004E00030070);
            v141 = v38.intern();
            v40 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(env, 78991, v40);
        }
        KX.h[2] = v141;
        if (((int)(NativeSupport.raw(78992, v140))) != 0) {
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(&7602243);
            v140 = v41.intern();
            v43 = NewGlobalRef(v140);
            v140 = sub_46EF4360ED20(env, 78992, v43);
        }
        KX.h[3] = v140;
        if (((int)(NativeSupport.raw(78993, v139))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x46006000380010);
            v139 = v44.intern();
            v46 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 78993, v46);
        }
        KX.h[4] = v139;
        if (((int)(NativeSupport.raw(78994, v138))) != 0) {
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0x22000E0030007E);
            v138 = v47.intern();
            v49 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 78994, v49);
        }
        KX.h[5] = v138;
        if (((int)(NativeSupport.raw(78995, v137))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&0x47000D0028007E);
            v137 = v50.intern();
            v52 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 78995, v52);
        }
        KX.h[6] = v137;
        if (((int)(NativeSupport.raw(78996, v136))) != 0) {
        } else {
            __rdtsc();
            v53 = NativeSupport.newString(&0x12007C003B007A);
            v136 = v53.intern();
            v55 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 78996, v55);
        }
        KX.h[7] = v136;
        if (((int)(NativeSupport.raw(78997, v135))) != 0) {
        } else {
            __rdtsc();
            v56 = NativeSupport.newString(&0x64007C001E0019);
            v135 = v56.intern();
            v58 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 78997, v58);
        }
        KX.h[8] = v135;
        if (((int)(NativeSupport.raw(78998, v134))) != 0) {
        } else {
            __rdtsc();
            v59 = NativeSupport.newString(&0x6B005C003D0002);
            v134 = v59.intern();
            v61 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 78998, v61);
        }
        KX.h[9] = v134;
        if (((int)(NativeSupport.raw(78999, v133))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v62 = NativeSupport.newString(&0x31006100540029);
            v133 = v62.intern();
            v64 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 78999, v64);
        }
        KX.h[10] = v133;
        KX.h[11] = Void.TYPE;
        if (((int)(NativeSupport.raw(79000, v132))) != 0) {
            if (KX.i != 0) {
                // goto LABEL_47;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v65 = NativeSupport.newString(stack);
            v132 = v65.intern();
            v67 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 79000, v67);
            if (KX.i != 0) {
                // label LABEL_47:
                KX.i[11] = v132;
                if (((int)(NativeSupport.raw(79001, v131))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(&0x4E00150043003D);
                    v131 = v68.intern();
                    v70 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 79001, v70);
                }
                KX.h[12] = v131;
                if (((int)(NativeSupport.raw(79002, v130))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(stack);
                    v130 = v71.intern();
                    v73 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 79002, v73);
                }
                KX.h[13] = v130;
                if (((int)(NativeSupport.raw(79003, v129))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v74 = NativeSupport.newString(stack);
                    v129 = v74.intern();
                    v76 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 79003, v76);
                }
                KX.h[14] = v129;
                if (((int)(NativeSupport.raw(79004, v128))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v77 = NativeSupport.newString(stack);
                    v128 = v77.intern();
                    v79 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 79004, v79);
                }
                KX.h[15] = v128;
                if (((int)(NativeSupport.raw(79005, v127))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v127 = v80.intern();
                    v82 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 79005, v82);
                }
                KX.h[16] = v127;
                if (((int)(NativeSupport.raw(79006, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v126 = v83.intern();
                    v85 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 79006, v85);
                }
                KX.h[17] = v126;
                if (((int)(NativeSupport.raw(79007, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v86 = NativeSupport.newString(stack);
                    v125 = v86.intern();
                    v88 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 79007, v88);
                }
                KX.h[18] = v125;
                if (((int)(NativeSupport.raw(79008, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v90 = NativeSupport.newString(stack);
                    v124 = v90.intern();
                    v92 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 79008, v92);
                }
                KX.h[19] = v124;
                if (((int)(NativeSupport.raw(79009, v123))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v94 = NativeSupport.newString(stack);
                    v123 = v94.intern();
                    v96 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 79009, v96);
                }
                KX.h[20] = v123;
                if (((int)(NativeSupport.raw(79010, v122))) != 0) {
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
                    v122 = v98.intern();
                    v100 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 79010, v100);
                }
                KX.h[21] = v122;
                if (((int)(NativeSupport.raw(79011, v121))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v102 = NativeSupport.newString(stack);
                    v121 = v102.intern();
                    v104 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 79011, v104);
                }
                KX.h[22] = v121;
                if (((int)(NativeSupport.raw(79012, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v106 = NativeSupport.newString(stack);
                    v120 = v106.intern();
                    v108 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 79012, v108);
                }
                KX.h[23] = v120;
                if (((int)(NativeSupport.raw(79013, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v110 = NativeSupport.newString(stack);
                    v119 = v110.intern();
                    v112 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 79013, v112);
                }
                KX.h[24] = v119;
                if (((int)(NativeSupport.raw(79014, v118))) != 0) {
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
                    v118 = v114.intern();
                    v116 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 79014, v116);
                }
                KX.h[25] = v118;
                return;
            }
        }
        // label LABEL_72:
    }

    // native EA: 0x46ef3bcde890  ((JJ)Ljava/lang/Class;)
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

        v53 = KX.a(arg0);
        v54 = v53;
        if (KX.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= KX.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((KX.h[0] == 0) || (v15 = KX.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((KX.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (KX.class == 0) {
            // goto LABEL_41;
        }
        if (KX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (KX.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, KX.class, KX.i);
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
        if (KX.class == 0) {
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
        if (KX.class == 0) {
            // goto LABEL_41;
        }
        if (KX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, KX.class, KX.h);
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

    // native EA: 0x46ef3bcdf070  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bcdf4f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (KX.class == 0) {
            // goto LABEL_4;
        }
        if (KX.a == 0) {
            // goto LABEL_4;
        }
        v30 = KX.a(arg0);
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
                if (KX.class == 0) {
                    // goto LABEL_4;
                }
                if (KX.b == 0) {
                    // goto LABEL_4;
                }
                v30 = KX.b(v30);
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

    // native EA: 0x46ef3bcdf8d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (KX.class == 0) {
            // goto LABEL_4;
        }
        if (KX.a == 0) {
            // goto LABEL_4;
        }
        v150 = KX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (KX.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (KX.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= KX.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (KX.h[0] != 0) {
            v16 = KX.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (KX.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (KX.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < KX.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (KX.i[0] != 0) {
                        v150 = KX.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (KX.i[0] != 0) {
                            v150 = KX.i[0].substring(v151);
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
                            if (KX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (KX.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = KX.b(v150);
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
                            if (KX.i[0] != 0) {
                                v150 = KX.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (KX.i[0] != 0) {
                                    v150 = KX.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (KX.i[0] != 0) {
                                        v150 = KX.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = KX.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (KX.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = KX.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (KX.h == 0) {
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
                                                if (KX.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                KX.h[(int)v151] = v124;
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
                                                        if (KX.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (KX.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = KX.b(v150);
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
                                            if (KX.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = KX.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(79015, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 79015, v94);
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
                                                if (((int)(NativeSupport.raw(79016, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 79016, v148);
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
                                            if (KX.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = KX.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = KX.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (KX.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (KX.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = KX.b(&0x36EDD1DC1CEA0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = KX.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (KX.class == 0) {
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
        v108 = KX.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (KX.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = KX.h[0].getKey();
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

    // native EA: 0x46ef3bce18b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bce2030  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (KX.class == 0) {
            // goto LABEL_4;
        }
        if (KX.a == 0) {
            // goto LABEL_4;
        }
        v37 = KX.a(arg0);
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
                if (KX.class == 0) {
                    // goto LABEL_4;
                }
                if (KX.b == 0) {
                    // goto LABEL_4;
                }
                v37 = KX.b(v37);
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

    // native EA: 0x46ef3bce2490  ((JJ)Ljava/lang/reflect/Method;)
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

        if (KX.class == 0) {
            // goto LABEL_4;
        }
        if (KX.a == 0) {
            // goto LABEL_4;
        }
        v315 = KX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (KX.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (KX.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= KX.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((KX.h[0] == 0) || (v16 = KX.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = KX.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (KX.h[0] != 0) {
                v315 = KX.h[0].getKey();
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
        if (KX.class == 0) {
            // goto LABEL_4;
        }
        if (KX.b == 0) {
            // goto LABEL_4;
        }
        v315 = KX.b(v315);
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
                if (KX.class == 0) {
                    // goto LABEL_4;
                }
                if (KX.b == 0) {
                    // goto LABEL_4;
                }
                v315 = KX.b(v315);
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
        if (KX.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (KX.a == 0) {
                // goto LABEL_4;
            }
            v315 = KX.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(79017, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 79017, v105);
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
                v315 = KX.b(&0x36EDD1DC1CEA0);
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
                            if (KX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (KX.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = KX.b(v315);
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
                        if (KX.h == 0) {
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
                        if (KX.h == 0) {
                            // goto LABEL_289;
                        }
                        KX.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(79018, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 79018, v172);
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
                        if (((int)(NativeSupport.raw(79019, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 79019, v197);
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
                        if (KX.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = KX.h[0].getName();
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
                        if (KX.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = KX.h[0].getName();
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
                                if (((int)(NativeSupport.raw(79020, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 79020, v223);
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
                        if (KX.class == 0) {
                            // goto LABEL_4;
                        }
                        if (KX.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = KX.b(&0x36EDD1DC1CEA0);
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
            if (KX.class == 0) {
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

    // native EA: 0x46ef3bce59b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 170)) > 0x32) || (, !(_bittest64(&0x4000100000001, (int)(v139 + 86))))) {
            if (((int)v139) != 77) {
                if (KX.class == 0) {
                    // goto LABEL_19;
                }
                if (KX.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (KX.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, KX.class, KX.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (KX.h == 0) {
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
                v139 = NativeSupport.raw(a1, KX.class, KX.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (KX.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, KX.class, KX.a, arg4);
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
                                    if (v139 == 121) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 118) {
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
        if (KX.class == 0) {
            // goto LABEL_19;
        }
        if (KX.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, KX.class, KX.c, arg4);
        v20 = env;
        if (KX.h == 0) {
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
        v139 = NativeSupport.raw(a1, KX.class, KX.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (KX.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, KX.class, KX.a, arg4);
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
                            case 220:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 170:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 77:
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
        if (((int)(NativeSupport.raw(79021, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 79021, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(79022, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 79022, v111);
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
        if (((int)(NativeSupport.raw(79023, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 79023, v114);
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

    // native EA: 0x46ef3bce77c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = KX.a(arg0);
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

    // native EA: 0x46ef3bce7e40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (KX.class == 0) {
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
        if (KX.class == 0) {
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
        if (((int)(NativeSupport.raw(79024, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 79024, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(79025, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 79025, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(79026, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 79026, v79);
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
            super.<init>(v86, KX.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bce8ff0  (()V)
    // lift confidence: low
    private static void _51e8f892c8f2550b5fc73ac2b89d230c() {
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
            int v76;
            long v79;
            long v80;
            long v82;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            int v106;
            int v108;
            long v110;
            int v111;
            long v113;
            int v114;
            long v116;
            int v117;
            long v119;
            int v120;
            int v122;
            int v126;
            long v127;
            int v128;
            long v129;
            int v130;
            long v131;
            int v132;
            long v133;
            int v134;
            long v135;
            int v136;
            long v137;
            int v138;
            long v139;
            int v140;
            long v141;
            int v142;
            int v148;
            int v153;
            long v159;
            long v166;
            long v171;
            long v172;
            long v174;
            long v179;
            long v180;
            long v182;
            long v186;
            long v189;
            int v190;
            int v199;
            long v210;
            long v215;
            long v217;
            long v218;
            long v220;
            int v228;
            long v232;
            long v233;
            long v235;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            int v269;
            int v271;
            long v273;
            int v274;
            long v276;
            int v277;
            long v279;
            int v280;
            long v282;
            int v283;
            int v285;
            int v289;
            long v290;
            int v291;
            long v292;
            int v293;
            long v294;
            int v295;
            long v296;
            int v297;
            long v298;
            int v299;
            long v300;
            int v301;
            long v302;
            int v303;
            long v304;
            int v305;
            long v318;
            int v327;
            long v328;
            long v330;
            int v331;
            long v333;
            long v334;
            long v336;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            int v360;
            long v372;
            long v378;
            long v380;
            long v387;
            long v395;
            long v405;
            long v407;
            long v413;
            long v415;
            long v419;
            long v423;
            long v427;
            long v433;
            long v435;
            long v442;
            long v450;
            long v460;
            long v462;
            long v468;
            long v470;
            long v474;
            long v478;
            long v482;
            long v491;
            long v492;
            long v493;
            long v494;
            long v498;
            long v499;
            long v501;
            long v502;
            long v503;
            long v504;
            long v525;
            long v526;
            int v527;
            long v529;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            long v535;
            long v536;
            long v537;
            long v538;
            int v602;
            int v610;
            Object[] v611 = new Object[2];
            Object[] v613 = new Object[2];
            Object[] v615 = new Object[2];
            Object[] v617 = new Object[4];
            Object[] v619 = new Object[4];
            Object[] v621 = new Object[4];
            Object[] v622 = new Object[4];
            Object[] v623 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v491 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v491 == 0) {
            // goto LABEL_482;
        }
        v491 = v491.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.li == 0) {
            // goto LABEL_4;
        }
        v491 = odd.li(v491);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (KX.class == 0) {
            // goto LABEL_4;
        }
        if (KX.a == 0) {
            // goto LABEL_4;
        }
        KX.a = v491;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v491 = 26;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v491 = new Object[(int)v491];
        if (v491 == 0) {
            // goto LABEL_4;
        }
        if (KX.h == 0) {
            // goto LABEL_4;
        }
        KX.h = v491;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v491 = 26;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v491 = new String[(int)v491];
        if (v491 == 0) {
            // goto LABEL_4;
        }
        if (KX.i == 0) {
            // goto LABEL_4;
        }
        KX.i = v491;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (KX.a == 0) {
            // goto LABEL_4;
        }
        KX.a();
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
        v493.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_482;
        }
        super.<init>(v493);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (KX.class == 0) {
            // goto LABEL_4;
        }
        if (KX.d == 0) {
            // goto LABEL_4;
        }
        KX.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (KX.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = KX.a ^ 0x1B6369F1D054;
        if (((int)(NativeSupport.raw(79027, v538))) != 0) {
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
            v538 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v538);
            v30 = sub_46EF4360ED20(env, 79027, v49);
        }
        v491 = Cipher.getInstance(v30);
        v492 = (int)(((int)(v491 >>> 32)) >>> 32);
        v492 = 2;
        if (((int)(NativeSupport.raw(79028, v537))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v537 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v537);
            v35 = sub_46EF4360ED20(env, 79028, v52);
        }
        v493.m256i_i64[0] = v35;
        v493.m256i_i64[0] = SecretKeyFactory.getInstance(v493);
        v493.m256i_i32[2] = 8;
        v39 = new byte[8];
        v493.m256i_i64[1] = v39;
        if (v39 != 0) {
            v493.m256i_i64[2] = v39;
            v493.m256i_i32[6] = 0;
            v503 = HIBYTE(KX.a);
            v502 = SHIBYTE(KX.a);
            v494 = (int)(SHIBYTE(KX.a));
            if ((v493.m256i_i32[6] >= v39.length) || (v493.m256i_i32[6] < 0)) {
                // label LABEL_378:
                // goto LABEL_483;
            }
            NativeSupport.setByteArrayRegion(v39, v493.m256i_u32[6], 1, v494);
            while (1) {
                v493.m256i_i64[2] = v493.m256i_i64[1];
                v493.m256i_i32[6] = 1;
                v494 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v493.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v493.m256i_i64[1].length;
                if ((v493.m256i_i32[6] >= v57) || (v493.m256i_i32[6] < 0)) {
                    // goto LABEL_378;
                }
                NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v494);
                if (0 >= 0xFF) {
                    v610 = *v493.m256i_i8;
                    *v493.m256i_i8 = v610;
                } else {
                    v54 = 0 + 1;
                }
                v493.m256i_i32[4] = ++v44;
                v493.m256i_i32[6] = 8;
                if (8 == 64) {
                    v493.m256i_i64[2] = new DESKeySpec();
                    if (v493.m256i_i64[2] != 0) {
                        *(v493.m256i_u64[2]) = *(v493.m256i_u64[1]);
                        v493.m256i_i64[1] = v493.m256i_i64[3];
                        v493.m256i_i64[2] = v493.m256i_i64[3];
                        v493.m256i_i64[3] = v493.m256i_i64[2];
                        if (v493.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v493.m256i_u64[3]);
                        if (v493.m256i_i64[0] == 0) {
                            break;
                        }
                        v493.m256i_i64[0] = v493.m256i_i64[0].generateSecret(v493.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v493.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v493.m256i_i64[2] = v64;
                            v493.m256i_i32[6] = 8;
                            v493.m256i_i64[3] = new byte[8];
                            if (v493.m256i_i64[3] != 0) {
                                if (v493.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v493.m256i_u64[3]);
                                if (v491 == 0) {
                                    break;
                                }
                                v491.init(v492);
                                v491 = 2;
                                v69 = new long[2];
                                if (v69 != 0) {
                                    v491 = 0;
                                    if (((int)(NativeSupport.raw(79029, v536))) != 0) {
                                    } else {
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
                                        v536 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v536);
                                        v71 = sub_46EF4360ED20(env, 79029, v74);
                                    }
                                    v491 = sub_46EF4360F510(env, v71);
                                    v492 = 0;
                                    v493.m256i_i32[0] = 8;
                                    while (1) {
                                        v499 = 0;
                                        v498 = v54;
                                        v501 = 8;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_482;
                                        }
                                        v491 = v71.substring(v492);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(79030, v535))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v80 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v535 = v80.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v82 = NewGlobalRef(v535);
                                            v79 = sub_46EF4360ED20(env, 79030, v82);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v491 == 0) {
                                            // goto LABEL_482;
                                        }
                                        v491 = v491.getBytes(v79);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v492 = v499;
                                        v493.m256i_i64[0] = v491;
                                        v493.m256i_i32[2] = 0;
                                        if (v491 == 0) {
                                            // goto LABEL_482;
                                        }
                                        if (v493.m256i_i32[2] >= v491.length) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[2] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v86 = GetPrimitiveArrayCritical(v491, 0);
                                        v493.m256i_i32[0] = *(v86 + v493.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v491, v86, 2);
                                        v493.m256i_i64[0] = ((long)v493.m256i_u32[0]) << 56;
                                        v493.m256i_i64[1] = v491;
                                        v493.m256i_i32[4] = 1;
                                        if (v493.m256i_i32[4] >= v491.length) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[4] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v88 = GetPrimitiveArrayCritical(v491, 0);
                                        v493.m256i_i32[2] = *(v88 + v493.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v491, v88, 2);
                                        v493.m256i_i64[2] = 2;
                                        v493.m256i_i64[0] = ((long)v493.m256i_u8[8]) << 48;
                                        v493.m256i_i64[1] = v491;
                                        if (v493.m256i_i32[4] >= v491.length) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[4] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v491, 0);
                                        v493.m256i_i32[2] = *(v90 + v493.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v491, v90, 2);
                                        v493.m256i_i64[2] = 3;
                                        v493.m256i_i64[0] = ((long)v493.m256i_u8[8]) << 40;
                                        v493.m256i_i64[1] = v491;
                                        if (v493.m256i_i32[4] >= v491.length) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[4] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v491, 0);
                                        v493.m256i_i32[2] = *(v92 + v493.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v491, v92, 2);
                                        v493.m256i_i64[2] = 4;
                                        v493.m256i_i64[0] = ((long)v493.m256i_u8[8]) << 32;
                                        v493.m256i_i64[1] = v491;
                                        if (v493.m256i_i32[4] >= v491.length) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[4] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v491, 0);
                                        v493.m256i_i32[2] = *(v94 + v493.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v491, v94, 2);
                                        v493.m256i_i64[2] = 5;
                                        v493.m256i_i64[0] = (int)(v493.m256i_i32[2] << 24);
                                        v493.m256i_i64[1] = v491;
                                        if (v493.m256i_i32[4] >= v491.length) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[4] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v491, 0);
                                        v493.m256i_i32[2] = *(v96 + v493.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v491, v96, 2);
                                        v493.m256i_i64[2] = 6;
                                        v493.m256i_i64[0] = v493.m256i_u8[8] << 16;
                                        v493.m256i_i64[1] = v491;
                                        if (v493.m256i_i32[4] >= v491.length) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[4] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v491, 0);
                                        v493.m256i_i32[2] = *(v98 + v493.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v491, v98, 2);
                                        v493.m256i_i64[2] = 7;
                                        v493.m256i_i64[0] = (int)(v493.m256i_i16[4] << 8);
                                        v493.m256i_i64[1] = v491;
                                        if ((v493.m256i_i32[4] >= v491.length) || (v493.m256i_i32[4] < 0)) {
                                            // goto LABEL_378;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v491, 0);
                                        v493.m256i_i32[2] = *(v100 + v493.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v491, v100, 2);
                                        v493.m256i_i64[0] = v493.m256i_u8[8];
                                        v493.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v493.m256i_u64[1]) = *v493.m256i_i8;
                                        v493.m256i_i64[0] = v493.m256i_i64[2];
                                        v493.m256i_i32[2] = 8;
                                        v102 = new byte[8];
                                        v493.m256i_i64[1] = v102;
                                        if (v102 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v493.m256i_i64[2] = v102;
                                        v493.m256i_i32[6] = 0;
                                        v494 = (int)(SHIBYTE(v493.m256i_u64[1]));
                                        if (v493.m256i_i32[6] >= v102.length) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        NativeSupport.setByteArrayRegion(v102, v493.m256i_u32[6], 1, v494);
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v493.m256i_i32[6] = 1;
                                        v494 = (int)(SBYTE6(v493.m256i_u64[1]));
                                        v106 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[6] >= v106) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v494);
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v493.m256i_i32[6] = 2;
                                        v494 = (int)(SBYTE5(v493.m256i_u64[1]));
                                        v108 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[6] >= v108) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v494);
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v493.m256i_i32[6] = 3;
                                        v110 = (int)(v493.m256i_u64[1] >>> 32);
                                        v110 = SBYTE4(v493.m256i_u64[1]);
                                        v111 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[6] >= v111) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v110);
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v493.m256i_i32[6] = 4;
                                        v113 = v493.m256i_u64[1] >> 24;
                                        v113 = SBYTE3(v493.m256i_u64[1]);
                                        v114 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[6] >= v114) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v113);
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v493.m256i_i32[6] = 5;
                                        v116 = v493.m256i_u64[1] >> 16;
                                        v116 = SBYTE2(v493.m256i_u64[1]);
                                        v117 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[6] >= v117) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v116);
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v493.m256i_i32[6] = 6;
                                        v119 = v493.m256i_u64[1] >> 8;
                                        v119 = SBYTE1(v493.m256i_u64[1]);
                                        v120 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[6] >= v120) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v119);
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v493.m256i_i32[6] = 7;
                                        v494 = (int)(((int)(v493.m256i_u64[1] >>> 32)) >>> 32);
                                        v494 = (byte)v493.m256i_u64[1];
                                        v122 = v493.m256i_i64[1].length;
                                        if ((v493.m256i_i32[6] >= v122) || (v493.m256i_i32[6] < 0)) {
                                            // goto LABEL_378;
                                        }
                                        NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v494);
                                        v493.m256i_i64[1] = v491;
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v493.m256i_i64[1] == 0) {
                                            // goto LABEL_482;
                                        }
                                        v493.m256i_i64[1] = v493.m256i_i64[1].doFinal(v493.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v493.m256i_i32[4] = 0;
                                        if (v493.m256i_i64[1] == 0) {
                                            // goto LABEL_482;
                                        }
                                        v126 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[4] >= v126) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[4] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v127 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                        v493.m256i_i32[2] = *(v127 + v493.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v127, 2);
                                        v493.m256i_i64[1] = ((long)v493.m256i_u32[2]) << 56;
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v493.m256i_i32[6] = 1;
                                        v128 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[6] >= v128) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v129 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                        v493.m256i_i32[4] = *(v129 + v493.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v129, 2);
                                        v493.m256i_i64[3] = 2;
                                        v493.m256i_i64[1] = ((long)v493.m256i_u8[16]) << 48;
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v130 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[6] >= v130) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                        v493.m256i_i32[4] = *(v131 + v493.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v131, 2);
                                        v493.m256i_i64[3] = 3;
                                        v493.m256i_i64[1] = ((long)v493.m256i_u8[16]) << 40;
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v132 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[6] >= v132) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                        v493.m256i_i32[4] = *(v133 + v493.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v133, 2);
                                        v493.m256i_i64[3] = 4;
                                        v493.m256i_i64[1] = ((long)v493.m256i_u8[16]) << 32;
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v134 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[6] >= v134) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                        v493.m256i_i32[4] = *(v135 + v493.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v135, 2);
                                        v493.m256i_i64[3] = 5;
                                        v493.m256i_i64[1] = (int)(v493.m256i_i32[4] << 24);
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v136 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[6] >= v136) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                        v493.m256i_i32[4] = *(v137 + v493.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v137, 2);
                                        v493.m256i_i64[3] = 6;
                                        v493.m256i_i64[1] = v493.m256i_u8[16] << 16;
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v138 = v493.m256i_i64[1].length;
                                        if (v493.m256i_i32[6] >= v138) {
                                            // goto LABEL_378;
                                        }
                                        if (v493.m256i_i32[6] < 0) {
                                            // goto LABEL_378;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                        v493.m256i_i32[4] = *(v139 + v493.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v139, 2);
                                        v493.m256i_i64[3] = 7;
                                        v493.m256i_i64[1] = (int)(v493.m256i_i16[8] << 8);
                                        v493.m256i_i64[2] = v493.m256i_i64[1];
                                        v140 = v493.m256i_i64[1].length;
                                        if ((v493.m256i_i32[6] >= v140) || (v493.m256i_i32[6] < 0)) {
                                            // goto LABEL_378;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                        v493.m256i_i32[4] = *(v141 + v493.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v141, 2);
                                        v493.m256i_i64[3] = 255;
                                        v493.m256i_i64[1] = v493.m256i_u8[16];
                                        *(v493.m256i_u64[1]) = *v493.m256i_i8;
                                        v493.m256i_i64[0] = v493.m256i_i64[2];
                                        v142 = v498 + 1;
                                        if (((int)(v498 + 1)) < 0x100) {
        }
                                        if (v69 == 0) {
                                            // goto LABEL_482;
                                        }
                                        if ((((int)v492) >= v69.length) || (((int)v492) < 0)) {
                                            // goto LABEL_378;
                                        }
                                        SetLongArrayRegion(v69, (int)v492, 1, v493.m256i_i64[0]);
                                        v491 = v501;
                                        v492 = v491;
                                        if (((int)v501) >= v491) {
                                            if (KX.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (KX.b == 0) {
                                                // goto LABEL_4;
                                            }
                                            KX.b = v69;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v159 = new ConcurrentHashMap();
                                            if (v159 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v159 == 0) {
                                                // goto LABEL_482;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (KX.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (KX.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            KX.c = v159;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v166 = new HashMap();
                                            if (v166 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v493.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v166 == 0) {
                                                // goto LABEL_482;
                                            }
                                            super.<init>(v493);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (KX.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (KX.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            KX.g = v166;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(79031, v534))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v172 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v534 = v172.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v174 = NewGlobalRef(v534);
                                                v171 = sub_46EF4360ED20(env, 79031, v174);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v491 = Cipher.getInstance(v171);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v492 = (int)(((int)(v491 >>> 32)) >>> 32);
                                            v492 = 2;
                                            if (((int)(NativeSupport.raw(79032, v533))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v180 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v533 = v180.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v182 = NewGlobalRef(v533);
                                                v179 = sub_46EF4360ED20(env, 79032, v182);
                                            }
                                            v493.m256i_i64[0] = v179;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v493.m256i_i64[0] = SecretKeyFactory.getInstance(v493);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v493.m256i_i32[2] = 8;
                                            v186 = new byte[8];
                                            v493.m256i_i64[1] = v186;
                                            if (v186 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v493.m256i_i64[2] = v186;
                                            v493.m256i_i32[6] = 0;
                                            v494 = __PAIR64__((int)(v503 >>> 32), v502);
                                            if ((v493.m256i_i32[6] >= v186.length) || (v493.m256i_i32[6] < 0)) {
                                                // goto LABEL_378;
                                            }
                                            NativeSupport.setByteArrayRegion(v186, v493.m256i_u32[6], 1, v494);
                                            while (1) {
                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                v499 = 1;
                                                v493.m256i_i32[6] = 1;
                                                v494 = (int)((byte)(((long)(v29 << 8)) >> 56));
                                                if (v493.m256i_i64[1] == 0) {
                                                    // goto LABEL_482;
                                                }
                                                v199 = v493.m256i_i64[1].length;
                                                if ((v493.m256i_i32[6] >= v199) || (v493.m256i_i32[6] < 0)) {
                                                    // goto LABEL_378;
                                                }
                                                NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v494);
                                                if (((int)(++v148)) >= 0x100) {
                                                    v602 = *v493.m256i_i8;
                                                    *v493.m256i_i8 = v602;
        }
                                                v190 = v499 + 1;
                                                v493.m256i_i32[4] = v499 + 1;
                                                v493.m256i_i32[6] = 8;
                                                v189 = 8 + 8;
                                                v499 = 0;
                                                if (v189 == 64) {
                                                    if (DESKeySpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v493.m256i_i64[2] = new DESKeySpec();
                                                    if (v493.m256i_i64[2] == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    *(v493.m256i_u64[2]) = *(v493.m256i_u64[1]);
                                                    v493.m256i_i64[1] = v493.m256i_i64[3];
                                                    v493.m256i_i64[2] = v493.m256i_i64[3];
                                                    v493.m256i_i64[3] = v493.m256i_i64[2];
                                                    if (self. >= init>) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v493.m256i_i64[2] == 0) {
                                                        // goto LABEL_482;
                                                    }
                                                    super.<init>(v493.m256i_u64[3]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (SecretKeyFactory.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.generateSecret == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v493.m256i_i64[0] == 0) {
                                                        // goto LABEL_482;
                                                    }
                                                    v493.m256i_i64[0] = v493.m256i_i64[0].generateSecret(v493.m256i_u64[1]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (IvParameterSpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v210 = new IvParameterSpec();
                                                    v493.m256i_i64[1] = v210;
                                                    if (v210 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v493.m256i_i64[2] = v210;
                                                    v493.m256i_i32[6] = 8;
                                                    v493.m256i_i64[3] = new byte[8];
                                                    if (v493.m256i_i64[3] == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (IvParameterSpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self. >= init>) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v493.m256i_i64[2] == 0) {
                                                        // goto LABEL_482;
                                                    }
                                                    super.<init>(v493.m256i_u64[3]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Cipher.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.init == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v491 == 0) {
                                                        // goto LABEL_482;
                                                    }
                                                    v491.init(v492);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v491 = 5;
                                                    v215 = new long[5];
                                                    if (v215 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v491 = 0;
                                                    if (((int)(NativeSupport.raw(79033, v532))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v218 = NativeSupport.newString(stack);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v532 = v218.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v220 = NewGlobalRef(v532);
                                                        v217 = sub_46EF4360ED20(env, 79033, v220);
                                                    }
                                                    v491 = sub_46EF4360F510(env, v217);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v492 = 0;
                                                    v493.m256i_i32[0] = 8;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    // label LABEL_252:
                                                    v503 = v491;
                                                    if (self.substring == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v217 == 0) {
                                                        // goto LABEL_482;
                                                    }
                                                    v491 = v217.substring(v492);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (((int)(NativeSupport.raw(79034, v531))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v233 = NativeSupport.newString(stack);
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v531 = v233.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v235 = NewGlobalRef(v531);
                                                        v232 = sub_46EF4360ED20(env, 79034, v235);
                                                    }
                                                    if (self.getBytes == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v491 != 0) {
                                                        v491 = v491.getBytes(v232);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v492 = 0;
                                                        v493.m256i_i64[0] = v491;
                                                        v493.m256i_i32[2] = 0;
                                                        if (v491 != 0) {
                                                            if ((v493.m256i_i32[2] < v491.length) && (v493.m256i_i32[2] >= 0)) {
                                                                v239 = GetPrimitiveArrayCritical(v491, 0);
                                                                v493.m256i_i32[0] = *(v239 + v493.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v491, v239, 2);
                                                                v493.m256i_i64[0] = ((long)v493.m256i_u32[0]) << 56;
                                                                v493.m256i_i64[1] = v491;
                                                                v493.m256i_i32[4] = 1;
                                                                if ((v493.m256i_i32[4] < v491.length) && (v493.m256i_i32[4] >= 0)) {
                                                                    v241 = GetPrimitiveArrayCritical(v491, 0);
                                                                    v493.m256i_i32[2] = *(v241 + v493.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v491, v241, 2);
                                                                    v493.m256i_i64[2] = 2;
                                                                    v493.m256i_i64[0] = ((long)v493.m256i_u8[8]) << 48;
                                                                    v493.m256i_i64[1] = v491;
                                                                    if ((v493.m256i_i32[4] < v491.length) && (v493.m256i_i32[4] >= 0)) {
                                                                        v243 = GetPrimitiveArrayCritical(v491, 0);
                                                                        v493.m256i_i32[2] = *(v243 + v493.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v491, v243, 2);
                                                                        v493.m256i_i64[2] = 3;
                                                                        v493.m256i_i64[0] = ((long)v493.m256i_u8[8]) << 40;
                                                                        v493.m256i_i64[1] = v491;
                                                                        if ((v493.m256i_i32[4] < v491.length) && (v493.m256i_i32[4] >= 0)) {
                                                                            v245 = GetPrimitiveArrayCritical(v491, 0);
                                                                            v493.m256i_i32[2] = *(v245 + v493.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v491, v245, 2);
                                                                            v493.m256i_i64[2] = 4;
                                                                            v493.m256i_i64[0] = ((long)v493.m256i_u8[8]) << 32;
                                                                            v493.m256i_i64[1] = v491;
                                                                            if ((v493.m256i_i32[4] < v491.length) && (v493.m256i_i32[4] >= 0)) {
                                                                                v247 = GetPrimitiveArrayCritical(v491, 0);
                                                                                v493.m256i_i32[2] = *(v247 + v493.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v491, v247, 2);
                                                                                v493.m256i_i64[2] = 5;
                                                                                v493.m256i_i64[0] = (int)(v493.m256i_i32[2] << 24);
                                                                                v493.m256i_i64[1] = v491;
                                                                                if ((v493.m256i_i32[4] < v491.length) && (v493.m256i_i32[4] >= 0)) {
                                                                                    v249 = GetPrimitiveArrayCritical(v491, 0);
                                                                                    v493.m256i_i32[2] = *(v249 + v493.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v491, v249, 2);
                                                                                    v493.m256i_i64[2] = 6;
                                                                                    v493.m256i_i64[0] = v493.m256i_u8[8] << 16;
                                                                                    v493.m256i_i64[1] = v491;
                                                                                    if ((v493.m256i_i32[4] < v491.length) && (v493.m256i_i32[4] >= 0)) {
                                                                                        v251 = GetPrimitiveArrayCritical(v491, 0);
                                                                                        v493.m256i_i32[2] = *(v251 + v493.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v491, v251, 2);
                                                                                        v493.m256i_i64[2] = 7;
                                                                                        v493.m256i_i64[0] = (int)(v493.m256i_i16[4] << 8);
                                                                                        v493.m256i_i64[1] = v491;
                                                                                        if ((v493.m256i_i32[4] < v491.length) && (v493.m256i_i32[4] >= 0)) {
                                                                                            v253 = GetPrimitiveArrayCritical(v491, 0);
                                                                                            v493.m256i_i32[2] = *(v253 + v493.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v491, v253, 2);
                                                                                            v493.m256i_i64[0] = v493.m256i_u8[8];
                                                                                            v493.m256i_i64[1] = 0xFFFFFFFF;
                                                                                            *(v493.m256i_u64[1]) = *v493.m256i_i8;
                                                                                            v493.m256i_i64[0] = v493.m256i_i64[2];
                                                                                            v493.m256i_i32[2] = 8;
                                                                                            v255 = new byte[8];
                                                                                            v493.m256i_i64[1] = v255;
                                                                                            if (v255 == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v527 = 0 + 1;
                                                                                            while (1) {
                                                                                                v493.m256i_i64[2] = v255;
                                                                                                v493.m256i_i32[6] = 0;
                                                                                                v494 = (int)(SHIBYTE(v493.m256i_u64[1]));
                                                                                                v502 = 8;
                                                                                                v503 = v503;
                                                                                                if (v493.m256i_i32[6] >= v255.length) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v255, v493.m256i_u32[6], 1, v494);
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v493.m256i_i32[6] = 1;
                                                                                                v494 = (int)(SBYTE6(v493.m256i_u64[1]));
                                                                                                v269 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[6] >= v269) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v494);
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v493.m256i_i32[6] = 2;
                                                                                                v494 = (int)(SBYTE5(v493.m256i_u64[1]));
                                                                                                v271 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[6] >= v271) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v494);
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v493.m256i_i32[6] = 3;
                                                                                                v273 = (int)(v493.m256i_u64[1] >>> 32);
                                                                                                v273 = SBYTE4(v493.m256i_u64[1]);
                                                                                                v274 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[6] >= v274) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v273);
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v493.m256i_i32[6] = 4;
                                                                                                v276 = v493.m256i_u64[1] >> 24;
                                                                                                v276 = SBYTE3(v493.m256i_u64[1]);
                                                                                                v277 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[6] >= v277) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v276);
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v493.m256i_i32[6] = 5;
                                                                                                v279 = v493.m256i_u64[1] >> 16;
                                                                                                v279 = SBYTE2(v493.m256i_u64[1]);
                                                                                                v280 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[6] >= v280) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v279);
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v493.m256i_i32[6] = 6;
                                                                                                v282 = v493.m256i_u64[1] >> 8;
                                                                                                v282 = SBYTE1(v493.m256i_u64[1]);
                                                                                                v283 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[6] >= v283) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v282);
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v493.m256i_i32[6] = 7;
                                                                                                v494 = (int)(((int)(v493.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                v494 = (byte)v493.m256i_u64[1];
                                                                                                v285 = v493.m256i_i64[1].length;
                                                                                                if ((v493.m256i_i32[6] >= v285) || (v493.m256i_i32[6] < 0)) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v493.m256i_i64[1], v493.m256i_u32[6], 1, v494);
                                                                                                v493.m256i_i64[1] = v491;
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                if (Cipher.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.doFinal == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v493.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_482;
                                                                                                }
                                                                                                v493.m256i_i64[1] = v493.m256i_i64[1].doFinal(v493.m256i_u64[2]);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v493.m256i_i32[4] = 0;
                                                                                                if (v493.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_482;
                                                                                                }
                                                                                                v289 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[4] >= v289) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[4] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v290 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                                                                                v493.m256i_i32[2] = *(v290 + v493.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v290, 2);
                                                                                                v493.m256i_i64[1] = ((long)v493.m256i_u32[2]) << 56;
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v493.m256i_i32[6] = 1;
                                                                                                v291 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[6] >= v291) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v292 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                                                                                v493.m256i_i32[4] = *(v292 + v493.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v292, 2);
                                                                                                v493.m256i_i64[3] = 2;
                                                                                                v493.m256i_i64[1] = ((long)v493.m256i_u8[16]) << 48;
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v293 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[6] >= v293) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v294 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                                                                                v493.m256i_i32[4] = *(v294 + v493.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v294, 2);
                                                                                                v493.m256i_i64[3] = 3;
                                                                                                v493.m256i_i64[1] = ((long)v493.m256i_u8[16]) << 40;
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v295 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[6] >= v295) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v296 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                                                                                v493.m256i_i32[4] = *(v296 + v493.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v296, 2);
                                                                                                v493.m256i_i64[3] = 4;
                                                                                                v493.m256i_i64[1] = ((long)v493.m256i_u8[16]) << 32;
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v297 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[6] >= v297) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v298 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                                                                                v493.m256i_i32[4] = *(v298 + v493.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v298, 2);
                                                                                                v493.m256i_i64[3] = 5;
                                                                                                v493.m256i_i64[1] = (int)(v493.m256i_i32[4] << 24);
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v299 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[6] >= v299) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v300 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                                                                                v493.m256i_i32[4] = *(v300 + v493.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v300, 2);
                                                                                                v493.m256i_i64[3] = 6;
                                                                                                v493.m256i_i64[1] = v493.m256i_u8[16] << 16;
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v301 = v493.m256i_i64[1].length;
                                                                                                if (v493.m256i_i32[6] >= v301) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v493.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v302 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                                                                                v493.m256i_i32[4] = *(v302 + v493.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v302, 2);
                                                                                                v493.m256i_i64[3] = 7;
                                                                                                v493.m256i_i64[1] = (int)(v493.m256i_i16[8] << 8);
                                                                                                v493.m256i_i64[2] = v493.m256i_i64[1];
                                                                                                v303 = v493.m256i_i64[1].length;
                                                                                                if ((v493.m256i_i32[6] >= v303) || (v493.m256i_i32[6] < 0)) {
                                                                                                    break;
                                                                                                }
                                                                                                v304 = GetPrimitiveArrayCritical(v493.m256i_i64[1], 0);
                                                                                                v493.m256i_i32[4] = *(v304 + v493.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v493.m256i_i64[1], v304, 2);
                                                                                                v493.m256i_i64[3] = 255;
                                                                                                v493.m256i_i64[1] = v493.m256i_u8[16];
                                                                                                *(v493.m256i_u64[1]) = *v493.m256i_i8;
                                                                                                v493.m256i_i64[0] = v493.m256i_i64[2];
                                                                                                if (v499 >= 0xFF) {
                                                                                                } else {
                                                                                                    v305 = v499 + 1;
                                                                                                }
                                                                                                v525 = v305;
                                                                                                if (v493.m256i_i32[2] != 0) {
                                                                                                    if (v215 == 0) {
                                                                                                        // goto LABEL_482;
                                                                                                    }
                                                                                                    if ((((int)v492) >= v215.length) || (((int)v492) < 0)) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v215, (int)v492, 1, v493.m256i_i64[0]);
                                                                                                    v491 = v502;
                                                                                                    v492 = v503;
                                                                                                    if (((int)v502) < ((int)v503)) {
                                                                                                        if (((int)v525) == 255) {
                                                                                                        } else {
                                                                                                            v360 = v525 + 1;
                                                                                                        }
                                                                                                        v492 = v502;
                                                                                                        v228 = v502 + 8;
                                                                                                        v493.m256i_i32[0] = v502 + 8;
                                                                                                        // goto LABEL_252;
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(79035, v530))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v328 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v530 = v328.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v330 = NewGlobalRef(v530);
                                                                                                        v318 = sub_46EF4360ED20(env, 79035, v330);
                                                                                                    }
                                                                                                    v491 = sub_46EF4360F510(env, v318);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                } else {
                                                                                                    if (v491 == 0) {
                                                                                                        // goto LABEL_482;
                                                                                                    }
                                                                                                    if ((((int)v318) >= v491.length) || (((int)v318) < 0)) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v215, (int)v318, 1, v493.m256i_i64[0]);
                                                                                                    v491 = v502;
                                                                                                    v492 = v503;
                                                                                                    if (((int)v502) >= ((int)v503)) {
                                                                                                        KX.e = v215;
                                                                                                        v372 = new ConcurrentHashMap();
                                                                                                        if (v372 != 0) {
                                                                                                            if (v372 == 0) {
                                                                                                                // goto LABEL_482;
                                                                                                            }
                                                                                                            super.<init>();
                                                                                                            KX.f = v372;
                                                                                                            v491 = 9373;
                                                                                                            v493.m256i_i64[0] = 0x55EAAACB0AD4C93B;
                                                                                                            v492 = KX.a ^ 0x55EAB1A86325196F;
                                                                                                            if (((int)(NativeSupport.raw(79037, v526))) == 0) {
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (lookup == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v378 = Object.lookup();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v380 = new Class[3];
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v380[0] = MethodHandles.Lookup.class;
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v380[1] = String.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v380[2] = MethodType.class;
                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v387 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (self.findStatic == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v378.findStatic();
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
                                                                                                                v395 = new Class[2];
                                                                                                                if (Integer.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Integer.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v395[0] = Integer.TYPE;
                                                                                                                if (Long.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Long.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v395[1] = Long.TYPE;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v405 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v407 = new Object[3];
                                                                                                                v407[0] = v378;
                                                                                                                v407[1] = "t";
                                                                                                                v407[2] = v405;
                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v526 = InternalUtil.invokeMethodHandle();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v526 = InternalUtil.spreadOf();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v413 = NewGlobalRef(v526);
                                                                                                                v526 = sub_46EF4360ED20(env, 79037, v413);
                                                                                                            }
                                                                                                            v415 = new Object[2];
                                                                                                            v419 = Integer.valueOf();
                                                                                                            v415[0] = v419;
                                                                                                            v423 = Long.valueOf();
                                                                                                            v415[1] = v423;
                                                                                                            v427 = InternalUtil.invokeSpread();
                                                                                                            v491 = v427.longValue();
                                                                                                            KX.Z = v491;
                                                                                                            v491 = 11291;
                                                                                                            v493.m256i_i64[0] = 0x5FBF0739E1ACC1BE;
                                                                                                            v492 = KX.a ^ 0x5FBF1C5A885D11EA;
                                                                                                            if (((int)(NativeSupport.raw(79038, v526))) == 0) {
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (lookup == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v433 = Object.lookup();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v435 = new Class[3];
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v435[0] = MethodHandles.Lookup.class;
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v435[1] = String.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v435[2] = MethodType.class;
                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v442 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (self.findStatic == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v433.findStatic();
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
                                                                                                                v450 = new Class[2];
                                                                                                                if (Integer.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Integer.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v450[0] = Integer.TYPE;
                                                                                                                if (Long.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Long.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v450[1] = Long.TYPE;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v460 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v462 = new Object[3];
                                                                                                                v462[0] = v433;
                                                                                                                v462[1] = "t";
                                                                                                                v462[2] = v460;
                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v526 = InternalUtil.invokeMethodHandle();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v526 = InternalUtil.spreadOf();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v468 = NewGlobalRef(v526);
                                                                                                                v526 = sub_46EF4360ED20(env, 79038, v468);
                                                                                                            }
                                                                                                            v470 = new Object[2];
                                                                                                            v474 = Integer.valueOf();
                                                                                                            v470[0] = v474;
                                                                                                            v478 = Long.valueOf();
                                                                                                            v470[1] = v478;
                                                                                                            v482 = InternalUtil.invokeSpread();
                                                                                                            v491 = v482.longValue();
                                                                                                            KX.U = v491;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)v525) == 255) {
                                                                                                    } else {
                                                                                                        v327 = v525 + 1;
                                                                                                    }
                                                                                                }
                                                                                                v501 = v327;
                                                                                                v504 = v503;
                                                                                                v492 = v502;
                                                                                                v331 = v502 + 8;
                                                                                                v493.m256i_i32[0] = v502 + 8;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.substring == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v318 == 0) {
                                                                                                    // goto LABEL_482;
                                                                                                }
                                                                                                v491 = v318.substring(v492);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(79036, v529))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v334 = NativeSupport.newString(stack);
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v529 = v334.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v336 = NewGlobalRef(v529);
                                                                                                    v333 = sub_46EF4360ED20(env, 79036, v336);
                                                                                                }
                                                                                                if (self.getBytes == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v491 == 0) {
                                                                                                    // goto LABEL_482;
                                                                                                }
                                                                                                v491 = v491.getBytes(v333);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v492 = v527;
                                                                                                v493.m256i_i64[0] = v491;
                                                                                                v493.m256i_i32[2] = 0;
                                                                                                if (v491 == 0) {
                                                                                                    // goto LABEL_482;
                                                                                                }
                                                                                                if (v493.m256i_i32[2] >= v491.length) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                if (v493.m256i_i32[2] < 0) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                v339 = GetPrimitiveArrayCritical(v491, 0);
                                                                                                v493.m256i_i32[0] = *(v339 + v493.m256i_i32[2]);
                                                                                                ReleasePrimitiveArrayCritical(v491, v339, 2);
                                                                                                v493.m256i_i64[0] = ((long)v493.m256i_u32[0]) << 56;
                                                                                                v493.m256i_i64[1] = v491;
                                                                                                v493.m256i_i32[4] = 1;
                                                                                                if (v493.m256i_i32[4] >= v491.length) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                if (v493.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                v341 = GetPrimitiveArrayCritical(v491, 0);
                                                                                                v493.m256i_i32[2] = *(v341 + v493.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v491, v341, 2);
                                                                                                v493.m256i_i64[2] = 2;
                                                                                                v493.m256i_i64[0] = ((long)v493.m256i_u8[8]) << 48;
                                                                                                v493.m256i_i64[1] = v491;
                                                                                                if (v493.m256i_i32[4] >= v491.length) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                if (v493.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                v343 = GetPrimitiveArrayCritical(v491, 0);
                                                                                                v493.m256i_i32[2] = *(v343 + v493.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v491, v343, 2);
                                                                                                v493.m256i_i64[2] = 3;
                                                                                                v493.m256i_i64[0] = ((long)v493.m256i_u8[8]) << 40;
                                                                                                v493.m256i_i64[1] = v491;
                                                                                                if (v493.m256i_i32[4] >= v491.length) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                if (v493.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                v345 = GetPrimitiveArrayCritical(v491, 0);
                                                                                                v493.m256i_i32[2] = *(v345 + v493.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v491, v345, 2);
                                                                                                v493.m256i_i64[2] = 4;
                                                                                                v493.m256i_i64[0] = ((long)v493.m256i_u8[8]) << 32;
                                                                                                v493.m256i_i64[1] = v491;
                                                                                                if (v493.m256i_i32[4] >= v491.length) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                if (v493.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                v347 = GetPrimitiveArrayCritical(v491, 0);
                                                                                                v493.m256i_i32[2] = *(v347 + v493.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v491, v347, 2);
                                                                                                v493.m256i_i64[2] = 5;
                                                                                                v493.m256i_i64[0] = (int)(v493.m256i_i32[2] << 24);
                                                                                                v493.m256i_i64[1] = v491;
                                                                                                if (v493.m256i_i32[4] >= v491.length) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                if (v493.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                v349 = GetPrimitiveArrayCritical(v491, 0);
                                                                                                v493.m256i_i32[2] = *(v349 + v493.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v491, v349, 2);
                                                                                                v493.m256i_i64[2] = 6;
                                                                                                v493.m256i_i64[0] = v493.m256i_u8[8] << 16;
                                                                                                v493.m256i_i64[1] = v491;
                                                                                                if (v493.m256i_i32[4] >= v491.length) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                if (v493.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                v351 = GetPrimitiveArrayCritical(v491, 0);
                                                                                                v493.m256i_i32[2] = *(v351 + v493.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v491, v351, 2);
                                                                                                v493.m256i_i64[2] = 7;
                                                                                                v493.m256i_i64[0] = (int)(v493.m256i_i16[4] << 8);
                                                                                                v493.m256i_i64[1] = v491;
                                                                                                if ((v493.m256i_i32[4] >= v491.length) || (v493.m256i_i32[4] < 0)) {
                                                                                                    // goto LABEL_378;
                                                                                                }
                                                                                                v353 = GetPrimitiveArrayCritical(v491, 0);
                                                                                                v493.m256i_i32[2] = *(v353 + v493.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v491, v353, 2);
                                                                                                *v493.m256i_i8 = v493.m256i_u8[8] | ((int)v493.m256i_u64[0]);
                                                                                                *(v493.m256i_u64[1]) = *v493.m256i_i8;
                                                                                                v493.m256i_i64[0] = v493.m256i_i64[2];
                                                                                                v493.m256i_i32[2] = 8;
                                                                                                v255 = new byte[8];
                                                                                                v493.m256i_i64[1] = v255;
                                                                                                ++v527;
                                                                                                if (v255 == 0) {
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
                                                            // goto LABEL_378;
                                                        }
                                                    }
                                                    // goto LABEL_482;
                                                }
                                            }
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v54 = 0 + 1;
                                        }
                                        v492 = v501;
                                        v153 = v501 + 8;
                                        v493.m256i_i32[0] = v501 + 8;
                                        v76 = v491 + 1;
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
            // label LABEL_482:
            // label LABEL_483:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
