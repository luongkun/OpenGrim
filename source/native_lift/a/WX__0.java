package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/WX
public class WX {

    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public WX() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42389660  (()La/le;)
    // lift confidence: low
    public le x() {
            long v8;
            long v10;
            long v14;
            long v18;
            long v22;
            long v27;
            long v31;
            long v35;
            long v39;
            long v45;
            long v52;
            long v59;
            long v62;
            long v64;
            long v66;
            long v73;
            long v78;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v107;
            long v112;
            long v122;
            long v124;
            long v130;
            long v132;
            long v134;
            long v139;
            long v141;
            long v153;
            long v157;
            long v159;
            long v161;
            long v163;
            long v171;
            long v176;
            long v180;
            long v186;
            long v190;
            long v192;
            long v193;
            long v195;
            long v200;
            long v202;
            long v214;
            long v218;
            long v220;
            long v222;
            long v224;
            long v232;
            long v238;
            long v242;
            long v246;
            long v250;
            long v258;
            long v270;
            long v278;
            long v279;
            long v284;
            long v286;
            long v288;
            long v296;
            long v302;
            long v308;
            long v311;
            long v312;
            long v315;
            long v317;
            long v321;
            long v325;
            long v330;
            long v332;
            long v333;
            long v335;
            long v344;
            long v345;
            long v346;
            long v347;
            long v349;
            long v350;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;

        v8 = WX.a ^ 0xF52CE1FB896;
        v346 = (int)(((WX.a ^ 0xF52CE1FB896) >> 32) >>> 32);
        v346 = 16083;
        v347 = WX.a ^ 0x202B90420958ADCB;
        if (((int)(NativeSupport.raw(60533, v344))) == 0) {
            v64 = Object.lookup();
            return null;
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v73 = MethodType.methodType();
            v345 = v64.findStatic();
            return null;
            v78 = new Class[2];
            v78[0] = Integer.TYPE;
            v78[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v64;
            v90[1] = "q";
            v90[2] = v88;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 60533, v96);
        }
        v10 = new Object[2];
        v14 = Integer.valueOf();
        v10[0] = v14;
        v18 = Long.valueOf();
        v10[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v346 = QX.E(v22);
        v347 = 12198;
        if (((int)(NativeSupport.raw(60534, v344))) == 0) {
            v98 = Object.lookup();
            return null;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v107 = MethodType.methodType();
            return null;
            v98.findStatic();
            return null;
            v112 = new Class[2];
            v112[0] = Integer.TYPE;
            v112[1] = Long.TYPE;
            v122 = MethodType.methodType();
            v124 = new Object[3];
            v124[0] = v98;
            v124[1] = "q";
            v124[2] = v122;
            v344 = InternalUtil.invokeMethodHandle();
            v344 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(a1, 60534, v130);
        }
        v27 = new Object[2];
        v31 = Integer.valueOf();
        v27[0] = v31;
        v35 = Long.valueOf();
        v27[1] = v35;
        v39 = InternalUtil.invokeSpread();
        if (v346 == 0) {
            // goto LABEL_137;
        }
        v346 = v346.x(v39);
        return null;
        v45 = Long.valueOf(WX.a ^ 0x1F18401BE6A0);
        // [invalid target] WX.a ^ 0x1F18401BE6A0[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_137;
        }
        v347 = self.i(WX.a ^ 0x1F18401BE6A0);
        if (v346 == 0) {
            // goto LABEL_137;
        }
        v346 = v346.M(v347);
        v52 = Long.valueOf(WX.a ^ 0x18E2E9D35832);
        // [invalid target] WX.a ^ 0x18E2E9D35832[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_137;
        }
        v347 = self.P(WX.a ^ 0x18E2E9D35832);
        if (v346 == 0) {
            // goto LABEL_137;
        }
        v346 = v346.M(v347);
        v59 = Long.valueOf(WX.a ^ 0x5407F006177A);
        // [invalid target] WX.a ^ 0x5407F006177A[0] = /*value unresolved*/ null;
        if (self != 0) {
            v347 = self.g(WX.a ^ 0x5407F006177A);
            if (v346 != 0) {
                v346 = v346.M(v347);
                if (((int)(NativeSupport.raw(60539, v356))) != 0) {
                } else {
                    __rdtsc();
                    v132 = NativeSupport.newString(&120);
                    v356 = v132.intern();
                    v134 = NewGlobalRef(v356);
                    v62 = sub_46EF4360ED20(a1, 60539, v134);
                }
                if (((int)(NativeSupport.raw(60541, v344))) == 0) {
                    v354 = Object.lookup();
                    v139 = env;
                    NativeSupport.raw(a1, Void.class);
                    v141 = new Class[1];
                    v141[0] = Object.class;
                    v358 = MethodType.methodType();
                    v153 = new Class[1];
                    v153[0] = CFz.class;
                    v330 = (int)(((int)(v153 >>> 32)) >>> 32);
                    v157 = MethodType.methodType();
                    v330 = 6;
                    v357 = MethodHandleNatives.linkMethodHandleConstant();
                    v159 = new Class[1];
                    v159[0] = CFz.class;
                    v161 = MethodType.methodType();
                    return null;
                    v163 = new Class[6];
                    v163[0] = MethodHandles.Lookup.class;
                    v163[1] = String.class;
                    v163[2] = MethodType.class;
                    v163[3] = MethodType.class;
                    v163[4] = MethodHandle.class;
                    v163[5] = MethodType.class;
                    v171 = MethodType.methodType();
                    return null;
                    v350 = v354.findStatic();
                    return null;
                    v332 = new Class[0];
                    v176 = MethodType.methodType();
                    v180 = new Object[6];
                    v180[0] = v354;
                    v180[1] = "accept";
                    v180[2] = v176;
                    v180[3] = v358;
                    v180[4] = v357;
                    v180[5] = v161;
                    v344 = InternalUtil.invokeMethodHandle();
                    v344 = InternalUtil.spreadOf();
                    v186 = NewGlobalRef(v344);
                    v344 = sub_46EF4360ED20(a1, 60541, v186);
                }
                new Object[0];
                v190 = InternalUtil.invokeSpread();
                if (v346 != 0) {
                    v346 = v346.u(v62);
                    if (((int)(NativeSupport.raw(60543, v355))) != 0) {
                    } else {
                        __rdtsc();
                        v193 = NativeSupport.newString(&122);
                        v355 = v193.intern();
                        v195 = NewGlobalRef(v355);
                        v192 = sub_46EF4360ED20(a1, 60543, v195);
                    }
                    if (((int)(NativeSupport.raw(60544, v344))) == 0) {
                        v358 = Object.lookup();
                        v200 = env;
                        NativeSupport.raw(a1, Void.class);
                        v202 = new Class[1];
                        v202[0] = Object.class;
                        v357 = MethodType.methodType();
                        v214 = new Class[1];
                        v214[0] = CFz.class;
                        v333 = (int)(((int)(v214 >>> 32)) >>> 32);
                        v218 = MethodType.methodType();
                        v333 = 6;
                        v359 = MethodHandleNatives.linkMethodHandleConstant();
                        v220 = new Class[1];
                        v220[0] = CFz.class;
                        v222 = MethodType.methodType();
                        return null;
                        v224 = new Class[6];
                        v224[0] = MethodHandles.Lookup.class;
                        v224[1] = String.class;
                        v224[2] = MethodType.class;
                        v224[3] = MethodType.class;
                        v224[4] = MethodHandle.class;
                        v224[5] = MethodType.class;
                        v232 = MethodType.methodType();
                        return null;
                        v349 = v358.findStatic();
                        return null;
                        v335 = new Class[0];
                        v238 = MethodType.methodType();
                        v242 = new Object[6];
                        v242[0] = v358;
                        v242[1] = "accept";
                        v242[2] = v238;
                        v242[3] = v357;
                        v242[4] = v359;
                        v242[5] = v222;
                        v344 = InternalUtil.invokeMethodHandle();
                        v344 = InternalUtil.spreadOf();
                        v246 = NewGlobalRef(v344);
                        v344 = sub_46EF4360ED20(a1, 60544, v246);
                    }
                    new Object[0];
                    v250 = InternalUtil.invokeSpread();
                    if (v346 != 0) {
                        v346 = v346.u(v192);
                        v347 = WX.a ^ 0x7DBAC37A1119;
                        if (((int)(NativeSupport.raw(60545, v344))) == 0) {
                            v349 = Object.lookup();
                            v258 = new Class[1];
                            v258[0] = sv.class;
                            v350 = MethodType.methodType();
                            v270 = new Class[2];
                            v270[0] = Long.TYPE;
                            v270[1] = sv.class;
                            v278 = MethodType.methodType();
                            v279 = MethodHandleNatives.linkMethodHandleConstant();
                            v284 = new Class[1];
                            v284[0] = sv.class;
                            v286 = MethodType.methodType();
                            return null;
                            v288 = new Class[6];
                            v288[0] = MethodHandles.Lookup.class;
                            v288[1] = String.class;
                            v288[2] = MethodType.class;
                            v288[3] = MethodType.class;
                            v288[4] = MethodHandle.class;
                            v288[5] = MethodType.class;
                            v296 = MethodType.methodType();
                            return null;
                            v349 = v349.findStatic();
                            return null;
                            v302 = new Class[1];
                            v302[0] = Long.TYPE;
                            v308 = MethodType.methodType();
                            v311 = new Object[6];
                            v311[0] = v349;
                            v312 = &aBxes[2];
                            v311[1] = v312;
                            v311[2] = v308;
                            v311[3] = v350;
                            v311[4] = v279;
                            v311[5] = v286;
                            v344 = InternalUtil.invokeMethodHandle();
                            v344 = InternalUtil.spreadOf();
                            v315 = NewGlobalRef(v344);
                            v344 = sub_46EF4360ED20(a1, 60545, v315);
                        }
                        v317 = new Object[1];
                        v321 = Long.valueOf();
                        v317[0] = v321;
                        v325 = InternalUtil.invokeSpread();
                        if (v346 != 0) {
                            v346 = v346.Y(v325);
                            if (v346 != 0) {
                                v346 = v346.t();
                                return null;
                            }
                        }
                    }
                }
            }
        } else {
            // label LABEL_137:
        }
    }

    // native EA: 0x46ef4238dd10  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le i(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v20;
            long v24;
            long v28;
            long v33;
            long v37;
            long v41;
            long v45;
            long v48;
            long v52;
            long v56;
            long v64;
            long v66;
            long v73;
            long v78;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v107;
            long v112;
            long v122;
            long v124;
            long v130;
            long v137;
            long v148;
            long v155;
            long v157;
            long v163;
            long v166;
            long v174;
            long v180;
            long v186;
            long v191;
            long v192;
            long v195;
            long v204;
            long v205;
            long v206;
            long v207;
            long v209;
            long v211;
            long v212;
            long v213;

        v207 = 0;
        if (arg0 == 0) {
            // goto LABEL_59;
        }
        if (arg0.length <= 0) {
            // goto LABEL_62;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_62:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_59;
        }
        v206 = arg0[0].longValue();
        v14 = WX.a ^ v206;
        v205 = (int)(((int)(v14 >>> 32)) >>> 32);
        v205 = 3264;
        v206 = v14 ^ 0x32EE4B070863CCD8;
        if (((int)(NativeSupport.raw(60535, v204))) == 0) {
            v64 = Object.lookup();
            return null;
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v73 = MethodType.methodType();
            v64.findStatic();
            return null;
            v78 = new Class[2];
            v78[0] = Integer.TYPE;
            v78[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v64;
            v90[1] = "q";
            v90[2] = v88;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 60535, v96);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v205 = QX.E(v28);
        v206 = 31971;
        v207 = v14 ^ 0x20347326437ABCFA;
        if (((int)(NativeSupport.raw(60536, v204))) == 0) {
            v98 = Object.lookup();
            return null;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v107 = MethodType.methodType();
            return null;
            v98.findStatic();
            return null;
            v112 = new Class[2];
            v112[0] = Integer.TYPE;
            v112[1] = Long.TYPE;
            v122 = MethodType.methodType();
            v124 = new Object[3];
            v124[0] = v98;
            v124[1] = "q";
            v124[2] = v122;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 60536, v130);
        }
        v33 = new Object[2];
        v37 = Integer.valueOf();
        v33[0] = v37;
        v41 = Long.valueOf();
        v33[1] = v41;
        v45 = InternalUtil.invokeSpread();
        if (v205 == 0) {
            // goto LABEL_59;
        }
        v205 = v205.x(v45);
        v206 = v14 ^ 0x7CB545B5E29F;
        if (((int)(NativeSupport.raw(60537, v204))) == 0) {
            v212 = Object.lookup();
            v137 = new Class[1];
            v137[0] = sv.class;
            v213 = MethodType.methodType();
            v148 = new Class[2];
            v148[0] = Long.TYPE;
            v155 = env;
            NativeSupport.raw(a1, v148, 1);
            v157 = MethodType.methodType();
            v211 = MethodHandleNatives.linkMethodHandleConstant();
            v163 = new Class[1];
            v163[0] = sv.class;
            v209 = MethodType.methodType();
            return null;
            v166 = new Class[6];
            v166[0] = MethodHandles.Lookup.class;
            v166[1] = String.class;
            v166[2] = MethodType.class;
            v166[3] = MethodType.class;
            v166[4] = MethodHandle.class;
            v166[5] = MethodType.class;
            v174 = MethodType.methodType();
            return null;
            v212 = v212.findStatic();
            return null;
            v180 = new Class[1];
            v180[0] = Long.TYPE;
            v186 = MethodType.methodType();
            v191 = new Object[6];
            v191[0] = v212;
            v192 = &aBxes[2];
            v191[1] = v192;
            v191[2] = v186;
            v191[3] = v213;
            v191[4] = v211;
            v191[5] = v209;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v195 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 60537, v195);
        }
        v48 = new Object[1];
        v52 = Long.valueOf();
        v48[0] = v52;
        v56 = InternalUtil.invokeSpread();
        if (v205 == 0) {
            // label LABEL_59:
            // goto LABEL_62;
        }
        v205 = v205.Y(v56);
        if (v205 != 0) {
            v205 = v205.t();
            return null;
        }
        // goto LABEL_59;
    }

    // native EA: 0x46ef42390120  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le P(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v20;
            long v24;
            long v28;
            long v33;
            long v37;
            long v41;
            long v45;
            long v48;
            long v52;
            long v56;
            long v64;
            long v66;
            long v73;
            long v78;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v107;
            long v112;
            long v122;
            long v124;
            long v130;
            long v137;
            long v148;
            long v155;
            long v157;
            long v163;
            long v166;
            long v174;
            long v180;
            long v186;
            long v191;
            long v192;
            long v195;
            long v204;
            long v205;
            long v206;
            long v207;
            long v209;
            long v211;
            long v212;
            long v213;

        v207 = 0;
        if (arg0 == 0) {
            // goto LABEL_59;
        }
        if (arg0.length <= 0) {
            // goto LABEL_62;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_62:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_59;
        }
        v206 = arg0[0].longValue();
        v14 = WX.a ^ v206;
        v205 = (int)(((int)(v14 >>> 32)) >>> 32);
        v205 = 1851;
        v206 = v14 ^ 0x19BC3EC18F70F9BF;
        if (((int)(NativeSupport.raw(60538, v204))) == 0) {
            v64 = Object.lookup();
            return null;
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v73 = MethodType.methodType();
            v64.findStatic();
            return null;
            v78 = new Class[2];
            v78[0] = Integer.TYPE;
            v78[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v64;
            v90[1] = "q";
            v90[2] = v88;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 60538, v96);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v205 = QX.E(v28);
        v206 = 25655;
        v207 = v14 ^ 0x74B5B766C5DE1ABA;
        if (((int)(NativeSupport.raw(60540, v204))) == 0) {
            v98 = Object.lookup();
            return null;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v107 = MethodType.methodType();
            return null;
            v98.findStatic();
            return null;
            v112 = new Class[2];
            v112[0] = Integer.TYPE;
            v112[1] = Long.TYPE;
            v122 = MethodType.methodType();
            v124 = new Object[3];
            v124[0] = v98;
            v124[1] = "q";
            v124[2] = v122;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 60540, v130);
        }
        v33 = new Object[2];
        v37 = Integer.valueOf();
        v33[0] = v37;
        v41 = Long.valueOf();
        v33[1] = v41;
        v45 = InternalUtil.invokeSpread();
        if (v205 == 0) {
            // goto LABEL_59;
        }
        v205 = v205.x(v45);
        v206 = v14 ^ 0x88B9A5EE4E5;
        if (((int)(NativeSupport.raw(60542, v204))) == 0) {
            v212 = Object.lookup();
            v137 = new Class[1];
            v137[0] = sv.class;
            v213 = MethodType.methodType();
            v148 = new Class[2];
            v148[0] = Long.TYPE;
            v155 = env;
            NativeSupport.raw(a1, v148, 1);
            v157 = MethodType.methodType();
            v211 = MethodHandleNatives.linkMethodHandleConstant();
            v163 = new Class[1];
            v163[0] = sv.class;
            v209 = MethodType.methodType();
            return null;
            v166 = new Class[6];
            v166[0] = MethodHandles.Lookup.class;
            v166[1] = String.class;
            v166[2] = MethodType.class;
            v166[3] = MethodType.class;
            v166[4] = MethodHandle.class;
            v166[5] = MethodType.class;
            v174 = MethodType.methodType();
            return null;
            v212 = v212.findStatic();
            return null;
            v180 = new Class[1];
            v180[0] = Long.TYPE;
            v186 = MethodType.methodType();
            v191 = new Object[6];
            v191[0] = v212;
            v192 = &aBxes[2];
            v191[1] = v192;
            v191[2] = v186;
            v191[3] = v213;
            v191[4] = v211;
            v191[5] = v209;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v195 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 60542, v195);
        }
        v48 = new Object[1];
        v52 = Long.valueOf();
        v48[0] = v52;
        v56 = InternalUtil.invokeSpread();
        if (v205 == 0) {
            // label LABEL_59:
            // goto LABEL_62;
        }
        v205 = v205.Y(v56);
        if (v205 != 0) {
            v205 = v205.t();
            return null;
        }
        // goto LABEL_59;
    }

    // native EA: 0x46ef42392500  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le g(Object[] arg0) {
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
            long v51;
            long v55;
            long v59;
            long v63;
            long v71;
            long v83;
            long v91;
            long v96;
            long v98;
            long v100;
            long v108;
            long v114;
            long v120;
            long v124;
            long v125;
            long v128;
            long v130;
            long v134;
            long v138;
            long v146;
            long v148;
            long v155;
            long v160;
            long v170;
            long v172;
            long v178;
            long v180;
            long v182;
            long v188;
            long v193;
            long v203;
            long v205;
            long v211;
            long v213;
            long v215;
            long v221;
            long v226;
            long v236;
            long v238;
            long v242;
            long v254;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;
            long v264;
            long v265;
            long v266;

        v258 = 0;
        if (arg0 == 0) {
            // goto LABEL_127;
        }
        if (arg0.length <= 0) {
            // goto LABEL_130;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_130:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_127;
        }
        v257 = arg0[0].longValue();
        v14 = WX.a ^ v257;
        v256 = (int)(((int)(v14 >>> 32)) >>> 32);
        v256 = 14059;
        v257 = v14 ^ 0x2CBA025A8503072B;
        if (((int)(NativeSupport.raw(60546, v254))) == 0) {
            v146 = Object.lookup();
            return null;
            v148 = new Class[3];
            v148[0] = MethodHandles.Lookup.class;
            v148[1] = String.class;
            v148[2] = MethodType.class;
            v155 = MethodType.methodType();
            v146.findStatic();
            return null;
            v160 = new Class[2];
            v160[0] = Integer.TYPE;
            v160[1] = Long.TYPE;
            v170 = MethodType.methodType();
            v172 = new Object[3];
            v172[0] = v146;
            v172[1] = "q";
            v172[2] = v170;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v178 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(env, 60546, v178);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v256 = QX.E(v28);
        v257 = 1;
        v34 = new String[(int)v257];
        if (v34 == 0) {
            return null;
        }
        v259 = 0;
        v260 = 25441;
        v261 = v14 ^ 0xD296FACED9352A0;
        if (((int)(NativeSupport.raw(60547, v254))) == 0) {
            v180 = Object.lookup();
            return null;
            v182 = new Class[3];
            v182[0] = MethodHandles.Lookup.class;
            v182[1] = String.class;
            v182[2] = MethodType.class;
            v188 = MethodType.methodType();
            return null;
            v180.findStatic();
            v193 = new Class[2];
            v193[0] = Integer.TYPE;
            v193[1] = Long.TYPE;
            v203 = MethodType.methodType();
            v205 = new Object[3];
            v205[0] = v180;
            v205[1] = "q";
            v205[2] = v203;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v211 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(env, 60547, v211);
        }
        v36 = new Object[2];
        v40 = Integer.valueOf();
        v36[0] = v40;
        v44 = Long.valueOf();
        v36[1] = v44;
        v48 = InternalUtil.invokeSpread();
        v34[(int)v259] = v48;
        if (v256 == 0) {
            // goto LABEL_127;
        }
        v256 = v256.o(v34);
        v257 = 8195;
        v258 = v14 ^ 0x6ED5F81065D11C4;
        if (((int)(NativeSupport.raw(60549, v254))) == 0) {
            v213 = Object.lookup();
            return null;
            v215 = new Class[3];
            v215[0] = MethodHandles.Lookup.class;
            v215[1] = String.class;
            v215[2] = MethodType.class;
            v221 = MethodType.methodType();
            return null;
            v265 = v213.findStatic();
            return null;
            v226 = new Class[2];
            v226[0] = Integer.TYPE;
            v226[1] = Long.TYPE;
            v236 = MethodType.methodType();
            v238 = new Object[3];
            v238[0] = v213;
            v238[1] = "q";
            v238[2] = v236;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v242 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(env, 60549, v242);
        }
        v51 = new Object[2];
        v55 = Integer.valueOf();
        v51[0] = v55;
        v59 = Long.valueOf();
        v51[1] = v59;
        v63 = InternalUtil.invokeSpread();
        if (v256 == 0) {
            // goto LABEL_127;
        }
        v256 = v256.x(v63);
        v257 = v14 ^ 0x31C573A2E1DE;
        if (((int)(NativeSupport.raw(60550, v254))) == 0) {
            v264 = Object.lookup();
            v71 = new Class[1];
            v71[0] = sv.class;
            v265 = MethodType.methodType();
            v83 = new Class[2];
            v83[0] = Long.TYPE;
            v83[1] = sv.class;
            v91 = MethodType.methodType();
            v266 = MethodHandleNatives.linkMethodHandleConstant();
            v96 = new Class[1];
            v96[0] = sv.class;
            v98 = MethodType.methodType();
            return null;
            v100 = new Class[6];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v100[3] = MethodType.class;
            v100[4] = MethodHandle.class;
            v100[5] = MethodType.class;
            v108 = MethodType.methodType();
            return null;
            v264 = v264.findStatic();
            return null;
            v114 = new Class[1];
            v114[0] = Long.TYPE;
            v120 = MethodType.methodType();
            v124 = new Object[6];
            v124[0] = v264;
            v125 = &aBxes[2];
            v124[1] = v125;
            v124[2] = v120;
            v124[3] = v265;
            v124[4] = v266;
            v124[5] = v98;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(env, 60550, v128);
        }
        v130 = new Object[1];
        v134 = Long.valueOf();
        v130[0] = v134;
        v138 = InternalUtil.invokeSpread();
        if (v256 == 0) {
            // label LABEL_127:
            // goto LABEL_130;
        }
        v256 = v256.Y(v138);
        if (v256 != 0) {
            v256 = v256.t();
            return null;
        }
        // goto LABEL_127;
    }

    // native EA: 0x46ef42395280  (([Ljava/lang/Object;)La/wF;)
    // lift confidence: medium
    private static wF Q(Object[] arg0) {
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
        if (((int)(NativeSupport.raw(60548, stack))) == 0) {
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
            v54[1] = "H";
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

    // native EA: 0x46ef42395c90  (([Ljava/lang/Object;)Ljava/lang/Integer;)
    // lift confidence: low
    private static Integer F(Object[] arg0) {
            byte v12;
            int v15;
            byte v19;
            long v21;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            int v39;
            int v40;
            long v41;
            long v50;
            long v55;
            long v57;
            long v60;
            long v65;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v90;
            boolean v92;
            long v94;
            int v95;
            long v100;
            long v101;
            long v102;
            long v103;
            long v107;
            long v110;
            long v112;
            long v114;
            long v115;
            long v118;
            long v121;
            long v122;
            long v128;
            long v129;
            long v133;
            byte v134;
            long v136;
            long v137;
            long v139;
            long v140;
            long v143;
            long v145;
            long v148;
            long v150;
            long v157;
            long v162;
            long v171;
            long v173;
            long v179;
            long v181;
            long v184;
            long v188;
            long v190;
            long v196;
            long v197;
            long v202;
            long v204;
            long v207;
            long v208;
            long v214;
            long v215;
            long v219;
            long v220;
            long v224;
            long v226;
            long v233;
            long v238;
            long v247;
            long v249;
            long v255;
            long v256;
            long v260;
            long v261;
            long v267;
            long v268;
            long v272;
            byte v276;
            long v278;
            long v279;
            long v282;
            long v287;
            long v288;
            long v292;
            long v294;
            long v296;
            long v303;
            long v308;
            long v317;
            long v319;
            long v325;
            long v327;
            long v329;
            long v336;
            long v338;
            long v344;
            long v345;
            long v350;
            long v352;
            long v355;
            long v357;
            long v363;
            long v365;
            long v371;
            long v375;
            long v378;
            long v380;
            long v384;
            long v388;
            long v390;
            long v394;

        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_228;
        }
        if ((arg0[1] instanceof String) == 0) {
            // label LABEL_59:
            // goto LABEL_228;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v12 = arg0[2] instanceof Integer;
        if (v12 == 0) {
            // goto LABEL_60;
        }
        if (arg0[2] == 0) {
            // goto LABEL_227;
        }
        v15 = arg0[2].intValue();
        if (arg0 == 0) {
            // goto LABEL_227;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        v19 = arg0[0] instanceof Long;
        if (v19 == 0) {
            // label LABEL_60:
            // goto LABEL_59;
        }
        if (arg0[0] == 0) {
            // goto LABEL_227;
        }
        v21 = arg0[0].longValue();
        v25 = WX.a ^ v21;
        if (((int)(NativeSupport.raw(60553, v388))) == 0) {
            v55 = Object.lookup();
            return null;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v55.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "H";
            v83[2] = v81;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 60553, v89);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v39 = (int)(v37.booleanValue());
        if ((v39 == 0) && (arg0[1] == 0)) {
            return null;
        }
        if (v25 >= 0) {
            v40 = -(v25 != 0);
        }
        if (v25 >= 0) {
            if (v39 != 0) {
                // label LABEL_43:
                // goto LABEL_44;
            }
            if (arg0[1] != 0) {
                if (((int)((int)(arg0[1].isBlank()))) != 0) {
                    return null;
                }
                // goto LABEL_43;
            } else {
                v114 = env;
                if (NullPointerException.class == 0) {
                    v115 = NativeSupport.raw(a1);
                    // label LABEL_131:
                    v118 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_276;
                    }
                    if ((NativeSupport.raw(a1, v115, NumberFormatException.class)) == 0) {
                        v134 = v115 instanceof NumberFormatException;
                        // label LABEL_213:
                        if (v134 == 0) {
                            // goto LABEL_308;
                        }
                        // label LABEL_215:
                        if (((int)(NativeSupport.raw(60557, v388))) == 0) {
                            v224 = Object.lookup();
                            return null;
                            v226 = new Class[3];
                            v226[0] = MethodHandles.Lookup.class;
                            v226[1] = String.class;
                            v226[2] = MethodType.class;
                            v233 = MethodType.methodType();
                            return null;
                            v224.findStatic();
                            return null;
                            v238 = new Class[3];
                            v238[0] = Object.class;
                            v238[1] = Long.TYPE;
                            v238[2] = Long.TYPE;
                            v247 = MethodType.methodType();
                            v249 = new Object[3];
                            v249[0] = v224;
                            v249[1] = "H";
                            v249[2] = v247;
                            v388 = InternalUtil.invokeMethodHandle();
                            v388 = InternalUtil.spreadOf();
                            v255 = NewGlobalRef(v388);
                            v388 = sub_46EF4360ED20(a1, 60557, v255);
                        }
                        v145 = new Object[3];
                        v145[0] = v115;
                        // label LABEL_218:
                        v214 = Long.valueOf();
                        v145[1] = v214;
                        v215 = Long.valueOf();
                        v145[2] = v215;
                        v219 = InternalUtil.invokeSpread();
                        if (v219 != 0) {
                            // label LABEL_226:
                            v220 = env;
                            // label LABEL_309:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // goto LABEL_227;
                    }
                    if (((int)(NativeSupport.raw(60556, v388))) != 0) {
                        // label LABEL_134:
                        v121 = env;
                        v122 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v122[0] = v115;
                        v128 = Long.valueOf();
                        v122[1] = v128;
                        v129 = Long.valueOf();
                        v122[2] = v129;
                        v133 = InternalUtil.invokeSpread();
                        if (v133 != 0) {
                            Throw();
                        } else {
                            v327 = env;
                            if (NullPointerException.class == 0) {
                                v137 = NativeSupport.raw(a1);
                                // goto LABEL_211;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_151;
                        // goto LABEL_210;
                    }
                    // label LABEL_151:
                    v137 = NativeSupport.exceptionOccurred();
                    // label LABEL_211:
                    v143 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_307;
                    }
                    v134 = NativeSupport.raw(a1, v137, NumberFormatException.class);
                    // goto LABEL_213;
                    v121 = env;
                    if (Class.class == 0) {
                        // goto LABEL_210;
                    }
                    v181 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v121 = env;
                    // label LABEL_210:
                    v137 = NativeSupport.raw(a1);
                    // goto LABEL_211;
                    NativeSupport.raw(a1, v181, 2, v184);
                    if (methodType == 0) {
                        // goto LABEL_151;
                    }
                    v188 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_151;
                    }
                    // goto LABEL_151;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_151;
                    }
                    v190 = env;
                    if (self.findStatic == 0) {
                        v137 = NativeSupport.raw(a1);
                        // goto LABEL_211;
                    }
                    v380 = NativeSupport.raw(a1, "c");
                    v136.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_151;
                    }
                    if (NumberFormatException.class == 0) {
                        // label LABEL_367:
                        NativeSupport.exceptionOccurred();
                        // goto LABEL_277;
                    }
                    v196 = env;
                    v197 = NativeSupport.raw(a1, 3, Class.class, 0, v380, v188, MethodHandles.Lookup.class, v388);
                    v196 = env;
                    NativeSupport.raw(a1, v197, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_209;
                    }
                    v202 = env;
                    if (Long.TYPE == 0) {
                        v208 = NativeSupport.raw(a1);
                        // goto LABEL_378;
                    }
                    v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v197[1] = v204;
                    v197[2] = Long.TYPE;
                    // label LABEL_209:
                    // label LABEL_378:
                    if ((v208 instanceof NumberFormatException) == 0) {
                        // goto LABEL_387;
                    }
                    // goto LABEL_215;
                    v196 = env;
                    v365 = NativeSupport.raw(a1, 3, Object.class, 0, v197);
                    v365[0] = v136;
                    v365[1] = "H";
                    v365[2] = v207;
                    v388 = InternalUtil.invokeMethodHandle();
                    v388 = InternalUtil.spreadOf();
                    v371 = NewGlobalRef(v388);
                    v388 = sub_46EF4360ED20(a1, 60556, v371);
                    // goto LABEL_134;
                    // goto LABEL_209;
                    v208 = NativeSupport.raw(a1);
                    // goto LABEL_378;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v115 = NativeSupport.exceptionOccurred();
            // goto LABEL_131;
        }
        // label LABEL_44:
        v41 = v25 ^ 0x23B93F59AE87;
        if (v39 == 0) {
            if (((int)(NativeSupport.raw(60558, v394))) != 0) {
            } else {
                __rdtsc();
                v110 = NativeSupport.newString(&126);
                if (String.class == 0) {
                    // goto LABEL_154;
                }
                if (self.intern == 0) {
                    // goto LABEL_154;
                }
                v394 = v110.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v112 = NewGlobalRef(v394);
                v90 = sub_46EF4360ED20(a1, 60558, v112);
            }
            if (v208 != 0) {
                v92 = ((int)(v208.startsWith(v90))) == 0;
                if (v92) {
                    // goto LABEL_45;
                }
                if (arg0[1] != 0) {
                    v94 = arg0[1].substring(1);
                    if (v25 < 2) {
                        v95 = -(v25 != 1);
                    }
                    if (v25 < 2) {
                        // label LABEL_102:
                        return null;
                        v100 = arg0[1].substring(1);
                        v101 = arg0[1].substring(1);
                        v390 = 2;
                        if ((arg0[1].substring(1)) != 0) {
                            v101[0] = /*value unresolved*/ null;
                            v102 = arg0[1].substring(1);
                            v103 = arg0[1].substring(1);
                            if ((arg0[1].substring(1)) != 0) {
                                v103[0] = /*value unresolved*/ null;
                                v107 = Long.valueOf(v41);
                                v41[0] = /*value unresolved*/ null;
                                // goto LABEL_57;
                                return null;
                            }
                        }
                        // label LABEL_305:
                        // label LABEL_229:
                        return null;
                        return null;
                    }
                    if (((int)((int)(sub_46EF4360F560(a1, v41)))) == 0) {
                        // goto LABEL_102;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_289;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_289;
                    }
                    v260 = env;
                    return null;
                    // goto LABEL_289;
                    // goto LABEL_366;
                    v256 = NativeSupport.exceptionOccurred();
                    v118 = env;
                    if ((NativeSupport.raw(a1, v256, NumberFormatException.class)) == 0) {
                        v276 = v256 instanceof NumberFormatException;
                        // goto LABEL_292;
                    }
                    if (((int)(NativeSupport.raw(60561, v388))) != 0) {
                        // label LABEL_263:
                        v260 = env;
                        v261 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v261[0] = v256;
                        if (Long.class == 0) {
                            // goto LABEL_289;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_289;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_289;
                        }
                        v267 = Long.valueOf();
                        v261[1] = v267;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_289;
                        }
                        v268 = Long.valueOf();
                        v261[2] = v268;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_289;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_289;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_289;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_289;
                        }
                        v272 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_289;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_289;
                        }
                        if (v272 != 0) {
                            Throw();
                            // label LABEL_289:
                            v279 = NativeSupport.exceptionOccurred();
                            // goto LABEL_290;
                        }
                        v375 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_289;
                        v279 = NativeSupport.raw(a1);
                        // label LABEL_290:
                        v143 = env;
                        v276 = NativeSupport.raw(a1, v279, NumberFormatException.class);
                        // label LABEL_292:
                        if (v276 != 0) {
                            // goto LABEL_294;
                        }
                        // label LABEL_308:
                        v220 = env;
                        // goto LABEL_309;
                        // label LABEL_307:
                        NativeSupport.raw(a1);
                        // goto LABEL_308;
                        // label LABEL_366:
                        v279 = NativeSupport.raw(a1);
                        // goto LABEL_290;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_289;
                    }
                    if (lookup == 0) {
                        // goto LABEL_289;
                    }
                    v278 = Object.lookup();
                    // goto LABEL_289;
                    v260 = env;
                    if (Class.class == 0) {
                        // goto LABEL_366;
                    }
                    v329 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v260 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_366;
                    }
                    NativeSupport.raw(a1, v329, 0, MethodHandles.Lookup.class);
                    v260 = env;
                    if (String.class == 0) {
                        // goto LABEL_366;
                    }
                    NativeSupport.raw(a1, v329, 1, String.class);
                    v260 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_366;
                    }
                    NativeSupport.raw(a1, v329, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_289;
                    }
                    v336 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_289;
                    }
                    // goto LABEL_289;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_289;
                    }
                    v338 = env;
                    if (self.findStatic == 0) {
                        v279 = NativeSupport.raw(a1);
                        // goto LABEL_290;
                    }
                    v384 = NativeSupport.raw(a1, "c");
                    v278.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_289;
                    }
                    v344 = env;
                    v345 = NativeSupport.raw(a1, 3, Class.class, 0, v384, v336, MethodHandles.Lookup.class, v388);
                    v344 = env;
                    NativeSupport.raw(a1, v345, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_365;
                    }
                    v350 = env;
                    if (Long.TYPE == 0) {
                        v363 = NativeSupport.raw(a1);
                        // goto LABEL_385;
                    }
                    v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v345[1] = v352;
                    v345[2] = Long.TYPE;
                    // label LABEL_365:
                    // goto LABEL_385;
                    v344 = env;
                    v357 = NativeSupport.raw(a1, 3, Object.class, 0, v345);
                    v357[0] = v278;
                    v357[1] = "H";
                    v357[2] = v355;
                    v388 = InternalUtil.invokeMethodHandle();
                    v388 = InternalUtil.spreadOf();
                    v378 = NewGlobalRef(v388);
                    v388 = sub_46EF4360ED20(a1, 60561, v378);
                    // goto LABEL_263;
                    // goto LABEL_365;
                    v363 = NativeSupport.raw(a1);
                    // label LABEL_385:
                    if ((v363 instanceof NumberFormatException) != 0) {
                        // label LABEL_294:
                        if (((int)(NativeSupport.raw(60562, v388))) == 0) {
                            v294 = Object.lookup();
                            return null;
                            v296 = new Class[3];
                            v296[0] = MethodHandles.Lookup.class;
                            v296[1] = String.class;
                            v296[2] = MethodType.class;
                            v303 = MethodType.methodType();
                            return null;
                            v294.findStatic();
                            return null;
                            v308 = new Class[3];
                            v308[0] = Object.class;
                            v308[1] = Long.TYPE;
                            v308[2] = Long.TYPE;
                            v317 = MethodType.methodType();
                            v319 = new Object[3];
                            v319[0] = v294;
                            v319[1] = "H";
                            v319[2] = v317;
                            v388 = InternalUtil.invokeMethodHandle();
                            v388 = InternalUtil.spreadOf();
                            v325 = NewGlobalRef(v388);
                            v388 = sub_46EF4360ED20(a1, 60562, v325);
                        }
                        v282 = new Object[3];
                        v282[0] = v363;
                        v287 = Long.valueOf();
                        v282[1] = v287;
                        v288 = Long.valueOf();
                        v282[2] = v288;
                        v292 = InternalUtil.invokeSpread();
                        if (v292 == 0) {
                            // goto LABEL_305;
                        }
                        // goto LABEL_226;
                    }
                    // label LABEL_387:
                    v220 = env;
                    // goto LABEL_309;
                    // goto LABEL_367;
                    // label LABEL_276:
                    NativeSupport.raw(a1);
                    // label LABEL_277:
                    // goto LABEL_308;
                }
                // goto LABEL_227;
            } else {
                v139 = env;
                if (NullPointerException.class == 0) {
                    v140 = NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_154:
            v140 = NativeSupport.exceptionOccurred();
            // label LABEL_155:
            v143 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_307;
            }
            if ((NativeSupport.raw(a1, v140, NumberFormatException.class)) == 0) {
                // goto LABEL_308;
            }
            if (((int)(NativeSupport.raw(60559, v388))) == 0) {
                v148 = Object.lookup();
                return null;
                v150 = new Class[3];
                v150[0] = MethodHandles.Lookup.class;
                v150[1] = String.class;
                v150[2] = MethodType.class;
                v157 = MethodType.methodType();
                return null;
                v148.findStatic();
                return null;
                v162 = new Class[3];
                v162[0] = Object.class;
                v162[1] = Long.TYPE;
                v162[2] = Long.TYPE;
                v171 = MethodType.methodType();
                v173 = new Object[3];
                v173[0] = v148;
                v173[1] = "H";
                v173[2] = v171;
                v388 = InternalUtil.invokeMethodHandle();
                v388 = InternalUtil.spreadOf();
                v179 = NewGlobalRef(v388);
                v388 = sub_46EF4360ED20(a1, 60559, v179);
            }
            v145 = new Object[3];
            v145[0] = v140;
            // goto LABEL_218;
        }
        // label LABEL_45:
        0x782323380F87C9D6 = v140;
        return null;
        v390 = 2;
        if (v25 == 0) {
            // goto LABEL_305;
        }
        v25[0] = /*value unresolved*/ null;
        if (0x782323380F87C9D6 == 0) {
            // goto LABEL_305;
        }
        0x782323380F87C9D6[0] = /*value unresolved*/ null;
        v50 = Long.valueOf(v41);
        v41[0] = /*value unresolved*/ null;
        // label LABEL_57:
    }

    // native EA: 0x46ef4239a370  (([Ljava/lang/Object;)Ljava/lang/Integer;)
    // lift confidence: low
    private static Integer f(Object[] arg0) {
            byte v7;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            byte v35;
            long v41;
            long v51;
            long v53;
            long v60;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v90;
            long v91;
            long v94;
            long v99;
            long v100;
            Object[] v102 = new Object[10];

        if (arg0 == 0) {
            // goto LABEL_48;
        }
        if (arg0.length <= 0) {
            // label LABEL_49:
            // goto LABEL_52;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_51:
            // label LABEL_52:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_48;
        }
        v100 = arg0[0].longValue();
        if (arg0 == 0) {
            // label LABEL_48:
            // goto LABEL_52;
        }
        if ((2 >= arg0.length) || (2 < 0)) {
            // goto LABEL_49;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_51;
        }
        v18 = WX.a ^ v100;
        if (((int)(NativeSupport.raw(60551, stack))) == 0) {
            v51 = Object.lookup();
            return null;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v51.findStatic();
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v51;
            v79[1] = "H";
            v79[2] = v77;
            v85 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v99 = (int)(v30.booleanValue());
        v100 = 1;
        if ((((int)v100) >= arg0.length) || (((int)v100) < 0)) {
            // label LABEL_84:
            v90 = env;
            if (ArrayIndexOutOfBoundsException.class == 0) {
                v91 = NativeSupport.raw(a1);
                // goto LABEL_88;
            }
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_86;
        }
        v99 = arg0[v100];
        if (String.class == 0) {
            // goto LABEL_86;
        }
        v35 = v99 instanceof String;
        if (v35 == 0) {
            // goto LABEL_84;
        }
        if (String.class == 0) {
            // goto LABEL_86;
        }
        if (self.trim == 0) {
            // goto LABEL_86;
        }
        if (v99 == 0) {
            // label LABEL_100:
            // goto LABEL_84;
        }
        v99 = v99.trim();
        v41 = env;
        if (Integer.parseInt == 0) {
            // goto LABEL_94;
        }
        v99 = NativeSupport.raw(a1, Integer.class, Integer.parseInt, v99);
        v100 = v99;
        if ((v99 != 0) && (arg0[2] == 0)) {
            // label LABEL_43:
            v99 = v99;
            v41 = env;
            v99 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v99);
            return null;
            // goto LABEL_86;
            // label LABEL_94:
            v91 = NativeSupport.raw(a1);
            // goto LABEL_88;
            // goto LABEL_86;
        }
        if (Integer.class == 0) {
            // goto LABEL_86;
        }
        if (self.intValue == 0) {
            // goto LABEL_86;
        }
        if (v99 != 0) {
            v99 = v99.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            v100 = v99;
            // goto LABEL_43;
        }
        // goto LABEL_100;
        // label LABEL_86:
        v91 = NativeSupport.exceptionOccurred();
        // label LABEL_88:
        v94 = env;
        if ((NativeSupport.raw(a1, v91, NumberFormatException.class)) == 0) {
            // goto LABEL_92;
        }
    }

    // native EA: 0x46ef4239b380  ((JLa/sv;)V)
    // lift confidence: low
    private static void lambda$resumeCommand$0(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x4, CallStaticVoidMethodA x2, ExceptionCheck x621, ExceptionClear x1529, ExceptionOccurred x1519, GetArrayLength x33, GetStaticLongField x1, GetStaticObjectField x179, IsInstanceOf x1510, NewGlobalRef x61, NewIntArray x2, NewObjectArray x246, NewStringUTF x122, SetIntArrayRegion x33, SetObjectArrayElement x620, Throw x14, ThrowNew x22
        return;
    }

    // native EA: 0x46ef423e4b50  ((JLa/sv;)V)
    // lift confidence: low
    private static void lambda$pauseCommand$0(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x4, CallStaticVoidMethodA x2, ExceptionCheck x781, ExceptionClear x2069, ExceptionOccurred x2064, GetArrayLength x41, GetStaticLongField x1, GetStaticObjectField x227, IsInstanceOf x1932, NewGlobalRef x77, NewIntArray x2, NewObjectArray x310, NewStringUTF x154, SetIntArrayRegion x41, SetObjectArrayElement x780, Throw x3, ThrowNew x34
        return;
    }

    // native EA: 0x46ef424443d0  ((JLa/sv;)V)
    // lift confidence: low
    private static void lambda$stopCommand$0(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x2, CallStaticVoidMethodA x1, ExceptionCheck x426, GetArrayLength x23, GetStaticLongField x1, GetStaticObjectField x125, NewGlobalRef x42, NewIntArray x1, NewObjectArray x169, NewStringUTF x84, SetIntArrayRegion x23, SetObjectArrayElement x423, ThrowNew x25
        return;
    }

    // native EA: 0x46ef4245e0f0  ((JLa/sv;)V)
    // lift confidence: low
    private static void lambda$command$2(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x2, CallStaticObjectMethodA x8, CallStaticVoidMethodA x2, CallVoidMethodA x1, ExceptionCheck x1528, ExceptionClear x4556, ExceptionOccurred x4544, GetArrayLength x68, GetStaticLongField x1, GetStaticObjectField x427, IsInstanceOf x4519, NewGlobalRef x150, NewIntArray x3, NewObjectArray x603, NewStringUTF x300, SetIntArrayRegion x68, S
        return;
    }

    // native EA: 0x46ef42524b80  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$command$1(CFz arg0) {
        return;
    }

    // native EA: 0x46ef42524b90  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$command$0(CFz arg0) {
        return;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42524ba0  ((Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;)
    // lift confidence: high
    private static NumberFormatException a(NumberFormatException arg0) {
        return arg0;
    }

    // native EA: 0x46ef42524bb0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef42525340  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x26BE;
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
        if (WX.class == 0) {
            // goto LABEL_186;
        }
        if (WX.c == 0) {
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
        if (WX.c == 0) {
            // goto LABEL_183;
        }
        v129 = WX.c.get(v9);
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
        if (WX.class == 0) {
            // goto LABEL_23;
        }
        if (WX.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (WX.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, WX.class, WX.d);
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
        if (((int)(NativeSupport.raw(60762, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 60762, v84);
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
        if (((int)(NativeSupport.raw(60764, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 60764, v108);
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
                    v129 = NativeSupport.raw(a1, WX.class, WX.d);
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
                                    if (WX.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= WX.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(60767, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 60767, v112);
                                    }
                                    if (WX.b[0] == 0) {
                                        break;
                                    }
                                    v129 = WX.b[0].getBytes(v106);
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
                                    v129 = WX.a(v129);
                                    if (WX.c == 0) {
                                        break;
                                    }
                                    v129 = WX.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(60766, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x580057002F0061);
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
                v30 = sub_46EF4360ED20(a1, 60766, v58);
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

    // native EA: 0x46ef42527040  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef42527140  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = WX.a(v67);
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

    // native EA: 0x46ef42527c80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (WX.class == 0) {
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
        if (WX.class == 0) {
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
        if (((int)(NativeSupport.raw(60773, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 60773, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(60774, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 60774, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(60775, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 60775, v82);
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
            super.<init>(v89, WX.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef42528e30  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6EA7;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (WX.f == 0) {
            // goto LABEL_206;
        }
        v158 = WX.f.get(v9);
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
        if (WX.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= WX.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(WX.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(WX.e, v40, 2);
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
        if (WX.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = WX.g.get(v158);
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
            if (((int)(NativeSupport.raw(60778, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 60778, v119);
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
            if (((int)(NativeSupport.raw(60780, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 60780, v125);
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
                        if (((int)(NativeSupport.raw(60782, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x580057002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 60782, v155);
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
            if (WX.class == 0) {
                // goto LABEL_185;
            }
            if (WX.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (WX.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, WX.class, WX.g);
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
        if (WX.f == 0) {
            // goto LABEL_206;
        }
        v158 = WX.f.putIfAbsent(v9);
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

    // native EA: 0x46ef4252b110  ((IJIIJ)I)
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

    // native EA: 0x46ef4252b1e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = WX.b(v73);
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

    // native EA: 0x46ef4252bde0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (WX.class == 0) {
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
        if (((int)(NativeSupport.raw(60786, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 60786, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(60787, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 60787, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(60788, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 60788, v86);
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

    // native EA: 0x46ef4252d050  ((JJ)I)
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
        if (WX.class == 0) {
            // goto LABEL_138;
        }
        if (WX.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (WX.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= WX.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (WX.i[0] != 0) {
            // goto LABEL_7;
        }
        if (WX.class == 0) {
            // goto LABEL_138;
        }
        if (WX.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (WX.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= WX.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((WX.h[0] != 0) && ((WX.h[0] instanceof String) != 0)) {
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
                    v62 = ((-10) + ((v5 >> 35) & 0x7F)) + ((((-10) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = WX.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (WX.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = WX.h[0].toCharArray();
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
                        if (WX.class == 0) {
                            break;
                        }
                        if (WX.i == 0) {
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
                        if (WX.i == 0) {
                            // goto LABEL_135;
                        }
                        WX.i[(int)v6] = v50;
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

    // native EA: 0x46ef4252df10  (()V)
    // lift confidence: low
    private static void a() {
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
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;
            long v151;
            long v152;
            long v153;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;
            long v159;
            long v160;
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
            Object[] v178 = new Object[32];
            Object[] v189 = new Object[4];
            Object[] v191 = new Object[4];
            Object[] v193 = new Object[5];
            Object[] v196 = new Object[5];
            Object[] v199 = new Object[7];
            Object[] v222 = new Object[8];
            Object[] v235 = new Object[4];
            Object[] v236 = new Object[6];
            Object[] v237 = new Object[6];
            Object[] v238 = new Object[6];
            Object[] v239 = new Object[6];
            Object[] v240 = new Object[6];
            Object[] v241 = new Object[6];
            Object[] v242 = new Object[6];
            Object[] v243 = new Object[11];

        if (((int)(NativeSupport.raw(60789, v175))) != 0) {
            if (WX.h == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x770014004B0074);
            v175 = v35.intern();
            v37 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(env, 60789, v37);
            if (WX.h == 0) {
                // goto LABEL_70;
            }
        }
        WX.h[0] = v175;
        if (((int)(NativeSupport.raw(60790, v174))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x19005300400042);
            v174 = v39.intern();
            v41 = NewGlobalRef(v174);
            v174 = sub_46EF4360ED20(env, 60790, v41);
        }
        WX.h[1] = v174;
        if (((int)(NativeSupport.raw(60791, v173))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x110014001A0058);
            v173 = v42.intern();
            v44 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(env, 60791, v44);
        }
        WX.h[2] = v173;
        WX.h[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(60792, v172))) != 0) {
            if (WX.i == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v172 = v45.intern();
            v47 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(env, 60792, v47);
            if (WX.i == 0) {
                // goto LABEL_70;
            }
        }
        WX.i[3] = v172;
        if (((int)(NativeSupport.raw(60793, v171))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x17004D00600077);
            v171 = v48.intern();
            v50 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(env, 60793, v50);
        }
        WX.h[4] = v171;
        if (((int)(NativeSupport.raw(60794, v170))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v170 = v51.intern();
            v53 = NewGlobalRef(v170);
            v170 = sub_46EF4360ED20(env, 60794, v53);
        }
        WX.h[5] = v170;
        if (((int)(NativeSupport.raw(60795, v169))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x4F00350052005C);
            v169 = v54.intern();
            v56 = NewGlobalRef(v169);
            v169 = sub_46EF4360ED20(env, 60795, v56);
        }
        WX.h[6] = v169;
        if (((int)(NativeSupport.raw(60796, v168))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v168 = v57.intern();
            v59 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(env, 60796, v59);
        }
        WX.h[7] = v168;
        if (((int)(NativeSupport.raw(60797, v167))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x7F00170025003A);
            v167 = v60.intern();
            v62 = NewGlobalRef(v167);
            v167 = sub_46EF4360ED20(env, 60797, v62);
        }
        WX.h[8] = v167;
        if (((int)(NativeSupport.raw(60798, v166))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(&0x430044000E0064);
            v166 = v63.intern();
            v65 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(env, 60798, v65);
        }
        WX.h[9] = v166;
        if (((int)(NativeSupport.raw(60799, v165))) != 0) {
        } else {
            __rdtsc();
            v66 = NativeSupport.newString(&0x4A00200070001C);
            v165 = v66.intern();
            v68 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(env, 60799, v68);
        }
        WX.h[10] = v165;
        if (((int)(NativeSupport.raw(60800, v164))) != 0) {
        } else {
            __rdtsc();
            v69 = NativeSupport.newString(&0x54001400670078);
            v164 = v69.intern();
            v71 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(env, 60800, v71);
        }
        WX.h[11] = v164;
        WX.h[12] = Integer.TYPE;
        if (((int)(NativeSupport.raw(60801, v163))) != 0) {
            if (WX.i != 0) {
                // goto LABEL_57;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v72 = NativeSupport.newString(stack);
            v163 = v72.intern();
            v74 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(env, 60801, v74);
            if (WX.i != 0) {
                // label LABEL_57:
                WX.i[12] = v163;
                if (((int)(NativeSupport.raw(60802, v162))) != 0) {
                } else {
                    __rdtsc();
                    v75 = NativeSupport.newString(&0x53006A00790016);
                    v162 = v75.intern();
                    v77 = NewGlobalRef(v162);
                    v162 = sub_46EF4360ED20(env, 60802, v77);
                }
                WX.h[13] = v162;
                if (((int)(NativeSupport.raw(60803, v161))) != 0) {
                } else {
                    __rdtsc();
                    v78 = NativeSupport.newString(&1572885);
                    v161 = v78.intern();
                    v80 = NewGlobalRef(v161);
                    v161 = sub_46EF4360ED20(env, 60803, v80);
                }
                WX.h[14] = v161;
                if (((int)(NativeSupport.raw(60804, v160))) != 0) {
                } else {
                    __rdtsc();
                    v81 = NativeSupport.newString(&393302);
                    v160 = v81.intern();
                    v83 = NewGlobalRef(v160);
                    v160 = sub_46EF4360ED20(env, 60804, v83);
                }
                WX.h[15] = v160;
                if (((int)(NativeSupport.raw(60805, v159))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v159 = v85.intern();
                    v87 = NewGlobalRef(v159);
                    v159 = sub_46EF4360ED20(env, 60805, v87);
                }
                WX.h[16] = v159;
                if (((int)(NativeSupport.raw(60806, v158))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v158 = v89.intern();
                    v91 = NewGlobalRef(v158);
                    v158 = sub_46EF4360ED20(env, 60806, v91);
                }
                WX.h[17] = v158;
                if (((int)(NativeSupport.raw(60807, v157))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v157 = v93.intern();
                    v95 = NewGlobalRef(v157);
                    v157 = sub_46EF4360ED20(env, 60807, v95);
                }
                WX.h[18] = v157;
                if (((int)(NativeSupport.raw(60808, v156))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v156 = v97.intern();
                    v99 = NewGlobalRef(v156);
                    v156 = sub_46EF4360ED20(env, 60808, v99);
                }
                WX.h[19] = v156;
                if (((int)(NativeSupport.raw(60809, v155))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v101 = NativeSupport.newString(stack);
                    v155 = v101.intern();
                    v103 = NewGlobalRef(v155);
                    v155 = sub_46EF4360ED20(env, 60809, v103);
                }
                WX.h[20] = v155;
                if (((int)(NativeSupport.raw(60810, v154))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v154 = v105.intern();
                    v107 = NewGlobalRef(v154);
                    v154 = sub_46EF4360ED20(env, 60810, v107);
                }
                WX.h[21] = v154;
                if (((int)(NativeSupport.raw(60811, v153))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(stack);
                    v153 = v109.intern();
                    v111 = NewGlobalRef(v153);
                    v153 = sub_46EF4360ED20(env, 60811, v111);
                }
                WX.h[22] = v153;
                if (((int)(NativeSupport.raw(60812, v152))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v113 = NativeSupport.newString(stack);
                    v152 = v113.intern();
                    v115 = NewGlobalRef(v152);
                    v152 = sub_46EF4360ED20(env, 60812, v115);
                }
                WX.h[23] = v152;
                if (((int)(NativeSupport.raw(60813, v151))) != 0) {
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
                    v117 = NativeSupport.newString(&0x55005700270018);
                    v151 = v117.intern();
                    v119 = NewGlobalRef(v151);
                    v151 = sub_46EF4360ED20(env, 60813, v119);
                }
                WX.h[24] = v151;
                if (((int)(NativeSupport.raw(60814, v150))) != 0) {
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
                    v121 = NativeSupport.newString(stack);
                    v150 = v121.intern();
                    v123 = NewGlobalRef(v150);
                    v150 = sub_46EF4360ED20(env, 60814, v123);
                }
                WX.h[25] = v150;
                if (((int)(NativeSupport.raw(60816, v149))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v125 = NativeSupport.newString(stack);
                    v149 = v125.intern();
                    v127 = NewGlobalRef(v149);
                    v149 = sub_46EF4360ED20(env, 60816, v127);
                }
                WX.h[26] = v149;
                if (((int)(NativeSupport.raw(60817, v148))) != 0) {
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
                    v129 = NativeSupport.newString(&0x3E005C006D005B);
                    v148 = v129.intern();
                    v131 = NewGlobalRef(v148);
                    v148 = sub_46EF4360ED20(env, 60817, v131);
                }
                WX.h[27] = v148;
                if (((int)(NativeSupport.raw(60819, v147))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v133 = NativeSupport.newString(stack);
                    v147 = v133.intern();
                    v135 = NewGlobalRef(v147);
                    v147 = sub_46EF4360ED20(env, 60819, v135);
                }
                WX.h[28] = v147;
                if (((int)(NativeSupport.raw(60820, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v137 = NativeSupport.newString(stack);
                    v146 = v137.intern();
                    v139 = NewGlobalRef(v146);
                    v146 = sub_46EF4360ED20(env, 60820, v139);
                }
                WX.h[29] = v146;
                if (((int)(NativeSupport.raw(60821, v145))) != 0) {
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
                    v141 = NativeSupport.newString(&0x59002F005B007C);
                    v145 = v141.intern();
                    v143 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 60821, v143);
                }
                WX.h[30] = v145;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef425310c0  ((JJ)Ljava/lang/Class;)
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

        v53 = WX.a(arg0);
        v54 = v53;
        if (WX.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= WX.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((WX.h[0] == 0) || (v15 = WX.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((WX.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (WX.class == 0) {
            // goto LABEL_41;
        }
        if (WX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (WX.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, WX.class, WX.i);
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
        if (WX.class == 0) {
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
        if (WX.class == 0) {
            // goto LABEL_41;
        }
        if (WX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, WX.class, WX.h);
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

    // native EA: 0x46ef425318a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42531d20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (WX.class == 0) {
            // goto LABEL_4;
        }
        if (WX.a == 0) {
            // goto LABEL_4;
        }
        v30 = WX.a(arg0);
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
                if (WX.class == 0) {
                    // goto LABEL_4;
                }
                if (WX.b == 0) {
                    // goto LABEL_4;
                }
                v30 = WX.b(v30);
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

    // native EA: 0x46ef42532100  ((JJ)Ljava/lang/reflect/Field;)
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

        if (WX.class == 0) {
            // goto LABEL_4;
        }
        if (WX.a == 0) {
            // goto LABEL_4;
        }
        v150 = WX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WX.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (WX.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= WX.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (WX.h[0] != 0) {
            v16 = WX.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (WX.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (WX.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < WX.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (WX.i[0] != 0) {
                        v150 = WX.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (WX.i[0] != 0) {
                            v150 = WX.i[0].substring(v151);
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
                            if (WX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (WX.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = WX.b(v150);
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
                            if (WX.i[0] != 0) {
                                v150 = WX.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (WX.i[0] != 0) {
                                    v150 = WX.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (WX.i[0] != 0) {
                                        v150 = WX.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = WX.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (WX.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = WX.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (WX.h == 0) {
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
                                                if (WX.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                WX.h[(int)v151] = v124;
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
                                                        if (WX.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (WX.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = WX.b(v150);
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
                                            if (WX.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = WX.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(60815, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 60815, v94);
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
                                                if (((int)(NativeSupport.raw(60818, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 60818, v148);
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
                                            if (WX.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = WX.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = WX.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (WX.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (WX.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = WX.b(&0x42DC2A7DFA8D5);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = WX.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (WX.class == 0) {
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
        v108 = WX.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (WX.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = WX.h[0].getKey();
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

    // native EA: 0x46ef425340e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42534860  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (WX.class == 0) {
            // goto LABEL_4;
        }
        if (WX.a == 0) {
            // goto LABEL_4;
        }
        v37 = WX.a(arg0);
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
                if (WX.class == 0) {
                    // goto LABEL_4;
                }
                if (WX.b == 0) {
                    // goto LABEL_4;
                }
                v37 = WX.b(v37);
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

    // native EA: 0x46ef42534cc0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (WX.class == 0) {
            // goto LABEL_4;
        }
        if (WX.a == 0) {
            // goto LABEL_4;
        }
        v315 = WX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WX.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (WX.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= WX.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((WX.h[0] == 0) || (v16 = WX.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = WX.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (WX.h[0] != 0) {
                v315 = WX.h[0].getKey();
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
        if (WX.class == 0) {
            // goto LABEL_4;
        }
        if (WX.b == 0) {
            // goto LABEL_4;
        }
        v315 = WX.b(v315);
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
                if (WX.class == 0) {
                    // goto LABEL_4;
                }
                if (WX.b == 0) {
                    // goto LABEL_4;
                }
                v315 = WX.b(v315);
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
        if (WX.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (WX.a == 0) {
                // goto LABEL_4;
            }
            v315 = WX.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(60822, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 60822, v105);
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
                v315 = WX.b(&0x42DC2A7DFA8D5);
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
                            if (WX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (WX.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = WX.b(v315);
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
                        if (WX.h == 0) {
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
                        if (WX.h == 0) {
                            // goto LABEL_289;
                        }
                        WX.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(60823, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 60823, v172);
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
                        if (((int)(NativeSupport.raw(60824, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 60824, v197);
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
                        if (WX.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = WX.h[0].getName();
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
                        if (WX.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = WX.h[0].getName();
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
                                if (((int)(NativeSupport.raw(60825, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 60825, v223);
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
                        if (WX.class == 0) {
                            // goto LABEL_4;
                        }
                        if (WX.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = WX.b(&0x42DC2A7DFA8D5);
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
            if (WX.class == 0) {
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

    // native EA: 0x46ef425381e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 199) {
            if ((((int)v138) != 79) && (((int)v138) != 82)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 233) || (((int)v138) == 200)) {
            // label LABEL_11:
            if (WX.class == 0) {
                // goto LABEL_22;
            }
            if (WX.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (WX.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, WX.class, WX.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (WX.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, WX.class, WX.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (WX.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, WX.class, WX.a, arg4);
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
                        case 79:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 82:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 200:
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
        if (WX.class == 0) {
            // goto LABEL_22;
        }
        if (WX.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, WX.class, WX.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (WX.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, WX.class, WX.h);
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
        if (WX.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, WX.class, WX.a, arg4);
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
                                if (v138 == 72) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 186) {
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
        if (((int)(NativeSupport.raw(60829, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 60829, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(60830, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 60830, v110);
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
        if (((int)(NativeSupport.raw(60831, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 60831, v113);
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

    // native EA: 0x46ef4253a000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = WX.a(arg0);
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

    // native EA: 0x46ef4253a680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (WX.class == 0) {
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
        if (WX.class == 0) {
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
        if (((int)(NativeSupport.raw(60826, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 60826, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(60827, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 60827, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(60828, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 60828, v79);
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
            super.<init>(v86, WX.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef4253b830  (()V)
    // lift confidence: low
    private static void _d9edb967ba2006f46fc6eeebcdb70d57() {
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
            Object[] v478 = new Object[6];
            Object[] v479 = new Object[16];
            Object[] v481 = new Object[63];
            Object[] v483 = new Object[153];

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
        if (odd.ex == 0) {
            // goto LABEL_4;
        }
        v361 = odd.ex(v361);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WX.class == 0) {
            // goto LABEL_4;
        }
        if (WX.a == 0) {
            // goto LABEL_4;
        }
        WX.a = v361;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v361 = 31;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v361 = new Object[(int)v361];
        if (v361 == 0) {
            // goto LABEL_4;
        }
        if (WX.h == 0) {
            // goto LABEL_4;
        }
        WX.h = v361;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v361 = 31;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v361 = new String[(int)v361];
        if (v361 == 0) {
            // goto LABEL_4;
        }
        if (WX.i == 0) {
            // goto LABEL_4;
        }
        WX.i = v361;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WX.a == 0) {
            // goto LABEL_4;
        }
        WX.a();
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
        if (WX.class == 0) {
            // goto LABEL_4;
        }
        if (WX.d == 0) {
            // goto LABEL_4;
        }
        WX.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WX.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = WX.a ^ 0x538495A0BF72;
        if (((int)(NativeSupport.raw(60837, v399))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 60837, v51);
        }
        v361 = Cipher.getInstance(v31);
        v362 = (int)(((int)(v361 >>> 32)) >>> 32);
        v362 = 2;
        if (((int)(NativeSupport.raw(60839, v398))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 60839, v54);
        }
        v363.m256i_i64[0] = v36;
        v363.m256i_i64[0] = SecretKeyFactory.getInstance(v363);
        v363.m256i_i32[2] = 8;
        v40 = new byte[8];
        v363.m256i_i64[1] = v40;
        if (v40 != 0) {
            v363.m256i_i64[2] = v40;
            v363.m256i_i32[6] = 0;
            v42 = HIBYTE(WX.a);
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
            v361 = 9;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v361];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v361 = 0;
            if (((int)(NativeSupport.raw(60840, v397))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v397 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v397);
                v74 = sub_46EF4360ED20(env, 60840, v77);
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
                if (((int)(NativeSupport.raw(60851, v395))) != 0) {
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
                    v99 = sub_46EF4360ED20(env, 60851, v102);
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
                if (WX.class == 0) {
                    // goto LABEL_4;
                }
                if (WX.a == 0) {
                    // goto LABEL_4;
                }
                v362 = WX.a(v362);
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
                if (((int)(NativeSupport.raw(60847, v396))) != 0) {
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
                    v74 = sub_46EF4360ED20(env, 60847, v127);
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
                v363.m256i_i32[2] = 48;
                v131 = 48 + v130;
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
            v361 = v88 + 48;
            v117 = v88 + 48;
            v362 = __PAIR64__((int)(v361 >>> 32), v370);
            if ((v88 + 48) < ((int)v370)) {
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
            WX.b = v367;
            v143 = new ConcurrentHashMap();
            if (v143 != 0) {
                if (v143 == 0) {
                    // goto LABEL_374;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (WX.class == 0) {
                    // goto LABEL_4;
                }
                if (WX.c == 0) {
                    // goto LABEL_4;
                }
                WX.c = v143;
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
                if (WX.class == 0) {
                    // goto LABEL_4;
                }
                if (WX.g == 0) {
                    // goto LABEL_4;
                }
                WX.g = v150;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(60853, v394))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v156 = NativeSupport.newString(stack);
                    v394 = v156.intern();
                    v158 = NewGlobalRef(v394);
                    v155 = sub_46EF4360ED20(env, 60853, v158);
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
                if (((int)(NativeSupport.raw(60854, v393))) == 0) {
                    __rdtsc();
                    v164 = NativeSupport.newString(&4522052);
                    v393 = v164.intern();
                    v166 = NewGlobalRef(v393);
                    v163 = sub_46EF4360ED20(env, 60854, v166);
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
                                    v361 = 74;
                                    v198 = new long[74];
                                    if (v198 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v361 = 0;
                                    if (((int)(NativeSupport.raw(60857, v392))) != 0) {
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
                                    __rdtsc();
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
                                    v200 = sub_46EF4360ED20(env, 60857, v203);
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
                                        if (((int)(NativeSupport.raw(60866, v391))) != 0) {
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
                                        v217 = sub_46EF4360ED20(env, 60866, v220);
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
                                                                                            if (((int)(NativeSupport.raw(60867, v390))) != 0) {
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
                                                                                                v304 = sub_46EF4360ED20(env, 60867, v313);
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
                                                                                                WX.e = v198;
                                                                                                v354 = new ConcurrentHashMap();
                                                                                                if (v354 != 0) {
                                                                                                    if (v354 == 0) {
                                                                                                        // goto LABEL_374;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    WX.f = v354;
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
                                                                                        if (((int)(NativeSupport.raw(60868, v389))) != 0) {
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
                                                                                            v315 = sub_46EF4360ED20(env, 60868, v318);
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
