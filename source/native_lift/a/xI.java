package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/xI
public class xI extends xk {

    static long U; // J
    private bA W; // La/bA;
    private AC S; // La/AC;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;

    public xI() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4292af20  ((La/xC;)La/C_;)
    // lift confidence: low
    public C_ t(xC arg0) {
            long v15;
            long v20;

        if (self == 0) {
            // label LABEL_19:
            return null;
        }
        v20 = self.g(self.W);
        v15 = new C04();
        if (v15 != 0) {
            if (v15 != 0) {
                super.<init>(self, xI.a ^ 0x38A07728E838, v20, arg0);
                return null;
            }
            // goto LABEL_19;
        }
    }

    // native EA: 0x46ef4292b240  (()La/bA;)
    // lift confidence: high
    public bA h() {
            return self.W;
    }

    // native EA: 0x46ef4292b340  (()La/AC;)
    // lift confidence: high
    public AC u() {
            return self.S;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4292b440  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2058;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (xI.g == 0) {
            // goto LABEL_206;
        }
        v158 = xI.g.get(v9);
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
        if (xI.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= xI.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(xI.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(xI.b, v40, 2);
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
        if (xI.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = xI.h.get(v158);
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
            if (((int)(NativeSupport.raw(5970, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 5970, v119);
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
            if (((int)(NativeSupport.raw(5973, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 5973, v125);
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
                        if (((int)(NativeSupport.raw(5975, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x490078002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 5975, v155);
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
            if (xI.class == 0) {
                // goto LABEL_185;
            }
            if (xI.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (xI.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, xI.class, xI.h);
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
        if (xI.g == 0) {
            // goto LABEL_206;
        }
        v158 = xI.g.putIfAbsent(v9);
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

    // native EA: 0x46ef4292d7e0  ((IJIIJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1, int arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef4292d8e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = xI.b(v73);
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

    // native EA: 0x46ef4292e4e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xI.class == 0) {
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
        if (((int)(NativeSupport.raw(5976, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 5976, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(5977, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 5977, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(5978, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 5978, v86);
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

    // native EA: 0x46ef4292f750  (()V)
    // lift confidence: low
    private static void _7512d5a1a25eb5e298867c8fc0aa5f2f() {
            long v14;
            long v17;
            long v22;
            long v26;
            long v27;
            long v31;
            long v33;
            long v40;
            long v42;
            long v43;
            long v45;
            int v47;
            long v57;
            long v62;
            long v64;
            int v65;
            long v72;
            long v73;
            long v75;
            long v77;
            long v79;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v94;
            long v95;
            int v96;
            long v97;
            int v104;
            int v110;
            long v116;
            long v119;
            long v122;
            long v125;
            long v131;
            int v132;
            long v133;
            long v135;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            int v148;
            long v152;
            int v153;
            int v156;
            int v157;
            long v158;
            long v160;
            long v162;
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
            long v184;
            int v185;
            int v187;
            long v188;
            long v190;
            long v196;
            long v201;
            long v202;
            long v204;
            long v208;
            long v209;
            long v210;
            long v212;
            long v216;
            long v220;
            int v221;
            int v232;
            long v244;
            long v250;
            long v258;
            long v261;
            long v264;
            long v267;
            long v273;
            int v274;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v299;
            byte v309;
            byte v310;
            byte v311;
            long v324;
            long v325;
            long v326;
            long v329;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v351;
            long v352;
            long v367;
            int v368;
            long v380;
            int v381;
            Object[] v382 = new Object[2];
            Object[] v384 = new Object[2];
            Object[] v386 = new Object[4];
            Object[] v388 = new Object[4];
            Object[] v390 = new Object[4];
            Object[] v392 = new Object[31];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // goto LABEL_314;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Md == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xI.class == 0) {
            // goto LABEL_4;
        }
        if (xI.a == 0) {
            // goto LABEL_4;
        }
        xI.a = odd.Md(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = xI.a ^ 0x675D285188D0;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v17 = new HashMap();
        if (v17 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v17 == 0) {
            // goto LABEL_314;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xI.class == 0) {
            // goto LABEL_4;
        }
        if (xI.h == 0) {
            // goto LABEL_4;
        }
        xI.h = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(5980, v338))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v338 = v40.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v42 = NewGlobalRef(v338);
            v22 = sub_46EF4360ED20(env, 5980, v42);
        }
        v26 = Cipher.getInstance(v22);
        if (((int)(NativeSupport.raw(5981, v337))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v337 = v43.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v45 = NewGlobalRef(v337);
            v27 = sub_46EF4360ED20(env, 5981, v45);
        }
        v31 = new byte[8];
        if (v31 != 0) {
            v33 = HIBYTE(xI.a);
            v299 = (int)(((int)(v33 >>> 32)) >>> 32);
            v329 = (byte)v33;
            v299 = (byte)v33;
            if ((((int)0) >= v31.length) || (((int)0) < 0)) {
                // label LABEL_317:
                // label LABEL_315:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v31, (int)0, 1, v299);
            while (1) {
                v299 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v31 == 0) {
                    break;
                }
                if ((((int)1) >= v31.length) || (((int)1) < 0)) {
                    // goto LABEL_317;
                }
                NativeSupport.setByteArrayRegion(v31, (int)1, 1, v299);
                if (0 >= 0xFF) {
                    v380 = Cipher.getInstance(v22);
                    v381 = SecretKeyFactory.getInstance(v27);
                    SecretKeyFactory.getInstance(v27) = v381;
                } else {
                    v47 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v31 == 0) {
                        break;
                    }
                    super.<init>(v31);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v27)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v57 = new IvParameterSpec();
                    if (v57 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v57 == 0) {
                        break;
                    }
                    super.<init>(new byte[8]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v380 == 0) {
                        break;
                    }
                    v380.init(2, SecretKeyFactory.getInstance(v27).generateSecret(v31), v57);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v62 = new long[13];
                    if (v62 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(5982, v336))) != 0) {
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
                        v188 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v336 = v188.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v190 = NewGlobalRef(v336);
                        v64 = sub_46EF4360ED20(env, 5982, v190);
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v65 = sub_46EF4360F510(env, v64);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_81:
                    v325 = v65;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v64 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(5983, v335))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v73 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v335 = v73.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v75 = NewGlobalRef(v335);
                        v72 = sub_46EF4360ED20(env, 5983, v75);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if ((v64.substring(0, 8)) != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v77 = v64.substring(0, 8).getBytes(v72);
                        if (v77 != 0) {
                            if ((((int)0) < v77.length) && (((int)0) >= 0)) {
                                v79 = GetPrimitiveArrayCritical(v77, 0);
                                ReleasePrimitiveArrayCritical(v77, v79, 2);
                                if ((((int)1) < v77.length) && (((int)1) >= 0)) {
                                    v81 = GetPrimitiveArrayCritical(v77, 0);
                                    ReleasePrimitiveArrayCritical(v77, v81, 2);
                                    if ((((int)2) < v77.length) && (((int)2) >= 0)) {
                                        v83 = GetPrimitiveArrayCritical(v77, 0);
                                        ReleasePrimitiveArrayCritical(v77, v83, 2);
                                        if ((((int)3) < v77.length) && (((int)3) >= 0)) {
                                            v85 = GetPrimitiveArrayCritical(v77, 0);
                                            ReleasePrimitiveArrayCritical(v77, v85, 2);
                                            if ((((int)4) < v77.length) && (((int)4) >= 0)) {
                                                v87 = GetPrimitiveArrayCritical(v77, 0);
                                                ReleasePrimitiveArrayCritical(v77, v87, 2);
                                                if ((((int)5) < v77.length) && (((int)5) >= 0)) {
                                                    v89 = GetPrimitiveArrayCritical(v77, 0);
                                                    ReleasePrimitiveArrayCritical(v77, v89, 2);
                                                    if ((((int)6) < v77.length) && (((int)6) >= 0)) {
                                                        v91 = GetPrimitiveArrayCritical(v77, 0);
                                                        ReleasePrimitiveArrayCritical(v77, v91, 2);
                                                        if ((((int)7) < v77.length) && (((int)7) >= 0)) {
                                                            v93 = GetPrimitiveArrayCritical(v77, 0);
                                                            ReleasePrimitiveArrayCritical(v77, v93, 2);
                                                            v94 = LOBYTE(*(v93 + ((int)7)));
                                                            v95 = new byte[8];
                                                            if (v95 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v96 = 0 + 1;
                                                            while (1) {
                                                                v326 = 8;
                                                                v325 = v325;
                                                                v299 = (int)(SHIBYTE(v94));
                                                                v110 = jni_558(env);
                                                                if (((int)0) >= v110) {
                                                                    break;
                                                                }
                                                                if (((int)0) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v95, (int)0, 1, v299, String.class);
                                                                v299 = (int)(SBYTE6(v94));
                                                                if (((int)1) >= v95.length) {
                                                                    break;
                                                                }
                                                                if (((int)1) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v95, (int)1, 1, v299);
                                                                v299 = (int)(SBYTE5(v94));
                                                                if (((int)2) >= v95.length) {
                                                                    break;
                                                                }
                                                                if (((int)2) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v95, (int)2, 1, v299);
                                                                v116 = (int)(v94 >>> 32);
                                                                v116 = SBYTE4(v94);
                                                                if (((int)3) >= v95.length) {
                                                                    break;
                                                                }
                                                                if (((int)3) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v95, (int)3, 1, v116);
                                                                v119 = v94 >> 24;
                                                                v119 = SBYTE3(v94);
                                                                if (((int)4) >= v95.length) {
                                                                    break;
                                                                }
                                                                if (((int)4) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v95, (int)4, 1, v119);
                                                                v122 = v94 >> 16;
                                                                v122 = SBYTE2(v94);
                                                                if (((int)5) >= v95.length) {
                                                                    break;
                                                                }
                                                                if (((int)5) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v95, (int)5, 1, v122);
                                                                v125 = v94 >> 8;
                                                                v125 = SBYTE1(v94);
                                                                if (((int)6) >= v95.length) {
                                                                    break;
                                                                }
                                                                if (((int)6) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v95, (int)6, 1, v125);
                                                                v299 = (int)(((int)(v94 >>> 32)) >>> 32);
                                                                v299 = (byte)v94;
                                                                if ((((int)7) >= v95.length) || (((int)7) < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v95, (int)7, 1, v299);
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v26 == 0) {
                                                                    // goto LABEL_314;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v131 = v26.doFinal(v95);
                                                                if ((v26.doFinal(v95)) == 0) {
                                                                    // goto LABEL_314;
                                                                }
                                                                v132 = v26.doFinal(v95).length;
                                                                if (((int)0) >= v132) {
                                                                    break;
                                                                }
                                                                if (((int)0) < 0) {
                                                                    break;
                                                                }
                                                                v133 = GetPrimitiveArrayCritical(v131, 0);
                                                                ReleasePrimitiveArrayCritical(v131, v133, 2);
                                                                if (((int)1) >= v131.length) {
                                                                    break;
                                                                }
                                                                if (((int)1) < 0) {
                                                                    break;
                                                                }
                                                                v135 = GetPrimitiveArrayCritical(v131, 0);
                                                                ReleasePrimitiveArrayCritical(v131, v135, 2);
                                                                if (((int)2) >= v131.length) {
                                                                    break;
                                                                }
                                                                if (((int)2) < 0) {
                                                                    break;
                                                                }
                                                                v137 = GetPrimitiveArrayCritical(v131, 0);
                                                                ReleasePrimitiveArrayCritical(v131, v137, 2);
                                                                if (((int)3) >= v131.length) {
                                                                    break;
                                                                }
                                                                if (((int)3) < 0) {
                                                                    break;
                                                                }
                                                                v139 = GetPrimitiveArrayCritical(v131, 0);
                                                                ReleasePrimitiveArrayCritical(v131, v139, 2);
                                                                if (((int)4) >= v131.length) {
                                                                    break;
                                                                }
                                                                if (((int)4) < 0) {
                                                                    break;
                                                                }
                                                                v141 = GetPrimitiveArrayCritical(v131, 0);
                                                                ReleasePrimitiveArrayCritical(v131, v141, 2);
                                                                if (((int)5) >= v131.length) {
                                                                    break;
                                                                }
                                                                if (((int)5) < 0) {
                                                                    break;
                                                                }
                                                                v143 = GetPrimitiveArrayCritical(v131, 0);
                                                                ReleasePrimitiveArrayCritical(v131, v143, 2);
                                                                if (((int)6) >= v131.length) {
                                                                    break;
                                                                }
                                                                if (((int)6) < 0) {
                                                                    break;
                                                                }
                                                                v145 = GetPrimitiveArrayCritical(v131, 0);
                                                                ReleasePrimitiveArrayCritical(v131, v145, 2);
                                                                if ((((int)7) >= v131.length) || (((int)7) < 0)) {
                                                                    break;
                                                                }
                                                                v147 = GetPrimitiveArrayCritical(v131, 0);
                                                                ReleasePrimitiveArrayCritical(v131, v147, 2);
                                                                if (v47 >= 0xFF) {
                                                                } else {
                                                                    v148 = v47 + 1;
                                                                }
                                                                if (((int)(LOBYTE(*(v93 + ((int)7))))) != 0) {
                                                                    if (v62 == 0) {
                                                                        // goto LABEL_314;
                                                                    }
                                                                    if ((((int)0) >= v62.length) || (((int)0) < 0)) {
                                                                        // goto LABEL_317;
                                                                    }
                                                                    v352 = LOBYTE(*(v93 + ((int)7)));
                                                                    SetLongArrayRegion(v62, (int)0, 1, v352, Cipher.class);
                                                                    if (((int)v326) < ((int)v325)) {
                                                                        if (v148 == 255) {
                                                                        } else {
                                                                            v185 = v148 + 1;
                                                                        }
                                                                        v187 = v326 + 8;
                                                                        // goto LABEL_81;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(5984, v334))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v158 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v334 = v158.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v160 = NewGlobalRef(v334);
                                                                        v152 = sub_46EF4360ED20(env, 5984, v160);
                                                                    }
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v156 = sub_46EF4360F510(env, v152);
                                                                } else {
                                                                    if ((sub_46EF4360F510(env, v152)) == 0) {
                                                                        // goto LABEL_314;
                                                                    }
                                                                    v153 = sub_46EF4360F510(env, v152).length;
                                                                    if ((((int)v152) >= v153) || (((int)v152) < 0)) {
                                                                        // goto LABEL_317;
                                                                    }
                                                                    v351 = v326 + 8;
                                                                    SetLongArrayRegion(v62, (int)v152, 1, v351, String.class);
                                                                    if (((int)v326) >= ((int)v325)) {
                                                                        if (xI.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (xI.b == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        xI.b = v62;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ConcurrentHashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v196 = new ConcurrentHashMap();
                                                                        if (v196 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v196 == 0) {
                                                                            // goto LABEL_314;
                                                                        }
                                                                        super.<init>();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (xI.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (xI.g == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        xI.g = v196;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(5986, v332))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v202 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v332 = v202.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v204 = NewGlobalRef(v332);
                                                                            v201 = sub_46EF4360ED20(env, 5986, v204);
                                                                        }
                                                                        if (Cipher.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Cipher.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v208 = Cipher.getInstance(v201);
                                                                        if (((int)(NativeSupport.raw(5987, v331))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            v210 = NativeSupport.newString(&4522052);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v331 = v210.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v212 = NewGlobalRef(v331);
                                                                            v209 = sub_46EF4360ED20(env, 5987, v212);
                                                                        }
                                                                        if (SecretKeyFactory.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (SecretKeyFactory.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v216 = new byte[8];
                                                                        if (v216 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v299 = __PAIR64__((int)(v33 >>> 32), v329);
                                                                        if ((((int)0) >= v216.length) || (((int)0) < 0)) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v216, (int)0, 1, v299);
                                                                        while (1) {
                                                                            v299 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                            if (v216 == 0) {
                                                                                // goto LABEL_314;
                                                                            }
                                                                            if ((((int)1) >= v216.length) || (((int)1) < 0)) {
                                                                                // goto LABEL_317;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v216, (int)1, 1, v299);
                                                                            if (v148 >= 0xFF) {
                                                                                v367 = Cipher.getInstance(v201);
                                                                                v368 = SecretKeyFactory.getInstance(v209);
                                                                                SecretKeyFactory.getInstance(v209) = v368;
                                                                            } else {
                                                                                v232 = v148 + 1;
                                                                            }
                                                                            v221 = 1 + 1;
                                                                            v220 = 8 + 8;
                                                                            if (v220 == 64) {
                                                                                if (DESKeySpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v216 == 0) {
                                                                                    // goto LABEL_314;
                                                                                }
                                                                                super.<init>(v216);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (SecretKeyFactory.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.generateSecret == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if ((SecretKeyFactory.getInstance(v209)) == 0) {
                                                                                    // goto LABEL_314;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (IvParameterSpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v244 = new IvParameterSpec();
                                                                                if (v244 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (IvParameterSpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v244 == 0) {
                                                                                    // goto LABEL_314;
                                                                                }
                                                                                super.<init>(new byte[8]);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.init == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v367 == 0) {
                                                                                    // goto LABEL_314;
                                                                                }
                                                                                v367.init(2, SecretKeyFactory.getInstance(v209).generateSecret(v216), v244);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v250 = new byte[8];
                                                                                if (v250 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (((int)0) >= v250.length) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                if (((int)0) < 0) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                v311 = (int)(SHIBYTE(0xA0EF3A78621B6837));
                                                                                NativeSupport.setByteArrayRegion(v250, (int)0, 1, v311, Cipher.class);
                                                                                if (((int)1) >= v250.length) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                if (((int)1) < 0) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                v310 = (int)(SBYTE6(0xA0EF3A78621B6837));
                                                                                NativeSupport.setByteArrayRegion(v250, (int)1, 1, v310);
                                                                                if (((int)2) >= v250.length) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                if (((int)2) < 0) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                v309 = (int)(SBYTE5(0xA0EF3A78621B6837));
                                                                                NativeSupport.setByteArrayRegion(v250, (int)2, 1, v309);
                                                                                v258 = (int)(0xA0EF3A78621B6837 >>> 32);
                                                                                v258 = SBYTE4(0xA0EF3A78621B6837);
                                                                                if (((int)3) >= v250.length) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                if (((int)3) < 0) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v250, (int)3, 1, v258);
                                                                                v261 = 0xA0EF3A78621B6837 >> 24;
                                                                                v261 = SBYTE3(0xA0EF3A78621B6837);
                                                                                if (((int)4) >= v250.length) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                if (((int)4) < 0) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v250, (int)4, 1, v261);
                                                                                v264 = 0xA0EF3A78621B6837 >> 16;
                                                                                v264 = SBYTE2(0xA0EF3A78621B6837);
                                                                                if (((int)5) >= v250.length) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                if (((int)5) < 0) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v250, (int)5, 1, v264);
                                                                                v267 = 0xA0EF3A78621B6837 >> 8;
                                                                                v267 = SBYTE1(0xA0EF3A78621B6837);
                                                                                if (((int)6) >= v250.length) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                if (((int)6) < 0) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v250, (int)6, 1, v267);
                                                                                if ((((int)7) >= v250.length) || (((int)7) < 0)) {
                                                                                    // goto LABEL_317;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v250, (int)7, 1, &0xA0EF3A78621B6837);
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.doFinal == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v208 == 0) {
                                                                                    // goto LABEL_314;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v273 = v208.doFinal(v250);
                                                                                if ((v208.doFinal(v250)) == 0) {
                                                                                    // goto LABEL_314;
                                                                                }
                                                                                v274 = v208.doFinal(v250).length;
                                                                                if ((((int)0) < v274) && (((int)0) >= 0)) {
                                                                                    v275 = GetPrimitiveArrayCritical(v273, 0);
                                                                                    ReleasePrimitiveArrayCritical(v273, v275, 2);
                                                                                    if ((((int)1) < v273.length) && (((int)1) >= 0)) {
                                                                                        v277 = GetPrimitiveArrayCritical(v273, 0);
                                                                                        ReleasePrimitiveArrayCritical(v273, v277, 2);
                                                                                        if ((((int)2) < v273.length) && (((int)2) >= 0)) {
                                                                                            v279 = GetPrimitiveArrayCritical(v273, 0);
                                                                                            ReleasePrimitiveArrayCritical(v273, v279, 2);
                                                                                            if ((((int)3) < v273.length) && (((int)3) >= 0)) {
                                                                                                v281 = GetPrimitiveArrayCritical(v273, 0);
                                                                                                ReleasePrimitiveArrayCritical(v273, v281, 2);
                                                                                                if ((((int)4) < v273.length) && (((int)4) >= 0)) {
                                                                                                    v283 = GetPrimitiveArrayCritical(v273, 0);
                                                                                                    ReleasePrimitiveArrayCritical(v273, v283, 2);
                                                                                                    if ((((int)5) < v273.length) && (((int)5) >= 0)) {
                                                                                                        v285 = GetPrimitiveArrayCritical(v273, 0);
                                                                                                        ReleasePrimitiveArrayCritical(v273, v285, 2);
                                                                                                        if ((((int)6) < v273.length) && (((int)6) >= 0)) {
                                                                                                            v287 = GetPrimitiveArrayCritical(v273, 0);
                                                                                                            ReleasePrimitiveArrayCritical(v273, v287, 2);
                                                                                                            if ((((int)7) < v273.length) && (((int)7) >= 0)) {
                                                                                                                v289 = GetPrimitiveArrayCritical(v273, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v273, v289, 2);
                                                                                                                if (((int)(v232 - 255)) <= 0xFFFFFEFF) {
                                                                                                                }
                                                                                                                xI.U = 0xA0EF3A78621B6837;
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                // goto LABEL_317;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (v148 == 255) {
                                                                    } else {
                                                                        v157 = v148 + 1;
                                                                    }
                                                                }
                                                                v324 = v157;
                                                                v325 = v62;
                                                                v104 = v26 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v64 == 0) {
                                                                    // goto LABEL_314;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(5985, v333))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v163 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v333 = v163.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v165 = NewGlobalRef(v333);
                                                                    v162 = sub_46EF4360ED20(env, 5985, v165);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if ((v64.substring(v26, v104)) == 0) {
                                                                    // goto LABEL_314;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v167 = v64.substring(v26, v104).getBytes(v162);
                                                                if (v167 == 0) {
                                                                    // goto LABEL_314;
                                                                }
                                                                if (((int)0) >= v167.length) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if (((int)0) < 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                v169 = GetPrimitiveArrayCritical(v167, 0);
                                                                ReleasePrimitiveArrayCritical(v167, v169, 2);
                                                                if (((int)1) >= v167.length) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if (((int)1) < 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                v171 = GetPrimitiveArrayCritical(v167, 0);
                                                                ReleasePrimitiveArrayCritical(v167, v171, 2);
                                                                if (((int)2) >= v167.length) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if (((int)2) < 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                v173 = GetPrimitiveArrayCritical(v167, 0);
                                                                ReleasePrimitiveArrayCritical(v167, v173, 2);
                                                                if (((int)3) >= v167.length) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if (((int)3) < 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                v175 = GetPrimitiveArrayCritical(v167, 0);
                                                                ReleasePrimitiveArrayCritical(v167, v175, 2);
                                                                if (((int)4) >= v167.length) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if (((int)4) < 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                v177 = GetPrimitiveArrayCritical(v167, 0);
                                                                ReleasePrimitiveArrayCritical(v167, v177, 2);
                                                                if (((int)5) >= v167.length) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if (((int)5) < 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                v179 = GetPrimitiveArrayCritical(v167, 0);
                                                                ReleasePrimitiveArrayCritical(v167, v179, 2);
                                                                if (((int)6) >= v167.length) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if (((int)6) < 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                v181 = GetPrimitiveArrayCritical(v167, 0);
                                                                ReleasePrimitiveArrayCritical(v167, v181, 2);
                                                                if ((((int)7) >= v167.length) || (((int)7) < 0)) {
                                                                    // goto LABEL_317;
                                                                }
                                                                v183 = GetPrimitiveArrayCritical(v167, 0);
                                                                ReleasePrimitiveArrayCritical(v167, v183, 2);
        // [invalid target] (int)((LOWORD(*(v181 + ((int)6)))) << 8) = (LOBYTE(*(v183 + ((int)7)))) | ((int)((int)((LOWORD(*(v181 + ((int)6)))) << 8)));
                                                                v184 = (int)((LOWORD(*(v181 + ((int)6)))) << 8);
                                                                v97 = new byte[8];
                                                                v96 = v232 + 1;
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
                            // goto LABEL_317;
                        }
                    }
                    break;
                }
            }
            // label LABEL_314:
            // goto LABEL_315;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
