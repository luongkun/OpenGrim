package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/fX
public class fX {

    private static long T; // J
    private static long g; // J
    private static float o; // F
    private long i; // J
    private long K; // J
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public fX(long arg0, long arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38f3e030  ((J)La/fX;)
    // lift confidence: low
    static fX x(long arg0) {
            long v10;
            long v14;
            long v18;
            long v22;
            long v24;
            long v25;
            long v27;
            long v31;
            long v35;
            long v39;
            long v41;
            long v44;
            long v50;
            long v53;
            long v59;
            long v61;
            long v77;
            long v79;
            long v80;
            long v85;
            long v87;
            long v89;
            long v95;
            long v103;
            long v113;
            long v115;
            long v116;
            long v119;
            long v125;
            long v128;
            long v130;
            long v131;

        v131 = fX.a ^ 0x53EC9D37BF7AFE0;
        if (((int)(NativeSupport.raw(52721, v125))) == 0) {
            v50 = Object.lookup();
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v59 = env;
            NativeSupport.raw(a1, v53, 2, MethodType.class);
            v61 = MethodType.methodType();
            v50.findStatic();
            v128 = new Class[2];
            v128[0] = Integer.TYPE;
            v128[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v50;
            v80 = &aBxes[1];
            v79[1] = v80;
            v79[2] = v77;
            v125 = InternalUtil.invokeMethodHandle();
            v125 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(a1, 52721, v85);
        }
        v10 = new Object[2];
        v14 = Integer.valueOf();
        v10[0] = v14;
        v18 = Long.valueOf();
        v10[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v24 = v22.longValue();
        v25 = arg0 ^ v24;
        v130 = 16755;
        v131 = fX.a ^ 0x4E643700A0804B81;
        if (((int)(NativeSupport.raw(52723, v125))) == 0) {
            v87 = Object.lookup();
            return null;
            v89 = new Class[3];
            v89[0] = MethodHandles.Lookup.class;
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v95 = MethodType.methodType();
            return null;
            v87.findStatic();
            v103 = new Class[2];
            v103[0] = Integer.TYPE;
            v103[1] = Long.TYPE;
            v113 = MethodType.methodType();
            v115 = new Object[3];
            v115[0] = v87;
            v116 = &aBxes[1];
            v115[1] = v116;
            v115[2] = v113;
            v125 = InternalUtil.invokeMethodHandle();
            v125 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(a1, 52723, v119);
        }
        v27 = new Object[2];
        v31 = Integer.valueOf();
        v27[0] = v31;
        v35 = Long.valueOf();
        v27[1] = v35;
        v39 = InternalUtil.invokeSpread();
        v41 = v39.longValue();
        v44 = new fX();
        if (v44 != 0) {
            v131 = fX.S(v25);
            if (v44 != 0) {
                super.<init>(v131);
        }
        }
    }

    // native EA: 0x46ef38f3f690  (()J)
    // lift confidence: medium
     long y() {
            long v11;
            long v14;
            long v18;
            long v22;
            long v26;
            long v32;
            long v36;
            long v40;
            long v44;
            long v49;
            long v51;
            long v55;
            long v59;
            long v63;
            long v68;
            long v70;
            long v77;
            long v86;
            long v93;
            long v95;
            long v101;
            long v103;
            long v107;
            long v111;
            long v115;
            long v125;
            long v127;
            long v133;
            long v142;
            long v149;
            long v151;
            long v157;
            long v160;
            long v163;
            long v168;
            long v178;
            long v183;
            long v185;
            long v191;
            long v194;
            long v197;
            long v202;
            long v212;
            long v214;
            long v219;
            long v221;
            long v227;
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
            long v245;
            long v246;

        v11 = fX.a ^ 0x5A43D244D2AD;
        v240 = (int)(((int)(self.K >>> 32)) >>> 32);
        v240 = 4796;
        v242 = fX.a ^ 0x5A43D244D2AD;
        v241 = fX.a ^ 0x28CA645EDF5FD77E;
        if (((int)(NativeSupport.raw(52739, v234))) == 0) {
            v125 = Object.lookup();
            return 0L;
            v238 = fX.a ^ 0x5A43D244D2AD;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v133 = MethodType.methodType();
            return 0L;
            v235 = v125.findStatic();
            v142 = new Class[2];
            v142[0] = Integer.TYPE;
            v142[1] = Long.TYPE;
            v149 = MethodType.methodType();
            v151 = new Object[3];
            v151[0] = v125;
            v151[1] = "r";
            v151[2] = v149;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v157 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 52739, v157);
        }
        v14 = new Object[2];
        v18 = Integer.valueOf();
        v14[0] = v18;
        v22 = Long.valueOf();
        v14[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v240 = v26.intValue();
        v239 = Long.rotateLeft(self.i);
        v246 = self.i + v239;
        v241 = 17573;
        v242 = fX.a ^ 0x6D2A301D7B330164;
        if (((int)(NativeSupport.raw(52742, v234))) == 0) {
            v236 = Object.lookup();
            return 0L;
            v160 = new Class[3];
            v163 = env;
            NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v168 = MethodType.methodType();
            v237 = v236.findStatic();
            v178 = new Class[2];
            v178[0] = Integer.TYPE;
            v178[1] = Long.TYPE;
            v183 = MethodType.methodType();
            v185 = new Object[3];
            v185[0] = v236;
            v185[1] = "r";
            v185[2] = v183;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v191 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 52742, v191);
        }
        v32 = new Object[2];
        v36 = Integer.valueOf();
        v32[0] = v36;
        v40 = Long.valueOf();
        v32[1] = v40;
        v44 = InternalUtil.invokeSpread();
        v241 = v44.intValue();
        v240 = Long.rotateLeft(self.i);
        v49 = self.i ^ self.K;
        v242 = 13974;
        v243 = fX.a ^ 0x79296C73BECEF350;
        if (((int)(NativeSupport.raw(52744, v234))) == 0) {
            v236 = Object.lookup();
            return 0L;
            v194 = new Class[3];
            v197 = env;
            NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
            v194[1] = String.class;
            v194[2] = MethodType.class;
            v202 = MethodType.methodType();
            v236 = v236.findStatic();
            v212 = env;
            v245 = NativeSupport.raw(a1, Integer.class);
            v214 = new Class[2];
            v214[0] = Integer.TYPE;
            v214[1] = Long.TYPE;
            v219 = MethodType.methodType();
            v221 = new Object[3];
            v221[0] = v236;
            v221[1] = "r";
            v221[2] = v219;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v227 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 52744, v227);
        }
        v51 = new Object[2];
        v55 = Integer.valueOf();
        v51[0] = v55;
        v59 = Long.valueOf();
        v51[1] = v59;
        v63 = InternalUtil.invokeSpread();
        v242 = v63.intValue();
        self.i = v242;
        v241 = 19828;
        v242 = fX.a ^ 0x3037D18D5BA508B3;
        if (((int)(NativeSupport.raw(52745, v234))) == 0) {
            v68 = Object.lookup();
            return 0L;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            return 0L;
            v68.findStatic();
            v86 = new Class[2];
            v86[0] = Integer.TYPE;
            v86[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v68;
            v95[1] = "r";
            v95[2] = v93;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 52745, v101);
        }
        v103 = new Object[2];
        v107 = Integer.valueOf();
        v103[0] = v107;
        v111 = Long.valueOf();
        v103[1] = v111;
        v115 = InternalUtil.invokeSpread();
        v241 = v115.intValue();
        v240 = Long.rotateLeft(v49);
        self.K = v240;
    }

    // native EA: 0x46ef38f422a0  (()F)
    // lift confidence: high
     float E() {
            long v9;
            long v13;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v43;
            long v50;
            long v52;
            long v58;
            Object[] v61 = new Object[10];

        if (self != 0) {
            self.y();
            if (((int)(NativeSupport.raw(52741, stack))) == 0) {
                v25 = Object.lookup();
                return 0.0f;
                v27 = new Class[3];
                v27[0] = MethodHandles.Lookup.class;
                v27[1] = String.class;
                v27[2] = MethodType.class;
                v34 = MethodType.methodType();
                v25.findStatic();
                v43 = new Class[2];
                v43[0] = Integer.TYPE;
                v43[1] = Long.TYPE;
                v50 = MethodType.methodType();
                v52 = new Object[3];
                v52[0] = v25;
                v52[1] = "r";
                v52[2] = v50;
                v58 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v9 = new Object[2];
            v13 = Integer.valueOf();
            v9[0] = v13;
            v17 = Long.valueOf();
            v9[1] = v17;
            v21 = InternalUtil.invokeSpread();
            v21.intValue();
        }
    }

    // native EA: 0x46ef38f42d00  ((J)J)
    // lift confidence: medium
    private static long S(long arg0) {
            long v6;
            long v10;
            long v14;
            long v18;
            long v21;
            long v25;
            long v29;
            long v33;
            long v36;
            long v40;
            long v44;
            long v48;
            long v51;
            long v55;
            long v57;
            long v59;
            long v66;
            long v75;
            long v82;
            long v84;
            long v90;
            long v92;
            long v94;
            long v97;
            long v102;
            long v111;
            long v121;
            long v123;
            long v124;
            long v127;
            long v130;
            long v133;
            long v138;
            long v145;
            long v147;
            long v154;
            long v156;
            long v160;
            long v162;
            long v164;
            long v167;
            long v172;
            long v181;
            long v191;
            long v193;
            long v194;
            long v197;
            long v201;
            long v205;
            long v209;
            long v215;
            long v226;
            long v233;
            long v235;
            long v239;
            long v241;
            long v245;
            long v249;
            long v253;
            long v260;
            long v261;
            long v262;
            long v263;
            long v264;

        if (((int)(NativeSupport.raw(52748, v260))) == 0) {
            v57 = Object.lookup();
            return 0L;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v66 = MethodType.methodType();
            v57.findStatic();
            v75 = new Class[2];
            v75[0] = Integer.TYPE;
            v75[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v57;
            v84[1] = "r";
            v84[2] = v82;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 52748, v90);
        }
        v6 = new Object[2];
        v10 = Integer.valueOf();
        v6[0] = v10;
        v14 = Long.valueOf();
        v6[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v18.intValue();
        if (((int)(NativeSupport.raw(52749, v260))) == 0) {
            v92 = Object.lookup();
            return 0L;
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
            v94[1] = String.class;
            v94[2] = MethodType.class;
            v102 = MethodType.methodType();
            v92.findStatic();
            v111 = new Class[2];
            v111[0] = Integer.TYPE;
            v111[1] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v92;
            v124 = &aBxes[1];
            v123[1] = v124;
            v123[2] = v121;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 52749, v127);
        }
        v21 = new Object[2];
        v25 = Integer.valueOf();
        v21[0] = v25;
        v29 = Long.valueOf();
        v21[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v33.longValue();
        if (((int)(NativeSupport.raw(52750, v260))) == 0) {
            v262 = Object.lookup();
            return 0L;
            v130 = new Class[3];
            v133 = env;
            NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v138 = MethodType.methodType();
            return 0L;
            v263 = v262.findStatic();
            v264 = GetStaticObjectField(Integer.class);
            v145 = new Class[2];
            v147 = env;
            NativeSupport.raw(a1, v145, 0, Integer.TYPE);
            v145[1] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v262;
            v156[1] = "r";
            v156[2] = v154;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 52750, v160);
        }
        v36 = new Object[2];
        v40 = Integer.valueOf();
        v36[0] = v40;
        v44 = Long.valueOf();
        v36[1] = v44;
        v48 = InternalUtil.invokeSpread();
        v48.intValue();
        if (((int)(NativeSupport.raw(52751, v260))) == 0) {
            v162 = Object.lookup();
            return 0L;
            v164 = new Class[3];
            v167 = env;
            NativeSupport.raw(a1, v164, 0, MethodHandles.Lookup.class);
            v164[1] = String.class;
            v164[2] = MethodType.class;
            v172 = MethodType.methodType();
            v162.findStatic();
            v181 = new Class[2];
            v181[0] = Integer.TYPE;
            v181[1] = Long.TYPE;
            v191 = MethodType.methodType();
            v193 = new Object[3];
            v193[0] = v162;
            v194 = &aBxes[1];
            v193[1] = v194;
            v193[2] = v191;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v197 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 52751, v197);
        }
        v51 = new Object[2];
        v55 = Integer.valueOf();
        v51[0] = v55;
        v201 = Long.valueOf();
        v51[1] = v201;
        v205 = InternalUtil.invokeSpread();
        v262 = v205.longValue();
        if (((int)(NativeSupport.raw(52752, v260))) == 0) {
            v261 = Object.lookup();
            return 0L;
            v209 = new Class[3];
            v209[0] = MethodHandles.Lookup.class;
            v209[1] = String.class;
            v209[2] = MethodType.class;
            v215 = MethodType.methodType();
            v261 = v261.findStatic();
            v226 = new Class[2];
            v226[0] = Integer.TYPE;
            v226[1] = Long.TYPE;
            v233 = MethodType.methodType();
            v235 = new Object[3];
            v235[0] = v261;
            v235[1] = "r";
            v235[2] = v233;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v239 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 52752, v239);
        }
        v241 = new Object[2];
        v245 = Integer.valueOf();
        v241[0] = v245;
        v249 = Long.valueOf();
        v241[1] = v249;
        v253 = InternalUtil.invokeSpread();
        v253.intValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38f45c70  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7EB5;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (fX.c == 0) {
            // goto LABEL_206;
        }
        v158 = fX.c.get(v9);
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
        if (fX.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= fX.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(fX.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(fX.b, v40, 2);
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
        if (fX.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = fX.d.get(v158);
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
            if (((int)(NativeSupport.raw(52753, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 52753, v119);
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
            if (((int)(NativeSupport.raw(52754, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 52754, v125);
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
                        if (((int)(NativeSupport.raw(52758, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x580066002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 52758, v155);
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
            if (fX.class == 0) {
                // goto LABEL_185;
            }
            if (fX.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (fX.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, fX.class, fX.d);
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
        if (fX.c == 0) {
            // goto LABEL_206;
        }
        v158 = fX.c.putIfAbsent(v9);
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

    // native EA: 0x46ef38f480b0  ((IJIIJ)I)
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

    // native EA: 0x46ef38f481b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = fX.a(v73);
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

    // native EA: 0x46ef38f48db0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fX.class == 0) {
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
        if (((int)(NativeSupport.raw(52755, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 52755, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(52756, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 52756, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(52757, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 52757, v86);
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

    // native EA: 0x46ef38f4a020  ((IJ)J)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3186;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (fX.f == 0) {
            // goto LABEL_214;
        }
        v166 = fX.f.get(v9);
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
        if (fX.e == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= fX.e.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(fX.e, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(fX.e, v40, 2);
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
        if (fX.h == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = fX.h.get(v166);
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
            if (((int)(NativeSupport.raw(52759, v191))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 52759, v127);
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
            if (((int)(NativeSupport.raw(52760, v190))) != 0) {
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
                v130 = sub_46EF4360ED20(a1, 52760, v133);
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
                        if (((int)(NativeSupport.raw(52764, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x580066002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 52764, v163);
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
            if (fX.class == 0) {
                // goto LABEL_193;
            }
            if (fX.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (fX.h == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, fX.class, fX.h);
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
        if (fX.f == 0) {
            // goto LABEL_214;
        }
        v166 = fX.f.putIfAbsent(v9);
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

    // native EA: 0x46ef38f4c500  ((IJJIJ)J)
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

    // native EA: 0x46ef38f4c5d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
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
        v73 = fX.b(v73);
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

    // native EA: 0x46ef38f4d1d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fX.class == 0) {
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
        if (((int)(NativeSupport.raw(52761, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 52761, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(52762, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 52762, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(52763, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 52763, v86);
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

    // native EA: 0x46ef38f4e440  ((JJ)I)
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
        if (fX.class == 0) {
            // goto LABEL_138;
        }
        if (fX.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fX.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= fX.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (fX.k[0] != 0) {
            // goto LABEL_7;
        }
        if (fX.class == 0) {
            // goto LABEL_138;
        }
        if (fX.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fX.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= fX.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((fX.j[0] != 0) && ((fX.j[0] instanceof String) != 0)) {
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
                    v62 = ((-21) + ((v5 >> 35) & 0x7F)) + ((((-21) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = fX.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (fX.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = fX.j[0].toCharArray();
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
                        if (fX.class == 0) {
                            break;
                        }
                        if (fX.k == 0) {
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
                        if (fX.k == 0) {
                            // goto LABEL_135;
                        }
                        fX.k[(int)v6] = v50;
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

    // native EA: 0x46ef38f4f300  (()V)
    // lift confidence: low
    private static void a() {
            long v16;
            long v18;
            long v20;
            long v22;
            long v23;
            long v25;
            long v26;
            long v28;
            long v30;
            long v31;
            long v32;
            long v33;
            Object[] v39 = new Object[4];
            Object[] v41 = new Object[5];
            Object[] v43 = new Object[9];

        if (((int)(NativeSupport.raw(52765, v33))) != 0) {
            if (fX.j == 0) {
                // goto LABEL_28;
            }
        } else {
            __rdtsc();
            v16 = NativeSupport.newString(&0x4E00020050006E);
            v33 = v16.intern();
            v18 = NewGlobalRef(v33);
            v33 = sub_46EF4360ED20(env, 52765, v18);
            if (fX.j == 0) {
                // goto LABEL_28;
            }
        }
        fX.j[0] = v33;
        fX.j[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(52766, v32))) != 0) {
            if (fX.k != 0) {
                // goto LABEL_17;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v20 = NativeSupport.newString(stack);
            v32 = v20.intern();
            v22 = NewGlobalRef(v32);
            v32 = sub_46EF4360ED20(env, 52766, v22);
            if (fX.k != 0) {
                // label LABEL_17:
                fX.k[1] = v32;
                if (((int)(NativeSupport.raw(52767, v31))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v23 = NativeSupport.newString(stack);
                    v31 = v23.intern();
                    v25 = NewGlobalRef(v31);
                    v31 = sub_46EF4360ED20(env, 52767, v25);
                }
                fX.j[2] = v31;
                if (((int)(NativeSupport.raw(52768, v30))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v26 = NativeSupport.newString(stack);
                    v30 = v26.intern();
                    v28 = NewGlobalRef(v30);
                    v30 = sub_46EF4360ED20(env, 52768, v28);
                }
                fX.j[3] = v30;
                return;
            }
        }
        // label LABEL_28:
    }

    // native EA: 0x46ef38f4fad0  ((JJ)Ljava/lang/Class;)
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

        v53 = fX.a(arg0);
        v54 = v53;
        if (fX.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= fX.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((fX.j[0] == 0) || (v15 = fX.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((fX.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (fX.class == 0) {
            // goto LABEL_41;
        }
        if (fX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (fX.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, fX.class, fX.k);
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
        if (fX.class == 0) {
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
        if (fX.class == 0) {
            // goto LABEL_41;
        }
        if (fX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, fX.class, fX.j);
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

    // native EA: 0x46ef38f502b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38f50730  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (fX.class == 0) {
            // goto LABEL_4;
        }
        if (fX.a == 0) {
            // goto LABEL_4;
        }
        v30 = fX.a(arg0);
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
                if (fX.class == 0) {
                    // goto LABEL_4;
                }
                if (fX.b == 0) {
                    // goto LABEL_4;
                }
                v30 = fX.b(v30);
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

    // native EA: 0x46ef38f50b10  ((JJ)Ljava/lang/reflect/Field;)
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

        if (fX.class == 0) {
            // goto LABEL_4;
        }
        if (fX.a == 0) {
            // goto LABEL_4;
        }
        v150 = fX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fX.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (fX.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= fX.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (fX.j[0] != 0) {
            v16 = fX.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (fX.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (fX.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < fX.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (fX.k[0] != 0) {
                        v150 = fX.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (fX.k[0] != 0) {
                            v150 = fX.k[0].substring(v151);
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
                            if (fX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fX.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = fX.b(v150);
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
                            if (fX.k[0] != 0) {
                                v150 = fX.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (fX.k[0] != 0) {
                                    v150 = fX.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (fX.k[0] != 0) {
                                        v150 = fX.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = fX.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (fX.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = fX.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (fX.j == 0) {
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
                                                if (fX.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                fX.j[(int)v151] = v124;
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
                                                        if (fX.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (fX.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = fX.b(v150);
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
                                            if (fX.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fX.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(52769, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 52769, v94);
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
                                                if (((int)(NativeSupport.raw(52770, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 52770, v148);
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
                                            if (fX.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fX.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = fX.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (fX.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (fX.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = fX.b(&0xBFF35A77A1DC);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = fX.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (fX.class == 0) {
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
        v108 = fX.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (fX.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = fX.j[0].getKey();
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

    // native EA: 0x46ef38f52af0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38f53270  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (fX.class == 0) {
            // goto LABEL_4;
        }
        if (fX.a == 0) {
            // goto LABEL_4;
        }
        v37 = fX.a(arg0);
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
                if (fX.class == 0) {
                    // goto LABEL_4;
                }
                if (fX.b == 0) {
                    // goto LABEL_4;
                }
                v37 = fX.b(v37);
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

    // native EA: 0x46ef38f536d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (fX.class == 0) {
            // goto LABEL_4;
        }
        if (fX.a == 0) {
            // goto LABEL_4;
        }
        v315 = fX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fX.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (fX.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= fX.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((fX.j[0] == 0) || (v16 = fX.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = fX.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (fX.j[0] != 0) {
                v315 = fX.j[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.k.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
        if (fX.class == 0) {
            // goto LABEL_4;
        }
        if (fX.b == 0) {
            // goto LABEL_4;
        }
        v315 = fX.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
                if (fX.class == 0) {
                    // goto LABEL_4;
                }
                if (fX.b == 0) {
                    // goto LABEL_4;
                }
                v315 = fX.b(v315);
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
        if (fX.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (fX.a == 0) {
                // goto LABEL_4;
            }
            v315 = fX.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(52771, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 52771, v105);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = fX.b(&0xBFF35A77A1DC);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.k[0].getInterfaces();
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
                            if (fX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fX.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = fX.b(v315);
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
                        if (fX.j == 0) {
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
                        if (fX.j == 0) {
                            // goto LABEL_289;
                        }
                        fX.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(52772, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 52772, v172);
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
                        if (((int)(NativeSupport.raw(52773, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 52773, v197);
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
                        if (fX.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fX.j[0].getName();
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
                        if (fX.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fX.j[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.k[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.k[0][0];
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
                                if (((int)(NativeSupport.raw(52774, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 52774, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.k[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.k[0].toString();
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
                        if (fX.class == 0) {
                            // goto LABEL_4;
                        }
                        if (fX.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = fX.b(&0xBFF35A77A1DC);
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
            if (fX.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef38f56bf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 203)) > 0x31) || (, !(_bittest64(&0x2000000002001, (int)(v139 + 53))))) {
            if (((int)v139) != 85) {
                if (fX.class == 0) {
                    // goto LABEL_19;
                }
                if (fX.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (fX.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, fX.class, fX.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (fX.j == 0) {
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
                v139 = NativeSupport.raw(a1, fX.class, fX.j);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (fX.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, fX.class, fX.a, arg4);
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
                                    if (v139 == 255) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 217) {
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
        if (fX.class == 0) {
            // goto LABEL_19;
        }
        if (fX.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, fX.class, fX.c, arg4);
        v20 = env;
        if (fX.j == 0) {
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
        v139 = NativeSupport.raw(a1, fX.class, fX.j);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (fX.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, fX.class, fX.a, arg4);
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
                            case 85:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 252:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 216:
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
        if (((int)(NativeSupport.raw(52775, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 52775, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(52778, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 52778, v111);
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
        if (((int)(NativeSupport.raw(52780, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 52780, v114);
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

    // native EA: 0x46ef38f58a10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = fX.a(arg0);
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

    // native EA: 0x46ef38f59090  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fX.class == 0) {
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
        if (fX.class == 0) {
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
        if (((int)(NativeSupport.raw(52776, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 52776, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(52777, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 52777, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(52779, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 52779, v79);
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
            super.<init>(v86, fX.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38f5a240  (()V)
    // lift confidence: low
    private static void _16e479133ced6c0016086654aa8f9eba() {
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
            long v81;
            long v82;
            long v84;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v105;
            int v117;
            int v119;
            int v121;
            long v123;
            int v124;
            long v126;
            int v127;
            long v129;
            int v130;
            long v132;
            int v133;
            int v135;
            int v139;
            long v140;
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
            long v163;
            int v168;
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
            int v200;
            long v206;
            long v213;
            long v218;
            long v219;
            long v221;
            long v226;
            long v227;
            long v229;
            long v233;
            long v236;
            int v237;
            int v246;
            int v250;
            long v258;
            long v263;
            long v265;
            long v266;
            long v268;
            int v276;
            long v280;
            long v281;
            long v283;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            int v317;
            int v319;
            long v321;
            int v322;
            long v324;
            int v325;
            long v327;
            int v328;
            long v330;
            int v331;
            int v333;
            int v337;
            long v338;
            int v339;
            long v340;
            int v341;
            long v342;
            int v343;
            long v344;
            int v345;
            long v346;
            int v347;
            long v348;
            int v349;
            long v350;
            int v351;
            long v352;
            int v353;
            long v366;
            int v375;
            long v376;
            long v378;
            int v379;
            long v381;
            long v382;
            long v384;
            long v387;
            long v389;
            long v391;
            long v393;
            long v395;
            long v397;
            long v399;
            long v401;
            int v408;
            long v420;
            long v426;
            long v428;
            long v435;
            long v443;
            long v453;
            long v455;
            long v456;
            long v461;
            long v463;
            long v467;
            long v471;
            long v475;
            long v481;
            long v483;
            long v490;
            long v498;
            long v508;
            long v510;
            long v511;
            long v516;
            long v518;
            long v522;
            long v526;
            long v530;
            long v539;
            long v540;
            long v541;
            long v542;
            long v545;
            long v547;
            long v548;
            long v550;
            long v551;
            long v552;
            long v573;
            long v574;
            long v575;
            long v577;
            long v578;
            long v579;
            long v580;
            long v581;
            long v582;
            long v583;
            long v584;
            long v585;
            long v586;
            long v587;
            long v588;
            int v655;
            int v668;
            Object[] v669 = new Object[2];
            Object[] v671 = new Object[2];
            Object[] v673 = new Object[2];
            Object[] v675 = new Object[2];
            Object[] v677 = new Object[4];
            Object[] v679 = new Object[4];
            Object[] v681 = new Object[4];
            Object[] v682 = new Object[4];
            Object[] v683 = new Object[8];
            Object[] v684 = new Object[21];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v539 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v539 == 0) {
            // goto LABEL_530;
        }
        v539 = v539.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Dg == 0) {
            // goto LABEL_4;
        }
        v539 = odd.Dg(v539);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fX.class == 0) {
            // goto LABEL_4;
        }
        if (fX.a == 0) {
            // goto LABEL_4;
        }
        fX.a = v539;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v539 = 4;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v539 = new Object[(int)v539];
        if (v539 == 0) {
            // goto LABEL_4;
        }
        if (fX.j == 0) {
            // goto LABEL_4;
        }
        fX.j = v539;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v539 = 4;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v539 = new String[(int)v539];
        if (v539 == 0) {
            // goto LABEL_4;
        }
        if (fX.k == 0) {
            // goto LABEL_4;
        }
        fX.k = v539;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fX.a == 0) {
            // goto LABEL_4;
        }
        fX.a();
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
        v541.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_530;
        }
        super.<init>(v541);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fX.class == 0) {
            // goto LABEL_4;
        }
        if (fX.d == 0) {
            // goto LABEL_4;
        }
        fX.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fX.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = fX.a ^ 0x66DD425FC8CB;
        if (((int)(NativeSupport.raw(52789, v588))) != 0) {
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
            v588 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v588);
            v30 = sub_46EF4360ED20(env, 52789, v49);
        }
        v539 = Cipher.getInstance(v30);
        v540 = (int)(((int)(v539 >>> 32)) >>> 32);
        v540 = 2;
        if (((int)(NativeSupport.raw(52790, v587))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v587 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v587);
            v35 = sub_46EF4360ED20(env, 52790, v52);
        }
        v541.m256i_i64[0] = v35;
        v541.m256i_i64[0] = SecretKeyFactory.getInstance(v541);
        v541.m256i_i32[2] = 8;
        v39 = new byte[8];
        v541.m256i_i64[1] = v39;
        if (v39 != 0) {
            v541.m256i_i64[2] = v39;
            v541.m256i_i32[6] = 0;
            v552 = HIBYTE(fX.a);
            v551 = SHIBYTE(fX.a);
            v542 = (int)(SHIBYTE(fX.a));
            if ((v541.m256i_i32[6] >= v39.length) || (v541.m256i_i32[6] < 0)) {
                // label LABEL_426:
                // goto LABEL_531;
            }
            NativeSupport.setByteArrayRegion(v39, v541.m256i_u32[6], 1, v542);
            while (1) {
                v541.m256i_i64[2] = v541.m256i_i64[1];
                v541.m256i_i32[6] = 1;
                v542 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v541.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v541.m256i_i64[1].length;
                if ((v541.m256i_i32[6] >= v57) || (v541.m256i_i32[6] < 0)) {
                    // goto LABEL_426;
                }
                NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v542);
                if (0 >= 0xFF) {
                    v668 = *v541.m256i_i8;
                    *v541.m256i_i8 = v668;
                } else {
                    v54 = 0 + 1;
                }
                v541.m256i_i32[4] = ++v44;
                v541.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v541.m256i_i64[2] = new DESKeySpec();
                    if (v541.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v541.m256i_u64[2]) = *(v541.m256i_u64[1]);
                    v541.m256i_i64[1] = v541.m256i_i64[3];
                    v541.m256i_i64[2] = v541.m256i_i64[3];
                    v541.m256i_i64[3] = v541.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v541.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v541.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v541.m256i_i64[0] == 0) {
                        break;
                    }
                    v541.m256i_i64[0] = v541.m256i_i64[0].generateSecret(v541.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v541.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v541.m256i_i64[2] = v64;
                    v541.m256i_i32[6] = 8;
                    v541.m256i_i64[3] = new byte[8];
                    if (v541.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v541.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v541.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v539 == 0) {
                        break;
                    }
                    v539.init(v540);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v539 = 8;
                    v69 = new long[8];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v539 = 0;
                    if (((int)(NativeSupport.raw(52792, v586))) != 0) {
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
                        v72 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v586 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v586);
                        v71 = sub_46EF4360ED20(env, 52792, v74);
                    }
                    v539 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v540 = 0;
                    v541.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    v545 = v539;
                    v547 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v539 = v71.substring(v540);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(52794, v585))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v82 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v585 = v82.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v84 = NewGlobalRef(v585);
                        v81 = sub_46EF4360ED20(env, 52794, v84);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v539 != 0) {
                        v539 = v539.getBytes(v81);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v540 = 0;
                        v541.m256i_i64[0] = v539;
                        v541.m256i_i32[2] = 0;
                        if (v539 != 0) {
                            if ((v541.m256i_i32[2] < v539.length) && (v541.m256i_i32[2] >= 0)) {
                                v88 = GetPrimitiveArrayCritical(v539, 0);
                                v541.m256i_i32[0] = *(v88 + v541.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v539, v88, 2);
                                v541.m256i_i64[0] = ((long)v541.m256i_u32[0]) << 56;
                                v541.m256i_i64[1] = v539;
                                v541.m256i_i32[4] = 1;
                                if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                    v90 = GetPrimitiveArrayCritical(v539, 0);
                                    v541.m256i_i32[2] = *(v90 + v541.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v539, v90, 2);
                                    v541.m256i_i64[2] = 2;
                                    v541.m256i_i64[0] = ((long)v541.m256i_u8[8]) << 48;
                                    v541.m256i_i64[1] = v539;
                                    if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                        v92 = GetPrimitiveArrayCritical(v539, 0);
                                        v541.m256i_i32[2] = *(v92 + v541.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v539, v92, 2);
                                        v541.m256i_i64[2] = 3;
                                        v541.m256i_i64[0] = ((long)v541.m256i_u8[8]) << 40;
                                        v541.m256i_i64[1] = v539;
                                        if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                            v94 = GetPrimitiveArrayCritical(v539, 0);
                                            v541.m256i_i32[2] = *(v94 + v541.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v539, v94, 2);
                                            v541.m256i_i64[2] = 4;
                                            v541.m256i_i64[0] = ((long)v541.m256i_u8[8]) << 32;
                                            v541.m256i_i64[1] = v539;
                                            if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                                v96 = GetPrimitiveArrayCritical(v539, 0);
                                                v541.m256i_i32[2] = *(v96 + v541.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v539, v96, 2);
                                                v541.m256i_i64[2] = 5;
                                                v541.m256i_i64[0] = (int)(v541.m256i_i32[2] << 24);
                                                v541.m256i_i64[1] = v539;
                                                if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                                    v98 = GetPrimitiveArrayCritical(v539, 0);
                                                    v541.m256i_i32[2] = *(v98 + v541.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v539, v98, 2);
                                                    v541.m256i_i64[2] = 6;
                                                    v541.m256i_i64[0] = v541.m256i_u8[8] << 16;
                                                    v541.m256i_i64[1] = v539;
                                                    if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                                        v100 = GetPrimitiveArrayCritical(v539, 0);
                                                        v541.m256i_i32[2] = *(v100 + v541.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v539, v100, 2);
                                                        v541.m256i_i64[2] = 7;
                                                        v541.m256i_i64[0] = (int)(v541.m256i_i16[4] << 8);
                                                        v541.m256i_i64[1] = v539;
                                                        if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                                            v102 = GetPrimitiveArrayCritical(v539, 0);
                                                            v541.m256i_i32[2] = *(v102 + v541.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v539, v102, 2);
                                                            v541.m256i_i64[0] = v541.m256i_u8[8];
                                                            v541.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v541.m256i_u64[1]) = *v541.m256i_i8;
                                                            v541.m256i_i64[0] = v541.m256i_i64[2];
                                                            v541.m256i_i32[2] = 8;
                                                            v104 = new byte[8];
                                                            v541.m256i_i64[1] = v104;
                                                            if (v104 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v105 = 0 + 1;
                                                            while (1) {
                                                                v547 = v545;
                                                                v548 = v54;
                                                                v550 = v105;
                                                                v541.m256i_i64[2] = v104;
                                                                v541.m256i_i32[6] = 0;
                                                                v542 = (int)(SHIBYTE(v541.m256i_i64[1]));
                                                                v117 = jni_558(env);
                                                                if (v541.m256i_i32[6] >= v117) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v104, v541.m256i_u32[6], 1, v542);
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v541.m256i_i32[6] = 1;
                                                                v542 = (int)(SBYTE6(v541.m256i_i64[1]));
                                                                v119 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[6] >= v119) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v542);
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v541.m256i_i32[6] = 2;
                                                                v542 = (int)(SBYTE5(v541.m256i_i64[1]));
                                                                v121 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[6] >= v121) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v542);
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v541.m256i_i32[6] = 3;
                                                                v123 = (int)(v541.m256i_i64[1] >>> 32);
                                                                v123 = SBYTE4(v541.m256i_i64[1]);
                                                                v124 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[6] >= v124) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v123);
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v541.m256i_i32[6] = 4;
                                                                v126 = v541.m256i_i64[1] >> 24;
                                                                v126 = SBYTE3(v541.m256i_i64[1]);
                                                                v127 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[6] >= v127) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v126);
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v541.m256i_i32[6] = 5;
                                                                v129 = v541.m256i_i64[1] >> 16;
                                                                v129 = SBYTE2(v541.m256i_i64[1]);
                                                                v130 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[6] >= v130) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v129);
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v541.m256i_i32[6] = 6;
                                                                v132 = v541.m256i_i64[1] >> 8;
                                                                v132 = SBYTE1(v541.m256i_i64[1]);
                                                                v133 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[6] >= v133) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v132);
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v541.m256i_i32[6] = 7;
                                                                v542 = (int)(((int)(v541.m256i_i64[1] >>> 32)) >>> 32);
                                                                v542 = (byte)v541.m256i_i64[1];
                                                                v135 = v541.m256i_i64[1].length;
                                                                if ((v541.m256i_i32[6] >= v135) || (v541.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v542);
                                                                v541.m256i_i64[1] = v539;
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v541.m256i_i64[1] == 0) {
                                                                    // goto LABEL_530;
                                                                }
                                                                v541.m256i_i64[1] = v541.m256i_i64[1].doFinal(v541.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v541.m256i_i32[4] = 0;
                                                                if (v541.m256i_i64[1] == 0) {
                                                                    // goto LABEL_530;
                                                                }
                                                                v139 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[4] >= v139) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v140 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                v541.m256i_i32[2] = *(v140 + v541.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v140, 2);
                                                                v541.m256i_i64[1] = ((long)v541.m256i_u32[2]) << 56;
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v541.m256i_i32[6] = 1;
                                                                v141 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[6] >= v141) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v142 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                v541.m256i_i32[4] = *(v142 + v541.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v142, 2);
                                                                v541.m256i_i64[3] = 2;
                                                                v541.m256i_i64[1] = ((long)v541.m256i_u8[16]) << 48;
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v143 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[6] >= v143) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v144 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                v541.m256i_i32[4] = *(v144 + v541.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v144, 2);
                                                                v541.m256i_i64[3] = 3;
                                                                v541.m256i_i64[1] = ((long)v541.m256i_u8[16]) << 40;
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v145 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[6] >= v145) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                v541.m256i_i32[4] = *(v146 + v541.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v146, 2);
                                                                v541.m256i_i64[3] = 4;
                                                                v541.m256i_i64[1] = ((long)v541.m256i_u8[16]) << 32;
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v147 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                v541.m256i_i32[4] = *(v148 + v541.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v148, 2);
                                                                v541.m256i_i64[3] = 5;
                                                                v541.m256i_i64[1] = (int)(v541.m256i_i32[4] << 24);
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v149 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                v541.m256i_i32[4] = *(v150 + v541.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v150, 2);
                                                                v541.m256i_i64[3] = 6;
                                                                v541.m256i_i64[1] = v541.m256i_u8[16] << 16;
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v151 = v541.m256i_i64[1].length;
                                                                if (v541.m256i_i32[6] >= v151) {
                                                                    break;
                                                                }
                                                                if (v541.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                v541.m256i_i32[4] = *(v152 + v541.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v152, 2);
                                                                v541.m256i_i64[3] = 7;
                                                                v541.m256i_i64[1] = (int)(v541.m256i_i16[8] << 8);
                                                                v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                v153 = v541.m256i_i64[1].length;
                                                                if ((v541.m256i_i32[6] >= v153) || (v541.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                v541.m256i_i32[4] = *(v154 + v541.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v154, 2);
                                                                v541.m256i_i64[3] = 255;
                                                                v541.m256i_i64[1] = v541.m256i_u8[16];
                                                                *(v541.m256i_u64[1]) = *v541.m256i_i8;
                                                                v541.m256i_i64[0] = v541.m256i_i64[2];
                                                                if (((int)v548) >= 0xFF) {
                                                                } else {
                                                                    v155 = v548 + 1;
                                                                }
                                                                if (v541.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_530;
                                                                    }
                                                                    if ((((int)v540) >= v69.length) || (((int)v540) < 0)) {
                                                                        // goto LABEL_426;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v540, 1, v541.m256i_i64[0]);
                                                                    v539 = v547;
                                                                    v540 = v547;
                                                                    if (v547 < ((int)v547)) {
                                                                        if (v155 == 255) {
                                                                        } else {
                                                                            v54 = v155 + 1;
                                                                        }
                                                                        v540 = v547;
                                                                        v200 = v547 + 8;
                                                                        v541.m256i_i32[0] = v200;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(52796, v584))) != 0) {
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
                                                                        v584 = v169.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v171 = NewGlobalRef(v584);
                                                                        v163 = sub_46EF4360ED20(env, 52796, v171);
                                                                    }
                                                                    v539 = sub_46EF4360F510(env, v163);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v539 == 0) {
                                                                        // goto LABEL_530;
                                                                    }
                                                                    if ((((int)v163) >= v539.length) || (((int)v163) < 0)) {
                                                                        // goto LABEL_426;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v163, 1, v541.m256i_i64[0]);
                                                                    v539 = 0;
                                                                    v540 = v547;
                                                                    if (0 >= ((int)v547)) {
                                                                        if (fX.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (fX.b == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        fX.b = v69;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ConcurrentHashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v206 = new ConcurrentHashMap();
                                                                        if (v206 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v206 == 0) {
                                                                            // goto LABEL_530;
                                                                        }
                                                                        super.<init>();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (fX.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (fX.c == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        fX.c = v206;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (HashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v213 = new HashMap();
                                                                        if (v213 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v541.m256i_i32[0] = 13;
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v213 == 0) {
                                                                            // goto LABEL_530;
                                                                        }
                                                                        super.<init>(v541);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (fX.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (fX.h == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        fX.h = v213;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(52799, v582))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v219 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v582 = v219.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v221 = NewGlobalRef(v582);
                                                                            v218 = sub_46EF4360ED20(env, 52799, v221);
                                                                        }
                                                                        if (Cipher.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Cipher.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v539 = Cipher.getInstance(v218);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v540 = (int)(((int)(v539 >>> 32)) >>> 32);
                                                                        v540 = 2;
                                                                        if (((int)(NativeSupport.raw(52800, v581))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            v227 = NativeSupport.newString(&4522052);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v581 = v227.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v229 = NewGlobalRef(v581);
                                                                            v226 = sub_46EF4360ED20(env, 52800, v229);
                                                                        }
                                                                        v541.m256i_i64[0] = v226;
                                                                        if (SecretKeyFactory.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (SecretKeyFactory.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v541.m256i_i64[0] = SecretKeyFactory.getInstance(v541);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v541.m256i_i32[2] = 8;
                                                                        v233 = new byte[8];
                                                                        v541.m256i_i64[1] = v233;
                                                                        if (v233 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v541.m256i_i64[2] = v233;
                                                                        v541.m256i_i32[6] = 0;
                                                                        v542 = __PAIR64__((int)(v552 >>> 32), v551);
                                                                        if ((v541.m256i_i32[6] >= v233.length) || (v541.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_426;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v233, v541.m256i_u32[6], 1, v542);
                                                                        while (1) {
                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                            v547 = 1;
                                                                            v541.m256i_i32[6] = 1;
                                                                            v542 = (int)((byte)(((long)(v29 << 8)) >> 56));
                                                                            if (v541.m256i_i64[1] == 0) {
                                                                                // goto LABEL_530;
                                                                            }
                                                                            v246 = v541.m256i_i64[1].length;
                                                                            if ((v541.m256i_i32[6] >= v246) || (v541.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_426;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v542);
                                                                            if (v155 >= 0xFF) {
                                                                                v655 = *v541.m256i_i8;
                                                                                *v541.m256i_i8 = v655;
                                                                            } else {
                                                                                v250 = v155 + 1;
                                                                            }
                                                                            v237 = v547 + 1;
                                                                            v541.m256i_i32[4] = v547 + 1;
                                                                            v541.m256i_i32[6] = 8;
                                                                            v236 = 8 + 8;
                                                                            v547 = v250;
                                                                            if (v236 == 64) {
                                                                                if (DESKeySpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v541.m256i_i64[2] = new DESKeySpec();
                                                                                if (v541.m256i_i64[2] == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                *(v541.m256i_u64[2]) = *(v541.m256i_u64[1]);
                                                                                v541.m256i_i64[1] = v541.m256i_i64[3];
                                                                                v541.m256i_i64[2] = v541.m256i_i64[3];
                                                                                v541.m256i_i64[3] = v541.m256i_i64[2];
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v541.m256i_i64[2] == 0) {
                                                                                    // goto LABEL_530;
                                                                                }
                                                                                super.<init>(v541.m256i_u64[3]);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (SecretKeyFactory.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.generateSecret == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v541.m256i_i64[0] == 0) {
                                                                                    // goto LABEL_530;
                                                                                }
                                                                                v541.m256i_i64[0] = v541.m256i_i64[0].generateSecret(v541.m256i_u64[1]);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (IvParameterSpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v258 = new IvParameterSpec();
                                                                                v541.m256i_i64[1] = v258;
                                                                                if (v258 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v541.m256i_i64[2] = v258;
                                                                                v541.m256i_i32[6] = 8;
                                                                                v541.m256i_i64[3] = new byte[8];
                                                                                if (v541.m256i_i64[3] == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (IvParameterSpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v541.m256i_i64[2] == 0) {
                                                                                    // goto LABEL_530;
                                                                                }
                                                                                super.<init>(v541.m256i_u64[3]);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.init == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v539 == 0) {
                                                                                    // goto LABEL_530;
                                                                                }
                                                                                v539.init(v540);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v539 = 6;
                                                                                v263 = new long[6];
                                                                                if (v263 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v539 = 0;
                                                                                if (((int)(NativeSupport.raw(52801, v580))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    v266 = NativeSupport.newString(stack);
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v580 = v266.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v268 = NewGlobalRef(v580);
                                                                                    v265 = sub_46EF4360ED20(env, 52801, v268);
                                                                                }
                                                                                v539 = sub_46EF4360F510(env, v265);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v540 = 0;
                                                                                v541.m256i_i32[0] = 8;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // label LABEL_300:
                                                                                v552 = v539;
                                                                                if (self.substring == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v265 == 0) {
                                                                                    // goto LABEL_530;
                                                                                }
                                                                                v539 = v265.substring(v540);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (((int)(NativeSupport.raw(52803, v579))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    v281 = NativeSupport.newString(stack);
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v579 = v281.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v283 = NewGlobalRef(v579);
                                                                                    v280 = sub_46EF4360ED20(env, 52803, v283);
                                                                                }
                                                                                if (self.getBytes == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v539 != 0) {
                                                                                    v539 = v539.getBytes(v280);
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v540 = 0;
                                                                                    v541.m256i_i64[0] = v539;
                                                                                    v541.m256i_i32[2] = 0;
                                                                                    if (v539 != 0) {
                                                                                        if ((v541.m256i_i32[2] < v539.length) && (v541.m256i_i32[2] >= 0)) {
                                                                                            v287 = GetPrimitiveArrayCritical(v539, 0);
                                                                                            v541.m256i_i32[0] = *(v287 + v541.m256i_i32[2]);
                                                                                            ReleasePrimitiveArrayCritical(v539, v287, 2);
                                                                                            v541.m256i_i64[0] = ((long)v541.m256i_u32[0]) << 56;
                                                                                            v541.m256i_i64[1] = v539;
                                                                                            v541.m256i_i32[4] = 1;
                                                                                            if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                                                                                v289 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                v541.m256i_i32[2] = *(v289 + v541.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v539, v289, 2);
                                                                                                v541.m256i_i64[2] = 2;
                                                                                                v541.m256i_i64[0] = ((long)v541.m256i_u8[8]) << 48;
                                                                                                v541.m256i_i64[1] = v539;
                                                                                                if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                                                                                    v291 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                    v541.m256i_i32[2] = *(v291 + v541.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v539, v291, 2);
                                                                                                    v541.m256i_i64[2] = 3;
                                                                                                    v541.m256i_i64[0] = ((long)v541.m256i_u8[8]) << 40;
                                                                                                    v541.m256i_i64[1] = v539;
                                                                                                    if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                                                                                        v293 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                        v541.m256i_i32[2] = *(v293 + v541.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v539, v293, 2);
                                                                                                        v541.m256i_i64[2] = 4;
                                                                                                        v541.m256i_i64[0] = ((long)v541.m256i_u8[8]) << 32;
                                                                                                        v541.m256i_i64[1] = v539;
                                                                                                        if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                                                                                            v295 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                            v541.m256i_i32[2] = *(v295 + v541.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v539, v295, 2);
                                                                                                            v541.m256i_i64[2] = 5;
                                                                                                            v541.m256i_i64[0] = (int)(v541.m256i_i32[2] << 24);
                                                                                                            v541.m256i_i64[1] = v539;
                                                                                                            if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                                                                                                v297 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                                v541.m256i_i32[2] = *(v297 + v541.m256i_i32[4]);
                                                                                                                ReleasePrimitiveArrayCritical(v539, v297, 2);
                                                                                                                v541.m256i_i64[2] = 6;
                                                                                                                v541.m256i_i64[0] = v541.m256i_u8[8] << 16;
                                                                                                                v541.m256i_i64[1] = v539;
                                                                                                                if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                                                                                                    v299 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                                    v541.m256i_i32[2] = *(v299 + v541.m256i_i32[4]);
                                                                                                                    ReleasePrimitiveArrayCritical(v539, v299, 2);
                                                                                                                    v541.m256i_i64[2] = 7;
                                                                                                                    v541.m256i_i64[0] = (int)(v541.m256i_i16[4] << 8);
                                                                                                                    v541.m256i_i64[1] = v539;
                                                                                                                    if ((v541.m256i_i32[4] < v539.length) && (v541.m256i_i32[4] >= 0)) {
                                                                                                                        v301 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                                        v541.m256i_i32[2] = *(v301 + v541.m256i_i32[4]);
                                                                                                                        ReleasePrimitiveArrayCritical(v539, v301, 2);
                                                                                                                        v541.m256i_i64[0] = v541.m256i_u8[8];
                                                                                                                        v541.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                                        *(v541.m256i_u64[1]) = *v541.m256i_i8;
                                                                                                                        v541.m256i_i64[0] = v541.m256i_i64[2];
                                                                                                                        v541.m256i_i32[2] = 8;
                                                                                                                        v303 = new byte[8];
                                                                                                                        v541.m256i_i64[1] = v303;
                                                                                                                        if (v303 == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v575 = 0 + 1;
                                                                                                                        while (1) {
                                                                                                                            v541.m256i_i64[2] = v303;
                                                                                                                            v541.m256i_i32[6] = 0;
                                                                                                                            v542 = (int)(SHIBYTE(v541.m256i_u64[1]));
                                                                                                                            v551 = 8;
                                                                                                                            v552 = v552;
                                                                                                                            if (v541.m256i_i32[6] >= v303.length) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v303, v541.m256i_u32[6], 1, v542);
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v541.m256i_i32[6] = 1;
                                                                                                                            v542 = (int)(SBYTE6(v541.m256i_u64[1]));
                                                                                                                            v317 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[6] >= v317) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v542);
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v541.m256i_i32[6] = 2;
                                                                                                                            v542 = (int)(SBYTE5(v541.m256i_u64[1]));
                                                                                                                            v319 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[6] >= v319) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v542);
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v541.m256i_i32[6] = 3;
                                                                                                                            v321 = (int)(v541.m256i_u64[1] >>> 32);
                                                                                                                            v321 = SBYTE4(v541.m256i_u64[1]);
                                                                                                                            v322 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[6] >= v322) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v321);
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v541.m256i_i32[6] = 4;
                                                                                                                            v324 = v541.m256i_u64[1] >> 24;
                                                                                                                            v324 = SBYTE3(v541.m256i_u64[1]);
                                                                                                                            v325 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[6] >= v325) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v324);
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v541.m256i_i32[6] = 5;
                                                                                                                            v327 = v541.m256i_u64[1] >> 16;
                                                                                                                            v327 = SBYTE2(v541.m256i_u64[1]);
                                                                                                                            v328 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[6] >= v328) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v327);
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v541.m256i_i32[6] = 6;
                                                                                                                            v330 = v541.m256i_u64[1] >> 8;
                                                                                                                            v330 = SBYTE1(v541.m256i_u64[1]);
                                                                                                                            v331 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[6] >= v331) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v330);
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v541.m256i_i32[6] = 7;
                                                                                                                            v542 = (int)(((int)(v541.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                                            v542 = (byte)v541.m256i_u64[1];
                                                                                                                            v333 = v541.m256i_i64[1].length;
                                                                                                                            if ((v541.m256i_i32[6] >= v333) || (v541.m256i_i32[6] < 0)) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v541.m256i_i64[1], v541.m256i_u32[6], 1, v542);
                                                                                                                            v541.m256i_i64[1] = v539;
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            if (Cipher.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (self.doFinal == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i64[1] == 0) {
                                                                                                                                // goto LABEL_530;
                                                                                                                            }
                                                                                                                            v541.m256i_i64[1] = v541.m256i_i64[1].doFinal(v541.m256i_u64[2]);
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v541.m256i_i32[4] = 0;
                                                                                                                            if (v541.m256i_i64[1] == 0) {
                                                                                                                                // goto LABEL_530;
                                                                                                                            }
                                                                                                                            v337 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[4] >= v337) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[4] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v338 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                                                                            v541.m256i_i32[2] = *(v338 + v541.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v338, 2);
                                                                                                                            v541.m256i_i64[1] = ((long)v541.m256i_u32[2]) << 56;
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v541.m256i_i32[6] = 1;
                                                                                                                            v339 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[6] >= v339) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v340 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                                                                            v541.m256i_i32[4] = *(v340 + v541.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v340, 2);
                                                                                                                            v541.m256i_i64[3] = 2;
                                                                                                                            v541.m256i_i64[1] = ((long)v541.m256i_u8[16]) << 48;
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v341 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[6] >= v341) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v342 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                                                                            v541.m256i_i32[4] = *(v342 + v541.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v342, 2);
                                                                                                                            v541.m256i_i64[3] = 3;
                                                                                                                            v541.m256i_i64[1] = ((long)v541.m256i_u8[16]) << 40;
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v343 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[6] >= v343) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v344 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                                                                            v541.m256i_i32[4] = *(v344 + v541.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v344, 2);
                                                                                                                            v541.m256i_i64[3] = 4;
                                                                                                                            v541.m256i_i64[1] = ((long)v541.m256i_u8[16]) << 32;
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v345 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[6] >= v345) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v346 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                                                                            v541.m256i_i32[4] = *(v346 + v541.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v346, 2);
                                                                                                                            v541.m256i_i64[3] = 5;
                                                                                                                            v541.m256i_i64[1] = (int)(v541.m256i_i32[4] << 24);
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v347 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[6] >= v347) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v348 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                                                                            v541.m256i_i32[4] = *(v348 + v541.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v348, 2);
                                                                                                                            v541.m256i_i64[3] = 6;
                                                                                                                            v541.m256i_i64[1] = v541.m256i_u8[16] << 16;
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v349 = v541.m256i_i64[1].length;
                                                                                                                            if (v541.m256i_i32[6] >= v349) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v350 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                                                                            v541.m256i_i32[4] = *(v350 + v541.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v350, 2);
                                                                                                                            v541.m256i_i64[3] = 7;
                                                                                                                            v541.m256i_i64[1] = (int)(v541.m256i_i16[8] << 8);
                                                                                                                            v541.m256i_i64[2] = v541.m256i_i64[1];
                                                                                                                            v351 = v541.m256i_i64[1].length;
                                                                                                                            if ((v541.m256i_i32[6] >= v351) || (v541.m256i_i32[6] < 0)) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v352 = GetPrimitiveArrayCritical(v541.m256i_i64[1], 0);
                                                                                                                            v541.m256i_i32[4] = *(v352 + v541.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v541.m256i_i64[1], v352, 2);
                                                                                                                            v541.m256i_i64[3] = 255;
                                                                                                                            v541.m256i_i64[1] = v541.m256i_u8[16];
                                                                                                                            *(v541.m256i_u64[1]) = *v541.m256i_i8;
                                                                                                                            v541.m256i_i64[0] = v541.m256i_i64[2];
                                                                                                                            if (v547 >= 0xFF) {
                                                                                                                            } else {
                                                                                                                                v353 = v547 + 1;
                                                                                                                            }
                                                                                                                            v573 = v353;
                                                                                                                            if (v541.m256i_i32[2] != 0) {
                                                                                                                                if (v263 == 0) {
                                                                                                                                    // goto LABEL_530;
                                                                                                                                }
                                                                                                                                if ((((int)v540) >= v263.length) || (((int)v540) < 0)) {
                                                                                                                                    // goto LABEL_426;
                                                                                                                                }
                                                                                                                                SetLongArrayRegion(v263, (int)v540, 1, v541.m256i_i64[0]);
                                                                                                                                v539 = v551;
                                                                                                                                v540 = v552;
                                                                                                                                if (((int)v551) < ((int)v552)) {
                                                                                                                                    if (((int)v573) == 255) {
                                                                                                                                    } else {
                                                                                                                                        v408 = v573 + 1;
                                                                                                                                    }
                                                                                                                                    v540 = v551;
                                                                                                                                    v276 = v551 + 8;
                                                                                                                                    v541.m256i_i32[0] = v551 + 8;
                                                                                                                                    // goto LABEL_300;
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                if (((int)(NativeSupport.raw(52805, v578))) != 0) {
                                                                                                                                } else {
                                                                                                                                    __rdtsc();
                                                                                                                                    __rdtsc();
                                                                                                                                    __rdtsc();
                                                                                                                                    __rdtsc();
                                                                                                                                    v376 = NativeSupport.newString(stack);
                                                                                                                                    if (String.class == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    if (self.intern == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v578 = v376.intern();
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v378 = NewGlobalRef(v578);
                                                                                                                                    v366 = sub_46EF4360ED20(env, 52805, v378);
                                                                                                                                }
                                                                                                                                v539 = sub_46EF4360F510(env, v366);
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                if (v539 == 0) {
                                                                                                                                    // goto LABEL_530;
                                                                                                                                }
                                                                                                                                if ((((int)v366) >= v539.length) || (((int)v366) < 0)) {
                                                                                                                                    // goto LABEL_426;
                                                                                                                                }
                                                                                                                                SetLongArrayRegion(v263, (int)v366, 1, v541.m256i_i64[0]);
                                                                                                                                v539 = v551;
                                                                                                                                v540 = v552;
                                                                                                                                if (((int)v551) >= ((int)v552)) {
                                                                                                                                    fX.e = v263;
                                                                                                                                    v420 = new ConcurrentHashMap();
                                                                                                                                    if (v420 != 0) {
                                                                                                                                        if (v420 == 0) {
                                                                                                                                            // goto LABEL_530;
                                                                                                                                        }
                                                                                                                                        super.<init>();
                                                                                                                                        fX.f = v420;
                                                                                                                                        v539 = 30403;
                                                                                                                                        v541.m256i_i64[0] = 0x186FD87208E334FF;
                                                                                                                                        v540 = fX.a ^ 0x186FBEAF4ABCFC34;
                                                                                                                                        if (((int)(NativeSupport.raw(53016, v574))) == 0) {
                                                                                                                                            if (Object.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (lookup == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v426 = Object.lookup();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            // goto LABEL_4;
                                                                                                                                            if (Class.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v428 = new Class[3];
                                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v428[0] = MethodHandles.Lookup.class;
                                                                                                                                            if (String.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v428[1] = String.class;
                                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v428[2] = MethodType.class;
                                                                                                                                            if (MethodType.methodType == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v435 = MethodType.methodType();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (self.findStatic == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v426.findStatic();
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
                                                                                                                                            v443 = new Class[2];
                                                                                                                                            if (Integer.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Integer.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v443[0] = Integer.TYPE;
                                                                                                                                            if (Long.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v443[1] = Long.TYPE;
                                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v453 = MethodType.methodType();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Object.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v455 = new Object[3];
                                                                                                                                            v455[0] = v426;
                                                                                                                                            v456 = &aBxes[1];
                                                                                                                                            v455[1] = v456;
                                                                                                                                            v455[2] = v453;
                                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v574 = InternalUtil.invokeMethodHandle();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v574 = InternalUtil.spreadOf();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v461 = NewGlobalRef(v574);
                                                                                                                                            v574 = sub_46EF4360ED20(env, 53016, v461);
                                                                                                                                        }
                                                                                                                                        v463 = new Object[2];
                                                                                                                                        v467 = Integer.valueOf();
                                                                                                                                        v463[0] = v467;
                                                                                                                                        v471 = Long.valueOf();
                                                                                                                                        v463[1] = v471;
                                                                                                                                        v475 = InternalUtil.invokeSpread();
                                                                                                                                        v539 = v475.longValue();
                                                                                                                                        fX.T = v539;
                                                                                                                                        v539 = 9534;
                                                                                                                                        v541.m256i_i64[0] = 0x260FD5EF170D6704;
                                                                                                                                        v540 = fX.a ^ 0x260FB3325552AFCF;
                                                                                                                                        if (((int)(NativeSupport.raw(53019, v574))) == 0) {
                                                                                                                                            if (Object.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (lookup == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v481 = Object.lookup();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            // goto LABEL_4;
                                                                                                                                            if (Class.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v483 = new Class[3];
                                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v483[0] = MethodHandles.Lookup.class;
                                                                                                                                            if (String.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v483[1] = String.class;
                                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v483[2] = MethodType.class;
                                                                                                                                            if (MethodType.methodType == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v490 = MethodType.methodType();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (self.findStatic == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v481.findStatic();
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
                                                                                                                                            v498 = new Class[2];
                                                                                                                                            if (Integer.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Integer.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v498[0] = Integer.TYPE;
                                                                                                                                            if (Long.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v498[1] = Long.TYPE;
                                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v508 = MethodType.methodType();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Object.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v510 = new Object[3];
                                                                                                                                            v510[0] = v481;
                                                                                                                                            v511 = &aBxes[1];
                                                                                                                                            v510[1] = v511;
                                                                                                                                            v510[2] = v508;
                                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v574 = InternalUtil.invokeMethodHandle();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v574 = InternalUtil.spreadOf();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v516 = NewGlobalRef(v574);
                                                                                                                                            v574 = sub_46EF4360ED20(env, 53019, v516);
                                                                                                                                        }
                                                                                                                                        v518 = new Object[2];
                                                                                                                                        v522 = Integer.valueOf();
                                                                                                                                        v518[0] = v522;
                                                                                                                                        v526 = Long.valueOf();
                                                                                                                                        v518[1] = v526;
                                                                                                                                        v530 = InternalUtil.invokeSpread();
                                                                                                                                        v539 = v530.longValue();
                                                                                                                                        fX.g = v539;
                                                                                                                                    }
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                if (((int)v573) == 255) {
                                                                                                                                } else {
                                                                                                                                    v375 = v573 + 1;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            v548 = v375;
                                                                                                                            v550 = v552;
                                                                                                                            v540 = v551;
                                                                                                                            v379 = v551 + 8;
                                                                                                                            v541.m256i_i32[0] = v551 + 8;
                                                                                                                            if (String.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (self.substring == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (v366 == 0) {
                                                                                                                                // goto LABEL_530;
                                                                                                                            }
                                                                                                                            v539 = v366.substring(v540);
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (((int)(NativeSupport.raw(52807, v577))) != 0) {
                                                                                                                            } else {
                                                                                                                                __rdtsc();
                                                                                                                                __rdtsc();
                                                                                                                                __rdtsc();
                                                                                                                                v382 = NativeSupport.newString(stack);
                                                                                                                                if (self.intern == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v577 = v382.intern();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v384 = NewGlobalRef(v577);
                                                                                                                                v381 = sub_46EF4360ED20(env, 52807, v384);
                                                                                                                            }
                                                                                                                            if (self.getBytes == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (v539 == 0) {
                                                                                                                                // goto LABEL_530;
                                                                                                                            }
                                                                                                                            v539 = v539.getBytes(v381);
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v540 = v575;
                                                                                                                            v541.m256i_i64[0] = v539;
                                                                                                                            v541.m256i_i32[2] = 0;
                                                                                                                            if (v539 == 0) {
                                                                                                                                // goto LABEL_530;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[2] >= v539.length) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[2] < 0) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            v387 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                                            v541.m256i_i32[0] = *(v387 + v541.m256i_i32[2]);
                                                                                                                            ReleasePrimitiveArrayCritical(v539, v387, 2);
                                                                                                                            v541.m256i_i64[0] = ((long)v541.m256i_u32[0]) << 56;
                                                                                                                            v541.m256i_i64[1] = v539;
                                                                                                                            v541.m256i_i32[4] = 1;
                                                                                                                            if (v541.m256i_i32[4] >= v539.length) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            v389 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                                            v541.m256i_i32[2] = *(v389 + v541.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v539, v389, 2);
                                                                                                                            v541.m256i_i64[2] = 2;
                                                                                                                            v541.m256i_i64[0] = ((long)v541.m256i_u8[8]) << 48;
                                                                                                                            v541.m256i_i64[1] = v539;
                                                                                                                            if (v541.m256i_i32[4] >= v539.length) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            v391 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                                            v541.m256i_i32[2] = *(v391 + v541.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v539, v391, 2);
                                                                                                                            v541.m256i_i64[2] = 3;
                                                                                                                            v541.m256i_i64[0] = ((long)v541.m256i_u8[8]) << 40;
                                                                                                                            v541.m256i_i64[1] = v539;
                                                                                                                            if (v541.m256i_i32[4] >= v539.length) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            v393 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                                            v541.m256i_i32[2] = *(v393 + v541.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v539, v393, 2);
                                                                                                                            v541.m256i_i64[2] = 4;
                                                                                                                            v541.m256i_i64[0] = ((long)v541.m256i_u8[8]) << 32;
                                                                                                                            v541.m256i_i64[1] = v539;
                                                                                                                            if (v541.m256i_i32[4] >= v539.length) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            v395 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                                            v541.m256i_i32[2] = *(v395 + v541.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v539, v395, 2);
                                                                                                                            v541.m256i_i64[2] = 5;
                                                                                                                            v541.m256i_i64[0] = (int)(v541.m256i_i32[2] << 24);
                                                                                                                            v541.m256i_i64[1] = v539;
                                                                                                                            if (v541.m256i_i32[4] >= v539.length) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            v397 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                                            v541.m256i_i32[2] = *(v397 + v541.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v539, v397, 2);
                                                                                                                            v541.m256i_i64[2] = 6;
                                                                                                                            v541.m256i_i64[0] = v541.m256i_u8[8] << 16;
                                                                                                                            v541.m256i_i64[1] = v539;
                                                                                                                            if (v541.m256i_i32[4] >= v539.length) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            if (v541.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            v399 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                                            v541.m256i_i32[2] = *(v399 + v541.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v539, v399, 2);
                                                                                                                            v541.m256i_i64[2] = 7;
                                                                                                                            v541.m256i_i64[0] = (int)(v541.m256i_i16[4] << 8);
                                                                                                                            v541.m256i_i64[1] = v539;
                                                                                                                            if ((v541.m256i_i32[4] >= v539.length) || (v541.m256i_i32[4] < 0)) {
                                                                                                                                // goto LABEL_426;
                                                                                                                            }
                                                                                                                            v401 = GetPrimitiveArrayCritical(v539, 0);
                                                                                                                            v541.m256i_i32[2] = *(v401 + v541.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v539, v401, 2);
                                                                                                                            *v541.m256i_i8 = v541.m256i_u8[8] | ((int)v541.m256i_u64[0]);
                                                                                                                            *(v541.m256i_u64[1]) = *v541.m256i_i8;
                                                                                                                            v541.m256i_i64[0] = v541.m256i_i64[2];
                                                                                                                            v541.m256i_i32[2] = 8;
                                                                                                                            v303 = new byte[8];
                                                                                                                            v541.m256i_i64[1] = v303;
                                                                                                                            v575 = v575 + 1;
                                                                                                                            if (v303 == 0) {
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
                                                                                        // goto LABEL_426;
                                                                                    }
                                                                                }
                                                                                // goto LABEL_530;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (v250 == 255) {
                                                                    } else {
                                                                        v168 = v250 + 1;
                                                                    }
                                                                }
                                                                v547 = v168;
                                                                v540 = 0;
                                                                v541.m256i_i32[0] = 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v548 == 0) {
                                                                    // goto LABEL_530;
                                                                }
                                                                v539 = v548.substring(v540);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(52797, v583))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v176 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v583 = v176.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v178 = NewGlobalRef(v583);
                                                                    v175 = sub_46EF4360ED20(env, 52797, v178);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v539 == 0) {
                                                                    // goto LABEL_530;
                                                                }
                                                                v539 = v539.getBytes(v175);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v540 = v550;
                                                                v541.m256i_i64[0] = v539;
                                                                v541.m256i_i32[2] = 0;
                                                                if (v539 == 0) {
                                                                    // goto LABEL_530;
                                                                }
                                                                if (v541.m256i_i32[2] >= v539.length) {
                                                                    // goto LABEL_426;
                                                                }
                                                                if (v541.m256i_i32[2] < 0) {
                                                                    // goto LABEL_426;
                                                                }
                                                                v181 = GetPrimitiveArrayCritical(v539, 0);
                                                                v541.m256i_i32[0] = *(v181 + v541.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v539, v181, 2);
                                                                v541.m256i_i64[0] = ((long)v541.m256i_u32[0]) << 56;
                                                                v541.m256i_i64[1] = v539;
                                                                v541.m256i_i32[4] = 1;
                                                                if (v541.m256i_i32[4] >= v539.length) {
                                                                    // goto LABEL_426;
                                                                }
                                                                if (v541.m256i_i32[4] < 0) {
                                                                    // goto LABEL_426;
                                                                }
                                                                v183 = GetPrimitiveArrayCritical(v539, 0);
                                                                v541.m256i_i32[2] = *(v183 + v541.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v539, v183, 2);
                                                                v541.m256i_i64[2] = 2;
                                                                v541.m256i_i64[0] = ((long)v541.m256i_u8[8]) << 48;
                                                                v541.m256i_i64[1] = v539;
                                                                if (v541.m256i_i32[4] >= v539.length) {
                                                                    // goto LABEL_426;
                                                                }
                                                                if (v541.m256i_i32[4] < 0) {
                                                                    // goto LABEL_426;
                                                                }
                                                                v185 = GetPrimitiveArrayCritical(v539, 0);
                                                                v541.m256i_i32[2] = *(v185 + v541.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v539, v185, 2);
                                                                v541.m256i_i64[2] = 3;
                                                                v541.m256i_i64[0] = ((long)v541.m256i_u8[8]) << 40;
                                                                v541.m256i_i64[1] = v539;
                                                                if (v541.m256i_i32[4] >= v539.length) {
                                                                    // goto LABEL_426;
                                                                }
                                                                if (v541.m256i_i32[4] < 0) {
                                                                    // goto LABEL_426;
                                                                }
                                                                v187 = GetPrimitiveArrayCritical(v539, 0);
                                                                v541.m256i_i32[2] = *(v187 + v541.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v539, v187, 2);
                                                                v541.m256i_i64[2] = 4;
                                                                v541.m256i_i64[0] = ((long)v541.m256i_u8[8]) << 32;
                                                                v541.m256i_i64[1] = v539;
                                                                if (v541.m256i_i32[4] >= v539.length) {
                                                                    // goto LABEL_426;
                                                                }
                                                                if (v541.m256i_i32[4] < 0) {
                                                                    // goto LABEL_426;
                                                                }
                                                                v189 = GetPrimitiveArrayCritical(v539, 0);
                                                                v541.m256i_i32[2] = *(v189 + v541.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v539, v189, 2);
                                                                v541.m256i_i64[2] = 5;
                                                                v541.m256i_i64[0] = (int)(v541.m256i_i32[2] << 24);
                                                                v541.m256i_i64[1] = v539;
                                                                if (v541.m256i_i32[4] >= v539.length) {
                                                                    // goto LABEL_426;
                                                                }
                                                                if (v541.m256i_i32[4] < 0) {
                                                                    // goto LABEL_426;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v539, 0);
                                                                v541.m256i_i32[2] = *(v191 + v541.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v539, v191, 2);
                                                                v541.m256i_i64[2] = 6;
                                                                v541.m256i_i64[0] = v541.m256i_u8[8] << 16;
                                                                v541.m256i_i64[1] = v539;
                                                                if (v541.m256i_i32[4] >= v539.length) {
                                                                    // goto LABEL_426;
                                                                }
                                                                if (v541.m256i_i32[4] < 0) {
                                                                    // goto LABEL_426;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v539, 0);
                                                                v541.m256i_i32[2] = *(v193 + v541.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v539, v193, 2);
                                                                v541.m256i_i64[2] = 7;
                                                                v541.m256i_i64[0] = (int)(v541.m256i_i16[4] << 8);
                                                                v541.m256i_i64[1] = v539;
                                                                if ((v541.m256i_i32[4] >= v539.length) || (v541.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_426;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v539, 0);
                                                                v541.m256i_i32[2] = *(v195 + v541.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v539, v195, 2);
                                                                *v541.m256i_i8 = v541.m256i_u8[8] | ((int)v541.m256i_u64[0]);
                                                                *(v541.m256i_u64[1]) = *v541.m256i_i8;
                                                                v541.m256i_i64[0] = v541.m256i_i64[2];
                                                                v541.m256i_i32[2] = 8;
                                                                v541.m256i_i64[1] = new byte[8];
                                                                v105 = v550 + 1;
                                                                if (v541.m256i_i64[1] == 0) {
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
                            // goto LABEL_426;
                        }
                    }
                    break;
                }
            }
            // label LABEL_530:
            // label LABEL_531:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
