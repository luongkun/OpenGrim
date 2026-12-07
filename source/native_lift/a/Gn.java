package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Gn
public class Gn {

    private double[][] j; // [[D
    private int e; // I
    private int x; // I
    private int D; // I
    private int h; // I
    private boolean U; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public Gn() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef391e6440  ((IIII)V)
    // lift confidence: low
    public void m(int arg0, int arg1, int arg2, int arg3) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x191, ExceptionClear x15, ExceptionOccurred x27, GetArrayLength x5, GetIntField x2, GetObjectArrayElement x2, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x10, NewDoubleArray x1, NewGlobalRef x17, NewIntArray x1, NewObjectArray x68, NewStringUTF x34, PopLocalFrame x1, SetBoole
        return;
    }

    // native EA: 0x46ef391f1bb0  ((II)Z)
    // lift confidence: low
    public boolean g(int arg0, int arg1) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            int v25;
            long v27;
            long v30;
            long v36;
            long v38;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v60;
            long v63;
            long v65;
            long v66;
            long v72;
            long v73;
            long v77;
            long v79;
            long v80;
            long v82;
            int v83;
            long v84;
            long v86;
            long v88;
            byte v92;
            long v94;
            long v97;
            long v101;
            long v103;
            long v108;
            long v109;
            long v114;
            long v116;
            long v120;
            long v121;
            long v124;
            long v125;
            long v131;
            long v132;
            long v136;
            long v138;
            long v139;
            long v141;
            long v143;
            int v144;
            long v146;
            int v147;
            long v149;
            long v151;
            long v158;
            long v160;
            long v165;
            long v166;
            long v171;
            long v173;
            long v177;
            long v178;
            byte v180;
            long v182;
            long v188;
            long v189;
            long v193;
            long v196;
            long v198;
            long v205;
            long v210;
            long v213;
            long v221;
            long v223;
            long v229;
            long v232;
            long v236;
            long v240;
            long v246;
            long v249;
            long v255;
            long v259;
            long v261;
            long v267;
            long v268;

        if (((int)(NativeSupport.raw(82047, v267))) == 0) {
            v27 = Object.lookup();
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v36 = env;
            NativeSupport.raw(a1, v30, 2, MethodType.class);
            v38 = MethodType.methodType();
            v268 = v27.findStatic();
            return false;
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v27;
            v52[1] = "\u00f5";
            v52[2] = v50;
            v267 = InternalUtil.invokeMethodHandle();
            v267 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v267);
            v267 = sub_46EF4360ED20(a1, 82047, v58);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        // goto LABEL_16;
        v24 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_50;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_16:
        v24 = env;
        v25 = NativeSupport.raw(a1, self, self.e);
        if (v22 != 0) {
            return false;
        }
        v83 = NativeSupport.raw(a1, (int)(arg0 - v25));
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (self == 0) {
            v143 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_198;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
        }
        if (Gn.class == 0) {
            // goto LABEL_70;
        }
        v143 = env;
        v144 = NativeSupport.raw(a1, self, self.D);
        if (v83 > v144) {
            return false;
        }
        // goto LABEL_120;
        v146 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_205;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_120:
        v146 = env;
        v147 = NativeSupport.raw(a1, self, self.x);
        NativeSupport.raw(a1, (int)(arg1 - v147));
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (self == 0) {
            v149 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_225;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
        }
        if (Gn.class == 0) {
            // goto LABEL_113;
        }
        v149 = env;
        NativeSupport.raw(a1, self, self.D);
        return false;
        // goto LABEL_113;
        // label LABEL_225:
        v139 = NativeSupport.raw(a1);
        // label LABEL_149:
        v63 = env;
        v180 = NativeSupport.raw(a1, v139, IllegalArgumentException.class);
        // goto LABEL_151;
        // label LABEL_165:
        NativeSupport.raw(a1);
        // goto LABEL_166;
        // goto LABEL_204;
        // label LABEL_205:
        v232 = NativeSupport.raw(a1);
        // label LABEL_206:
        v86 = env;
        if ((NativeSupport.raw(a1, v232, IllegalArgumentException.class)) == 0) {
            v180 = v232 instanceof IllegalArgumentException;
            // goto LABEL_151;
        }
        // label LABEL_98:
        if (((int)(NativeSupport.raw(82049, v267))) != 0) {
            // goto LABEL_99;
        }
        if (Object.class == 0) {
            // goto LABEL_113;
        }
        if (lookup == 0) {
            // goto LABEL_113;
        }
        v141 = Object.lookup();
        // goto LABEL_113;
        v124 = env;
        if (Class.class == 0) {
            // goto LABEL_148;
        }
        v151 = NativeSupport.raw(a1, 3, Class.class, 0);
        v124 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_148;
        }
        NativeSupport.raw(a1, v151, 0, MethodHandles.Lookup.class);
        v124 = env;
        if (String.class == 0) {
            // goto LABEL_148;
        }
        NativeSupport.raw(a1, v151, 1, String.class);
        v124 = env;
        if (MethodType.class == 0) {
            // goto LABEL_148;
        }
        NativeSupport.raw(a1, v151, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_113;
        }
        v158 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        // goto LABEL_113;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_113;
        }
        v160 = env;
        if (self.findStatic == 0) {
            v139 = NativeSupport.raw(a1);
            // goto LABEL_149;
        }
        v261 = NativeSupport.raw(a1, aBxes);
        v141.findStatic();
        v165 = env;
        v166 = NativeSupport.raw(a1, 3, Class.class, 0, v261, v158, MethodHandles.Lookup.class);
        v165 = env;
        NativeSupport.raw(a1, v166, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_147;
        }
        v171 = env;
        if (Long.TYPE == 0) {
            v178 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v166[1] = v173;
        v166[2] = Long.TYPE;
        // label LABEL_147:
        // label LABEL_245:
        v180 = v178 instanceof IllegalArgumentException;
        // label LABEL_151:
        if (v180 != 0) {
            if (((int)(NativeSupport.raw(82050, v267))) == 0) {
                v196 = Object.lookup();
                return false;
                v198 = new Class[3];
                v198[0] = MethodHandles.Lookup.class;
                v198[1] = String.class;
                v198[2] = MethodType.class;
                v205 = MethodType.methodType();
                return false;
                v196.findStatic();
                return false;
                v210 = new Class[3];
                v213 = env;
                NativeSupport.raw(a1, v210, 0, Object.class);
                v210[1] = Long.TYPE;
                v210[2] = Long.TYPE;
                v221 = MethodType.methodType();
                v223 = new Object[3];
                v223[0] = v196;
                v223[1] = "\u00f5";
                v223[2] = v221;
                v267 = InternalUtil.invokeMethodHandle();
                v267 = InternalUtil.spreadOf();
                v229 = NewGlobalRef(v267);
                v267 = sub_46EF4360ED20(a1, 82050, v229);
            }
            v182 = new Object[3];
            v182[0] = v178;
            v188 = Long.valueOf();
            v182[1] = v188;
            v189 = Long.valueOf();
            v182[2] = v189;
            v193 = InternalUtil.invokeSpread();
            if (v193 == 0) {
                return false;
            }
            // label LABEL_218:
            Throw(v193);
            return false;
        }
        // label LABEL_166:
        Throw(v178);
        v165 = env;
        v249 = NativeSupport.raw(a1, 3, Object.class, 0, v166);
        v249[0] = v141;
        v249[1] = "\u00f5";
        v249[2] = v177;
        v267 = InternalUtil.invokeMethodHandle();
        v267 = InternalUtil.spreadOf();
        v255 = NewGlobalRef(v267);
        v267 = sub_46EF4360ED20(a1, 82049, v255);
        // label LABEL_99:
        v124 = env;
        v125 = NativeSupport.raw(a1, 3, Object.class, 0);
        v125[0] = v178;
        if (Long.class == 0) {
            // goto LABEL_113;
        }
        if (Long.class == 0) {
            // goto LABEL_113;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_113;
        }
        v131 = Long.valueOf();
        v125[1] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        v132 = Long.valueOf();
        v125[2] = v132;
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_113;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_113;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_113;
        }
        v136 = InternalUtil.invokeSpread();
        v138 = env;
        if (NativeSupport.hasException()) {
            v139 = NativeSupport.raw(a1);
            // goto LABEL_149;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_113;
        }
        if (v136 != 0) {
            Throw(v136);
            // goto LABEL_113;
        }
        v149 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_113;
        // goto LABEL_225;
        // label LABEL_148:
        v139 = NativeSupport.raw(a1);
        // goto LABEL_149;
        // goto LABEL_147;
        v178 = NativeSupport.raw(a1);
        // goto LABEL_245;
        // label LABEL_217:
        v193 = NativeSupport.exceptionOccurred();
        // goto LABEL_218;
        // label LABEL_113:
        v139 = NativeSupport.exceptionOccurred();
        // goto LABEL_149;
        // goto LABEL_209;
        // label LABEL_204:
        v232 = NativeSupport.exceptionOccurred();
        // goto LABEL_206;
        // label LABEL_70:
        v84 = NativeSupport.exceptionOccurred();
        // goto LABEL_71;
        // label LABEL_198:
        v84 = NativeSupport.raw(a1);
        // label LABEL_71:
        v86 = env;
        if ((NativeSupport.raw(a1, v84, IllegalArgumentException.class)) == 0) {
            v88 = env;
            // label LABEL_74:
            v92 = NativeSupport.raw(a1, v84, IllegalArgumentException.class);
            // label LABEL_97:
            if (v92 == 0) {
                // goto LABEL_166;
            }
            // goto LABEL_98;
        }
        // label LABEL_53:
        if (((int)(NativeSupport.raw(82048, v267))) != 0) {
            // goto LABEL_54;
        }
        if (Object.class == 0) {
            // goto LABEL_68;
        }
        if (lookup == 0) {
            // goto LABEL_68;
        }
        v82 = Object.lookup();
        // goto LABEL_68;
        v65 = env;
        if (Class.class == 0) {
            // goto LABEL_94;
        }
        v94 = NativeSupport.raw(a1, 3, Class.class, 0);
        v65 = env;
        // label LABEL_94:
        v80 = NativeSupport.raw(a1);
        // goto LABEL_95;
        NativeSupport.raw(a1, v94, 2, v97);
        if (methodType == 0) {
            // goto LABEL_68;
        }
        v101 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        // goto LABEL_68;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_68;
        }
        v103 = env;
        if (self.findStatic == 0) {
            v80 = NativeSupport.raw(a1);
            // goto LABEL_95;
        }
        v259 = NativeSupport.raw(a1, aBxes);
        v82.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_217;
        }
        v108 = env;
        v109 = NativeSupport.raw(a1, 3, Class.class, 0, v259, v101, MethodHandles.Lookup.class);
        v108 = env;
        NativeSupport.raw(a1, v109, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_93;
        }
        v114 = env;
        if (Long.TYPE == 0) {
            v121 = NativeSupport.raw(a1);
            // goto LABEL_236;
        }
        v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v109[1] = v116;
        v109[2] = Long.TYPE;
        // label LABEL_93:
        // label LABEL_236:
        v88 = env;
        // goto LABEL_74;
        v108 = env;
        v240 = NativeSupport.raw(a1, 3, Object.class, 0, v109);
        v240[0] = v82;
        v240[1] = "\u00f5";
        v240[2] = v120;
        v267 = InternalUtil.invokeMethodHandle();
        v267 = InternalUtil.spreadOf();
        v246 = NewGlobalRef(v267);
        v267 = sub_46EF4360ED20(a1, 82048, v246);
        // label LABEL_54:
        v65 = env;
        v66 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
        v66[0] = v121;
        v72 = Long.valueOf();
        v66[1] = v72;
        v73 = Long.valueOf();
        v66[2] = v73;
        v77 = InternalUtil.invokeSpread();
        v79 = env;
        if (NativeSupport.hasException()) {
            v80 = NativeSupport.raw(a1);
            // label LABEL_95:
            v63 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_165;
            }
            v92 = NativeSupport.raw(a1, v80, IllegalArgumentException.class);
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v77 != 0) {
                Throw(v77);
            } else {
                v236 = env;
                if (NullPointerException.class == 0) {
                    v80 = NativeSupport.raw(a1);
                    // goto LABEL_95;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_68:
        v80 = NativeSupport.exceptionOccurred();
        // goto LABEL_95;
        // goto LABEL_94;
        // goto LABEL_93;
        v121 = NativeSupport.raw(a1);
        // goto LABEL_236;
        // label LABEL_209:
        NativeSupport.raw(a1);
        // goto LABEL_166;
        // goto LABEL_49;
        // label LABEL_50:
        v60 = NativeSupport.raw(a1);
        // goto LABEL_51;
        // label LABEL_49:
        v60 = NativeSupport.exceptionOccurred();
        // label LABEL_51:
        v63 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_165;
        }
        if ((NativeSupport.raw(a1, v60, IllegalArgumentException.class)) == 0) {
            // goto LABEL_166;
        }
        // goto LABEL_53;
    }

    public void s(int arg0, int arg1, int arg2, double arg3) {
        // non-native method; body present in original jar bytecode
    }

    public void s() {
        // non-native method; body present in original jar bytecode
    }

    public double G(int arg0, int arg1, int arg2, int arg3) {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    // native EA: 0x46ef391f4670  ((III)I)
    // lift confidence: low
    public int Q(int arg0, int arg1, int arg2) {
            int v13;
            int v18;
            int v23;
            int v28;

        v13 = NativeSupport.raw(env, (int)(self.e + self.D), (int)(arg2 + arg0));
        v18 = NativeSupport.raw(env, (int)(self.e - self.D), (int)(arg0 - arg2));
        v23 = NativeSupport.raw(env, (int)(self.x + self.D), (int)(arg2 + arg1));
        v28 = NativeSupport.raw(env, (int)(self.x - self.D), (int)(arg1 - arg2));
        NativeSupport.raw(env, 0, (int)((v13 - v18) + 1));
            return NativeSupport.raw(env, 0, (int)((v23 - v28) + 1));
    }

    private int Y(int arg0, int arg1) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef391f4db0  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef391f4dc0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x77E3;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Gn.c == 0) {
            // goto LABEL_206;
        }
        v158 = Gn.c.get(v9);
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
        if (Gn.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Gn.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Gn.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Gn.b, v40, 2);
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
        if (Gn.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Gn.d.get(v158);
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
            if (((int)(NativeSupport.raw(82051, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 82051, v119);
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
            if (((int)(NativeSupport.raw(82052, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 82052, v125);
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
                        if (((int)(NativeSupport.raw(82054, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6E0047002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 82054, v155);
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
            if (Gn.class == 0) {
                // goto LABEL_185;
            }
            if (Gn.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Gn.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Gn.class, Gn.d);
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
        if (Gn.c == 0) {
            // goto LABEL_206;
        }
        v158 = Gn.c.putIfAbsent(v9);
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

    // native EA: 0x46ef391f70d0  ((IJIIJ)I)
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

    // native EA: 0x46ef391f71d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Gn.a(v73);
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

    // native EA: 0x46ef391f7dd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Gn.class == 0) {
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
        if (((int)(NativeSupport.raw(82060, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 82060, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(82062, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 82062, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(82064, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 82064, v86);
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

    // native EA: 0x46ef391f9040  ((JJ)I)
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
        if (Gn.class == 0) {
            // goto LABEL_138;
        }
        if (Gn.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Gn.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Gn.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Gn.g[0] != 0) {
            // goto LABEL_7;
        }
        if (Gn.class == 0) {
            // goto LABEL_138;
        }
        if (Gn.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Gn.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Gn.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Gn.f[0] != 0) && ((Gn.f[0] instanceof String) != 0)) {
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
                    v62 = ((-13) + ((v5 >> 35) & 0x7F)) + ((((-13) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Gn.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Gn.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Gn.f[0].toCharArray();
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
                        if (Gn.class == 0) {
                            break;
                        }
                        if (Gn.g == 0) {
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
                        if (Gn.g == 0) {
                            // goto LABEL_135;
                        }
                        Gn.g[(int)v6] = v50;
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

    // native EA: 0x46ef391f9f00  (()V)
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
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            Object[] v109 = new Object[17];
            Object[] v113 = new Object[3];
            Object[] v115 = new Object[4];
            Object[] v117 = new Object[4];
            Object[] v119 = new Object[5];
            Object[] v122 = new Object[8];
            Object[] v125 = new Object[8];
            Object[] v128 = new Object[4];
            Object[] v129 = new Object[8];
            Object[] v131 = new Object[8];
            Object[] v133 = new Object[6];
            Object[] v134 = new Object[11];

        if (((int)(NativeSupport.raw(82073, v107))) != 0) {
            if (Gn.f == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x14002800060001);
            v107 = v38.intern();
            v40 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 82073, v40);
            if (Gn.f == 0) {
                // goto LABEL_65;
            }
        }
        Gn.f[0] = v107;
        if (((int)(NativeSupport.raw(82075, v106))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v106 = v42.intern();
            v44 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(env, 82075, v44);
        }
        Gn.f[1] = v106;
        if (((int)(NativeSupport.raw(82076, v105))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x4200350059002E);
            v105 = v45.intern();
            v47 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 82076, v47);
        }
        Gn.f[2] = v105;
        Gn.f[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(82077, v104))) != 0) {
            if (Gn.g == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v104 = v48.intern();
            v50 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 82077, v50);
            if (Gn.g == 0) {
                // goto LABEL_65;
            }
        }
        Gn.g[3] = v104;
        if (((int)(NativeSupport.raw(82078, v103))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&4456485);
            v103 = v51.intern();
            v53 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 82078, v53);
        }
        Gn.f[4] = v103;
        Gn.f[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(82079, v102))) != 0) {
            if (Gn.g == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v102 = v54.intern();
            v56 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 82079, v56);
            if (Gn.g == 0) {
                // goto LABEL_65;
            }
        }
        Gn.g[5] = v102;
        if (((int)(NativeSupport.raw(82080, v101))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x60006A005D0014);
            v101 = v57.intern();
            v59 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 82080, v59);
        }
        Gn.f[6] = v101;
        if (((int)(NativeSupport.raw(82081, v100))) != 0) {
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
            v60 = NativeSupport.newString(stack);
            v100 = v60.intern();
            v62 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 82081, v62);
        }
        Gn.f[7] = v100;
        Gn.f[8] = Integer.TYPE;
        if (((int)(NativeSupport.raw(82082, v99))) != 0) {
            if (Gn.g != 0) {
                // goto LABEL_52;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v99 = v63.intern();
            v65 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 82082, v65);
            if (Gn.g != 0) {
                // label LABEL_52:
                Gn.g[8] = v99;
                if (((int)(NativeSupport.raw(82083, v98))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v98 = v66.intern();
                    v68 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 82083, v68);
                }
                Gn.f[9] = v98;
                if (((int)(NativeSupport.raw(82084, v97))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v97 = v69.intern();
                    v71 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 82084, v71);
                }
                Gn.f[10] = v97;
                if (((int)(NativeSupport.raw(82085, v96))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v96 = v72.intern();
                    v74 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 82085, v74);
                }
                Gn.f[11] = v96;
                if (((int)(NativeSupport.raw(82086, v95))) != 0) {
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
                    v76 = NativeSupport.newString(stack);
                    v95 = v76.intern();
                    v78 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 82086, v78);
                }
                Gn.f[12] = v95;
                if (((int)(NativeSupport.raw(82087, v94))) != 0) {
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
                    v80 = NativeSupport.newString(stack);
                    v94 = v80.intern();
                    v82 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 82087, v82);
                }
                Gn.f[13] = v94;
                if (((int)(NativeSupport.raw(82088, v93))) != 0) {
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
                    v84 = NativeSupport.newString(stack);
                    v93 = v84.intern();
                    v86 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 82088, v86);
                }
                Gn.f[14] = v93;
                if (((int)(NativeSupport.raw(82089, v92))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v92 = v88.intern();
                    v90 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 82089, v90);
                }
                Gn.f[15] = v92;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef391fbca0  ((JJ)Ljava/lang/Class;)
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

        v53 = Gn.a(arg0);
        v54 = v53;
        if (Gn.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Gn.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Gn.f[0] == 0) || (v15 = Gn.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Gn.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Gn.class == 0) {
            // goto LABEL_41;
        }
        if (Gn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Gn.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Gn.class, Gn.g);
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
        if (Gn.class == 0) {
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
        if (Gn.class == 0) {
            // goto LABEL_41;
        }
        if (Gn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Gn.class, Gn.f);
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

    // native EA: 0x46ef391fc480  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef391fc900  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Gn.class == 0) {
            // goto LABEL_4;
        }
        if (Gn.a == 0) {
            // goto LABEL_4;
        }
        v30 = Gn.a(arg0);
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
                if (Gn.class == 0) {
                    // goto LABEL_4;
                }
                if (Gn.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Gn.b(v30);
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

    // native EA: 0x46ef391fcce0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Gn.class == 0) {
            // goto LABEL_4;
        }
        if (Gn.a == 0) {
            // goto LABEL_4;
        }
        v150 = Gn.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gn.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Gn.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Gn.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Gn.f[0] != 0) {
            v16 = Gn.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Gn.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Gn.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Gn.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Gn.g[0] != 0) {
                        v150 = Gn.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Gn.g[0] != 0) {
                            v150 = Gn.g[0].substring(v151);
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
                            if (Gn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Gn.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Gn.b(v150);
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
                            if (Gn.g[0] != 0) {
                                v150 = Gn.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Gn.g[0] != 0) {
                                    v150 = Gn.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Gn.g[0] != 0) {
                                        v150 = Gn.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Gn.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Gn.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Gn.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Gn.f == 0) {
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
                                                if (Gn.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Gn.f[(int)v151] = v124;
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
                                                        if (Gn.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Gn.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Gn.b(v150);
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
                                            if (Gn.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Gn.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(82090, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 82090, v94);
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
                                                if (((int)(NativeSupport.raw(82091, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 82091, v148);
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
                                            if (Gn.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Gn.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Gn.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Gn.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Gn.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Gn.b(&0x24D4BA803A3D8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Gn.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Gn.class == 0) {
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
        v108 = Gn.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Gn.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Gn.f[0].getKey();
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

    // native EA: 0x46ef391fecc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef391ff440  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Gn.class == 0) {
            // goto LABEL_4;
        }
        if (Gn.a == 0) {
            // goto LABEL_4;
        }
        v37 = Gn.a(arg0);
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
                if (Gn.class == 0) {
                    // goto LABEL_4;
                }
                if (Gn.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Gn.b(v37);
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

    // native EA: 0x46ef391ff8a0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Gn.class == 0) {
            // goto LABEL_4;
        }
        if (Gn.a == 0) {
            // goto LABEL_4;
        }
        v315 = Gn.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gn.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Gn.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Gn.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Gn.f[0] == 0) || (v16 = Gn.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Gn.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Gn.f[0] != 0) {
                v315 = Gn.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
        if (Gn.class == 0) {
            // goto LABEL_4;
        }
        if (Gn.b == 0) {
            // goto LABEL_4;
        }
        v315 = Gn.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
                if (Gn.class == 0) {
                    // goto LABEL_4;
                }
                if (Gn.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Gn.b(v315);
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
        if (Gn.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Gn.a == 0) {
                // goto LABEL_4;
            }
            v315 = Gn.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(82092, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 82092, v105);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Gn.b(&0x24D4BA803A3D8);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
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
                            if (Gn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Gn.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Gn.b(v315);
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
                        if (Gn.f == 0) {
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
                        if (Gn.f == 0) {
                            // goto LABEL_289;
                        }
                        Gn.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(82093, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 82093, v172);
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
                        if (((int)(NativeSupport.raw(82094, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 82094, v197);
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
                        if (Gn.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Gn.f[0].getName();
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
                        if (Gn.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Gn.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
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
                                if (((int)(NativeSupport.raw(82095, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 82095, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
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
                        if (Gn.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Gn.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Gn.b(&0x24D4BA803A3D8);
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
            if (Gn.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef39202dc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 204) {
            if ((((int)v138) != 73) && (((int)v138) != 119)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 230) || (((int)v138) == 205)) {
            // label LABEL_11:
            if (Gn.class == 0) {
                // goto LABEL_22;
            }
            if (Gn.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Gn.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Gn.class, Gn.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Gn.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Gn.class, Gn.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Gn.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Gn.class, Gn.a, arg4);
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
                        case 73:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 230:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 205:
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
        if (Gn.class == 0) {
            // goto LABEL_22;
        }
        if (Gn.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Gn.class, Gn.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Gn.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Gn.class, Gn.f);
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
        if (Gn.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Gn.class, Gn.a, arg4);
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
                                if (v138 == 245) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 228) {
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
        if (((int)(NativeSupport.raw(82096, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 82096, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(82097, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 82097, v110);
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
        if (((int)(NativeSupport.raw(82098, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 82098, v113);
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

    // native EA: 0x46ef39204be0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Gn.a(arg0);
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

    // native EA: 0x46ef39205260  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Gn.class == 0) {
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
        if (Gn.class == 0) {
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
        if (((int)(NativeSupport.raw(82099, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 82099, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(82100, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 82100, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(82101, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 82101, v79);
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
            super.<init>(v86, Gn.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39206410  (()V)
    // lift confidence: low
    private static void _2e694b3f703fe4f7749dc3f64d3c3341() {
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
            int v120;
            int v122;
            int v124;
            long v126;
            int v127;
            long v129;
            int v130;
            long v132;
            int v133;
            long v135;
            int v136;
            int v138;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v157;
            int v158;
            long v165;
            long v170;
            long v172;
            long v176;
            long v177;
            long v179;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            int v200;
            long v209;
            long v216;
            long v217;
            long v218;
            long v219;
            long v235;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            int v271;
            Object[] v272 = new Object[2];
            Object[] v274 = new Object[2];
            Object[] v276 = new Object[4];
            Object[] v278 = new Object[4];
            Object[] v279 = new Object[21];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v216 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v216 == 0) {
            // goto LABEL_235;
        }
        v216 = v216.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.fg == 0) {
            // goto LABEL_4;
        }
        v216 = odd.fg(v216);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gn.class == 0) {
            // goto LABEL_4;
        }
        if (Gn.a == 0) {
            // goto LABEL_4;
        }
        Gn.a = v216;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v216 = 16;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v216 = new Object[(int)v216];
        if (v216 == 0) {
            // goto LABEL_4;
        }
        if (Gn.f == 0) {
            // goto LABEL_4;
        }
        Gn.f = v216;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v216 = 16;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v216 = new String[(int)v216];
        if (v216 == 0) {
            // goto LABEL_4;
        }
        if (Gn.g == 0) {
            // goto LABEL_4;
        }
        Gn.g = v216;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gn.a == 0) {
            // goto LABEL_4;
        }
        Gn.a();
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
        v218.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gn.class == 0) {
            // goto LABEL_4;
        }
        if (Gn.d == 0) {
            // goto LABEL_4;
        }
        Gn.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gn.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = Gn.a ^ 0x464A0495773D;
        if (((int)(NativeSupport.raw(82102, v242))) != 0) {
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
            v242 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v242);
            v31 = sub_46EF4360ED20(env, 82102, v51);
        }
        v216 = Cipher.getInstance(v31);
        v217 = (int)(((int)(v216 >>> 32)) >>> 32);
        v217 = 2;
        if (((int)(NativeSupport.raw(82103, v241))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v241 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v241);
            v36 = sub_46EF4360ED20(env, 82103, v54);
        }
        v218.m256i_i64[0] = v36;
        v218.m256i_i64[0] = SecretKeyFactory.getInstance(v218);
        v218.m256i_i32[2] = 8;
        v40 = new byte[8];
        v218.m256i_i64[1] = v40;
        if (v40 != 0) {
            v218.m256i_i64[2] = v40;
            v218.m256i_i32[6] = 0;
            v42 = HIBYTE(Gn.a);
            v219 = (int)(((int)(v42 >>> 32)) >>> 32);
            v219 = (byte)v42;
            if ((v218.m256i_i32[6] >= v40.length) || (v218.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v218.m256i_u32[6], 1, v219);
            do {
                v218.m256i_i64[2] = v218.m256i_i64[1];
                v218.m256i_i32[6] = 1;
                v219 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v218.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v218.m256i_i64[1].length;
                if ((v218.m256i_i32[6] >= v59) || (v218.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v219);
                if (0 >= 0xFF) {
                    v271 = *v218.m256i_i8;
                    *v218.m256i_i8 = v271;
                } else {
                    v56 = 0 + 1;
                }
                v218.m256i_i32[4] = ++v46;
                v218.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v218.m256i_i64[2] = new DESKeySpec();
            if (v218.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v218.m256i_u64[2]) = *(v218.m256i_u64[1]);
            v218.m256i_i64[1] = v218.m256i_i64[3];
            v218.m256i_i64[2] = v218.m256i_i64[3];
            v218.m256i_i64[3] = v218.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v218.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v218.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v218.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v218.m256i_i64[0] = v218.m256i_i64[0].generateSecret(v218.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v218.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v218.m256i_i64[2] = v66;
            v218.m256i_i32[6] = 8;
            v218.m256i_i64[3] = new byte[8];
            if (v218.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v218.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v218.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v216 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v216.init(v217);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v216 = 8;
            v71 = new long[8];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v216 = 0;
            if (((int)(NativeSupport.raw(82104, v240))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v240 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v240);
                v73 = sub_46EF4360ED20(env, 82104, v76);
            }
            v216 = sub_46EF4360F510(env, v73);
            v217 = 0;
            v218.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v216 = v73.substring(v217);
            if (((int)(NativeSupport.raw(82105, v239))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v84 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v239 = v84.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = NewGlobalRef(v239);
                v83 = sub_46EF4360ED20(env, 82105, v86);
            }
            if (v216 != 0) {
                v216 = v216.getBytes(v83);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v217 = 0;
                v218.m256i_i64[0] = v216;
                v218.m256i_i32[2] = 0;
                if (v216 != 0) {
                    if ((v218.m256i_i32[2] < v216.length) && (v218.m256i_i32[2] >= 0)) {
                        v90 = GetPrimitiveArrayCritical(v216, 0);
                        v218.m256i_i32[0] = *(v90 + v218.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v216, v90, 2);
                        v218.m256i_i64[0] = ((long)v218.m256i_u32[0]) << 56;
                        v218.m256i_i64[1] = v216;
                        v218.m256i_i32[4] = 1;
                        if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                            v92 = GetPrimitiveArrayCritical(v216, 0);
                            v218.m256i_i32[2] = *(v92 + v218.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v216, v92, 2);
                            v218.m256i_i64[2] = 2;
                            v218.m256i_i64[0] = ((long)v218.m256i_u8[8]) << 48;
                            v218.m256i_i64[1] = v216;
                            if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                                v94 = GetPrimitiveArrayCritical(v216, 0);
                                v218.m256i_i32[2] = *(v94 + v218.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v216, v94, 2);
                                v218.m256i_i64[2] = 3;
                                v218.m256i_i64[0] = ((long)v218.m256i_u8[8]) << 40;
                                v218.m256i_i64[1] = v216;
                                if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                                    v96 = GetPrimitiveArrayCritical(v216, 0);
                                    v218.m256i_i32[2] = *(v96 + v218.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v216, v96, 2);
                                    v218.m256i_i64[2] = 4;
                                    v218.m256i_i64[0] = ((long)v218.m256i_u8[8]) << 32;
                                    v218.m256i_i64[1] = v216;
                                    if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                                        v98 = GetPrimitiveArrayCritical(v216, 0);
                                        v218.m256i_i32[2] = *(v98 + v218.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v216, v98, 2);
                                        v218.m256i_i64[2] = 5;
                                        v218.m256i_i64[0] = (int)(v218.m256i_i32[2] << 24);
                                        v218.m256i_i64[1] = v216;
                                        if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                                            v100 = GetPrimitiveArrayCritical(v216, 0);
                                            v218.m256i_i32[2] = *(v100 + v218.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v216, v100, 2);
                                            v218.m256i_i64[2] = 6;
                                            v218.m256i_i64[0] = v218.m256i_u8[8] << 16;
                                            v218.m256i_i64[1] = v216;
                                            if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                                                v102 = GetPrimitiveArrayCritical(v216, 0);
                                                v218.m256i_i32[2] = *(v102 + v218.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v216, v102, 2);
                                                v218.m256i_i64[2] = 7;
                                                v218.m256i_i64[0] = (int)(v218.m256i_i16[4] << 8);
                                                v218.m256i_i64[1] = v216;
                                                if ((v218.m256i_i32[4] < v216.length) && (v218.m256i_i32[4] >= 0)) {
                                                    v104 = GetPrimitiveArrayCritical(v216, 0);
                                                    v218.m256i_i32[2] = *(v104 + v218.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v216, v104, 2);
                                                    v218.m256i_i64[0] = v218.m256i_u8[8];
                                                    v218.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v218.m256i_u64[1]) = *v218.m256i_i8;
                                                    v218.m256i_i64[0] = v218.m256i_i64[2];
                                                    v218.m256i_i32[2] = 8;
                                                    v106 = new byte[8];
                                                    v218.m256i_i64[1] = v106;
                                                    if (v106 != 0) {
                                                        v107 = 0 + 1;
                                                        while (1) {
                                                            v235 = v216;
                                                            v218.m256i_i64[2] = v106;
                                                            v218.m256i_i32[6] = 0;
                                                            v219 = (int)(SHIBYTE(v218.m256i_i64[1]));
                                                            v120 = jni_558(env);
                                                            if (v218.m256i_i32[6] >= v120) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v106, v218.m256i_u32[6], 1, v219, String.class);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 1;
                                                            v219 = (int)(SBYTE6(v218.m256i_i64[1]));
                                                            v122 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v219);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 2;
                                                            v219 = (int)(SBYTE5(v218.m256i_i64[1]));
                                                            v124 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v219);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 3;
                                                            v126 = (int)(v218.m256i_i64[1] >>> 32);
                                                            v126 = SBYTE4(v218.m256i_i64[1]);
                                                            v127 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v127) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v126);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 4;
                                                            v129 = v218.m256i_i64[1] >> 24;
                                                            v129 = SBYTE3(v218.m256i_i64[1]);
                                                            v130 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v130) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v129);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 5;
                                                            v132 = v218.m256i_i64[1] >> 16;
                                                            v132 = SBYTE2(v218.m256i_i64[1]);
                                                            v133 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v133) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v132);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 6;
                                                            v135 = v218.m256i_i64[1] >> 8;
                                                            v135 = SBYTE1(v218.m256i_i64[1]);
                                                            v136 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v136) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v135);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 7;
                                                            v219 = (int)(((int)(v218.m256i_i64[1] >>> 32)) >>> 32);
                                                            v219 = (byte)v218.m256i_i64[1];
                                                            v138 = v218.m256i_i64[1].length;
                                                            if ((v218.m256i_i32[6] >= v138) || (v218.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v218.m256i_i64[1], v218.m256i_u32[6], 1, v219);
                                                            v218.m256i_i64[1] = v216;
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v218.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218.m256i_i64[1] = v218.m256i_i64[1].doFinal(v218.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v218.m256i_i32[4] = 0;
                                                            if (v218.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v142 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[4] >= v142) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[2] = *(v143 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v143, 2);
                                                            v218.m256i_i64[1] = ((long)v218.m256i_u32[2]) << 56;
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v218.m256i_i32[6] = 1;
                                                            v144 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v145 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v145, 2);
                                                            v218.m256i_i64[3] = 2;
                                                            v218.m256i_i64[1] = ((long)v218.m256i_u8[16]) << 48;
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v146 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v147 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v147, 2);
                                                            v218.m256i_i64[3] = 3;
                                                            v218.m256i_i64[1] = ((long)v218.m256i_u8[16]) << 40;
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v148 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v149 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v149, 2);
                                                            v218.m256i_i64[3] = 4;
                                                            v218.m256i_i64[1] = ((long)v218.m256i_u8[16]) << 32;
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v150 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v151 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v151, 2);
                                                            v218.m256i_i64[3] = 5;
                                                            v218.m256i_i64[1] = (int)(v218.m256i_i32[4] << 24);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v152 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v153 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v153, 2);
                                                            v218.m256i_i64[3] = 6;
                                                            v218.m256i_i64[1] = v218.m256i_u8[16] << 16;
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v154 = v218.m256i_i64[1].length;
                                                            if (v218.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v155 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v155, 2);
                                                            v218.m256i_i64[3] = 7;
                                                            v218.m256i_i64[1] = (int)(v218.m256i_i16[8] << 8);
                                                            v218.m256i_i64[2] = v218.m256i_i64[1];
                                                            v156 = v218.m256i_i64[1].length;
                                                            if ((v218.m256i_i32[6] >= v156) || (v218.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v218.m256i_i64[1], 0);
                                                            v218.m256i_i32[4] = *(v157 + v218.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v218.m256i_i64[1], v157, 2);
                                                            v218.m256i_i64[3] = 255;
                                                            v218.m256i_i64[1] = v218.m256i_u8[16];
                                                            *(v218.m256i_u64[1]) = *v218.m256i_i8;
                                                            v218.m256i_i64[0] = v218.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v158 = v56 + 1;
                                                            }
                                                            if (v218.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v217) >= v71.length) || (((int)v217) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v217, 1, v218.m256i_i64[0], Cipher.class);
                                                                v216 = 8;
                                                                v217 = v235;
                                                                if (8 < ((int)v235)) {
                                                                    if (v158 == 255) {
                                                                    } else {
                                                                        v56 = v158 + 1;
                                                                    }
                                                                    v217 = 8;
                                                                    v200 = 8 + 8;
                                                                    v218.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(82106, v238))) != 0) {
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
                                                                    v238 = v170.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v172 = NewGlobalRef(v238);
                                                                    v165 = sub_46EF4360ED20(env, 82106, v172);
                                                                }
                                                                v216 = sub_46EF4360F510(env, v165);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v216 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v165) >= v216.length) || (((int)v165) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v165, 1, v218.m256i_i64[0], String.class);
                                                                v216 = 8;
                                                                v217 = v235;
                                                                if (8 >= ((int)v235)) {
                                                                    Gn.b = v71;
                                                                    v209 = new ConcurrentHashMap();
                                                                    if (v209 != 0) {
                                                                        if (v209 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        Gn.c = v209;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v158 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v158;
                                                            }
                                                            // label LABEL_187:
                                                            v217 = 8;
                                                            v114 = 8 + 8;
                                                            v218.m256i_i32[0] = v114;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v165 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v216 = v165.substring(v217);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(82107, v237))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v177 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v237 = v177.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v179 = NewGlobalRef(v237);
                                                                v176 = sub_46EF4360ED20(env, 82107, v179);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v216 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v216 = v216.getBytes(v176);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v217 = v107;
                                                            v218.m256i_i64[0] = v216;
                                                            v218.m256i_i32[2] = 0;
                                                            if (v216 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v218.m256i_i32[2] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v182 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[0] = *(v182 + v218.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v216, v182, 2);
                                                            v218.m256i_i64[0] = ((long)v218.m256i_u32[0]) << 56;
                                                            v218.m256i_i64[1] = v216;
                                                            v218.m256i_i32[4] = 1;
                                                            if (v218.m256i_i32[4] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v184 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v184 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v184, 2);
                                                            v218.m256i_i64[2] = 2;
                                                            v218.m256i_i64[0] = ((long)v218.m256i_u8[8]) << 48;
                                                            v218.m256i_i64[1] = v216;
                                                            if (v218.m256i_i32[4] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v186 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v186 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v186, 2);
                                                            v218.m256i_i64[2] = 3;
                                                            v218.m256i_i64[0] = ((long)v218.m256i_u8[8]) << 40;
                                                            v218.m256i_i64[1] = v216;
                                                            if (v218.m256i_i32[4] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v188 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v188 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v188, 2);
                                                            v218.m256i_i64[2] = 4;
                                                            v218.m256i_i64[0] = ((long)v218.m256i_u8[8]) << 32;
                                                            v218.m256i_i64[1] = v216;
                                                            if (v218.m256i_i32[4] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v190 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v190 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v190, 2);
                                                            v218.m256i_i64[2] = 5;
                                                            v218.m256i_i64[0] = (int)(v218.m256i_i32[2] << 24);
                                                            v218.m256i_i64[1] = v216;
                                                            if (v218.m256i_i32[4] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v192 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v192 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v192, 2);
                                                            v218.m256i_i64[2] = 6;
                                                            v218.m256i_i64[0] = v218.m256i_u8[8] << 16;
                                                            v218.m256i_i64[1] = v216;
                                                            if (v218.m256i_i32[4] >= v216.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v218.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v194 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v194 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v194, 2);
                                                            v218.m256i_i64[2] = 7;
                                                            v218.m256i_i64[0] = (int)(v218.m256i_i16[4] << 8);
                                                            v218.m256i_i64[1] = v216;
                                                            if ((v218.m256i_i32[4] >= v216.length) || (v218.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v196 = GetPrimitiveArrayCritical(v216, 0);
                                                            v218.m256i_i32[2] = *(v196 + v218.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216, v196, 2);
                                                            *v218.m256i_i8 = v218.m256i_u8[8] | ((int)v218.m256i_u64[0]);
                                                            *(v218.m256i_u64[1]) = *v218.m256i_i8;
                                                            v218.m256i_i64[0] = v218.m256i_i64[2];
                                                            v218.m256i_i32[2] = 8;
                                                            v218.m256i_i64[1] = new byte[8];
                                                            v107 = v107 + 1;
                                                            if (v218.m256i_i64[1] == 0) {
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
