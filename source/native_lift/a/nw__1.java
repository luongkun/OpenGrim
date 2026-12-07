package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/nw
public class nw {

    private long[] q; // [J
    private int[] B; // [I
    private long[] M; // [J
    private int c; // I
    private int b; // I
    static boolean H; // Z
    private static long a; // J
    private static String[] d; // [Ljava/lang/String;
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static long[] g; // [J
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map i; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public nw() {
        // non-native constructor; body in original jar
    }

     void T(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

     boolean x(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

     boolean r(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

     int K(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

     long D(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return 0L;
    }

     void D(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    private boolean Z(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3d580d10  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void l(Object[] arg0) {
            byte v8;
            long v11;
            byte v17;
            int v21;
            long v27;
            long v33;
            long v34;
            long v35;
            long v42;
            long v47;
            long v48;
            long v50;
            long v51;
            long v55;
            int v57;
            int v59;
            int v60;
            long v69;
            int v70;
            int v74;
            long v77;
            long v80;
            long v85;
            long v90;
            long v95;
            long v97;
            long v99;
            long v105;
            long v108;
            long v110;
            long v113;
            long v118;
            long v124;
            long v130;
            long v134;
            long v136;
            long v142;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            int v167;
            Object[] v175 = new Object[9];

        if (arg0 == 0) {
            // goto LABEL_161;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_162;
        }
        if (Long.class == 0) {
            // goto LABEL_164;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_79;
        }
        if (Long.class == 0) {
            // goto LABEL_164;
        }
        if (self.longValue == 0) {
            // goto LABEL_164;
        }
        if (arg0[0] == 0) {
            // goto LABEL_161;
        }
        v11 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        if (Integer.class == 0) {
            // goto LABEL_164;
        }
        v17 = arg0[1] instanceof Integer;
        if (v17 == 0) {
            // label LABEL_79:
            // label LABEL_80:
            // goto LABEL_162;
        }
        if (Integer.class == 0) {
            // goto LABEL_164;
        }
        if (self.intValue == 0) {
            // goto LABEL_164;
        }
        if (arg0[1] == 0) {
            // goto LABEL_161;
        }
        arg0[1].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (arg0.length <= 3) {
            // goto LABEL_10;
        }
        if ((arg0[3] instanceof Integer) == 0) {
            // goto LABEL_81;
        }
        if (arg0[3] == 0) {
            // label LABEL_161:
            // label LABEL_162:
            // goto LABEL_164;
        }
        v21 = arg0[3].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (arg0.length <= 2) {
            // goto LABEL_10;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // label LABEL_81:
            // goto LABEL_80;
        }
        if (arg0[2] == 0) {
            // goto LABEL_161;
        }
        v167 = arg0[2].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (nw.class == 0) {
            // goto LABEL_164;
        }
        if (nw.a == 0) {
            // goto LABEL_164;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (((int)(NativeSupport.raw(27033, v164))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_164;
            }
            if (lookup == 0) {
                // goto LABEL_164;
            }
            v165 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (CallSite.class == 0) {
                // goto LABEL_164;
            }
            if (Class.class == 0) {
                // goto LABEL_164;
            }
            v77 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_164;
            }
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_164;
            }
            v77[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_164;
            }
            v77[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_164;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_164;
            }
            if (self.findStatic == 0) {
                // goto LABEL_164;
            }
            v160 = v165.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            // goto LABEL_164;
            if (Class.class == 0) {
                // goto LABEL_164;
            }
            v90 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_164;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_164;
            }
            v90[0] = Long.TYPE;
            v95 = env;
            NativeSupport.raw(a1, v90, 1, Long.TYPE);
            if (MethodType.class == 0) {
                // goto LABEL_164;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (Object.class == 0) {
                // goto LABEL_164;
            }
            v99 = new Object[3];
            v99[0] = v165;
            v99[1] = "l";
            v99[2] = v97;
            if (InternalUtil.class == 0) {
                // goto LABEL_164;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_164;
            }
            v164 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_164;
            }
            v164 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            v105 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(a1, 27033, v105);
        }
        if (Object.class == 0) {
            // goto LABEL_164;
        }
        v27 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_164;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_164;
        }
        v33 = Long.valueOf();
        v34 = env;
        NativeSupport.raw(a1, v27, 0, v33);
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        v35 = Long.valueOf();
        v27[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_164;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_164;
        }
        v163 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_164;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
        }
        if (nw.class == 0) {
            // goto LABEL_164;
        }
        if (self.q == 0) {
            // goto LABEL_164;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_164;
        }
        if (self.q == 0) {
            // goto LABEL_161;
        }
        v165 = self.q.length;
        if (((int)(NativeSupport.raw(27034, v164))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_164;
            }
            if (lookup == 0) {
                // goto LABEL_164;
            }
            v108 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (CallSite.class == 0) {
                // goto LABEL_164;
            }
            if (Class.class == 0) {
                // goto LABEL_164;
            }
            v110 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_164;
            }
            v113 = env;
            NativeSupport.raw(a1, v110, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_164;
            }
            v110[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_164;
            }
            v110[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_164;
            }
            v118 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (nw.class == 0) {
                // goto LABEL_164;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_164;
            }
            if (self.findStatic == 0) {
                // goto LABEL_164;
            }
            v160 = v108.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (Integer.class == 0) {
                // goto LABEL_164;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_164;
            }
            if (Class.class == 0) {
                // goto LABEL_164;
            }
            v124 = new Class[3];
            if (Long.class == 0) {
                // goto LABEL_164;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_164;
            }
            v130 = GetStaticObjectField(Long.class);
            v124[0] = v130;
            v124[1] = Long.TYPE;
            v124[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_164;
            }
            v134 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (Object.class == 0) {
                // goto LABEL_164;
            }
            v136 = new Object[3];
            v136[0] = v108;
            v136[1] = "l";
            v136[2] = v134;
            if (InternalUtil.class == 0) {
                // goto LABEL_164;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_164;
            }
            v164 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_164;
            }
            v164 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            v142 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(a1, 27034, v142);
        }
        v42 = new Object[3];
        v47 = Long.valueOf();
        v48 = env;
        NativeSupport.raw(a1, v42, 0, v47);
        v50 = Long.valueOf();
        v42[1] = v50;
        v51 = Long.valueOf();
        v42[2] = v51;
        v55 = InternalUtil.invokeSpread();
        v57 = v55.intValue();
        v162 = v165 - 1;
        v59 = (v165 - 1) v57;
        while (1) {
            v161 = 0;
            v163 = v59;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
            }
            if (nw.class == 0) {
                break;
            }
            if (self.B == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (self.B == 0) {
                // goto LABEL_161;
            }
            if ((((int)v163) < 0) || (((int)v163) >= self.B.length)) {
                // goto LABEL_10;
            }
            v69 = GetPrimitiveArrayCritical(self.B, 0);
            v70 = *(v69 + (4 * ((int)v163)));
            ReleasePrimitiveArrayCritical(self.B, v69, 2);
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
            }
            if (self.c == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (v70 != self.c) {
                // label LABEL_139:
                if (v21 < 0) {
                    break;
                }
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                }
                if (nw.class == 0) {
                    break;
                }
                if (self.q == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                if (self.q == 0) {
                    // goto LABEL_161;
                }
                if (((int)v163) < self.q.length) {
                    SetLongArrayRegion(self.q, (int)v163, 1, stack);
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                    }
                    if (self.B == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                    }
                    if (self.c == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (self.B == 0) {
                        // goto LABEL_161;
                    }
                    if (((int)v163) < self.B.length) {
                        NativeSupport.setIntArrayRegion(self.B, (int)v163, 1, self.c);
                        break;
                    }
                }
                // goto LABEL_10;
            }
            if (v167 < 0) {
                if (v163 == 0) {
                    // goto LABEL_139;
                }
            } else {
                if (v163 == 0) {
                    break;
                }
                v74 = v162 & (v163 + 1);
            }
            v60 = v161 + 1;
            if (((int)v161) >= 0xFF) {
            }
        }
        // label LABEL_164:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d582ac0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void z(Object[] arg0) {
            byte v8;
            long v14;
            long v15;
            long v19;
            long v25;
            long v26;
            long v27;
            long v31;
            int v35;
            int v37;
            int v38;
            int v44;
            long v59;
            long v61;
            long v64;
            long v70;
            long v73;
            long v75;
            long v77;
            long v81;
            int v84;
            int v87;
            long v97;
            long v100;
            long v105;
            long v117;
            long v119;
            long v125;
            long v138;
            long v141;
            long v143;
            long v148;
            long v149;
            long v153;
            long v155;
            long v157;
            long v164;
            long v169;
            long v176;
            long v179;
            long v181;
            long v187;
            Object[] v190 = new Object[4];
            Object[] v191 = new Object[4];
            int v204;
            int v205;
            int v206;
            long v208;
            long v210;
            long v211;
            long v213;
            long v215;
            long v216;
            Object[] v217 = new Object[6];
            long v218;

        if (arg0 == 0) {
            // goto LABEL_95;
        }
        if (arg0.length <= 0) {
            // goto LABEL_98;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_98;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (self.longValue == 0) {
            // goto LABEL_100;
        }
        if (arg0[0] == 0) {
            // goto LABEL_95;
        }
        v14 = nw.a ^ (arg0[0].longValue());
        v15 = (nw.a ^ (arg0[0].longValue())) ^ 0x14E848065683;
        if (((int)(NativeSupport.raw(27036, v215))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_100;
            }
            if (lookup == 0) {
                // goto LABEL_100;
            }
            v213 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            // goto LABEL_100;
            if (Class.class == 0) {
                // goto LABEL_100;
            }
            v97 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_100;
            }
            v100 = env;
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_100;
            }
            v97[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_100;
            }
            v97[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_100;
            }
            v105 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (nw.class == 0) {
                // goto LABEL_100;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_100;
            }
            if (self.findStatic == 0) {
                // goto LABEL_100;
            }
            v211 = v213.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            // goto LABEL_100;
            if (Class.class == 0) {
                // goto LABEL_100;
            }
            v208 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_100;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_100;
            }
            v208[0] = Long.TYPE;
            v208[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_100;
            }
            v117 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (Object.class == 0) {
                // goto LABEL_100;
            }
            v119 = new Object[3];
            v119[0] = v213;
            v119[1] = "l";
            v119[2] = v117;
            if (InternalUtil.class == 0) {
                // goto LABEL_100;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_100;
            }
            v215 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_100;
            }
            v215 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v125 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 27036, v125);
        }
        v19 = new Object[2];
        v25 = Long.valueOf();
        v26 = env;
        NativeSupport.raw(a1, v19, 0, v25);
        v27 = Long.valueOf();
        v19[1] = v27;
        v31 = InternalUtil.invokeSpread();
        if (self.q == 0) {
            // goto LABEL_95;
        }
        if ((self.q.length & 0x40000000) != 0) {
            sub_46EF43746ED0(stack, (int)(2 * self.q.length));
            if (v190[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_100;
        }
        // goto LABEL_100;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_100;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
        }
        if (nw.class == 0) {
            // goto LABEL_100;
        }
        if (self.q == 0) {
            // goto LABEL_100;
        }
        self.q = new long[0];
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v35 = jni_558(a1);
        if ((v35 & 0x40000000) != 0) {
            sub_46EF43746ED0(stack, (int)(2 * v35));
            if (v191[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_100;
        }
        // goto LABEL_100;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_100;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
        }
        if (self.B == 0) {
            // goto LABEL_100;
        }
        self.B = new int[0];
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v37 = -(v14 != 0);
        if (v14 < 0) {
        }
        v204 = HIWORD(v14);
        v205 = v15 >> 16;
        v38 = -(v14 != 1);
        v216 = 0;
        if (v14 <= 0) {
        }
        v210 = 1;
        v206 = (int)v15;
        while (1) {
            v213 = 0;
            if (((int)v216) >= self.q.length) {
                // goto LABEL_89;
            }
            while (1) {
                v213 = v213;
                if (v14 <= 0) {
                } else {
                    if (self.B == 0) {
                        // goto LABEL_150;
                    }
                    if ((((int)0) >= self.B.length) || (((int)0) < 0)) {
                        // goto LABEL_151;
                    }
                    v59 = GetPrimitiveArrayCritical(self.B, 0);
                    v216 = *(v59 + (4 * ((int)0)));
                    ReleasePrimitiveArrayCritical(self.B, v59, 2);
                    if (self == 0) {
                        v61 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_199;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                    }
                    if (nw.class == 0) {
                        // goto LABEL_154;
                    }
                    if (self.c == 0) {
                        // goto LABEL_154;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_154;
                    }
                    if (((int)v216) == ((int)self.c)) {
                        if (self.q == 0) {
                            // goto LABEL_150;
                        }
                        if ((((int)0) >= self.q.length) || (((int)0) < 0)) {
                            // label LABEL_151:
                            // label LABEL_152:
                            v61 = env;
                            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                            // label LABEL_154:
                            v138 = NativeSupport.exceptionOccurred();
                            // goto LABEL_155;
                            // label LABEL_199:
                            v138 = NativeSupport.raw(a1);
                            // label LABEL_155:
                            v141 = env;
                            if (Pl.class != 0) {
                                if ((NativeSupport.raw(a1, v138, Pl.class)) != 0) {
                                    if (((int)(NativeSupport.raw(27038, v215))) != 0) {
                                        // label LABEL_158:
                                        if (Object.class == 0) {
                                            // goto LABEL_100;
                                        }
                                        v143 = new Object[3];
                                        v143[0] = v138;
                                        if (Long.class == 0) {
                                            // goto LABEL_100;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_100;
                                        }
                                        v148 = Long.valueOf();
                                        v143[1] = v148;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_100;
                                        }
                                        v149 = Long.valueOf();
                                        v143[2] = v149;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_100;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_100;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_100;
                                        }
                                        v153 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_100;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_100;
                                        }
                                        if (v153 != 0) {
                                            Throw();
                                            // goto LABEL_100;
                                        }
                                        // label LABEL_95:
                                        // label LABEL_98:
                                    } else {
                                        v155 = Object.lookup();
                                        v157 = new Class[3];
                                        v157[0] = MethodHandles.Lookup.class;
                                        v157[1] = String.class;
                                        v157[2] = MethodType.class;
                                        v164 = MethodType.methodType();
                                        v155.findStatic();
                                        v169 = new Class[3];
                                        v169[0] = Object.class;
                                        v176 = GetStaticObjectField(Long.class);
                                        v169[1] = v176;
                                        v169[2] = Long.TYPE;
                                        v179 = MethodType.methodType();
                                        v181 = new Object[3];
                                        v181[0] = v155;
                                        v181[1] = "l";
                                        v181[2] = v179;
                                        v215 = InternalUtil.invokeMethodHandle();
                                        v215 = InternalUtil.spreadOf();
                                        v187 = NewGlobalRef(v215);
                                        v215 = sub_46EF4360ED20(a1, 27038, v187);
                                        // goto LABEL_158;
                                    }
                                    // goto LABEL_100;
                                }
                            } else {
                                NativeSupport.raw(a1);
                            }
                            Throw(v138);
                            // goto LABEL_100;
                        }
                        v64 = GetPrimitiveArrayCritical(self.q, 0);
                        ReleasePrimitiveArrayCritical(self.q, v64, 2);
                        if (Object.class == 0) {
                            // goto LABEL_154;
                        }
                        // goto LABEL_154;
                        if (Integer.class == 0) {
                            // goto LABEL_154;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_154;
                        }
                        v70 = env;
                        if (Integer.valueOf == 0) {
                            // goto LABEL_200;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        v218 = 3;
                        v73 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+5);
                        if (v206 == 0) {
                            // goto LABEL_150;
                        }
                        v206[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        v75 = Integer.valueOf(v205);
                        if (v205 == 0) {
                            // goto LABEL_150;
                        }
                        v205[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        v77 = Integer.valueOf(v204);
                        if (v204 == 0) {
                            // goto LABEL_150;
                        }
                        v204[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_154;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_154;
                        }
                        v70 = env;
                        if (Long.valueOf == 0) {
                            // label LABEL_200:
                            v138 = NativeSupport.raw(a1);
                            // goto LABEL_155;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        v81 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                        *(v64 + (8 * ((int)v14)))[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        if (nw.class == 0) {
                            // goto LABEL_154;
                        }
                        if (self.l == 0) {
                            // goto LABEL_154;
                        }
                        if (v153 == 0) {
                            // label LABEL_150:
                            // goto LABEL_152;
                        }
                        v153.l(*(v64 + (8 * ((int)v14))));
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                    }
                    ++v44;
                }
                if (v31 != 0) {
                    break;
                }
                // label LABEL_89:
                if (1 < 0) {
                    // goto LABEL_100;
                }
                v87 = v213 + 1;
                if (v87 >= 0x100) {
        }
            }
            v84 = v213 + 1;
            if (((int)(v213 + 1)) >= 0x100) {
        }
            v216 = 0;
            if (self.q == 0) {
                // goto LABEL_95;
            }
        }
        // label LABEL_100:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d5850a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d5850b0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3d585840  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7295;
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
        if (nw.class == 0) {
            // goto LABEL_186;
        }
        if (nw.e == 0) {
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
        if (nw.e == 0) {
            // goto LABEL_183;
        }
        v129 = nw.e.get(v9);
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
        if (nw.class == 0) {
            // goto LABEL_23;
        }
        if (nw.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (nw.f == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, nw.class, nw.f);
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
        if (((int)(NativeSupport.raw(27041, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 27041, v84);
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
        if (((int)(NativeSupport.raw(27042, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 27042, v108);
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
                    v129 = NativeSupport.raw(a1, nw.class, nw.f);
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
                                    if (nw.d == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= nw.d.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(27045, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 27045, v112);
                                    }
                                    if (nw.d[0] == 0) {
                                        break;
                                    }
                                    v129 = nw.d[0].getBytes(v106);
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
                                    v129 = nw.a(v129);
                                    if (nw.e == 0) {
                                        break;
                                    }
                                    v129 = nw.e.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(27043, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x77006E002F0061);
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
                v30 = sub_46EF4360ED20(a1, 27043, v58);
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

    // native EA: 0x46ef3d587540  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3d587640  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = nw.a(v67);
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

    // native EA: 0x46ef3d588180  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nw.class == 0) {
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
        if (nw.class == 0) {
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
        if (((int)(NativeSupport.raw(27047, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 27047, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(27048, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 27048, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(27049, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 27049, v82);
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
            super.<init>(v89, nw.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    private static int b(int arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef3d589330  ((IJIIJ)I)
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

    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3d589400  ((JJ)I)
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
        if (nw.class == 0) {
            // goto LABEL_138;
        }
        if (nw.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nw.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= nw.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (nw.k[0] != 0) {
            // goto LABEL_7;
        }
        if (nw.class == 0) {
            // goto LABEL_138;
        }
        if (nw.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nw.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= nw.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((nw.j[0] != 0) && ((nw.j[0] instanceof String) != 0)) {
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
                    v62 = ((-8) + ((v5 >> 35) & 0x7F)) + ((((-8) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = nw.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (nw.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = nw.j[0].toCharArray();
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
                        if (nw.class == 0) {
                            break;
                        }
                        if (nw.k == 0) {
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
                        if (nw.k == 0) {
                            // goto LABEL_135;
                        }
                        nw.k[(int)v6] = v50;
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

    // native EA: 0x46ef3d58a2c0  (()V)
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
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            long v116;
            long v117;
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            Object[] v123 = new Object[20];
            Object[] v129 = new Object[4];
            Object[] v132 = new Object[3];
            Object[] v134 = new Object[4];
            Object[] v136 = new Object[4];
            Object[] v138 = new Object[8];
            Object[] v141 = new Object[8];
            Object[] v144 = new Object[4];
            Object[] v145 = new Object[8];
            Object[] v147 = new Object[8];
            Object[] v149 = new Object[8];
            Object[] v151 = new Object[8];
            Object[] v153 = new Object[6];
            Object[] v154 = new Object[13];

        if (((int)(NativeSupport.raw(27053, v122))) != 0) {
            if (nw.j == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x40000D000E0003);
            v122 = v38.intern();
            v40 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(env, 27053, v40);
            if (nw.j == 0) {
                // goto LABEL_65;
            }
        }
        nw.j[0] = v122;
        nw.j[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(27054, v121))) != 0) {
            if (nw.k == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v121 = v42.intern();
            v44 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(env, 27054, v44);
            if (nw.k == 0) {
                // goto LABEL_65;
            }
        }
        nw.k[1] = v121;
        nw.j[2] = Long.TYPE;
        if (((int)(NativeSupport.raw(27055, v120))) != 0) {
            if (nw.k == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v120 = v45.intern();
            v47 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(env, 27055, v47);
            if (nw.k == 0) {
                // goto LABEL_65;
            }
        }
        nw.k[2] = v120;
        if (((int)(NativeSupport.raw(27056, v119))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x150009003E001B);
            v119 = v48.intern();
            v50 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(env, 27056, v50);
        }
        nw.j[3] = v119;
        if (((int)(NativeSupport.raw(27057, v118))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x72005600680013);
            v118 = v51.intern();
            v53 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(env, 27057, v53);
        }
        nw.j[4] = v118;
        if (((int)(NativeSupport.raw(27058, v117))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0xC003100090067);
            v117 = v54.intern();
            v56 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(env, 27058, v56);
        }
        nw.j[5] = v117;
        if (((int)(NativeSupport.raw(27059, v116))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v116 = v57.intern();
            v59 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 27059, v59);
        }
        nw.j[6] = v116;
        if (((int)(NativeSupport.raw(27060, v115))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v115 = v60.intern();
            v62 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(env, 27060, v62);
        }
        nw.j[7] = v115;
        nw.j[8] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(27061, v114))) != 0) {
            if (nw.k != 0) {
                // goto LABEL_52;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v114 = v63.intern();
            v65 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(env, 27061, v65);
            if (nw.k != 0) {
                // label LABEL_52:
                nw.k[8] = v114;
                if (((int)(NativeSupport.raw(27062, v113))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x4004D0006003E);
                    v113 = v66.intern();
                    v68 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 27062, v68);
                }
                nw.j[9] = v113;
                if (((int)(NativeSupport.raw(27063, v112))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v112 = v69.intern();
                    v71 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 27063, v71);
                }
                nw.j[10] = v112;
                if (((int)(NativeSupport.raw(27064, v111))) != 0) {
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
                    v111 = v72.intern();
                    v74 = NewGlobalRef(v111);
                    v111 = sub_46EF4360ED20(env, 27064, v74);
                }
                nw.j[11] = v111;
                if (((int)(NativeSupport.raw(27065, v110))) != 0) {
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
                    v76 = NativeSupport.newString(stack);
                    v110 = v76.intern();
                    v78 = NewGlobalRef(v110);
                    v110 = sub_46EF4360ED20(env, 27065, v78);
                }
                nw.j[12] = v110;
                if (((int)(NativeSupport.raw(27066, v109))) != 0) {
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
                    v80 = NativeSupport.newString(stack);
                    v109 = v80.intern();
                    v82 = NewGlobalRef(v109);
                    v109 = sub_46EF4360ED20(env, 27066, v82);
                }
                nw.j[13] = v109;
                if (((int)(NativeSupport.raw(27067, v108))) != 0) {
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
                    v108 = v84.intern();
                    v86 = NewGlobalRef(v108);
                    v108 = sub_46EF4360ED20(env, 27067, v86);
                }
                nw.j[14] = v108;
                if (((int)(NativeSupport.raw(27068, v107))) != 0) {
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
                    v88 = NativeSupport.newString(stack);
                    v107 = v88.intern();
                    v90 = NewGlobalRef(v107);
                    v107 = sub_46EF4360ED20(env, 27068, v90);
                }
                nw.j[15] = v107;
                if (((int)(NativeSupport.raw(27069, v106))) != 0) {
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
                    v92 = NativeSupport.newString(stack);
                    v106 = v92.intern();
                    v94 = NewGlobalRef(v106);
                    v106 = sub_46EF4360ED20(env, 27069, v94);
                }
                nw.j[16] = v106;
                if (((int)(NativeSupport.raw(27070, v105))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v96 = NativeSupport.newString(stack);
                    v105 = v96.intern();
                    v98 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 27070, v98);
                }
                nw.j[17] = v105;
                if (((int)(NativeSupport.raw(27071, v104))) != 0) {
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
                    v100 = NativeSupport.newString(stack);
                    v104 = v100.intern();
                    v102 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 27071, v102);
                }
                nw.j[18] = v104;
                return;
            }
        }
        // label LABEL_65:
    }

    private static Class b(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3d58c570  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d58c9f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (nw.class == 0) {
            // goto LABEL_4;
        }
        if (nw.a == 0) {
            // goto LABEL_4;
        }
        v150 = nw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nw.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (nw.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= nw.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (nw.j[0] != 0) {
            v16 = nw.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (nw.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (nw.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < nw.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (nw.k[0] != 0) {
                        v150 = nw.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (nw.k[0] != 0) {
                            v150 = nw.k[0].substring(v151);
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
                            if (nw.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nw.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = nw.b(v150);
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
                            if (nw.k[0] != 0) {
                                v150 = nw.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (nw.k[0] != 0) {
                                    v150 = nw.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (nw.k[0] != 0) {
                                        v150 = nw.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = nw.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (nw.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = nw.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (nw.j == 0) {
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
                                                if (nw.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                nw.j[(int)v151] = v124;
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
                                                        if (nw.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (nw.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = nw.b(v150);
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
                                            if (nw.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nw.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(27073, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 27073, v94);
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
                                                if (((int)(NativeSupport.raw(27074, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 27074, v148);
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
                                            if (nw.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nw.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = nw.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (nw.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (nw.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = nw.b(&0x29E427B31834E);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = nw.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (nw.class == 0) {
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
        v108 = nw.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (nw.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = nw.j[0].getKey();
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

    // native EA: 0x46ef3d58e9d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d58f150  ((JJ)Ljava/lang/reflect/Method;)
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

        if (nw.class == 0) {
            // goto LABEL_4;
        }
        if (nw.a == 0) {
            // goto LABEL_4;
        }
        v315 = nw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nw.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (nw.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= nw.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((nw.j[0] == 0) || (v16 = nw.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = nw.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (nw.j[0] != 0) {
                v315 = nw.j[0].getKey();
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
        if (nw.class == 0) {
            // goto LABEL_4;
        }
        if (nw.b == 0) {
            // goto LABEL_4;
        }
        v315 = nw.b(v315);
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
                if (nw.class == 0) {
                    // goto LABEL_4;
                }
                if (nw.b == 0) {
                    // goto LABEL_4;
                }
                v315 = nw.b(v315);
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
        if (nw.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (nw.a == 0) {
                // goto LABEL_4;
            }
            v315 = nw.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (((int)(NativeSupport.raw(27079, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 27079, v105);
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
                v315 = nw.b(&0x29E427B31834E);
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
                            if (nw.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nw.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = nw.b(v315);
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
                        if (nw.j == 0) {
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
                        if (nw.j == 0) {
                            // goto LABEL_289;
                        }
                        nw.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(27081, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 27081, v172);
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
                        if (((int)(NativeSupport.raw(27082, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 27082, v197);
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
                        if (nw.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nw.j[0].getName();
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
                        if (nw.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nw.j[0].getName();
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
                                if (((int)(NativeSupport.raw(27083, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 27083, v223);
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
                        if (nw.class == 0) {
                            // goto LABEL_4;
                        }
                        if (nw.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = nw.b(&0x29E427B31834E);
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
            if (nw.class == 0) {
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

    // native EA: 0x46ef3d592670  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 66)) > 0x29) || (, !(_bittest64(&0x22000000081, (int)(v139 - 66))))) {
            if (nw.class == 0) {
                // goto LABEL_18;
            }
            if (nw.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (nw.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, nw.class, nw.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (nw.j == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, nw.class, nw.j);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (nw.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, nw.class, nw.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 108) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 109) {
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
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (nw.class == 0) {
            // goto LABEL_18;
        }
        if (nw.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, nw.class, nw.c, arg4);
        v20 = env;
        if (nw.j == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, nw.class, nw.j);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (nw.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, nw.class, nw.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 'B':
                                // [stmt char_literal] 'B'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'g':
                                // [stmt char_literal] 'g'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'I':
                                // [stmt char_literal] 'I'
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
                        v139 = arg0.findStaticSetter(v139);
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
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(27085, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 27085, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(27087, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 27087, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(27089, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 27089, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef3d594480  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = nw.a(arg0);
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

    // native EA: 0x46ef3d594b00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nw.class == 0) {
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
        if (nw.class == 0) {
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
        if (((int)(NativeSupport.raw(27088, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 27088, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(27090, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 27090, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(27091, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 27091, v79);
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
            super.<init>(v86, nw.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d595cb0  (()V)
    // lift confidence: low
    private static void _ea84c91c88fdf61d757fc0fe0c9ce369() {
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
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v146;
            int v147;
            long v155;
            int v158;
            int v159;
            long v169;
            long v174;
            long v176;
            long v177;
            long v179;
            long v194;
            long v195;
            long v197;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            int v233;
            int v235;
            long v237;
            int v238;
            long v240;
            int v241;
            long v243;
            int v244;
            long v246;
            int v247;
            int v249;
            int v253;
            long v254;
            int v255;
            long v256;
            int v257;
            long v258;
            int v259;
            long v260;
            int v261;
            long v262;
            int v263;
            long v264;
            int v265;
            long v266;
            int v267;
            long v268;
            int v269;
            int v278;
            long v282;
            long v289;
            long v291;
            long v293;
            long v294;
            long v296;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            int v320;
            int v324;
            long v334;
            long v345;
            long v346;
            long v349;
            long v354;
            long v355;
            long v356;
            long v357;
            long v361;
            long v362;
            long v364;
            long v365;
            long v366;
            long v379;
            int v380;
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
            int v452;
            int v455;
            Object[] v456 = new Object[2];
            Object[] v458 = new Object[2];
            Object[] v460 = new Object[2];
            Object[] v462 = new Object[4];
            Object[] v464 = new Object[4];
            Object[] v465 = new Object[4];
            Object[] v466 = new Object[8];
            Object[] v468 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v354 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v354 == 0) {
            // goto LABEL_339;
        }
        v354 = v354.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.yj == 0) {
            // goto LABEL_4;
        }
        v354 = odd.yj(v354);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nw.class == 0) {
            // goto LABEL_4;
        }
        if (nw.a == 0) {
            // goto LABEL_4;
        }
        nw.a = v354;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v354 = 19;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v354 = new Object[(int)v354];
        if (v354 == 0) {
            // goto LABEL_4;
        }
        if (nw.j == 0) {
            // goto LABEL_4;
        }
        nw.j = v354;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v354 = 19;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v354 = new String[(int)v354];
        if (v354 == 0) {
            // goto LABEL_4;
        }
        if (nw.k == 0) {
            // goto LABEL_4;
        }
        nw.k = v354;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nw.a == 0) {
            // goto LABEL_4;
        }
        nw.a();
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
        v356.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_339;
        }
        super.<init>(v356);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nw.class == 0) {
            // goto LABEL_4;
        }
        if (nw.f == 0) {
            // goto LABEL_4;
        }
        nw.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nw.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = nw.a ^ 0x644CBC106C55;
        if (((int)(NativeSupport.raw(27092, v390))) != 0) {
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
            v390 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v390);
            v31 = sub_46EF4360ED20(a1, 27092, v51);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v354 = Cipher.getInstance(v31);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v355 = (int)(((int)(v354 >>> 32)) >>> 32);
        v355 = 2;
        if (((int)(NativeSupport.raw(27093, v389))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v389 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v389);
            v36 = sub_46EF4360ED20(a1, 27093, v54);
        }
        v356.m256i_i64[0] = v36;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v356.m256i_i64[0] = SecretKeyFactory.getInstance(v356);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v356.m256i_i32[2] = 8;
        v40 = new byte[8];
        v356.m256i_i64[1] = v40;
        if (v40 == 0) {
            // goto LABEL_4;
        }
        v356.m256i_i64[2] = v40;
        v356.m256i_i32[6] = 0;
        v42 = HIBYTE(nw.a);
        v357 = (int)(((int)(v42 >>> 32)) >>> 32);
        v366 = (byte)v42;
        v357 = (byte)v42;
        if ((v356.m256i_i32[6] >= v40.length) || (v356.m256i_i32[6] < 0)) {
            // goto LABEL_342;
        }
        NativeSupport.setByteArrayRegion(v40, v356.m256i_u32[6], 1, v357);
        do {
            v356.m256i_i64[2] = v356.m256i_i64[1];
            v356.m256i_i32[6] = 1;
            v357 = (int)((byte)(((long)(v30 << 8)) >> 56));
            if (v356.m256i_i64[1] == 0) {
                // goto LABEL_339;
            }
            v58 = v356.m256i_i64[1].length;
            if ((v356.m256i_i32[6] >= v58) || (v356.m256i_i32[6] < 0)) {
                // goto LABEL_342;
            }
            NativeSupport.setByteArrayRegion(v356.m256i_i64[1], v356.m256i_u32[6], 1, v357);
            if (0 >= 0xFF) {
                v455 = *v356.m256i_i8;
                *v356.m256i_i8 = v455;
            } else {
                v56 = 0 + 1;
            }
            v356.m256i_i32[4] = ++v46;
            v356.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v356.m256i_i64[2] = new DESKeySpec();
        if (v356.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v356.m256i_u64[2]) = *(v356.m256i_u64[1]);
        v356.m256i_i64[1] = v356.m256i_i64[3];
        v356.m256i_i64[2] = v356.m256i_i64[3];
        v356.m256i_i64[3] = v356.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v356.m256i_i64[2] == 0) {
            // goto LABEL_339;
        }
        super.<init>(v356.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v356.m256i_i64[0] == 0) {
            // goto LABEL_339;
        }
        v356.m256i_i64[0] = v356.m256i_i64[0].generateSecret(v356.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v65 = new IvParameterSpec();
        v356.m256i_i64[1] = v65;
        if (v65 == 0) {
            // goto LABEL_4;
        }
        v356.m256i_i64[2] = v65;
        v356.m256i_i32[6] = 8;
        v356.m256i_i64[3] = new byte[8];
        if (v356.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v356.m256i_i64[2] == 0) {
            // goto LABEL_339;
        }
        super.<init>(v356.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v354 == 0) {
            // goto LABEL_339;
        }
        v354.init(v355);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v354 = 2;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v72 = new String[(int)v354];
        if (v72 == 0) {
            // goto LABEL_4;
        }
        v354 = 0;
        if (((int)(NativeSupport.raw(27094, v388))) != 0) {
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
            v75 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v388 = v75.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v77 = NewGlobalRef(v388);
            v74 = sub_46EF4360ED20(a1, 27094, v77);
        }
        v354 = sub_46EF4360F510(a1, v74);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v379 = v354;
        while (1) {
            v362 = v56;
            v364 = 0;
            v83 = (-1) + 1;
            v355 = (-1) + 1;
            v84 = (int)(((int)(v355 >>> 32)) >>> 32);
            v356.m256i_i32[2] = 16;
            v84 = (16 + (-1)) + 1;
            v356.m256i_i64[0] = v84;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v74 == 0) {
                // goto LABEL_339;
            }
            v354 = v74.substring(v355);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v355 = -1;
            if (((int)(NativeSupport.raw(27095, v387))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v88 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v387 = v88.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v90 = NewGlobalRef(v387);
                v87 = sub_46EF4360ED20(a1, 27095, v90);
            }
            v356.m256i_i64[0] = v87;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v354 == 0) {
                // goto LABEL_339;
            }
            v355 = v354.getBytes(v356);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v356.m256i_i64[0] = v355;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v354 == 0) {
                // goto LABEL_339;
            }
            v355 = v354.doFinal(v356);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (nw.class == 0) {
                // goto LABEL_4;
            }
            if (nw.a == 0) {
                // goto LABEL_4;
            }
            v355 = nw.a(v355);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v355 == 0) {
                // goto LABEL_339;
            }
            v355 = v355.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v362) < 0xFF) {
                v104 = v362 + 1;
        }
            v361 = 0;
            v356.m256i_i32[0] = v364;
            v356.m256i_i64[0] = v355;
            if (v72 == 0) {
                // goto LABEL_339;
            }
            v72[(int)v364] = v355;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v354 = 16 + v83;
            v355 = __PAIR64__((int)(v354 >>> 32), v379);
            if ((16 + v83) >= ((int)v379)) {
                break;
            }
            v355 = 16 + v83;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.charAt == 0) {
                // goto LABEL_4;
            }
            if (v74 == 0) {
                // goto LABEL_339;
            }
            v354 = v74.charAt(v355);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v361) == 255) {
            } else {
                v109 = v361 + 1;
            }
            v81 = v364 + 1;
        }
        if (nw.class == 0) {
            // goto LABEL_4;
        }
        if (nw.d == 0) {
            // goto LABEL_4;
        }
        nw.d = v72;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ConcurrentHashMap.class == 0) {
            // goto LABEL_4;
        }
        v116 = new ConcurrentHashMap();
        if (v116 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v116 == 0) {
            // goto LABEL_339;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nw.class == 0) {
            // goto LABEL_4;
        }
        if (nw.e == 0) {
            // goto LABEL_4;
        }
        nw.e = v116;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v123 = new HashMap();
        if (v123 == 0) {
            // goto LABEL_4;
        }
        v356.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v123 == 0) {
            // label LABEL_339:
            // goto LABEL_340;
        }
        super.<init>(v356);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nw.class == 0) {
            // goto LABEL_4;
        }
        if (nw.i == 0) {
            // goto LABEL_4;
        }
        nw.i = v123;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(27097, v386))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v129 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v386 = v129.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v131 = NewGlobalRef(v386);
            v128 = sub_46EF4360ED20(a1, 27097, v131);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v354 = Cipher.getInstance(v128);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v355 = (int)(((int)(v354 >>> 32)) >>> 32);
        v355 = 2;
        if (((int)(NativeSupport.raw(27098, v385))) != 0) {
        } else {
            __rdtsc();
            v137 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v385 = v137.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v139 = NewGlobalRef(v385);
            v136 = sub_46EF4360ED20(a1, 27098, v139);
        }
        v356.m256i_i64[0] = v136;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v356.m256i_i64[0] = SecretKeyFactory.getInstance(v356);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v356.m256i_i32[2] = 8;
        v143 = new byte[8];
        v356.m256i_i64[1] = v143;
        if (v143 == 0) {
            // goto LABEL_4;
        }
        v356.m256i_i64[2] = v143;
        v356.m256i_i32[6] = 0;
        v357 = __PAIR64__((int)(v42 >>> 32), v366);
        if ((v356.m256i_i32[6] >= v143.length) || (v356.m256i_i32[6] < 0)) {
            // label LABEL_342:
            // label LABEL_340:
            // goto LABEL_4;
        }
        NativeSupport.setByteArrayRegion(v143, v356.m256i_u32[6], 1, v357);
        do {
            v356.m256i_i64[2] = v356.m256i_i64[1];
            v361 = 1;
            v356.m256i_i32[6] = 1;
            v155 = ((long)(v30 << 8)) >> 56;
            v357 = (int)(((int)(v155 >>> 32)) >>> 32);
            v357 = (byte)v155;
            if (v356.m256i_i64[1] == 0) {
                // goto LABEL_339;
            }
            v158 = v356.m256i_i64[1].length;
            if ((v356.m256i_i32[6] >= v158) || (v356.m256i_i32[6] < 0)) {
                // goto LABEL_342;
            }
            NativeSupport.setByteArrayRegion(v356.m256i_i64[1], v356.m256i_u32[6], 1, v357);
            if (v361 >= 0xFF) {
                v452 = *v356.m256i_i8;
                *v356.m256i_i8 = v452;
            } else {
                v159 = v361 + 1;
            }
            v147 = v361 + 1;
            v356.m256i_i32[4] = v361 + 1;
            v356.m256i_i32[6] = 8;
            v146 = 8 + 8;
            v361 = v159;
        } while (v146 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v356.m256i_i64[2] = new DESKeySpec();
        if (v356.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v356.m256i_u64[2]) = *(v356.m256i_u64[1]);
        v356.m256i_i64[1] = v356.m256i_i64[3];
        v356.m256i_i64[2] = v356.m256i_i64[3];
        v356.m256i_i64[3] = v356.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v356.m256i_i64[2] == 0) {
            // goto LABEL_339;
        }
        super.<init>(v356.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v356.m256i_i64[0] == 0) {
            // goto LABEL_339;
        }
        v356.m256i_i64[0] = v356.m256i_i64[0].generateSecret(v356.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v169 = new IvParameterSpec();
        v356.m256i_i64[1] = v169;
        if (v169 == 0) {
            // goto LABEL_4;
        }
        v356.m256i_i64[2] = v169;
        v356.m256i_i32[6] = 8;
        v356.m256i_i64[3] = new byte[8];
        if (v356.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v356.m256i_i64[2] == 0) {
            // goto LABEL_339;
        }
        super.<init>(v356.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v354 == 0) {
            // goto LABEL_339;
        }
        v354.init(v355);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v354 = 4;
        v174 = new long[4];
        if (v174 == 0) {
            // goto LABEL_4;
        }
        v354 = 0;
        if (((int)(NativeSupport.raw(27099, v384))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v177 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v384 = v177.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v179 = NewGlobalRef(v384);
            v176 = sub_46EF4360ED20(a1, 27099, v179);
        }
        v354 = sub_46EF4360F510(a1, v176);
        v355 = 0;
        v356.m256i_i32[0] = 8;
        while (2) {
            v365 = v354;
            v361 = 8;
            if (self.substring == 0) {
                break;
            }
            if (v176 != 0) {
                v354 = v176.substring(v355);
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)(NativeSupport.raw(27101, v383))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v195 = NativeSupport.newString(stack);
                    if (self.intern == 0) {
                        break;
                    }
                    v383 = v195.intern();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v197 = NewGlobalRef(v383);
                    v194 = sub_46EF4360ED20(a1, 27101, v197);
                }
                if (self.getBytes == 0) {
                    break;
                }
                if (v354 != 0) {
                    v354 = v354.getBytes(v194);
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v355 = 0;
                    v356.m256i_i64[0] = v354;
                    v356.m256i_i32[2] = 0;
                    if (v354 != 0) {
                        if (v356.m256i_i32[2] >= v354.length) {
                            // goto LABEL_342;
                        }
                        if (v356.m256i_i32[2] < 0) {
                            // goto LABEL_342;
                        }
                        v201 = GetPrimitiveArrayCritical(v354, 0);
                        v356.m256i_i32[0] = *(v201 + v356.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v354, v201, 2);
                        v356.m256i_i64[0] = ((long)v356.m256i_u32[0]) << 56;
                        v356.m256i_i64[1] = v354;
                        v356.m256i_i32[4] = 1;
                        if (v356.m256i_i32[4] >= v354.length) {
                            // goto LABEL_342;
                        }
                        if (v356.m256i_i32[4] < 0) {
                            // goto LABEL_342;
                        }
                        v203 = GetPrimitiveArrayCritical(v354, 0);
                        v356.m256i_i32[2] = *(v203 + v356.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v354, v203, 2);
                        v356.m256i_i64[2] = 2;
                        v356.m256i_i64[0] = ((long)v356.m256i_u8[8]) << 48;
                        v356.m256i_i64[1] = v354;
                        if (v356.m256i_i32[4] >= v354.length) {
                            // goto LABEL_342;
                        }
                        if (v356.m256i_i32[4] < 0) {
                            // goto LABEL_342;
                        }
                        v205 = GetPrimitiveArrayCritical(v354, 0);
                        v356.m256i_i32[2] = *(v205 + v356.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v354, v205, 2);
                        v356.m256i_i64[2] = 3;
                        v356.m256i_i64[0] = ((long)v356.m256i_u8[8]) << 40;
                        v356.m256i_i64[1] = v354;
                        if (v356.m256i_i32[4] >= v354.length) {
                            // goto LABEL_342;
                        }
                        if (v356.m256i_i32[4] < 0) {
                            // goto LABEL_342;
                        }
                        v207 = GetPrimitiveArrayCritical(v354, 0);
                        v356.m256i_i32[2] = *(v207 + v356.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v354, v207, 2);
                        v356.m256i_i64[2] = 4;
                        v356.m256i_i64[0] = ((long)v356.m256i_u8[8]) << 32;
                        v356.m256i_i64[1] = v354;
                        if (v356.m256i_i32[4] >= v354.length) {
                            // goto LABEL_342;
                        }
                        if (v356.m256i_i32[4] < 0) {
                            // goto LABEL_342;
                        }
                        v209 = GetPrimitiveArrayCritical(v354, 0);
                        v356.m256i_i32[2] = *(v209 + v356.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v354, v209, 2);
                        v356.m256i_i64[2] = 5;
                        v356.m256i_i64[0] = (int)(v356.m256i_i32[2] << 24);
                        v356.m256i_i64[1] = v354;
                        if (v356.m256i_i32[4] >= v354.length) {
                            // goto LABEL_342;
                        }
                        if (v356.m256i_i32[4] < 0) {
                            // goto LABEL_342;
                        }
                        v211 = GetPrimitiveArrayCritical(v354, 0);
                        v356.m256i_i32[2] = *(v211 + v356.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v354, v211, 2);
                        v356.m256i_i64[2] = 6;
                        v356.m256i_i64[0] = v356.m256i_u8[8] << 16;
                        v356.m256i_i64[1] = v354;
                        if (v356.m256i_i32[4] >= v354.length) {
                            // goto LABEL_342;
                        }
                        if (v356.m256i_i32[4] < 0) {
                            // goto LABEL_342;
                        }
                        v213 = GetPrimitiveArrayCritical(v354, 0);
                        v356.m256i_i32[2] = *(v213 + v356.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v354, v213, 2);
                        v356.m256i_i64[2] = 7;
                        v356.m256i_i64[0] = (int)(v356.m256i_i16[4] << 8);
                        v356.m256i_i64[1] = v354;
                        if ((v356.m256i_i32[4] >= v354.length) || (v356.m256i_i32[4] < 0)) {
                            // goto LABEL_342;
                        }
                        v215 = GetPrimitiveArrayCritical(v354, 0);
                        v356.m256i_i32[2] = *(v215 + v356.m256i_i32[4]);
                        ReleasePrimitiveArrayCritical(v354, v215, 2);
                        v356.m256i_i64[0] = v356.m256i_u8[8];
                        v356.m256i_i64[1] = 0xFFFFFFFF;
                        *(v356.m256i_u64[1]) = *v356.m256i_i8;
                        v356.m256i_i64[0] = v356.m256i_i64[2];
                        v356.m256i_i32[2] = 8;
                        v217 = new byte[8];
                        v356.m256i_i64[1] = v217;
                        if (v217 == 0) {
                            break;
                        }
                        v380 = 0 + 1;
                        while (1) {
                            v366 = v361;
                            v365 = v365;
                            v356.m256i_i64[2] = v217;
                            v356.m256i_i32[6] = 0;
                            v357 = (int)(SHIBYTE(v356.m256i_i64[1]));
                            if (v356.m256i_i32[6] >= v217.length) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v217, v356.m256i_u32[6], 1, v357, String.class);
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v356.m256i_i32[6] = 1;
                            v357 = (int)(SBYTE6(v356.m256i_i64[1]));
                            v233 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[6] >= v233) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v356.m256i_i64[1], v356.m256i_u32[6], 1, v357);
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v356.m256i_i32[6] = 2;
                            v357 = (int)(SBYTE5(v356.m256i_i64[1]));
                            v235 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[6] >= v235) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v356.m256i_i64[1], v356.m256i_u32[6], 1, v357);
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v356.m256i_i32[6] = 3;
                            v237 = (int)(v356.m256i_i64[1] >>> 32);
                            v237 = SBYTE4(v356.m256i_i64[1]);
                            v238 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[6] >= v238) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v356.m256i_i64[1], v356.m256i_u32[6], 1, v237);
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v356.m256i_i32[6] = 4;
                            v240 = v356.m256i_i64[1] >> 24;
                            v240 = SBYTE3(v356.m256i_i64[1]);
                            v241 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[6] >= v241) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v356.m256i_i64[1], v356.m256i_u32[6], 1, v240);
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v356.m256i_i32[6] = 5;
                            v243 = v356.m256i_i64[1] >> 16;
                            v243 = SBYTE2(v356.m256i_i64[1]);
                            v244 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[6] >= v244) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v356.m256i_i64[1], v356.m256i_u32[6], 1, v243);
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v356.m256i_i32[6] = 6;
                            v246 = v356.m256i_i64[1] >> 8;
                            v246 = SBYTE1(v356.m256i_i64[1]);
                            v247 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[6] >= v247) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v356.m256i_i64[1], v356.m256i_u32[6], 1, v246);
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v356.m256i_i32[6] = 7;
                            v357 = (int)(((int)(v356.m256i_i64[1] >>> 32)) >>> 32);
                            v357 = (byte)v356.m256i_i64[1];
                            v249 = v356.m256i_i64[1].length;
                            if ((v356.m256i_i32[6] >= v249) || (v356.m256i_i32[6] < 0)) {
                                // goto LABEL_342;
                            }
                            NativeSupport.setByteArrayRegion(v356.m256i_i64[1], v356.m256i_u32[6], 1, v357);
                            v356.m256i_i64[1] = v354;
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            if (Cipher.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.doFinal == 0) {
                                // goto LABEL_4;
                            }
                            if (v356.m256i_i64[1] == 0) {
                                // goto LABEL_339;
                            }
                            v356.m256i_i64[1] = v356.m256i_i64[1].doFinal(v356.m256i_u64[2]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v356.m256i_i32[4] = 0;
                            if (v356.m256i_i64[1] == 0) {
                                // goto LABEL_339;
                            }
                            v253 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[4] >= v253) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[4] < 0) {
                                // goto LABEL_342;
                            }
                            v254 = GetPrimitiveArrayCritical(v356.m256i_i64[1], 0);
                            v356.m256i_i32[2] = *(v254 + v356.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v356.m256i_i64[1], v254, 2);
                            v356.m256i_i64[1] = ((long)v356.m256i_u32[2]) << 56;
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v356.m256i_i32[6] = 1;
                            v255 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[6] >= v255) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            v256 = GetPrimitiveArrayCritical(v356.m256i_i64[1], 0);
                            v356.m256i_i32[4] = *(v256 + v356.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v356.m256i_i64[1], v256, 2);
                            v356.m256i_i64[3] = 2;
                            v356.m256i_i64[1] = ((long)v356.m256i_u8[16]) << 48;
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v257 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[6] >= v257) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            v258 = GetPrimitiveArrayCritical(v356.m256i_i64[1], 0);
                            v356.m256i_i32[4] = *(v258 + v356.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v356.m256i_i64[1], v258, 2);
                            v356.m256i_i64[3] = 3;
                            v356.m256i_i64[1] = ((long)v356.m256i_u8[16]) << 40;
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v259 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[6] >= v259) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            v260 = GetPrimitiveArrayCritical(v356.m256i_i64[1], 0);
                            v356.m256i_i32[4] = *(v260 + v356.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v356.m256i_i64[1], v260, 2);
                            v356.m256i_i64[3] = 4;
                            v356.m256i_i64[1] = ((long)v356.m256i_u8[16]) << 32;
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v261 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[6] >= v261) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            v262 = GetPrimitiveArrayCritical(v356.m256i_i64[1], 0);
                            v356.m256i_i32[4] = *(v262 + v356.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v356.m256i_i64[1], v262, 2);
                            v356.m256i_i64[3] = 5;
                            v356.m256i_i64[1] = (int)(v356.m256i_i32[4] << 24);
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v263 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[6] >= v263) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            v264 = GetPrimitiveArrayCritical(v356.m256i_i64[1], 0);
                            v356.m256i_i32[4] = *(v264 + v356.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v356.m256i_i64[1], v264, 2);
                            v356.m256i_i64[3] = 6;
                            v356.m256i_i64[1] = v356.m256i_u8[16] << 16;
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v265 = v356.m256i_i64[1].length;
                            if (v356.m256i_i32[6] >= v265) {
                                // goto LABEL_342;
                            }
                            if (v356.m256i_i32[6] < 0) {
                                // goto LABEL_342;
                            }
                            v266 = GetPrimitiveArrayCritical(v356.m256i_i64[1], 0);
                            v356.m256i_i32[4] = *(v266 + v356.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v356.m256i_i64[1], v266, 2);
                            v356.m256i_i64[3] = 7;
                            v356.m256i_i64[1] = (int)(v356.m256i_i16[8] << 8);
                            v356.m256i_i64[2] = v356.m256i_i64[1];
                            v267 = v356.m256i_i64[1].length;
                            if ((v356.m256i_i32[6] >= v267) || (v356.m256i_i32[6] < 0)) {
                                // goto LABEL_342;
                            }
                            v268 = GetPrimitiveArrayCritical(v356.m256i_i64[1], 0);
                            v356.m256i_i32[4] = *(v268 + v356.m256i_i32[6]);
                            ReleasePrimitiveArrayCritical(v356.m256i_i64[1], v268, 2);
                            v356.m256i_i64[3] = 255;
                            v356.m256i_i64[1] = v356.m256i_u8[16];
                            *(v356.m256i_u64[1]) = *v356.m256i_i8;
                            v356.m256i_i64[0] = v356.m256i_i64[2];
                            if (v361 >= 0xFF) {
                            } else {
                                v269 = v361 + 1;
                            }
                            if (v356.m256i_i32[2] != 0) {
                                break;
                            }
                            if (v174 == 0) {
                                // goto LABEL_339;
                            }
                            if ((((int)v355) >= v174.length) || (((int)v355) < 0)) {
                                // goto LABEL_343;
                            }
                            SetLongArrayRegion(v174, (int)v355, 1, v356.m256i_i64[0], Cipher.class);
                            v354 = v366;
                            v355 = v365;
                            if (((int)v366) >= ((int)v365)) {
                                if (nw.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (nw.g == 0) {
                                    // goto LABEL_4;
                                }
                                nw.g = v174;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (ConcurrentHashMap.class == 0) {
                                    // goto LABEL_4;
                                }
                                v334 = new ConcurrentHashMap();
                                if (v334 == 0) {
                                    // goto LABEL_4;
                                }
                                if (self. >= init>) {
                                    // goto LABEL_4;
                                }
                                if (v334 == 0) {
                                    // goto LABEL_374;
                                }
                                super.<init>();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (nw.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (nw.h == 0) {
                                    // goto LABEL_4;
                                }
                                nw.h = v334;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (nw.class == 0) {
                                    // goto LABEL_365;
                                }
                                if (Class.class == 0) {
                                    // goto LABEL_365;
                                }
                                if (self.desiredAssertionStatus == 0) {
                                    // goto LABEL_365;
                                }
                                if (nw.class != 0) {
                                    v354 = (int)(nw.class.desiredAssertionStatus());
                                    v354 = v354 == 0;
                                    nw.H = (int)v354;
                                    // goto LABEL_4;
                                    // label LABEL_365:
                                    v346 = NativeSupport.exceptionOccurred();
                                } else {
                                    v345 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_365;
                                    v346 = NativeSupport.raw(a1);
                                }
                                v349 = env;
                                if (Pl.class != 0) {
                                    if ((NativeSupport.raw(a1, v346, Pl.class)) != 0) {
                                        if (nw.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (nw.a == 0) {
                                            // goto LABEL_4;
                                        }
                                        v354 = nw.a(v346);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (v354 != 0) {
                                            Throw();
                                            // goto LABEL_4;
                                        }
                                        // label LABEL_374:
                                        // goto LABEL_340;
                                    }
                                } else {
                                    NativeSupport.raw(a1);
                                }
                                Throw(v346);
                                // goto LABEL_4;
                            }
                            if (v269 != 255) {
                                ++v278;
                                // label LABEL_302:
                                // goto LABEL_303;
                            }
                            // label LABEL_303:
                            v362 = 0;
                            v366 = v365;
                            v355 = v366;
                            v364 = v366 + 8;
                            v356.m256i_i32[0] = v366 + 8;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.substring == 0) {
                                // goto LABEL_4;
                            }
                            if (v176 == 0) {
                                // goto LABEL_374;
                            }
                            v354 = v176.substring(v355);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (((int)(NativeSupport.raw(27170, v381))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v294 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v381 = v294.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v296 = NewGlobalRef(v381);
                                v293 = sub_46EF4360ED20(a1, 27170, v296);
                            }
                            if (self.getBytes == 0) {
                                // goto LABEL_4;
                            }
                            if (v354 == 0) {
                                // goto LABEL_374;
                            }
                            v354 = v354.getBytes(v293);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v355 = v380;
                            v356.m256i_i64[0] = v354;
                            v356.m256i_i32[2] = 0;
                            if (v354 == 0) {
                                // goto LABEL_374;
                            }
                            if (v356.m256i_i32[2] >= v354.length) {
                                // goto LABEL_343;
                            }
                            if (v356.m256i_i32[2] < 0) {
                                // goto LABEL_343;
                            }
                            v299 = GetPrimitiveArrayCritical(v354, 0);
                            v356.m256i_i32[0] = *(v299 + v356.m256i_i32[2]);
                            ReleasePrimitiveArrayCritical(v354, v299, 2);
                            v356.m256i_i64[0] = ((long)v356.m256i_u32[0]) << 56;
                            v356.m256i_i64[1] = v354;
                            v356.m256i_i32[4] = 1;
                            if (v356.m256i_i32[4] >= v354.length) {
                                // goto LABEL_343;
                            }
                            if (v356.m256i_i32[4] < 0) {
                                // goto LABEL_343;
                            }
                            v301 = GetPrimitiveArrayCritical(v354, 0);
                            v356.m256i_i32[2] = *(v301 + v356.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v354, v301, 2);
                            v356.m256i_i64[2] = 2;
                            v356.m256i_i64[0] = ((long)v356.m256i_u8[8]) << 48;
                            v356.m256i_i64[1] = v354;
                            if (v356.m256i_i32[4] >= v354.length) {
                                // goto LABEL_343;
                            }
                            if (v356.m256i_i32[4] < 0) {
                                // goto LABEL_343;
                            }
                            v303 = GetPrimitiveArrayCritical(v354, 0);
                            v356.m256i_i32[2] = *(v303 + v356.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v354, v303, 2);
                            v356.m256i_i64[2] = 3;
                            v356.m256i_i64[0] = ((long)v356.m256i_u8[8]) << 40;
                            v356.m256i_i64[1] = v354;
                            if (v356.m256i_i32[4] >= v354.length) {
                                // goto LABEL_343;
                            }
                            if (v356.m256i_i32[4] < 0) {
                                // goto LABEL_343;
                            }
                            v305 = GetPrimitiveArrayCritical(v354, 0);
                            v356.m256i_i32[2] = *(v305 + v356.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v354, v305, 2);
                            v356.m256i_i64[2] = 4;
                            v356.m256i_i64[0] = ((long)v356.m256i_u8[8]) << 32;
                            v356.m256i_i64[1] = v354;
                            if (v356.m256i_i32[4] >= v354.length) {
                                // goto LABEL_343;
                            }
                            if (v356.m256i_i32[4] < 0) {
                                // goto LABEL_343;
                            }
                            v307 = GetPrimitiveArrayCritical(v354, 0);
                            v356.m256i_i32[2] = *(v307 + v356.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v354, v307, 2);
                            v356.m256i_i64[2] = 5;
                            v356.m256i_i64[0] = (int)(v356.m256i_i32[2] << 24);
                            v356.m256i_i64[1] = v354;
                            if (v356.m256i_i32[4] >= v354.length) {
                                // goto LABEL_343;
                            }
                            if (v356.m256i_i32[4] < 0) {
                                // goto LABEL_343;
                            }
                            v309 = GetPrimitiveArrayCritical(v354, 0);
                            v356.m256i_i32[2] = *(v309 + v356.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v354, v309, 2);
                            v356.m256i_i64[2] = 6;
                            v356.m256i_i64[0] = v356.m256i_u8[8] << 16;
                            v356.m256i_i64[1] = v354;
                            if (v356.m256i_i32[4] >= v354.length) {
                                // goto LABEL_343;
                            }
                            if (v356.m256i_i32[4] < 0) {
                                // goto LABEL_343;
                            }
                            v311 = GetPrimitiveArrayCritical(v354, 0);
                            v356.m256i_i32[2] = *(v311 + v356.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v354, v311, 2);
                            v356.m256i_i64[2] = 7;
                            v356.m256i_i64[0] = (int)(v356.m256i_i16[4] << 8);
                            v356.m256i_i64[1] = v354;
                            if ((v356.m256i_i32[4] >= v354.length) || (v356.m256i_i32[4] < 0)) {
                                // goto LABEL_343;
                            }
                            v313 = GetPrimitiveArrayCritical(v354, 0);
                            v356.m256i_i32[2] = *(v313 + v356.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v354, v313, 2);
                            *v356.m256i_i8 = v356.m256i_u8[8] | ((int)v356.m256i_u64[0]);
                            *(v356.m256i_u64[1]) = *v356.m256i_i8;
                            v356.m256i_i64[0] = v356.m256i_i64[2];
                            v356.m256i_i32[2] = 8;
                            v356.m256i_i64[1] = new byte[8];
                            ++v380;
                            if (v356.m256i_i64[1] == 0) {
                                // goto LABEL_4;
                            }
                        }
                        if (v174 == 0) {
                            // goto LABEL_374;
                        }
                        if ((((int)v355) >= v174.length) || (((int)v355) < 0)) {
                            // label LABEL_343:
                            // goto LABEL_340;
                        }
                        SetLongArrayRegion(v174, (int)v355, 1, v356.m256i_i64[0], String.class);
                        v354 = v366;
                        v355 = v174;
                        if (((int)v366) < ((int)v174)) {
                            if (0 == 255) {
                            } else {
                                v320 = 0 + 1;
                            }
                            v355 = v366;
                            v324 = v366 + 8;
                            v356.m256i_i32[0] = v366 + 8;
                            if (String.class == 0) {
                                break;
                            }
                            continue;
                        }
                        if (((int)(NativeSupport.raw(27102, v382))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v289 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                break;
                            }
                            if (self.intern == 0) {
                                break;
                            }
                            v382 = v289.intern();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v291 = NewGlobalRef(v382);
                            v282 = sub_46EF4360ED20(a1, 27102, v291);
                        }
                        v354 = sub_46EF4360F510(a1, v282);
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        // goto LABEL_302;
                    }
                }
            }
            // goto LABEL_339;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
