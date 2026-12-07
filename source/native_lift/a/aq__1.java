package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/aq
public class aq {

    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public aq() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef35dd6ea0  (()La/le;)
    // lift confidence: low
    public le Z() {
        // assembly fallback; JNI calls observed: CallObjectMethodA x15, CallStaticObjectMethodA x9, ExceptionCheck x131, ExceptionClear x159, ExceptionOccurred x169, GetStaticLongField x1, GetStaticObjectField x29, IsInstanceOf x151, NewGlobalRef x9, NewObjectArray x46, NewStringUTF x19, SetObjectArrayElement x119, Throw x2, ThrowNew x20
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef35de2080  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le S(Object[] arg0) {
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
            long v91;
            long v96;
            long v98;
            long v100;
            long v107;
            long v112;
            long v122;
            long v124;
            long v125;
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
        v14 = aq.a ^ v206;
        v205 = (int)(((int)(v14 >>> 32)) >>> 32);
        v205 = 13521;
        v206 = v14 ^ 0x51B7808056CFCDC6;
        if (((int)(NativeSupport.raw(58700, v204))) == 0) {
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
            v91 = &aBxes[2];
            v90[1] = v91;
            v90[2] = v88;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 58700, v96);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v205 = QX.E(v28);
        v206 = 32643;
        v207 = v14 ^ 0x47A25BC04E9A069B;
        if (((int)(NativeSupport.raw(58701, v204))) == 0) {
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
            v125 = &aBxes[2];
            v124[1] = v125;
            v124[2] = v122;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 58701, v130);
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
        v206 = v14 ^ 0x1E4E34365CC1;
        if (((int)(NativeSupport.raw(58702, v204))) == 0) {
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
            v204 = sub_46EF4360ED20(a1, 58702, v195);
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

    // native EA: 0x46ef35de4490  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le F(Object[] arg0) {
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
            long v61;
            long v64;
            long v72;
            long v84;
            long v92;
            long v93;
            long v98;
            long v100;
            long v102;
            long v110;
            long v116;
            long v122;
            long v125;
            long v126;
            long v129;
            long v131;
            long v135;
            long v139;
            long v147;
            long v149;
            long v156;
            long v161;
            long v171;
            long v173;
            long v174;
            long v179;
            long v181;
            long v183;
            long v190;
            long v195;
            long v205;
            long v207;
            long v208;
            long v213;
            long v215;
            long v217;
            long v223;
            long v237;
            long v239;
            long v240;
            long v243;
            long v248;
            long v250;
            long v259;
            long v262;
            long v264;
            long v267;
            long v270;
            long v278;
            long v285;
            long v288;
            long v292;
            long v300;
            long v302;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v318;
            long v320;

        v315 = 0;
        if (arg0 == 0) {
            // goto LABEL_129;
        }
        if (arg0.length <= 0) {
            // goto LABEL_132;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_132:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_129;
        }
        v314 = arg0[0].longValue();
        v14 = aq.a ^ v314;
        v313 = (int)(((int)(v14 >>> 32)) >>> 32);
        v313 = 27793;
        v314 = v14 ^ 0x1F3525BF19F9C2EF;
        if (((int)(NativeSupport.raw(58703, v308))) == 0) {
            v147 = Object.lookup();
            return null;
            v149 = new Class[3];
            v149[0] = MethodHandles.Lookup.class;
            v149[1] = String.class;
            v149[2] = MethodType.class;
            v156 = MethodType.methodType();
            v147.findStatic();
            return null;
            v161 = new Class[2];
            v161[0] = Integer.TYPE;
            v161[1] = Long.TYPE;
            v171 = MethodType.methodType();
            v173 = new Object[3];
            v173[0] = v147;
            v174 = &aBxes[2];
            v173[1] = v174;
            v173[2] = v171;
            v308 = InternalUtil.invokeMethodHandle();
            v308 = InternalUtil.spreadOf();
            v179 = NewGlobalRef(v308);
            v308 = sub_46EF4360ED20(a1, 58703, v179);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v313 = QX.E(v28);
        v314 = 16144;
        v315 = v14 ^ 0x7DB221C83F6F1161;
        if (((int)(NativeSupport.raw(58704, v308))) == 0) {
            v181 = Object.lookup();
            return null;
            v183 = new Class[3];
            v183[0] = MethodHandles.Lookup.class;
            v183[1] = String.class;
            v183[2] = MethodType.class;
            v190 = MethodType.methodType();
            return null;
            v181.findStatic();
            return null;
            v195 = new Class[2];
            v195[0] = Integer.TYPE;
            v195[1] = Long.TYPE;
            v205 = MethodType.methodType();
            v207 = new Object[3];
            v207[0] = v181;
            v208 = &aBxes[2];
            v207[1] = v208;
            v207[2] = v205;
            v308 = InternalUtil.invokeMethodHandle();
            v308 = InternalUtil.spreadOf();
            v213 = NewGlobalRef(v308);
            v308 = sub_46EF4360ED20(a1, 58704, v213);
        }
        v33 = new Object[2];
        v37 = Integer.valueOf();
        v33[0] = v37;
        v41 = Long.valueOf();
        v33[1] = v41;
        v45 = InternalUtil.invokeSpread();
        if (v313 == 0) {
            // goto LABEL_129;
        }
        v313 = v313.x(v45);
        v314 = 2170;
        v315 = v14 ^ 0x71CA9DAE6A56A608;
        if (((int)(NativeSupport.raw(58705, v308))) == 0) {
            v215 = Object.lookup();
            return null;
            v217 = new Class[3];
            v217[0] = MethodHandles.Lookup.class;
            v217[1] = String.class;
            v217[2] = MethodType.class;
            v223 = MethodType.methodType();
            return null;
            v215.findStatic();
            return null;
            v309 = new Class[2];
            v309[0] = Integer.TYPE;
            v309[1] = Long.TYPE;
            v237 = MethodType.methodType();
            v239 = new Object[3];
            v239[0] = v215;
            v240 = &aBxes[2];
            v239[1] = v240;
            v239[2] = v237;
            v308 = InternalUtil.invokeMethodHandle();
            v308 = InternalUtil.spreadOf();
            v243 = NewGlobalRef(v308);
            v308 = sub_46EF4360ED20(a1, 58705, v243);
        }
        v48 = new Object[2];
        v52 = Integer.valueOf();
        v48[0] = v52;
        v56 = Long.valueOf();
        v48[1] = v56;
        v61 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(58706, v308))) == 0) {
            v310 = Object.lookup();
            v248 = env;
            NativeSupport.raw(a1, Void.class);
            v250 = new Class[1];
            v250[0] = Object.class;
            v320 = MethodType.methodType();
            v259 = new Class[1];
            v262 = env;
            NativeSupport.raw(a1, v259, 0);
            v300 = (int)(((int)(v259 >>> 32)) >>> 32);
            v264 = MethodType.methodType();
            v300 = 6;
            v318 = MethodHandleNatives.linkMethodHandleConstant();
            v267 = new Class[1];
            v267[0] = CFz.class;
            v312 = MethodType.methodType();
            return null;
            v270 = new Class[6];
            v270[0] = MethodHandles.Lookup.class;
            v270[1] = String.class;
            v270[2] = MethodType.class;
            v270[3] = MethodType.class;
            v270[4] = MethodHandle.class;
            v270[5] = MethodType.class;
            v278 = MethodType.methodType();
            v310 = v310.findStatic();
            return null;
            v302 = new Class[0];
            v285 = MethodType.methodType();
            v288 = new Object[6];
            v288[0] = v310;
            v288[1] = "accept";
            v288[2] = v285;
            v288[3] = v320;
            v288[4] = v318;
            v288[5] = v312;
            v308 = InternalUtil.invokeMethodHandle();
            v308 = InternalUtil.spreadOf();
            v292 = NewGlobalRef(v308);
            v308 = sub_46EF4360ED20(a1, 58706, v292);
        }
        new Object[0];
        v64 = InternalUtil.invokeSpread();
        if (v313 == 0) {
            // goto LABEL_129;
        }
        v313 = v313.u(v61);
        v314 = v14 ^ 0x3E2049CB8803;
        if (((int)(NativeSupport.raw(58707, v308))) == 0) {
            v311 = Object.lookup();
            v72 = new Class[1];
            v72[0] = sv.class;
            v312 = MethodType.methodType();
            v84 = new Class[2];
            v84[0] = Long.TYPE;
            v84[1] = sv.class;
            v92 = MethodType.methodType();
            v93 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = new Class[1];
            v98[0] = sv.class;
            v100 = MethodType.methodType();
            return null;
            v102 = new Class[6];
            v102[0] = MethodHandles.Lookup.class;
            v102[1] = String.class;
            v102[2] = MethodType.class;
            v102[3] = MethodType.class;
            v102[4] = MethodHandle.class;
            v102[5] = MethodType.class;
            v110 = MethodType.methodType();
            return null;
            v311 = v311.findStatic();
            return null;
            v116 = new Class[1];
            v116[0] = Long.TYPE;
            v122 = MethodType.methodType();
            v125 = new Object[6];
            v125[0] = v311;
            v126 = &aBxes[2];
            v125[1] = v126;
            v125[2] = v122;
            v125[3] = v312;
            v125[4] = v93;
            v125[5] = v100;
            v308 = InternalUtil.invokeMethodHandle();
            v308 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v308);
            v308 = sub_46EF4360ED20(a1, 58707, v129);
        }
        v131 = new Object[1];
        v135 = Long.valueOf();
        v131[0] = v135;
        v139 = InternalUtil.invokeSpread();
        if (v313 == 0) {
            // label LABEL_129:
            // goto LABEL_132;
        }
        v313 = v313.Y(v139);
        if (v313 != 0) {
            v313 = v313.t();
            return null;
        }
        // goto LABEL_129;
    }

    // native EA: 0x46ef35de7cd0  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le D(Object[] arg0) {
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
            long v91;
            long v96;
            long v98;
            long v100;
            long v107;
            long v112;
            long v122;
            long v124;
            long v125;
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
        v14 = aq.a ^ v206;
        v205 = (int)(((int)(v14 >>> 32)) >>> 32);
        v205 = 29686;
        v206 = v14 ^ 0x60D30B56CCBF9015;
        if (((int)(NativeSupport.raw(58708, v204))) == 0) {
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
            v91 = &aBxes[2];
            v90[1] = v91;
            v90[2] = v88;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 58708, v96);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v205 = QX.E(v28);
        v206 = 9448;
        v207 = v14 ^ 0x3CC1DD09EF34706;
        if (((int)(NativeSupport.raw(58709, v204))) == 0) {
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
            v125 = &aBxes[2];
            v124[1] = v125;
            v124[2] = v122;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 58709, v130);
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
        v206 = v14 ^ 0x76E96ABD882F;
        if (((int)(NativeSupport.raw(58710, v204))) == 0) {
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
            v204 = sub_46EF4360ED20(a1, 58710, v195);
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

    // native EA: 0x46ef35dea0b0  (([Ljava/lang/Object;)La/le;)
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
            long v91;
            long v96;
            long v98;
            long v100;
            long v107;
            long v112;
            long v122;
            long v124;
            long v125;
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
        v14 = aq.a ^ v206;
        v205 = (int)(((int)(v14 >>> 32)) >>> 32);
        v205 = 31496;
        v206 = v14 ^ 0x5206145F0F0FD406;
        if (((int)(NativeSupport.raw(58711, v204))) == 0) {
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
            v91 = &aBxes[2];
            v90[1] = v91;
            v90[2] = v88;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 58711, v96);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v205 = QX.E(v28);
        v206 = 31162;
        v207 = v14 ^ 0x5A191DD2528756B1;
        if (((int)(NativeSupport.raw(58712, v204))) == 0) {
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
            v125 = &aBxes[2];
            v124[1] = v125;
            v124[2] = v122;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 58712, v130);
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
        v206 = v14 ^ 0x5B6EBDC59D65;
        if (((int)(NativeSupport.raw(58713, v204))) == 0) {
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
            v204 = sub_46EF4360ED20(a1, 58713, v195);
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

    // native EA: 0x46ef35dec490  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le U(Object[] arg0) {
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
            long v91;
            long v96;
            long v98;
            long v100;
            long v107;
            long v112;
            long v122;
            long v124;
            long v125;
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
        v14 = aq.a ^ v206;
        v205 = (int)(((int)(v14 >>> 32)) >>> 32);
        v205 = 32595;
        v206 = v14 ^ 0x547352075DDACFC3;
        if (((int)(NativeSupport.raw(58714, v204))) == 0) {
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
            v91 = &aBxes[2];
            v90[1] = v91;
            v90[2] = v88;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 58714, v96);
        }
        v16 = new Object[2];
        v20 = Integer.valueOf();
        v16[0] = v20;
        v24 = Long.valueOf();
        v16[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v205 = QX.E(v28);
        v206 = 23878;
        v207 = v14 ^ 0x60759579437EDCB;
        if (((int)(NativeSupport.raw(58715, v204))) == 0) {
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
            v125 = &aBxes[2];
            v124[1] = v125;
            v124[2] = v122;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 58715, v130);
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
        v206 = v14 ^ 0x587F2238661D;
        if (((int)(NativeSupport.raw(58716, v204))) == 0) {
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
            v204 = sub_46EF4360ED20(a1, 58716, v195);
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

    // native EA: 0x46ef35dee870  (([Ljava/lang/Object;)La/le;)
    // lift confidence: low
    private le V(Object[] arg0) {
            byte v7;
            long v20;
            long v22;
            long v26;
            long v30;
            long v34;
            long v40;
            long v42;
            long v46;
            long v50;
            long v54;
            long v57;
            long v61;
            long v65;
            long v68;
            long v70;
            long v77;
            long v89;
            long v105;
            long v110;
            long v112;
            long v114;
            long v122;
            long v128;
            long v142;
            long v146;
            long v147;
            long v150;
            long v152;
            long v156;
            long v160;
            long v164;
            long v168;
            long v176;
            long v178;
            long v185;
            long v190;
            long v200;
            long v202;
            long v203;
            long v208;
            long v210;
            long v212;
            long v218;
            long v223;
            long v233;
            long v235;
            long v236;
            long v241;
            long v243;
            long v245;
            long v251;
            long v256;
            long v266;
            long v268;
            long v269;
            long v272;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v290;
            long v291;
            long v292;
            long v293;

        v284 = 0;
        if (arg0 == 0) {
            // goto LABEL_153;
        }
        if (arg0.length <= 0) {
            // goto LABEL_154;
        }
        v7 = arg0[0] instanceof Integer;
        if (v7 == 0) {
            // label LABEL_156:
            // label LABEL_157:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_153;
        }
        v283 = arg0[0].intValue();
        v284 = 1;
        if (arg0 == 0) {
            // goto LABEL_153;
        }
        if ((((int)v284) >= arg0.length) || (((int)v284) < 0)) {
            // goto LABEL_154;
        }
        v283 = arg0[v284];
        if ((v283 instanceof Integer) == 0) {
            // label LABEL_160:
            // goto LABEL_156;
        }
        if (v283 == 0) {
            // goto LABEL_153;
        }
        v283 = v283.intValue();
        v284 = 2;
        if (arg0 == 0) {
            // goto LABEL_153;
        }
        if ((((int)v284) >= arg0.length) || (((int)v284) < 0)) {
            // label LABEL_154:
            // goto LABEL_157;
        }
        v283 = arg0[v284];
        if ((v283 instanceof Integer) == 0) {
            // goto LABEL_160;
        }
        if (v283 == 0) {
            // goto LABEL_153;
        }
        v283 = v283.intValue();
        v284 = 48;
        v283 = (int)v283;
        v282 = (((int)v283) | (((long)v283) << 48)) | (((long)v283) << 16);
        v20 = v282 ^ aq.a;
        v282 = (int)(((v282 ^ aq.a) >> 32) >>> 32);
        v285 = 48;
        v282 = 25054;
        v283 = v20 ^ 0x1A40727C8372B34D;
        if (((int)(NativeSupport.raw(58717, v281))) == 0) {
            v176 = Object.lookup();
            return null;
            v178 = new Class[3];
            v178[0] = MethodHandles.Lookup.class;
            v178[1] = String.class;
            v178[2] = MethodType.class;
            v185 = MethodType.methodType();
            v176.findStatic();
            return null;
            v190 = new Class[2];
            v190[0] = Integer.TYPE;
            v190[1] = Long.TYPE;
            v200 = MethodType.methodType();
            v202 = new Object[3];
            v202[0] = v176;
            v203 = &aBxes[2];
            v202[1] = v203;
            v202[2] = v200;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v208 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(env, 58717, v208);
        }
        v22 = new Object[2];
        v26 = Integer.valueOf();
        v22[0] = v26;
        v30 = Long.valueOf();
        v22[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v282 = QX.E(v34);
        v283 = 1;
        v40 = new String[(int)v283];
        if (v40 == 0) {
            return null;
        }
        v285 = 0;
        v286 = 23877;
        v287 = v20 ^ 0x7B3B1266C9A50FDA;
        if (((int)(NativeSupport.raw(58718, v281))) == 0) {
            v210 = Object.lookup();
            return null;
            v212 = new Class[3];
            v212[0] = MethodHandles.Lookup.class;
            v212[1] = String.class;
            v212[2] = MethodType.class;
            v218 = MethodType.methodType();
            return null;
            v210.findStatic();
            v223 = new Class[2];
            v223[0] = Integer.TYPE;
            v223[1] = Long.TYPE;
            v233 = MethodType.methodType();
            v235 = new Object[3];
            v235[0] = v210;
            v236 = &aBxes[2];
            v235[1] = v236;
            v235[2] = v233;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v241 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(env, 58718, v241);
        }
        v42 = new Object[2];
        v46 = Integer.valueOf();
        v42[0] = v46;
        v50 = Long.valueOf();
        v42[1] = v50;
        v54 = InternalUtil.invokeSpread();
        v40[(int)v285] = v54;
        if (v282 == 0) {
            // goto LABEL_153;
        }
        v282 = v282.o(v40);
        v283 = 21653;
        v284 = v20 ^ 0x2C5A9B2FB934860E;
        if (((int)(NativeSupport.raw(58719, v281))) == 0) {
            v243 = Object.lookup();
            return null;
            v245 = new Class[3];
            v245[0] = MethodHandles.Lookup.class;
            v245[1] = String.class;
            v245[2] = MethodType.class;
            v251 = MethodType.methodType();
            return null;
            v290 = v243.findStatic();
            return null;
            v256 = new Class[2];
            v256[0] = Integer.TYPE;
            v256[1] = Long.TYPE;
            v266 = MethodType.methodType();
            v268 = new Object[3];
            v268[0] = v243;
            v269 = &aBxes[2];
            v268[1] = v269;
            v268[2] = v266;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v272 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(env, 58719, v272);
        }
        v57 = new Object[2];
        v61 = Integer.valueOf();
        v57[0] = v61;
        v65 = Long.valueOf();
        v57[1] = v65;
        v68 = InternalUtil.invokeSpread();
        if (v282 == 0) {
            // goto LABEL_153;
        }
        v282 = v282.x(v68);
        v70 = v20 ^ 0x6405629A7894;
        v283 = (int)(v70 >>> 32);
        v284 = WORD1(v70);
        v285 = (int)v70;
        if (((int)(NativeSupport.raw(58720, v281))) == 0) {
            v291 = Object.lookup();
            v77 = new Class[1];
            v77[0] = sv.class;
            v293 = MethodType.methodType();
            v89 = new Class[4];
            v89[0] = Integer.TYPE;
            v89[1] = Character.TYPE;
            v89[2] = Integer.TYPE;
            v89[3] = sv.class;
            v105 = MethodType.methodType();
            v292 = MethodHandleNatives.linkMethodHandleConstant();
            v110 = new Class[1];
            v110[0] = sv.class;
            v112 = MethodType.methodType();
            return null;
            v114 = new Class[6];
            v114[0] = MethodHandles.Lookup.class;
            v114[1] = String.class;
            v114[2] = MethodType.class;
            v114[3] = MethodType.class;
            v114[4] = MethodHandle.class;
            v114[5] = MethodType.class;
            v122 = MethodType.methodType();
            return null;
            v291 = v291.findStatic();
            return null;
            v128 = new Class[3];
            v128[0] = Integer.TYPE;
            v128[1] = Character.TYPE;
            v128[2] = Integer.TYPE;
            v142 = MethodType.methodType();
            v146 = new Object[6];
            v146[0] = v291;
            v147 = &aBxes[2];
            v146[1] = v147;
            v146[2] = v142;
            v146[3] = v293;
            v146[4] = v292;
            v146[5] = v112;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v150 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(env, 58720, v150);
        }
        v152 = new Object[3];
        v156 = Integer.valueOf();
        v152[0] = v156;
        v160 = Character.valueOf();
        v152[1] = v160;
        v164 = Integer.valueOf();
        v152[2] = v164;
        v168 = InternalUtil.invokeSpread();
        if (v282 == 0) {
            // label LABEL_153:
            // goto LABEL_157;
        }
        v282 = v282.Y(v168);
        if (v282 != 0) {
            v282 = v282.t();
            return null;
        }
        // goto LABEL_153;
    }

    // native EA: 0x46ef35df1b60  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean M(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x2, CallStaticVoidMethodA x1, ExceptionCheck x277, ExceptionClear x7, ExceptionOccurred x13, GetArrayLength x15, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x78, IsInstanceOf x4, NewGlobalRef x27, NewIntArray x1, NewObjectArray x109, NewStringUTF x54, SetIntArrayRegion x14, SetObjectArrayElement x277, Throw x2, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef35e02500  (([Ljava/lang/Object;)La/po;)
    // lift confidence: medium
    private static po Z(Object[] arg0) {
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
        if (((int)(NativeSupport.raw(58748, stack))) == 0) {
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
            v54[1] = "d";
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

    // native EA: 0x46ef35e02f10  ((ICILa/sv;)V)
    // lift confidence: low
    private static void lambda$unloadCommand$0(int arg0, char arg1, int arg2, sv arg3) {
        // assembly fallback; JNI calls observed: CallStaticBooleanMethodA x1, CallStaticObjectMethodA x3, CallStaticVoidMethodA x1, ExceptionCheck x209, ExceptionClear x18, ExceptionOccurred x9, GetArrayLength x11, GetStaticLongField x1, GetStaticObjectField x58, IsInstanceOf x9, NewGlobalRef x20, NewIntArray x1, NewObjectArray x82, NewStringUTF x40, SetIntArrayRegion x11, SetObjectArrayElement x206, Throw x10, ThrowNew x14
        return;
    }

    // native EA: 0x46ef35e0f3a0  ((JLa/sv;)V)
    // lift confidence: low
    private static void lambda$mirrorCommand$0(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x4, CallStaticVoidMethodA x2, CallVoidMethodA x1, ExceptionCheck x574, ExceptionClear x1059, ExceptionOccurred x1052, GetArrayLength x30, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x159, IsInstanceOf x1051, NewGlobalRef x56, NewIntArray x2, NewObjectArray x226, NewStringUTF x112, SetIntArrayRegion x28, SetObjectArrayElement x580, Throw x9, ThrowNe
        return;
    }

    // native EA: 0x46ef35e4a820  ((JLa/sv;)V)
    // lift confidence: low
    private static void lambda$rotateCommand$0(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x4, CallStaticVoidMethodA x2, CallVoidMethodA x1, ExceptionCheck x524, ExceptionClear x1059, ExceptionOccurred x1052, GetArrayLength x25, GetStaticLongField x1, GetStaticObjectField x144, IsInstanceOf x1051, NewGlobalRef x51, NewIntArray x3, NewObjectArray x206, NewStringUTF x102, SetIntArrayRegion x25, SetObjectArrayElement x536, Throw x9, ThrowNew x19
        return;
    }

    // native EA: 0x46ef35e82b90  ((JLa/sv;)V)
    // lift confidence: low
    private static void lambda$hereCommand$0(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallStaticBooleanMethodA x1, CallStaticObjectMethodA x3, CallStaticVoidMethodA x1, CallVoidMethodA x1, ExceptionCheck x349, ExceptionClear x89, ExceptionOccurred x53, GetArrayLength x15, GetStaticLongField x1, GetStaticObjectField x93, IsInstanceOf x50, NewGlobalRef x34, NewIntArray x1, NewObjectArray x138, NewStringUTF x68, SetIntArrayRegion x15, SetObjectArrayElement x356, Throw x51, ThrowNew x1
        return;
    }

    // native EA: 0x46ef35e98860  ((JLa/sv;)V)
    // lift confidence: low
    private static void lambda$loadCommand$1(long arg0, sv arg1) {
            long v10;
            long v14;
            long v19;
            long v24;
            long v28;
            long v32;
            long v44;
            long v54;
            long v62;
            long v64;
            long v65;
            long v70;
            long v72;
            long v74;
            long v82;
            long v89;
            long v95;
            long v100;
            long v106;
            long v113;
            long v115;
            long v118;

        v10 = aq.a ^ arg0;
        if (arg1 == 0) {
            // goto LABEL_37;
        }
        if ((arg1.Lm()) == 0) {
            // label LABEL_37:
            // goto LABEL_38;
        }
        if ((arg1.Lm().get(0) instanceof String) == 0) {
            // label LABEL_38:
            return;
        }
        v14 = arg1.Lm().get(0);
        v19 = Long.valueOf(v10 ^ 0x339E4A023168);
        // [invalid target] v10 ^ 0x339E4A023168[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(58911, v113))) == 0) {
            v115 = Object.lookup();
            v44 = new Class[1];
            v44[0] = Object.class;
            v118 = MethodType.methodType();
            v54 = new Class[3];
            v54[0] = String.class;
            v54[1] = Long.TYPE;
            v62 = env;
            NativeSupport.raw(a1, v54, 2);
            v64 = MethodType.methodType();
            v65 = MethodHandleNatives.linkMethodHandleConstant();
            v70 = new Class[1];
            v70[0] = Nh.class;
            v72 = MethodType.methodType();
            return;
            v74 = new Class[6];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v74[3] = MethodType.class;
            v74[4] = MethodHandle.class;
            v74[5] = MethodType.class;
            v82 = MethodType.methodType();
            v115.findStatic();
            return;
            v89 = new Class[2];
            v89[0] = String.class;
            v89[1] = Long.TYPE;
            v95 = MethodType.methodType();
            v100 = new Object[6];
            v100[0] = v115;
            v100[1] = "accept";
            v100[2] = v95;
            v100[3] = v118;
            v100[4] = v65;
            v100[5] = v72;
            v113 = InternalUtil.invokeMethodHandle();
            v113 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(a1, 58911, v106);
        }
        v24 = new Object[2];
        v24[0] = v14;
        v28 = Long.valueOf();
        v24[1] = v28;
        v32 = InternalUtil.invokeSpread();
        // [invalid target] if ((aq.Z(v10 ^ 0x339E4A023168)) != 0) {
            aq.Z(v10 ^ 0x339E4A023168).U(v14, v32);
            return;
        }
        // goto LABEL_37;
    }

    // native EA: 0x46ef35e99b80  ((Ljava/lang/String;JLa/Nh;)V)
    // lift confidence: low
    private static void lambda$loadCommand$2(String arg0, long arg1, Nh arg2) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x2, ExceptionCheck x596, GetArrayLength x31, GetStaticLongField x1, GetStaticObjectField x165, NewGlobalRef x59, NewIntArray x4, NewObjectArray x236, NewStringUTF x118, SetIntArrayRegion x31, SetObjectArrayElement x626, ThrowNew x36
        return;
    }

    // native EA: 0x46ef35ebdc00  ((La/CFz;)V)
    // lift confidence: medium
    private static void lambda$loadCommand$0(CFz arg0) {
        return;
    }

    // native EA: 0x46ef35ebdc10  ((JLa/sv;)V)
    // lift confidence: low
    private static void lambda$listCommand$0(long arg0, sv arg1) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x2, CallStaticVoidMethodA x2, ExceptionCheck x268, ExceptionClear x10, ExceptionOccurred x5, GetArrayLength x11, GetStaticLongField x1, GetStaticObjectField x70, IsInstanceOf x5, NewGlobalRef x26, NewIntArray x1, NewObjectArray x104, NewStringUTF x52, SetIntArrayRegion x11, SetObjectArrayElement x276, Throw x6, ThrowNew x14
        return;
    }

    // native EA: 0x46ef35ecd7c0  ((CICLa/sv;)V)
    // lift confidence: low
    private static void lambda$command$0(char arg0, int arg1, char arg2, sv arg3) {
            long v16;

        v16 = Long.valueOf((((arg2 | (((long)arg0) << 48)) | (((long)arg1) << 16)) ^ aq.a) ^ 0x19FACE640DC4);
        // [invalid target] (((arg2 | (((long)arg0) << 48)) | (((long)arg1) << 16)) ^ aq.a) ^ 0x19FACE640DC4[0] = /*value unresolved*/ null;
        if (aq.Z((((arg2 | (((long)arg0) << 48)) | (((long)arg1) << 16)) ^ aq.a) ^ 0x19FACE640DC4)) {
            aq.Z((((arg2 | (((long)arg0) << 48)) | (((long)arg1) << 16)) ^ aq.a) ^ 0x19FACE640DC4).Z();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef35ecdb40  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef35ecdb50  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef35ece2e0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x626C;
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
        if (aq.class == 0) {
            // goto LABEL_186;
        }
        if (aq.c == 0) {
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
        if (aq.c == 0) {
            // goto LABEL_183;
        }
        v129 = aq.c.get(v9);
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
        if (aq.class == 0) {
            // goto LABEL_23;
        }
        if (aq.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (aq.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, aq.class, aq.d);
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
        if (((int)(NativeSupport.raw(58978, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 58978, v84);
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
        if (((int)(NativeSupport.raw(58979, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 58979, v108);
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
                    v129 = NativeSupport.raw(a1, aq.class, aq.d);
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
                                    if (aq.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= aq.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(58981, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 58981, v112);
                                    }
                                    if (aq.b[0] == 0) {
                                        break;
                                    }
                                    v129 = aq.b[0].getBytes(v106);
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
                                    v129 = aq.a(v129);
                                    if (aq.c == 0) {
                                        break;
                                    }
                                    v129 = aq.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(58980, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x710061002F0061);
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
                v30 = sub_46EF4360ED20(a1, 58980, v58);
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

    // native EA: 0x46ef35ecffe0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef35ed00e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = aq.a(v67);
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

    // native EA: 0x46ef35ed0c20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (aq.class == 0) {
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
        if (aq.class == 0) {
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
        if (((int)(NativeSupport.raw(58982, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 58982, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(58983, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 58983, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(58984, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 58984, v82);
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
            super.<init>(v89, aq.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef35ed1dd0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3BBF;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (aq.f == 0) {
            // goto LABEL_206;
        }
        v158 = aq.f.get(v9);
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
        if (aq.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= aq.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(aq.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(aq.e, v40, 2);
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
        if (aq.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = aq.g.get(v158);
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
            if (((int)(NativeSupport.raw(58985, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 58985, v119);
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
            if (((int)(NativeSupport.raw(58986, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 58986, v125);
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
                        if (((int)(NativeSupport.raw(58987, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x710061002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 58987, v155);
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
            if (aq.class == 0) {
                // goto LABEL_185;
            }
            if (aq.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (aq.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, aq.class, aq.g);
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
        if (aq.f == 0) {
            // goto LABEL_206;
        }
        v158 = aq.f.putIfAbsent(v9);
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

    // native EA: 0x46ef35ed40b0  ((IJIIJ)I)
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

    // native EA: 0x46ef35ed4180  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = aq.b(v73);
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

    // native EA: 0x46ef35ed4d80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (aq.class == 0) {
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
        if (((int)(NativeSupport.raw(58988, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 58988, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(58989, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 58989, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(58990, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 58990, v86);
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

    // native EA: 0x46ef35ed5ff0  ((JJ)I)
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
        if (aq.class == 0) {
            // goto LABEL_138;
        }
        if (aq.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (aq.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= aq.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (aq.i[0] != 0) {
            // goto LABEL_7;
        }
        if (aq.class == 0) {
            // goto LABEL_138;
        }
        if (aq.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (aq.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= aq.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((aq.h[0] != 0) && ((aq.h[0] instanceof String) != 0)) {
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
                    v62 = ((-17) + ((v5 >> 35) & 0x7F)) + ((((-17) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = aq.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (aq.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = aq.h[0].toCharArray();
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
                        if (aq.class == 0) {
                            break;
                        }
                        if (aq.i == 0) {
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
                        if (aq.i == 0) {
                            // goto LABEL_135;
                        }
                        aq.i[(int)v6] = v50;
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

    // native EA: 0x46ef35ed6eb0  (()V)
    // lift confidence: low
    private static void a() {
            long v40;
            long v42;
            long v44;
            long v46;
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
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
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
            Object[] v332 = new Object[3];
            Object[] v334 = new Object[4];
            Object[] v336 = new Object[4];
            Object[] v338 = new Object[5];
            Object[] v341 = new Object[5];
            Object[] v344 = new Object[5];
            Object[] v347 = new Object[5];
            Object[] v350 = new Object[5];
            Object[] v382 = new Object[8];
            Object[] v395 = new Object[8];
            Object[] v398 = new Object[4];
            Object[] v399 = new Object[4];
            Object[] v400 = new Object[7];
            Object[] v402 = new Object[8];
            Object[] v404 = new Object[8];
            Object[] v406 = new Object[8];
            Object[] v408 = new Object[6];
            Object[] v409 = new Object[6];
            Object[] v410 = new Object[6];
            Object[] v411 = new Object[6];
            Object[] v412 = new Object[6];
            Object[] v413 = new Object[6];
            Object[] v414 = new Object[11];

        if (((int)(NativeSupport.raw(58991, v262))) != 0) {
            if (aq.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x7C004B00730048);
            v262 = v44.intern();
            v46 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(env, 58991, v46);
            if (aq.h != 0) {
                // label LABEL_7:
                aq.h[0] = v262;
                if (((int)(NativeSupport.raw(58992, v261))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v261 = v48.intern();
                    v50 = NewGlobalRef(v261);
                    v261 = sub_46EF4360ED20(env, 58992, v50);
                }
                aq.h[1] = v261;
                if (((int)(NativeSupport.raw(58993, v260))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x2D000F00200052);
                    v260 = v51.intern();
                    v53 = NewGlobalRef(v260);
                    v260 = sub_46EF4360ED20(env, 58993, v53);
                }
                aq.h[2] = v260;
                aq.h[3] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(58994, v259))) != 0) {
                    if (aq.i != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v259 = v54.intern();
                    v56 = NewGlobalRef(v259);
                    v259 = sub_46EF4360ED20(env, 58994, v56);
                    if (aq.i != 0) {
                        // label LABEL_23:
                        aq.i[3] = v259;
                        if (((int)(NativeSupport.raw(58995, v258))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&6094882);
                            v258 = v57.intern();
                            v59 = NewGlobalRef(v258);
                            v258 = sub_46EF4360ED20(env, 58995, v59);
                        }
                        aq.h[4] = v258;
                        if (((int)(NativeSupport.raw(58996, v257))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x53006E0050004E);
                            v257 = v60.intern();
                            v62 = NewGlobalRef(v257);
                            v257 = sub_46EF4360ED20(env, 58996, v62);
                        }
                        aq.h[5] = v257;
                        if (((int)(NativeSupport.raw(58997, v256))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0x4500390010001B);
                            v256 = v63.intern();
                            v65 = NewGlobalRef(v256);
                            v256 = sub_46EF4360ED20(env, 58997, v65);
                        }
                        aq.h[6] = v256;
                        if (((int)(NativeSupport.raw(58998, v255))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x68007A002F0019);
                            v255 = v66.intern();
                            v68 = NewGlobalRef(v255);
                            v255 = sub_46EF4360ED20(env, 58998, v68);
                        }
                        aq.h[7] = v255;
                        if (((int)(NativeSupport.raw(58999, v254))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&5963820);
                            v254 = v69.intern();
                            v71 = NewGlobalRef(v254);
                            v254 = sub_46EF4360ED20(env, 58999, v71);
                        }
                        aq.h[8] = v254;
                        aq.h[9] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(59000, v253))) != 0) {
                            if (aq.i != 0) {
                                // label LABEL_48:
                                aq.i[9] = v253;
                                if (((int)(NativeSupport.raw(59001, v252))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&2228349);
                                    v252 = v75.intern();
                                    v77 = NewGlobalRef(v252);
                                    v252 = sub_46EF4360ED20(env, 59001, v77);
                                }
                                aq.h[10] = v252;
                                if (((int)(NativeSupport.raw(59002, v251))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(stack);
                                    v251 = v78.intern();
                                    v80 = NewGlobalRef(v251);
                                    v251 = sub_46EF4360ED20(env, 59002, v80);
                                }
                                aq.h[11] = v251;
                                if (((int)(NativeSupport.raw(59003, v250))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x5500240052002B);
                                    v250 = v81.intern();
                                    v83 = NewGlobalRef(v250);
                                    v250 = sub_46EF4360ED20(env, 59003, v83);
                                }
                                aq.h[12] = v250;
                                aq.h[13] = Void.TYPE;
                                if (((int)(NativeSupport.raw(59004, v249))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v40 = NativeSupport.newString(stack);
                                    v249 = v40.intern();
                                    v42 = NewGlobalRef(v249);
                                    v249 = sub_46EF4360ED20(env, 59004, v42);
                                }
                                if (aq.i != 0) {
                                    aq.i[13] = v249;
                                    if (((int)(NativeSupport.raw(59005, v248))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v84 = NativeSupport.newString(&0x36007D0027005E);
                                        v248 = v84.intern();
                                        v86 = NewGlobalRef(v248);
                                        v248 = sub_46EF4360ED20(env, 59005, v86);
                                    }
                                    aq.h[14] = v248;
                                    if (((int)(NativeSupport.raw(59006, v247))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x69006500560038);
                                        v247 = v88.intern();
                                        v90 = NewGlobalRef(v247);
                                        v247 = sub_46EF4360ED20(env, 59006, v90);
                                    }
                                    aq.h[15] = v247;
                                    if (((int)(NativeSupport.raw(59007, v246))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x34002500080067);
                                        v246 = v92.intern();
                                        v94 = NewGlobalRef(v246);
                                        v246 = sub_46EF4360ED20(env, 59007, v94);
                                    }
                                    aq.h[16] = v246;
                                    if (((int)(NativeSupport.raw(59008, v245))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x5F0035007B005A);
                                        v245 = v96.intern();
                                        v98 = NewGlobalRef(v245);
                                        v245 = sub_46EF4360ED20(env, 59008, v98);
                                    }
                                    aq.h[17] = v245;
                                    if (((int)(NativeSupport.raw(59009, v244))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x69005C004D0006);
                                        v244 = v100.intern();
                                        v102 = NewGlobalRef(v244);
                                        v244 = sub_46EF4360ED20(env, 59009, v102);
                                    }
                                    aq.h[18] = v244;
                                    if (((int)(NativeSupport.raw(59010, v243))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x730075002F002C);
                                        v243 = v104.intern();
                                        v106 = NewGlobalRef(v243);
                                        v243 = sub_46EF4360ED20(env, 59010, v106);
                                    }
                                    aq.h[19] = v243;
                                    if (((int)(NativeSupport.raw(59011, v242))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x43000B00620011);
                                        v242 = v108.intern();
                                        v110 = NewGlobalRef(v242);
                                        v242 = sub_46EF4360ED20(env, 59011, v110);
                                    }
                                    aq.h[20] = v242;
                                    if (((int)(NativeSupport.raw(59012, v241))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x7A0076004E0048);
                                        v241 = v112.intern();
                                        v114 = NewGlobalRef(v241);
                                        v241 = sub_46EF4360ED20(env, 59012, v114);
                                    }
                                    aq.h[21] = v241;
                                    if (((int)(NativeSupport.raw(59013, v240))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x73005200690075);
                                        v240 = v116.intern();
                                        v118 = NewGlobalRef(v240);
                                        v240 = sub_46EF4360ED20(env, 59013, v118);
                                    }
                                    aq.h[22] = v240;
                                    if (((int)(NativeSupport.raw(59014, v239))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x320021005F0078);
                                        v239 = v120.intern();
                                        v122 = NewGlobalRef(v239);
                                        v239 = sub_46EF4360ED20(env, 59014, v122);
                                    }
                                    aq.h[23] = v239;
                                    if (((int)(NativeSupport.raw(59015, v238))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x74000B007F004C);
                                        v238 = v124.intern();
                                        v126 = NewGlobalRef(v238);
                                        v238 = sub_46EF4360ED20(env, 59015, v126);
                                    }
                                    aq.h[24] = v238;
                                    if (((int)(NativeSupport.raw(59016, v237))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v237 = v128.intern();
                                        v130 = NewGlobalRef(v237);
                                        v237 = sub_46EF4360ED20(env, 59016, v130);
                                    }
                                    aq.h[25] = v237;
                                    if (((int)(NativeSupport.raw(59017, v236))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v236 = v132.intern();
                                        v134 = NewGlobalRef(v236);
                                        v236 = sub_46EF4360ED20(env, 59017, v134);
                                    }
                                    aq.h[26] = v236;
                                    if (((int)(NativeSupport.raw(59018, v235))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v235 = v136.intern();
                                        v138 = NewGlobalRef(v235);
                                        v235 = sub_46EF4360ED20(env, 59018, v138);
                                    }
                                    aq.h[27] = v235;
                                    if (((int)(NativeSupport.raw(59019, v234))) != 0) {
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
                                        v140 = NativeSupport.newString(stack);
                                        v234 = v140.intern();
                                        v142 = NewGlobalRef(v234);
                                        v234 = sub_46EF4360ED20(env, 59019, v142);
                                    }
                                    aq.h[28] = v234;
                                    if (((int)(NativeSupport.raw(59020, v233))) != 0) {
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
                                        v144 = NativeSupport.newString(stack);
                                        v233 = v144.intern();
                                        v146 = NewGlobalRef(v233);
                                        v233 = sub_46EF4360ED20(env, 59020, v146);
                                    }
                                    aq.h[29] = v233;
                                    if (((int)(NativeSupport.raw(59021, v232))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v232 = v148.intern();
                                        v150 = NewGlobalRef(v232);
                                        v232 = sub_46EF4360ED20(env, 59021, v150);
                                    }
                                    aq.h[30] = v232;
                                    if (((int)(NativeSupport.raw(59022, v231))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v231 = v152.intern();
                                        v154 = NewGlobalRef(v231);
                                        v231 = sub_46EF4360ED20(env, 59022, v154);
                                    }
                                    aq.h[31] = v231;
                                    if (((int)(NativeSupport.raw(59023, v230))) != 0) {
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
                                        v156 = NativeSupport.newString(&0x7700540033006B);
                                        v230 = v156.intern();
                                        v158 = NewGlobalRef(v230);
                                        v230 = sub_46EF4360ED20(env, 59023, v158);
                                    }
                                    aq.h[32] = v230;
                                    if (((int)(NativeSupport.raw(59024, v229))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v229 = v160.intern();
                                        v162 = NewGlobalRef(v229);
                                        v229 = sub_46EF4360ED20(env, 59024, v162);
                                    }
                                    aq.h[33] = v229;
                                    if (((int)(NativeSupport.raw(59025, v228))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v228 = v164.intern();
                                        v166 = NewGlobalRef(v228);
                                        v228 = sub_46EF4360ED20(env, 59025, v166);
                                    }
                                    aq.h[34] = v228;
                                    if (((int)(NativeSupport.raw(59026, v227))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v168 = NativeSupport.newString(stack);
                                        v227 = v168.intern();
                                        v170 = NewGlobalRef(v227);
                                        v227 = sub_46EF4360ED20(env, 59026, v170);
                                    }
                                    aq.h[35] = v227;
                                    if (((int)(NativeSupport.raw(59027, v226))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v226 = v172.intern();
                                        v174 = NewGlobalRef(v226);
                                        v226 = sub_46EF4360ED20(env, 59027, v174);
                                    }
                                    aq.h[36] = v226;
                                    if (((int)(NativeSupport.raw(59028, v225))) != 0) {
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
                                        v176 = NativeSupport.newString(stack);
                                        v225 = v176.intern();
                                        v178 = NewGlobalRef(v225);
                                        v225 = sub_46EF4360ED20(env, 59028, v178);
                                    }
                                    aq.h[37] = v225;
                                    if (((int)(NativeSupport.raw(59029, v224))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v180 = NativeSupport.newString(stack);
                                        v224 = v180.intern();
                                        v182 = NewGlobalRef(v224);
                                        v224 = sub_46EF4360ED20(env, 59029, v182);
                                    }
                                    aq.h[38] = v224;
                                    if (((int)(NativeSupport.raw(59030, v223))) != 0) {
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
                                        v184 = NativeSupport.newString(stack);
                                        v223 = v184.intern();
                                        v186 = NewGlobalRef(v223);
                                        v223 = sub_46EF4360ED20(env, 59030, v186);
                                    }
                                    aq.h[39] = v223;
                                    if (((int)(NativeSupport.raw(59031, v222))) != 0) {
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
                                        v188 = NativeSupport.newString(&0x7007C00720048);
                                        v222 = v188.intern();
                                        v190 = NewGlobalRef(v222);
                                        v222 = sub_46EF4360ED20(env, 59031, v190);
                                    }
                                    aq.h[40] = v222;
                                    if (((int)(NativeSupport.raw(59032, v221))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v192 = NativeSupport.newString(stack);
                                        v221 = v192.intern();
                                        v194 = NewGlobalRef(v221);
                                        v221 = sub_46EF4360ED20(env, 59032, v194);
                                    }
                                    aq.h[41] = v221;
                                    if (((int)(NativeSupport.raw(59033, v220))) != 0) {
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
                                        v196 = NativeSupport.newString(stack);
                                        v220 = v196.intern();
                                        v198 = NewGlobalRef(v220);
                                        v220 = sub_46EF4360ED20(env, 59033, v198);
                                    }
                                    aq.h[42] = v220;
                                    if (((int)(NativeSupport.raw(59034, v219))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v200 = NativeSupport.newString(stack);
                                        v219 = v200.intern();
                                        v202 = NewGlobalRef(v219);
                                        v219 = sub_46EF4360ED20(env, 59034, v202);
                                    }
                                    aq.h[43] = v219;
                                    if (((int)(NativeSupport.raw(59035, v218))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v204 = NativeSupport.newString(stack);
                                        v218 = v204.intern();
                                        v206 = NewGlobalRef(v218);
                                        v218 = sub_46EF4360ED20(env, 59035, v206);
                                    }
                                    aq.h[44] = v218;
                                    if (((int)(NativeSupport.raw(59036, v217))) != 0) {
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
                                        v208 = NativeSupport.newString(&0x6B00030015004C);
                                        v217 = v208.intern();
                                        v210 = NewGlobalRef(v217);
                                        v217 = sub_46EF4360ED20(env, 59036, v210);
                                    }
                                    aq.h[45] = v217;
                                    if (((int)(NativeSupport.raw(59037, v216))) != 0) {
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
                                        v212 = NativeSupport.newString(&0x1F0003003C0020);
                                        v216 = v212.intern();
                                        v214 = NewGlobalRef(v216);
                                        v216 = sub_46EF4360ED20(env, 59037, v214);
                                    }
                                    aq.h[46] = v216;
                                    return;
                                }
                                // label LABEL_133:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v72 = NativeSupport.newString(stack);
                            v253 = v72.intern();
                            v74 = NewGlobalRef(v253);
                            v253 = sub_46EF4360ED20(env, 59000, v74);
                            if (aq.i != 0) {
                                // goto LABEL_48;
                            }
                        }
                        // goto LABEL_133;
                    }
                }
                // goto LABEL_133;
            }
        }
        // goto LABEL_133;
    }

    // native EA: 0x46ef35edbac0  ((JJ)Ljava/lang/Class;)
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

        v53 = aq.a(arg0);
        v54 = v53;
        if (aq.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= aq.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((aq.h[0] == 0) || (v15 = aq.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((aq.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (aq.class == 0) {
            // goto LABEL_41;
        }
        if (aq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (aq.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, aq.class, aq.i);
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
        if (aq.class == 0) {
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
        if (aq.class == 0) {
            // goto LABEL_41;
        }
        if (aq.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, aq.class, aq.h);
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

    // native EA: 0x46ef35edc2a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef35edc720  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (aq.class == 0) {
            // goto LABEL_4;
        }
        if (aq.a == 0) {
            // goto LABEL_4;
        }
        v30 = aq.a(arg0);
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
                if (aq.class == 0) {
                    // goto LABEL_4;
                }
                if (aq.b == 0) {
                    // goto LABEL_4;
                }
                v30 = aq.b(v30);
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

    // native EA: 0x46ef35edcb00  ((JJ)Ljava/lang/reflect/Field;)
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

        if (aq.class == 0) {
            // goto LABEL_4;
        }
        if (aq.a == 0) {
            // goto LABEL_4;
        }
        v150 = aq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (aq.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (aq.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= aq.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (aq.h[0] != 0) {
            v16 = aq.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (aq.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (aq.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < aq.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (aq.i[0] != 0) {
                        v150 = aq.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (aq.i[0] != 0) {
                            v150 = aq.i[0].substring(v151);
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
                            if (aq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (aq.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = aq.b(v150);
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
                            if (aq.i[0] != 0) {
                                v150 = aq.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (aq.i[0] != 0) {
                                    v150 = aq.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (aq.i[0] != 0) {
                                        v150 = aq.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = aq.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (aq.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = aq.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (aq.h == 0) {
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
                                                if (aq.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                aq.h[(int)v151] = v124;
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
                                                        if (aq.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (aq.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = aq.b(v150);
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
                                            if (aq.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = aq.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(59038, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 59038, v94);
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
                                                if (((int)(NativeSupport.raw(59039, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 59039, v148);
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
                                            if (aq.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = aq.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = aq.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (aq.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (aq.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = aq.b(&0x65E8A6DB81BD4);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = aq.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (aq.class == 0) {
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
        v108 = aq.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (aq.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = aq.h[0].getKey();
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

    // native EA: 0x46ef35edeae0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef35edf260  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (aq.class == 0) {
            // goto LABEL_4;
        }
        if (aq.a == 0) {
            // goto LABEL_4;
        }
        v37 = aq.a(arg0);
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
                if (aq.class == 0) {
                    // goto LABEL_4;
                }
                if (aq.b == 0) {
                    // goto LABEL_4;
                }
                v37 = aq.b(v37);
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

    // native EA: 0x46ef35edf6c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (aq.class == 0) {
            // goto LABEL_4;
        }
        if (aq.a == 0) {
            // goto LABEL_4;
        }
        v315 = aq.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (aq.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (aq.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= aq.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((aq.h[0] == 0) || (v16 = aq.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = aq.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (aq.h[0] != 0) {
                v315 = aq.h[0].getKey();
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
        if (aq.class == 0) {
            // goto LABEL_4;
        }
        if (aq.b == 0) {
            // goto LABEL_4;
        }
        v315 = aq.b(v315);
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
                if (aq.class == 0) {
                    // goto LABEL_4;
                }
                if (aq.b == 0) {
                    // goto LABEL_4;
                }
                v315 = aq.b(v315);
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
        if (aq.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (aq.a == 0) {
                // goto LABEL_4;
            }
            v315 = aq.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(59040, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 59040, v105);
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
                v315 = aq.b(&0x65E8A6DB81BD4);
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
                            if (aq.class == 0) {
                                // goto LABEL_4;
                            }
                            if (aq.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = aq.b(v315);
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
                        if (aq.h == 0) {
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
                        if (aq.h == 0) {
                            // goto LABEL_289;
                        }
                        aq.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(59041, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 59041, v172);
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
                        if (((int)(NativeSupport.raw(59042, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 59042, v197);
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
                        if (aq.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = aq.h[0].getName();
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
                        if (aq.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = aq.h[0].getName();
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
                                if (((int)(NativeSupport.raw(59043, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 59043, v223);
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
                        if (aq.class == 0) {
                            // goto LABEL_4;
                        }
                        if (aq.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = aq.b(&0x65E8A6DB81BD4);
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
            if (aq.class == 0) {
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

    // native EA: 0x46ef35ee2be0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 233) {
            if ((((int)v138) != 106) && (((int)v138) != 109)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 240) || (((int)v138) == 234)) {
            // label LABEL_11:
            if (aq.class == 0) {
                // goto LABEL_22;
            }
            if (aq.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (aq.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, aq.class, aq.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (aq.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, aq.class, aq.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (aq.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, aq.class, aq.a, arg4);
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
                        case 106:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 234:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 109:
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
        if (aq.class == 0) {
            // goto LABEL_22;
        }
        if (aq.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, aq.class, aq.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (aq.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, aq.class, aq.h);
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
        if (aq.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, aq.class, aq.a, arg4);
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
                                if (v138 == 100) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 253) {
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
        if (((int)(NativeSupport.raw(59044, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 59044, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(59045, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 59045, v110);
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
        if (((int)(NativeSupport.raw(59046, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 59046, v113);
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

    // native EA: 0x46ef35ee4a00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = aq.a(arg0);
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

    // native EA: 0x46ef35ee5080  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (aq.class == 0) {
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
        if (aq.class == 0) {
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
        if (((int)(NativeSupport.raw(59047, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 59047, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(59048, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 59048, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(59049, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 59049, v79);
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
            super.<init>(v86, aq.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef35ee6230  (()V)
    // lift confidence: low
    private static void _2b1db15aa8b1efed91f0f6cd7f1c0ea8() {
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
            long v102;
            long v103;
            long v105;
            long v114;
            int v116;
            long v119;
            int v120;
            int v127;
            long v128;
            long v130;
            int v132;
            long v133;
            int v138;
            long v145;
            long v152;
            long v157;
            long v158;
            long v160;
            long v165;
            long v166;
            long v168;
            long v172;
            long v176;
            int v177;
            long v185;
            int v188;
            int v189;
            long v199;
            long v204;
            long v206;
            long v207;
            long v209;
            long v223;
            long v224;
            long v226;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            int v262;
            int v264;
            long v266;
            int v267;
            long v269;
            int v270;
            long v272;
            int v273;
            long v275;
            int v276;
            int v278;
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
            long v293;
            int v294;
            long v295;
            int v296;
            long v297;
            int v298;
            long v310;
            long v317;
            long v319;
            long v321;
            long v322;
            long v324;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            int v348;
            int v352;
            long v361;
            long v368;
            long v369;
            long v370;
            long v371;
            long v374;
            long v375;
            long v376;
            long v378;
            long v379;
            long v380;
            long v381;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            int v472;
            int v475;
            Object[] v476 = new Object[2];
            Object[] v478 = new Object[2];
            Object[] v480 = new Object[2];
            Object[] v482 = new Object[4];
            Object[] v484 = new Object[4];
            Object[] v485 = new Object[8];
            Object[] v487 = new Object[6];
            Object[] v488 = new Object[145];
            Object[] v491 = new Object[83];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v368 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v368 == 0) {
            // goto LABEL_374;
        }
        v368 = v368.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.kx == 0) {
            // goto LABEL_4;
        }
        v368 = odd.kx(v368);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (aq.class == 0) {
            // goto LABEL_4;
        }
        if (aq.a == 0) {
            // goto LABEL_4;
        }
        aq.a = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 47;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v368 = new Object[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (aq.h == 0) {
            // goto LABEL_4;
        }
        aq.h = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 47;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v368 = new String[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (aq.i == 0) {
            // goto LABEL_4;
        }
        aq.i = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (aq.a == 0) {
            // goto LABEL_4;
        }
        aq.a();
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
        v370.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_374;
        }
        super.<init>(v370);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (aq.class == 0) {
            // goto LABEL_4;
        }
        if (aq.d == 0) {
            // goto LABEL_4;
        }
        aq.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (aq.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = aq.a ^ 0x54640699E2C1;
        if (((int)(NativeSupport.raw(59050, v406))) != 0) {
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
            v406 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v406);
            v31 = sub_46EF4360ED20(env, 59050, v51);
        }
        v368 = Cipher.getInstance(v31);
        v369 = (int)(((int)(v368 >>> 32)) >>> 32);
        v369 = 2;
        if (((int)(NativeSupport.raw(59051, v405))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v405 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v405);
            v36 = sub_46EF4360ED20(env, 59051, v54);
        }
        v370.m256i_i64[0] = v36;
        v370.m256i_i64[0] = SecretKeyFactory.getInstance(v370);
        v370.m256i_i32[2] = 8;
        v40 = new byte[8];
        v370.m256i_i64[1] = v40;
        if (v40 != 0) {
            v370.m256i_i64[2] = v40;
            v370.m256i_i32[6] = 0;
            v42 = HIBYTE(aq.a);
            v371 = (int)(((int)(v42 >>> 32)) >>> 32);
            v380 = (byte)v42;
            v371 = (byte)v42;
            if ((v370.m256i_i32[6] >= v40.length) || (v370.m256i_i32[6] < 0)) {
                // goto LABEL_362;
            }
            NativeSupport.setByteArrayRegion(v40, v370.m256i_u32[6], 1, v371);
            do {
                v370.m256i_i64[2] = v370.m256i_i64[1];
                v370.m256i_i32[6] = 1;
                v371 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v370.m256i_i64[1] == 0) {
                    // goto LABEL_374;
                }
                v58 = v370.m256i_i64[1].length;
                if ((v370.m256i_i32[6] >= v58) || (v370.m256i_i32[6] < 0)) {
                    // goto LABEL_362;
                }
                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                if (0 >= 0xFF) {
                    v475 = *v370.m256i_i8;
                    *v370.m256i_i8 = v475;
                } else {
                    v56 = 0 + 1;
                }
                v370.m256i_i32[4] = ++v46;
                v370.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v370.m256i_i64[2] = new DESKeySpec();
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v370.m256i_u64[2]) = *(v370.m256i_u64[1]);
            v370.m256i_i64[1] = v370.m256i_i64[3];
            v370.m256i_i64[2] = v370.m256i_i64[3];
            v370.m256i_i64[3] = v370.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v370.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[0] == 0) {
                // goto LABEL_374;
            }
            v370.m256i_i64[0] = v370.m256i_i64[0].generateSecret(v370.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v370.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v370.m256i_i64[2] = v65;
            v370.m256i_i32[6] = 8;
            v370.m256i_i64[3] = new byte[8];
            if (v370.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v370.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v368 == 0) {
                // goto LABEL_374;
            }
            v368.init(v369);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v368 = 18;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v368];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v368 = 0;
            if (((int)(NativeSupport.raw(59052, v404))) != 0) {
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
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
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
                v404 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v404);
                v74 = sub_46EF4360ED20(env, 59052, v77);
            }
            v368 = sub_46EF4360F510(env, v74);
            // label LABEL_95:
            v374 = v56;
            v90 = (-1) + 1;
            v369 = (-1) + 1;
            v91 = (int)(((int)(v369 >>> 32)) >>> 32);
            v370.m256i_i32[2] = 64;
            v91 = (64 + (-1)) + 1;
            v370.m256i_i64[0] = v91;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v74 == 0) {
                // goto LABEL_374;
            }
            v368 = v74.substring(v369);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v376 = v374;
                v395 = 0;
                v378 = v368;
                v369 = -1;
                if (((int)(NativeSupport.raw(59054, v402))) != 0) {
                } else {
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
                    v402 = v103.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v105 = NewGlobalRef(v402);
                    v102 = sub_46EF4360ED20(env, 59054, v105);
                }
                v370.m256i_i64[0] = v102;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v369 = v368.getBytes(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[0] = v369;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v369 = v368.doFinal(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (aq.class == 0) {
                    // goto LABEL_4;
                }
                if (aq.a == 0) {
                    // goto LABEL_4;
                }
                v369 = aq.a(v369);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v369 == 0) {
                    // goto LABEL_374;
                }
                v369 = v369.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v376) >= 0xFF) {
                    v114 = v369;
                } else {
                    v116 = v376 + 1;
                }
                v379 = v116;
                v370.m256i_i32[0] = v395;
                v370.m256i_i64[0] = v369;
                if (((int)v114) == 0) {
                    break;
                }
                if (v72 == 0) {
                    // goto LABEL_374;
                }
                v72[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v368 = v90 + 64;
                v369 = __PAIR64__((int)(v368 >>> 32), v378);
                if ((v90 + 64) < ((int)v378)) {
                    v369 = v90 + 64;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v74 == 0) {
                        // goto LABEL_374;
                    }
                    v368 = v74.charAt(v369);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v138 = v395 + 1;
                    v82 = v379 + 1;
                    v85 = v395 + 1;
                    if (((int)v379) == 255) {
                    }
                    // goto LABEL_95;
                }
                if (((int)(NativeSupport.raw(59053, v403))) != 0) {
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
                    v403 = v128.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v130 = NewGlobalRef(v403);
                    v119 = sub_46EF4360ED20(env, 59053, v130);
                }
                v368 = sub_46EF4360F510(env, v119);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_146:
                v374 = v379;
                v132 = (-1) + 1;
                v369 = v132;
                v133 = (int)(((int)(v369 >>> 32)) >>> 32);
                v370.m256i_i32[2] = 16;
                v133 = 16 + v132;
                v370.m256i_i64[0] = v133;
                if (v119 == 0) {
                    // goto LABEL_374;
                }
                v368 = v119.substring(v369);
                v95 = v395 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v374 == 0) {
                // goto LABEL_374;
            }
            v374[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v368 = v90 + 64;
            v120 = v90 + 64;
            v369 = __PAIR64__((int)(v368 >>> 32), v378);
            if ((v90 + 64) < ((int)v378)) {
                v369 = v120;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v368 = v368.charAt(v369);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v379) == 255) {
                } else {
                    v127 = v379 + 1;
                }
                // goto LABEL_146;
            }
            aq.b = v374;
            v145 = new ConcurrentHashMap();
            if (v145 != 0) {
                if (v145 == 0) {
                    // goto LABEL_374;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (aq.class == 0) {
                    // goto LABEL_4;
                }
                if (aq.c == 0) {
                    // goto LABEL_4;
                }
                aq.c = v145;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v152 = new HashMap();
                if (v152 == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v152 == 0) {
                    // goto LABEL_374;
                }
                super.<init>(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (aq.class == 0) {
                    // goto LABEL_4;
                }
                if (aq.g == 0) {
                    // goto LABEL_4;
                }
                aq.g = v152;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(59055, v401))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v158 = NativeSupport.newString(stack);
                    v401 = v158.intern();
                    v160 = NewGlobalRef(v401);
                    v157 = sub_46EF4360ED20(env, 59055, v160);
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
                v368 = Cipher.getInstance(v157);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v369 = (int)(((int)(v368 >>> 32)) >>> 32);
                v369 = 2;
                if (((int)(NativeSupport.raw(59056, v400))) == 0) {
                    __rdtsc();
                    v166 = NativeSupport.newString(&4522052);
                    v400 = v166.intern();
                    v168 = NewGlobalRef(v400);
                    v165 = sub_46EF4360ED20(env, 59056, v168);
                    // goto LABEL_191;
                    // goto LABEL_4;
                }
                // label LABEL_191:
                v370.m256i_i64[0] = v165;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[0] = SecretKeyFactory.getInstance(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v370.m256i_i32[2] = 8;
                v172 = new byte[8];
                v370.m256i_i64[1] = v172;
                if (v172 == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[2] = v172;
                v370.m256i_i32[6] = 0;
                v371 = __PAIR64__((int)(v42 >>> 32), v380);
                if ((v370.m256i_i32[6] < v172.length) && (v370.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v172, v370.m256i_u32[6], 1, v371);
                    do {
                        v370.m256i_i64[2] = v370.m256i_i64[1];
                        v375 = 1;
                        v370.m256i_i32[6] = 1;
                        v185 = ((long)(v30 << 8)) >> 56;
                        v371 = (int)(((int)(v185 >>> 32)) >>> 32);
                        v371 = (byte)v185;
                        if (v370.m256i_i64[1] == 0) {
                            // goto LABEL_374;
                        }
                        v188 = v370.m256i_i64[1].length;
                        if ((v370.m256i_i32[6] >= v188) || (v370.m256i_i32[6] < 0)) {
                            // goto LABEL_362;
                        }
                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                        if (v379 >= 0xFF) {
                            v472 = *v370.m256i_i8;
                            *v370.m256i_i8 = v472;
                        } else {
                            v189 = v379 + 1;
                        }
                        v177 = v375 + 1;
                        v370.m256i_i32[4] = v375 + 1;
                        v370.m256i_i32[6] = 8;
                        v176 = 8 + 8;
                        v375 = v189;
                    } while (v176 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v370.m256i_i64[2] = new DESKeySpec();
                    if (v370.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v370.m256i_u64[2]) = *(v370.m256i_u64[1]);
                    v370.m256i_i64[1] = v370.m256i_i64[3];
                    v370.m256i_i64[2] = v370.m256i_i64[3];
                    v370.m256i_i64[3] = v370.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v370.m256i_i64[2] != 0) {
                        super.<init>(v370.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v370.m256i_i64[0] != 0) {
                            v370.m256i_i64[0] = v370.m256i_i64[0].generateSecret(v370.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v199 = new IvParameterSpec();
                            v370.m256i_i64[1] = v199;
                            if (v199 == 0) {
                                // goto LABEL_4;
                            }
                            v370.m256i_i64[2] = v199;
                            v370.m256i_i32[6] = 8;
                            v370.m256i_i64[3] = new byte[8];
                            if (v370.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v370.m256i_i64[2] != 0) {
                                super.<init>(v370.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v368 != 0) {
                                    v368.init(v369);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v368 = 39;
                                    v204 = new long[39];
                                    if (v204 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v368 = 0;
                                    if (((int)(NativeSupport.raw(59057, v399))) != 0) {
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
                                    v207 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v399 = v207.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v209 = NewGlobalRef(v399);
                                    v206 = sub_46EF4360ED20(env, 59057, v209);
                                    // label LABEL_232:
                                    v368 = sub_46EF4360F510(env, v206);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v369 = 0;
                                    v370.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_235:
                                    v381 = v368;
                                    v375 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v206 != 0) {
                                        v368 = v206.substring(v369);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(59058, v398))) != 0) {
                                            // goto LABEL_243;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v224 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v398 = v224.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v226 = NewGlobalRef(v398);
                                        v223 = sub_46EF4360ED20(env, 59058, v226);
                                        // label LABEL_243:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v368 != 0) {
                                            v368 = v368.getBytes(v223);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v369 = 0;
                                            v370.m256i_i64[0] = v368;
                                            v370.m256i_i32[2] = 0;
                                            if (v368 != 0) {
                                                if ((v370.m256i_i32[2] < v368.length) && (v370.m256i_i32[2] >= 0)) {
                                                    v230 = GetPrimitiveArrayCritical(v368, 0);
                                                    v370.m256i_i32[0] = *(v230 + v370.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v368, v230, 2);
                                                    v370.m256i_i64[0] = ((long)v370.m256i_u32[0]) << 56;
                                                    v370.m256i_i64[1] = v368;
                                                    v370.m256i_i32[4] = 1;
                                                    if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                        v232 = GetPrimitiveArrayCritical(v368, 0);
                                                        v370.m256i_i32[2] = *(v232 + v370.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v368, v232, 2);
                                                        v370.m256i_i64[2] = 2;
                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 48;
                                                        v370.m256i_i64[1] = v368;
                                                        if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                            v234 = GetPrimitiveArrayCritical(v368, 0);
                                                            v370.m256i_i32[2] = *(v234 + v370.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v368, v234, 2);
                                                            v370.m256i_i64[2] = 3;
                                                            v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 40;
                                                            v370.m256i_i64[1] = v368;
                                                            if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                v236 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[2] = *(v236 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v368, v236, 2);
                                                                v370.m256i_i64[2] = 4;
                                                                v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 32;
                                                                v370.m256i_i64[1] = v368;
                                                                if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                    v238 = GetPrimitiveArrayCritical(v368, 0);
                                                                    v370.m256i_i32[2] = *(v238 + v370.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v368, v238, 2);
                                                                    v370.m256i_i64[2] = 5;
                                                                    v370.m256i_i64[0] = (int)(v370.m256i_i32[2] << 24);
                                                                    v370.m256i_i64[1] = v368;
                                                                    if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                        v240 = GetPrimitiveArrayCritical(v368, 0);
                                                                        v370.m256i_i32[2] = *(v240 + v370.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v368, v240, 2);
                                                                        v370.m256i_i64[2] = 6;
                                                                        v370.m256i_i64[0] = v370.m256i_u8[8] << 16;
                                                                        v370.m256i_i64[1] = v368;
                                                                        if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                            v242 = GetPrimitiveArrayCritical(v368, 0);
                                                                            v370.m256i_i32[2] = *(v242 + v370.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v368, v242, 2);
                                                                            v370.m256i_i64[2] = 7;
                                                                            v370.m256i_i64[0] = (int)(v370.m256i_i16[4] << 8);
                                                                            v370.m256i_i64[1] = v368;
                                                                            if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                                v244 = GetPrimitiveArrayCritical(v368, 0);
                                                                                v370.m256i_i32[2] = *(v244 + v370.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v368, v244, 2);
                                                                                v370.m256i_i64[0] = v370.m256i_u8[8];
                                                                                v370.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                v370.m256i_i32[2] = 8;
                                                                                v246 = new byte[8];
                                                                                v370.m256i_i64[1] = v246;
                                                                                if (v246 != 0) {
                                                                                    v394 = 0 + 1;
                                                                                    while (1) {
                                                                                        v380 = v375;
                                                                                        v381 = v381;
                                                                                        v370.m256i_i64[2] = v246;
                                                                                        v370.m256i_i32[6] = 0;
                                                                                        v371 = (int)(SHIBYTE(v370.m256i_i64[1]));
                                                                                        if (v370.m256i_i32[6] >= v246.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v246, v370.m256i_u32[6], 1, v371, String.class);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 1;
                                                                                        v371 = (int)(SBYTE6(v370.m256i_i64[1]));
                                                                                        v262 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v262) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 2;
                                                                                        v371 = (int)(SBYTE5(v370.m256i_i64[1]));
                                                                                        v264 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v264) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 3;
                                                                                        v266 = (int)(v370.m256i_i64[1] >>> 32);
                                                                                        v266 = SBYTE4(v370.m256i_i64[1]);
                                                                                        v267 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v267) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v266);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 4;
                                                                                        v269 = v370.m256i_i64[1] >> 24;
                                                                                        v269 = SBYTE3(v370.m256i_i64[1]);
                                                                                        v270 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v270) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v269);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 5;
                                                                                        v272 = v370.m256i_i64[1] >> 16;
                                                                                        v272 = SBYTE2(v370.m256i_i64[1]);
                                                                                        v273 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v273) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v272);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 6;
                                                                                        v275 = v370.m256i_i64[1] >> 8;
                                                                                        v275 = SBYTE1(v370.m256i_i64[1]);
                                                                                        v276 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v276) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v275);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 7;
                                                                                        v371 = (int)(((int)(v370.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v371 = (byte)v370.m256i_i64[1];
                                                                                        v278 = v370.m256i_i64[1].length;
                                                                                        if ((v370.m256i_i32[6] >= v278) || (v370.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v370.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v370.m256i_i64[1] = v370.m256i_i64[1].doFinal(v370.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v370.m256i_i32[4] = 0;
                                                                                        if (v370.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v282 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[4] >= v282) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v283 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[2] = *(v283 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v283, 2);
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u32[2]) << 56;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 1;
                                                                                        v284 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v284) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v285 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v285 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v285, 2);
                                                                                        v370.m256i_i64[3] = 2;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 48;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v286 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v286) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v287 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v287 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v287, 2);
                                                                                        v370.m256i_i64[3] = 3;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 40;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v288 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v288) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v289 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v289 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v289, 2);
                                                                                        v370.m256i_i64[3] = 4;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 32;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v290 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v290) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v291 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v291 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v291, 2);
                                                                                        v370.m256i_i64[3] = 5;
                                                                                        v370.m256i_i64[1] = (int)(v370.m256i_i32[4] << 24);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v292 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v292) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v293 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v293 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v293, 2);
                                                                                        v370.m256i_i64[3] = 6;
                                                                                        v370.m256i_i64[1] = v370.m256i_u8[16] << 16;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v294 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v294) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v295 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v295 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v295, 2);
                                                                                        v370.m256i_i64[3] = 7;
                                                                                        v370.m256i_i64[1] = (int)(v370.m256i_i16[8] << 8);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v296 = v370.m256i_i64[1].length;
                                                                                        if ((v370.m256i_i32[6] >= v296) || (v370.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v297 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v297 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v297, 2);
                                                                                        v370.m256i_i64[3] = 255;
                                                                                        v370.m256i_i64[1] = v370.m256i_u8[16];
                                                                                        *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                        v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                        if (v375 >= 0xFF) {
                                                                                        } else {
                                                                                            v298 = v375 + 1;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] != 0) {
                                                                                            if (v204 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v369) >= v204.length) || (((int)v369) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v204, (int)v369, 1, v370.m256i_i64[0], Cipher.class);
                                                                                            v368 = v380;
                                                                                            v369 = v381;
                                                                                            if (((int)v380) < ((int)v381)) {
                                                                                                if (v298 == 255) {
                                                                                                } else {
                                                                                                    v348 = v298 + 1;
                                                                                                }
                                                                                                v369 = v380;
                                                                                                v352 = v380 + 8;
                                                                                                v370.m256i_i32[0] = v380 + 8;
                                                                                                // goto LABEL_235;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(59059, v397))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v317 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v397 = v317.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v319 = NewGlobalRef(v397);
                                                                                                v310 = sub_46EF4360ED20(env, 59059, v319);
                                                                                            }
                                                                                            v368 = sub_46EF4360F510(env, v310);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v368 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v310) >= v368.length) || (((int)v310) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v204, (int)v310, 1, v370.m256i_i64[0], String.class);
                                                                                            v368 = v380;
                                                                                            v369 = v381;
                                                                                            if (((int)v380) >= ((int)v381)) {
                                                                                                aq.e = v204;
                                                                                                v361 = new ConcurrentHashMap();
                                                                                                if (v361 != 0) {
                                                                                                    if (v361 == 0) {
                                                                                                        // goto LABEL_374;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    aq.f = v361;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v298 == 255) {
                                                                                                // goto LABEL_326;
                                                                                            }
                                                                                            ++v298;
                                                                                        }
                                                                                        // label LABEL_326:
                                                                                        v376 = 0;
                                                                                        v381 = v381;
                                                                                        v369 = v380;
                                                                                        v378 = v380 + 8;
                                                                                        v370.m256i_i32[0] = v380 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v206 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v368 = v206.substring(v369);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(59060, v396))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v322 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v396 = v322.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v324 = NewGlobalRef(v396);
                                                                                            v321 = sub_46EF4360ED20(env, 59060, v324);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v368 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v368 = v368.getBytes(v321);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v369 = v394;
                                                                                        v370.m256i_i64[0] = v368;
                                                                                        v370.m256i_i32[2] = 0;
                                                                                        if (v368 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v327 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[0] = *(v327 + v370.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v327, 2);
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u32[0]) << 56;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        v370.m256i_i32[4] = 1;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v329 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v329 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v329, 2);
                                                                                        v370.m256i_i64[2] = 2;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 48;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v331 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v331 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v331, 2);
                                                                                        v370.m256i_i64[2] = 3;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 40;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v333 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v333 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v333, 2);
                                                                                        v370.m256i_i64[2] = 4;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 32;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v335 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v335 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v335, 2);
                                                                                        v370.m256i_i64[2] = 5;
                                                                                        v370.m256i_i64[0] = (int)(v370.m256i_i32[2] << 24);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v337 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v337 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v337, 2);
                                                                                        v370.m256i_i64[2] = 6;
                                                                                        v370.m256i_i64[0] = v370.m256i_u8[8] << 16;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v339 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v339 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v339, 2);
                                                                                        v370.m256i_i64[2] = 7;
                                                                                        v370.m256i_i64[0] = (int)(v370.m256i_i16[4] << 8);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if ((v370.m256i_i32[4] >= v368.length) || (v370.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v341 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v341 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v341, 2);
                                                                                        *v370.m256i_i8 = v370.m256i_u8[8] | ((int)v370.m256i_u64[0]);
                                                                                        *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                        v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                        v370.m256i_i32[2] = 8;
                                                                                        v370.m256i_i64[1] = new byte[8];
                                                                                        v394 = v394 + 1;
                                                                                        if (v370.m256i_i64[1] == 0) {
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
