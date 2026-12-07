package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hD  (readable: TargetLock)
// module: Target Lock
public class hD extends xC {

    private bE E; // La/bE;
    private bN U; // La/bN;
    private AQ O; // La/AQ;
    private CEs I; // La/CEs;
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public hD() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39d0a550  ((La/Yh;)V)
    // lift confidence: low
    public void k(Yh arg0) {
        // lifter exception
        throw new UnsupportedOperationException("native lift failed");
    }

    // native EA: 0x46ef39da3c20  ((La/SI;)Z)
    // lift confidence: low
    public boolean i(SI arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v24;
            long v25;
            long v28;
            long v31;
            long v39;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v65;
            long v66;
            long v68;
            long v71;
            long v73;
            long v75;
            long v82;
            long v87;
            long v90;
            long v98;
            long v100;
            long v106;
            long v110;
            long v112;
            long v115;
            long v116;
            long v122;
            long v123;
            long v127;
            long v129;
            long v130;
            long v131;
            byte v135;
            long v137;
            long v139;
            long v142;
            long v146;
            long v148;
            long v153;
            long v154;
            long v159;
            long v161;
            long v165;
            long v166;
            long v180;
            long v181;
            long v220;
            long v222;
            long v228;
            long v233;
            long v239;

        if (((int)(NativeSupport.raw(46479, v239))) == 0) {
            v28 = Object.lookup();
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v39 = MethodType.methodType();
            v28.findStatic();
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v28;
            v57[1] = "k";
            v57[2] = v55;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 46479, v63);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        if (v22 != 0) {
            // goto LABEL_18;
        }
        // goto LABEL_51;
        v65 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_94;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_51:
        v65 = env;
        v66 = NativeSupport.raw(a1, self, self.I);
        if (v66 == 0) {
            return false;
        }
        // label LABEL_18:
        // goto LABEL_19;
        v24 = env;
        if (NullPointerException.class == 0) {
            // label LABEL_59:
            v68 = NativeSupport.raw(a1);
            // label LABEL_60:
            v71 = env;
            if ((NativeSupport.raw(a1, v68, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(46486, v239))) != 0) {
                    // goto LABEL_140;
                }
                v73 = Object.lookup();
                return false;
                v75 = new Class[3];
                v75[0] = MethodHandles.Lookup.class;
                v75[1] = String.class;
                v75[2] = MethodType.class;
                v82 = MethodType.methodType();
                return false;
                v73.findStatic();
                return false;
                v87 = new Class[3];
                v90 = env;
                NativeSupport.raw(a1, v87, 0, Object.class);
                v87[1] = Long.TYPE;
                v87[2] = Long.TYPE;
                v98 = MethodType.methodType();
                v100 = new Object[3];
                v100[0] = v73;
                v100[1] = "k";
                v100[2] = v98;
                v239 = InternalUtil.invokeMethodHandle();
                v239 = InternalUtil.spreadOf();
                v106 = NewGlobalRef(v239);
                // goto LABEL_182;
            }
            // goto LABEL_152;
            // label LABEL_151:
            NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        v24 = env;
        v25 = NativeSupport.raw(a1, self, self.I);
        v24 = env;
        NativeSupport.raw(a1, v25, arg0);
        return false;
        // goto LABEL_59;
        v68 = NativeSupport.exceptionOccurred();
        // goto LABEL_60;
        // goto LABEL_93;
        // label LABEL_94:
        v110 = NativeSupport.raw(a1);
        // label LABEL_95:
        v112 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
            v131 = env;
            // label LABEL_111:
            v135 = NativeSupport.raw(a1, v110, Pl.class);
            // goto LABEL_138;
        }
        if (((int)(NativeSupport.raw(46480, v239))) != 0) {
            // goto LABEL_98;
        }
        if (Object.class == 0) {
            // goto LABEL_115;
        }
        if (lookup == 0) {
            // goto LABEL_115;
        }
        v137 = Object.lookup();
        // goto LABEL_115;
        v115 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v139 = NativeSupport.raw(a1, 3, Class.class, 0);
        v115 = env;
        // label LABEL_135:
        v130 = NativeSupport.raw(a1);
        // goto LABEL_136;
        NativeSupport.raw(a1, v139, 2, v142);
        if (methodType == 0) {
            // goto LABEL_115;
        }
        v146 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        // goto LABEL_115;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_115;
        }
        v148 = env;
        if (self.findStatic == 0) {
            v130 = NativeSupport.raw(a1);
            // goto LABEL_136;
        }
        v233 = NativeSupport.raw(a1, aBxes);
        v137.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (Pl.class == 0) {
            v180 = NativeSupport.exceptionOccurred();
            // label LABEL_150:
            v181 = env;
            // label LABEL_153:
            NativeSupport.raw(a1, v180);
            return false;
        }
        v153 = env;
        v154 = NativeSupport.raw(a1, 3, Class.class, 0, v233, v146);
        v153 = env;
        NativeSupport.raw(a1, v154, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_134;
        }
        v159 = env;
        if (Long.TYPE == 0) {
            v166 = NativeSupport.raw(a1);
            // goto LABEL_202;
        }
        v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v154[1] = v161;
        v154[2] = Long.TYPE;
        // label LABEL_134:
        // label LABEL_202:
        v131 = env;
        // goto LABEL_111;
        v153 = env;
        v222 = NativeSupport.raw(a1, 3, Object.class, 0, v154);
        v222[0] = v137;
        v222[1] = "k";
        v222[2] = v165;
        v239 = InternalUtil.invokeMethodHandle();
        v239 = InternalUtil.spreadOf();
        v228 = NewGlobalRef(v239);
        v239 = sub_46EF4360ED20(a1, 46480, v228);
        // label LABEL_98:
        v115 = env;
        v116 = NativeSupport.raw(a1, 3, Object.class, 0);
        v116[0] = v166;
        v122 = Long.valueOf();
        v116[1] = v122;
        v123 = Long.valueOf();
        v116[2] = v123;
        v127 = InternalUtil.invokeSpread();
        v129 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v127 != 0) {
                Throw(v127);
            } else {
                v220 = env;
                if (NullPointerException.class == 0) {
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_136;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_115:
        v130 = NativeSupport.exceptionOccurred();
        // goto LABEL_136;
        // goto LABEL_135;
        // goto LABEL_134;
        v166 = NativeSupport.raw(a1);
        // goto LABEL_202;
        // label LABEL_93:
        v110 = NativeSupport.exceptionOccurred();
        // goto LABEL_95;
    }

    // native EA: 0x46ef39da6190  (()La/CEs;)
    // lift confidence: high
    public CEs z() {
            return self.I;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39da6290  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39da62a0  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef39da6a30  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3491;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hD.d == 0) {
            // goto LABEL_206;
        }
        v158 = hD.d.get(v9);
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
        if (hD.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hD.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hD.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hD.c, v40, 2);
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
        if (hD.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hD.f.get(v158);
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
            if (((int)(NativeSupport.raw(46500, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 46500, v119);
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
            if (((int)(NativeSupport.raw(46503, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 46503, v125);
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
                        if (((int)(NativeSupport.raw(46508, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x440068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 46508, v155);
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
            if (hD.class == 0) {
                // goto LABEL_185;
            }
            if (hD.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hD.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hD.class, hD.f);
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
        if (hD.d == 0) {
            // goto LABEL_206;
        }
        v158 = hD.d.putIfAbsent(v9);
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

    // native EA: 0x46ef39da8d40  ((IJIIJ)I)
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

    // native EA: 0x46ef39da8e40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hD.a(v73);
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

    // native EA: 0x46ef39da9a40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hD.class == 0) {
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
        if (((int)(NativeSupport.raw(46519, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 46519, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(46522, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 46522, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(46523, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 46523, v86);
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

    // native EA: 0x46ef39daacb0  ((JJ)I)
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
        if (hD.class == 0) {
            // goto LABEL_138;
        }
        if (hD.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hD.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hD.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hD.h[0] != 0) {
            // goto LABEL_7;
        }
        if (hD.class == 0) {
            // goto LABEL_138;
        }
        if (hD.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hD.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hD.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hD.g[0] != 0) && ((hD.g[0] instanceof String) != 0)) {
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
                    v62 = ((-59) + ((v5 >> 35) & 0x7F)) + ((((-59) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hD.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hD.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hD.g[0].toCharArray();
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
                        if (hD.class == 0) {
                            break;
                        }
                        if (hD.h == 0) {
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
                        if (hD.h == 0) {
                            // goto LABEL_135;
                        }
                        hD.h[(int)v6] = v50;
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

    // native EA: 0x46ef39dabb70  (()V)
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
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            long v219;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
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
            Object[] v407 = new Object[3];
            Object[] v410 = new Object[4];
            Object[] v412 = new Object[4];
            Object[] v414 = new Object[5];
            Object[] v417 = new Object[5];
            Object[] v499 = new Object[8];
            Object[] v532 = new Object[4];
            Object[] v533 = new Object[4];
            Object[] v534 = new Object[4];
            Object[] v535 = new Object[6];
            Object[] v537 = new Object[6];
            Object[] v538 = new Object[6];
            Object[] v539 = new Object[6];
            Object[] v540 = new Object[6];
            Object[] v541 = new Object[6];
            Object[] v542 = new Object[6];
            Object[] v543 = new Object[6];
            Object[] v544 = new Object[6];
            Object[] v545 = new Object[6];
            Object[] v546 = new Object[6];
            Object[] v547 = new Object[6];
            Object[] v548 = new Object[6];
            Object[] v549 = new Object[6];
            Object[] v550 = new Object[13];

        if (((int)(NativeSupport.raw(46530, v324))) != 0) {
            if (hD.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x59003F003E0064);
            v324 = v35.intern();
            v37 = NewGlobalRef(v324);
            v324 = sub_46EF4360ED20(env, 46530, v37);
            if (hD.g != 0) {
                // label LABEL_7:
                hD.g[0] = v324;
                if (((int)(NativeSupport.raw(46531, v323))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x150019001F007C);
                    v323 = v39.intern();
                    v41 = NewGlobalRef(v323);
                    v323 = sub_46EF4360ED20(env, 46531, v41);
                }
                hD.g[1] = v323;
                if (((int)(NativeSupport.raw(46532, v322))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x2C0035002A0044);
                    v322 = v42.intern();
                    v44 = NewGlobalRef(v322);
                    v322 = sub_46EF4360ED20(env, 46532, v44);
                }
                hD.g[2] = v322;
                hD.g[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(46533, v321))) != 0) {
                    if (hD.h != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v321 = v45.intern();
                    v47 = NewGlobalRef(v321);
                    v321 = sub_46EF4360ED20(env, 46533, v47);
                    if (hD.h != 0) {
                        // label LABEL_23:
                        hD.h[3] = v321;
                        if (((int)(NativeSupport.raw(46535, v320))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x1D002700350022);
                            v320 = v48.intern();
                            v50 = NewGlobalRef(v320);
                            v320 = sub_46EF4360ED20(env, 46535, v50);
                        }
                        hD.g[4] = v320;
                        hD.g[5] = Double.TYPE;
                        if (((int)(NativeSupport.raw(46536, v319))) != 0) {
                            if (hD.h != 0) {
                                // label LABEL_36:
                                hD.h[5] = v319;
                                if (((int)(NativeSupport.raw(46537, v318))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x1400620018007E);
                                    v318 = v54.intern();
                                    v56 = NewGlobalRef(v318);
                                    v318 = sub_46EF4360ED20(env, 46537, v56);
                                }
                                hD.g[6] = v318;
                                if (((int)(NativeSupport.raw(46538, v317))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0xD003C00060042);
                                    v317 = v57.intern();
                                    v59 = NewGlobalRef(v317);
                                    v317 = sub_46EF4360ED20(env, 46538, v59);
                                }
                                hD.g[7] = v317;
                                if (((int)(NativeSupport.raw(46540, v316))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v60 = NativeSupport.newString(stack);
                                    v316 = v60.intern();
                                    v62 = NewGlobalRef(v316);
                                    v316 = sub_46EF4360ED20(env, 46540, v62);
                                }
                                hD.g[8] = v316;
                                if (((int)(NativeSupport.raw(46541, v315))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x51003C0078003A);
                                    v315 = v63.intern();
                                    v65 = NewGlobalRef(v315);
                                    v315 = sub_46EF4360ED20(env, 46541, v65);
                                }
                                hD.g[9] = v315;
                                if (((int)(NativeSupport.raw(46542, v314))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v314 = v66.intern();
                                    v68 = NewGlobalRef(v314);
                                    v314 = sub_46EF4360ED20(env, 46542, v68);
                                }
                                hD.g[10] = v314;
                                if (((int)(NativeSupport.raw(46544, v313))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x440064001B0051);
                                    v313 = v69.intern();
                                    v71 = NewGlobalRef(v313);
                                    v313 = sub_46EF4360ED20(env, 46544, v71);
                                }
                                hD.g[11] = v313;
                                if (((int)(NativeSupport.raw(46545, v312))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&2883691);
                                    v312 = v72.intern();
                                    v74 = NewGlobalRef(v312);
                                    v312 = sub_46EF4360ED20(env, 46545, v74);
                                }
                                hD.g[12] = v312;
                                if (((int)(NativeSupport.raw(46546, v311))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0xF000900320046);
                                    v311 = v75.intern();
                                    v77 = NewGlobalRef(v311);
                                    v311 = sub_46EF4360ED20(env, 46546, v77);
                                }
                                hD.g[13] = v311;
                                if (((int)(NativeSupport.raw(46547, v310))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x52004000110000);
                                    v310 = v78.intern();
                                    v80 = NewGlobalRef(v310);
                                    v310 = sub_46EF4360ED20(env, 46547, v80);
                                }
                                hD.g[14] = v310;
                                if (((int)(NativeSupport.raw(46548, v309))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x3700310074004D);
                                    v309 = v81.intern();
                                    v83 = NewGlobalRef(v309);
                                    v309 = sub_46EF4360ED20(env, 46548, v83);
                                }
                                hD.g[15] = v309;
                                if (((int)(NativeSupport.raw(46549, v308))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x61004200270027);
                                    v308 = v85.intern();
                                    v87 = NewGlobalRef(v308);
                                    v308 = sub_46EF4360ED20(env, 46549, v87);
                                }
                                hD.g[16] = v308;
                                if (((int)(NativeSupport.raw(46551, v307))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x2D0063001C000C);
                                    v307 = v89.intern();
                                    v91 = NewGlobalRef(v307);
                                    v307 = sub_46EF4360ED20(env, 46551, v91);
                                }
                                hD.g[17] = v307;
                                if (((int)(NativeSupport.raw(46552, v306))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x38000A0068006F);
                                    v306 = v93.intern();
                                    v95 = NewGlobalRef(v306);
                                    v306 = sub_46EF4360ED20(env, 46552, v95);
                                }
                                hD.g[18] = v306;
                                if (((int)(NativeSupport.raw(46553, v305))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x12004F006A0027);
                                    v305 = v97.intern();
                                    v99 = NewGlobalRef(v305);
                                    v305 = sub_46EF4360ED20(env, 46553, v99);
                                }
                                hD.g[19] = v305;
                                hD.g[20] = Float.TYPE;
                                if (((int)(NativeSupport.raw(46554, v304))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v108 = NativeSupport.newString(stack);
                                    v304 = v108.intern();
                                    v110 = NewGlobalRef(v304);
                                    v304 = sub_46EF4360ED20(env, 46554, v110);
                                }
                                if (hD.h != 0) {
                                    hD.h[20] = v304;
                                    if (((int)(NativeSupport.raw(46556, v303))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x7B005100230063);
                                        v303 = v112.intern();
                                        v114 = NewGlobalRef(v303);
                                        v303 = sub_46EF4360ED20(env, 46556, v114);
                                    }
                                    hD.g[21] = v303;
                                    if (((int)(NativeSupport.raw(46557, v302))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        v302 = v116.intern();
                                        v118 = NewGlobalRef(v302);
                                        v302 = sub_46EF4360ED20(env, 46557, v118);
                                    }
                                    hD.g[22] = v302;
                                    if (((int)(NativeSupport.raw(46558, v301))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&7012420);
                                        v301 = v120.intern();
                                        v122 = NewGlobalRef(v301);
                                        v301 = sub_46EF4360ED20(env, 46558, v122);
                                    }
                                    hD.g[23] = v301;
                                    if (((int)(NativeSupport.raw(46559, v300))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x5F002A0038004B);
                                        v300 = v124.intern();
                                        v126 = NewGlobalRef(v300);
                                        v300 = sub_46EF4360ED20(env, 46559, v126);
                                    }
                                    hD.g[24] = v300;
                                    if (((int)(NativeSupport.raw(46562, v299))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x65003B00460008);
                                        v299 = v128.intern();
                                        v130 = NewGlobalRef(v299);
                                        v299 = sub_46EF4360ED20(env, 46562, v130);
                                    }
                                    hD.g[25] = v299;
                                    if (((int)(NativeSupport.raw(46563, v298))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v132 = NativeSupport.newString(&2949162);
                                        v298 = v132.intern();
                                        v134 = NewGlobalRef(v298);
                                        v298 = sub_46EF4360ED20(env, 46563, v134);
                                    }
                                    hD.g[26] = v298;
                                    hD.g[27] = Boolean.TYPE;
                                    if (((int)(NativeSupport.raw(46564, v297))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v143 = NativeSupport.newString(stack);
                                        v297 = v143.intern();
                                        v145 = NewGlobalRef(v297);
                                        v297 = sub_46EF4360ED20(env, 46564, v145);
                                    }
                                    if (hD.h != 0) {
                                        hD.h[27] = v297;
                                        if (((int)(NativeSupport.raw(46566, v296))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v147 = NativeSupport.newString(&0x430036006B0019);
                                            v296 = v147.intern();
                                            v149 = NewGlobalRef(v296);
                                            v296 = sub_46EF4360ED20(env, 46566, v149);
                                        }
                                        hD.g[28] = v296;
                                        if (((int)(NativeSupport.raw(46568, v295))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v151 = NativeSupport.newString(&0x720056002D0046);
                                            v295 = v151.intern();
                                            v153 = NewGlobalRef(v295);
                                            v295 = sub_46EF4360ED20(env, 46568, v153);
                                        }
                                        hD.g[29] = v295;
                                        if (((int)(NativeSupport.raw(46569, v294))) != 0) {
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
                                            v155 = NativeSupport.newString(&0x42007E001B0071);
                                            v294 = v155.intern();
                                            v157 = NewGlobalRef(v294);
                                            v294 = sub_46EF4360ED20(env, 46569, v157);
                                        }
                                        hD.g[30] = v294;
                                        if (((int)(NativeSupport.raw(46570, v293))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(stack);
                                            v293 = v159.intern();
                                            v161 = NewGlobalRef(v293);
                                            v293 = sub_46EF4360ED20(env, 46570, v161);
                                        }
                                        hD.g[31] = v293;
                                        if (((int)(NativeSupport.raw(46572, v292))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v292 = v163.intern();
                                            v165 = NewGlobalRef(v292);
                                            v292 = sub_46EF4360ED20(env, 46572, v165);
                                        }
                                        hD.g[32] = v292;
                                        if (((int)(NativeSupport.raw(46574, v291))) != 0) {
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
                                            v167 = NativeSupport.newString(&0x2F004C006E0077);
                                            v291 = v167.intern();
                                            v169 = NewGlobalRef(v291);
                                            v291 = sub_46EF4360ED20(env, 46574, v169);
                                        }
                                        hD.g[33] = v291;
                                        if (((int)(NativeSupport.raw(46575, v290))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v171 = NativeSupport.newString(stack);
                                            v290 = v171.intern();
                                            v173 = NewGlobalRef(v290);
                                            v290 = sub_46EF4360ED20(env, 46575, v173);
                                        }
                                        hD.g[34] = v290;
                                        if (((int)(NativeSupport.raw(46577, v289))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(stack);
                                            v289 = v175.intern();
                                            v177 = NewGlobalRef(v289);
                                            v289 = sub_46EF4360ED20(env, 46577, v177);
                                        }
                                        hD.g[35] = v289;
                                        if (((int)(NativeSupport.raw(46578, v288))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v179 = NativeSupport.newString(stack);
                                            v288 = v179.intern();
                                            v181 = NewGlobalRef(v288);
                                            v288 = sub_46EF4360ED20(env, 46578, v181);
                                        }
                                        hD.g[36] = v288;
                                        if (((int)(NativeSupport.raw(46580, v287))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v287 = v183.intern();
                                            v185 = NewGlobalRef(v287);
                                            v287 = sub_46EF4360ED20(env, 46580, v185);
                                        }
                                        hD.g[37] = v287;
                                        if (((int)(NativeSupport.raw(46581, v286))) != 0) {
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
                                            v187 = NativeSupport.newString(&0x2E004C00700059);
                                            v286 = v187.intern();
                                            v189 = NewGlobalRef(v286);
                                            v286 = sub_46EF4360ED20(env, 46581, v189);
                                        }
                                        hD.g[38] = v286;
                                        if (((int)(NativeSupport.raw(46584, v285))) != 0) {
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
                                            v191 = NativeSupport.newString(stack);
                                            v285 = v191.intern();
                                            v193 = NewGlobalRef(v285);
                                            v285 = sub_46EF4360ED20(env, 46584, v193);
                                        }
                                        hD.g[39] = v285;
                                        if (((int)(NativeSupport.raw(46589, v284))) != 0) {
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
                                            v195 = NativeSupport.newString(&0x230052001C0010);
                                            v284 = v195.intern();
                                            v197 = NewGlobalRef(v284);
                                            v284 = sub_46EF4360ED20(env, 46589, v197);
                                        }
                                        hD.g[40] = v284;
                                        if (((int)(NativeSupport.raw(46592, v283))) != 0) {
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
                                            v199 = NativeSupport.newString(&0x21000C00100067);
                                            v283 = v199.intern();
                                            v201 = NewGlobalRef(v283);
                                            v283 = sub_46EF4360ED20(env, 46592, v201);
                                        }
                                        hD.g[41] = v283;
                                        if (((int)(NativeSupport.raw(46595, v282))) != 0) {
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
                                            v203 = NativeSupport.newString(&0x47005600110063);
                                            v282 = v203.intern();
                                            v205 = NewGlobalRef(v282);
                                            v282 = sub_46EF4360ED20(env, 46595, v205);
                                        }
                                        hD.g[42] = v282;
                                        if (((int)(NativeSupport.raw(46598, v281))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v281 = v207.intern();
                                            v209 = NewGlobalRef(v281);
                                            v281 = sub_46EF4360ED20(env, 46598, v209);
                                        }
                                        hD.g[43] = v281;
                                        if (((int)(NativeSupport.raw(46601, v280))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v211 = NativeSupport.newString(stack);
                                            v280 = v211.intern();
                                            v213 = NewGlobalRef(v280);
                                            v280 = sub_46EF4360ED20(env, 46601, v213);
                                        }
                                        hD.g[44] = v280;
                                        if (((int)(NativeSupport.raw(46603, v279))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v215 = NativeSupport.newString(stack);
                                            v279 = v215.intern();
                                            v217 = NewGlobalRef(v279);
                                            v279 = sub_46EF4360ED20(env, 46603, v217);
                                        }
                                        hD.g[45] = v279;
                                        if (((int)(NativeSupport.raw(46605, v278))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v219 = NativeSupport.newString(stack);
                                            v278 = v219.intern();
                                            v221 = NewGlobalRef(v278);
                                            v278 = sub_46EF4360ED20(env, 46605, v221);
                                        }
                                        hD.g[46] = v278;
                                        if (((int)(NativeSupport.raw(46607, v277))) != 0) {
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
                                            v223 = NativeSupport.newString(&0x7C004700350052);
                                            v277 = v223.intern();
                                            v225 = NewGlobalRef(v277);
                                            v277 = sub_46EF4360ED20(env, 46607, v225);
                                        }
                                        hD.g[47] = v277;
                                        if (((int)(NativeSupport.raw(46610, v276))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v227 = NativeSupport.newString(stack);
                                            v276 = v227.intern();
                                            v229 = NewGlobalRef(v276);
                                            v276 = sub_46EF4360ED20(env, 46610, v229);
                                        }
                                        hD.g[48] = v276;
                                        if (((int)(NativeSupport.raw(46613, v275))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v231 = NativeSupport.newString(stack);
                                            v275 = v231.intern();
                                            v233 = NewGlobalRef(v275);
                                            v275 = sub_46EF4360ED20(env, 46613, v233);
                                        }
                                        hD.g[49] = v275;
                                        if (((int)(NativeSupport.raw(46615, v274))) != 0) {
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
                                            v235 = NativeSupport.newString(&0x4F00000030002B);
                                            v274 = v235.intern();
                                            v237 = NewGlobalRef(v274);
                                            v274 = sub_46EF4360ED20(env, 46615, v237);
                                        }
                                        hD.g[50] = v274;
                                        if (((int)(NativeSupport.raw(46619, v273))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v239 = NativeSupport.newString(stack);
                                            v273 = v239.intern();
                                            v241 = NewGlobalRef(v273);
                                            v273 = sub_46EF4360ED20(env, 46619, v241);
                                        }
                                        hD.g[51] = v273;
                                        if (((int)(NativeSupport.raw(46621, v272))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v243 = NativeSupport.newString(stack);
                                            v272 = v243.intern();
                                            v245 = NewGlobalRef(v272);
                                            v272 = sub_46EF4360ED20(env, 46621, v245);
                                        }
                                        hD.g[52] = v272;
                                        if (((int)(NativeSupport.raw(46624, v271))) != 0) {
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
                                            v247 = NativeSupport.newString(&0xC004400370008);
                                            v271 = v247.intern();
                                            v249 = NewGlobalRef(v271);
                                            v271 = sub_46EF4360ED20(env, 46624, v249);
                                        }
                                        hD.g[53] = v271;
                                        if (((int)(NativeSupport.raw(46627, v270))) != 0) {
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
                                            v251 = NativeSupport.newString(&0x20005600520008);
                                            v270 = v251.intern();
                                            v253 = NewGlobalRef(v270);
                                            v270 = sub_46EF4360ED20(env, 46627, v253);
                                        }
                                        hD.g[54] = v270;
                                        if (((int)(NativeSupport.raw(46631, v269))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v255 = NativeSupport.newString(stack);
                                            v269 = v255.intern();
                                            v257 = NewGlobalRef(v269);
                                            v269 = sub_46EF4360ED20(env, 46631, v257);
                                        }
                                        hD.g[55] = v269;
                                        if (((int)(NativeSupport.raw(46633, v268))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v259 = NativeSupport.newString(stack);
                                            v268 = v259.intern();
                                            v261 = NewGlobalRef(v268);
                                            v268 = sub_46EF4360ED20(env, 46633, v261);
                                        }
                                        hD.g[56] = v268;
                                        if (((int)(NativeSupport.raw(46636, v267))) != 0) {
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
                                            v263 = NativeSupport.newString(&0x7C005300400022);
                                            v267 = v263.intern();
                                            v265 = NewGlobalRef(v267);
                                            v267 = sub_46EF4360ED20(env, 46636, v265);
                                        }
                                        hD.g[57] = v267;
                                        return;
                                    }
        }
                                // label LABEL_240:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v51 = NativeSupport.newString(stack);
                            v319 = v51.intern();
                            v53 = NewGlobalRef(v319);
                            v319 = sub_46EF4360ED20(env, 46536, v53);
                            if (hD.h != 0) {
                                // goto LABEL_36;
                            }
                        }
                        // goto LABEL_240;
                    }
                }
                // goto LABEL_240;
            }
        }
        // goto LABEL_240;
    }

    // native EA: 0x46ef39db1a40  ((JJ)Ljava/lang/Class;)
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

        v53 = hD.a(arg0);
        v54 = v53;
        if (hD.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hD.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hD.g[0] == 0) || (v15 = hD.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hD.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hD.class == 0) {
            // goto LABEL_41;
        }
        if (hD.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hD.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hD.class, hD.h);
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
        if (hD.class == 0) {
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
        if (hD.class == 0) {
            // goto LABEL_41;
        }
        if (hD.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hD.class, hD.g);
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

    // native EA: 0x46ef39db2220  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39db26a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hD.class == 0) {
            // goto LABEL_4;
        }
        if (hD.a == 0) {
            // goto LABEL_4;
        }
        v30 = hD.a(arg0);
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
                if (hD.class == 0) {
                    // goto LABEL_4;
                }
                if (hD.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hD.b(v30);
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

    // native EA: 0x46ef39db2a80  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hD.class == 0) {
            // goto LABEL_4;
        }
        if (hD.a == 0) {
            // goto LABEL_4;
        }
        v150 = hD.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hD.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hD.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hD.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hD.g[0] != 0) {
            v16 = hD.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hD.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hD.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hD.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hD.h[0] != 0) {
                        v150 = hD.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hD.h[0] != 0) {
                            v150 = hD.h[0].substring(v151);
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
                            if (hD.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hD.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hD.b(v150);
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
                            if (hD.h[0] != 0) {
                                v150 = hD.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hD.h[0] != 0) {
                                    v150 = hD.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hD.h[0] != 0) {
                                        v150 = hD.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hD.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hD.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hD.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hD.g == 0) {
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
                                                if (hD.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hD.g[(int)v151] = v124;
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
                                                        if (hD.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hD.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hD.b(v150);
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
                                            if (hD.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hD.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(46561, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 46561, v94);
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
                                                if (((int)(NativeSupport.raw(46565, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 46565, v148);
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
                                            if (hD.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hD.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hD.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hD.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hD.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hD.b(&0x22FA1EBDDB799);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hD.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hD.class == 0) {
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
        v108 = hD.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hD.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hD.g[0].getKey();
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

    // native EA: 0x46ef39db4a60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39db51e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hD.class == 0) {
            // goto LABEL_4;
        }
        if (hD.a == 0) {
            // goto LABEL_4;
        }
        v37 = hD.a(arg0);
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
                if (hD.class == 0) {
                    // goto LABEL_4;
                }
                if (hD.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hD.b(v37);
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

    // native EA: 0x46ef39db5640  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hD.class == 0) {
            // goto LABEL_4;
        }
        if (hD.a == 0) {
            // goto LABEL_4;
        }
        v315 = hD.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hD.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hD.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hD.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hD.g[0] == 0) || (v16 = hD.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hD.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hD.g[0] != 0) {
                v315 = hD.g[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (hD.class == 0) {
            // goto LABEL_4;
        }
        if (hD.b == 0) {
            // goto LABEL_4;
        }
        v315 = hD.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (hD.class == 0) {
                    // goto LABEL_4;
                }
                if (hD.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hD.b(v315);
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
        if (hD.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hD.a == 0) {
                // goto LABEL_4;
            }
            v315 = hD.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(46583, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 46583, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hD.b(&0x22FA1EBDDB799);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (hD.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hD.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hD.b(v315);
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
                        if (hD.g == 0) {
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
                        if (hD.g == 0) {
                            // goto LABEL_289;
                        }
                        hD.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(46585, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 46585, v172);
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
                        if (((int)(NativeSupport.raw(46588, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 46588, v197);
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
                        if (hD.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hD.g[0].getName();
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
                        if (hD.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hD.g[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(46593, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 46593, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (hD.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hD.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hD.b(&0x22FA1EBDDB799);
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
            if (hD.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.g == 0) {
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
        if (Class.g == 0) {
            // goto LABEL_289;
        }
        Class.g[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef39db8b60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 206) {
            if ((((int)v138) != 79) && (((int)v138) != 100)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 250) || (((int)v138) == 207)) {
            // label LABEL_11:
            if (hD.class == 0) {
                // goto LABEL_22;
            }
            if (hD.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (hD.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, hD.class, hD.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (hD.g == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, hD.class, hD.g);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (hD.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, hD.class, hD.a, arg4);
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
                        case 100:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 250:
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
        if (hD.class == 0) {
            // goto LABEL_22;
        }
        if (hD.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, hD.class, hD.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (hD.g == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, hD.class, hD.g);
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
        if (hD.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, hD.class, hD.a, arg4);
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
                                if (v138 == 107) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 111) {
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
        if (((int)(NativeSupport.raw(46625, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 46625, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(46626, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 46626, v110);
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
        if (((int)(NativeSupport.raw(46629, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 46629, v113);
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

    // native EA: 0x46ef39dba970  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hD.a(arg0);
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

    // native EA: 0x46ef39dbaff0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hD.class == 0) {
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
        if (hD.class == 0) {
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
        if (((int)(NativeSupport.raw(46641, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 46641, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(46642, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 46642, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(46644, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 46644, v79);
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
            super.<init>(v86, hD.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39dbc1a0  (()V)
    // lift confidence: low
    private static void _c92e7eccea4e410f277f393d89269caf() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v65;
            int v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v88;
            long v93;
            long v94;
            long v96;
            long v101;
            long v102;
            long v104;
            long v108;
            long v111;
            int v112;
            long v116;
            int v117;
            long v124;
            long v129;
            long v131;
            long v132;
            long v134;
            long v144;
            long v145;
            long v147;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            int v168;
            int v177;
            int v182;
            int v184;
            int v186;
            long v188;
            int v189;
            long v191;
            int v192;
            long v194;
            int v195;
            long v197;
            int v198;
            int v200;
            int v204;
            long v205;
            int v206;
            long v207;
            int v208;
            long v209;
            int v210;
            long v211;
            int v212;
            long v213;
            int v214;
            long v215;
            int v216;
            long v217;
            int v218;
            long v219;
            int v224;
            long v231;
            long v236;
            long v238;
            long v240;
            long v241;
            long v243;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            int v264;
            int v267;
            long v276;
            long v283;
            long v284;
            long v285;
            long v286;
            long v290;
            long v291;
            long v304;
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
            int v363;
            int v366;
            Object[] v367 = new Object[2];
            Object[] v369 = new Object[2];
            Object[] v371 = new Object[2];
            Object[] v373 = new Object[2];
            Object[] v374 = new Object[4];
            Object[] v376 = new Object[4];
            Object[] v377 = new Object[6];
            Object[] v378 = new Object[91];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v283 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v283 == 0) {
            // goto LABEL_317;
        }
        v283 = v283.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Vy == 0) {
            // goto LABEL_4;
        }
        v283 = odd.Vy(v283);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hD.class == 0) {
            // goto LABEL_4;
        }
        if (hD.a == 0) {
            // goto LABEL_4;
        }
        hD.a = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v283 = 58;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v283 = new Object[(int)v283];
        if (v283 == 0) {
            // goto LABEL_4;
        }
        if (hD.g == 0) {
            // goto LABEL_4;
        }
        hD.g = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v283 = 58;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v283 = new String[(int)v283];
        if (v283 == 0) {
            // goto LABEL_4;
        }
        if (hD.h == 0) {
            // goto LABEL_4;
        }
        hD.h = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hD.a == 0) {
            // goto LABEL_4;
        }
        hD.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hD.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = hD.a ^ 0x7F5ACEC9EB14;
        if (((int)(NativeSupport.raw(46655, v316))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v316 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v316);
            v24 = sub_46EF4360ED20(env, 46655, v44);
        }
        v283 = Cipher.getInstance(v24);
        v284 = (int)(((int)(v283 >>> 32)) >>> 32);
        v284 = 2;
        if (((int)(NativeSupport.raw(46658, v315))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v315 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v315);
            v29 = sub_46EF4360ED20(env, 46658, v47);
        }
        v285.m256i_i64[0] = v29;
        v285.m256i_i64[0] = SecretKeyFactory.getInstance(v285);
        v285.m256i_i32[2] = 8;
        v33 = new byte[8];
        v285.m256i_i64[1] = v33;
        if (v33 != 0) {
            v285.m256i_i64[2] = v33;
            v285.m256i_i32[6] = 0;
            v35 = HIBYTE(hD.a);
            v286 = (int)(((int)(v35 >>> 32)) >>> 32);
            v304 = (byte)v35;
            v286 = (byte)v35;
            if ((v285.m256i_i32[6] >= v33.length) || (v285.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v285.m256i_u32[6], 1, v286);
            do {
                v285.m256i_i64[2] = v285.m256i_i64[1];
                v285.m256i_i32[6] = 1;
                v286 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v285.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v52 = v285.m256i_i64[1].length;
                if ((v285.m256i_i32[6] >= v52) || (v285.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v286);
                if (0 >= 0xFF) {
                    v366 = *v285.m256i_i8;
                    *v285.m256i_i8 = v366;
                } else {
                    v49 = 0 + 1;
                }
                v285.m256i_i32[4] = ++v39;
                v285.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i64[2] = new DESKeySpec();
            if (v285.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v285.m256i_u64[2]) = *(v285.m256i_u64[1]);
            v285.m256i_i64[1] = v285.m256i_i64[3];
            v285.m256i_i64[2] = v285.m256i_i64[3];
            v285.m256i_i64[3] = v285.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v285.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v285.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v285.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v285.m256i_i64[0] = v285.m256i_i64[0].generateSecret(v285.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v285.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i64[2] = v59;
            v285.m256i_i32[6] = 8;
            v285.m256i_i64[3] = new byte[8];
            if (v285.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v285.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v285.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v283 == 0) {
                // goto LABEL_317;
            }
            v283.init(v284);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(46661, v314))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v77 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v314 = v77.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v79 = NewGlobalRef(v314);
                v64 = sub_46EF4360ED20(env, 46661, v79);
            }
            v284 = -1;
            if (((int)(NativeSupport.raw(46662, v313))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v80 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v313 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v313);
                v65 = sub_46EF4360ED20(env, 46662, v82);
            }
            v285.m256i_i64[0] = v65;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v64 == 0) {
                // goto LABEL_317;
            }
            v284 = v64.getBytes(v285);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v285.m256i_i64[0] = v284;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v283 == 0) {
                // goto LABEL_317;
            }
            v284 = v283.doFinal(v285);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hD.class == 0) {
                // goto LABEL_4;
            }
            if (hD.a == 0) {
                // goto LABEL_4;
            }
            v284 = hD.a(v284);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v284 == 0) {
                // goto LABEL_317;
            }
            v284 = v284.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v49 == 255) {
            } else {
                v76 = v49 + 1;
            }
            if (hD.class == 0) {
                // goto LABEL_4;
            }
            if (hD.b == 0) {
                // goto LABEL_4;
            }
            hD.b = v284;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v88 = new HashMap();
            if (v88 == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v88 == 0) {
                // goto LABEL_317;
            }
            super.<init>(v285);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hD.class == 0) {
                // goto LABEL_4;
            }
            if (hD.f == 0) {
                // goto LABEL_4;
            }
            hD.f = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(46665, v312))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v94 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v312 = v94.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v96 = NewGlobalRef(v312);
                v93 = sub_46EF4360ED20(env, 46665, v96);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v283 = Cipher.getInstance(v93);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v284 = (int)(((int)(v283 >>> 32)) >>> 32);
            v284 = 2;
            if (((int)(NativeSupport.raw(46667, v311))) != 0) {
            } else {
                __rdtsc();
                v102 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v311 = v102.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v104 = NewGlobalRef(v311);
                v101 = sub_46EF4360ED20(env, 46667, v104);
            }
            v285.m256i_i64[0] = v101;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i64[0] = SecretKeyFactory.getInstance(v285);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v285.m256i_i32[2] = 8;
            v108 = new byte[8];
            v285.m256i_i64[1] = v108;
            if (v108 == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i64[2] = v108;
            v285.m256i_i32[6] = 0;
            v286 = __PAIR64__((int)(v35 >>> 32), v304);
            if ((v285.m256i_i32[6] >= v108.length) || (v285.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_318;
            }
            NativeSupport.setByteArrayRegion(v108, v285.m256i_u32[6], 1, v286);
            do {
                v285.m256i_i64[2] = v285.m256i_i64[1];
                v285.m256i_i32[6] = 1;
                v116 = ((long)(v23 << 8)) >> 56;
                v286 = (int)(((int)(v116 >>> 32)) >>> 32);
                v286 = (byte)v116;
                if (v285.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v117 = v285.m256i_i64[1].length;
                if ((v285.m256i_i32[6] >= v117) || (v285.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v286);
                if (v76 >= 0xFF) {
                    v363 = *v285.m256i_i8;
                    *v285.m256i_i8 = v363;
                } else {
                    ++v76;
                }
                v285.m256i_i32[4] = ++v112;
                v285.m256i_i32[6] = 8;
                v111 = 8 + 8;
            } while (v111 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i64[2] = new DESKeySpec();
            if (v285.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v285.m256i_u64[2]) = *(v285.m256i_u64[1]);
            v285.m256i_i64[1] = v285.m256i_i64[3];
            v285.m256i_i64[2] = v285.m256i_i64[3];
            v285.m256i_i64[3] = v285.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v285.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v285.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v285.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v285.m256i_i64[0] = v285.m256i_i64[0].generateSecret(v285.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v124 = new IvParameterSpec();
            v285.m256i_i64[1] = v124;
            if (v124 == 0) {
                // goto LABEL_4;
            }
            v285.m256i_i64[2] = v124;
            v285.m256i_i32[6] = 8;
            v285.m256i_i64[3] = new byte[8];
            if (v285.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v285.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v285.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v283 == 0) {
                // goto LABEL_317;
            }
            v283.init(v284);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v283 = 43;
            v129 = new long[43];
            if (v129 == 0) {
                // goto LABEL_4;
            }
            v283 = 0;
            if (((int)(NativeSupport.raw(46669, v310))) != 0) {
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
                v132 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v310 = v132.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v134 = NewGlobalRef(v310);
                v131 = sub_46EF4360ED20(env, 46669, v134);
            }
            v283 = sub_46EF4360F510(env, v131);
            v284 = 0;
            v285.m256i_i32[0] = 8;
            // label LABEL_178:
            v291 = v283;
            v290 = 8;
            if (v131 == 0) {
                // goto LABEL_317;
            }
            v283 = v131.substring(v284);
            if (((int)(NativeSupport.raw(46685, v309))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v145 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v309 = v145.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v147 = NewGlobalRef(v309);
                v144 = sub_46EF4360ED20(env, 46685, v147);
            }
            if (v283 != 0) {
                v283 = v283.getBytes(v144);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v284 = 0;
                v285.m256i_i64[0] = v283;
                v285.m256i_i32[2] = 0;
                if (v283 != 0) {
                    if ((v285.m256i_i32[2] < v283.length) && (v285.m256i_i32[2] >= 0)) {
                        v151 = GetPrimitiveArrayCritical(v283, 0);
                        v285.m256i_i32[0] = *(v151 + v285.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v283, v151, 2);
                        v285.m256i_i64[0] = ((long)v285.m256i_u32[0]) << 56;
                        v285.m256i_i64[1] = v283;
                        v285.m256i_i32[4] = 1;
                        if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                            v153 = GetPrimitiveArrayCritical(v283, 0);
                            v285.m256i_i32[2] = *(v153 + v285.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v283, v153, 2);
                            v285.m256i_i64[2] = 2;
                            v285.m256i_i64[0] = ((long)v285.m256i_u8[8]) << 48;
                            v285.m256i_i64[1] = v283;
                            if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                                v155 = GetPrimitiveArrayCritical(v283, 0);
                                v285.m256i_i32[2] = *(v155 + v285.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v283, v155, 2);
                                v285.m256i_i64[2] = 3;
                                v285.m256i_i64[0] = ((long)v285.m256i_u8[8]) << 40;
                                v285.m256i_i64[1] = v283;
                                if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                                    v157 = GetPrimitiveArrayCritical(v283, 0);
                                    v285.m256i_i32[2] = *(v157 + v285.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v283, v157, 2);
                                    v285.m256i_i64[2] = 4;
                                    v285.m256i_i64[0] = ((long)v285.m256i_u8[8]) << 32;
                                    v285.m256i_i64[1] = v283;
                                    if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                                        v159 = GetPrimitiveArrayCritical(v283, 0);
                                        v285.m256i_i32[2] = *(v159 + v285.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v283, v159, 2);
                                        v285.m256i_i64[2] = 5;
                                        v285.m256i_i64[0] = (int)(v285.m256i_i32[2] << 24);
                                        v285.m256i_i64[1] = v283;
                                        if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                                            v161 = GetPrimitiveArrayCritical(v283, 0);
                                            v285.m256i_i32[2] = *(v161 + v285.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v283, v161, 2);
                                            v285.m256i_i64[2] = 6;
                                            v285.m256i_i64[0] = v285.m256i_u8[8] << 16;
                                            v285.m256i_i64[1] = v283;
                                            if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                                                v163 = GetPrimitiveArrayCritical(v283, 0);
                                                v285.m256i_i32[2] = *(v163 + v285.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v283, v163, 2);
                                                v285.m256i_i64[2] = 7;
                                                v285.m256i_i64[0] = (int)(v285.m256i_i16[4] << 8);
                                                v285.m256i_i64[1] = v283;
                                                if ((v285.m256i_i32[4] < v283.length) && (v285.m256i_i32[4] >= 0)) {
                                                    v165 = GetPrimitiveArrayCritical(v283, 0);
                                                    v285.m256i_i32[2] = *(v165 + v285.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v283, v165, 2);
                                                    v285.m256i_i64[0] = v285.m256i_u8[8];
                                                    v285.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v285.m256i_u64[1]) = *v285.m256i_i8;
                                                    v285.m256i_i64[0] = v285.m256i_i64[2];
                                                    v285.m256i_i32[2] = 8;
                                                    v167 = new byte[8];
                                                    v285.m256i_i64[1] = v167;
                                                    if (v167 != 0) {
                                                        v168 = 0 + 1;
                                                        while (1) {
                                                            v304 = v290;
                                                            v291 = v291;
                                                            v285.m256i_i64[2] = v167;
                                                            v285.m256i_i32[6] = 0;
                                                            v286 = (int)(SHIBYTE(v285.m256i_i64[1]));
                                                            v182 = jni_558(env);
                                                            if (v285.m256i_i32[6] >= v182) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v167, v285.m256i_u32[6], 1, v286, String.class);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 1;
                                                            v286 = (int)(SBYTE6(v285.m256i_i64[1]));
                                                            v184 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v184) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v286);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 2;
                                                            v286 = (int)(SBYTE5(v285.m256i_i64[1]));
                                                            v186 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v186) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v286);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 3;
                                                            v188 = (int)(v285.m256i_i64[1] >>> 32);
                                                            v188 = SBYTE4(v285.m256i_i64[1]);
                                                            v189 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v189) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v188);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 4;
                                                            v191 = v285.m256i_i64[1] >> 24;
                                                            v191 = SBYTE3(v285.m256i_i64[1]);
                                                            v192 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v192) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v191);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 5;
                                                            v194 = v285.m256i_i64[1] >> 16;
                                                            v194 = SBYTE2(v285.m256i_i64[1]);
                                                            v195 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v195) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v194);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 6;
                                                            v197 = v285.m256i_i64[1] >> 8;
                                                            v197 = SBYTE1(v285.m256i_i64[1]);
                                                            v198 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v198) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v197);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 7;
                                                            v286 = (int)(((int)(v285.m256i_i64[1] >>> 32)) >>> 32);
                                                            v286 = (byte)v285.m256i_i64[1];
                                                            v200 = v285.m256i_i64[1].length;
                                                            if ((v285.m256i_i32[6] >= v200) || (v285.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v285.m256i_i64[1], v285.m256i_u32[6], 1, v286);
                                                            v285.m256i_i64[1] = v283;
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v285.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v285.m256i_i64[1] = v285.m256i_i64[1].doFinal(v285.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v285.m256i_i32[4] = 0;
                                                            if (v285.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v204 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[4] >= v204) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v205 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[2] = *(v205 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v205, 2);
                                                            v285.m256i_i64[1] = ((long)v285.m256i_u32[2]) << 56;
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v285.m256i_i32[6] = 1;
                                                            v206 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v206) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v207 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v207 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v207, 2);
                                                            v285.m256i_i64[3] = 2;
                                                            v285.m256i_i64[1] = ((long)v285.m256i_u8[16]) << 48;
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v208 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v208) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v209 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v209 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v209, 2);
                                                            v285.m256i_i64[3] = 3;
                                                            v285.m256i_i64[1] = ((long)v285.m256i_u8[16]) << 40;
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v210 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v210) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v211 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v211 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v211, 2);
                                                            v285.m256i_i64[3] = 4;
                                                            v285.m256i_i64[1] = ((long)v285.m256i_u8[16]) << 32;
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v212 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v212) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v213 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v213 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v213, 2);
                                                            v285.m256i_i64[3] = 5;
                                                            v285.m256i_i64[1] = (int)(v285.m256i_i32[4] << 24);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v214 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v214) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v215 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v215 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v215, 2);
                                                            v285.m256i_i64[3] = 6;
                                                            v285.m256i_i64[1] = v285.m256i_u8[16] << 16;
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v216 = v285.m256i_i64[1].length;
                                                            if (v285.m256i_i32[6] >= v216) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v217 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v217 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v217, 2);
                                                            v285.m256i_i64[3] = 7;
                                                            v285.m256i_i64[1] = (int)(v285.m256i_i16[8] << 8);
                                                            v285.m256i_i64[2] = v285.m256i_i64[1];
                                                            v218 = v285.m256i_i64[1].length;
                                                            if ((v285.m256i_i32[6] >= v218) || (v285.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v219 = GetPrimitiveArrayCritical(v285.m256i_i64[1], 0);
                                                            v285.m256i_i32[4] = *(v219 + v285.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v285.m256i_i64[1], v219, 2);
                                                            v285.m256i_i64[3] = 255;
                                                            v285.m256i_i64[1] = v285.m256i_u8[16];
                                                            *(v285.m256i_u64[1]) = *v285.m256i_i8;
                                                            v285.m256i_i64[0] = v285.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v224 = 0 + 1;
                                                            }
                                                            if (v285.m256i_i32[2] != 0) {
                                                                if (v129 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v284) >= v129.length) || (((int)v284) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v129, (int)v284, 1, v285.m256i_i64[0], Cipher.class);
                                                                v283 = v304;
                                                                v284 = v291;
                                                                if (((int)v304) < ((int)v291)) {
                                                                    if (v224 == 255) {
                                                                    } else {
                                                                        v264 = v224 + 1;
                                                                    }
                                                                    v284 = v304;
                                                                    v267 = v304 + 8;
                                                                    v285.m256i_i32[0] = v304 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(46690, v308))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v236 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v308 = v236.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v238 = NewGlobalRef(v308);
                                                                    v231 = sub_46EF4360ED20(env, 46690, v238);
                                                                }
                                                                v283 = sub_46EF4360F510(env, v231);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v283 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v231) >= v283.length) || (((int)v231) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v129, (int)v231, 1, v285.m256i_i64[0], String.class);
                                                                v283 = v304;
                                                                v284 = v291;
                                                                if (((int)v304) >= ((int)v291)) {
                                                                    hD.c = v129;
                                                                    v276 = new ConcurrentHashMap();
                                                                    if (v276 != 0) {
                                                                        if (v276 == 0) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        super.<init>();
                                                                        hD.d = v276;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v224 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v224;
                                                            }
                                                            // label LABEL_269:
                                                            v290 = 0;
                                                            v291 = v291;
                                                            v284 = v304;
                                                            v177 = v304 + 8;
                                                            v285.m256i_i32[0] = v177;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v131 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v283 = v131.substring(v284);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(46693, v307))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v241 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v307 = v241.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v243 = NewGlobalRef(v307);
                                                                v240 = sub_46EF4360ED20(env, 46693, v243);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v283 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v283 = v283.getBytes(v240);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v284 = v168;
                                                            v285.m256i_i64[0] = v283;
                                                            v285.m256i_i32[2] = 0;
                                                            if (v283 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            if (v285.m256i_i32[2] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v246 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[0] = *(v246 + v285.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v283, v246, 2);
                                                            v285.m256i_i64[0] = ((long)v285.m256i_u32[0]) << 56;
                                                            v285.m256i_i64[1] = v283;
                                                            v285.m256i_i32[4] = 1;
                                                            if (v285.m256i_i32[4] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v248 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v248 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v248, 2);
                                                            v285.m256i_i64[2] = 2;
                                                            v285.m256i_i64[0] = ((long)v285.m256i_u8[8]) << 48;
                                                            v285.m256i_i64[1] = v283;
                                                            if (v285.m256i_i32[4] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v250 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v250, 2);
                                                            v285.m256i_i64[2] = 3;
                                                            v285.m256i_i64[0] = ((long)v285.m256i_u8[8]) << 40;
                                                            v285.m256i_i64[1] = v283;
                                                            if (v285.m256i_i32[4] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v252 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v252, 2);
                                                            v285.m256i_i64[2] = 4;
                                                            v285.m256i_i64[0] = ((long)v285.m256i_u8[8]) << 32;
                                                            v285.m256i_i64[1] = v283;
                                                            if (v285.m256i_i32[4] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v254 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v254, 2);
                                                            v285.m256i_i64[2] = 5;
                                                            v285.m256i_i64[0] = (int)(v285.m256i_i32[2] << 24);
                                                            v285.m256i_i64[1] = v283;
                                                            if (v285.m256i_i32[4] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v256 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v256, 2);
                                                            v285.m256i_i64[2] = 6;
                                                            v285.m256i_i64[0] = v285.m256i_u8[8] << 16;
                                                            v285.m256i_i64[1] = v283;
                                                            if (v285.m256i_i32[4] >= v283.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v285.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v258 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v258, 2);
                                                            v285.m256i_i64[2] = 7;
                                                            v285.m256i_i64[0] = (int)(v285.m256i_i16[4] << 8);
                                                            v285.m256i_i64[1] = v283;
                                                            if ((v285.m256i_i32[4] >= v283.length) || (v285.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v283, 0);
                                                            v285.m256i_i32[2] = *(v260 + v285.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v283, v260, 2);
                                                            *v285.m256i_i8 = v285.m256i_u8[8] | ((int)v285.m256i_u64[0]);
                                                            *(v285.m256i_u64[1]) = *v285.m256i_i8;
                                                            v285.m256i_i64[0] = v285.m256i_i64[2];
                                                            v285.m256i_i32[2] = 8;
                                                            v285.m256i_i64[1] = new byte[8];
                                                            v168 = v168 + 1;
                                                            if (v285.m256i_i64[1] == 0) {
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
                    // goto LABEL_305;
                }
            }
            // label LABEL_317:
            // label LABEL_318:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
