package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hx  (readable: AutoWeb)
// module: Auto Web
public class hx extends hB {

    private bu AO; // La/bu;
    private rR AQ; // La/rR;
    private rR Ah; // La/rR;
    private rR AS; // La/rR;
    private rR s; // La/rR;
    private AQ AF; // La/AQ;
    private bN Ad; // La/bN;
    private static long db; // J
    private static String ib; // Ljava/lang/String;
    private static long[] nb; // [J
    private static ConcurrentMap ob; // Ljava/util/concurrent/ConcurrentMap;
    private static Map pb; // Ljava/util/Map;
    private static Object[] yb; // [Ljava/lang/Object;
    private static String[] zb; // [Ljava/lang/String;

    public hx() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3aecdb70  ((La/i9;)Z)
    // lift confidence: low
    protected boolean F(i9 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, IsInstanceOf, NewObjectArray
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3aee0730  (()Z)
    // lift confidence: low
    protected boolean D() {
            long v7;
            long v10;
            long v11;
            long v17;
            long v18;
            long v22;
            long v33;
            long v34;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v50;
            long v53;
            long v55;
            long v62;
            long v67;
            long v76;
            long v78;
            long v84;
            long v86;
            long v88;
            long v95;
            long v97;
            long v101;
            long v107;
            long v110;
            long v112;
            long v118;
            long v123;
            long v126;
            Object[] v128 = new Object[10];

        v7 = hx.db ^ 0x66136A2C7315;
        if (hx.class == 0) {
            // goto LABEL_39;
        }
        if (self.j == 0) {
            // goto LABEL_39;
        }
        if (self == 0) {
            // label LABEL_36:
            // goto LABEL_37;
        }
        v126 = self.j();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (((int)(NativeSupport.raw(35491, stack))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_39;
            }
            if (lookup == 0) {
                // goto LABEL_39;
            }
            v86 = Object.lookup();
            // goto LABEL_39;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_113;
            }
            v88 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v88, 0, MethodHandles.Lookup.class);
            v10 = env;
            if (String.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v88, 1, String.class);
            v10 = env;
            if (MethodType.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v88, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_39;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            // goto LABEL_39;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_39;
            }
            v97 = env;
            if (self.findStatic == 0) {
                v34 = NativeSupport.raw(a1);
                // goto LABEL_40;
            }
            v123 = NativeSupport.raw(a1, "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74");
            // goto LABEL_39;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_113;
            }
            v101 = NativeSupport.raw(a1, 2, Class.class, 0, v123, v95);
            if (Long.class == 0) {
                // goto LABEL_39;
            }
            v33 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_124;
            }
            v107 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v101[0] = v107;
            v101[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_39;
            }
            v110 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v10 = env;
            if (Object.class == 0) {
                // label LABEL_113:
                v34 = NativeSupport.raw(a1);
                // goto LABEL_40;
            }
            v112 = NativeSupport.raw(a1, 3, Object.class, 0, v101);
            v112[0] = v86;
            v112[1] = "u";
            v112[2] = v110;
            if (InternalUtil.class == 0) {
                // goto LABEL_39;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_39;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_39;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v118 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_113;
        }
        v11 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_39;
        }
        if (Long.class == 0) {
            // goto LABEL_39;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_39;
        }
        v17 = Long.valueOf();
        v11[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        v18 = Long.valueOf();
        v11[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_39;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_39;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_39;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (eC.class == 0) {
            // goto LABEL_39;
        }
        if (self.L == 0) {
            // goto LABEL_39;
        }
        if (v126 == 0) {
            // goto LABEL_36;
        }
        v126 = v126.L(v22);
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (self.N == 0) {
            // goto LABEL_39;
        }
        if (v126 == 0) {
            // goto LABEL_36;
        }
        v126 = v126.N();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (CEs.class == 0) {
            // goto LABEL_39;
        }
        if ((v126 instanceof CEs) == 0) {
            // label LABEL_37:
            v33 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_39;
            // goto LABEL_124;
        }
        // goto LABEL_30;
        v33 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        // label LABEL_30:
        if (hx.class == 0) {
            // goto LABEL_39;
        }
        if (self.p == 0) {
            // goto LABEL_39;
        }
        self.p = v126;
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        // goto LABEL_34;
        v33 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_34:
        return false;
        // label LABEL_39:
        v34 = NativeSupport.exceptionOccurred();
        // goto LABEL_40;
        // label LABEL_124:
        v34 = NativeSupport.raw(a1);
        // label LABEL_40:
        v37 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_55;
        }
        if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
            // label LABEL_55:
            v50 = env;
            // goto LABEL_56;
        }
        if (((int)(NativeSupport.raw(35500, stack))) == 0) {
            v53 = Object.lookup();
            return false;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            return false;
            v53.findStatic();
            return false;
            v67 = new Class[3];
            v67[0] = Object.class;
            v67[1] = Long.TYPE;
            v67[2] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "\u00ca";
            v78[2] = v76;
            v84 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v39 = new Object[3];
        v39[0] = v34;
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        if (v49 != 0) {
            v50 = env;
            // label LABEL_56:
            NativeSupport.raw(a1);
            return false;
        }
    }

    protected mK Z(F_ arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    protected List V() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public bu Z() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3aee1d70  (()La/rR;)
    // lift confidence: high
    public rR k() {
            return self.AQ;
    }

    // native EA: 0x46ef3aee1e70  (()La/rR;)
    // lift confidence: high
    public rR o() {
            return self.Ah;
    }

    // native EA: 0x46ef3aee1f70  (()La/rR;)
    // lift confidence: high
    public rR H() {
            return self.AS;
    }

    // native EA: 0x46ef3aee2070  (()La/rR;)
    // lift confidence: high
    public rR y() {
            return self.s;
    }

    // native EA: 0x46ef3aee2170  (()La/AQ;)
    // lift confidence: high
    public AQ T() {
            return self.AF;
    }

    // native EA: 0x46ef3aee2270  (()La/bN;)
    // lift confidence: high
    public bN a() {
            return self.Ad;
    }

    private boolean lambda$getPossiblePositions$1(long arg0, wX arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private boolean lambda$getPossiblePositions$0(long arg0, z1 arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private mK lambda$findNewBlock$0(F_ arg0, wX arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3aee2370  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl e(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3aee2380  (([B)Ljava/lang/String;)
    // lift confidence: low
    private static String b(byte[] arg0) {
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

    // native EA: 0x46ef3aee2c70  ((IJ)I)
    // lift confidence: low
    private static int c(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7A02;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hx.ob == 0) {
            // goto LABEL_206;
        }
        v158 = hx.ob.get(v9);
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
        if (hx.nb == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hx.nb.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hx.nb, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hx.nb, v40, 2);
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
        if (hx.pb == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hx.pb.get(v158);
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
            if (((int)(NativeSupport.raw(35520, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 35520, v119);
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
            if (((int)(NativeSupport.raw(35522, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 35522, v125);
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
                        if (((int)(NativeSupport.raw(35527, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x780068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 35527, v155);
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
            if (hx.class == 0) {
                // goto LABEL_185;
            }
            if (hx.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hx.pb == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hx.class, hx.pb);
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
        if (hx.ob == 0) {
            // goto LABEL_206;
        }
        v158 = hx.ob.putIfAbsent(v9);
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

    // native EA: 0x46ef3aefe900  ((IJIIJ)I)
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

    // native EA: 0x46ef3aee4f80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = hx.c(v73);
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

    // native EA: 0x46ef3aee5b80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (hx.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "c");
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
        if (((int)(NativeSupport.raw(35565, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 35565, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(35566, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 35566, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(35567, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 35567, v86);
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

    // native EA: 0x46ef3aee6e20  ((JJ)I)
    // lift confidence: low
    private static int q(long arg0, long arg1) {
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
        if (hx.class == 0) {
            // goto LABEL_138;
        }
        if (hx.zb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hx.zb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hx.zb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hx.zb[0] != 0) {
            // goto LABEL_7;
        }
        if (hx.class == 0) {
            // goto LABEL_138;
        }
        if (hx.yb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hx.yb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hx.yb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hx.yb[0] != 0) && ((hx.yb[0] instanceof String) != 0)) {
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
                    v62 = (0 + ((v5 >> 35) & 0x7F)) + (((0 + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hx.yb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hx.yb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hx.yb[0].toCharArray();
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
                        if (hx.class == 0) {
                            break;
                        }
                        if (hx.zb == 0) {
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
                        if (hx.zb == 0) {
                            // goto LABEL_135;
                        }
                        hx.zb[(int)v6] = v50;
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

    // native EA: 0x46ef3aee7ce0  (()V)
    // lift confidence: low
    private static void N() {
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
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            long v315;
            long v317;
            long v319;
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            long v379;
            long v380;
            long v381;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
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
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            long v407;
            long v408;
            long v409;
            long v410;
            long v411;
            long v412;
            long v413;
            long v414;
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;
            long v422;
            long v423;
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;
            long v429;
            Object[] v543 = new Object[3];
            Object[] v546 = new Object[3];
            Object[] v549 = new Object[3];
            Object[] v551 = new Object[4];
            Object[] v553 = new Object[4];
            Object[] v555 = new Object[5];
            Object[] v558 = new Object[5];
            Object[] v561 = new Object[5];
            Object[] v564 = new Object[5];
            Object[] v567 = new Object[5];
            Object[] v570 = new Object[8];
            Object[] v573 = new Object[8];
            Object[] v586 = new Object[8];
            Object[] v609 = new Object[8];
            Object[] v612 = new Object[4];
            Object[] v613 = new Object[4];
            Object[] v614 = new Object[4];
            Object[] v615 = new Object[8];
            Object[] v617 = new Object[8];
            Object[] v619 = new Object[8];
            Object[] v621 = new Object[8];
            Object[] v623 = new Object[8];
            Object[] v625 = new Object[6];
            Object[] v626 = new Object[6];
            Object[] v627 = new Object[6];
            Object[] v628 = new Object[6];
            Object[] v629 = new Object[6];
            Object[] v630 = new Object[6];
            Object[] v631 = new Object[6];
            Object[] v632 = new Object[6];
            Object[] v633 = new Object[6];
            Object[] v634 = new Object[6];
            Object[] v635 = new Object[6];
            Object[] v636 = new Object[6];
            Object[] v637 = new Object[6];
            Object[] v638 = new Object[6];
            Object[] v639 = new Object[6];
            Object[] v640 = new Object[6];
            Object[] v641 = new Object[6];
            Object[] v642 = new Object[6];
            Object[] v643 = new Object[6];
            Object[] v644 = new Object[6];
            Object[] v645 = new Object[6];
            Object[] v646 = new Object[8];
            Object[] v647 = new Object[11];
            Object[] v649 = new Object[19];

        if (((int)(NativeSupport.raw(35568, v429))) != 0) {
            if (hx.yb != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x3F003B001E000D);
            v429 = v35.intern();
            v37 = NewGlobalRef(v429);
            v429 = sub_46EF4360ED20(env, 35568, v37);
            if (hx.yb != 0) {
                // label LABEL_7:
                hx.yb[0] = v429;
                hx.yb[1] = Double.TYPE;
                if (((int)(NativeSupport.raw(35569, v428))) != 0) {
                    if (hx.zb != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v428 = v39.intern();
                    v41 = NewGlobalRef(v428);
                    v428 = sub_46EF4360ED20(env, 35569, v41);
                    if (hx.zb != 0) {
                        // label LABEL_17:
                        hx.zb[1] = v428;
                        if (((int)(NativeSupport.raw(35570, v427))) != 0) {
                        } else {
                            __rdtsc();
                            v42 = NativeSupport.newString(&0x6900140037007F);
                            v427 = v42.intern();
                            v44 = NewGlobalRef(v427);
                            v427 = sub_46EF4360ED20(env, 35570, v44);
                        }
                        hx.yb[2] = v427;
                        hx.yb[3] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(35571, v426))) != 0) {
                            if (hx.zb != 0) {
                                // label LABEL_30:
                                hx.zb[3] = v426;
                                if (((int)(NativeSupport.raw(35572, v425))) != 0) {
                                } else {
                                    __rdtsc();
                                    v48 = NativeSupport.newString(&0x5F0063004D001B);
                                    v425 = v48.intern();
                                    v50 = NewGlobalRef(v425);
                                    v425 = sub_46EF4360ED20(env, 35572, v50);
                                }
                                hx.yb[4] = v425;
                                if (((int)(NativeSupport.raw(35573, v424))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v51 = NativeSupport.newString(stack);
                                    v424 = v51.intern();
                                    v53 = NewGlobalRef(v424);
                                    v424 = sub_46EF4360ED20(env, 35573, v53);
                                }
                                hx.yb[5] = v424;
                                if (((int)(NativeSupport.raw(35574, v423))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x20011004E003A);
                                    v423 = v54.intern();
                                    v56 = NewGlobalRef(v423);
                                    v423 = sub_46EF4360ED20(env, 35574, v56);
                                }
                                hx.yb[6] = v423;
                                if (((int)(NativeSupport.raw(35575, v422))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v57 = NativeSupport.newString(stack);
                                    v422 = v57.intern();
                                    v59 = NewGlobalRef(v422);
                                    v422 = sub_46EF4360ED20(env, 35575, v59);
                                }
                                hx.yb[7] = v422;
                                if (((int)(NativeSupport.raw(35576, v421))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x6900440032007D);
                                    v421 = v60.intern();
                                    v62 = NewGlobalRef(v421);
                                    v421 = sub_46EF4360ED20(env, 35576, v62);
                                }
                                hx.yb[8] = v421;
                                if (((int)(NativeSupport.raw(35577, v420))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&6094946);
                                    v420 = v63.intern();
                                    v65 = NewGlobalRef(v420);
                                    v420 = sub_46EF4360ED20(env, 35577, v65);
                                }
                                hx.yb[9] = v420;
                                if (((int)(NativeSupport.raw(35578, v419))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x2003A0075006B);
                                    v419 = v66.intern();
                                    v68 = NewGlobalRef(v419);
                                    v419 = sub_46EF4360ED20(env, 35578, v68);
                                }
                                hx.yb[10] = v419;
                                if (((int)(NativeSupport.raw(35579, v418))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x70001100540013);
                                    v418 = v69.intern();
                                    v71 = NewGlobalRef(v418);
                                    v418 = sub_46EF4360ED20(env, 35579, v71);
                                }
                                hx.yb[11] = v418;
                                if (((int)(NativeSupport.raw(35580, v417))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x4F0036002D0044);
                                    v417 = v72.intern();
                                    v74 = NewGlobalRef(v417);
                                    v417 = sub_46EF4360ED20(env, 35580, v74);
                                }
                                hx.yb[12] = v417;
                                if (((int)(NativeSupport.raw(35581, v416))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x5007400350003);
                                    v416 = v75.intern();
                                    v77 = NewGlobalRef(v416);
                                    v416 = sub_46EF4360ED20(env, 35581, v77);
                                }
                                hx.yb[13] = v416;
                                if (((int)(NativeSupport.raw(35582, v415))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0xC005900630003);
                                    v415 = v78.intern();
                                    v80 = NewGlobalRef(v415);
                                    v415 = sub_46EF4360ED20(env, 35582, v80);
                                }
                                hx.yb[14] = v415;
                                if (((int)(NativeSupport.raw(35583, v414))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x3D0038007C005C);
                                    v414 = v81.intern();
                                    v83 = NewGlobalRef(v414);
                                    v414 = sub_46EF4360ED20(env, 35583, v83);
                                }
                                hx.yb[15] = v414;
                                hx.yb[16] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(35584, v413))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v92 = NativeSupport.newString(stack);
                                    v413 = v92.intern();
                                    v94 = NewGlobalRef(v413);
                                    v413 = sub_46EF4360ED20(env, 35584, v94);
                                }
                                if (hx.zb != 0) {
                                    hx.zb[16] = v413;
                                    if (((int)(NativeSupport.raw(35585, v412))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x50000F001A0057);
                                        v412 = v96.intern();
                                        v98 = NewGlobalRef(v412);
                                        v412 = sub_46EF4360ED20(env, 35585, v98);
                                    }
                                    hx.yb[17] = v412;
                                    if (((int)(NativeSupport.raw(35586, v411))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x74007B0070001E);
                                        v411 = v100.intern();
                                        v102 = NewGlobalRef(v411);
                                        v411 = sub_46EF4360ED20(env, 35586, v102);
                                    }
                                    hx.yb[18] = v411;
                                    if (((int)(NativeSupport.raw(35587, v410))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x2F007E0021003B);
                                        v410 = v104.intern();
                                        v106 = NewGlobalRef(v410);
                                        v410 = sub_46EF4360ED20(env, 35587, v106);
                                    }
                                    hx.yb[19] = v410;
                                    if (((int)(NativeSupport.raw(35588, v409))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x390061007E006F);
                                        v409 = v108.intern();
                                        v110 = NewGlobalRef(v409);
                                        v409 = sub_46EF4360ED20(env, 35588, v110);
                                    }
                                    hx.yb[20] = v409;
                                    if (((int)(NativeSupport.raw(35589, v408))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x4A0020007E006A);
                                        v408 = v112.intern();
                                        v114 = NewGlobalRef(v408);
                                        v408 = sub_46EF4360ED20(env, 35589, v114);
                                    }
                                    hx.yb[21] = v408;
                                    if (((int)(NativeSupport.raw(35590, v407))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x5D002D00730034);
                                        v407 = v116.intern();
                                        v118 = NewGlobalRef(v407);
                                        v407 = sub_46EF4360ED20(env, 35590, v118);
                                    }
                                    hx.yb[22] = v407;
                                    if (((int)(NativeSupport.raw(35591, v406))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v406 = v120.intern();
                                        v122 = NewGlobalRef(v406);
                                        v406 = sub_46EF4360ED20(env, 35591, v122);
                                    }
                                    hx.yb[23] = v406;
                                    if (((int)(NativeSupport.raw(35592, v405))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x4A00790015002E);
                                        v405 = v124.intern();
                                        v126 = NewGlobalRef(v405);
                                        v405 = sub_46EF4360ED20(env, 35592, v126);
                                    }
                                    hx.yb[24] = v405;
                                    if (((int)(NativeSupport.raw(35593, v404))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x2E005E00730018);
                                        v404 = v128.intern();
                                        v130 = NewGlobalRef(v404);
                                        v404 = sub_46EF4360ED20(env, 35593, v130);
                                    }
                                    hx.yb[25] = v404;
                                    if (((int)(NativeSupport.raw(35594, v403))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v132 = NativeSupport.newString(&0x370028001A002C);
                                        v403 = v132.intern();
                                        v134 = NewGlobalRef(v403);
                                        v403 = sub_46EF4360ED20(env, 35594, v134);
                                    }
                                    hx.yb[26] = v403;
                                    if (((int)(NativeSupport.raw(35595, v402))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v136 = NativeSupport.newString(&0x4100000054);
                                        v402 = v136.intern();
                                        v138 = NewGlobalRef(v402);
                                        v402 = sub_46EF4360ED20(env, 35595, v138);
                                    }
                                    hx.yb[27] = v402;
                                    hx.yb[28] = Float.TYPE;
                                    if (((int)(NativeSupport.raw(35596, v401))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v147 = NativeSupport.newString(stack);
                                        v401 = v147.intern();
                                        v149 = NewGlobalRef(v401);
                                        v401 = sub_46EF4360ED20(env, 35596, v149);
                                    }
                                    if (hx.zb != 0) {
                                        hx.zb[28] = v401;
                                        if (((int)(NativeSupport.raw(35597, v400))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v151 = NativeSupport.newString(&0x10036007E0007);
                                            v400 = v151.intern();
                                            v153 = NewGlobalRef(v400);
                                            v400 = sub_46EF4360ED20(env, 35597, v153);
                                        }
                                        hx.yb[29] = v400;
                                        if (((int)(NativeSupport.raw(35598, v399))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v155 = NativeSupport.newString(&0x66002C0016007F);
                                            v399 = v155.intern();
                                            v157 = NewGlobalRef(v399);
                                            v399 = sub_46EF4360ED20(env, 35598, v157);
                                        }
                                        hx.yb[30] = v399;
                                        if (((int)(NativeSupport.raw(35599, v398))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(&0x5E0047004B0071);
                                            v398 = v159.intern();
                                            v161 = NewGlobalRef(v398);
                                            v398 = sub_46EF4360ED20(env, 35599, v161);
                                        }
                                        hx.yb[31] = v398;
                                        if (((int)(NativeSupport.raw(35600, v397))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v163 = NativeSupport.newString(&0x3000B007D0070);
                                            v397 = v163.intern();
                                            v165 = NewGlobalRef(v397);
                                            v397 = sub_46EF4360ED20(env, 35600, v165);
                                        }
                                        hx.yb[32] = v397;
                                        if (((int)(NativeSupport.raw(35601, v396))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v167 = NativeSupport.newString(&0x50003C004F0056);
                                            v396 = v167.intern();
                                            v169 = NewGlobalRef(v396);
                                            v396 = sub_46EF4360ED20(env, 35601, v169);
                                        }
                                        hx.yb[33] = v396;
                                        if (((int)(NativeSupport.raw(35602, v395))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v171 = NativeSupport.newString(&0x2D007A0033003D);
                                            v395 = v171.intern();
                                            v173 = NewGlobalRef(v395);
                                            v395 = sub_46EF4360ED20(env, 35602, v173);
                                        }
                                        hx.yb[34] = v395;
                                        if (((int)(NativeSupport.raw(35603, v394))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(stack);
                                            v394 = v175.intern();
                                            v177 = NewGlobalRef(v394);
                                            v394 = sub_46EF4360ED20(env, 35603, v177);
                                        }
                                        hx.yb[35] = v394;
                                        if (((int)(NativeSupport.raw(35604, v393))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v179 = NativeSupport.newString(&0x1000540060004C);
                                            v393 = v179.intern();
                                            v181 = NewGlobalRef(v393);
                                            v393 = sub_46EF4360ED20(env, 35604, v181);
                                        }
                                        hx.yb[36] = v393;
                                        if (((int)(NativeSupport.raw(35605, v392))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v183 = NativeSupport.newString(&0x5C003C00310074);
                                            v392 = v183.intern();
                                            v185 = NewGlobalRef(v392);
                                            v392 = sub_46EF4360ED20(env, 35605, v185);
                                        }
                                        hx.yb[37] = v392;
                                        if (((int)(NativeSupport.raw(35606, v391))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v187 = NativeSupport.newString(stack);
                                            v391 = v187.intern();
                                            v189 = NewGlobalRef(v391);
                                            v391 = sub_46EF4360ED20(env, 35606, v189);
                                        }
                                        hx.yb[38] = v391;
                                        if (((int)(NativeSupport.raw(35607, v390))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v390 = v191.intern();
                                            v193 = NewGlobalRef(v390);
                                            v390 = sub_46EF4360ED20(env, 35607, v193);
                                        }
                                        hx.yb[39] = v390;
                                        if (((int)(NativeSupport.raw(35608, v389))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(stack);
                                            v389 = v195.intern();
                                            v197 = NewGlobalRef(v389);
                                            v389 = sub_46EF4360ED20(env, 35608, v197);
                                        }
                                        hx.yb[40] = v389;
                                        if (((int)(NativeSupport.raw(35609, v388))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v388 = v199.intern();
                                            v201 = NewGlobalRef(v388);
                                            v388 = sub_46EF4360ED20(env, 35609, v201);
                                        }
                                        hx.yb[41] = v388;
                                        if (((int)(NativeSupport.raw(35610, v387))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v203 = NativeSupport.newString(stack);
                                            v387 = v203.intern();
                                            v205 = NewGlobalRef(v387);
                                            v387 = sub_46EF4360ED20(env, 35610, v205);
                                        }
                                        hx.yb[42] = v387;
                                        if (((int)(NativeSupport.raw(35611, v386))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v386 = v207.intern();
                                            v209 = NewGlobalRef(v386);
                                            v386 = sub_46EF4360ED20(env, 35611, v209);
                                        }
                                        hx.yb[43] = v386;
                                        if (((int)(NativeSupport.raw(35612, v385))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v211 = NativeSupport.newString(stack);
                                            v385 = v211.intern();
                                            v213 = NewGlobalRef(v385);
                                            v385 = sub_46EF4360ED20(env, 35612, v213);
                                        }
                                        hx.yb[44] = v385;
                                        if (((int)(NativeSupport.raw(35613, v384))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v215 = NativeSupport.newString(stack);
                                            v384 = v215.intern();
                                            v217 = NewGlobalRef(v384);
                                            v384 = sub_46EF4360ED20(env, 35613, v217);
                                        }
                                        hx.yb[45] = v384;
                                        if (((int)(NativeSupport.raw(35614, v383))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v219 = NativeSupport.newString(stack);
                                            v383 = v219.intern();
                                            v221 = NewGlobalRef(v383);
                                            v383 = sub_46EF4360ED20(env, 35614, v221);
                                        }
                                        hx.yb[46] = v383;
                                        if (((int)(NativeSupport.raw(35615, v382))) != 0) {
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
                                            v223 = NativeSupport.newString(stack);
                                            v382 = v223.intern();
                                            v225 = NewGlobalRef(v382);
                                            v382 = sub_46EF4360ED20(env, 35615, v225);
                                        }
                                        hx.yb[47] = v382;
                                        if (((int)(NativeSupport.raw(35616, v381))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v227 = NativeSupport.newString(stack);
                                            v381 = v227.intern();
                                            v229 = NewGlobalRef(v381);
                                            v381 = sub_46EF4360ED20(env, 35616, v229);
                                        }
                                        hx.yb[48] = v381;
                                        if (((int)(NativeSupport.raw(35617, v380))) != 0) {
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
                                            v231 = NativeSupport.newString(stack);
                                            v380 = v231.intern();
                                            v233 = NewGlobalRef(v380);
                                            v380 = sub_46EF4360ED20(env, 35617, v233);
                                        }
                                        hx.yb[49] = v380;
                                        if (((int)(NativeSupport.raw(35618, v379))) != 0) {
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
                                            v235 = NativeSupport.newString(&0x3F005700490012);
                                            v379 = v235.intern();
                                            v237 = NewGlobalRef(v379);
                                            v379 = sub_46EF4360ED20(env, 35618, v237);
                                        }
                                        hx.yb[50] = v379;
                                        if (((int)(NativeSupport.raw(35619, v378))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v239 = NativeSupport.newString(stack);
                                            v378 = v239.intern();
                                            v241 = NewGlobalRef(v378);
                                            v378 = sub_46EF4360ED20(env, 35619, v241);
                                        }
                                        hx.yb[51] = v378;
                                        if (((int)(NativeSupport.raw(35620, v377))) != 0) {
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
                                            v243 = NativeSupport.newString(stack);
                                            v377 = v243.intern();
                                            v245 = NewGlobalRef(v377);
                                            v377 = sub_46EF4360ED20(env, 35620, v245);
                                        }
                                        hx.yb[52] = v377;
                                        if (((int)(NativeSupport.raw(35621, v376))) != 0) {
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
                                            v247 = NativeSupport.newString(&0x7C00310046004F);
                                            v376 = v247.intern();
                                            v249 = NewGlobalRef(v376);
                                            v376 = sub_46EF4360ED20(env, 35621, v249);
                                        }
                                        hx.yb[53] = v376;
                                        if (((int)(NativeSupport.raw(35622, v375))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v251 = NativeSupport.newString(stack);
                                            v375 = v251.intern();
                                            v253 = NewGlobalRef(v375);
                                            v375 = sub_46EF4360ED20(env, 35622, v253);
                                        }
                                        hx.yb[54] = v375;
                                        if (((int)(NativeSupport.raw(35623, v374))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v255 = NativeSupport.newString(stack);
                                            v374 = v255.intern();
                                            v257 = NewGlobalRef(v374);
                                            v374 = sub_46EF4360ED20(env, 35623, v257);
                                        }
                                        hx.yb[55] = v374;
                                        if (((int)(NativeSupport.raw(35624, v373))) != 0) {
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
                                            v259 = NativeSupport.newString(stack);
                                            v373 = v259.intern();
                                            v261 = NewGlobalRef(v373);
                                            v373 = sub_46EF4360ED20(env, 35624, v261);
                                        }
                                        hx.yb[56] = v373;
                                        if (((int)(NativeSupport.raw(35625, v372))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v263 = NativeSupport.newString(stack);
                                            v372 = v263.intern();
                                            v265 = NewGlobalRef(v372);
                                            v372 = sub_46EF4360ED20(env, 35625, v265);
                                        }
                                        hx.yb[57] = v372;
                                        if (((int)(NativeSupport.raw(35626, v371))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v267 = NativeSupport.newString(stack);
                                            v371 = v267.intern();
                                            v269 = NewGlobalRef(v371);
                                            v371 = sub_46EF4360ED20(env, 35626, v269);
                                        }
                                        hx.yb[58] = v371;
                                        if (((int)(NativeSupport.raw(35627, v370))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v271 = NativeSupport.newString(stack);
                                            v370 = v271.intern();
                                            v273 = NewGlobalRef(v370);
                                            v370 = sub_46EF4360ED20(env, 35627, v273);
                                        }
                                        hx.yb[59] = v370;
                                        if (((int)(NativeSupport.raw(35628, v369))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v275 = NativeSupport.newString(stack);
                                            v369 = v275.intern();
                                            v277 = NewGlobalRef(v369);
                                            v369 = sub_46EF4360ED20(env, 35628, v277);
                                        }
                                        hx.yb[60] = v369;
                                        if (((int)(NativeSupport.raw(35629, v368))) != 0) {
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
                                            v279 = NativeSupport.newString(stack);
                                            v368 = v279.intern();
                                            v281 = NewGlobalRef(v368);
                                            v368 = sub_46EF4360ED20(env, 35629, v281);
                                        }
                                        hx.yb[61] = v368;
                                        if (((int)(NativeSupport.raw(35630, v367))) != 0) {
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
                                            v283 = NativeSupport.newString(stack);
                                            v367 = v283.intern();
                                            v285 = NewGlobalRef(v367);
                                            v367 = sub_46EF4360ED20(env, 35630, v285);
                                        }
                                        hx.yb[62] = v367;
                                        if (((int)(NativeSupport.raw(35631, v366))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v287 = NativeSupport.newString(stack);
                                            v366 = v287.intern();
                                            v289 = NewGlobalRef(v366);
                                            v366 = sub_46EF4360ED20(env, 35631, v289);
                                        }
                                        hx.yb[63] = v366;
                                        if (((int)(NativeSupport.raw(35632, v365))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v291 = NativeSupport.newString(stack);
                                            v365 = v291.intern();
                                            v293 = NewGlobalRef(v365);
                                            v365 = sub_46EF4360ED20(env, 35632, v293);
                                        }
                                        hx.yb[64] = v365;
                                        if (((int)(NativeSupport.raw(35633, v364))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v295 = NativeSupport.newString(stack);
                                            v364 = v295.intern();
                                            v297 = NewGlobalRef(v364);
                                            v364 = sub_46EF4360ED20(env, 35633, v297);
                                        }
                                        hx.yb[65] = v364;
                                        if (((int)(NativeSupport.raw(35634, v363))) != 0) {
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
                                            v299 = NativeSupport.newString(stack);
                                            v363 = v299.intern();
                                            v301 = NewGlobalRef(v363);
                                            v363 = sub_46EF4360ED20(env, 35634, v301);
                                        }
                                        hx.yb[66] = v363;
                                        if (((int)(NativeSupport.raw(35635, v362))) != 0) {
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
                                            v303 = NativeSupport.newString(&0x6D001600280073);
                                            v362 = v303.intern();
                                            v305 = NewGlobalRef(v362);
                                            v362 = sub_46EF4360ED20(env, 35635, v305);
                                        }
                                        hx.yb[67] = v362;
                                        if (((int)(NativeSupport.raw(35636, v361))) != 0) {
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
                                            v307 = NativeSupport.newString(stack);
                                            v361 = v307.intern();
                                            v309 = NewGlobalRef(v361);
                                            v361 = sub_46EF4360ED20(env, 35636, v309);
                                        }
                                        hx.yb[68] = v361;
                                        if (((int)(NativeSupport.raw(35637, v360))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v311 = NativeSupport.newString(stack);
                                            v360 = v311.intern();
                                            v313 = NewGlobalRef(v360);
                                            v360 = sub_46EF4360ED20(env, 35637, v313);
                                        }
                                        hx.yb[69] = v360;
                                        if (((int)(NativeSupport.raw(35638, v359))) != 0) {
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
                                            v315 = NativeSupport.newString(stack);
                                            v359 = v315.intern();
                                            v317 = NewGlobalRef(v359);
                                            v359 = sub_46EF4360ED20(env, 35638, v317);
                                        }
                                        hx.yb[70] = v359;
                                        if (((int)(NativeSupport.raw(35639, v358))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v319 = NativeSupport.newString(stack);
                                            v358 = v319.intern();
                                            v321 = NewGlobalRef(v358);
                                            v358 = sub_46EF4360ED20(env, 35639, v321);
                                        }
                                        hx.yb[71] = v358;
                                        if (((int)(NativeSupport.raw(35640, v357))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v323 = NativeSupport.newString(stack);
                                            v357 = v323.intern();
                                            v325 = NewGlobalRef(v357);
                                            v357 = sub_46EF4360ED20(env, 35640, v325);
                                        }
                                        hx.yb[72] = v357;
                                        if (((int)(NativeSupport.raw(35641, v356))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v327 = NativeSupport.newString(stack);
                                            v356 = v327.intern();
                                            v329 = NewGlobalRef(v356);
                                            v356 = sub_46EF4360ED20(env, 35641, v329);
                                        }
                                        hx.yb[73] = v356;
                                        if (((int)(NativeSupport.raw(35642, v355))) != 0) {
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
                                            v331 = NativeSupport.newString(stack);
                                            v355 = v331.intern();
                                            v333 = NewGlobalRef(v355);
                                            v355 = sub_46EF4360ED20(env, 35642, v333);
                                        }
                                        hx.yb[74] = v355;
                                        if (((int)(NativeSupport.raw(35643, v354))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v335 = NativeSupport.newString(stack);
                                            v354 = v335.intern();
                                            v337 = NewGlobalRef(v354);
                                            v354 = sub_46EF4360ED20(env, 35643, v337);
                                        }
                                        hx.yb[75] = v354;
                                        if (((int)(NativeSupport.raw(35644, v353))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v339 = NativeSupport.newString(stack);
                                            v353 = v339.intern();
                                            v341 = NewGlobalRef(v353);
                                            v353 = sub_46EF4360ED20(env, 35644, v341);
                                        }
                                        hx.yb[76] = v353;
                                        if (((int)(NativeSupport.raw(35645, v352))) != 0) {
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
                                            v343 = NativeSupport.newString(stack);
                                            v352 = v343.intern();
                                            v345 = NewGlobalRef(v352);
                                            v352 = sub_46EF4360ED20(env, 35645, v345);
                                        }
                                        hx.yb[77] = v352;
                                        if (((int)(NativeSupport.raw(35646, v351))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v347 = NativeSupport.newString(stack);
                                            v351 = v347.intern();
                                            v349 = NewGlobalRef(v351);
                                            v351 = sub_46EF4360ED20(env, 35646, v349);
                                        }
                                        hx.yb[78] = v351;
                                        return;
                                    }
        }
                                // label LABEL_247:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(stack);
                            v426 = v45.intern();
                            v47 = NewGlobalRef(v426);
                            v426 = sub_46EF4360ED20(env, 35571, v47);
                            if (hx.zb != 0) {
                                // goto LABEL_30;
                            }
                        }
                        // goto LABEL_247;
                    }
                }
                // goto LABEL_247;
            }
        }
        // goto LABEL_247;
    }

    // native EA: 0x46ef3aeefd50  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class r(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = hx.q(arg0);
        v54 = v53;
        if (hx.yb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hx.yb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hx.yb[0] == 0) || (v15 = hx.yb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hx.yb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hx.class == 0) {
            // goto LABEL_41;
        }
        if (hx.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hx.zb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hx.class, hx.zb);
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
        if (hx.class == 0) {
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
        if (hx.class == 0) {
            // goto LABEL_41;
        }
        if (hx.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hx.class, hx.yb);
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

    // native EA: 0x46ef3aef0530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field i(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef3aef09b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field j(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hx.class == 0) {
            // goto LABEL_4;
        }
        if (hx.i == 0) {
            // goto LABEL_4;
        }
        v30 = hx.i(arg0);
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
                if (hx.class == 0) {
                    // goto LABEL_4;
                }
                if (hx.j == 0) {
                    // goto LABEL_4;
                }
                v30 = hx.j(v30);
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

    // native EA: 0x46ef3aef0d90  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field s(long arg0, long arg1) {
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

        if (hx.class == 0) {
            // goto LABEL_4;
        }
        if (hx.q == 0) {
            // goto LABEL_4;
        }
        v150 = hx.q(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hx.yb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hx.yb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hx.yb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hx.yb[0] != 0) {
            v16 = hx.yb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hx.zb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hx.zb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hx.zb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hx.zb[0] != 0) {
                        v150 = hx.zb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hx.zb[0] != 0) {
                            v150 = hx.zb[0].substring(v151);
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
                            if (hx.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hx.r == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hx.r(v150);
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
                            if (hx.zb[0] != 0) {
                                v150 = hx.zb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hx.zb[0] != 0) {
                                    v150 = hx.zb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hx.zb[0] != 0) {
                                        v150 = hx.zb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hx.r(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hx.i == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hx.i(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hx.yb == 0) {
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
                                                if (hx.yb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hx.yb[(int)v151] = v124;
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
                                                        if (hx.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hx.j == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hx.j(v150);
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
                                            if (hx.zb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hx.zb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(35647, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 35647, v94);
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
                                                if (((int)(NativeSupport.raw(35648, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 35648, v148);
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
                                            if (hx.zb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hx.zb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hx.zb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hx.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hx.r == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hx.r(&0x16991550C68FF);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hx.zb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hx.class == 0) {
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
        v108 = hx.yb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hx.yb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hx.yb[0].getKey();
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

    // native EA: 0x46ef3aef2d70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method i(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef3aef34f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method j(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hx.class == 0) {
            // goto LABEL_4;
        }
        if (hx.i == 0) {
            // goto LABEL_4;
        }
        v37 = hx.i(arg0);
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
                if (hx.class == 0) {
                    // goto LABEL_4;
                }
                if (hx.j == 0) {
                    // goto LABEL_4;
                }
                v37 = hx.j(v37);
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

    // native EA: 0x46ef3aef3950  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method t(long arg0, long arg1) {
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

        if (hx.class == 0) {
            // goto LABEL_4;
        }
        if (hx.q == 0) {
            // goto LABEL_4;
        }
        v315 = hx.q(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hx.yb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hx.yb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hx.yb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hx.yb[0] == 0) || (v16 = hx.yb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hx.yb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hx.yb[0] != 0) {
                v315 = hx.yb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.zb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.zb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.zb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.zb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.zb[0].substring(v316);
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
        if (hx.class == 0) {
            // goto LABEL_4;
        }
        if (hx.r == 0) {
            // goto LABEL_4;
        }
        v315 = hx.r(v315);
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
        if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.zb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.zb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.zb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.zb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.zb[0].substring(v316);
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
                if (hx.class == 0) {
                    // goto LABEL_4;
                }
                if (hx.r == 0) {
                    // goto LABEL_4;
                }
                v315 = hx.r(v315);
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
        if (hx.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hx.i == 0) {
                // goto LABEL_4;
            }
            v315 = hx.i(&AbstractMap.SimpleImmutableEntry.zb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.zb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(35649, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 35649, v105);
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
            if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.zb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hx.r(&0x16991550C68FF);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.zb[0].getInterfaces();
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
                            if (hx.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hx.j == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hx.j(v315);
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
                        if (hx.yb == 0) {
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
                        if (hx.yb == 0) {
                            // goto LABEL_289;
                        }
                        hx.yb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(35650, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 35650, v172);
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
                        if (((int)(NativeSupport.raw(35651, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 35651, v197);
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
                        if (hx.yb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hx.yb[0].getName();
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
                        if (hx.yb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hx.yb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.zb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.zb[0][0];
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
                                if (((int)(NativeSupport.raw(35652, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 35652, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.zb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.zb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.zb[0].toString();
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
                        if (hx.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hx.r == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hx.r(&0x16991550C68FF);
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
            if (hx.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.yb == 0) {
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
        if (Class.yb == 0) {
            // goto LABEL_289;
        }
        Class.yb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3aef6e70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle e(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 213) {
            if ((((int)v138) != 103) && (((int)v138) != 117)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 249) || (((int)v138) == 214)) {
            // label LABEL_11:
            if (hx.class == 0) {
                // goto LABEL_22;
            }
            if (hx.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (hx.s == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, hx.class, hx.s, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (hx.yb == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, hx.class, hx.yb);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (hx.q == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, hx.class, hx.q, arg4);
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
                        case 103:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 117:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 214:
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
        if (hx.class == 0) {
            // goto LABEL_22;
        }
        if (hx.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, hx.class, hx.t, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (hx.yb == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, hx.class, hx.yb);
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
        if (hx.q == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, hx.class, hx.q, arg4);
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
                                if (v138 == 202) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 66) {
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
        if (((int)(NativeSupport.raw(35653, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 35653, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(35654, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 35654, v110);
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
        if (((int)(NativeSupport.raw(35655, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 35655, v113);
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

    // native EA: 0x46ef3aef8c90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object e(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = hx.e(arg0);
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

    // native EA: 0x46ef3aef9310  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite h(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (hx.class == 0) {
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
        if (hx.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, &aBxes[2]);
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
        if (((int)(NativeSupport.raw(35656, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 35656, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(35657, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 35657, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(35658, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 35658, v79);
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
            super.<init>(v86, hx.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3aefa4c0  (()V)
    // lift confidence: low
    private static void _205ea738e1a54f3e3ae7c01eff3cb315() {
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
            Object[] v378 = new Object[89];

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
        if (odd.cA == 0) {
            // goto LABEL_4;
        }
        v283 = odd.cA(v283);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hx.class == 0) {
            // goto LABEL_4;
        }
        if (hx.db == 0) {
            // goto LABEL_4;
        }
        hx.db = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v283 = 79;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v283 = new Object[(int)v283];
        if (v283 == 0) {
            // goto LABEL_4;
        }
        if (hx.yb == 0) {
            // goto LABEL_4;
        }
        hx.yb = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v283 = 79;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v283 = new String[(int)v283];
        if (v283 == 0) {
            // goto LABEL_4;
        }
        if (hx.zb == 0) {
            // goto LABEL_4;
        }
        hx.zb = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hx.N == 0) {
            // goto LABEL_4;
        }
        hx.N();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hx.db == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = hx.db ^ 0x21C2146FC805;
        if (((int)(NativeSupport.raw(35659, v316))) != 0) {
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
            v24 = sub_46EF4360ED20(env, 35659, v44);
        }
        v283 = Cipher.getInstance(v24);
        v284 = (int)(((int)(v283 >>> 32)) >>> 32);
        v284 = 2;
        if (((int)(NativeSupport.raw(35660, v315))) != 0) {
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
            v29 = sub_46EF4360ED20(env, 35660, v47);
        }
        v285.m256i_i64[0] = v29;
        v285.m256i_i64[0] = SecretKeyFactory.getInstance(v285);
        v285.m256i_i32[2] = 8;
        v33 = new byte[8];
        v285.m256i_i64[1] = v33;
        if (v33 != 0) {
            v285.m256i_i64[2] = v33;
            v285.m256i_i32[6] = 0;
            v35 = HIBYTE(hx.db);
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
            if (((int)(NativeSupport.raw(35661, v314))) != 0) {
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
                v64 = sub_46EF4360ED20(env, 35661, v79);
            }
            v284 = -1;
            if (((int)(NativeSupport.raw(35662, v313))) != 0) {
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
                v65 = sub_46EF4360ED20(env, 35662, v82);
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
            if (hx.class == 0) {
                // goto LABEL_4;
            }
            if (hx.b == 0) {
                // goto LABEL_4;
            }
            v284 = hx.b(v284);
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
            if (hx.class == 0) {
                // goto LABEL_4;
            }
            if (hx.ib == 0) {
                // goto LABEL_4;
            }
            hx.ib = v284;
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
            if (hx.class == 0) {
                // goto LABEL_4;
            }
            if (hx.pb == 0) {
                // goto LABEL_4;
            }
            hx.pb = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(35663, v312))) != 0) {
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
                v93 = sub_46EF4360ED20(env, 35663, v96);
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
            if (((int)(NativeSupport.raw(35664, v311))) != 0) {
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
                v101 = sub_46EF4360ED20(env, 35664, v104);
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
            v283 = 42;
            v129 = new long[42];
            if (v129 == 0) {
                // goto LABEL_4;
            }
            v283 = 0;
            if (((int)(NativeSupport.raw(35665, v310))) != 0) {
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
                v131 = sub_46EF4360ED20(env, 35665, v134);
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
            if (((int)(NativeSupport.raw(35666, v309))) != 0) {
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
                v144 = sub_46EF4360ED20(env, 35666, v147);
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
                                                                if (((int)(NativeSupport.raw(35667, v308))) != 0) {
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
                                                                    v231 = sub_46EF4360ED20(env, 35667, v238);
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
                                                                    hx.nb = v129;
                                                                    v276 = new ConcurrentHashMap();
                                                                    if (v276 != 0) {
                                                                        if (v276 == 0) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        super.<init>();
                                                                        hx.ob = v276;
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
                                                            if (((int)(NativeSupport.raw(35668, v307))) != 0) {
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
                                                                v240 = sub_46EF4360ED20(env, 35668, v243);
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
