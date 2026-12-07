package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/rH
public class rH {

    private static Comparator w; // Ljava/util/Comparator;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public rH() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3fd9c230  ((La/Tc;Ljava/util/List;)La/Qq;)
    // lift confidence: low
    public static Qq n(Tc arg0, List arg1) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x3, CallNonvirtualVoidMethodA x1, CallObjectMethodA x2, CallStaticIntMethodA x2, CallStaticLongMethodA x1, CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x259, ExceptionClear x35, ExceptionOccurred x57, GetStaticLongField x1, GetStaticObjectField x59, IsInstanceOf x27, NewGlobalRef x24, NewObjectArray x97, NewString x1, NewStringUTF x48, PopLocalF
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3fdac0a0  ((JLa/M4;)Z)
    // lift confidence: low
    private static boolean lambda$resolveBuyPrice$0(long arg0, M4 arg1) {
            long v10;
            long v15;
            long v16;
            long v20;
            byte v22;
            long v25;
            long v28;
            long v36;
            long v43;
            long v49;
            long v52;
            long v54;
            long v60;
            long v62;
            long v63;
            long v64;
            long v66;
            long v68;
            long v69;
            long v75;
            long v76;
            long v80;
            long v82;
            long v83;
            long v85;
            long v88;
            long v90;
            byte v94;
            long v96;
            long v103;
            long v105;
            long v110;
            long v111;
            long v116;
            long v118;
            long v122;
            long v123;
            long v126;
            long v132;
            long v133;
            long v137;
            long v138;
            long v142;
            long v144;
            long v151;
            long v156;
            long v159;
            long v167;
            long v169;
            long v175;
            long v178;
            long v180;
            long v186;
            long v189;
            long v196;

        if (((int)(NativeSupport.raw(21301, v196))) == 0) {
            v25 = Object.lookup();
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v36 = MethodType.methodType();
            v25.findStatic();
            v43 = new Class[2];
            v49 = GetStaticObjectField(Long.class);
            v43[0] = v49;
            v43[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v25;
            v54[1] = "\u00f0";
            v54[2] = v52;
            v196 = InternalUtil.invokeMethodHandle();
            v196 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v196);
            v196 = sub_46EF4360ED20(a1, 21301, v60);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        if (arg1 != 0) {
            arg1.aA();
            if (v22 != 0) {
                return false;
            }
            arg1.aQ();
            return false;
            v64 = NativeSupport.exceptionOccurred();
            v88 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_115;
            }
            if ((NativeSupport.raw(a1, v64, Pl.class)) == 0) {
                v90 = env;
                // label LABEL_78:
                v94 = NativeSupport.raw(a1, v64, Pl.class);
                // goto LABEL_101;
            }
            // goto LABEL_55;
        } else {
            v62 = env;
            if (NullPointerException.class == 0) {
                v63 = NativeSupport.raw(a1);
                // goto LABEL_53;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v63 = NativeSupport.exceptionOccurred();
        // label LABEL_53:
        v66 = env;
        if (Pl.class == 0) {
            // goto LABEL_114;
        }
        if ((NativeSupport.raw(a1, v63, Pl.class)) == 0) {
            // goto LABEL_115;
        }
        // label LABEL_55:
        if (((int)(NativeSupport.raw(21302, v196))) != 0) {
            // goto LABEL_56;
        }
        if (Object.class == 0) {
            // goto LABEL_70;
        }
        if (lookup == 0) {
            // goto LABEL_70;
        }
        v85 = Object.lookup();
        // goto LABEL_70;
        v68 = env;
        if (Class.class == 0) {
            // goto LABEL_98;
        }
        v96 = NativeSupport.raw(a1, 3, Class.class, 0);
        v68 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_98;
        }
        NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
        v68 = env;
        if (String.class == 0) {
            // goto LABEL_98;
        }
        NativeSupport.raw(a1, v96, 1, String.class);
        v68 = env;
        if (MethodType.class == 0) {
            // goto LABEL_98;
        }
        NativeSupport.raw(a1, v96, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_70;
        }
        v103 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        // goto LABEL_70;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_70;
        }
        v105 = env;
        if (self.findStatic == 0) {
            v83 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v189 = NativeSupport.raw(a1, aBxes);
        v85.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_70:
            v83 = NativeSupport.exceptionOccurred();
            // goto LABEL_99;
        }
        if (Pl.class == 0) {
            v137 = NativeSupport.exceptionOccurred();
            // label LABEL_113:
            v138 = env;
            // label LABEL_116:
            NativeSupport.raw(a1, v137);
            return false;
        }
        v110 = env;
        v111 = NativeSupport.raw(a1, 3, Class.class, 0, v189, v103);
        v110 = env;
        NativeSupport.raw(a1, v111, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        v116 = env;
        if (Long.TYPE == 0) {
            v123 = NativeSupport.raw(a1);
            // goto LABEL_166;
        }
        v118 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v111[1] = v118;
        v111[2] = Long.TYPE;
        // label LABEL_97:
        // label LABEL_166:
        v90 = env;
        // goto LABEL_78;
        v110 = env;
        v180 = NativeSupport.raw(a1, 3, Object.class, 0, v111);
        v180[0] = v85;
        v180[1] = "\u00f0";
        v180[2] = v122;
        v196 = InternalUtil.invokeMethodHandle();
        v196 = InternalUtil.spreadOf();
        v186 = NewGlobalRef(v196);
        v196 = sub_46EF4360ED20(a1, 21302, v186);
        // label LABEL_56:
        v68 = env;
        v69 = NativeSupport.raw(a1, 3, Object.class, 0);
        v69[0] = v123;
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_70;
        }
        v75 = Long.valueOf();
        v69[1] = v75;
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        v76 = Long.valueOf();
        v69[2] = v76;
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_70;
        }
        v80 = InternalUtil.invokeSpread();
        v82 = env;
        if (NativeSupport.hasException()) {
            v83 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_70;
        }
        if (v80 != 0) {
            Throw(v80);
            // goto LABEL_70;
        }
        v178 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_70;
        v83 = NativeSupport.raw(a1);
        // label LABEL_99:
        v66 = env;
        v94 = NativeSupport.raw(a1, v83, Pl.class);
        // label LABEL_101:
        if (v94 != 0) {
            if (((int)(NativeSupport.raw(21303, v196))) == 0) {
                v142 = Object.lookup();
                return false;
                v144 = new Class[3];
                v144[0] = MethodHandles.Lookup.class;
                v144[1] = String.class;
                v144[2] = MethodType.class;
                v151 = MethodType.methodType();
                return false;
                v142.findStatic();
                return false;
                v156 = new Class[3];
                v159 = env;
                NativeSupport.raw(a1, v156, 0, Object.class);
                v156[1] = Long.TYPE;
                v156[2] = Long.TYPE;
                v167 = MethodType.methodType();
                v169 = new Object[3];
                v169[0] = v142;
                v169[1] = "\u00f0";
                v169[2] = v167;
                v196 = InternalUtil.invokeMethodHandle();
                v196 = InternalUtil.spreadOf();
                v175 = NewGlobalRef(v196);
                v196 = sub_46EF4360ED20(a1, 21303, v175);
            }
            v126 = new Object[3];
            v126[0] = v83;
            v132 = Long.valueOf();
            v126[1] = v132;
            v133 = Long.valueOf();
            v126[2] = v133;
            v137 = InternalUtil.invokeSpread();
            if (v137 == 0) {
                return false;
            }
            // goto LABEL_113;
        }
        // label LABEL_115:
        v138 = env;
        // goto LABEL_116;
        // label LABEL_114:
        NativeSupport.raw(a1);
        // goto LABEL_115;
        // label LABEL_98:
        v83 = NativeSupport.raw(a1);
        // goto LABEL_99;
        // goto LABEL_97;
        v123 = NativeSupport.raw(a1);
        // goto LABEL_166;
    }

    // native EA: 0x46ef3fdadf10  ((JLa/M4;)I)
    // lift confidence: medium
    private static int lambda$static$0(long arg0, M4 arg1) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v27;
            long v35;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v61;
            long v62;
            long v123;

        if (((int)(NativeSupport.raw(21304, v123))) == 0) {
            v24 = Object.lookup();
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v35 = MethodType.methodType();
            v24.findStatic();
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v24;
            v53[1] = "\u00f0";
            v53[2] = v51;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 21304, v59);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v20.booleanValue();
        if (arg1 != 0) {
            arg1.Ly();
            return 0;
        } else {
            v61 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v62 = NativeSupport.exceptionOccurred();
        // goto LABEL_52;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3fdaf2c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3fdaf2d0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4D01;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (rH.c == 0) {
            // goto LABEL_206;
        }
        v158 = rH.c.get(v9);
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
        if (rH.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= rH.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(rH.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(rH.b, v40, 2);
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
        if (rH.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = rH.d.get(v158);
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
            if (((int)(NativeSupport.raw(21309, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 21309, v119);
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
            if (((int)(NativeSupport.raw(21311, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 21311, v125);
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
                        if (((int)(NativeSupport.raw(21314, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x480072002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 21314, v155);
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
            if (rH.class == 0) {
                // goto LABEL_185;
            }
            if (rH.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (rH.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, rH.class, rH.d);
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
        if (rH.c == 0) {
            // goto LABEL_206;
        }
        v158 = rH.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3fdb1710  ((IJIIJ)I)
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

    // native EA: 0x46ef3fdb17e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = rH.a(v73);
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

    // native EA: 0x46ef3fdb23e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (rH.class == 0) {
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
        if (((int)(NativeSupport.raw(21315, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 21315, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(21316, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 21316, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(21317, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 21317, v86);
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

    // native EA: 0x46ef3fdb3650  ((JJ)I)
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
        if (rH.class == 0) {
            // goto LABEL_138;
        }
        if (rH.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (rH.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= rH.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (rH.f[0] != 0) {
            // goto LABEL_7;
        }
        if (rH.class == 0) {
            // goto LABEL_138;
        }
        if (rH.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (rH.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= rH.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((rH.e[0] != 0) && ((rH.e[0] instanceof String) != 0)) {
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
                    v62 = ((-27) + ((v5 >> 35) & 0x7F)) + ((((-27) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = rH.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (rH.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = rH.e[0].toCharArray();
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
                        if (rH.class == 0) {
                            break;
                        }
                        if (rH.f == 0) {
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
                        if (rH.f == 0) {
                            // goto LABEL_135;
                        }
                        rH.f[(int)v6] = v50;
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

    // native EA: 0x46ef3fdb4510  (()V)
    // lift confidence: low
    private static void a() {
            long v20;
            long v22;
            long v24;
            long v26;
            long v27;
            long v29;
            long v30;
            long v32;
            long v33;
            long v35;
            long v36;
            long v38;
            long v39;
            long v41;
            long v42;
            long v44;
            long v46;
            long v47;
            long v48;
            long v49;
            long v50;
            long v51;
            long v52;
            long v53;
            Object[] v65 = new Object[4];
            Object[] v67 = new Object[5];
            Object[] v70 = new Object[5];
            Object[] v73 = new Object[8];
            Object[] v76 = new Object[9];

        if (((int)(NativeSupport.raw(21318, v53))) != 0) {
            if (rH.e == 0) {
                // goto LABEL_40;
            }
        } else {
            __rdtsc();
            v20 = NativeSupport.newString(&0x26003600380034);
            v53 = v20.intern();
            v22 = NewGlobalRef(v53);
            v53 = sub_46EF4360ED20(env, 21318, v22);
            if (rH.e == 0) {
                // goto LABEL_40;
            }
        }
        rH.e[0] = v53;
        rH.e[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(21319, v52))) != 0) {
            if (rH.f != 0) {
                // goto LABEL_17;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v24 = NativeSupport.newString(stack);
            v52 = v24.intern();
            v26 = NewGlobalRef(v52);
            v52 = sub_46EF4360ED20(env, 21319, v26);
            if (rH.f != 0) {
                // label LABEL_17:
                rH.f[1] = v52;
                if (((int)(NativeSupport.raw(21320, v51))) != 0) {
                } else {
                    __rdtsc();
                    v27 = NativeSupport.newString(&0x760024001B0032);
                    v51 = v27.intern();
                    v29 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 21320, v29);
                }
                rH.e[2] = v51;
                if (((int)(NativeSupport.raw(21321, v50))) != 0) {
                } else {
                    __rdtsc();
                    v30 = NativeSupport.newString(&0x5E005E0003000D);
                    v50 = v30.intern();
                    v32 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 21321, v32);
                }
                rH.e[3] = v50;
                if (((int)(NativeSupport.raw(21322, v49))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v33 = NativeSupport.newString(stack);
                    v49 = v33.intern();
                    v35 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 21322, v35);
                }
                rH.e[4] = v49;
                if (((int)(NativeSupport.raw(21323, v48))) != 0) {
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
                    v36 = NativeSupport.newString(stack);
                    v48 = v36.intern();
                    v38 = NewGlobalRef(v48);
                    v48 = sub_46EF4360ED20(env, 21323, v38);
                }
                rH.e[5] = v48;
                if (((int)(NativeSupport.raw(21324, v47))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v47 = v39.intern();
                    v41 = NewGlobalRef(v47);
                    v47 = sub_46EF4360ED20(env, 21324, v41);
                }
                rH.e[6] = v47;
                if (((int)(NativeSupport.raw(21325, v46))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v46 = v42.intern();
                    v44 = NewGlobalRef(v46);
                    v46 = sub_46EF4360ED20(env, 21325, v44);
                }
                rH.e[7] = v46;
                return;
            }
        }
        // label LABEL_40:
    }

    // native EA: 0x46ef3fdb52e0  ((JJ)Ljava/lang/Class;)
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

        v53 = rH.a(arg0);
        v54 = v53;
        if (rH.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= rH.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((rH.e[0] == 0) || (v15 = rH.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((rH.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (rH.class == 0) {
            // goto LABEL_41;
        }
        if (rH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (rH.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, rH.class, rH.f);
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
        if (rH.class == 0) {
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
        if (rH.class == 0) {
            // goto LABEL_41;
        }
        if (rH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, rH.class, rH.e);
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

    // native EA: 0x46ef3fdb5ac0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3fdb5f40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (rH.class == 0) {
            // goto LABEL_4;
        }
        if (rH.a == 0) {
            // goto LABEL_4;
        }
        v30 = rH.a(arg0);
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
                if (rH.class == 0) {
                    // goto LABEL_4;
                }
                if (rH.b == 0) {
                    // goto LABEL_4;
                }
                v30 = rH.b(v30);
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

    // native EA: 0x46ef3fdb6320  ((JJ)Ljava/lang/reflect/Field;)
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

        if (rH.class == 0) {
            // goto LABEL_4;
        }
        if (rH.a == 0) {
            // goto LABEL_4;
        }
        v150 = rH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rH.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (rH.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= rH.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (rH.e[0] != 0) {
            v16 = rH.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (rH.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (rH.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < rH.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (rH.f[0] != 0) {
                        v150 = rH.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (rH.f[0] != 0) {
                            v150 = rH.f[0].substring(v151);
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
                            if (rH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (rH.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = rH.b(v150);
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
                            if (rH.f[0] != 0) {
                                v150 = rH.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (rH.f[0] != 0) {
                                    v150 = rH.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (rH.f[0] != 0) {
                                        v150 = rH.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = rH.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (rH.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = rH.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (rH.e == 0) {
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
                                                if (rH.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                rH.e[(int)v151] = v124;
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
                                                        if (rH.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (rH.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = rH.b(v150);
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
                                            if (rH.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = rH.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(21326, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 21326, v94);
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
                                                if (((int)(NativeSupport.raw(21327, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 21327, v148);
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
                                            if (rH.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = rH.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = rH.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (rH.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (rH.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = rH.b(&0x1236446003725);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = rH.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (rH.class == 0) {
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
        v108 = rH.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (rH.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = rH.e[0].getKey();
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

    // native EA: 0x46ef3fdb8300  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3fdb8a80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (rH.class == 0) {
            // goto LABEL_4;
        }
        if (rH.a == 0) {
            // goto LABEL_4;
        }
        v37 = rH.a(arg0);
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
                if (rH.class == 0) {
                    // goto LABEL_4;
                }
                if (rH.b == 0) {
                    // goto LABEL_4;
                }
                v37 = rH.b(v37);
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

    // native EA: 0x46ef3fdb8ee0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (rH.class == 0) {
            // goto LABEL_4;
        }
        if (rH.a == 0) {
            // goto LABEL_4;
        }
        v315 = rH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rH.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (rH.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= rH.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((rH.e[0] == 0) || (v16 = rH.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = rH.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (rH.e[0] != 0) {
                v315 = rH.e[0].getKey();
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
        if (rH.class == 0) {
            // goto LABEL_4;
        }
        if (rH.b == 0) {
            // goto LABEL_4;
        }
        v315 = rH.b(v315);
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
                if (rH.class == 0) {
                    // goto LABEL_4;
                }
                if (rH.b == 0) {
                    // goto LABEL_4;
                }
                v315 = rH.b(v315);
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
        if (rH.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (rH.a == 0) {
                // goto LABEL_4;
            }
            v315 = rH.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(21328, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 21328, v105);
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
                v315 = rH.b(&0x1236446003725);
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
                            if (rH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (rH.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = rH.b(v315);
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
                        if (rH.e == 0) {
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
                        if (rH.e == 0) {
                            // goto LABEL_289;
                        }
                        rH.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(21329, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 21329, v172);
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
                        if (((int)(NativeSupport.raw(21330, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 21330, v197);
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
                        if (rH.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = rH.e[0].getName();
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
                        if (rH.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = rH.e[0].getName();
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
                                if (((int)(NativeSupport.raw(21331, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 21331, v223);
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
                        if (rH.class == 0) {
                            // goto LABEL_4;
                        }
                        if (rH.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = rH.b(&0x1236446003725);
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
            if (rH.class == 0) {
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

    // native EA: 0x46ef3fdbc400  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v138 - 250)) > 4) || (((int)v138) == 251)) {
            if (rH.class == 0) {
                // goto LABEL_18;
            }
            if (rH.class == 0) {
                // goto LABEL_18;
            }
            v15 = env;
            if (rH.d == 0) {
                // goto LABEL_44;
            }
            v138 = NativeSupport.raw(a1, rH.class, rH.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v45 = env;
            if (rH.e == 0) {
                // label LABEL_218:
                v46 = NativeSupport.raw(a1);
                // label LABEL_219:
                v27 = env;
                if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v138 = NativeSupport.raw(a1, rH.class, rH.e);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v46 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v66 = env;
            if (rH.a == 0) {
                // goto LABEL_105;
            }
            v139 = NativeSupport.raw(a1, rH.class, rH.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v138 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_216;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v138 == 0) {
                    // goto LABEL_215;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v138 == 240) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v138 == 74) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v138 = arg0.findSpecial(v138);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v45 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (rH.class == 0) {
            // goto LABEL_18;
        }
        if (rH.class == 0) {
            // goto LABEL_18;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, rH.class, rH.c, arg4);
        v19 = env;
        if (rH.e == 0) {
            // label LABEL_196:
            v20 = NativeSupport.raw(a1);
            // label LABEL_197:
            v27 = env;
            if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v105 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v20);
            return null;
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, rH.class, rH.e);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v20 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v49 = env;
        if (rH.a == 0) {
            v20 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v139 = NativeSupport.raw(a1, rH.class, rH.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v138 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
            // goto LABEL_194;
        }
        v138 = v138[v139];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
        if (v53 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v138 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v138 = v138.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v138 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v138 != 0) {
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v138 != 0) {
                        v138 = v138.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v138) {
                            case 250:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 252:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 253:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v138 = arg0.findStaticSetter(v138);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v139 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v139 = v139 - 2;
                            v140 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v119 = new Class[(int)v140];
                            if (v119 == 0) {
                                // goto LABEL_202;
                            }
                            v142 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v123 = env;
                            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v119[(int)v142] = v143;
                            v142 = 1;
                            v119[(int)v142] = Long.TYPE;
                            v129 = env;
                            v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                            return null;
                            // goto LABEL_202;
                            v133 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v27 = env;
                            if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v133 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v123 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v24 = NativeSupport.raw(a1);
        // label LABEL_19:
        v27 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_155;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(21332, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 21332, v92);
        }
        if (v138 == 0) {
            // goto LABEL_155;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(21333, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 21333, v110);
                }
                // goto LABEL_128;
            }
        }
        if (v93 == 0) {
            // goto LABEL_155;
        }
        v139 = v93.toString();
        // label LABEL_128:
        if (v138 == 0) {
            // goto LABEL_155;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(21334, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 21334, v113);
        }
        if (v138 == 0) {
            // goto LABEL_155;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_155;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_155;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_155;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef3fdbe210  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = rH.a(arg0);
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

    // native EA: 0x46ef3fdbe890  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (rH.class == 0) {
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
        if (rH.class == 0) {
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
        if (((int)(NativeSupport.raw(21335, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 21335, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(21336, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 21336, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(21337, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 21337, v79);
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
            super.<init>(v86, rH.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3fdbfa40  (()V)
    // lift confidence: low
    private static void _19b1ce4dc5e40af8690c02a08f79434d() {
            long v14;
            long v15;
            long v26;
            long v31;
            long v36;
            long v40;
            long v42;
            long v44;
            int v45;
            long v48;
            long v50;
            long v51;
            long v53;
            int v55;
            long v58;
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            long v85;
            long v86;
            long v88;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            int v109;
            int v116;
            int v121;
            int v123;
            int v125;
            long v127;
            int v128;
            long v130;
            int v131;
            long v133;
            int v134;
            long v136;
            int v137;
            int v139;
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
            long v158;
            int v159;
            long v166;
            int v171;
            long v172;
            long v174;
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
            int v199;
            long v208;
            long v218;
            long v220;
            int v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v248;
            long v253;
            long v257;
            long v263;
            long v268;
            long v274;
            long v280;
            long v292;
            long v300;
            long v301;
            long v306;
            long v308;
            long v310;
            long v318;
            long v324;
            long v330;
            long v333;
            long v339;
            long v341;
            long v345;
            long v348;
            long v356;
            int v368;
            long v370;
            long v372;
            long v374;
            long v376;
            long v384;
            long v390;
            long v394;
            long v398;
            long v403;
            long v409;
            long v411;
            long v414;
            long v416;
            long v423;
            long v424;
            long v425;
            long v426;
            long v429;
            long v430;
            long v431;
            long v432;
            long v443;
            long v445;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
            long v451;
            int v480;
            Object[] v481 = new Object[2];
            Object[] v483 = new Object[2];
            Object[] v485 = new Object[4];
            Object[] v487 = new Object[4];
            Object[] v488 = new Object[17];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v423 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v423 == 0) {
            // goto LABEL_406;
        }
        v423 = v423.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ze == 0) {
            // goto LABEL_4;
        }
        v423 = odd.Ze(v423);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rH.class == 0) {
            // goto LABEL_4;
        }
        if (rH.a == 0) {
            // goto LABEL_4;
        }
        rH.a = v423;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = rH.a ^ 0x3B73B5FA8787;
        v423 = (int)(((rH.a ^ 0x3B73B5FA8787) >> 32) >>> 32);
        v425.m256i_i64[0] = 0x44B4B6D53AB2;
        v15 = rH.a ^ 0x7FC7032FBD35;
        v424 = rH.a ^ 0x7FC7032FBD35;
        v423 = 8;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v423 = new Object[(int)v423];
        if (v423 == 0) {
            // goto LABEL_4;
        }
        if (rH.e == 0) {
            // goto LABEL_4;
        }
        rH.e = v423;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v423 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v423 = new String[(int)v423];
        if (v423 == 0) {
            // goto LABEL_4;
        }
        if (rH.f == 0) {
            // goto LABEL_4;
        }
        rH.f = v423;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rH.a == 0) {
            // goto LABEL_4;
        }
        rH.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v26 = new HashMap();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        v425.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v26 == 0) {
            // goto LABEL_406;
        }
        super.<init>(v425);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rH.class == 0) {
            // goto LABEL_4;
        }
        if (rH.d == 0) {
            // goto LABEL_4;
        }
        rH.d = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(21338, v451))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v451 = v48.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v50 = NewGlobalRef(v451);
            v31 = sub_46EF4360ED20(a1, 21338, v50);
        }
        v423 = Cipher.getInstance(v31);
        v424 = (int)(((int)(v423 >>> 32)) >>> 32);
        v424 = 2;
        if (((int)(NativeSupport.raw(21339, v450))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v450 = v51.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v53 = NewGlobalRef(v450);
            v36 = sub_46EF4360ED20(a1, 21339, v53);
        }
        v425.m256i_i64[0] = v36;
        v425.m256i_i64[0] = SecretKeyFactory.getInstance(v425);
        v425.m256i_i32[2] = 8;
        v40 = new byte[8];
        v425.m256i_i64[1] = v40;
        if (v40 != 0) {
            v425.m256i_i64[2] = v40;
            v425.m256i_i32[6] = 0;
            v42 = HIBYTE(rH.a);
            v426 = (int)(((int)(v42 >>> 32)) >>> 32);
            v426 = (byte)v42;
            if ((v425.m256i_i32[6] >= v40.length) || (v425.m256i_i32[6] < 0)) {
                // label LABEL_221:
                // goto LABEL_407;
            }
            NativeSupport.setByteArrayRegion(v40, v425.m256i_u32[6], 1, v426);
            while (1) {
                v425.m256i_i64[2] = v425.m256i_i64[1];
                v425.m256i_i32[6] = 1;
                v58 = ((long)(v14 << 8)) >> 56;
                v426 = (int)(((int)(v58 >>> 32)) >>> 32);
                v426 = (byte)v58;
                if (v425.m256i_i64[1] == 0) {
                    break;
                }
                v59 = v425.m256i_i64[1].length;
                if ((v425.m256i_i32[6] >= v59) || (v425.m256i_i32[6] < 0)) {
                    // goto LABEL_221;
                }
                NativeSupport.setByteArrayRegion(v425.m256i_i64[1], v425.m256i_u32[6], 1, v426);
                if (0 < 0xFF) {
                    v55 = 0 + 1;
                } else {
                    v480 = *v425.m256i_i8;
                    *v425.m256i_i8 = v480;
                }
                v425.m256i_i32[4] = ++v45;
                v425.m256i_i32[6] = 8;
                v44 = 8 + 8;
                if (8 == 56) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v425.m256i_i64[2] = new DESKeySpec();
                    if (v425.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v425.m256i_u64[2]) = *(v425.m256i_u64[1]);
                    v425.m256i_i64[1] = v425.m256i_i64[3];
                    v425.m256i_i64[2] = v425.m256i_i64[3];
                    v425.m256i_i64[3] = v425.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v425.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v425.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v425.m256i_i64[0] == 0) {
                        break;
                    }
                    v425.m256i_i64[0] = v425.m256i_i64[0].generateSecret(v425.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v66 = new IvParameterSpec();
                    v425.m256i_i64[1] = v66;
                    if (v66 == 0) {
                        // goto LABEL_4;
                    }
                    v425.m256i_i64[2] = v66;
                    v425.m256i_i32[6] = 8;
                    v425.m256i_i64[3] = new byte[8];
                    if (v425.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v425.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v425.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v423 == 0) {
                        break;
                    }
                    v423.init(v424);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v423 = 6;
                    v71 = new long[6];
                    if (v71 == 0) {
                        // goto LABEL_4;
                    }
                    v423 = 0;
                    if (((int)(NativeSupport.raw(21340, v449))) != 0) {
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
                        v449 = v74.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v76 = NewGlobalRef(v449);
                        v73 = sub_46EF4360ED20(a1, 21340, v76);
                    }
                    v423 = sub_46EF4360F510(a1, v73);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v424 = 0;
                    v425.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_95:
                    v429 = v423;
                    v432 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v73 == 0) {
                        break;
                    }
                    v423 = v73.substring(v424);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(21341, v448))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v86 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v448 = v86.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v88 = NewGlobalRef(v448);
                        v85 = sub_46EF4360ED20(a1, 21341, v88);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v423 != 0) {
                        v423 = v423.getBytes(v85);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v424 = 0;
                        v425.m256i_i64[0] = v423;
                        v425.m256i_i32[2] = 0;
                        if (v423 != 0) {
                            if ((v425.m256i_i32[2] < v423.length) && (v425.m256i_i32[2] >= 0)) {
                                v92 = GetPrimitiveArrayCritical(v423, 0);
                                v425.m256i_i32[0] = *(v92 + v425.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v423, v92, 2);
                                v425.m256i_i64[0] = ((long)v425.m256i_u32[0]) << 56;
                                v425.m256i_i64[1] = v423;
                                v425.m256i_i32[4] = 1;
                                if ((v425.m256i_i32[4] < v423.length) && (v425.m256i_i32[4] >= 0)) {
                                    v94 = GetPrimitiveArrayCritical(v423, 0);
                                    v425.m256i_i32[2] = *(v94 + v425.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v423, v94, 2);
                                    v425.m256i_i64[2] = 2;
                                    v425.m256i_i64[0] = ((long)v425.m256i_u8[8]) << 48;
                                    v425.m256i_i64[1] = v423;
                                    if ((v425.m256i_i32[4] < v423.length) && (v425.m256i_i32[4] >= 0)) {
                                        v96 = GetPrimitiveArrayCritical(v423, 0);
                                        v425.m256i_i32[2] = *(v96 + v425.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v423, v96, 2);
                                        v425.m256i_i64[2] = 3;
                                        v425.m256i_i64[0] = ((long)v425.m256i_u8[8]) << 40;
                                        v425.m256i_i64[1] = v423;
                                        if ((v425.m256i_i32[4] < v423.length) && (v425.m256i_i32[4] >= 0)) {
                                            v98 = GetPrimitiveArrayCritical(v423, 0);
                                            v425.m256i_i32[2] = *(v98 + v425.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v423, v98, 2);
                                            v425.m256i_i64[2] = 4;
                                            v425.m256i_i64[0] = ((long)v425.m256i_u8[8]) << 32;
                                            v425.m256i_i64[1] = v423;
                                            if ((v425.m256i_i32[4] < v423.length) && (v425.m256i_i32[4] >= 0)) {
                                                v100 = GetPrimitiveArrayCritical(v423, 0);
                                                v425.m256i_i32[2] = *(v100 + v425.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v423, v100, 2);
                                                v425.m256i_i64[2] = 5;
                                                v425.m256i_i64[0] = (int)(v425.m256i_i32[2] << 24);
                                                v425.m256i_i64[1] = v423;
                                                if ((v425.m256i_i32[4] < v423.length) && (v425.m256i_i32[4] >= 0)) {
                                                    v102 = GetPrimitiveArrayCritical(v423, 0);
                                                    v425.m256i_i32[2] = *(v102 + v425.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v423, v102, 2);
                                                    v425.m256i_i64[2] = 6;
                                                    v425.m256i_i64[0] = v425.m256i_u8[8] << 16;
                                                    v425.m256i_i64[1] = v423;
                                                    if ((v425.m256i_i32[4] < v423.length) && (v425.m256i_i32[4] >= 0)) {
                                                        v104 = GetPrimitiveArrayCritical(v423, 0);
                                                        v425.m256i_i32[2] = *(v104 + v425.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v423, v104, 2);
                                                        v425.m256i_i64[2] = 7;
                                                        v425.m256i_i64[0] = (int)(v425.m256i_i16[4] << 8);
                                                        v425.m256i_i64[1] = v423;
                                                        if ((v425.m256i_i32[4] < v423.length) && (v425.m256i_i32[4] >= 0)) {
                                                            v106 = GetPrimitiveArrayCritical(v423, 0);
                                                            v425.m256i_i32[2] = *(v106 + v425.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v423, v106, 2);
                                                            v425.m256i_i64[0] = v425.m256i_u8[8];
                                                            v425.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v425.m256i_u64[1]) = *v425.m256i_i8;
                                                            v425.m256i_i64[0] = v425.m256i_i64[2];
                                                            v425.m256i_i32[2] = 8;
                                                            v108 = new byte[8];
                                                            v425.m256i_i64[1] = v108;
                                                            if (v108 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v109 = 0 + 1;
                                                            while (1) {
                                                                v430 = v432;
                                                                v429 = v429;
                                                                v445 = v109;
                                                                v425.m256i_i64[2] = v108;
                                                                v425.m256i_i32[6] = 0;
                                                                v426 = (int)(SHIBYTE(v425.m256i_u64[1]));
                                                                v121 = jni_558(a1);
                                                                if (v425.m256i_i32[6] >= v121) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v108, v425.m256i_u32[6], 1, v426);
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v425.m256i_i32[6] = 1;
                                                                v426 = (int)(SBYTE6(v425.m256i_u64[1]));
                                                                v123 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[6] >= v123) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v425.m256i_i64[1], v425.m256i_u32[6], 1, v426);
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v425.m256i_i32[6] = 2;
                                                                v426 = (int)(SBYTE5(v425.m256i_u64[1]));
                                                                v125 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v425.m256i_i64[1], v425.m256i_u32[6], 1, v426);
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v425.m256i_i32[6] = 3;
                                                                v127 = (int)(v425.m256i_u64[1] >>> 32);
                                                                v127 = SBYTE4(v425.m256i_u64[1]);
                                                                v128 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[6] >= v128) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v425.m256i_i64[1], v425.m256i_u32[6], 1, v127);
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v425.m256i_i32[6] = 4;
                                                                v130 = v425.m256i_u64[1] >> 24;
                                                                v130 = SBYTE3(v425.m256i_u64[1]);
                                                                v131 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[6] >= v131) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v425.m256i_i64[1], v425.m256i_u32[6], 1, v130);
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v425.m256i_i32[6] = 5;
                                                                v133 = v425.m256i_u64[1] >> 16;
                                                                v133 = SBYTE2(v425.m256i_u64[1]);
                                                                v134 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[6] >= v134) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v425.m256i_i64[1], v425.m256i_u32[6], 1, v133);
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v425.m256i_i32[6] = 6;
                                                                v136 = v425.m256i_u64[1] >> 8;
                                                                v136 = SBYTE1(v425.m256i_u64[1]);
                                                                v137 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[6] >= v137) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v425.m256i_i64[1], v425.m256i_u32[6], 1, v136);
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v425.m256i_i32[6] = 7;
                                                                v426 = (int)(((int)(v425.m256i_u64[1] >>> 32)) >>> 32);
                                                                v426 = (byte)v425.m256i_u64[1];
                                                                v139 = v425.m256i_i64[1].length;
                                                                if ((v425.m256i_i32[6] >= v139) || (v425.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v425.m256i_i64[1], v425.m256i_u32[6], 1, v426);
                                                                v425.m256i_i64[1] = v423;
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v425.m256i_i64[1] == 0) {
                                                                    // goto LABEL_406;
                                                                }
                                                                v425.m256i_i64[1] = v425.m256i_i64[1].doFinal(v425.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v425.m256i_i32[4] = 0;
                                                                if (v425.m256i_i64[1] == 0) {
                                                                    // goto LABEL_406;
                                                                }
                                                                v143 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[4] >= v143) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v144 = GetPrimitiveArrayCritical(v425.m256i_i64[1], 0);
                                                                v425.m256i_i32[2] = *(v144 + v425.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v425.m256i_i64[1], v144, 2);
                                                                v425.m256i_i64[1] = ((long)v425.m256i_u32[2]) << 56;
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v425.m256i_i32[6] = 1;
                                                                v145 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[6] >= v145) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v425.m256i_i64[1], 0);
                                                                v425.m256i_i32[4] = *(v146 + v425.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v425.m256i_i64[1], v146, 2);
                                                                v425.m256i_i64[3] = 2;
                                                                v425.m256i_i64[1] = ((long)v425.m256i_u8[16]) << 48;
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v147 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v425.m256i_i64[1], 0);
                                                                v425.m256i_i32[4] = *(v148 + v425.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v425.m256i_i64[1], v148, 2);
                                                                v425.m256i_i64[3] = 3;
                                                                v425.m256i_i64[1] = ((long)v425.m256i_u8[16]) << 40;
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v149 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v425.m256i_i64[1], 0);
                                                                v425.m256i_i32[4] = *(v150 + v425.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v425.m256i_i64[1], v150, 2);
                                                                v425.m256i_i64[3] = 4;
                                                                v425.m256i_i64[1] = ((long)v425.m256i_u8[16]) << 32;
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v151 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[6] >= v151) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v425.m256i_i64[1], 0);
                                                                v425.m256i_i32[4] = *(v152 + v425.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v425.m256i_i64[1], v152, 2);
                                                                v425.m256i_i64[3] = 5;
                                                                v425.m256i_i64[1] = (int)(v425.m256i_i32[4] << 24);
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v153 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[6] >= v153) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v425.m256i_i64[1], 0);
                                                                v425.m256i_i32[4] = *(v154 + v425.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v425.m256i_i64[1], v154, 2);
                                                                v425.m256i_i64[3] = 6;
                                                                v425.m256i_i64[1] = v425.m256i_u8[16] << 16;
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v155 = v425.m256i_i64[1].length;
                                                                if (v425.m256i_i32[6] >= v155) {
                                                                    break;
                                                                }
                                                                if (v425.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v156 = GetPrimitiveArrayCritical(v425.m256i_i64[1], 0);
                                                                v425.m256i_i32[4] = *(v156 + v425.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v425.m256i_i64[1], v156, 2);
                                                                v425.m256i_i64[3] = 7;
                                                                v425.m256i_i64[1] = (int)(v425.m256i_i16[8] << 8);
                                                                v425.m256i_i64[2] = v425.m256i_i64[1];
                                                                v157 = v425.m256i_i64[1].length;
                                                                if ((v425.m256i_i32[6] >= v157) || (v425.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v158 = GetPrimitiveArrayCritical(v425.m256i_i64[1], 0);
                                                                v425.m256i_i32[4] = *(v158 + v425.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v425.m256i_i64[1], v158, 2);
                                                                v425.m256i_i64[3] = 255;
                                                                v425.m256i_i64[1] = v425.m256i_u8[16];
                                                                *(v425.m256i_u64[1]) = *v425.m256i_i8;
                                                                v425.m256i_i64[0] = v425.m256i_i64[2];
                                                                if (0 >= 0xFF) {
                                                                } else {
                                                                    v159 = 0 + 1;
                                                                }
                                                                v443 = v159;
                                                                if (v425.m256i_i32[2] != 0) {
                                                                    if (v71 == 0) {
                                                                        // goto LABEL_406;
                                                                    }
                                                                    if ((((int)v424) >= v71.length) || (((int)v424) < 0)) {
                                                                        // goto LABEL_221;
                                                                    }
                                                                    SetLongArrayRegion(v71, (int)v424, 1, v425.m256i_i64[0]);
                                                                    v423 = v430;
                                                                    v424 = v429;
                                                                    if (((int)v430) < ((int)v429)) {
                                                                        if (((int)v443) == 255) {
                                                                        } else {
                                                                            v55 = v443 + 1;
                                                                        }
                                                                        v424 = v430;
                                                                        v199 = v430 + 8;
                                                                        v425.m256i_i32[0] = v430 + 8;
                                                                        // goto LABEL_95;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(21342, v447))) != 0) {
                                                                    } else {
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
                                                                        v447 = v172.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v174 = NewGlobalRef(v447);
                                                                        v166 = sub_46EF4360ED20(a1, 21342, v174);
                                                                    }
                                                                    v423 = sub_46EF4360F510(a1, v166);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v423 == 0) {
                                                                        // goto LABEL_406;
                                                                    }
                                                                    if ((((int)v166) >= v423.length) || (((int)v166) < 0)) {
                                                                        // goto LABEL_221;
                                                                    }
                                                                    SetLongArrayRegion(v71, (int)v166, 1, v425.m256i_i64[0]);
                                                                    v423 = v430;
                                                                    v424 = v429;
                                                                    if (((int)v430) >= ((int)v429)) {
                                                                        rH.b = v71;
                                                                        v208 = new ConcurrentHashMap();
                                                                        if (v208 != 0) {
                                                                            if (v208 == 0) {
                                                                                // goto LABEL_406;
                                                                            }
                                                                            super.<init>();
                                                                            rH.c = v208;
                                                                            if (((int)(NativeSupport.raw(21344, v431))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v432 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Integer.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Integer.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218 = env;
                                                                                NativeSupport.raw(a1, Integer.class);
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v220 = new Class[1];
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v220[0] = Object.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v443 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (M4.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandleNatives.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v232 = ((long)(new Class[0])) >> 32;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v409 = (int)(v232 >>> 32);
                                                                                v234 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                v409 = 5;
                                                                                v445 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v236 = new Class[1];
                                                                                v236[0] = M4.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v238 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v240 = new Class[6];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v240[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v240[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v240[2] = MethodType.class;
                                                                                v240[3] = MethodType.class;
                                                                                if (MethodHandle.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v240[4] = MethodHandle.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v240[5] = MethodType.class;
                                                                                v248 = MethodType.methodType();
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
                                                                                v430 = v432.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v411 = new Class[0];
                                                                                v253 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v257 = new Object[6];
                                                                                v257[0] = v432;
                                                                                v257[1] = "applyAsInt";
                                                                                v257[2] = v253;
                                                                                v257[3] = v443;
                                                                                v257[4] = v445;
                                                                                v257[5] = v238;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v431 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v431 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v263 = NewGlobalRef(v431);
                                                                                v431 = sub_46EF4360ED20(a1, 21344, v263);
                                                                            }
                                                                            new Object[0];
                                                                            v268 = InternalUtil.invokeSpread();
                                                                            v423 = Comparator.comparingInt(v268);
                                                                            if (v423 == 0) {
                                                                                // goto LABEL_406;
                                                                            }
                                                                            v423 = v423.reversed();
                                                                            if (((int)(NativeSupport.raw(21345, v431))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v274 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Integer.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Integer.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v280 = new Class[1];
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v280[0] = Object.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v430 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (rH.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandleNatives.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v292 = new Class[2];
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v292[0] = Long.TYPE;
                                                                                if (M4.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v292[1] = M4.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v300 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v301 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Integer.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Integer.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v306 = new Class[1];
                                                                                v306[0] = M4.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v308 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v310 = new Class[6];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v310[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v310[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v310[2] = MethodType.class;
                                                                                v310[3] = MethodType.class;
                                                                                if (MethodHandle.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v310[4] = MethodHandle.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v310[5] = MethodType.class;
                                                                                v318 = MethodType.methodType();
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
                                                                                v274.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324 = new Class[1];
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324[0] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v330 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v333 = new Object[6];
                                                                                v333[0] = v274;
                                                                                v333[1] = "applyAsInt";
                                                                                v333[2] = v330;
                                                                                v333[3] = v430;
                                                                                v333[4] = v301;
                                                                                v333[5] = v308;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v431 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v431 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v339 = NewGlobalRef(v431);
                                                                                v431 = sub_46EF4360ED20(a1, 21345, v339);
                                                                            }
                                                                            v341 = new Object[1];
                                                                            v345 = Long.valueOf();
                                                                            v341[0] = v345;
                                                                            v348 = InternalUtil.invokeSpread();
                                                                            if (v423 == 0) {
                                                                                // goto LABEL_406;
                                                                            }
                                                                            v423 = v423.thenComparingInt(v348);
                                                                            if (((int)(NativeSupport.raw(21346, v431))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v445 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Integer.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Integer.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                GetStaticObjectField(Integer.class);
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v356 = new Class[1];
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v356[0] = Object.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v432 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (M4.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandleNatives.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v368 = ((long)(new Class[0])) >> 32;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v414 = (int)(v368 >>> 32);
                                                                                v370 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                v414 = 5;
                                                                                v443 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v372 = new Class[1];
                                                                                v372[0] = M4.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v374 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v376 = new Class[6];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v376[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v376[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v376[2] = MethodType.class;
                                                                                v376[3] = MethodType.class;
                                                                                if (MethodHandle.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v376[4] = MethodHandle.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v376[5] = MethodType.class;
                                                                                v384 = MethodType.methodType();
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
                                                                                v445.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v416 = new Class[0];
                                                                                v390 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v394 = new Object[6];
                                                                                v394[0] = v445;
                                                                                v394[1] = "applyAsInt";
                                                                                v394[2] = v390;
                                                                                v394[3] = v432;
                                                                                v394[4] = v443;
                                                                                v394[5] = v374;
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v431 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v431 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v398 = NewGlobalRef(v431);
                                                                                v431 = sub_46EF4360ED20(a1, 21346, v398);
                                                                            }
                                                                            new Object[0];
                                                                            v403 = InternalUtil.invokeSpread();
                                                                            if (v423 == 0) {
                                                                                // goto LABEL_406;
                                                                            }
                                                                            v423 = v423.thenComparingInt(v403);
                                                                            rH.w = v423;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v443) == 255) {
                                                                    } else {
                                                                        v171 = v443 + 1;
                                                                    }
                                                                }
                                                                v432 = v171;
                                                                v429 = InternalUtil.class;
                                                                v424 = MethodType.methodType;
                                                                v116 = MethodType.methodType + 8;
                                                                v425.m256i_i32[0] = MethodType.methodType + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v73 == 0) {
                                                                    // goto LABEL_406;
                                                                }
                                                                v423 = v73.substring(v424);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(21343, v446))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v177 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v446 = v177.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v179 = NewGlobalRef(v446);
                                                                    v176 = sub_46EF4360ED20(a1, 21343, v179);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v423 == 0) {
                                                                    // goto LABEL_406;
                                                                }
                                                                v423 = v423.getBytes(v176);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v424 = v445;
                                                                v425.m256i_i64[0] = v423;
                                                                v425.m256i_i32[2] = 0;
                                                                if (v423 == 0) {
                                                                    // goto LABEL_406;
                                                                }
                                                                if (v425.m256i_i32[2] >= v423.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v425.m256i_i32[2] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v182 = GetPrimitiveArrayCritical(v423, 0);
                                                                v425.m256i_i32[0] = *(v182 + v425.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v423, v182, 2);
                                                                v425.m256i_i64[0] = ((long)v425.m256i_u32[0]) << 56;
                                                                v425.m256i_i64[1] = v423;
                                                                v425.m256i_i32[4] = 1;
                                                                if (v425.m256i_i32[4] >= v423.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v425.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v184 = GetPrimitiveArrayCritical(v423, 0);
                                                                v425.m256i_i32[2] = *(v184 + v425.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v423, v184, 2);
                                                                v425.m256i_i64[2] = 2;
                                                                v425.m256i_i64[0] = ((long)v425.m256i_u8[8]) << 48;
                                                                v425.m256i_i64[1] = v423;
                                                                if (v425.m256i_i32[4] >= v423.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v425.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v423, 0);
                                                                v425.m256i_i32[2] = *(v186 + v425.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v423, v186, 2);
                                                                v425.m256i_i64[2] = 3;
                                                                v425.m256i_i64[0] = ((long)v425.m256i_u8[8]) << 40;
                                                                v425.m256i_i64[1] = v423;
                                                                if (v425.m256i_i32[4] >= v423.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v425.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v423, 0);
                                                                v425.m256i_i32[2] = *(v188 + v425.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v423, v188, 2);
                                                                v425.m256i_i64[2] = 4;
                                                                v425.m256i_i64[0] = ((long)v425.m256i_u8[8]) << 32;
                                                                v425.m256i_i64[1] = v423;
                                                                if (v425.m256i_i32[4] >= v423.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v425.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v423, 0);
                                                                v425.m256i_i32[2] = *(v190 + v425.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v423, v190, 2);
                                                                v425.m256i_i64[2] = 5;
                                                                v425.m256i_i64[0] = (int)(v425.m256i_i32[2] << 24);
                                                                v425.m256i_i64[1] = v423;
                                                                if (v425.m256i_i32[4] >= v423.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v425.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v423, 0);
                                                                v425.m256i_i32[2] = *(v192 + v425.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v423, v192, 2);
                                                                v425.m256i_i64[2] = 6;
                                                                v425.m256i_i64[0] = v425.m256i_u8[8] << 16;
                                                                v425.m256i_i64[1] = v423;
                                                                if (v425.m256i_i32[4] >= v423.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v425.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v423, 0);
                                                                v425.m256i_i32[2] = *(v194 + v425.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v423, v194, 2);
                                                                v425.m256i_i64[2] = 7;
                                                                v425.m256i_i64[0] = (int)(v425.m256i_i16[4] << 8);
                                                                v425.m256i_i64[1] = v423;
                                                                if ((v425.m256i_i32[4] >= v423.length) || (v425.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v423, 0);
                                                                v425.m256i_i32[2] = *(v196 + v425.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v423, v196, 2);
                                                                *v425.m256i_i8 = v425.m256i_u8[8] | ((int)v425.m256i_u64[0]);
                                                                *(v425.m256i_u64[1]) = *v425.m256i_i8;
                                                                v425.m256i_i64[0] = v425.m256i_i64[2];
                                                                v425.m256i_i32[2] = 8;
                                                                v425.m256i_i64[1] = new byte[8];
                                                                v109 = v445 + 1;
                                                                if (v425.m256i_i64[1] == 0) {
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
                            // goto LABEL_221;
                        }
                    }
                    break;
                }
            }
            // label LABEL_406:
            // label LABEL_407:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
