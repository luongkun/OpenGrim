package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Nr
public class Nr {

    private static i9 j; // La/i9;
    private List b; // Ljava/util/List;
    private wg G; // La/wg;
    private boolean i; // Z
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public Nr() {
        // non-native constructor; body in original jar
    }

     void b(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

     void r(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3d45c6e0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void A(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v26;
            long v30;
            int v32;
            long v40;
            long v42;
            long v48;
            long v57;
            long v65;
            long v67;
            long v73;
            Object[] v78 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_40;
        }
        if (arg0.length <= 0) {
            // goto LABEL_40;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_40:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_42;
        }
        arg0[0].longValue();
        if (self == 0) {
        }
        if (self.b != 0) {
            self.b.clear();
            if (((int)(NativeSupport.raw(72996, stack))) == 0) {
                v40 = Object.lookup();
                return;
                v42 = new Class[3];
                v42[0] = MethodHandles.Lookup.class;
                v42[1] = String.class;
                v42[2] = MethodType.class;
                v48 = MethodType.methodType();
                return;
                v40.findStatic();
                v57 = new Class[2];
                v57[0] = Integer.TYPE;
                v57[1] = Long.TYPE;
                v65 = MethodType.methodType();
                v67 = new Object[3];
                v67[0] = v40;
                v67[1] = aWd;
                v67[2] = v65;
                v73 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[2];
            v22 = Integer.valueOf();
            v18[0] = v22;
            v26 = Long.valueOf();
            v18[1] = v26;
            v30 = InternalUtil.invokeSpread();
            v32 = v30.intValue();
            self.i = v32;
        } else {
            // label LABEL_42:
        }
    }

    private static boolean v(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3d459c10  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double l(Object[] arg0) {
            byte v12;
            byte v17;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v40;
            long v41;
            long v45;
            long v48;
            long v54;
            long v55;
            long v59;
            long v62;
            long v68;
            long v70;
            long v71;
            long v76;
            long v77;
            long v81;
            long v86;
            long v89;
            long v94;
            long v101;
            long v104;
            long v113;
            long v115;
            long v121;
            long v124;
            long v127;
            long v132;
            long v138;
            long v141;
            long v150;
            long v152;
            long v156;
            long v159;
            long v162;
            long v167;
            long v173;
            long v176;
            long v184;
            long v186;
            long v190;
            long v193;
            long v196;
            long v208;
            long v210;
            long v215;
            long v223;
            long v225;
            long v229;
            long v239;
            long v240;
            long v241;
            long v242;
            long v245;

        if (arg0 == 0) {
            // goto LABEL_74;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_75;
        }
        if ((arg0[0] instanceof mz) == 0) {
            // label LABEL_8:
            // goto LABEL_75;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // label LABEL_78:
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_74:
            // label LABEL_75:
            return 0.0;
        }
        arg0[1].longValue();
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v17 = arg0[2] instanceof wX;
        if (v17 == 0) {
            // goto LABEL_78;
        }
        if (((int)(NativeSupport.raw(72995, v240))) == 0) {
            v242 = Object.lookup();
            return 0.0;
            v86 = new Class[3];
            v89 = env;
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v86[1] = String.class;
            v86[2] = MethodType.class;
            v94 = MethodType.methodType();
            v242.findStatic();
            v101 = new Class[3];
            v104 = env;
            NativeSupport.raw(a1, v101, 0, Object.class);
            v101[1] = Long.TYPE;
            v101[2] = Long.TYPE;
            v113 = MethodType.methodType();
            v115 = new Object[3];
            v115[0] = v242;
            v115[1] = "\u00c1";
            v115[2] = v113;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v121 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 72995, v121);
        }
        v22 = new Object[3];
        v22[0] = arg0[2];
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        v32.intValue();
        if (((int)(NativeSupport.raw(72997, v240))) == 0) {
            v242 = Object.lookup();
            return 0.0;
            v124 = new Class[3];
            v127 = env;
            NativeSupport.raw(a1, v124, 0, MethodHandles.Lookup.class);
            v124[1] = String.class;
            v124[2] = MethodType.class;
            v132 = MethodType.methodType();
            return 0.0;
            v241 = v242.findStatic();
            v138 = new Class[3];
            v141 = env;
            NativeSupport.raw(a1, v138, 0, Object.class);
            v138[1] = Long.TYPE;
            v138[2] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v242;
            v152[1] = "\u00c1";
            v152[2] = v150;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 72997, v156);
        }
        v35 = new Object[3];
        v35[0] = arg0[2];
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        v45.intValue();
        if (((int)(NativeSupport.raw(72998, v240))) == 0) {
            v242 = Object.lookup();
            v159 = new Class[3];
            v162 = env;
            NativeSupport.raw(a1, v159, 0, MethodHandles.Lookup.class);
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v167 = MethodType.methodType();
            v241 = v242.findStatic();
            v173 = new Class[3];
            v176 = env;
            NativeSupport.raw(a1, v173, 0, Object.class);
            v173[1] = Long.TYPE;
            v173[2] = Long.TYPE;
            v184 = MethodType.methodType();
            v186 = new Object[3];
            v186[0] = v242;
            v186[1] = "\u00c1";
            v186[2] = v184;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v190 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 72998, v190);
        }
        v48 = new Object[3];
        v48[0] = arg0[2];
        v54 = Long.valueOf();
        v48[1] = v54;
        v55 = Long.valueOf();
        v48[2] = v55;
        v59 = InternalUtil.invokeSpread();
        v59.intValue();
        if (((int)(NativeSupport.raw(72999, v240))) == 0) {
            v242 = Object.lookup();
            v193 = new Class[3];
            v196 = env;
            NativeSupport.raw(a1, v193, 0, MethodHandles.Lookup.class);
            v193[1] = String.class;
            v193[2] = MethodType.class;
            v239 = MethodType.methodType();
            v241 = v242.findStatic();
            v208 = env;
            v245 = NativeSupport.raw(a1, Double.class);
            v210 = new Class[6];
            v210[0] = Object.class;
            v210[1] = Double.TYPE;
            v210[2] = Double.TYPE;
            v215 = env;
            NativeSupport.raw(a1, v210, 3, Double.TYPE);
            v210[4] = Long.TYPE;
            v210[5] = Long.TYPE;
            v223 = MethodType.methodType();
            v225 = new Object[3];
            v225[0] = v242;
            v225[1] = "\u00c1";
            v225[2] = v223;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v229 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 72999, v229);
        }
        v62 = new Object[6];
        v62[0] = arg0[0];
        v68 = Double.valueOf();
        v62[1] = v68;
        v70 = Double.valueOf();
        v62[2] = v70;
        v71 = Double.valueOf();
        v62[3] = v71;
        v76 = Long.valueOf();
        v62[4] = v76;
        v77 = Long.valueOf();
        v62[5] = v77;
        v81 = InternalUtil.invokeSpread();
        v81.doubleValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d45d4d0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d45d4e0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4470;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Nr.d == 0) {
            // goto LABEL_206;
        }
        v158 = Nr.d.get(v9);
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
        if (Nr.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Nr.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Nr.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Nr.c, v40, 2);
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
        if (Nr.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Nr.e.get(v158);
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
            if (((int)(NativeSupport.raw(73001, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 73001, v119);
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
            if (((int)(NativeSupport.raw(73004, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 73004, v125);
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
                        if (((int)(NativeSupport.raw(73015, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x72004E002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 73015, v155);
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
            if (Nr.class == 0) {
                // goto LABEL_185;
            }
            if (Nr.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Nr.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Nr.class, Nr.e);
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
        if (Nr.d == 0) {
            // goto LABEL_206;
        }
        v158 = Nr.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3d45f920  ((IJIIJ)I)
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

    // native EA: 0x46ef3d45fa20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Nr.a(v73);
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

    // native EA: 0x46ef3d460620  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Nr.class == 0) {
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
        if (((int)(NativeSupport.raw(73000, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 73000, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(73002, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 73002, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(73003, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 73003, v86);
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

    // native EA: 0x46ef3d461890  ((JJ)I)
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
        if (Nr.class == 0) {
            // goto LABEL_138;
        }
        if (Nr.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Nr.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Nr.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Nr.g[0] != 0) {
            // goto LABEL_7;
        }
        if (Nr.class == 0) {
            // goto LABEL_138;
        }
        if (Nr.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Nr.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Nr.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Nr.f[0] != 0) && ((Nr.f[0] instanceof String) != 0)) {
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
                    v62 = ((-12) + ((v5 >> 35) & 0x7F)) + ((((-12) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Nr.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Nr.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Nr.f[0].toCharArray();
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
                        if (Nr.class == 0) {
                            break;
                        }
                        if (Nr.g == 0) {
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
                        if (Nr.g == 0) {
                            // goto LABEL_135;
                        }
                        Nr.g[(int)v6] = v50;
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

    // native EA: 0x46ef3d462750  (()V)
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
            Object[] v322 = new Object[4];
            Object[] v325 = new Object[4];
            Object[] v328 = new Object[4];
            Object[] v330 = new Object[4];
            Object[] v332 = new Object[5];
            Object[] v335 = new Object[5];
            Object[] v338 = new Object[5];
            Object[] v341 = new Object[5];
            Object[] v344 = new Object[5];
            Object[] v347 = new Object[5];
            Object[] v350 = new Object[8];
            Object[] v353 = new Object[8];
            Object[] v356 = new Object[8];
            Object[] v359 = new Object[8];
            Object[] v362 = new Object[4];
            Object[] v363 = new Object[4];
            Object[] v364 = new Object[8];
            Object[] v366 = new Object[8];
            Object[] v368 = new Object[6];
            Object[] v369 = new Object[6];
            Object[] v370 = new Object[6];
            Object[] v371 = new Object[6];
            Object[] v372 = new Object[6];
            Object[] v373 = new Object[6];
            Object[] v374 = new Object[6];
            Object[] v375 = new Object[6];
            Object[] v376 = new Object[6];
            Object[] v377 = new Object[11];
            Object[] v379 = new Object[14];
            Object[] v381 = new Object[14];

        if (((int)(NativeSupport.raw(73005, v257))) != 0) {
            if (Nr.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x3400620079004B);
            v257 = v35.intern();
            v37 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(env, 73005, v37);
            if (Nr.f != 0) {
                // label LABEL_7:
                Nr.f[0] = v257;
                if (((int)(NativeSupport.raw(73006, v256))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x2004A005F0008);
                    v256 = v39.intern();
                    v41 = NewGlobalRef(v256);
                    v256 = sub_46EF4360ED20(env, 73006, v41);
                }
                Nr.f[1] = v256;
                if (((int)(NativeSupport.raw(73007, v255))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x70004A0019005A);
                    v255 = v42.intern();
                    v44 = NewGlobalRef(v255);
                    v255 = sub_46EF4360ED20(env, 73007, v44);
                }
                Nr.f[2] = v255;
                if (((int)(NativeSupport.raw(73008, v254))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x4500370000007B);
                    v254 = v45.intern();
                    v47 = NewGlobalRef(v254);
                    v254 = sub_46EF4360ED20(env, 73008, v47);
                }
                Nr.f[3] = v254;
                if (((int)(NativeSupport.raw(73009, v253))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x5D003B00190069);
                    v253 = v48.intern();
                    v50 = NewGlobalRef(v253);
                    v253 = sub_46EF4360ED20(env, 73009, v50);
                }
                Nr.f[4] = v253;
                if (((int)(NativeSupport.raw(73010, v252))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x25000D00590057);
                    v252 = v51.intern();
                    v53 = NewGlobalRef(v252);
                    v252 = sub_46EF4360ED20(env, 73010, v53);
                }
                Nr.f[5] = v252;
                if (((int)(NativeSupport.raw(73011, v251))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x1D007C0042000A);
                    v251 = v54.intern();
                    v56 = NewGlobalRef(v251);
                    v251 = sub_46EF4360ED20(env, 73011, v56);
                }
                Nr.f[6] = v251;
                if (((int)(NativeSupport.raw(73012, v250))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x5F006000090050);
                    v250 = v57.intern();
                    v59 = NewGlobalRef(v250);
                    v250 = sub_46EF4360ED20(env, 73012, v59);
                }
                Nr.f[7] = v250;
                if (((int)(NativeSupport.raw(73013, v249))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x400003000F0024);
                    v249 = v60.intern();
                    v62 = NewGlobalRef(v249);
                    v249 = sub_46EF4360ED20(env, 73013, v62);
                }
                Nr.f[8] = v249;
                if (((int)(NativeSupport.raw(73014, v248))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x42007C00260070);
                    v248 = v63.intern();
                    v65 = NewGlobalRef(v248);
                    v248 = sub_46EF4360ED20(env, 73014, v65);
                }
                Nr.f[9] = v248;
                if (((int)(NativeSupport.raw(73016, v247))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x420041001D0050);
                    v247 = v66.intern();
                    v68 = NewGlobalRef(v247);
                    v247 = sub_46EF4360ED20(env, 73016, v68);
                }
                Nr.f[10] = v247;
                Nr.f[11] = Double.TYPE;
                if (((int)(NativeSupport.raw(73017, v246))) != 0) {
                    if (Nr.g != 0) {
                        // goto LABEL_47;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v246 = v69.intern();
                    v71 = NewGlobalRef(v246);
                    v246 = sub_46EF4360ED20(env, 73017, v71);
                    if (Nr.g != 0) {
                        // label LABEL_47:
                        Nr.g[11] = v246;
                        if (((int)(NativeSupport.raw(73018, v245))) != 0) {
                        } else {
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x550026007A003B);
                            v245 = v72.intern();
                            v74 = NewGlobalRef(v245);
                            v245 = sub_46EF4360ED20(env, 73018, v74);
                        }
                        Nr.f[12] = v245;
                        if (((int)(NativeSupport.raw(73019, v244))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v75 = NativeSupport.newString(stack);
                            v244 = v75.intern();
                            v77 = NewGlobalRef(v244);
                            v244 = sub_46EF4360ED20(env, 73019, v77);
                        }
                        Nr.f[13] = v244;
                        Nr.f[14] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(73020, v243))) != 0) {
                            if (Nr.g != 0) {
                                // label LABEL_63:
                                Nr.g[14] = v243;
                                if (((int)(NativeSupport.raw(73021, v242))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x72007A0020007C);
                                    v242 = v81.intern();
                                    v83 = NewGlobalRef(v242);
                                    v242 = sub_46EF4360ED20(env, 73021, v83);
                                }
                                Nr.f[15] = v242;
                                Nr.f[16] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(73022, v241))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v92 = NativeSupport.newString(stack);
                                    v241 = v92.intern();
                                    v94 = NewGlobalRef(v241);
                                    v241 = sub_46EF4360ED20(env, 73022, v94);
                                }
                                if (Nr.g != 0) {
                                    Nr.g[16] = v241;
                                    if (((int)(NativeSupport.raw(73023, v240))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x52006300630067);
                                        v240 = v96.intern();
                                        v98 = NewGlobalRef(v240);
                                        v240 = sub_46EF4360ED20(env, 73023, v98);
                                    }
                                    Nr.f[17] = v240;
                                    if (((int)(NativeSupport.raw(73024, v239))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x40005E00250015);
                                        v239 = v100.intern();
                                        v102 = NewGlobalRef(v239);
                                        v239 = sub_46EF4360ED20(env, 73024, v102);
                                    }
                                    Nr.f[18] = v239;
                                    if (((int)(NativeSupport.raw(73025, v238))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(stack);
                                        v238 = v104.intern();
                                        v106 = NewGlobalRef(v238);
                                        v238 = sub_46EF4360ED20(env, 73025, v106);
                                    }
                                    Nr.f[19] = v238;
                                    if (((int)(NativeSupport.raw(73027, v237))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x160049003A005F);
                                        v237 = v108.intern();
                                        v110 = NewGlobalRef(v237);
                                        v237 = sub_46EF4360ED20(env, 73027, v110);
                                    }
                                    Nr.f[20] = v237;
                                    if (((int)(NativeSupport.raw(73028, v236))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(stack);
                                        v236 = v112.intern();
                                        v114 = NewGlobalRef(v236);
                                        v236 = sub_46EF4360ED20(env, 73028, v114);
                                    }
                                    Nr.f[21] = v236;
                                    if (((int)(NativeSupport.raw(73029, v235))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        v235 = v116.intern();
                                        v118 = NewGlobalRef(v235);
                                        v235 = sub_46EF4360ED20(env, 73029, v118);
                                    }
                                    Nr.f[22] = v235;
                                    if (((int)(NativeSupport.raw(73031, v234))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v234 = v120.intern();
                                        v122 = NewGlobalRef(v234);
                                        v234 = sub_46EF4360ED20(env, 73031, v122);
                                    }
                                    Nr.f[23] = v234;
                                    if (((int)(NativeSupport.raw(73032, v233))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v233 = v124.intern();
                                        v126 = NewGlobalRef(v233);
                                        v233 = sub_46EF4360ED20(env, 73032, v126);
                                    }
                                    Nr.f[24] = v233;
                                    if (((int)(NativeSupport.raw(73034, v232))) != 0) {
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
                                        v232 = v128.intern();
                                        v130 = NewGlobalRef(v232);
                                        v232 = sub_46EF4360ED20(env, 73034, v130);
                                    }
                                    Nr.f[25] = v232;
                                    if (((int)(NativeSupport.raw(73035, v231))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v231 = v132.intern();
                                        v134 = NewGlobalRef(v231);
                                        v231 = sub_46EF4360ED20(env, 73035, v134);
                                    }
                                    Nr.f[26] = v231;
                                    if (((int)(NativeSupport.raw(73037, v230))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v230 = v136.intern();
                                        v138 = NewGlobalRef(v230);
                                        v230 = sub_46EF4360ED20(env, 73037, v138);
                                    }
                                    Nr.f[27] = v230;
                                    if (((int)(NativeSupport.raw(73039, v229))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v229 = v140.intern();
                                        v142 = NewGlobalRef(v229);
                                        v229 = sub_46EF4360ED20(env, 73039, v142);
                                    }
                                    Nr.f[28] = v229;
                                    if (((int)(NativeSupport.raw(73040, v228))) != 0) {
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
                                        v228 = v144.intern();
                                        v146 = NewGlobalRef(v228);
                                        v228 = sub_46EF4360ED20(env, 73040, v146);
                                    }
                                    Nr.f[29] = v228;
                                    if (((int)(NativeSupport.raw(73042, v227))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v227 = v148.intern();
                                        v150 = NewGlobalRef(v227);
                                        v227 = sub_46EF4360ED20(env, 73042, v150);
                                    }
                                    Nr.f[30] = v227;
                                    if (((int)(NativeSupport.raw(73049, v226))) != 0) {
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
                                        v152 = NativeSupport.newString(stack);
                                        v226 = v152.intern();
                                        v154 = NewGlobalRef(v226);
                                        v226 = sub_46EF4360ED20(env, 73049, v154);
                                    }
                                    Nr.f[31] = v226;
                                    if (((int)(NativeSupport.raw(73051, v225))) != 0) {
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
                                        v156 = NativeSupport.newString(stack);
                                        v225 = v156.intern();
                                        v158 = NewGlobalRef(v225);
                                        v225 = sub_46EF4360ED20(env, 73051, v158);
                                    }
                                    Nr.f[32] = v225;
                                    if (((int)(NativeSupport.raw(73052, v224))) != 0) {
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
                                        v160 = NativeSupport.newString(stack);
                                        v224 = v160.intern();
                                        v162 = NewGlobalRef(v224);
                                        v224 = sub_46EF4360ED20(env, 73052, v162);
                                    }
                                    Nr.f[33] = v224;
                                    if (((int)(NativeSupport.raw(73055, v223))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v223 = v164.intern();
                                        v166 = NewGlobalRef(v223);
                                        v223 = sub_46EF4360ED20(env, 73055, v166);
                                    }
                                    Nr.f[34] = v223;
                                    if (((int)(NativeSupport.raw(73058, v222))) != 0) {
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
                                        v168 = NativeSupport.newString(stack);
                                        v222 = v168.intern();
                                        v170 = NewGlobalRef(v222);
                                        v222 = sub_46EF4360ED20(env, 73058, v170);
                                    }
                                    Nr.f[35] = v222;
                                    if (((int)(NativeSupport.raw(73061, v221))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v221 = v172.intern();
                                        v174 = NewGlobalRef(v221);
                                        v221 = sub_46EF4360ED20(env, 73061, v174);
                                    }
                                    Nr.f[36] = v221;
                                    if (((int)(NativeSupport.raw(73064, v220))) != 0) {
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
                                        v220 = v176.intern();
                                        v178 = NewGlobalRef(v220);
                                        v220 = sub_46EF4360ED20(env, 73064, v178);
                                    }
                                    Nr.f[37] = v220;
                                    if (((int)(NativeSupport.raw(73066, v219))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v180 = NativeSupport.newString(stack);
                                        v219 = v180.intern();
                                        v182 = NewGlobalRef(v219);
                                        v219 = sub_46EF4360ED20(env, 73066, v182);
                                    }
                                    Nr.f[38] = v219;
                                    if (((int)(NativeSupport.raw(73068, v218))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v184 = NativeSupport.newString(stack);
                                        v218 = v184.intern();
                                        v186 = NewGlobalRef(v218);
                                        v218 = sub_46EF4360ED20(env, 73068, v186);
                                    }
                                    Nr.f[39] = v218;
                                    if (((int)(NativeSupport.raw(73069, v217))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v188 = NativeSupport.newString(stack);
                                        v217 = v188.intern();
                                        v190 = NewGlobalRef(v217);
                                        v217 = sub_46EF4360ED20(env, 73069, v190);
                                    }
                                    Nr.f[40] = v217;
                                    if (((int)(NativeSupport.raw(73070, v216))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v192 = NativeSupport.newString(stack);
                                        v216 = v192.intern();
                                        v194 = NewGlobalRef(v216);
                                        v216 = sub_46EF4360ED20(env, 73070, v194);
                                    }
                                    Nr.f[41] = v216;
                                    if (((int)(NativeSupport.raw(73071, v215))) != 0) {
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
                                        v196 = NativeSupport.newString(stack);
                                        v215 = v196.intern();
                                        v198 = NewGlobalRef(v215);
                                        v215 = sub_46EF4360ED20(env, 73071, v198);
                                    }
                                    Nr.f[42] = v215;
                                    if (((int)(NativeSupport.raw(73073, v214))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v200 = NativeSupport.newString(stack);
                                        v214 = v200.intern();
                                        v202 = NewGlobalRef(v214);
                                        v214 = sub_46EF4360ED20(env, 73073, v202);
                                    }
                                    Nr.f[43] = v214;
                                    if (((int)(NativeSupport.raw(73075, v213))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v204 = NativeSupport.newString(stack);
                                        v213 = v204.intern();
                                        v206 = NewGlobalRef(v213);
                                        v213 = sub_46EF4360ED20(env, 73075, v206);
                                    }
                                    Nr.f[44] = v213;
                                    if (((int)(NativeSupport.raw(73076, v212))) != 0) {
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
                                        v208 = NativeSupport.newString(stack);
                                        v212 = v208.intern();
                                        v210 = NewGlobalRef(v212);
                                        v212 = sub_46EF4360ED20(env, 73076, v210);
                                    }
                                    Nr.f[45] = v212;
                                    return;
                                }
                                // label LABEL_154:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v78 = NativeSupport.newString(stack);
                            v243 = v78.intern();
                            v80 = NewGlobalRef(v243);
                            v243 = sub_46EF4360ED20(env, 73020, v80);
                            if (Nr.g != 0) {
                                // goto LABEL_63;
                            }
                        }
                        // goto LABEL_154;
                    }
                }
                // goto LABEL_154;
            }
        }
        // goto LABEL_154;
    }

    private static Class b(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3d4674c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    private static Field b(Class arg0, String arg1, Class arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3d467940  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Nr.class == 0) {
            // goto LABEL_4;
        }
        if (Nr.a == 0) {
            // goto LABEL_4;
        }
        v150 = Nr.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nr.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Nr.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Nr.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Nr.f[0] != 0) {
            v16 = Nr.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Nr.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Nr.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Nr.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Nr.g[0] != 0) {
                        v150 = Nr.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Nr.g[0] != 0) {
                            v150 = Nr.g[0].substring(v151);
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
                            if (Nr.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Nr.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Nr.b(v150);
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
                            if (Nr.g[0] != 0) {
                                v150 = Nr.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Nr.g[0] != 0) {
                                    v150 = Nr.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Nr.g[0] != 0) {
                                        v150 = Nr.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Nr.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Nr.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Nr.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Nr.f == 0) {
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
                                                if (Nr.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Nr.f[(int)v151] = v124;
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
                                                        if (Nr.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Nr.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Nr.b(v150);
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
                                            if (Nr.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Nr.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(73026, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 73026, v94);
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
                                                if (((int)(NativeSupport.raw(73030, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 73030, v148);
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
                                            if (Nr.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Nr.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Nr.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Nr.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Nr.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Nr.b(&0x55803B94439DB);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Nr.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Nr.class == 0) {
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
        v108 = Nr.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Nr.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Nr.f[0].getKey();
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

    // native EA: 0x46ef3d469920  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3d46a0a0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Nr.class == 0) {
            // goto LABEL_4;
        }
        if (Nr.a == 0) {
            // goto LABEL_4;
        }
        v315 = Nr.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nr.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Nr.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Nr.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Nr.f[0] == 0) || (v16 = Nr.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Nr.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Nr.f[0] != 0) {
                v315 = Nr.f[0].getKey();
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
        if (Nr.class == 0) {
            // goto LABEL_4;
        }
        if (Nr.b == 0) {
            // goto LABEL_4;
        }
        v315 = Nr.b(v315);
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
                if (Nr.class == 0) {
                    // goto LABEL_4;
                }
                if (Nr.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Nr.b(v315);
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
        if (Nr.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Nr.a == 0) {
                // goto LABEL_4;
            }
            v315 = Nr.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(73033, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 73033, v105);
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
                v315 = Nr.b(&0x55803B94439DB);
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
                            if (Nr.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Nr.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Nr.b(v315);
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
                        if (Nr.f == 0) {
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
                        if (Nr.f == 0) {
                            // goto LABEL_289;
                        }
                        Nr.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(73036, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 73036, v172);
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
                        if (((int)(NativeSupport.raw(73038, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 73038, v197);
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
                        if (Nr.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Nr.f[0].getName();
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
                        if (Nr.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Nr.f[0].getName();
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
                                if (((int)(NativeSupport.raw(73041, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 73041, v223);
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
                        if (Nr.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Nr.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Nr.b(&0x55803B94439DB);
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
            if (Nr.class == 0) {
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

    // native EA: 0x46ef3d46d5c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 87)) > 0x18) || (, !(_bittest(&25165825, (int)(v139 - 87))))) {
            if (((int)v139) != 199) {
                if (Nr.class == 0) {
                    // goto LABEL_19;
                }
                if (Nr.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Nr.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Nr.class, Nr.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Nr.f == 0) {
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
                v139 = NativeSupport.raw(a1, Nr.class, Nr.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Nr.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Nr.class, Nr.a, arg4);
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
                                    if (v139 == 86) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 193) {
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
        if (Nr.class == 0) {
            // goto LABEL_19;
        }
        if (Nr.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Nr.class, Nr.c, arg4);
        v20 = env;
        if (Nr.f == 0) {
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
        v139 = NativeSupport.raw(a1, Nr.class, Nr.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Nr.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Nr.class, Nr.a, arg4);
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
                            case 'W':
                                // [stmt char_literal] 'W'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'o':
                                // [stmt char_literal] 'o'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'n':
                                // [stmt char_literal] 'n'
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
        if (((int)(NativeSupport.raw(73043, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 73043, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(73045, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 73045, v111);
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
        if (((int)(NativeSupport.raw(73047, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 73047, v114);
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

    // native EA: 0x46ef3d46f3d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Nr.a(arg0);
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

    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3d46fa50  (()V)
    // lift confidence: low
    private static void _2a3063135a39efd0048d579460e445bf() {
            long v24;
            long v29;
            long v34;
            long v38;
            long v40;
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
            int v108;
            int v110;
            long v112;
            int v113;
            long v115;
            int v116;
            long v118;
            int v119;
            long v121;
            int v122;
            int v124;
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
            long v143;
            int v144;
            int v152;
            int v154;
            long v163;
            long v169;
            long v171;
            long v178;
            long v183;
            long v191;
            long v193;
            long v199;
            long v201;
            long v206;
            long v207;
            long v211;
            long v213;
            long v215;
            long v222;
            long v227;
            long v236;
            long v238;
            long v242;
            long v244;
            long v249;
            long v250;
            long v254;
            long v256;
            long v258;
            long v265;
            long v270;
            long v278;
            long v280;
            long v284;
            long v286;
            long v291;
            long v292;
            long v296;
            long v298;
            long v300;
            long v307;
            long v312;
            long v322;
            long v324;
            long v328;
            long v330;
            long v335;
            long v336;
            long v340;
            long v353;
            long v354;
            long v355;
            long v356;
            long v359;
            long v371;
            long v372;
            long v375;
            long v376;
            long v377;
            long v378;
            int v400;
            Object[] v401 = new Object[2];
            Object[] v403 = new Object[4];
            Object[] v405 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v353 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v353 == 0) {
            // goto LABEL_335;
        }
        v353 = v353.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.il == 0) {
            // goto LABEL_4;
        }
        v353 = odd.il(v353);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nr.class == 0) {
            // goto LABEL_4;
        }
        if (Nr.a == 0) {
            // goto LABEL_4;
        }
        Nr.a = v353;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v372 = Nr.a ^ 0x54C2D4BAAB50;
        v353 = (int)(((Nr.a ^ 0x54C2D4BAAB50) >> 32) >>> 32);
        v353 = 46;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v353 = new Object[(int)v353];
        if (v353 == 0) {
            // goto LABEL_4;
        }
        if (Nr.f == 0) {
            // goto LABEL_4;
        }
        Nr.f = v353;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v353 = 46;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v353 = new String[(int)v353];
        if (v353 == 0) {
            // goto LABEL_4;
        }
        if (Nr.g == 0) {
            // goto LABEL_4;
        }
        Nr.g = v353;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nr.a == 0) {
            // goto LABEL_4;
        }
        Nr.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v24 = new HashMap();
        if (v24 == 0) {
            // goto LABEL_4;
        }
        v355.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v24 == 0) {
            // goto LABEL_335;
        }
        super.<init>(v355);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nr.class == 0) {
            // goto LABEL_4;
        }
        if (Nr.e == 0) {
            // goto LABEL_4;
        }
        Nr.e = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(73044, v378))) != 0) {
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
            v378 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v378);
            v29 = sub_46EF4360ED20(env, 73044, v49);
        }
        v353 = Cipher.getInstance(v29);
        v354 = (int)(((int)(v353 >>> 32)) >>> 32);
        v354 = 2;
        if (((int)(NativeSupport.raw(73046, v377))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v377 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v377);
            v34 = sub_46EF4360ED20(env, 73046, v52);
        }
        v355.m256i_i64[0] = v34;
        v355.m256i_i64[0] = SecretKeyFactory.getInstance(v355);
        v355.m256i_i32[2] = 8;
        v38 = new byte[8];
        v355.m256i_i64[1] = v38;
        if (v38 != 0) {
            v355.m256i_i64[2] = v38;
            v355.m256i_i32[6] = 0;
            v40 = HIBYTE(Nr.a);
            v356 = (int)(((int)(v40 >>> 32)) >>> 32);
            v356 = (byte)v40;
            if ((v355.m256i_i32[6] >= v38.length) || (v355.m256i_i32[6] < 0)) {
                // label LABEL_173:
                // goto LABEL_336;
            }
            NativeSupport.setByteArrayRegion(v38, v355.m256i_u32[6], 1, v356);
            while (1) {
                v355.m256i_i64[2] = v355.m256i_i64[1];
                v355.m256i_i32[6] = 1;
                v356 = (int)((byte)(((long)(v372 << 8)) >> 56));
                if (v355.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v355.m256i_i64[1].length;
                if ((v355.m256i_i32[6] >= v57) || (v355.m256i_i32[6] < 0)) {
                    // goto LABEL_173;
                }
                NativeSupport.setByteArrayRegion(v355.m256i_i64[1], v355.m256i_u32[6], 1, v356);
                if (0 < 0xFF) {
                    v54 = 0 + 1;
                } else {
                    v400 = *v355.m256i_i8;
                    *v355.m256i_i8 = v400;
                }
                v355.m256i_i32[4] = ++v44;
                v355.m256i_i32[6] = 8;
                if (8 == 64) {
                    v355.m256i_i64[2] = new DESKeySpec();
                    if (v355.m256i_i64[2] != 0) {
                        *(v355.m256i_u64[2]) = *(v355.m256i_u64[1]);
                        v355.m256i_i64[1] = v355.m256i_i64[3];
                        v355.m256i_i64[2] = v355.m256i_i64[3];
                        v355.m256i_i64[3] = v355.m256i_i64[2];
                        if (v355.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v355.m256i_u64[3]);
                        if (v355.m256i_i64[0] == 0) {
                            break;
                        }
                        v355.m256i_i64[0] = v355.m256i_i64[0].generateSecret(v355.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v355.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v355.m256i_i64[2] = v64;
                            v355.m256i_i32[6] = 8;
                            v355.m256i_i64[3] = new byte[8];
                            if (v355.m256i_i64[3] != 0) {
                                if (v355.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v355.m256i_u64[3]);
                                if (v353 == 0) {
                                    break;
                                }
                                v353.init(v354);
                                v353 = 2;
                                v69 = new long[2];
                                if (v69 != 0) {
                                    v353 = 0;
                                    if (((int)(NativeSupport.raw(73048, v376))) != 0) {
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
                                        v376 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v376);
                                        v71 = sub_46EF4360ED20(env, 73048, v74);
                                    }
                                    v353 = sub_46EF4360F510(env, v71);
                                    v354 = 0;
                                    v355.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_335;
                                        }
                                        v353 = v71.substring(v354);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(73050, v375))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v82 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v375 = v82.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v84 = NewGlobalRef(v375);
                                            v81 = sub_46EF4360ED20(env, 73050, v84);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v353 == 0) {
                                            // goto LABEL_335;
                                        }
                                        v353 = v353.getBytes(v81);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v354 = 0;
                                        v355.m256i_i64[0] = v353;
                                        v355.m256i_i32[2] = 0;
                                        if (v353 == 0) {
                                            // goto LABEL_335;
                                        }
                                        if (v355.m256i_i32[2] >= v353.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[2] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v88 = GetPrimitiveArrayCritical(v353, 0);
                                        v355.m256i_i32[0] = *(v88 + v355.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v353, v88, 2);
                                        v355.m256i_i64[0] = ((long)v355.m256i_u32[0]) << 56;
                                        v355.m256i_i64[1] = v353;
                                        v355.m256i_i32[4] = 1;
                                        if (v355.m256i_i32[4] >= v353.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v353, 0);
                                        v355.m256i_i32[2] = *(v90 + v355.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v353, v90, 2);
                                        v355.m256i_i64[2] = 2;
                                        v355.m256i_i64[0] = ((long)v355.m256i_u8[8]) << 48;
                                        v355.m256i_i64[1] = v353;
                                        if (v355.m256i_i32[4] >= v353.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v353, 0);
                                        v355.m256i_i32[2] = *(v92 + v355.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v353, v92, 2);
                                        v355.m256i_i64[2] = 3;
                                        v355.m256i_i64[0] = ((long)v355.m256i_u8[8]) << 40;
                                        v355.m256i_i64[1] = v353;
                                        if (v355.m256i_i32[4] >= v353.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v353, 0);
                                        v355.m256i_i32[2] = *(v94 + v355.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v353, v94, 2);
                                        v355.m256i_i64[2] = 4;
                                        v355.m256i_i64[0] = ((long)v355.m256i_u8[8]) << 32;
                                        v355.m256i_i64[1] = v353;
                                        if (v355.m256i_i32[4] >= v353.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v353, 0);
                                        v355.m256i_i32[2] = *(v96 + v355.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v353, v96, 2);
                                        v355.m256i_i64[2] = 5;
                                        v355.m256i_i64[0] = (int)(v355.m256i_i32[2] << 24);
                                        v355.m256i_i64[1] = v353;
                                        if (v355.m256i_i32[4] >= v353.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v353, 0);
                                        v355.m256i_i32[2] = *(v98 + v355.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v353, v98, 2);
                                        v355.m256i_i64[2] = 6;
                                        v355.m256i_i64[0] = v355.m256i_u8[8] << 16;
                                        v355.m256i_i64[1] = v353;
                                        if (v355.m256i_i32[4] >= v353.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v353, 0);
                                        v355.m256i_i32[2] = *(v100 + v355.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v353, v100, 2);
                                        v355.m256i_i64[2] = 7;
                                        v355.m256i_i64[0] = (int)(v355.m256i_i16[4] << 8);
                                        v355.m256i_i64[1] = v353;
                                        if ((v355.m256i_i32[4] >= v353.length) || (v355.m256i_i32[4] < 0)) {
                                            // goto LABEL_173;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v353, 0);
                                        v355.m256i_i32[2] = *(v102 + v355.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v353, v102, 2);
                                        v355.m256i_i64[0] = v355.m256i_u8[8];
                                        v355.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v355.m256i_u64[1]) = *v355.m256i_i8;
                                        v355.m256i_i64[0] = v355.m256i_i64[2];
                                        v355.m256i_i32[2] = 8;
                                        v104 = new byte[8];
                                        v355.m256i_i64[1] = v104;
                                        if (v104 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v355.m256i_i64[2] = v104;
                                        v355.m256i_i32[6] = 0;
                                        v356 = (int)(SHIBYTE(v355.m256i_u64[1]));
                                        if (v355.m256i_i32[6] >= v104.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v104, v355.m256i_u32[6], 1, v356);
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v355.m256i_i32[6] = 1;
                                        v356 = (int)(SBYTE6(v355.m256i_u64[1]));
                                        v108 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[6] >= v108) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v355.m256i_i64[1], v355.m256i_u32[6], 1, v356);
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v355.m256i_i32[6] = 2;
                                        v356 = (int)(SBYTE5(v355.m256i_u64[1]));
                                        v110 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[6] >= v110) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v355.m256i_i64[1], v355.m256i_u32[6], 1, v356);
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v355.m256i_i32[6] = 3;
                                        v112 = (int)(v355.m256i_u64[1] >>> 32);
                                        v112 = SBYTE4(v355.m256i_u64[1]);
                                        v113 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[6] >= v113) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v355.m256i_i64[1], v355.m256i_u32[6], 1, v112);
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v355.m256i_i32[6] = 4;
                                        v115 = v355.m256i_u64[1] >> 24;
                                        v115 = SBYTE3(v355.m256i_u64[1]);
                                        v116 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[6] >= v116) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v355.m256i_i64[1], v355.m256i_u32[6], 1, v115);
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v355.m256i_i32[6] = 5;
                                        v118 = v355.m256i_u64[1] >> 16;
                                        v118 = SBYTE2(v355.m256i_u64[1]);
                                        v119 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[6] >= v119) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v355.m256i_i64[1], v355.m256i_u32[6], 1, v118);
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v355.m256i_i32[6] = 6;
                                        v121 = v355.m256i_u64[1] >> 8;
                                        v121 = SBYTE1(v355.m256i_u64[1]);
                                        v122 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[6] >= v122) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v355.m256i_i64[1], v355.m256i_u32[6], 1, v121);
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v355.m256i_i32[6] = 7;
                                        v356 = (int)(((int)(v355.m256i_u64[1] >>> 32)) >>> 32);
                                        v356 = (byte)v355.m256i_u64[1];
                                        v124 = v355.m256i_i64[1].length;
                                        if ((v355.m256i_i32[6] >= v124) || (v355.m256i_i32[6] < 0)) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v355.m256i_i64[1], v355.m256i_u32[6], 1, v356);
                                        v355.m256i_i64[1] = v353;
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v355.m256i_i64[1] == 0) {
                                            // goto LABEL_335;
                                        }
                                        v355.m256i_i64[1] = v355.m256i_i64[1].doFinal(v355.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v355.m256i_i32[4] = 0;
                                        if (v355.m256i_i64[1] == 0) {
                                            // goto LABEL_335;
                                        }
                                        v128 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[4] >= v128) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v129 = GetPrimitiveArrayCritical(v355.m256i_i64[1], 0);
                                        v355.m256i_i32[2] = *(v129 + v355.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v355.m256i_i64[1], v129, 2);
                                        v355.m256i_i64[1] = ((long)v355.m256i_u32[2]) << 56;
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v355.m256i_i32[6] = 1;
                                        v130 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[6] >= v130) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v355.m256i_i64[1], 0);
                                        v355.m256i_i32[4] = *(v131 + v355.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v355.m256i_i64[1], v131, 2);
                                        v355.m256i_i64[3] = 2;
                                        v355.m256i_i64[1] = ((long)v355.m256i_u8[16]) << 48;
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v132 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[6] >= v132) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v355.m256i_i64[1], 0);
                                        v355.m256i_i32[4] = *(v133 + v355.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v355.m256i_i64[1], v133, 2);
                                        v355.m256i_i64[3] = 3;
                                        v355.m256i_i64[1] = ((long)v355.m256i_u8[16]) << 40;
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v134 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[6] >= v134) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v355.m256i_i64[1], 0);
                                        v355.m256i_i32[4] = *(v135 + v355.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v355.m256i_i64[1], v135, 2);
                                        v355.m256i_i64[3] = 4;
                                        v355.m256i_i64[1] = ((long)v355.m256i_u8[16]) << 32;
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v136 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[6] >= v136) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v355.m256i_i64[1], 0);
                                        v355.m256i_i32[4] = *(v137 + v355.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v355.m256i_i64[1], v137, 2);
                                        v355.m256i_i64[3] = 5;
                                        v355.m256i_i64[1] = (int)(v355.m256i_i32[4] << 24);
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v138 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[6] >= v138) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v355.m256i_i64[1], 0);
                                        v355.m256i_i32[4] = *(v139 + v355.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v355.m256i_i64[1], v139, 2);
                                        v355.m256i_i64[3] = 6;
                                        v355.m256i_i64[1] = v355.m256i_u8[16] << 16;
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v140 = v355.m256i_i64[1].length;
                                        if (v355.m256i_i32[6] >= v140) {
                                            // goto LABEL_173;
                                        }
                                        if (v355.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v355.m256i_i64[1], 0);
                                        v355.m256i_i32[4] = *(v141 + v355.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v355.m256i_i64[1], v141, 2);
                                        v355.m256i_i64[3] = 7;
                                        v355.m256i_i64[1] = (int)(v355.m256i_i16[8] << 8);
                                        v355.m256i_i64[2] = v355.m256i_i64[1];
                                        v142 = v355.m256i_i64[1].length;
                                        if ((v355.m256i_i32[6] >= v142) || (v355.m256i_i32[6] < 0)) {
                                            // goto LABEL_173;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v355.m256i_i64[1], 0);
                                        v355.m256i_i32[4] = *(v143 + v355.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v355.m256i_i64[1], v143, 2);
                                        v355.m256i_i64[3] = 255;
                                        v355.m256i_i64[1] = v355.m256i_u8[16];
                                        *(v355.m256i_u64[1]) = *v355.m256i_i8;
                                        v355.m256i_i64[0] = v355.m256i_i64[2];
                                        v144 = 0 + 1;
                                        if ((0 + 1) < 0x100) {
        }
                                        if (v69 == 0) {
                                            // goto LABEL_335;
                                        }
                                        if ((((int)v354) >= v69.length) || (((int)v354) < 0)) {
                                            // goto LABEL_173;
                                        }
                                        SetLongArrayRegion(v69, (int)v354, 1, v355.m256i_i64[0]);
                                        v353 = 8;
                                        v354 = v353;
                                        if (8 >= v353) {
                                            Nr.c = v69;
                                            v163 = new ConcurrentHashMap();
                                            if (v163 != 0) {
                                                if (v163 == 0) {
                                                    // goto LABEL_335;
                                                }
                                                super.<init>();
                                                Nr.d = v163;
                                                if (((int)(NativeSupport.raw(73053, v359))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v169 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v178 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v169.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v183 = new Class[2];
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v183[0] = Long.TYPE;
                                                    v183[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v191 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v193 = new Object[3];
                                                    v193[0] = v169;
                                                    v193[1] = "V";
                                                    v193[2] = v191;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v359 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v359 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v199 = NewGlobalRef(v359);
                                                    v359 = sub_46EF4360ED20(env, 73053, v199);
                                                }
                                                v201 = new Object[2];
                                                v206 = Long.valueOf();
                                                v201[0] = v206;
                                                v207 = Long.valueOf();
                                                v201[1] = v207;
                                                v211 = InternalUtil.invokeSpread();
                                                v355.m256i_i64[0] = v372;
                                                if (((int)(NativeSupport.raw(73054, v359))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v213 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v215 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v215[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v215[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v215[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v222 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v371 = v213.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v227 = new Class[3];
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v227[0] = Object.class;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v227[1] = Long.TYPE;
                                                    v227[2] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v236 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v238 = new Object[3];
                                                    v238[0] = v213;
                                                    v238[1] = "\u00c1";
                                                    v238[2] = v236;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v359 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v359 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v242 = NewGlobalRef(v359);
                                                    v359 = sub_46EF4360ED20(env, 73054, v242);
                                                }
                                                v244 = new Object[3];
                                                v244[0] = v211;
                                                v249 = Long.valueOf();
                                                v244[1] = v249;
                                                v250 = Long.valueOf();
                                                v244[2] = v250;
                                                v254 = InternalUtil.invokeSpread();
                                                v355.m256i_i64[0] = v372;
                                                if (((int)(NativeSupport.raw(73056, v359))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v256 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v258 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v258[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v258[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v258[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v265 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v371 = v256.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v270 = new Class[2];
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v270[0] = Long.TYPE;
                                                    v270[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v278 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v280 = new Object[3];
                                                    v280[0] = v256;
                                                    v280[1] = "W";
                                                    v280[2] = v278;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v359 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v359 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v284 = NewGlobalRef(v359);
                                                    v359 = sub_46EF4360ED20(env, 73056, v284);
                                                }
                                                v286 = new Object[2];
                                                v291 = Long.valueOf();
                                                v286[0] = v291;
                                                v292 = Long.valueOf();
                                                v286[1] = v292;
                                                v296 = InternalUtil.invokeSpread();
                                                v355.m256i_i64[0] = 0x6717280F2A0DA357;
                                                v355.m256i_i64[1] = v372;
                                                if (((int)(NativeSupport.raw(73057, v359))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v298 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v300 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v300[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v300[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v300[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v307 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v372 = v298.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v312 = new Class[4];
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v312[0] = Object.class;
                                                    v312[1] = Object.class;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v312[2] = Long.TYPE;
                                                    v312[3] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v322 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v324 = new Object[3];
                                                    v324[0] = v298;
                                                    v324[1] = "\u00c1";
                                                    v324[2] = v322;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v359 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v359 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v328 = NewGlobalRef(v359);
                                                    v359 = sub_46EF4360ED20(env, 73057, v328);
                                                }
                                                v330 = new Object[4];
                                                v330[0] = v254;
                                                v330[1] = v296;
                                                v335 = Long.valueOf();
                                                v330[2] = v335;
                                                v336 = Long.valueOf();
                                                v330[3] = v336;
                                                v340 = InternalUtil.invokeSpread();
                                                Nr.j = v340;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v152 = 0 + 1;
                                        }
                                        v354 = 8;
                                        v154 = 8 + 8;
                                        v355.m256i_i32[0] = 8 + 8;
                                        v76 = 0 + 1;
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
            // label LABEL_335:
            // label LABEL_336:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
