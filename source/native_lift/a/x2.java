package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/x2
public class x2 {

    private static double K; // D
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public x2() {
        // non-native constructor; body in original jar
    }

    public static float Z(mz arg0, W5 arg1, nC arg2, Function arg3) {
        // non-native method; body present in original jar bytecode
        return 0.0f;
    }

    // native EA: 0x46ef4254e470  ((La/il;)Ljava/util/function/Function;)
    // lift confidence: medium
    public static Function q(il arg0) {
            long v8;
            long v12;
            long v14;
            long v18;
            long v23;
            long v35;
            long v37;
            long v39;
            long v41;
            long v46;
            long v49;
            long v56;
            long v62;
            long v64;
            long v68;
            long v74;
            long v75;
            long v83;
            long v84;

        if (((int)(NativeSupport.raw(7263, v84))) == 0) {
            v14 = Object.lookup();
            v18 = new Class[1];
            v18[0] = Object.class;
            v23 = MethodType.methodType();
            v83 = new Class[1];
            v35 = env;
            NativeSupport.raw(a1, v83, 0);
            v75 = (int)(((int)(v83 >>> 32)) >>> 32);
            v37 = MethodType.methodType();
            return null;
            v75 = 9;
            v39 = MethodHandleNatives.linkMethodHandleConstant();
            v41 = new Class[1];
            v41[0] = y_.class;
            v83 = MethodType.methodType();
            v46 = new Class[6];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v46[3] = MethodType.class;
            v46[4] = MethodHandle.class;
            v46[5] = MethodType.class;
            v56 = MethodType.methodType();
            v14.findStatic();
            return null;
            v62 = new Class[1];
            v62[0] = il.class;
            v64 = MethodType.methodType();
            v68 = new Object[6];
            v68[0] = v14;
            v68[1] = "apply";
            v68[2] = v64;
            v68[3] = v23;
            v68[4] = v39;
            v68[5] = v83;
            v84 = InternalUtil.invokeMethodHandle();
            v84 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(a1, 7263, v74);
        }
        v8 = new Object[1];
        v8[0] = arg0;
        v12 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef4254f100  ((La/il;La/wX;La/i9;)Ljava/util/function/Function;)
    // lift confidence: medium
    public static Function L(il arg0, wX arg1, i9 arg2) {
            long v12;
            long v17;
            long v22;
            long v23;
            long v28;
            long v32;
            long v37;
            long v42;
            long v47;
            long v53;
            long v61;
            long v63;
            long v65;
            long v67;
            long v72;
            long v75;
            long v82;
            long v85;
            long v90;
            long v102;
            long v107;
            long v113;
            long v114;
            long v122;
            long v124;
            long v125;

        if (((int)(NativeSupport.raw(7272, v124))) == 0) {
            v28 = Object.lookup();
            v32 = new Class[1];
            v32[0] = Object.class;
            v37 = MethodType.methodType();
            v42 = new Class[7];
            v47 = env;
            NativeSupport.raw(a1, v42, 0, Integer.TYPE);
            v53 = GetStaticObjectField(Character.class);
            v42[1] = v53;
            v42[2] = wX.class;
            v42[3] = Character.TYPE;
            v42[4] = i9.class;
            v42[5] = il.class;
            v61 = env;
            NativeSupport.raw(a1, v42, 6);
            v114 = (int)(((int)(v42 >>> 32)) >>> 32);
            v63 = MethodType.methodType();
            v114 = 6;
            v65 = MethodHandleNatives.linkMethodHandleConstant();
            v67 = new Class[1];
            v67[0] = y_.class;
            v125 = MethodType.methodType();
            v72 = new Class[6];
            v75 = env;
            NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v72[3] = MethodType.class;
            v72[4] = MethodHandle.class;
            v72[5] = MethodType.class;
            v82 = MethodType.methodType();
            return null;
            v122 = v28.findStatic();
            v85 = new Class[6];
            v90 = env;
            NativeSupport.raw(a1, v85, 0, Integer.TYPE);
            v85[1] = Character.TYPE;
            v85[2] = wX.class;
            v85[3] = Character.TYPE;
            v85[4] = i9.class;
            v85[5] = il.class;
            v102 = MethodType.methodType();
            v107 = new Object[6];
            v107[0] = v28;
            v107[1] = "apply";
            v107[2] = v102;
            v107[3] = v37;
            v107[4] = v65;
            v107[5] = v125;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 7272, v113);
        }
        v12 = new Object[6];
        v17 = Integer.valueOf();
        v12[0] = v17;
        v22 = Character.valueOf();
        v12[1] = v22;
        v12[2] = arg1;
        v23 = Character.valueOf();
        v12[3] = v23;
        v12[4] = arg2;
        v12[5] = arg0;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef425502e0  ((ICLa/wX;CLa/i9;La/il;La/y_;)La/lz;)
    // lift confidence: medium
    private static lz lambda$withBlockOverride$0(int arg0, char arg1, wX arg2, char arg3, i9 arg4, il arg5, y_ arg6) {
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v38;
            long v42;
            long v46;
            long v48;
            long v52;
            long v56;
            long v59;
            long v65;
            long v66;
            long v70;
            long v74;
            long v77;
            long v85;
            long v89;
            long v92;
            long v100;
            long v102;
            long v108;
            long v110;
            long v112;
            long v115;
            long v120;
            long v126;
            long v129;
            long v137;
            long v139;
            long v143;
            long v148;
            long v156;
            long v160;
            long v161;
            long v168;
            long v170;
            long v177;
            long v180;
            long v187;
            long v193;
            long v199;
            long v201;
            long v205;
            long v210;
            long v211;
            long v221;
            long v222;
            long v225;
            long v228;
            long v231;
            long v234;
            long v244;
            long v247;
            long v249;
            long v253;
            long v271;
            long v280;
            long v283;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;

        if (((int)(NativeSupport.raw(7273, v296))) == 0) {
            v74 = Object.lookup();
            v77 = new Class[3];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v85 = MethodType.methodType();
            v74.findStatic();
            return null;
            v89 = new Class[3];
            v92 = env;
            NativeSupport.raw(a1, v89, 0, Object.class);
            v89[1] = Long.TYPE;
            v89[2] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v74;
            v102[1] = "\u00f8";
            v102[2] = v100;
            v296 = InternalUtil.invokeMethodHandle();
            v296 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v296);
            v296 = sub_46EF4360ED20(a1, 7273, v108);
        }
        v14 = new Object[3];
        v14[0] = arg6;
        v19 = Long.valueOf();
        v14[1] = v19;
        v20 = Long.valueOf();
        v14[2] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7274, v296))) == 0) {
            v110 = Object.lookup();
            return null;
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v120 = MethodType.methodType();
            v110.findStatic();
            return null;
            v126 = new Class[3];
            v129 = env;
            NativeSupport.raw(a1, v126, 0, Object.class);
            v126[1] = Long.TYPE;
            v126[2] = Long.TYPE;
            v137 = MethodType.methodType();
            v139 = new Object[3];
            v139[0] = v110;
            v139[1] = "\u00f8";
            v139[2] = v137;
            v296 = InternalUtil.invokeMethodHandle();
            v296 = InternalUtil.spreadOf();
            v143 = NewGlobalRef(v296);
            v296 = sub_46EF4360ED20(a1, 7274, v143);
        }
        v26 = new Object[3];
        v26[0] = arg6;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7276, v296))) == 0) {
            v301 = Object.lookup();
            v148 = new Class[2];
            v148[0] = Object.class;
            v148[1] = Object.class;
            v297 = MethodType.methodType();
            v156 = new Class[6];
            v160 = env;
            v161 = NativeSupport.raw(a1, Long.class);
            v156[0] = v161;
            v156[1] = wX.class;
            v156[2] = i9.class;
            v156[3] = il.class;
            v156[4] = y_.class;
            v156[5] = wX.class;
            v280 = (int)(((int)(v156 >>> 32)) >>> 32);
            v168 = MethodType.methodType();
            v280 = 6;
            v300 = MethodHandleNatives.linkMethodHandleConstant();
            v170 = new Class[2];
            v170[0] = y_.class;
            v170[1] = wX.class;
            v302 = MethodType.methodType();
            v177 = new Class[6];
            v180 = env;
            NativeSupport.raw(a1, v177, 0, MethodHandles.Lookup.class);
            v177[1] = String.class;
            v177[2] = MethodType.class;
            v177[3] = MethodType.class;
            v177[4] = MethodHandle.class;
            v177[5] = MethodType.class;
            v187 = MethodType.methodType();
            v299 = v301.findStatic();
            return null;
            v193 = new Class[4];
            v193[0] = Long.TYPE;
            v193[1] = wX.class;
            v193[2] = i9.class;
            v193[3] = il.class;
            v199 = MethodType.methodType();
            v201 = new Object[6];
            v201[0] = v301;
            v201[1] = "apply";
            v201[2] = v199;
            v201[3] = v297;
            v201[4] = v300;
            v201[5] = v302;
            v296 = InternalUtil.invokeMethodHandle();
            v296 = InternalUtil.spreadOf();
            v205 = NewGlobalRef(v296);
            v296 = sub_46EF4360ED20(a1, 7276, v205);
        }
        v38 = new Object[4];
        v42 = Long.valueOf();
        v38[0] = v42;
        v38[1] = arg2;
        v38[2] = arg4;
        v38[3] = arg5;
        v46 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7279, v296))) == 0) {
            v301 = Object.lookup();
            v210 = new Class[1];
            v211 = env;
            NativeSupport.raw(a1, v210, 0, Object.class);
            v295 = MethodType.methodType();
            v298 = new Class[2];
            v221 = env;
            v222 = NativeSupport.raw(a1, Long.class);
            v298[0] = v222;
            v225 = env;
            NativeSupport.raw(a1, v298, 1);
            v283 = (int)(((int)(v298 >>> 32)) >>> 32);
            v299 = MethodType.methodType();
            v283 = 6;
            v300 = MethodHandleNatives.linkMethodHandleConstant();
            v228 = new Class[1];
            v228[0] = y_.class;
            v302 = MethodType.methodType();
            v231 = new Class[6];
            v234 = env;
            NativeSupport.raw(a1, v231, 0, MethodHandles.Lookup.class);
            v231[1] = String.class;
            v231[2] = MethodType.class;
            v231[3] = MethodType.class;
            v231[4] = MethodHandle.class;
            v231[5] = MethodType.class;
            v299 = MethodType.methodType();
            v301 = v301.findStatic();
            v244 = new Class[1];
            v244[0] = Long.TYPE;
            v247 = MethodType.methodType();
            v249 = new Object[6];
            v249[0] = v301;
            v249[1] = "apply";
            v249[2] = v247;
            v249[3] = v295;
            v249[4] = v300;
            v249[5] = v302;
            v296 = InternalUtil.invokeMethodHandle();
            v296 = InternalUtil.spreadOf();
            v253 = NewGlobalRef(v296);
            v296 = sub_46EF4360ED20(a1, 7279, v253);
        }
        v48 = new Object[1];
        v52 = Long.valueOf();
        v48[0] = v52;
        v56 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7282, v296))) == 0) {
            v301 = Object.lookup();
            v297 = new Class[3];
            v297[0] = MethodHandles.Lookup.class;
            v297[1] = String.class;
            v297[2] = MethodType.class;
            v295 = MethodType.methodType();
            v300 = v301.findStatic();
            v302 = new Class[7];
            v302[0] = Object.class;
            v302[1] = Object.class;
            v302[2] = Object.class;
            v302[3] = Object.class;
            v302[4] = Object.class;
            v302[5] = Long.TYPE;
            v302[6] = Long.TYPE;
            v297 = MethodType.methodType();
            v295 = new Object[3];
            v295[0] = v301;
            v295[1] = aBxes;
            v295[2] = v297;
            v296 = InternalUtil.invokeMethodHandle();
            v296 = InternalUtil.spreadOf();
            v271 = NewGlobalRef(v296);
            v296 = sub_46EF4360ED20(a1, 7282, v271);
        }
        v59 = new Object[7];
        v59[0] = v24;
        v59[1] = v36;
        v59[2] = arg6;
        v59[3] = v46;
        v59[4] = v56;
        v65 = Long.valueOf();
        v59[5] = v65;
        v66 = Long.valueOf();
        v59[6] = v66;
        v70 = InternalUtil.invokeSpread();
        if ((lz.class != 0) && ((v70 instanceof lz) == 0)) {
        }
    }

    // native EA: 0x46ef42553a40  ((JLa/y_;)La/lz;)
    // lift confidence: low
    private static lz lambda$withBlockOverride$2(long arg0, y_ arg1) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v52;
            long v53;
            long v55;
            long v58;
            long v66;
            long v70;
            long v73;
            long v81;
            long v83;
            long v89;
            long v91;
            long v93;
            long v96;
            long v101;
            long v107;
            long v110;
            long v118;
            long v120;
            long v124;
            long v127;
            long v130;
            long v135;
            long v138;
            long v140;
            long v148;
            long v150;
            long v154;
            long v157;
            long v160;
            long v165;
            long v168;
            long v171;
            long v179;
            long v181;
            long v185;
            long v189;
            long v191;
            long v192;
            long v197;
            long v198;
            long v202;
            long v206;
            long v212;
            long v219;
            long v222;
            long v231;
            long v233;
            long v237;
            long v239;
            long v244;
            long v245;
            long v248;
            long v252;
            long v258;
            long v268;
            long v277;
            long v279;
            long v283;
            long v285;
            long v290;
            long v291;
            long v294;
            long v298;
            long v304;
            long v311;
            long v327;
            long v329;
            long v333;
            long v335;
            long v340;
            long v342;
            long v343;
            long v348;
            long v349;
            long v354;
            long v360;
            long v367;
            long v376;
            long v378;
            long v382;
            long v384;
            long v390;
            long v391;
            long v395;
            long v397;
            long v403;
            long v409;
            long v418;
            long v420;
            long v424;
            long v427;
            long v432;
            long v433;
            long v437;
            long v439;
            long v445;
            long v451;
            long v461;
            long v463;
            long v467;
            long v471;
            long v476;
            long v477;
            long v483;
            long v486;
            long v491;
            long v497;
            long v500;
            long v508;
            long v510;
            long v514;
            long v542;
            long v543;
            long v544;
            long v545;
            long v546;

        if (((int)(NativeSupport.raw(7277, v542))) == 0) {
            v55 = Object.lookup();
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v66 = MethodType.methodType();
            v55.findStatic();
            return null;
            v70 = new Class[3];
            v73 = env;
            NativeSupport.raw(a1, v70, 0, Object.class);
            v70[1] = Long.TYPE;
            v70[2] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "\u00f8";
            v83[2] = v81;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 7277, v89);
        }
        v10 = new Object[3];
        v10[0] = arg1;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7278, v542))) == 0) {
            v91 = Object.lookup();
            return null;
            v93 = new Class[3];
            v96 = env;
            NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v101 = MethodType.methodType();
            v91.findStatic();
            return null;
            v107 = new Class[3];
            v110 = env;
            NativeSupport.raw(a1, v107, 0, Object.class);
            v107[1] = Long.TYPE;
            v107[2] = Long.TYPE;
            v118 = MethodType.methodType();
            v120 = new Object[3];
            v120[0] = v91;
            v120[1] = "\u00f8";
            v120[2] = v118;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 7278, v124);
        }
        v22 = new Object[3];
        v22[0] = arg1;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7280, v542))) == 0) {
            v545 = Object.lookup();
            v127 = new Class[3];
            v130 = env;
            NativeSupport.raw(a1, v127, 0, MethodHandles.Lookup.class);
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v135 = MethodType.methodType();
            v543 = v545.findStatic();
            v138 = new Class[4];
            v138[0] = Object.class;
            v140 = env;
            NativeSupport.raw(a1, v138, 1, Object.class);
            v138[2] = Long.TYPE;
            v138[3] = Long.TYPE;
            v148 = MethodType.methodType();
            v150 = new Object[3];
            v150[0] = v545;
            v150[1] = "\u00f8";
            v150[2] = v148;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 7280, v154);
        }
        v35 = new Object[4];
        v35[0] = v20;
        v35[1] = v32;
        v40 = Long.valueOf();
        v35[2] = v40;
        v41 = Long.valueOf();
        v35[3] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7281, v542))) == 0) {
            v545 = Object.lookup();
            return null;
            v157 = new Class[3];
            v160 = env;
            NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
            v157[1] = String.class;
            v157[2] = MethodType.class;
            v165 = MethodType.methodType();
            return null;
            v543 = v545.findStatic();
            return null;
            v168 = new Class[3];
            v171 = env;
            NativeSupport.raw(a1, v168, 0, Object.class);
            v168[1] = Long.TYPE;
            v168[2] = Long.TYPE;
            v179 = MethodType.methodType();
            v181 = new Object[3];
            v181[0] = v545;
            v181[1] = "\u00f8";
            v181[2] = v179;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v185 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 7281, v185);
        }
        v47 = new Object[3];
        v47[0] = arg1;
        v52 = Long.valueOf();
        v47[1] = v52;
        v53 = Long.valueOf();
        v47[2] = v53;
        v189 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7283, v542))) == 0) {
            v545 = Object.lookup();
            v483 = new Class[3];
            v486 = env;
            NativeSupport.raw(a1, v483, 0, MethodHandles.Lookup.class);
            v483[1] = String.class;
            v483[2] = MethodType.class;
            v491 = MethodType.methodType();
            v546 = v545.findStatic();
            v497 = new Class[3];
            v500 = env;
            NativeSupport.raw(a1, v497, 0, Object.class);
            v497[1] = Long.TYPE;
            v497[2] = Long.TYPE;
            v508 = MethodType.methodType();
            v510 = new Object[3];
            v510[0] = v545;
            v510[1] = "i";
            v510[2] = v508;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v514 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 7283, v514);
        }
        v191 = new Object[3];
        v192 = env;
        NativeSupport.raw(a1, v191, 0, v45);
        v197 = Long.valueOf();
        v191[1] = v197;
        v198 = Long.valueOf();
        v191[2] = v198;
        v202 = InternalUtil.invokeSpread();
        v202.doubleValue();
        if (((int)(NativeSupport.raw(7284, v542))) == 0) {
            v544 = Object.lookup();
            v206 = new Class[3];
            v206[0] = MethodHandles.Lookup.class;
            v206[1] = String.class;
            v206[2] = MethodType.class;
            v212 = MethodType.methodType();
            v543 = v544.findStatic();
            v219 = new Class[3];
            v222 = env;
            NativeSupport.raw(a1, v219, 0, Object.class);
            v219[1] = Long.TYPE;
            v219[2] = Long.TYPE;
            v231 = MethodType.methodType();
            v233 = new Object[3];
            v233[0] = v544;
            v233[1] = "i";
            v233[2] = v231;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v237 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 7284, v237);
        }
        v239 = new Object[3];
        v239[0] = v45;
        v244 = Long.valueOf();
        v239[1] = v244;
        v245 = Long.valueOf();
        v239[2] = v245;
        v248 = InternalUtil.invokeSpread();
        v248.doubleValue();
        if (((int)(NativeSupport.raw(7285, v542))) == 0) {
            v543 = Object.lookup();
            return null;
            v252 = new Class[3];
            v252[0] = MethodHandles.Lookup.class;
            v252[1] = String.class;
            v252[2] = MethodType.class;
            v258 = MethodType.methodType();
            v543 = v543.findStatic();
            v268 = new Class[3];
            v268[0] = Object.class;
            v268[1] = Long.TYPE;
            v268[2] = Long.TYPE;
            v277 = MethodType.methodType();
            v279 = new Object[3];
            v279[0] = v543;
            v279[1] = "i";
            v279[2] = v277;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v283 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 7285, v283);
        }
        v285 = new Object[3];
        v285[0] = v45;
        v290 = Long.valueOf();
        v285[1] = v290;
        v291 = Long.valueOf();
        v285[2] = v291;
        v294 = InternalUtil.invokeSpread();
        v294.doubleValue();
        if (((int)(NativeSupport.raw(7287, v542))) == 0) {
            v544 = Object.lookup();
            return null;
            v298 = new Class[3];
            v298[0] = MethodHandles.Lookup.class;
            v298[1] = String.class;
            v298[2] = MethodType.class;
            v304 = MethodType.methodType();
            v544 = v544.findStatic();
            v311 = new Class[5];
            v311[0] = Double.TYPE;
            v311[1] = Double.TYPE;
            v311[2] = Double.TYPE;
            v311[3] = Long.TYPE;
            v311[4] = Long.TYPE;
            v327 = MethodType.methodType();
            v329 = new Object[3];
            v329[0] = v544;
            v329[1] = aBxes;
            v329[2] = v327;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v333 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 7287, v333);
        }
        v335 = new Object[5];
        v340 = Double.valueOf();
        v335[0] = v340;
        v342 = Double.valueOf();
        v335[1] = v342;
        v343 = Double.valueOf();
        v335[2] = v343;
        v348 = Long.valueOf();
        v335[3] = v348;
        v349 = Long.valueOf();
        v335[4] = v349;
        v544 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7288, v542))) == 0) {
            v543 = Object.lookup();
            return null;
            v354 = new Class[3];
            v354[0] = MethodHandles.Lookup.class;
            v354[1] = String.class;
            v354[2] = MethodType.class;
            v360 = MethodType.methodType();
            v543 = v543.findStatic();
            v367 = new Class[3];
            v367[0] = Object.class;
            v367[1] = Long.TYPE;
            v367[2] = Long.TYPE;
            v376 = MethodType.methodType();
            v378 = new Object[3];
            v378[0] = v543;
            v378[1] = "\u00f8";
            v378[2] = v376;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v382 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 7288, v382);
        }
        v384 = new Object[3];
        v384[0] = arg1;
        v390 = Long.valueOf();
        v384[1] = v390;
        v391 = Long.valueOf();
        v384[2] = v391;
        v543 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7289, v542))) == 0) {
            v395 = Object.lookup();
            return null;
            v397 = new Class[3];
            v397[0] = MethodHandles.Lookup.class;
            v397[1] = String.class;
            v397[2] = MethodType.class;
            v403 = MethodType.methodType();
            return null;
            v546 = v395.findStatic();
            return null;
            v409 = new Class[3];
            v409[0] = Object.class;
            v409[1] = Long.TYPE;
            v409[2] = Long.TYPE;
            v418 = MethodType.methodType();
            v420 = new Object[3];
            v420[0] = v395;
            v420[1] = aBxes;
            v420[2] = v418;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v424 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 7289, v424);
        }
        v427 = new Object[3];
        v427[0] = v543;
        v432 = Long.valueOf();
        v427[1] = v432;
        v433 = Long.valueOf();
        v427[2] = v433;
        v543 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7291, v542))) == 0) {
            v437 = Object.lookup();
            return null;
            v439 = new Class[3];
            v439[0] = MethodHandles.Lookup.class;
            v439[1] = String.class;
            v439[2] = MethodType.class;
            v445 = MethodType.methodType();
            return null;
            v546 = v437.findStatic();
            return null;
            v451 = new Class[5];
            v451[0] = Object.class;
            v451[1] = Object.class;
            v451[2] = Object.class;
            v451[3] = Long.TYPE;
            v451[4] = Long.TYPE;
            v461 = MethodType.methodType();
            v463 = new Object[3];
            v463[0] = v437;
            v463[1] = aBxes;
            v463[2] = v461;
            v542 = InternalUtil.invokeMethodHandle();
            v542 = InternalUtil.spreadOf();
            v467 = NewGlobalRef(v542);
            v542 = sub_46EF4360ED20(a1, 7291, v467);
        }
        v471 = new Object[5];
        v471[0] = v189;
        v471[1] = v544;
        v471[2] = v543;
        v476 = Long.valueOf();
        v471[3] = v476;
        v477 = Long.valueOf();
        v471[4] = v477;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42559c70  ((JLa/wX;La/i9;La/il;La/y_;La/wX;)La/lz;)
    // lift confidence: low
    private static lz lambda$withBlockOverride$1(long arg0, wX arg1, i9 arg2, il arg3, y_ arg4, wX arg5) {
            long v14;
            long v15;
            long v21;
            long v22;
            long v26;
            byte v28;
            long v31;
            long v36;
            long v37;
            long v41;
            long v43;
            long v44;
            long v46;
            long v53;
            long v55;
            long v61;
            long v63;
            long v71;
            long v74;
            long v76;
            long v82;
            long v139;
            long v144;
            long v145;
            long v150;
            long v152;
            long v158;
            long v162;
            long v165;
            long v174;
            long v176;
            long v182;
            long v184;
            long v186;
            long v194;
            long v198;
            long v201;
            long v210;
            long v212;
            long v218;
            long v220;
            long v225;
            long v226;
            long v231;
            long v236;
            long v237;
            long v242;
            long v247;
            long v248;
            long v253;
            long v259;
            long v266;
            long v277;
            long v279;
            long v283;
            long v287;
            long v288;
            long v289;
            long v294;
            long v295;
            long v299;
            long v301;
            long v307;
            long v311;
            long v321;
            long v323;
            long v327;
            long v329;
            long v334;
            long v335;
            long v339;
            long v341;
            long v347;
            long v353;
            long v363;
            long v365;
            long v369;
            long v372;
            long v378;
            long v379;
            long v384;
            long v386;
            long v393;
            long v398;
            long v407;
            long v409;
            long v415;
            long v418;
            long v423;
            long v424;
            long v428;
            long v430;
            long v437;
            long v445;
            long v455;
            long v457;
            long v461;
            long v464;
            long v469;
            long v470;
            long v474;
            long v477;
            long v479;
            long v486;
            long v491;
            long v500;
            long v502;
            long v508;
            long v511;
            long v516;
            long v517;
            long v521;
            long v523;
            long v530;
            long v538;
            long v548;
            long v550;
            long v554;
            long v557;
            long v562;
            long v563;
            long v567;
            long v571;
            long v574;
            long v579;
            long v582;
            long v585;
            long v593;
            long v595;
            long v599;
            long v602;
            long v608;
            long v612;
            long v615;
            long v623;
            long v625;
            long v629;
            long v632;
            long v635;
            long v641;
            long v645;
            long v648;
            long v657;
            long v659;
            long v663;
            long v697;
            long v698;
            long v699;
            long v700;
            long v701;
            long v702;
            long v703;
            long v704;

        if (((int)(NativeSupport.raw(7286, v697))) != 0) {
            // goto LABEL_6;
        }
        if (Object.class == 0) {
            // goto LABEL_34;
        }
        if (lookup == 0) {
            // goto LABEL_34;
        }
        v43 = Object.lookup();
        // goto LABEL_34;
        v14 = env;
        if (Class.class == 0) {
            // goto LABEL_61;
        }
        v46 = NativeSupport.raw(a1, 3, Class.class, 0);
        v14 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_61;
        }
        NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
        v14 = env;
        if (String.class == 0) {
            // goto LABEL_61;
        }
        NativeSupport.raw(a1, v46, 1, String.class);
        v14 = env;
        if (MethodType.class == 0) {
            // goto LABEL_61;
        }
        NativeSupport.raw(a1, v46, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_34;
        }
        v53 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        // goto LABEL_34;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_34;
        }
        v55 = env;
        if (self.findStatic == 0) {
            v44 = NativeSupport.raw(a1);
            // goto LABEL_62;
        }
        NativeSupport.raw(a1, aBxes);
        v43.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (Boolean.class == 0) {
            // goto LABEL_34;
        }
        v61 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_150;
        }
        v698 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v14 = env;
        if (Class.class == 0) {
            // goto LABEL_61;
        }
        v63 = NativeSupport.raw(a1, 4, Class.class, 0);
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_61;
        }
        NativeSupport.raw(a1, v63, 0, Object.class);
        v63[1] = Object.class;
        if (Long.class == 0) {
            // label LABEL_34:
            v44 = NativeSupport.exceptionOccurred();
            // goto LABEL_62;
        }
        v61 = env;
        v71 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v63[2] = v71;
        v63[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_34;
        }
        v74 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        v14 = env;
        if (Object.class == 0) {
            // goto LABEL_61;
        }
        v76 = NativeSupport.raw(a1, 3, Object.class, 0, v63, v53);
        v76[0] = v43;
        v76[1] = "\u00f8";
        v76[2] = v74;
        if (InternalUtil.class == 0) {
            // goto LABEL_34;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_34;
        }
        v697 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_34;
        }
        v697 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        v82 = NewGlobalRef(v697);
        v697 = sub_46EF4360ED20(a1, 7286, v82);
        // label LABEL_6:
        v14 = env;
        if (Object.class == 0) {
            // label LABEL_61:
            v44 = NativeSupport.raw(a1);
            // goto LABEL_62;
        }
        v15 = NativeSupport.raw(a1, 4, Object.class, 0);
        v15[0] = arg5;
        v15[1] = arg1;
        if (Long.class == 0) {
            // goto LABEL_34;
        }
        if (Long.class == 0) {
            // goto LABEL_34;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_34;
        }
        v21 = Long.valueOf();
        v15[2] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        v22 = Long.valueOf();
        v15[3] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_34;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_34;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_34;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (Boolean.class == 0) {
            // goto LABEL_34;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_34;
        }
        v28 = v26.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_34;
        }
        if (v28 == 0) {
            if (((int)(NativeSupport.raw(7292, v697))) == 0) {
                v184 = Object.lookup();
                return null;
                v186 = new Class[3];
                v186[0] = MethodHandles.Lookup.class;
                v186[1] = String.class;
                v186[2] = MethodType.class;
                v194 = MethodType.methodType();
                return null;
                v698 = v184.findStatic();
                return null;
                v198 = new Class[4];
                v198[0] = Object.class;
                v201 = env;
                NativeSupport.raw(a1, v198, 1, Object.class);
                v198[2] = Long.TYPE;
                v198[3] = Long.TYPE;
                v210 = MethodType.methodType();
                v212 = new Object[3];
                v212[0] = v184;
                v212[1] = "\u00f8";
                v212[2] = v210;
                v697 = InternalUtil.invokeMethodHandle();
                v697 = InternalUtil.spreadOf();
                v218 = NewGlobalRef(v697);
                v697 = sub_46EF4360ED20(a1, 7292, v218);
            }
            v139 = new Object[4];
            v139[0] = arg3;
            v139[1] = arg5;
            v144 = Long.valueOf();
            v139[2] = v144;
            v145 = Long.valueOf();
            v139[3] = v145;
            a5 = InternalUtil.invokeSpread();
        }
        if (((int)(NativeSupport.raw(7294, v697))) == 0) {
            v150 = Object.lookup();
            return null;
            v152 = new Class[3];
            v152[0] = MethodHandles.Lookup.class;
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v158 = MethodType.methodType();
            return null;
            v701 = v150.findStatic();
            return null;
            v162 = new Class[4];
            v162[0] = Object.class;
            v165 = env;
            NativeSupport.raw(a1, v162, 1, Object.class);
            v162[2] = Long.TYPE;
            v162[3] = Long.TYPE;
            v174 = MethodType.methodType();
            v176 = new Object[3];
            v176[0] = v150;
            v176[1] = "\u00f8";
            v176[2] = v174;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 7294, v182);
        }
        v31 = new Object[4];
        v31[0] = arg3;
        v31[1] = arg5;
        v36 = Long.valueOf();
        v31[2] = v36;
        v37 = Long.valueOf();
        v31[3] = v37;
        v41 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7295, v697))) == 0) {
            v698 = Object.lookup();
            return null;
            v571 = new Class[3];
            v574 = env;
            NativeSupport.raw(a1, v571, 0, MethodHandles.Lookup.class);
            v571[1] = String.class;
            v571[2] = MethodType.class;
            v579 = MethodType.methodType();
            return null;
            v699 = v698.findStatic();
            return null;
            v582 = new Class[3];
            v585 = env;
            NativeSupport.raw(a1, v582, 0, Object.class);
            v582[1] = Long.TYPE;
            v582[2] = Long.TYPE;
            v593 = MethodType.methodType();
            v595 = new Object[3];
            v595[0] = v698;
            v595[1] = "\u00f8";
            v595[2] = v593;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v599 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 7295, v599);
        }
        v220 = new Object[3];
        v220[0] = arg4;
        v225 = Long.valueOf();
        v220[1] = v225;
        v226 = Long.valueOf();
        v220[2] = v226;
        v698 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7297, v697))) == 0) {
            v701 = Object.lookup();
            v602 = new Class[3];
            v602[0] = MethodHandles.Lookup.class;
            v602[1] = String.class;
            v602[2] = MethodType.class;
            v608 = MethodType.methodType();
            return null;
            v700 = v701.findStatic();
            v612 = new Class[3];
            v615 = env;
            NativeSupport.raw(a1, v612, 0, Object.class);
            v612[1] = Long.TYPE;
            v612[2] = Long.TYPE;
            v623 = MethodType.methodType();
            v625 = new Object[3];
            v625[0] = v701;
            v625[1] = "\u00f8";
            v625[2] = v623;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v629 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 7297, v629);
        }
        v231 = new Object[3];
        v231[0] = arg4;
        v236 = Long.valueOf();
        v231[1] = v236;
        v237 = Long.valueOf();
        v231[2] = v237;
        v701 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7298, v697))) == 0) {
            v699 = Object.lookup();
            return null;
            v632 = new Class[3];
            v635 = env;
            NativeSupport.raw(a1, v632, 0, MethodHandles.Lookup.class);
            v632[1] = String.class;
            v632[2] = MethodType.class;
            v641 = MethodType.methodType();
            v700 = v699.findStatic();
            v645 = new Class[6];
            v645[0] = Object.class;
            v645[1] = Object.class;
            v645[2] = Object.class;
            v648 = env;
            NativeSupport.raw(a1, v645, 3, Object.class);
            v645[4] = Long.TYPE;
            v645[5] = Long.TYPE;
            v657 = MethodType.methodType();
            v659 = new Object[3];
            v659[0] = v699;
            v659[1] = "\u00f8";
            v659[2] = v657;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v663 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 7298, v663);
        }
        v242 = new Object[6];
        v242[0] = arg3;
        v242[1] = arg4;
        v242[2] = a5;
        v242[3] = arg5;
        v247 = Long.valueOf();
        v242[4] = v247;
        v248 = Long.valueOf();
        v242[5] = v248;
        v700 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7300, v697))) == 0) {
            v703 = Object.lookup();
            return null;
            v253 = new Class[3];
            v253[0] = MethodHandles.Lookup.class;
            v253[1] = String.class;
            v253[2] = MethodType.class;
            v259 = MethodType.methodType();
            v704 = v703.findStatic();
            v266 = new Class[8];
            v266[0] = Object.class;
            v266[1] = Object.class;
            v266[2] = Object.class;
            v266[3] = Object.class;
            v266[4] = Object.class;
            v266[5] = Object.class;
            v266[6] = Long.TYPE;
            v266[7] = Long.TYPE;
            v277 = MethodType.methodType();
            v279 = new Object[3];
            v279[0] = v703;
            v279[1] = "\u00f8";
            v279[2] = v277;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v283 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 7300, v283);
        }
        v287 = new Object[8];
        v287[0] = arg3;
        v288 = env;
        NativeSupport.raw(a1, v287, 1, v698);
        v289 = env;
        NativeSupport.raw(a1, v287, 2, v701);
        v287[3] = arg5;
        v287[4] = v700;
        v287[5] = a5;
        v294 = Long.valueOf();
        v287[6] = v294;
        v295 = Long.valueOf();
        v287[7] = v295;
        v701 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7301, v697))) == 0) {
            v299 = Object.lookup();
            return null;
            v301 = new Class[3];
            v301[0] = MethodHandles.Lookup.class;
            v301[1] = String.class;
            v301[2] = MethodType.class;
            v307 = MethodType.methodType();
            return null;
            v702 = v299.findStatic();
            return null;
            v311 = new Class[6];
            v311[0] = Object.class;
            v311[1] = Object.class;
            v311[2] = Object.class;
            v311[3] = Object.class;
            v311[4] = Long.TYPE;
            v311[5] = Long.TYPE;
            v321 = MethodType.methodType();
            v323 = new Object[3];
            v323[0] = v299;
            v323[1] = "\u00f8";
            v323[2] = v321;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v327 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 7301, v327);
        }
        v329 = new Object[6];
        v329[0] = arg3;
        v329[1] = arg4;
        v329[2] = v41;
        v329[3] = arg5;
        v334 = Long.valueOf();
        v329[4] = v334;
        v335 = Long.valueOf();
        v329[5] = v335;
        v702 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7302, v697))) == 0) {
            v339 = Object.lookup();
            return null;
            v341 = new Class[3];
            v341[0] = MethodHandles.Lookup.class;
            v341[1] = String.class;
            v341[2] = MethodType.class;
            v347 = MethodType.methodType();
            return null;
            v703 = v339.findStatic();
            return null;
            v353 = new Class[6];
            v353[0] = Object.class;
            v353[1] = Object.class;
            v353[2] = Object.class;
            v353[3] = Object.class;
            v353[4] = Long.TYPE;
            v353[5] = Long.TYPE;
            v363 = MethodType.methodType();
            v365 = new Object[3];
            v365[0] = v339;
            v365[1] = "\u00f8";
            v365[2] = v363;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v369 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 7302, v369);
        }
        v372 = new Object[6];
        v372[0] = v702;
        v372[1] = v698;
        v372[2] = v701;
        v372[3] = arg5;
        v378 = Long.valueOf();
        v372[4] = v378;
        v379 = Long.valueOf();
        v372[5] = v379;
        v700 = InternalUtil.invokeSpread();
        if (v701 != 0) {
            if (((int)(NativeSupport.raw(7306, v697))) == 0) {
                v384 = Object.lookup();
                return null;
                v386 = new Class[3];
                v386[0] = MethodHandles.Lookup.class;
                v386[1] = String.class;
                v386[2] = MethodType.class;
                v393 = MethodType.methodType();
                return null;
                v698 = v384.findStatic();
                return null;
                v398 = new Class[3];
                v398[0] = Object.class;
                v398[1] = Long.TYPE;
                v398[2] = Long.TYPE;
                v407 = MethodType.methodType();
                v409 = new Object[3];
                v409[0] = v384;
                v409[1] = "\u00f8";
                v409[2] = v407;
                v697 = InternalUtil.invokeMethodHandle();
                v697 = InternalUtil.spreadOf();
                v415 = NewGlobalRef(v697);
                v697 = sub_46EF4360ED20(a1, 7306, v415);
            }
            v418 = new Object[3];
            v418[0] = v701;
            v423 = Long.valueOf();
            v418[1] = v423;
            v424 = Long.valueOf();
            v418[2] = v424;
            v702 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(7307, v697))) == 0) {
                v428 = Object.lookup();
                return null;
                v430 = new Class[3];
                v430[0] = MethodHandles.Lookup.class;
                v430[1] = String.class;
                v430[2] = MethodType.class;
                v437 = MethodType.methodType();
                return null;
                v703 = v428.findStatic();
                v445 = new Class[4];
                v445[0] = Object.class;
                v445[1] = Object.class;
                v445[2] = Long.TYPE;
                v445[3] = Long.TYPE;
                v455 = MethodType.methodType();
                v457 = new Object[3];
                v457[0] = v428;
                v457[1] = "\u00f8";
                v457[2] = v455;
                v697 = InternalUtil.invokeMethodHandle();
                v697 = InternalUtil.spreadOf();
                v461 = NewGlobalRef(v697);
                v697 = sub_46EF4360ED20(a1, 7307, v461);
            }
            v464 = new Object[4];
            v464[0] = v698;
            v464[1] = v702;
            v469 = Long.valueOf();
            v464[2] = v469;
            v470 = Long.valueOf();
            v464[3] = v470;
            v474 = InternalUtil.invokeSpread();
            v474.doubleValue();
        }
        if (v700 == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(7309, v697))) == 0) {
            v477 = Object.lookup();
            return null;
            v479 = new Class[3];
            v479[0] = MethodHandles.Lookup.class;
            v479[1] = String.class;
            v479[2] = MethodType.class;
            v486 = MethodType.methodType();
            return null;
            v698 = v477.findStatic();
            return null;
            v491 = new Class[3];
            v491[0] = Object.class;
            v491[1] = Long.TYPE;
            v491[2] = Long.TYPE;
            v500 = MethodType.methodType();
            v502 = new Object[3];
            v502[0] = v477;
            v502[1] = "\u00f8";
            v502[2] = v500;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v508 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 7309, v508);
        }
        v511 = new Object[3];
        v511[0] = v700;
        v516 = Long.valueOf();
        v511[1] = v516;
        v517 = Long.valueOf();
        v511[2] = v517;
        v702 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7310, v697))) == 0) {
            v521 = Object.lookup();
            return null;
            v523 = new Class[3];
            v523[0] = MethodHandles.Lookup.class;
            v523[1] = String.class;
            v523[2] = MethodType.class;
            v530 = MethodType.methodType();
            return null;
            v703 = v521.findStatic();
            v538 = new Class[4];
            v538[0] = Object.class;
            v538[1] = Object.class;
            v538[2] = Long.TYPE;
            v538[3] = Long.TYPE;
            v548 = MethodType.methodType();
            v550 = new Object[3];
            v550[0] = v521;
            v550[1] = "\u00f8";
            v550[2] = v548;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v554 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 7310, v554);
        }
        v557 = new Object[4];
        v557[0] = v698;
        v557[1] = v702;
        v562 = Long.valueOf();
        v557[2] = v562;
        v563 = Long.valueOf();
        v557[3] = v563;
        v567 = InternalUtil.invokeSpread();
        v567.doubleValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42561ae0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42561af0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4241;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (x2.c == 0) {
            // goto LABEL_206;
        }
        v158 = x2.c.get(v9);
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
        if (x2.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= x2.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(x2.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(x2.b, v40, 2);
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
        if (x2.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = x2.d.get(v158);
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
            if (((int)(NativeSupport.raw(7303, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 7303, v119);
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
            if (((int)(NativeSupport.raw(7305, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 7305, v125);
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
                        if (((int)(NativeSupport.raw(7311, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x320078002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 7311, v155);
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
            if (x2.class == 0) {
                // goto LABEL_185;
            }
            if (x2.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (x2.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, x2.class, x2.d);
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
        if (x2.c == 0) {
            // goto LABEL_206;
        }
        v158 = x2.c.putIfAbsent(v9);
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

    // native EA: 0x46ef42563f90  ((IJIIJ)I)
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

    // native EA: 0x46ef42564090  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = x2.a(v73);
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

    // native EA: 0x46ef42564c90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (x2.class == 0) {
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
        if (((int)(NativeSupport.raw(7314, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 7314, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(7315, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 7315, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(7317, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 7317, v86);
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

    // native EA: 0x46ef42565f00  ((JJ)I)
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
        if (x2.class == 0) {
            // goto LABEL_138;
        }
        if (x2.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (x2.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= x2.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (x2.f[0] != 0) {
            // goto LABEL_7;
        }
        if (x2.class == 0) {
            // goto LABEL_138;
        }
        if (x2.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (x2.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= x2.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((x2.e[0] != 0) && ((x2.e[0] instanceof String) != 0)) {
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
                    v62 = ((-20) + ((v5 >> 35) & 0x7F)) + ((((-20) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = x2.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (x2.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = x2.e[0].toCharArray();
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
                        if (x2.class == 0) {
                            break;
                        }
                        if (x2.f == 0) {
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
                        if (x2.f == 0) {
                            // goto LABEL_135;
                        }
                        x2.f[(int)v6] = v50;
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

    // native EA: 0x46ef42566dc0  (()V)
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
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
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
            Object[] v417 = new Object[3];
            Object[] v419 = new Object[4];
            Object[] v421 = new Object[5];
            Object[] v424 = new Object[5];
            Object[] v427 = new Object[5];
            Object[] v430 = new Object[5];
            Object[] v432 = new Object[5];
            Object[] v434 = new Object[5];
            Object[] v436 = new Object[5];
            Object[] v438 = new Object[5];
            Object[] v440 = new Object[5];
            Object[] v442 = new Object[6];
            Object[] v445 = new Object[6];
            Object[] v447 = new Object[6];
            Object[] v449 = new Object[5];
            Object[] v451 = new Object[5];
            Object[] v453 = new Object[5];
            Object[] v455 = new Object[8];
            Object[] v458 = new Object[8];
            Object[] v471 = new Object[8];
            Object[] v484 = new Object[8];
            Object[] v487 = new Object[4];
            Object[] v488 = new Object[4];
            Object[] v489 = new Object[7];
            Object[] v491 = new Object[8];
            Object[] v493 = new Object[6];
            Object[] v494 = new Object[6];
            Object[] v495 = new Object[6];
            Object[] v496 = new Object[6];
            Object[] v497 = new Object[13];
            Object[] v499 = new Object[14];
            Object[] v501 = new Object[14];
            Object[] v503 = new Object[14];
            Object[] v505 = new Object[14];
            Object[] v507 = new Object[19];
            Object[] v510 = new Object[19];
            Object[] v513 = new Object[13];
            Object[] v515 = new Object[15];

        if (((int)(NativeSupport.raw(7313, v332))) != 0) {
            if (x2.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0xF003E0076002E);
            v332 = v38.intern();
            v40 = NewGlobalRef(v332);
            v332 = sub_46EF4360ED20(env, 7313, v40);
            if (x2.e != 0) {
                // label LABEL_7:
                x2.e[0] = v332;
                x2.e[1] = Double.TYPE;
                if (((int)(NativeSupport.raw(7316, v331))) != 0) {
                    if (x2.f != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v331 = v42.intern();
                    v44 = NewGlobalRef(v331);
                    v331 = sub_46EF4360ED20(env, 7316, v44);
                    if (x2.f != 0) {
                        // label LABEL_17:
                        x2.f[1] = v331;
                        if (((int)(NativeSupport.raw(7318, v330))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x680024000D0012);
                            v330 = v45.intern();
                            v47 = NewGlobalRef(v330);
                            v330 = sub_46EF4360ED20(env, 7318, v47);
                        }
                        x2.e[2] = v330;
                        if (((int)(NativeSupport.raw(7319, v329))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0xD003B00340032);
                            v329 = v48.intern();
                            v50 = NewGlobalRef(v329);
                            v329 = sub_46EF4360ED20(env, 7319, v50);
                        }
                        x2.e[3] = v329;
                        if (((int)(NativeSupport.raw(7320, v328))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x4900560002000C);
                            v328 = v51.intern();
                            v53 = NewGlobalRef(v328);
                            v328 = sub_46EF4360ED20(env, 7320, v53);
                        }
                        x2.e[4] = v328;
                        x2.e[5] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(7321, v327))) != 0) {
                            if (x2.f != 0) {
                                // label LABEL_36:
                                x2.f[5] = v327;
                                x2.e[6] = Void.TYPE;
                                if (((int)(NativeSupport.raw(7322, v326))) != 0) {
                                    if (x2.f != 0) {
                                        // goto LABEL_46;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v57 = NativeSupport.newString(stack);
                                    v326 = v57.intern();
                                    v59 = NewGlobalRef(v326);
                                    v326 = sub_46EF4360ED20(env, 7322, v59);
                                    if (x2.f != 0) {
                                        // label LABEL_46:
                                        x2.f[6] = v326;
                                        if (((int)(NativeSupport.raw(7323, v325))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v60 = NativeSupport.newString(&0xD0072005D001C);
                                            v325 = v60.intern();
                                            v62 = NewGlobalRef(v325);
                                            v325 = sub_46EF4360ED20(env, 7323, v62);
                                        }
                                        x2.e[7] = v325;
                                        if (((int)(NativeSupport.raw(7324, v324))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v63 = NativeSupport.newString(&0x680025007F0056);
                                            v324 = v63.intern();
                                            v65 = NewGlobalRef(v324);
                                            v324 = sub_46EF4360ED20(env, 7324, v65);
                                        }
                                        x2.e[8] = v324;
                                        if (((int)(NativeSupport.raw(7325, v323))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x410076002D0063);
                                            v323 = v66.intern();
                                            v68 = NewGlobalRef(v323);
                                            v323 = sub_46EF4360ED20(env, 7325, v68);
                                        }
                                        x2.e[9] = v323;
                                        if (((int)(NativeSupport.raw(7326, v322))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x100280037005C);
                                            v322 = v69.intern();
                                            v71 = NewGlobalRef(v322);
                                            v322 = sub_46EF4360ED20(env, 7326, v71);
                                        }
                                        x2.e[10] = v322;
                                        if (((int)(NativeSupport.raw(7327, v321))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x330057001B0025);
                                            v321 = v72.intern();
                                            v74 = NewGlobalRef(v321);
                                            v321 = sub_46EF4360ED20(env, 7327, v74);
                                        }
                                        x2.e[11] = v321;
                                        if (((int)(NativeSupport.raw(7328, v320))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x3C000E00500070);
                                            v320 = v76.intern();
                                            v78 = NewGlobalRef(v320);
                                            v320 = sub_46EF4360ED20(env, 7328, v78);
                                        }
                                        x2.e[12] = v320;
                                        if (((int)(NativeSupport.raw(7329, v319))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x30003E000C003D);
                                            v319 = v80.intern();
                                            v82 = NewGlobalRef(v319);
                                            v319 = sub_46EF4360ED20(env, 7329, v82);
                                        }
                                        x2.e[13] = v319;
                                        if (((int)(NativeSupport.raw(7330, v318))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x48002100780033);
                                            v318 = v84.intern();
                                            v86 = NewGlobalRef(v318);
                                            v318 = sub_46EF4360ED20(env, 7330, v86);
                                        }
                                        x2.e[14] = v318;
                                        if (((int)(NativeSupport.raw(7331, v317))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x74003E000F0021);
                                            v317 = v88.intern();
                                            v90 = NewGlobalRef(v317);
                                            v317 = sub_46EF4360ED20(env, 7331, v90);
                                        }
                                        x2.e[15] = v317;
                                        if (((int)(NativeSupport.raw(7332, v316))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x4C002B0046002A);
                                            v316 = v92.intern();
                                            v94 = NewGlobalRef(v316);
                                            v316 = sub_46EF4360ED20(env, 7332, v94);
                                        }
                                        x2.e[16] = v316;
                                        if (((int)(NativeSupport.raw(7333, v315))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v96 = NativeSupport.newString(stack);
                                            v315 = v96.intern();
                                            v98 = NewGlobalRef(v315);
                                            v315 = sub_46EF4360ED20(env, 7333, v98);
                                        }
                                        x2.e[17] = v315;
                                        if (((int)(NativeSupport.raw(7334, v314))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&0x26000E00630064);
                                            v314 = v100.intern();
                                            v102 = NewGlobalRef(v314);
                                            v314 = sub_46EF4360ED20(env, 7334, v102);
                                        }
                                        x2.e[18] = v314;
                                        if (((int)(NativeSupport.raw(7335, v313))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v104 = NativeSupport.newString(&0x4900790030000F);
                                            v313 = v104.intern();
                                            v106 = NewGlobalRef(v313);
                                            v313 = sub_46EF4360ED20(env, 7335, v106);
                                        }
                                        x2.e[19] = v313;
                                        if (((int)(NativeSupport.raw(7337, v312))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v108 = NativeSupport.newString(&0x23006300640038);
                                            v312 = v108.intern();
                                            v110 = NewGlobalRef(v312);
                                            v312 = sub_46EF4360ED20(env, 7337, v110);
                                        }
                                        x2.e[20] = v312;
                                        if (((int)(NativeSupport.raw(7338, v311))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v112 = NativeSupport.newString(&0x66006C005F002B);
                                            v311 = v112.intern();
                                            v114 = NewGlobalRef(v311);
                                            v311 = sub_46EF4360ED20(env, 7338, v114);
                                        }
                                        x2.e[21] = v311;
                                        if (((int)(NativeSupport.raw(7339, v310))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v116 = NativeSupport.newString(&0x75000B007A0023);
                                            v310 = v116.intern();
                                            v118 = NewGlobalRef(v310);
                                            v310 = sub_46EF4360ED20(env, 7339, v118);
                                        }
                                        x2.e[22] = v310;
                                        if (((int)(NativeSupport.raw(7340, v309))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v120 = NativeSupport.newString(stack);
                                            v309 = v120.intern();
                                            v122 = NewGlobalRef(v309);
                                            v309 = sub_46EF4360ED20(env, 7340, v122);
                                        }
                                        x2.e[23] = v309;
                                        if (((int)(NativeSupport.raw(7342, v308))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v124 = NativeSupport.newString(stack);
                                            v308 = v124.intern();
                                            v126 = NewGlobalRef(v308);
                                            v308 = sub_46EF4360ED20(env, 7342, v126);
                                        }
                                        x2.e[24] = v308;
                                        if (((int)(NativeSupport.raw(7343, v307))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v128 = NativeSupport.newString(&0x15002C00310011);
                                            v307 = v128.intern();
                                            v130 = NewGlobalRef(v307);
                                            v307 = sub_46EF4360ED20(env, 7343, v130);
                                        }
                                        x2.e[25] = v307;
                                        if (((int)(NativeSupport.raw(7344, v306))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v132 = NativeSupport.newString(&0x4B000100470036);
                                            v306 = v132.intern();
                                            v134 = NewGlobalRef(v306);
                                            v306 = sub_46EF4360ED20(env, 7344, v134);
                                        }
                                        x2.e[26] = v306;
                                        if (((int)(NativeSupport.raw(7365, v305))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v136 = NativeSupport.newString(stack);
                                            v305 = v136.intern();
                                            v138 = NewGlobalRef(v305);
                                            v305 = sub_46EF4360ED20(env, 7365, v138);
                                        }
                                        x2.e[27] = v305;
                                        if (((int)(NativeSupport.raw(7366, v304))) != 0) {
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
                                            v140 = NativeSupport.newString(stack);
                                            v304 = v140.intern();
                                            v142 = NewGlobalRef(v304);
                                            v304 = sub_46EF4360ED20(env, 7366, v142);
                                        }
                                        x2.e[28] = v304;
                                        if (((int)(NativeSupport.raw(7367, v303))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v144 = NativeSupport.newString(stack);
                                            v303 = v144.intern();
                                            v146 = NewGlobalRef(v303);
                                            v303 = sub_46EF4360ED20(env, 7367, v146);
                                        }
                                        x2.e[29] = v303;
                                        if (((int)(NativeSupport.raw(7368, v302))) != 0) {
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
                                            v148 = NativeSupport.newString(stack);
                                            v302 = v148.intern();
                                            v150 = NewGlobalRef(v302);
                                            v302 = sub_46EF4360ED20(env, 7368, v150);
                                        }
                                        x2.e[30] = v302;
                                        if (((int)(NativeSupport.raw(7369, v301))) != 0) {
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
                                            v152 = NativeSupport.newString(stack);
                                            v301 = v152.intern();
                                            v154 = NewGlobalRef(v301);
                                            v301 = sub_46EF4360ED20(env, 7369, v154);
                                        }
                                        x2.e[31] = v301;
                                        if (((int)(NativeSupport.raw(7370, v300))) != 0) {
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
                                            v156 = NativeSupport.newString(stack);
                                            v300 = v156.intern();
                                            v158 = NewGlobalRef(v300);
                                            v300 = sub_46EF4360ED20(env, 7370, v158);
                                        }
                                        x2.e[32] = v300;
                                        if (((int)(NativeSupport.raw(7371, v299))) != 0) {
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
                                            v160 = NativeSupport.newString(stack);
                                            v299 = v160.intern();
                                            v162 = NewGlobalRef(v299);
                                            v299 = sub_46EF4360ED20(env, 7371, v162);
                                        }
                                        x2.e[33] = v299;
                                        if (((int)(NativeSupport.raw(7372, v298))) != 0) {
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
                                            v164 = NativeSupport.newString(stack);
                                            v298 = v164.intern();
                                            v166 = NewGlobalRef(v298);
                                            v298 = sub_46EF4360ED20(env, 7372, v166);
                                        }
                                        x2.e[34] = v298;
                                        if (((int)(NativeSupport.raw(7373, v297))) != 0) {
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
                                            v168 = NativeSupport.newString(stack);
                                            v297 = v168.intern();
                                            v170 = NewGlobalRef(v297);
                                            v297 = sub_46EF4360ED20(env, 7373, v170);
                                        }
                                        x2.e[35] = v297;
                                        if (((int)(NativeSupport.raw(7374, v296))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v172 = NativeSupport.newString(stack);
                                            v296 = v172.intern();
                                            v174 = NewGlobalRef(v296);
                                            v296 = sub_46EF4360ED20(env, 7374, v174);
                                        }
                                        x2.e[36] = v296;
                                        if (((int)(NativeSupport.raw(7375, v295))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v176 = NativeSupport.newString(stack);
                                            v295 = v176.intern();
                                            v178 = NewGlobalRef(v295);
                                            v295 = sub_46EF4360ED20(env, 7375, v178);
                                        }
                                        x2.e[37] = v295;
                                        if (((int)(NativeSupport.raw(7376, v294))) != 0) {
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
                                            v180 = NativeSupport.newString(&0x6C00100029001E);
                                            v294 = v180.intern();
                                            v182 = NewGlobalRef(v294);
                                            v294 = sub_46EF4360ED20(env, 7376, v182);
                                        }
                                        x2.e[38] = v294;
                                        if (((int)(NativeSupport.raw(7377, v293))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v184 = NativeSupport.newString(stack);
                                            v293 = v184.intern();
                                            v186 = NewGlobalRef(v293);
                                            v293 = sub_46EF4360ED20(env, 7377, v186);
                                        }
                                        x2.e[39] = v293;
                                        if (((int)(NativeSupport.raw(7378, v292))) != 0) {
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
                                            v188 = NativeSupport.newString(stack);
                                            v292 = v188.intern();
                                            v190 = NewGlobalRef(v292);
                                            v292 = sub_46EF4360ED20(env, 7378, v190);
                                        }
                                        x2.e[40] = v292;
                                        if (((int)(NativeSupport.raw(7379, v291))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v192 = NativeSupport.newString(stack);
                                            v291 = v192.intern();
                                            v194 = NewGlobalRef(v291);
                                            v291 = sub_46EF4360ED20(env, 7379, v194);
                                        }
                                        x2.e[41] = v291;
                                        if (((int)(NativeSupport.raw(7380, v290))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v196 = NativeSupport.newString(stack);
                                            v290 = v196.intern();
                                            v198 = NewGlobalRef(v290);
                                            v290 = sub_46EF4360ED20(env, 7380, v198);
                                        }
                                        x2.e[42] = v290;
                                        if (((int)(NativeSupport.raw(7381, v289))) != 0) {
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
                                            v200 = NativeSupport.newString(stack);
                                            v289 = v200.intern();
                                            v202 = NewGlobalRef(v289);
                                            v289 = sub_46EF4360ED20(env, 7381, v202);
                                        }
                                        x2.e[43] = v289;
                                        if (((int)(NativeSupport.raw(7382, v288))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v204 = NativeSupport.newString(stack);
                                            v288 = v204.intern();
                                            v206 = NewGlobalRef(v288);
                                            v288 = sub_46EF4360ED20(env, 7382, v206);
                                        }
                                        x2.e[44] = v288;
                                        if (((int)(NativeSupport.raw(7383, v287))) != 0) {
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
                                            v208 = NativeSupport.newString(stack);
                                            v287 = v208.intern();
                                            v210 = NewGlobalRef(v287);
                                            v287 = sub_46EF4360ED20(env, 7383, v210);
                                        }
                                        x2.e[45] = v287;
                                        if (((int)(NativeSupport.raw(7384, v286))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v212 = NativeSupport.newString(stack);
                                            v286 = v212.intern();
                                            v214 = NewGlobalRef(v286);
                                            v286 = sub_46EF4360ED20(env, 7384, v214);
                                        }
                                        x2.e[46] = v286;
                                        if (((int)(NativeSupport.raw(7385, v285))) != 0) {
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
                                            v216 = NativeSupport.newString(&0x35002A003E0035);
                                            v285 = v216.intern();
                                            v218 = NewGlobalRef(v285);
                                            v285 = sub_46EF4360ED20(env, 7385, v218);
                                        }
                                        x2.e[47] = v285;
                                        if (((int)(NativeSupport.raw(7386, v284))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v220 = NativeSupport.newString(stack);
                                            v284 = v220.intern();
                                            v222 = NewGlobalRef(v284);
                                            v284 = sub_46EF4360ED20(env, 7386, v222);
                                        }
                                        x2.e[48] = v284;
                                        if (((int)(NativeSupport.raw(7387, v283))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v224 = NativeSupport.newString(stack);
                                            v283 = v224.intern();
                                            v226 = NewGlobalRef(v283);
                                            v283 = sub_46EF4360ED20(env, 7387, v226);
                                        }
                                        x2.e[49] = v283;
                                        if (((int)(NativeSupport.raw(7388, v282))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v228 = NativeSupport.newString(stack);
                                            v282 = v228.intern();
                                            v230 = NewGlobalRef(v282);
                                            v282 = sub_46EF4360ED20(env, 7388, v230);
                                        }
                                        x2.e[50] = v282;
                                        if (((int)(NativeSupport.raw(7389, v281))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v232 = NativeSupport.newString(stack);
                                            v281 = v232.intern();
                                            v234 = NewGlobalRef(v281);
                                            v281 = sub_46EF4360ED20(env, 7389, v234);
                                        }
                                        x2.e[51] = v281;
                                        if (((int)(NativeSupport.raw(7390, v280))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v236 = NativeSupport.newString(stack);
                                            v280 = v236.intern();
                                            v238 = NewGlobalRef(v280);
                                            v280 = sub_46EF4360ED20(env, 7390, v238);
                                        }
                                        x2.e[52] = v280;
                                        if (((int)(NativeSupport.raw(7391, v279))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v240 = NativeSupport.newString(stack);
                                            v279 = v240.intern();
                                            v242 = NewGlobalRef(v279);
                                            v279 = sub_46EF4360ED20(env, 7391, v242);
                                        }
                                        x2.e[53] = v279;
                                        if (((int)(NativeSupport.raw(7392, v278))) != 0) {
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
                                            v244 = NativeSupport.newString(stack);
                                            v278 = v244.intern();
                                            v246 = NewGlobalRef(v278);
                                            v278 = sub_46EF4360ED20(env, 7392, v246);
                                        }
                                        x2.e[54] = v278;
                                        if (((int)(NativeSupport.raw(7393, v277))) != 0) {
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
                                            v248 = NativeSupport.newString(stack);
                                            v277 = v248.intern();
                                            v250 = NewGlobalRef(v277);
                                            v277 = sub_46EF4360ED20(env, 7393, v250);
                                        }
                                        x2.e[55] = v277;
                                        if (((int)(NativeSupport.raw(7394, v276))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v252 = NativeSupport.newString(stack);
                                            v276 = v252.intern();
                                            v254 = NewGlobalRef(v276);
                                            v276 = sub_46EF4360ED20(env, 7394, v254);
                                        }
                                        x2.e[56] = v276;
                                        if (((int)(NativeSupport.raw(7395, v275))) != 0) {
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
                                            v256 = NativeSupport.newString(stack);
                                            v275 = v256.intern();
                                            v258 = NewGlobalRef(v275);
                                            v275 = sub_46EF4360ED20(env, 7395, v258);
                                        }
                                        x2.e[57] = v275;
                                        if (((int)(NativeSupport.raw(7397, v274))) != 0) {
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
                                            v260 = NativeSupport.newString(stack);
                                            v274 = v260.intern();
                                            v262 = NewGlobalRef(v274);
                                            v274 = sub_46EF4360ED20(env, 7397, v262);
                                        }
                                        x2.e[58] = v274;
                                        if (((int)(NativeSupport.raw(7398, v273))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v264 = NativeSupport.newString(stack);
                                            v273 = v264.intern();
                                            v266 = NewGlobalRef(v273);
                                            v273 = sub_46EF4360ED20(env, 7398, v266);
                                        }
                                        x2.e[59] = v273;
                                        if (((int)(NativeSupport.raw(7400, v272))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v268 = NativeSupport.newString(stack);
                                            v272 = v268.intern();
                                            v270 = NewGlobalRef(v272);
                                            v272 = sub_46EF4360ED20(env, 7400, v270);
                                        }
                                        x2.e[60] = v272;
                                        return;
                                    }
                                }
                                // label LABEL_96:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v327 = v54.intern();
                            v56 = NewGlobalRef(v327);
                            v327 = sub_46EF4360ED20(env, 7321, v56);
                            if (x2.f != 0) {
                                // goto LABEL_36;
                            }
                        }
                        // goto LABEL_96;
                    }
                }
                // goto LABEL_96;
            }
        }
        // goto LABEL_96;
    }

    // native EA: 0x46ef4256d6c0  ((JJ)Ljava/lang/Class;)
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

        v53 = x2.a(arg0);
        v54 = v53;
        if (x2.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= x2.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((x2.e[0] == 0) || (v15 = x2.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((x2.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (x2.class == 0) {
            // goto LABEL_41;
        }
        if (x2.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (x2.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, x2.class, x2.f);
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
        if (x2.class == 0) {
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
        if (x2.class == 0) {
            // goto LABEL_41;
        }
        if (x2.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, x2.class, x2.e);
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

    // native EA: 0x46ef4256dea0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4256e320  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (x2.class == 0) {
            // goto LABEL_4;
        }
        if (x2.a == 0) {
            // goto LABEL_4;
        }
        v30 = x2.a(arg0);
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
                if (x2.class == 0) {
                    // goto LABEL_4;
                }
                if (x2.b == 0) {
                    // goto LABEL_4;
                }
                v30 = x2.b(v30);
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

    // native EA: 0x46ef4256e700  ((JJ)Ljava/lang/reflect/Field;)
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

        if (x2.class == 0) {
            // goto LABEL_4;
        }
        if (x2.a == 0) {
            // goto LABEL_4;
        }
        v150 = x2.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x2.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (x2.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= x2.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (x2.e[0] != 0) {
            v16 = x2.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (x2.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (x2.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < x2.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (x2.f[0] != 0) {
                        v150 = x2.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (x2.f[0] != 0) {
                            v150 = x2.f[0].substring(v151);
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
                            if (x2.class == 0) {
                                // goto LABEL_4;
                            }
                            if (x2.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = x2.b(v150);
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
                            if (x2.f[0] != 0) {
                                v150 = x2.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (x2.f[0] != 0) {
                                    v150 = x2.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (x2.f[0] != 0) {
                                        v150 = x2.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = x2.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (x2.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = x2.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (x2.e == 0) {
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
                                                if (x2.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                x2.e[(int)v151] = v124;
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
                                                        if (x2.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (x2.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = x2.b(v150);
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
                                            if (x2.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = x2.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(7336, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 7336, v94);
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
                                                if (((int)(NativeSupport.raw(7341, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 7341, v148);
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
                                            if (x2.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = x2.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = x2.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (x2.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (x2.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = x2.b(&0x4537F4E673C97);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = x2.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (x2.class == 0) {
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
        v108 = x2.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (x2.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = x2.e[0].getKey();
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

    // native EA: 0x46ef425706e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42570e60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (x2.class == 0) {
            // goto LABEL_4;
        }
        if (x2.a == 0) {
            // goto LABEL_4;
        }
        v37 = x2.a(arg0);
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
                if (x2.class == 0) {
                    // goto LABEL_4;
                }
                if (x2.b == 0) {
                    // goto LABEL_4;
                }
                v37 = x2.b(v37);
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

    // native EA: 0x46ef425712c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (x2.class == 0) {
            // goto LABEL_4;
        }
        if (x2.a == 0) {
            // goto LABEL_4;
        }
        v315 = x2.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x2.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (x2.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= x2.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((x2.e[0] == 0) || (v16 = x2.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = x2.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (x2.e[0] != 0) {
                v315 = x2.e[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (x2.class == 0) {
            // goto LABEL_4;
        }
        if (x2.b == 0) {
            // goto LABEL_4;
        }
        v315 = x2.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (x2.class == 0) {
                    // goto LABEL_4;
                }
                if (x2.b == 0) {
                    // goto LABEL_4;
                }
                v315 = x2.b(v315);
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
        if (x2.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (x2.a == 0) {
                // goto LABEL_4;
            }
            v315 = x2.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(7345, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 7345, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = x2.b(&0x4537F4E673C97);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (x2.class == 0) {
                                // goto LABEL_4;
                            }
                            if (x2.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = x2.b(v315);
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
                        if (x2.e == 0) {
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
                        if (x2.e == 0) {
                            // goto LABEL_289;
                        }
                        x2.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(7346, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 7346, v172);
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
                        if (((int)(NativeSupport.raw(7396, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 7396, v197);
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
                        if (x2.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = x2.e[0].getName();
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
                        if (x2.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = x2.e[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(7399, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 7399, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (x2.class == 0) {
                            // goto LABEL_4;
                        }
                        if (x2.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = x2.b(&0x4537F4E673C97);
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
            if (x2.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef425747e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 210)) > 0x18) || (, !(_bittest(&16809985, (int)(v139 + 46))))) {
            if (((int)v139) != 105) {
                if (x2.class == 0) {
                    // goto LABEL_19;
                }
                if (x2.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (x2.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, x2.class, x2.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (x2.e == 0) {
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
                v139 = NativeSupport.raw(a1, x2.class, x2.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (x2.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, x2.class, x2.a, arg4);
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
                                    if (v139 == 98) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 248) {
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
        if (x2.class == 0) {
            // goto LABEL_19;
        }
        if (x2.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, x2.class, x2.c, arg4);
        v20 = env;
        if (x2.e == 0) {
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
        v139 = NativeSupport.raw(a1, x2.class, x2.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (x2.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, x2.class, x2.a, arg4);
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
                            case 225:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 210:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 105:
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
        if (((int)(NativeSupport.raw(7347, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 7347, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(7348, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 7348, v111);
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
        if (((int)(NativeSupport.raw(7349, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 7349, v114);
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

    // native EA: 0x46ef425765f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = x2.a(arg0);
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

    // native EA: 0x46ef42576c70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (x2.class == 0) {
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
        if (x2.class == 0) {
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
        if (((int)(NativeSupport.raw(7350, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 7350, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(7351, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 7351, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(7352, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 7352, v79);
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
            super.<init>(v86, x2.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42577e20  (()V)
    // lift confidence: low
    private static void _5d817c8888f2bc16fb6d4df7ec5dbe23() {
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
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v107;
            int v114;
            int v119;
            int v121;
            int v123;
            long v125;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            int v137;
            int v141;
            long v142;
            int v143;
            long v144;
            int v145;
            long v146;
            int v147;
            long v148;
            int v149;
            long v150;
            int v151;
            long v152;
            int v153;
            long v154;
            int v155;
            long v156;
            int v157;
            long v164;
            long v169;
            long v171;
            long v175;
            long v176;
            long v178;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            int v198;
            long v207;
            long v214;
            long v215;
            long v216;
            long v217;
            long v231;
            long v232;
            long v233;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            int v269;
            Object[] v270 = new Object[2];
            Object[] v272 = new Object[2];
            Object[] v274 = new Object[4];
            Object[] v276 = new Object[4];
            Object[] v277 = new Object[17];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v214 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v214 == 0) {
            // goto LABEL_235;
        }
        v214 = v214.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.xh == 0) {
            // goto LABEL_4;
        }
        v214 = odd.xh(v214);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x2.class == 0) {
            // goto LABEL_4;
        }
        if (x2.a == 0) {
            // goto LABEL_4;
        }
        x2.a = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 61;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v214 = new Object[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (x2.e == 0) {
            // goto LABEL_4;
        }
        x2.e = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 61;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v214 = new String[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (x2.f == 0) {
            // goto LABEL_4;
        }
        x2.f = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x2.a == 0) {
            // goto LABEL_4;
        }
        x2.a();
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
        v216.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v216);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x2.class == 0) {
            // goto LABEL_4;
        }
        if (x2.d == 0) {
            // goto LABEL_4;
        }
        x2.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x2.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = x2.a ^ 0x4A4E88FEE2E4;
        if (((int)(NativeSupport.raw(7353, v240))) != 0) {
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
            v240 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v240);
            v31 = sub_46EF4360ED20(env, 7353, v51);
        }
        v214 = Cipher.getInstance(v31);
        v215 = (int)(((int)(v214 >>> 32)) >>> 32);
        v215 = 2;
        if (((int)(NativeSupport.raw(7354, v239))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v239 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v239);
            v36 = sub_46EF4360ED20(env, 7354, v54);
        }
        v216.m256i_i64[0] = v36;
        v216.m256i_i64[0] = SecretKeyFactory.getInstance(v216);
        v216.m256i_i32[2] = 8;
        v40 = new byte[8];
        v216.m256i_i64[1] = v40;
        if (v40 != 0) {
            v216.m256i_i64[2] = v40;
            v216.m256i_i32[6] = 0;
            v42 = HIBYTE(x2.a);
            v217 = (int)(((int)(v42 >>> 32)) >>> 32);
            v217 = (byte)v42;
            if ((v216.m256i_i32[6] >= v40.length) || (v216.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v216.m256i_u32[6], 1, v217);
            do {
                v216.m256i_i64[2] = v216.m256i_i64[1];
                v216.m256i_i32[6] = 1;
                v217 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v216.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v216.m256i_i64[1].length;
                if ((v216.m256i_i32[6] >= v59) || (v216.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                if (0 >= 0xFF) {
                    v269 = *v216.m256i_i8;
                    *v216.m256i_i8 = v269;
                } else {
                    v56 = 0 + 1;
                }
                v216.m256i_i32[4] = ++v46;
                v216.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v216.m256i_i64[2] = new DESKeySpec();
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v216.m256i_u64[2]) = *(v216.m256i_u64[1]);
            v216.m256i_i64[1] = v216.m256i_i64[3];
            v216.m256i_i64[2] = v216.m256i_i64[3];
            v216.m256i_i64[3] = v216.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v216.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v216.m256i_i64[0] = v216.m256i_i64[0].generateSecret(v216.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v216.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v216.m256i_i64[2] = v66;
            v216.m256i_i32[6] = 8;
            v216.m256i_i64[3] = new byte[8];
            if (v216.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v216.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v214 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v214.init(v215);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v214 = 6;
            v71 = new long[6];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v214 = 0;
            if (((int)(NativeSupport.raw(7355, v238))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v238 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v238);
                v73 = sub_46EF4360ED20(env, 7355, v76);
            }
            v214 = sub_46EF4360F510(env, v73);
            v215 = 0;
            v216.m256i_i32[0] = 8;
            // label LABEL_96:
            v231 = v56;
            v233 = 8;
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v214 = v73.substring(v215);
            if (((int)(NativeSupport.raw(7356, v237))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v84 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v237 = v84.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = NewGlobalRef(v237);
                v83 = sub_46EF4360ED20(env, 7356, v86);
            }
            if (v214 != 0) {
                v214 = v214.getBytes(v83);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v215 = 0;
                v216.m256i_i64[0] = v214;
                v216.m256i_i32[2] = 0;
                if (v214 != 0) {
                    if ((v216.m256i_i32[2] < v214.length) && (v216.m256i_i32[2] >= 0)) {
                        v90 = GetPrimitiveArrayCritical(v214, 0);
                        v216.m256i_i32[0] = *(v90 + v216.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v214, v90, 2);
                        v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                        v216.m256i_i64[1] = v214;
                        v216.m256i_i32[4] = 1;
                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                            v92 = GetPrimitiveArrayCritical(v214, 0);
                            v216.m256i_i32[2] = *(v92 + v216.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v214, v92, 2);
                            v216.m256i_i64[2] = 2;
                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                            v216.m256i_i64[1] = v214;
                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                v94 = GetPrimitiveArrayCritical(v214, 0);
                                v216.m256i_i32[2] = *(v94 + v216.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v214, v94, 2);
                                v216.m256i_i64[2] = 3;
                                v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                v216.m256i_i64[1] = v214;
                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                    v96 = GetPrimitiveArrayCritical(v214, 0);
                                    v216.m256i_i32[2] = *(v96 + v216.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v214, v96, 2);
                                    v216.m256i_i64[2] = 4;
                                    v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                    v216.m256i_i64[1] = v214;
                                    if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                        v98 = GetPrimitiveArrayCritical(v214, 0);
                                        v216.m256i_i32[2] = *(v98 + v216.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v214, v98, 2);
                                        v216.m256i_i64[2] = 5;
                                        v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                        v216.m256i_i64[1] = v214;
                                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                            v100 = GetPrimitiveArrayCritical(v214, 0);
                                            v216.m256i_i32[2] = *(v100 + v216.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v214, v100, 2);
                                            v216.m256i_i64[2] = 6;
                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                            v216.m256i_i64[1] = v214;
                                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                v102 = GetPrimitiveArrayCritical(v214, 0);
                                                v216.m256i_i32[2] = *(v102 + v216.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v214, v102, 2);
                                                v216.m256i_i64[2] = 7;
                                                v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                v216.m256i_i64[1] = v214;
                                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                    v104 = GetPrimitiveArrayCritical(v214, 0);
                                                    v216.m256i_i32[2] = *(v104 + v216.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v214, v104, 2);
                                                    v216.m256i_i64[0] = v216.m256i_u8[8];
                                                    v216.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                    v216.m256i_i64[0] = v216.m256i_i64[2];
                                                    v216.m256i_i32[2] = 8;
                                                    v106 = new byte[8];
                                                    v216.m256i_i64[1] = v106;
                                                    if (v106 != 0) {
                                                        v107 = 0 + 1;
                                                        while (1) {
                                                            v232 = v233;
                                                            v233 = v214;
                                                            v216.m256i_i64[2] = v106;
                                                            v216.m256i_i32[6] = 0;
                                                            v217 = (int)(SHIBYTE(v216.m256i_u64[1]));
                                                            v119 = jni_558(env);
                                                            if (v216.m256i_i32[6] >= v119) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v106, v216.m256i_u32[6], 1, v217, String.class);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 1;
                                                            v217 = (int)(SBYTE6(v216.m256i_u64[1]));
                                                            v121 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v121) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 2;
                                                            v217 = (int)(SBYTE5(v216.m256i_u64[1]));
                                                            v123 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v123) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 3;
                                                            v125 = (int)(v216.m256i_u64[1] >>> 32);
                                                            v125 = SBYTE4(v216.m256i_u64[1]);
                                                            v126 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v125);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 4;
                                                            v128 = v216.m256i_u64[1] >> 24;
                                                            v128 = SBYTE3(v216.m256i_u64[1]);
                                                            v129 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v128);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 5;
                                                            v131 = v216.m256i_u64[1] >> 16;
                                                            v131 = SBYTE2(v216.m256i_u64[1]);
                                                            v132 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v131);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 6;
                                                            v134 = v216.m256i_u64[1] >> 8;
                                                            v134 = SBYTE1(v216.m256i_u64[1]);
                                                            v135 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v134);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 7;
                                                            v217 = (int)(((int)(v216.m256i_u64[1] >>> 32)) >>> 32);
                                                            v217 = (byte)v216.m256i_u64[1];
                                                            v137 = v216.m256i_i64[1].length;
                                                            if ((v216.m256i_i32[6] >= v137) || (v216.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v216.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v216.m256i_i64[1] = v216.m256i_i64[1].doFinal(v216.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v216.m256i_i32[4] = 0;
                                                            if (v216.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v141 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[4] >= v141) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v142 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[2] = *(v142 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v142, 2);
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u32[2]) << 56;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 1;
                                                            v143 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v143) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v144 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v144 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v144, 2);
                                                            v216.m256i_i64[3] = 2;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 48;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v145 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v145) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v146 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v146 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v146, 2);
                                                            v216.m256i_i64[3] = 3;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 40;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v147 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v147) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v148 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v148 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v148, 2);
                                                            v216.m256i_i64[3] = 4;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 32;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v149 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v149) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v150 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v150 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v150, 2);
                                                            v216.m256i_i64[3] = 5;
                                                            v216.m256i_i64[1] = (int)(v216.m256i_i32[4] << 24);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v151 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v151) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v152 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v152 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v152, 2);
                                                            v216.m256i_i64[3] = 6;
                                                            v216.m256i_i64[1] = v216.m256i_u8[16] << 16;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v153 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v153) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v154 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v154 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v154, 2);
                                                            v216.m256i_i64[3] = 7;
                                                            v216.m256i_i64[1] = (int)(v216.m256i_i16[8] << 8);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v155 = v216.m256i_i64[1].length;
                                                            if ((v216.m256i_i32[6] >= v155) || (v216.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v156 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v156 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v156, 2);
                                                            v216.m256i_i64[3] = 255;
                                                            v216.m256i_i64[1] = v216.m256i_u8[16];
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            if (v231 >= 0xFF) {
                                                            } else {
                                                                v157 = v231 + 1;
                                                            }
                                                            if (v216.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v215) >= v71.length) || (((int)v215) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v215, 1, v216.m256i_i64[0], Cipher.class);
                                                                v214 = v232;
                                                                v215 = v233;
                                                                if (((int)v232) < ((int)v233)) {
                                                                    if (v157 == 255) {
                                                                    } else {
                                                                        v56 = v157 + 1;
                                                                    }
                                                                    v215 = v232;
                                                                    v198 = v232 + 8;
                                                                    v216.m256i_i32[0] = v232 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(7357, v236))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v169 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v236 = v169.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v171 = NewGlobalRef(v236);
                                                                    v164 = sub_46EF4360ED20(env, 7357, v171);
                                                                }
                                                                v214 = sub_46EF4360F510(env, v164);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v214 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v164) >= v214.length) || (((int)v164) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v164, 1, v216.m256i_i64[0], String.class);
                                                                v214 = v232;
                                                                v215 = v233;
                                                                if (((int)v232) >= ((int)v233)) {
                                                                    x2.b = v71;
                                                                    v207 = new ConcurrentHashMap();
                                                                    if (v207 != 0) {
                                                                        if (v207 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        x2.c = v207;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v157 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v157;
                                                            }
                                                            // label LABEL_187:
                                                            v232 = 0;
                                                            v215 = v232;
                                                            v114 = v232 + 8;
                                                            v216.m256i_i32[0] = v114;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v164 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v164.substring(v215);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(7358, v235))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v235 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v235);
                                                                v175 = sub_46EF4360ED20(env, 7358, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v214.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v215 = v107;
                                                            v216.m256i_i64[0] = v214;
                                                            v216.m256i_i32[2] = 0;
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v216.m256i_i32[2] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[0] = *(v181 + v216.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v214, v181, 2);
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i32[4] = 1;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v183 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v183, 2);
                                                            v216.m256i_i64[2] = 2;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v185 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v185, 2);
                                                            v216.m256i_i64[2] = 3;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v187 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v187, 2);
                                                            v216.m256i_i64[2] = 4;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v189 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v189, 2);
                                                            v216.m256i_i64[2] = 5;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v191 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v191, 2);
                                                            v216.m256i_i64[2] = 6;
                                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v193 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v193, 2);
                                                            v216.m256i_i64[2] = 7;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                            v216.m256i_i64[1] = v214;
                                                            if ((v216.m256i_i32[4] >= v214.length) || (v216.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v195 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v195, 2);
                                                            *v216.m256i_i8 = v216.m256i_u8[8] | ((int)v216.m256i_u64[0]);
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            v216.m256i_i32[2] = 8;
                                                            v216.m256i_i64[1] = new byte[8];
                                                            v107 = v107 + 1;
                                                            if (v216.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_235;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
