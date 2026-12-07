package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/UU  (readable: UU)
public abstract class UU extends UI {

    private AQ k; // La/AQ;
    private AQ E; // La/AQ;
    private static int[] r; // [I
    private static long c; // J
    private static long[] i; // [J
    private static ConcurrentMap j; // Ljava/util/concurrent/ConcurrentMap;
    private static Map p; // Ljava/util/Map;
    private static Object[] w; // [Ljava/lang/Object;
    private static String[] z; // [Ljava/lang/String;

    public UU(int arg0, De arg1, String arg2, ym arg3) {
        // non-native constructor; body in original jar
    }

    public void u() {
        // non-native method; body present in original jar bytecode
    }

    protected boolean q() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef41977c60  (()Z)
    // lift confidence: low
    protected boolean O() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v21;
            long v27;
            long v28;
            long v32;
            byte v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v49;
            long v51;
            long v58;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v85;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v107;
            long v111;
            long v113;
            long v119;
            long v122;
            long v124;
            long v130;
            long v131;
            long v135;
            long v137;
            long v139;
            long v146;
            long v151;
            long v154;
            long v162;
            long v164;
            long v170;
            long v173;
            long v175;
            long v182;
            long v190;
            long v198;
            long v200;
            long v206;
            long v215;
            long v216;
            long v217;

        if (((int)(NativeSupport.raw(62162, v215))) == 0) {
            v49 = Object.lookup();
            return false;
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v58 = MethodType.methodType();
            v216 = v49.findStatic();
            return false;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v49;
            v74[1] = "\u00e5";
            v74[2] = v72;
            v215 = InternalUtil.invokeMethodHandle();
            v215 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 62162, v80);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(62163, v215))) != 0) {
            // label LABEL_16:
            v20 = env;
            v21 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
            v21[0] = self;
            v27 = Long.valueOf();
            v21[1] = v27;
            v28 = Long.valueOf();
            v21[2] = v28;
            v32 = InternalUtil.invokeSpread();
            v34 = v32.booleanValue();
            if ((v18 != 0) && (v34 != 0)) {
                if (((int)(NativeSupport.raw(62165, v215))) == 0) {
                    v173 = Object.lookup();
                    return false;
                    v175 = new Class[3];
                    v175[0] = MethodHandles.Lookup.class;
                    v175[1] = String.class;
                    v175[2] = MethodType.class;
                    v182 = MethodType.methodType();
                    return false;
                    v173.findStatic();
                    v190 = new Class[2];
                    v190[0] = Long.TYPE;
                    v190[1] = Long.TYPE;
                    v198 = MethodType.methodType();
                    v200 = new Object[3];
                    v200[0] = v173;
                    v200[1] = "\u00e5";
                    v200[2] = v198;
                    v215 = InternalUtil.invokeMethodHandle();
                    v215 = InternalUtil.spreadOf();
                    v206 = NewGlobalRef(v215);
                    v215 = sub_46EF4360ED20(a1, 62165, v206);
                }
                v36 = new Object[2];
                v41 = Long.valueOf();
                v36[0] = v41;
                v42 = Long.valueOf();
                v36[1] = v42;
                v46 = InternalUtil.invokeSpread();
                v46.booleanValue();
            }
            return false;
            // goto LABEL_72;
            // goto LABEL_99;
        }
        // label LABEL_72:
        v83 = NativeSupport.exceptionOccurred();
        // goto LABEL_100;
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_99;
        }
        v85 = NativeSupport.raw(a1, 3, Class.class, 0);
        v20 = env;
        // label LABEL_99:
        v83 = NativeSupport.raw(a1);
        // goto LABEL_100;
        NativeSupport.raw(a1, v85, 2, v88);
        if (methodType == 0) {
            // goto LABEL_72;
        }
        v91 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        // goto LABEL_72;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_72;
        }
        v93 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "f");
            v82.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            if (Boolean.class == 0) {
                // goto LABEL_72;
            }
            v99 = env;
            v217 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_99;
            }
            v101 = NativeSupport.raw(a1, 3, Class.class, 0);
            v20 = env;
            if (Object.class == 0) {
                // goto LABEL_99;
            }
            NativeSupport.raw(a1, v101, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_72;
            }
            v99 = env;
            v107 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v101[1] = v107;
            v101[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_72;
            }
            v111 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            v20 = env;
            v113 = NativeSupport.raw(a1, 3, Object.class, 0, v101, v91);
            v113[0] = v82;
            v113[1] = "\u00de";
            v113[2] = v111;
            v215 = InternalUtil.invokeMethodHandle();
            v215 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 62163, v119);
            // goto LABEL_16;
            // goto LABEL_72;
            // goto LABEL_99;
            v83 = NativeSupport.raw(a1);
        } else {
            v83 = NativeSupport.raw(a1);
        }
        // label LABEL_100:
        v122 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_115;
        }
        if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
            // label LABEL_115:
            Throw(v83);
            return false;
        }
        if (((int)(NativeSupport.raw(62164, v215))) == 0) {
            v137 = Object.lookup();
            return false;
            v139 = new Class[3];
            v139[0] = MethodHandles.Lookup.class;
            v139[1] = String.class;
            v139[2] = MethodType.class;
            v146 = MethodType.methodType();
            return false;
            v137.findStatic();
            return false;
            v151 = new Class[3];
            v154 = env;
            NativeSupport.raw(a1, v151, 0, Object.class);
            v151[1] = Long.TYPE;
            v151[2] = Long.TYPE;
            v162 = MethodType.methodType();
            v164 = new Object[3];
            v164[0] = v137;
            v164[1] = "\u00e5";
            v164[2] = v162;
            v215 = InternalUtil.invokeMethodHandle();
            v215 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 62164, v170);
        }
        v124 = new Object[3];
        v124[0] = v83;
        v130 = Long.valueOf();
        v124[1] = v130;
        v131 = Long.valueOf();
        v124[2] = v131;
        v135 = InternalUtil.invokeSpread();
        if (v135 != 0) {
            Throw(v135);
        }
    }

    // native EA: 0x46ef4197a130  ((JS)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$new$0(long arg0, short arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v27;
            long v29;
            long v31;
            long v37;
            long v38;
            long v42;
            byte v44;
            int v47;
            long v49;
            long v52;
            long v60;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v85;
            long v87;
            long v93;
            long v97;
            long v102;
            long v103;
            long v108;
            long v111;
            long v119;
            long v121;
            long v127;
            long v128;
            long v132;
            long v133;
            long v137;
            long v139;
            long v145;
            long v150;
            long v153;
            long v161;
            long v163;
            long v169;
            long v171;
            long v177;
            long v182;
            long v187;
            long v188;
            long v190;
            long v192;

        v190 = 48;
        v12 = ((arg0 << 16) | arg1) ^ UU.c;
        if (((int)(NativeSupport.raw(62167, v187))) == 0) {
            v49 = Object.lookup();
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v192 = v49.findStatic();
            return null;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v49;
            v75[1] = "\u00e5";
            v75[2] = v73;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 62167, v81);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (self == 0) {
            v26 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_94;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
        }
        if (UU.class == 0) {
            // goto LABEL_67;
        }
        v26 = env;
        v27 = NativeSupport.raw(a1, self, self.k);
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        if (((int)(NativeSupport.raw(62168, v187))) != 0) {
            // label LABEL_20:
            v29 = env;
            v31 = NativeSupport.raw(a1, 3, Object.class, 0);
            v31[0] = v27;
            if (Long.class == 0) {
                // goto LABEL_67;
            }
            if (Long.class == 0) {
                // goto LABEL_67;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_67;
            }
            v37 = Long.valueOf();
            v31[1] = v37;
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            v38 = Long.valueOf();
            v31[2] = v38;
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_67;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_67;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_67;
            }
            v42 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            v26 = env;
            v44 = NativeSupport.raw(a1, v42, Boolean.class);
            if (v44 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_67;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_67;
                }
                if (v42 != 0) {
                    v47 = v42.booleanValue();
                    v188 = v47;
                    if (v24 != 0) {
                        v188 = v47 == 0;
                    }
                    v188 = Boolean.valueOf(v188);
                    return null;
                    // goto LABEL_67;
                }
        }
            v26 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_67;
            // goto LABEL_94;
            // label LABEL_88:
            v83 = NativeSupport.raw(a1);
            // goto LABEL_95;
        }
        if (Object.class == 0) {
            // goto LABEL_67;
        }
        if (lookup == 0) {
            // goto LABEL_67;
        }
        v85 = Object.lookup();
        // goto LABEL_67;
        v29 = env;
        if (Class.class == 0) {
            // goto LABEL_88;
        }
        v87 = NativeSupport.raw(a1, 3, Class.class, 0);
        v29 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_88;
        }
        NativeSupport.raw(a1, v87, 0, MethodHandles.Lookup.class);
        v29 = env;
        if (String.class == 0) {
            // goto LABEL_88;
        }
        NativeSupport.raw(a1, v87, 1, String.class);
        v29 = env;
        if (MethodType.class == 0) {
            // goto LABEL_88;
        }
        NativeSupport.raw(a1, v87, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_67;
        }
        v93 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        if (UU.class == 0) {
            // goto LABEL_67;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_67;
        }
        v97 = env;
        if (self.findStatic == 0) {
            v83 = NativeSupport.raw(a1);
            // goto LABEL_95;
        }
        v182 = NativeSupport.raw(a1, "f");
        v192 = v85.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        if (Object.class == 0) {
            // goto LABEL_67;
        }
        v29 = env;
        if (Class.class == 0) {
            // goto LABEL_88;
        }
        v102 = NativeSupport.raw(a1, 3, Class.class, 0, v182, v93, MethodHandles.Lookup.class, v187);
        v103 = env;
        NativeSupport.raw(a1, v102, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_67:
            v83 = NativeSupport.exceptionOccurred();
            // goto LABEL_95;
        }
        v26 = env;
        v108 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v102[1] = v108;
        v102[2] = Long.TYPE;
        v111 = MethodType.methodType();
        v29 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v171 = NativeSupport.raw(a1, 3, Object.class, 0, v102);
        v171[0] = v85;
        v171[1] = "\u00de";
        v171[2] = v111;
        if (InternalUtil.class == 0) {
            // goto LABEL_67;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_67;
        }
        v187 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_67;
        }
        v187 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        v177 = NewGlobalRef(v187);
        v187 = sub_46EF4360ED20(a1, 62168, v177);
        // goto LABEL_20;
        // goto LABEL_67;
        // label LABEL_94:
        v83 = NativeSupport.raw(a1);
        // label LABEL_95:
        v119 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_110;
        }
        if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
            // label LABEL_110:
            v133 = env;
            // goto LABEL_111;
        }
        if (((int)(NativeSupport.raw(62171, v187))) == 0) {
            v137 = Object.lookup();
            return null;
            v139 = new Class[3];
            v139[0] = MethodHandles.Lookup.class;
            v139[1] = String.class;
            v139[2] = MethodType.class;
            v145 = MethodType.methodType();
            return null;
            v137.findStatic();
            return null;
            v150 = new Class[3];
            v153 = env;
            NativeSupport.raw(a1, v150, 0, Object.class);
            v150[1] = Long.TYPE;
            v150[2] = Long.TYPE;
            v161 = MethodType.methodType();
            v163 = new Object[3];
            v163[0] = v137;
            v163[1] = "\u00e5";
            v163[2] = v161;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 62171, v169);
        }
        v121 = new Object[3];
        v121[0] = v83;
        v127 = Long.valueOf();
        v121[1] = v127;
        v128 = Long.valueOf();
        v121[2] = v128;
        v132 = InternalUtil.invokeSpread();
        if (v132 != 0) {
            v133 = env;
            // label LABEL_111:
            NativeSupport.raw(a1, v132);
            return null;
        }
    }

    public static void U(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] V() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4197bef0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl c(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef4197bf00  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2C88;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (UU.j == 0) {
            // goto LABEL_206;
        }
        v158 = UU.j.get(v9);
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
        if (UU.i == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= UU.i.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(UU.i, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(UU.i, v40, 2);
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
        if (UU.p == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = UU.p.get(v158);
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
            if (((int)(NativeSupport.raw(62169, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 62169, v119);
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
            if (((int)(NativeSupport.raw(62170, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 62170, v125);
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
                        if (((int)(NativeSupport.raw(62172, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x550055002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 62172, v155);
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
            if (UU.class == 0) {
                // goto LABEL_185;
            }
            if (UU.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (UU.p == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, UU.class, UU.p);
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
        if (UU.j == 0) {
            // goto LABEL_206;
        }
        v158 = UU.j.putIfAbsent(v9);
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

    // native EA: 0x46ef4197e3a0  ((IJIIJ)I)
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

    // native EA: 0x46ef4197e4a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = UU.c(v73);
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

    // native EA: 0x46ef4197f0a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (UU.class == 0) {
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
        if (((int)(NativeSupport.raw(62173, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 62173, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(62174, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 62174, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(62175, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 62175, v86);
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

    // native EA: 0x46ef41980310  ((JJ)I)
    // lift confidence: low
    private static int i(long arg0, long arg1) {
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
        if (UU.class == 0) {
            // goto LABEL_138;
        }
        if (UU.z == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (UU.z == 0) {
            // goto LABEL_135;
        }
        if (v6 >= UU.z.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (UU.z[0] != 0) {
            // goto LABEL_7;
        }
        if (UU.class == 0) {
            // goto LABEL_138;
        }
        if (UU.w == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (UU.w == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= UU.w.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((UU.w[0] != 0) && ((UU.w[0] instanceof String) != 0)) {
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
                    v62 = ((-28) + ((v5 >> 35) & 0x7F)) + ((((-28) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = UU.w[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (UU.w[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = UU.w[0].toCharArray();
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
                        if (UU.class == 0) {
                            break;
                        }
                        if (UU.z == 0) {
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
                        if (UU.z == 0) {
                            // goto LABEL_135;
                        }
                        UU.z[(int)v6] = v50;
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

    // native EA: 0x46ef419811d0  (()V)
    // lift confidence: low
    private static void f() {
            long v39;
            long v41;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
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
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;
            long v212;
            long v213;
            long v214;
            Object[] v216 = new Object[37];
            Object[] v227 = new Object[4];
            Object[] v230 = new Object[3];
            Object[] v232 = new Object[4];
            Object[] v234 = new Object[4];
            Object[] v236 = new Object[5];
            Object[] v239 = new Object[5];
            Object[] v242 = new Object[6];
            Object[] v245 = new Object[5];
            Object[] v257 = new Object[8];
            Object[] v260 = new Object[8];
            Object[] v263 = new Object[8];
            Object[] v276 = new Object[4];
            Object[] v277 = new Object[4];
            Object[] v278 = new Object[8];
            Object[] v280 = new Object[6];
            Object[] v281 = new Object[6];
            Object[] v282 = new Object[6];
            Object[] v283 = new Object[6];
            Object[] v284 = new Object[6];
            Object[] v285 = new Object[6];
            Object[] v286 = new Object[6];
            Object[] v287 = new Object[13];

        if (((int)(NativeSupport.raw(62176, v214))) != 0) {
            if (UU.w != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x66003200330046);
            v214 = v39.intern();
            v41 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(env, 62176, v41);
            if (UU.w != 0) {
                // label LABEL_7:
                UU.w[0] = v214;
                if (((int)(NativeSupport.raw(62177, v213))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0xE0067003B0036);
                    v213 = v43.intern();
                    v45 = NewGlobalRef(v213);
                    v213 = sub_46EF4360ED20(env, 62177, v45);
                }
                UU.w[1] = v213;
                if (((int)(NativeSupport.raw(62178, v212))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&0x27004A005B0006);
                    v212 = v46.intern();
                    v48 = NewGlobalRef(v212);
                    v212 = sub_46EF4360ED20(env, 62178, v48);
                }
                UU.w[2] = v212;
                if (((int)(NativeSupport.raw(62179, v211))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v211 = v49.intern();
                    v51 = NewGlobalRef(v211);
                    v211 = sub_46EF4360ED20(env, 62179, v51);
                }
                UU.w[3] = v211;
                if (((int)(NativeSupport.raw(62180, v210))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x520047007F0071);
                    v210 = v52.intern();
                    v54 = NewGlobalRef(v210);
                    v210 = sub_46EF4360ED20(env, 62180, v54);
                }
                UU.w[4] = v210;
                if (((int)(NativeSupport.raw(62181, v209))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v209 = v55.intern();
                    v57 = NewGlobalRef(v209);
                    v209 = sub_46EF4360ED20(env, 62181, v57);
                }
                UU.w[5] = v209;
                if (((int)(NativeSupport.raw(62182, v208))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x73007B00680028);
                    v208 = v58.intern();
                    v60 = NewGlobalRef(v208);
                    v208 = sub_46EF4360ED20(env, 62182, v60);
                }
                UU.w[6] = v208;
                if (((int)(NativeSupport.raw(62183, v207))) != 0) {
                } else {
                    __rdtsc();
                    v61 = NativeSupport.newString(&0x1003A0002000B);
                    v207 = v61.intern();
                    v63 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(env, 62183, v63);
                }
                UU.w[7] = v207;
                UU.w[8] = Double.TYPE;
                if (((int)(NativeSupport.raw(62184, v206))) != 0) {
                    if (UU.z != 0) {
                        // goto LABEL_38;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v206 = v64.intern();
                    v66 = NewGlobalRef(v206);
                    v206 = sub_46EF4360ED20(env, 62184, v66);
                    if (UU.z != 0) {
                        // label LABEL_38:
                        UU.z[8] = v206;
                        if (((int)(NativeSupport.raw(62185, v205))) != 0) {
                        } else {
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x17002B00540073);
                            v205 = v67.intern();
                            v69 = NewGlobalRef(v205);
                            v205 = sub_46EF4360ED20(env, 62185, v69);
                        }
                        UU.w[9] = v205;
                        UU.w[10] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(62186, v204))) != 0) {
                            if (UU.z != 0) {
                                // goto LABEL_51;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v70 = NativeSupport.newString(stack);
                            v204 = v70.intern();
                            v72 = NewGlobalRef(v204);
                            v204 = sub_46EF4360ED20(env, 62186, v72);
                            if (UU.z != 0) {
                                // label LABEL_51:
                                UU.z[10] = v204;
                                UU.w[11] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(62187, v203))) != 0) {
                                    if (UU.z != 0) {
                                        // label LABEL_61:
                                        UU.z[11] = v203;
                                        if (((int)(NativeSupport.raw(62188, v202))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v202 = v76.intern();
                                            v78 = NewGlobalRef(v202);
                                            v202 = sub_46EF4360ED20(env, 62188, v78);
                                        }
                                        UU.w[12] = v202;
                                        UU.w[13] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(62189, v201))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v87 = NativeSupport.newString(stack);
                                            v201 = v87.intern();
                                            v89 = NewGlobalRef(v201);
                                            v201 = sub_46EF4360ED20(env, 62189, v89);
                                        }
                                        if (UU.z != 0) {
                                            UU.z[13] = v201;
                                            if (((int)(NativeSupport.raw(62190, v200))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x3E004A0029005D);
                                                v200 = v91.intern();
                                                v93 = NewGlobalRef(v200);
                                                v200 = sub_46EF4360ED20(env, 62190, v93);
                                            }
                                            UU.w[14] = v200;
                                            if (((int)(NativeSupport.raw(62191, v199))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v95 = NativeSupport.newString(stack);
                                                v199 = v95.intern();
                                                v97 = NewGlobalRef(v199);
                                                v199 = sub_46EF4360ED20(env, 62191, v97);
                                            }
                                            UU.w[15] = v199;
                                            if (((int)(NativeSupport.raw(62192, v198))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x7C00530034004D);
                                                v198 = v99.intern();
                                                v101 = NewGlobalRef(v198);
                                                v198 = sub_46EF4360ED20(env, 62192, v101);
                                            }
                                            UU.w[16] = v198;
                                            if (((int)(NativeSupport.raw(62193, v197))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x40001100220043);
                                                v197 = v103.intern();
                                                v105 = NewGlobalRef(v197);
                                                v197 = sub_46EF4360ED20(env, 62193, v105);
                                            }
                                            UU.w[17] = v197;
                                            if (((int)(NativeSupport.raw(62194, v196))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&3211293);
                                                v196 = v107.intern();
                                                v109 = NewGlobalRef(v196);
                                                v196 = sub_46EF4360ED20(env, 62194, v109);
                                            }
                                            UU.w[18] = v196;
                                            if (((int)(NativeSupport.raw(62195, v195))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(stack);
                                                v195 = v111.intern();
                                                v113 = NewGlobalRef(v195);
                                                v195 = sub_46EF4360ED20(env, 62195, v113);
                                            }
                                            UU.w[19] = v195;
                                            if (((int)(NativeSupport.raw(62196, v194))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v115 = NativeSupport.newString(stack);
                                                v194 = v115.intern();
                                                v117 = NewGlobalRef(v194);
                                                v194 = sub_46EF4360ED20(env, 62196, v117);
                                            }
                                            UU.w[20] = v194;
                                            if (((int)(NativeSupport.raw(62197, v193))) != 0) {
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
                                                v119 = NativeSupport.newString(&0x6E004C00720050);
                                                v193 = v119.intern();
                                                v121 = NewGlobalRef(v193);
                                                v193 = sub_46EF4360ED20(env, 62197, v121);
                                            }
                                            UU.w[21] = v193;
                                            if (((int)(NativeSupport.raw(62198, v192))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(stack);
                                                v192 = v123.intern();
                                                v125 = NewGlobalRef(v192);
                                                v192 = sub_46EF4360ED20(env, 62198, v125);
                                            }
                                            UU.w[22] = v192;
                                            if (((int)(NativeSupport.raw(62199, v191))) != 0) {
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
                                                v127 = NativeSupport.newString(stack);
                                                v191 = v127.intern();
                                                v129 = NewGlobalRef(v191);
                                                v191 = sub_46EF4360ED20(env, 62199, v129);
                                            }
                                            UU.w[23] = v191;
                                            if (((int)(NativeSupport.raw(62200, v190))) != 0) {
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
                                                v131 = NativeSupport.newString(stack);
                                                v190 = v131.intern();
                                                v133 = NewGlobalRef(v190);
                                                v190 = sub_46EF4360ED20(env, 62200, v133);
                                            }
                                            UU.w[24] = v190;
                                            if (((int)(NativeSupport.raw(62201, v189))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v135 = NativeSupport.newString(stack);
                                                v189 = v135.intern();
                                                v137 = NewGlobalRef(v189);
                                                v189 = sub_46EF4360ED20(env, 62201, v137);
                                            }
                                            UU.w[25] = v189;
                                            if (((int)(NativeSupport.raw(62202, v188))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v188 = v139.intern();
                                                v141 = NewGlobalRef(v188);
                                                v188 = sub_46EF4360ED20(env, 62202, v141);
                                            }
                                            UU.w[26] = v188;
                                            if (((int)(NativeSupport.raw(62203, v187))) != 0) {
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
                                                v143 = NativeSupport.newString(stack);
                                                v187 = v143.intern();
                                                v145 = NewGlobalRef(v187);
                                                v187 = sub_46EF4360ED20(env, 62203, v145);
                                            }
                                            UU.w[27] = v187;
                                            if (((int)(NativeSupport.raw(62204, v186))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v186 = v147.intern();
                                                v149 = NewGlobalRef(v186);
                                                v186 = sub_46EF4360ED20(env, 62204, v149);
                                            }
                                            UU.w[28] = v186;
                                            if (((int)(NativeSupport.raw(62205, v185))) != 0) {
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
                                                v151 = NativeSupport.newString(stack);
                                                v185 = v151.intern();
                                                v153 = NewGlobalRef(v185);
                                                v185 = sub_46EF4360ED20(env, 62205, v153);
                                            }
                                            UU.w[29] = v185;
                                            if (((int)(NativeSupport.raw(62206, v184))) != 0) {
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
                                                v155 = NativeSupport.newString(&0x46001700140025);
                                                v184 = v155.intern();
                                                v157 = NewGlobalRef(v184);
                                                v184 = sub_46EF4360ED20(env, 62206, v157);
                                            }
                                            UU.w[30] = v184;
                                            if (((int)(NativeSupport.raw(62207, v183))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(stack);
                                                v183 = v159.intern();
                                                v161 = NewGlobalRef(v183);
                                                v183 = sub_46EF4360ED20(env, 62207, v161);
                                            }
                                            UU.w[31] = v183;
                                            if (((int)(NativeSupport.raw(62208, v182))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(stack);
                                                v182 = v163.intern();
                                                v165 = NewGlobalRef(v182);
                                                v182 = sub_46EF4360ED20(env, 62208, v165);
                                            }
                                            UU.w[32] = v182;
                                            if (((int)(NativeSupport.raw(62209, v181))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v167 = NativeSupport.newString(stack);
                                                v181 = v167.intern();
                                                v169 = NewGlobalRef(v181);
                                                v181 = sub_46EF4360ED20(env, 62209, v169);
                                            }
                                            UU.w[33] = v181;
                                            if (((int)(NativeSupport.raw(62210, v180))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v171 = NativeSupport.newString(stack);
                                                v180 = v171.intern();
                                                v173 = NewGlobalRef(v180);
                                                v180 = sub_46EF4360ED20(env, 62210, v173);
                                            }
                                            UU.w[34] = v180;
                                            if (((int)(NativeSupport.raw(62211, v179))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v175 = NativeSupport.newString(stack);
                                                v179 = v175.intern();
                                                v177 = NewGlobalRef(v179);
                                                v179 = sub_46EF4360ED20(env, 62211, v177);
                                            }
                                            UU.w[35] = v179;
                                            return;
                                        }
                                        // label LABEL_142:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    v203 = v73.intern();
                                    v75 = NewGlobalRef(v203);
                                    v203 = sub_46EF4360ED20(env, 62187, v75);
                                    if (UU.z != 0) {
                                        // goto LABEL_61;
                                    }
                                }
                                // goto LABEL_142;
                            }
                        }
                        // goto LABEL_142;
                    }
                }
                // goto LABEL_142;
            }
        }
        // goto LABEL_142;
    }

    // native EA: 0x46ef41984fe0  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class j(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = UU.i(arg0);
        v54 = v53;
        if (UU.w == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= UU.w.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((UU.w[0] == 0) || (v15 = UU.w[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((UU.w[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (UU.class == 0) {
            // goto LABEL_41;
        }
        if (UU.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (UU.z == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, UU.class, UU.z);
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
        if (UU.class == 0) {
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
        if (UU.class == 0) {
            // goto LABEL_41;
        }
        if (UU.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, UU.class, UU.w);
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

    // native EA: 0x46ef419857c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field e(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef41985c40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field f(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (UU.class == 0) {
            // goto LABEL_4;
        }
        if (UU.e == 0) {
            // goto LABEL_4;
        }
        v30 = UU.e(arg0);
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
                if (UU.class == 0) {
                    // goto LABEL_4;
                }
                if (UU.f == 0) {
                    // goto LABEL_4;
                }
                v30 = UU.f(v30);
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

    // native EA: 0x46ef41986020  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field k(long arg0, long arg1) {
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

        if (UU.class == 0) {
            // goto LABEL_4;
        }
        if (UU.i == 0) {
            // goto LABEL_4;
        }
        v150 = UU.i(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UU.w == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (UU.w == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= UU.w.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (UU.w[0] != 0) {
            v16 = UU.w[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (UU.z == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (UU.z == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < UU.z.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (UU.z[0] != 0) {
                        v150 = UU.z[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (UU.z[0] != 0) {
                            v150 = UU.z[0].substring(v151);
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
                            if (UU.class == 0) {
                                // goto LABEL_4;
                            }
                            if (UU.j == 0) {
                                // goto LABEL_4;
                            }
                            v150 = UU.j(v150);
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
                            if (UU.z[0] != 0) {
                                v150 = UU.z[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (UU.z[0] != 0) {
                                    v150 = UU.z[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (UU.z[0] != 0) {
                                        v150 = UU.z[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = UU.j(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (UU.e == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = UU.e(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (UU.w == 0) {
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
                                                if (UU.w == 0) {
                                                    // goto LABEL_182;
                                                }
                                                UU.w[(int)v151] = v124;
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
                                                        if (UU.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (UU.f == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = UU.f(v150);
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
                                            if (UU.z[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = UU.z[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(62232, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 62232, v94);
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
                                                if (((int)(NativeSupport.raw(62233, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 62233, v148);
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
                                            if (UU.z[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = UU.z[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = UU.z[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (UU.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (UU.j == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = UU.j(&0xDB1D1786E15B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = UU.z[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (UU.class == 0) {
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
        v108 = UU.w[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (UU.w[0] == 0) {
            // goto LABEL_182;
        }
        v150 = UU.w[0].getKey();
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

    // native EA: 0x46ef41988000  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method e(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef41988780  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method f(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (UU.class == 0) {
            // goto LABEL_4;
        }
        if (UU.e == 0) {
            // goto LABEL_4;
        }
        v37 = UU.e(arg0);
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
                if (UU.class == 0) {
                    // goto LABEL_4;
                }
                if (UU.f == 0) {
                    // goto LABEL_4;
                }
                v37 = UU.f(v37);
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

    // native EA: 0x46ef41988be0  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method l(long arg0, long arg1) {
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

        if (UU.class == 0) {
            // goto LABEL_4;
        }
        if (UU.i == 0) {
            // goto LABEL_4;
        }
        v315 = UU.i(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UU.w == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (UU.w == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= UU.w.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((UU.w[0] == 0) || (v16 = UU.w[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = UU.w[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (UU.w[0] != 0) {
                v315 = UU.w[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.z == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.z == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.z.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.z[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.z[0].substring(v316);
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
        if (UU.class == 0) {
            // goto LABEL_4;
        }
        if (UU.j == 0) {
            // goto LABEL_4;
        }
        v315 = UU.j(v315);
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
        if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.z[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.z[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.z[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.z[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.z[0].substring(v316);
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
                if (UU.class == 0) {
                    // goto LABEL_4;
                }
                if (UU.j == 0) {
                    // goto LABEL_4;
                }
                v315 = UU.j(v315);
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
        if (UU.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (UU.e == 0) {
                // goto LABEL_4;
            }
            v315 = UU.e(&AbstractMap.SimpleImmutableEntry.z[0]);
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
            if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.z[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(62212, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 62212, v105);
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
            if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.z[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = UU.j(&0xDB1D1786E15B);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.z[0].getInterfaces();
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
                            if (UU.class == 0) {
                                // goto LABEL_4;
                            }
                            if (UU.f == 0) {
                                // goto LABEL_4;
                            }
                            v315 = UU.f(v315);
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
                        if (UU.w == 0) {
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
                        if (UU.w == 0) {
                            // goto LABEL_289;
                        }
                        UU.w[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(62213, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 62213, v172);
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
                        if (((int)(NativeSupport.raw(62214, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 62214, v197);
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
                        if (UU.w[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = UU.w[0].getName();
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
                        if (UU.w[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = UU.w[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.z[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.z[0][0];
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
                                if (((int)(NativeSupport.raw(62215, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 62215, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.z[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.z[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.z[0].toString();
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
                        if (UU.class == 0) {
                            // goto LABEL_4;
                        }
                        if (UU.j == 0) {
                            // goto LABEL_4;
                        }
                        v315 = UU.j(&0xDB1D1786E15B);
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
            if (UU.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.w == 0) {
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
        if (Class.w == 0) {
            // goto LABEL_289;
        }
        Class.w[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef4198c100  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 223) {
            if ((((int)v138) != 79) && (((int)v138) != 103)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 240) || (((int)v138) == 224)) {
            // label LABEL_11:
            if (UU.class == 0) {
                // goto LABEL_22;
            }
            if (UU.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (UU.k == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, UU.class, UU.k, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (UU.w == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, UU.class, UU.w);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (UU.i == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, UU.class, UU.i, arg4);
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
                        case 240:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 224:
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
        if (UU.class == 0) {
            // goto LABEL_22;
        }
        if (UU.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, UU.class, UU.l, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (UU.w == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, UU.class, UU.w);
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
        if (UU.i == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, UU.class, UU.i, arg4);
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
                                if (v138 == 229) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 222) {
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
        if (((int)(NativeSupport.raw(62216, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 62216, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(62217, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 62217, v110);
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
        if (((int)(NativeSupport.raw(62218, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 62218, v113);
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

    // native EA: 0x46ef4198df20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = UU.c(arg0);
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

    // native EA: 0x46ef4198e5a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite f(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (UU.class == 0) {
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
        if (UU.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "c");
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
        if (((int)(NativeSupport.raw(62219, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 62219, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(62220, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 62220, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(62221, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 62221, v79);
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
            super.<init>(v86, UU.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef4198f750  (()V)
    // lift confidence: low
    private static void _ce26c93115ab8c7353edd3cbcf7e3b99() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v52;
            int v55;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v83;
            long v86;
            long v88;
            long v94;
            long v95;
            long v97;
            long v98;
            long v100;
            int v102;
            int v105;
            long v112;
            long v117;
            long v119;
            long v120;
            long v122;
            long v130;
            long v131;
            long v133;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            int v154;
            int v162;
            int v168;
            int v170;
            int v172;
            long v174;
            int v175;
            long v177;
            int v178;
            long v180;
            int v181;
            long v183;
            int v184;
            int v186;
            int v190;
            long v191;
            int v192;
            long v193;
            int v194;
            long v195;
            int v196;
            long v197;
            int v198;
            long v199;
            int v200;
            long v201;
            int v202;
            long v203;
            int v204;
            long v205;
            int v206;
            long v213;
            long v218;
            long v220;
            long v223;
            long v224;
            long v226;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            int v246;
            int v247;
            long v256;
            long v264;
            long v265;
            long v266;
            long v267;
            long v270;
            long v281;
            long v283;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            int v320;
            Object[] v321 = new Object[2];
            Object[] v323 = new Object[2];
            Object[] v325 = new Object[4];
            Object[] v327 = new Object[4];
            Object[] v328 = new Object[61];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v264 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v264 == 0) {
            // goto LABEL_272;
        }
        v264 = v264.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.AE == 0) {
            // goto LABEL_4;
        }
        v264 = odd.AE(v264);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UU.class == 0) {
            // goto LABEL_4;
        }
        if (UU.c == 0) {
            // goto LABEL_4;
        }
        UU.c = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = UU.c ^ 0x2D8F089D3C0D;
        v264 = (int)(((UU.c ^ 0x2D8F089D3C0D) >> 32) >>> 32);
        v264 = 36;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v264 = new Object[(int)v264];
        if (v264 == 0) {
            // goto LABEL_4;
        }
        if (UU.w == 0) {
            // goto LABEL_4;
        }
        UU.w = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v264 = 36;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v264 = new String[(int)v264];
        if (v264 == 0) {
            // goto LABEL_4;
        }
        if (UU.z == 0) {
            // goto LABEL_4;
        }
        UU.z = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UU.f == 0) {
            // goto LABEL_4;
        }
        UU.f();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v266.m256i_i64[0] = v25;
        v266.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v266.m256i_i64[0] == 0) {
            // goto LABEL_272;
        }
        super.<init>(v266.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UU.class == 0) {
            // goto LABEL_4;
        }
        if (UU.p == 0) {
            // goto LABEL_4;
        }
        UU.p = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v266.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(62222, v285))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v59.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v76 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v76[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v83 = GetStaticObjectField(Long.class);
            v76[1] = v83;
            v76[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v88 = new Object[3];
            v88[0] = v59;
            v88[1] = "\u00e5";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v285 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v285 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 62222, v94);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(62223, v291))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v95 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v291 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v291);
            v41 = sub_46EF4360ED20(a1, 62223, v97);
        }
        v264 = Cipher.getInstance(v41);
        v265 = (int)(((int)(v264 >>> 32)) >>> 32);
        v265 = 2;
        if (((int)(NativeSupport.raw(62224, v290))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v290 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v290);
            v46 = sub_46EF4360ED20(a1, 62224, v100);
        }
        v266.m256i_i64[0] = v46;
        v266.m256i_i64[0] = SecretKeyFactory.getInstance(v266);
        v266.m256i_i32[2] = 8;
        v50 = new byte[8];
        v266.m256i_i64[1] = v50;
        if (v50 != 0) {
            v266.m256i_i64[2] = v50;
            v266.m256i_i32[6] = 0;
            v52 = HIBYTE(UU.c);
            v267 = (int)(((int)(v52 >>> 32)) >>> 32);
            v267 = (byte)v52;
            if ((v266.m256i_i32[6] >= v50.length) || (v266.m256i_i32[6] < 0)) {
                // label LABEL_260:
                // goto LABEL_273;
            }
            NativeSupport.setByteArrayRegion(v50, v266.m256i_u32[6], 1, v267);
            do {
                v266.m256i_i64[2] = v266.m256i_i64[1];
                v266.m256i_i32[6] = 1;
                v267 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v266.m256i_i64[1] == 0) {
                    // goto LABEL_272;
                }
                v105 = v266.m256i_i64[1].length;
                if ((v266.m256i_i32[6] >= v105) || (v266.m256i_i32[6] < 0)) {
                    // goto LABEL_260;
                }
                NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v267);
                if (0 >= 0xFF) {
                    v320 = *v266.m256i_i8;
                    *v266.m256i_i8 = v320;
                } else {
                    v102 = 0 + 1;
                }
                v266.m256i_i32[4] = ++v55;
                v266.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v266.m256i_i64[2] = new DESKeySpec();
            if (v266.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v266.m256i_u64[2]) = *(v266.m256i_u64[1]);
            v266.m256i_i64[1] = v266.m256i_i64[3];
            v266.m256i_i64[2] = v266.m256i_i64[3];
            v266.m256i_i64[3] = v266.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v266.m256i_i64[2] == 0) {
                // goto LABEL_272;
            }
            super.<init>(v266.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v266.m256i_i64[0] == 0) {
                // goto LABEL_272;
            }
            v266.m256i_i64[0] = v266.m256i_i64[0].generateSecret(v266.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v112 = new IvParameterSpec();
            v266.m256i_i64[1] = v112;
            if (v112 == 0) {
                // goto LABEL_4;
            }
            v266.m256i_i64[2] = v112;
            v266.m256i_i32[6] = 8;
            v266.m256i_i64[3] = new byte[8];
            if (v266.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v266.m256i_i64[2] == 0) {
                // goto LABEL_272;
            }
            super.<init>(v266.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v264 == 0) {
                // label LABEL_272:
                // label LABEL_273:
                // goto LABEL_4;
            }
            v264.init(v265);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v264 = 28;
            v117 = new long[28];
            if (v117 == 0) {
                // goto LABEL_4;
            }
            v264 = 0;
            if (((int)(NativeSupport.raw(62225, v289))) != 0) {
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
                v120 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v289 = v120.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v122 = NewGlobalRef(v289);
                v119 = sub_46EF4360ED20(a1, 62225, v122);
            }
            v264 = sub_46EF4360F510(a1, v119);
            v265 = 0;
            v266.m256i_i32[0] = 8;
            // label LABEL_133:
            v270 = v264;
            v283 = 8;
            if (v119 == 0) {
                // goto LABEL_272;
            }
            v264 = v119.substring(v265);
            if (((int)(NativeSupport.raw(62226, v288))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v131 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v288 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v133 = NewGlobalRef(v288);
                v130 = sub_46EF4360ED20(a1, 62226, v133);
            }
            if (v264 != 0) {
                v264 = v264.getBytes(v130);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v265 = 0;
                v266.m256i_i64[0] = v264;
                v266.m256i_i32[2] = 0;
                if (v264 != 0) {
                    if ((v266.m256i_i32[2] < v264.length) && (v266.m256i_i32[2] >= 0)) {
                        v137 = GetPrimitiveArrayCritical(v264, 0);
                        v266.m256i_i32[0] = *(v137 + v266.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v264, v137, 2);
                        v266.m256i_i64[0] = ((long)v266.m256i_u32[0]) << 56;
                        v266.m256i_i64[1] = v264;
                        v266.m256i_i32[4] = 1;
                        if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                            v139 = GetPrimitiveArrayCritical(v264, 0);
                            v266.m256i_i32[2] = *(v139 + v266.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v264, v139, 2);
                            v266.m256i_i64[2] = 2;
                            v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 48;
                            v266.m256i_i64[1] = v264;
                            if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                v141 = GetPrimitiveArrayCritical(v264, 0);
                                v266.m256i_i32[2] = *(v141 + v266.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v264, v141, 2);
                                v266.m256i_i64[2] = 3;
                                v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 40;
                                v266.m256i_i64[1] = v264;
                                if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                    v143 = GetPrimitiveArrayCritical(v264, 0);
                                    v266.m256i_i32[2] = *(v143 + v266.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v264, v143, 2);
                                    v266.m256i_i64[2] = 4;
                                    v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 32;
                                    v266.m256i_i64[1] = v264;
                                    if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                        v145 = GetPrimitiveArrayCritical(v264, 0);
                                        v266.m256i_i32[2] = *(v145 + v266.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v264, v145, 2);
                                        v266.m256i_i64[2] = 5;
                                        v266.m256i_i64[0] = (int)(v266.m256i_i32[2] << 24);
                                        v266.m256i_i64[1] = v264;
                                        if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                            v147 = GetPrimitiveArrayCritical(v264, 0);
                                            v266.m256i_i32[2] = *(v147 + v266.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v264, v147, 2);
                                            v266.m256i_i64[2] = 6;
                                            v266.m256i_i64[0] = v266.m256i_u8[8] << 16;
                                            v266.m256i_i64[1] = v264;
                                            if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                                v149 = GetPrimitiveArrayCritical(v264, 0);
                                                v266.m256i_i32[2] = *(v149 + v266.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v264, v149, 2);
                                                v266.m256i_i64[2] = 7;
                                                v266.m256i_i64[0] = (int)(v266.m256i_i16[4] << 8);
                                                v266.m256i_i64[1] = v264;
                                                if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                                    v151 = GetPrimitiveArrayCritical(v264, 0);
                                                    v266.m256i_i32[2] = *(v151 + v266.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v264, v151, 2);
                                                    v266.m256i_i64[0] = v266.m256i_u8[8];
                                                    v266.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v266.m256i_u64[1]) = *v266.m256i_i8;
                                                    v266.m256i_i64[0] = v266.m256i_i64[2];
                                                    v266.m256i_i32[2] = 8;
                                                    v153 = new byte[8];
                                                    v266.m256i_i64[1] = v153;
                                                    if (v153 != 0) {
                                                        v154 = 0 + 1;
                                                        while (1) {
                                                            v281 = v283;
                                                            v270 = v270;
                                                            v266.m256i_i64[2] = v153;
                                                            v266.m256i_i32[6] = 0;
                                                            v267 = (int)(SHIBYTE(v266.m256i_i64[1]));
                                                            v168 = jni_558(a1);
                                                            if (v266.m256i_i32[6] >= v168) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v153, v266.m256i_u32[6], 1, v267);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 1;
                                                            v267 = (int)(SBYTE6(v266.m256i_i64[1]));
                                                            v170 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v170) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v267);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 2;
                                                            v267 = (int)(SBYTE5(v266.m256i_i64[1]));
                                                            v172 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v172) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v267);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 3;
                                                            v174 = (int)(v266.m256i_i64[1] >>> 32);
                                                            v174 = SBYTE4(v266.m256i_i64[1]);
                                                            v175 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v175) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v174);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 4;
                                                            v177 = v266.m256i_i64[1] >> 24;
                                                            v177 = SBYTE3(v266.m256i_i64[1]);
                                                            v178 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v178) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v177);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 5;
                                                            v180 = v266.m256i_i64[1] >> 16;
                                                            v180 = SBYTE2(v266.m256i_i64[1]);
                                                            v181 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v181) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v180);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 6;
                                                            v183 = v266.m256i_i64[1] >> 8;
                                                            v183 = SBYTE1(v266.m256i_i64[1]);
                                                            v184 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v184) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v183);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 7;
                                                            v267 = (int)(((int)(v266.m256i_i64[1] >>> 32)) >>> 32);
                                                            v267 = (byte)v266.m256i_i64[1];
                                                            v186 = v266.m256i_i64[1].length;
                                                            if ((v266.m256i_i32[6] >= v186) || (v266.m256i_i32[6] < 0)) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v267);
                                                            v266.m256i_i64[1] = v264;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v266.m256i_i64[1] == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v266.m256i_i64[1] = v266.m256i_i64[1].doFinal(v266.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v266.m256i_i32[4] = 0;
                                                            if (v266.m256i_i64[1] == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v190 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[4] >= v190) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[2] = *(v191 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v191, 2);
                                                            v266.m256i_i64[1] = ((long)v266.m256i_u32[2]) << 56;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 1;
                                                            v192 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v192) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v193 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v193, 2);
                                                            v266.m256i_i64[3] = 2;
                                                            v266.m256i_i64[1] = ((long)v266.m256i_u8[16]) << 48;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v194 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v194) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v195 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v195, 2);
                                                            v266.m256i_i64[3] = 3;
                                                            v266.m256i_i64[1] = ((long)v266.m256i_u8[16]) << 40;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v196 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v196) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v197 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v197, 2);
                                                            v266.m256i_i64[3] = 4;
                                                            v266.m256i_i64[1] = ((long)v266.m256i_u8[16]) << 32;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v198 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v198) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v199 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v199 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v199, 2);
                                                            v266.m256i_i64[3] = 5;
                                                            v266.m256i_i64[1] = (int)(v266.m256i_i32[4] << 24);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v200 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v200) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v201 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v201 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v201, 2);
                                                            v266.m256i_i64[3] = 6;
                                                            v266.m256i_i64[1] = v266.m256i_u8[16] << 16;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v202 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v202) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v203 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v203 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v203, 2);
                                                            v266.m256i_i64[3] = 7;
                                                            v266.m256i_i64[1] = (int)(v266.m256i_i16[8] << 8);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v204 = v266.m256i_i64[1].length;
                                                            if ((v266.m256i_i32[6] >= v204) || (v266.m256i_i32[6] < 0)) {
                                                                // goto LABEL_260;
                                                            }
                                                            v205 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v205 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v205, 2);
                                                            v266.m256i_i64[3] = 255;
                                                            v266.m256i_i64[1] = v266.m256i_u8[16];
                                                            *(v266.m256i_u64[1]) = *v266.m256i_i8;
                                                            v266.m256i_i64[0] = v266.m256i_i64[2];
                                                            if (v102 >= 0xFF) {
                                                            } else {
                                                                v206 = v102 + 1;
                                                            }
                                                            if (v266.m256i_i32[2] != 0) {
                                                                if (v117 == 0) {
                                                                    // goto LABEL_272;
                                                                }
                                                                if ((((int)v265) >= v117.length) || (((int)v265) < 0)) {
                                                                    // goto LABEL_260;
                                                                }
                                                                SetLongArrayRegion(v117, (int)v265, 1, v266.m256i_i64[0]);
                                                                v264 = v281;
                                                                v265 = v270;
                                                                if (((int)v281) < ((int)v270)) {
                                                                    if (v206 == 255) {
                                                                    } else {
                                                                        v246 = v206 + 1;
                                                                    }
                                                                    v265 = v281;
                                                                    v247 = v281 + 8;
                                                                    v266.m256i_i32[0] = v281 + 8;
                                                                    // goto LABEL_133;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(62227, v287))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v218 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v287 = v218.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v220 = NewGlobalRef(v287);
                                                                    v213 = sub_46EF4360ED20(a1, 62227, v220);
                                                                }
                                                                v264 = sub_46EF4360F510(a1, v213);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v264 == 0) {
                                                                    // goto LABEL_272;
                                                                }
                                                                if ((((int)v213) >= v264.length) || (((int)v213) < 0)) {
                                                                    // goto LABEL_260;
                                                                }
                                                                SetLongArrayRegion(v117, (int)v213, 1, v266.m256i_i64[0]);
                                                                v264 = v281;
                                                                v265 = v270;
                                                                if (((int)v281) >= ((int)v270)) {
                                                                    UU.i = v117;
                                                                    v256 = new ConcurrentHashMap();
                                                                    if (v256 != 0) {
                                                                        if (v256 == 0) {
                                                                            // goto LABEL_272;
                                                                        }
                                                                        super.<init>();
                                                                        UU.j = v256;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v206 == 255) {
                                                                    // goto LABEL_224;
                                                                }
                                                                ++v206;
                                                            }
                                                            // label LABEL_224:
                                                            v281 = 0;
                                                            v270 = v270;
                                                            v265 = v281;
                                                            v162 = v281 + 8;
                                                            v266.m256i_i32[0] = v281 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v119 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v264 = v119.substring(v265);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(62228, v286))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v224 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v286 = v224.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v226 = NewGlobalRef(v286);
                                                                v223 = sub_46EF4360ED20(a1, 62228, v226);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v264 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v264 = v264.getBytes(v223);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v265 = v154;
                                                            v266.m256i_i64[0] = v264;
                                                            v266.m256i_i32[2] = 0;
                                                            if (v264 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            if (v266.m256i_i32[2] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[2] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v229 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[0] = *(v229 + v266.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v264, v229, 2);
                                                            v266.m256i_i64[0] = ((long)v266.m256i_u32[0]) << 56;
                                                            v266.m256i_i64[1] = v264;
                                                            v266.m256i_i32[4] = 1;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v231 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v231 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v231, 2);
                                                            v266.m256i_i64[2] = 2;
                                                            v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 48;
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v233 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v233 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v233, 2);
                                                            v266.m256i_i64[2] = 3;
                                                            v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 40;
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v235 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v235 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v235, 2);
                                                            v266.m256i_i64[2] = 4;
                                                            v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 32;
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v237 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v237 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v237, 2);
                                                            v266.m256i_i64[2] = 5;
                                                            v266.m256i_i64[0] = (int)(v266.m256i_i32[2] << 24);
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v239 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v239 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v239, 2);
                                                            v266.m256i_i64[2] = 6;
                                                            v266.m256i_i64[0] = v266.m256i_u8[8] << 16;
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v241 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v241 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v241, 2);
                                                            v266.m256i_i64[2] = 7;
                                                            v266.m256i_i64[0] = (int)(v266.m256i_i16[4] << 8);
                                                            v266.m256i_i64[1] = v264;
                                                            if ((v266.m256i_i32[4] >= v264.length) || (v266.m256i_i32[4] < 0)) {
                                                                // goto LABEL_260;
                                                            }
                                                            v243 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v243 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v243, 2);
                                                            *v266.m256i_i8 = v266.m256i_u8[8] | ((int)v266.m256i_u64[0]);
                                                            *(v266.m256i_u64[1]) = *v266.m256i_i8;
                                                            v266.m256i_i64[0] = v266.m256i_i64[2];
                                                            v266.m256i_i32[2] = 8;
                                                            v266.m256i_i64[1] = new byte[8];
                                                            v154 = v154 + 1;
                                                            if (v266.m256i_i64[1] == 0) {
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
                    // goto LABEL_260;
                }
            }
            // goto LABEL_272;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
