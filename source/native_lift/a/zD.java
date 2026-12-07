package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/zD
public class zD {

    private static long K; // J
    private long J; // J
    private long d; // J
    private static String q; // Ljava/lang/String;
    private static long a; // J
    private static long b; // J
    private static long[] c; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public zD(long arg0, long arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef430a7ef0  ((J)La/zD;)
    // lift confidence: low
    public static zD h(long arg0) {
            long v10;

        v10 = new zD();
        if (v10 != 0) {
            super.<init>(arg0, zD.a ^ 0x2E373FAA9516);
        }
            return v10 = new zD();
    }

    // native EA: 0x46ef430a8050  (()Z)
    // lift confidence: low
    public boolean k() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            long v26;
            long v27;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v43;
            long v46;
            long v49;
            long v57;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v90;
            long v95;
            long v104;
            long v106;
            long v112;
            long v115;
            long v121;
            long v122;
            Object[] v123 = new Object[4];
            long v125;

        v8 = zD.a ^ 0x5149D4C7D4D2;
        if (((int)(NativeSupport.raw(1545, v121))) == 0) {
            v46 = Object.lookup();
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v125 = v46.findStatic();
            return false;
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v46;
            v73[1] = "I";
            v73[2] = v71;
            v121 = InternalUtil.invokeMethodHandle();
            v121 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(a1, 1545, v79);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (Object.class == 0) {
            // goto LABEL_22;
        }
        // goto LABEL_22;
        if (Long.class == 0) {
            // goto LABEL_22;
        }
        if (Long.class == 0) {
            // goto LABEL_22;
        }
        v25 = env;
        if (Long.valueOf != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            v26 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] zD.a ^ 0xE34F8E59927[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (zD.class == 0) {
                // goto LABEL_22;
            }
            if (self.s == 0) {
                // goto LABEL_22;
            }
            v122 = self.s(zD.a ^ 0xE34F8E59927);
            return false;
            // goto LABEL_22;
            v115 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_22:
            v27 = NativeSupport.exceptionOccurred();
            // goto LABEL_23;
            v27 = NativeSupport.raw(a1);
        } else {
            v27 = NativeSupport.raw(a1);
        }
        // label LABEL_23:
        v30 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v27, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(1546, v121))) == 0) {
                    v81 = Object.lookup();
                    return false;
                    v83 = new Class[3];
                    v83[0] = MethodHandles.Lookup.class;
                    v83[1] = String.class;
                    v83[2] = MethodType.class;
                    v90 = MethodType.methodType();
                    return false;
                    v81.findStatic();
                    return false;
                    v95 = new Class[3];
                    v95[0] = Object.class;
                    v95[1] = Long.TYPE;
                    v95[2] = Long.TYPE;
                    v104 = MethodType.methodType();
                    v106 = new Object[3];
                    v106[0] = v81;
                    v106[1] = "I";
                    v106[2] = v104;
                    v121 = InternalUtil.invokeMethodHandle();
                    v121 = InternalUtil.spreadOf();
                    v112 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(a1, 1546, v112);
                }
                v32 = new Object[3];
                v32[0] = v27;
                v37 = Long.valueOf();
                v32[1] = v37;
                v38 = Long.valueOf();
                v32[2] = v38;
                v42 = InternalUtil.invokeSpread();
                if (v42 == 0) {
                    return false;
                }
                v43 = env;
                // label LABEL_65:
                NativeSupport.raw(a1);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v43 = env;
        // goto LABEL_65;
    }

    public boolean X() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef430a96d0  (()I)
    // lift confidence: low
    public int c() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;
            long v27;
            long v28;
            long v31;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v47;
            long v50;
            long v58;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v85;
            long v92;
            long v94;
            long v99;
            long v100;
            long v105;
            long v107;
            long v110;
            long v111;
            long v114;
            long v119;
            long v120;
            long v124;
            long v125;
            long v128;
            long v130;
            long v137;
            long v142;
            long v151;
            long v153;
            long v159;
            long v166;
            long v169;
            long v170;
            long v172;
            long v174;
            long v176;
            long v180;
            long v184;
            long v186;
            long v187;
            long v189;
            long v193;
            long v195;
            long v201;
            long v205;
            long v207;
            long v210;
            long v213;
            long v215;
            long v222;
            long v228;
            long v232;
            long v234;
            long v240;
            long v244;
            Object[] v250 = new Object[5];
            long v251;
            long v253;

        v8 = zD.a ^ 0x69921BFB4472;
        if (((int)(NativeSupport.raw(1547, v251))) == 0) {
            v47 = Object.lookup();
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v253 = v47.findStatic();
            return 0;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v47;
            v74[1] = "I";
            v74[2] = v72;
            v251 = InternalUtil.invokeMethodHandle();
            v251 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v251);
            v251 = sub_46EF4360ED20(a1, 1547, v80);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (Object.class == 0) {
            // goto LABEL_22;
        }
        // goto LABEL_22;
        if (Long.class == 0) {
            // goto LABEL_22;
        }
        if (Long.class == 0) {
            // goto LABEL_22;
        }
        v26 = env;
        if (Long.valueOf == 0) {
            v28 = NativeSupport.raw(a1);
            // goto LABEL_23;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v27 = NativeSupport.raw(a1, Long.class, Long.valueOf);
        // [invalid target] zD.a ^ 0xE34F8E59927[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (zD.class == 0) {
            // goto LABEL_22;
        }
        if (self.s == 0) {
            // goto LABEL_22;
        }
        if (self == 0) {
            v184 = env;
            if (NullPointerException.class == 0) {
                v28 = NativeSupport.raw(a1);
                // goto LABEL_23;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_22;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_22:
            v28 = NativeSupport.exceptionOccurred();
            // label LABEL_23:
            v31 = env;
            if (Pl.class == 0) {
                // goto LABEL_105;
            }
            if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                // goto LABEL_106;
            }
            // goto LABEL_25;
        }
        if (v20 == 0) {
            return 0;
        }
        if (self == 0) {
            v186 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_233;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
        }
        if (zD.class == 0) {
            // goto LABEL_178;
        }
        if (self.d == 0) {
            // goto LABEL_178;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        if (Object.class == 0) {
            // goto LABEL_178;
        }
        // goto LABEL_178;
        if (Long.class == 0) {
            // goto LABEL_178;
        }
        if (Long.class == 0) {
            // goto LABEL_178;
        }
        v166 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_234;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        v169 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] zD.a ^ 0x4B25A6770CD9[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        v170 = Long.valueOf(self.d);
        self.d[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        if (((int)(NativeSupport.raw(1548, v251))) != 0) {
            // goto LABEL_155;
        }
        if (Object.class == 0) {
            // goto LABEL_178;
        }
        if (lookup == 0) {
            // goto LABEL_178;
        }
        v205 = Object.lookup();
        // goto LABEL_178;
        v166 = env;
        if (Class.class == 0) {
            // goto LABEL_234;
        }
        v207 = NativeSupport.raw(a1, 3, Class.class, 0);
        v166 = env;
        // label LABEL_234:
        v187 = NativeSupport.raw(a1);
        // goto LABEL_179;
        NativeSupport.raw(a1, v207, 2, v210);
        if (methodType == 0) {
            // goto LABEL_178;
        }
        v213 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        // goto LABEL_178;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_178;
        }
        v215 = env;
        if (self.findStatic == 0) {
            v187 = NativeSupport.raw(a1);
            // goto LABEL_179;
        }
        NativeSupport.raw(a1, aBxes);
        v205.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        if (Boolean.class == 0) {
            // goto LABEL_178;
        }
        v186 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_233:
            v187 = NativeSupport.raw(a1);
            // goto LABEL_179;
        }
        v253 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v166 = env;
        if (Class.class == 0) {
            // goto LABEL_234;
        }
        v222 = NativeSupport.raw(a1, 3, Class.class, 0);
        v166 = env;
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        NativeSupport.raw(a1, v222, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_178:
            v187 = NativeSupport.exceptionOccurred();
            // label LABEL_179:
            v189 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_184;
            }
            if ((NativeSupport.raw(a1, v187, Pl.class)) == 0) {
                if ((v187 instanceof Pl) == 0) {
                    // goto LABEL_106;
                }
                // goto LABEL_92;
            }
            // label LABEL_25:
            if (((int)(NativeSupport.raw(1549, v251))) != 0) {
                // goto LABEL_26;
            }
            if (Object.class == 0) {
                // goto LABEL_68;
            }
            if (lookup == 0) {
                // goto LABEL_68;
            }
            v82 = Object.lookup();
            // goto LABEL_68;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_89;
            }
            v85 = NativeSupport.raw(a1, 3, Class.class, 0);
            v33 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, v85, 0, MethodHandles.Lookup.class);
            v33 = env;
            if (String.class == 0) {
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, v85, 1, String.class);
            v33 = env;
            if (MethodType.class == 0) {
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, v85, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_68;
            }
            v92 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            // goto LABEL_68;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_68;
            }
            v94 = env;
            if (self.findStatic == 0) {
                v83 = NativeSupport.raw(a1);
                // goto LABEL_90;
            }
            v244 = NativeSupport.raw(a1, aBxes);
            v82.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v99 = env;
            v100 = NativeSupport.raw(a1, 3, Class.class, 0, v244, v92);
            v99 = env;
            NativeSupport.raw(a1, v100, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_88;
            }
            v105 = env;
            if (Long.TYPE == 0) {
                v111 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v107 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v100[1] = v107;
            v100[2] = Long.TYPE;
            // label LABEL_88:
            // label LABEL_201:
            if ((v111 instanceof Pl) == 0) {
                v125 = env;
                // goto LABEL_107;
            }
            // goto LABEL_93;
            v99 = env;
            v195 = NativeSupport.raw(a1, 3, Object.class, 0, v100);
            v195[0] = v82;
            v195[1] = "I";
            v195[2] = v110;
            v251 = InternalUtil.invokeMethodHandle();
            v251 = InternalUtil.spreadOf();
            v201 = NewGlobalRef(v251);
            v251 = sub_46EF4360ED20(a1, 1549, v201);
            // label LABEL_26:
            v33 = env;
            v34 = NativeSupport.raw(a1, 3, Object.class, 0);
            v34[0] = v111;
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_68;
            }
            v40 = Long.valueOf();
            v34[1] = v40;
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v41 = Long.valueOf();
            v34[2] = v41;
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_68;
            }
            v45 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (v45 != 0) {
                Throw();
                // label LABEL_68:
                v83 = NativeSupport.exceptionOccurred();
                // goto LABEL_90;
            }
            v193 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_68;
            v83 = NativeSupport.raw(a1);
            // label LABEL_90:
            v31 = env;
            if ((NativeSupport.raw(a1, v83, Pl.class)) != 0) {
                // label LABEL_92:
                // label LABEL_93:
                if (((int)(NativeSupport.raw(1550, v251))) == 0) {
                    v128 = Object.lookup();
                    return 0;
                    v130 = new Class[3];
                    v130[0] = MethodHandles.Lookup.class;
                    v130[1] = String.class;
                    v130[2] = MethodType.class;
                    v137 = MethodType.methodType();
                    return 0;
                    v128.findStatic();
                    return 0;
                    v142 = new Class[3];
                    v142[0] = Object.class;
                    v142[1] = Long.TYPE;
                    v142[2] = Long.TYPE;
                    v151 = MethodType.methodType();
                    v153 = new Object[3];
                    v153[0] = v128;
                    v153[1] = "I";
                    v153[2] = v151;
                    v251 = InternalUtil.invokeMethodHandle();
                    v251 = InternalUtil.spreadOf();
                    v159 = NewGlobalRef(v251);
                    v251 = sub_46EF4360ED20(a1, 1550, v159);
                }
                v114 = new Object[3];
                v114[0] = v83;
                v119 = Long.valueOf();
                v114[1] = v119;
                v120 = Long.valueOf();
                v114[2] = v120;
                v124 = InternalUtil.invokeSpread();
                if (v124 == 0) {
                    return 0;
                }
                v125 = env;
                // label LABEL_107:
                NativeSupport.raw(a1);
                return 0;
            }
            // label LABEL_106:
            v125 = env;
            // goto LABEL_107;
            // label LABEL_105:
            NativeSupport.raw(a1);
            // goto LABEL_106;
            // label LABEL_89:
            v83 = NativeSupport.raw(a1);
            // goto LABEL_90;
            // goto LABEL_88;
            v111 = NativeSupport.raw(a1);
            // goto LABEL_201;
            NativeSupport.exceptionOccurred();
            // label LABEL_184:
            // goto LABEL_106;
        }
        v186 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_233;
        }
        v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v222[1] = v228;
        v222[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_178;
        }
        v232 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        v166 = env;
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        v234 = NativeSupport.raw(a1, 3, Object.class, 0, v222, v213);
        v234[0] = v205;
        v234[1] = "I";
        v234[2] = v232;
        if (InternalUtil.class == 0) {
            // goto LABEL_178;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_178;
        }
        v251 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_178;
        }
        v251 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        v240 = NewGlobalRef(v251);
        v251 = sub_46EF4360ED20(a1, 1548, v240);
        // label LABEL_155:
        v166 = env;
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        v172 = NativeSupport.raw(a1, 3, Object.class, 0);
        v172[0] = v124;
        if (Long.class == 0) {
            // goto LABEL_178;
        }
        v174 = Long.valueOf();
        v172[1] = v174;
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        if (Long.class == 0) {
            // goto LABEL_178;
        }
        v176 = Long.valueOf();
        v172[2] = v176;
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_178;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_178;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_178;
        }
        v180 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        if (Boolean.class == 0) {
            // goto LABEL_178;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_178;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        if (((int)((int)(v180.booleanValue()))) == 0) {
        }
    }

    // native EA: 0x46ef430ac430  (()V)
    // lift confidence: high
    public void G() {
        G1.b(self.J);
    }

    // native EA: 0x46ef430ac5b0  (([Ljava/lang/Object;)J)
    // lift confidence: low
    private long s(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v37;
            long v39;
            long v46;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v71;
            long v72;
            long v75;
            long v77;
            long v82;
            long v83;
            long v87;
            long v88;
            long v92;
            long v94;
            long v101;
            long v106;
            long v115;
            long v117;
            long v123;
            long v127;
            long v129;
            long v130;
            long v131;

        v130 = 0;
        if (arg0 == 0) {
            // goto LABEL_85;
        }
        if (arg0.length <= 0) {
            // goto LABEL_86;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_86;
        }
        if (arg0[0] == 0) {
            // label LABEL_85:
            // label LABEL_86:
            return 0L;
        }
        v129 = arg0[0].longValue();
        v15 = zD.a ^ v129;
        if (((int)(NativeSupport.raw(1552, v127))) == 0) {
            v37 = Object.lookup();
            return 0L;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v131 = v37.findStatic();
            return 0L;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "I";
            v62[2] = v60;
            v127 = InternalUtil.invokeMethodHandle();
            v127 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(a1, 1552, v68);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v129 = G1.L(self.J);
        // goto LABEL_32;
        v71 = env;
        if (NullPointerException.class == 0) {
            v72 = NativeSupport.raw(a1);
            // label LABEL_71:
            v75 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v72, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(1555, v127))) == 0) {
                        v92 = Object.lookup();
                        return 0L;
                        v94 = new Class[3];
                        v94[0] = MethodHandles.Lookup.class;
                        v94[1] = String.class;
                        v94[2] = MethodType.class;
                        v101 = MethodType.methodType();
                        return 0L;
                        v92.findStatic();
                        return 0L;
                        v106 = new Class[3];
                        v106[0] = Object.class;
                        v106[1] = Long.TYPE;
                        v106[2] = Long.TYPE;
                        v115 = MethodType.methodType();
                        v117 = new Object[3];
                        v117[0] = v92;
                        v117[1] = "I";
                        v117[2] = v115;
                        v127 = InternalUtil.invokeMethodHandle();
                        v127 = InternalUtil.spreadOf();
                        v123 = NewGlobalRef(v127);
                        v127 = sub_46EF4360ED20(a1, 1555, v123);
                    }
                    v77 = new Object[3];
                    v77[0] = v72;
                    v82 = Long.valueOf();
                    v77[1] = v82;
                    v83 = Long.valueOf();
                    v77[2] = v83;
                    v87 = InternalUtil.invokeSpread();
                    if (v87 != 0) {
                        v88 = env;
                        // label LABEL_91:
                        NativeSupport.raw(a1);
                        return 0L;
                    }
                    // goto LABEL_85;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v88 = env;
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_32:
        v87.d = 0x99259ABBC7750BCD;
        return 0L;
        v72 = NativeSupport.exceptionOccurred();
        // goto LABEL_71;
    }

    private static boolean O(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static void n(String arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String N() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef430adbd0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef430adbe0  ((IJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6B26;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (zD.e == 0) {
            // goto LABEL_214;
        }
        v166 = zD.e.get(v9);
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
        if (zD.c == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= zD.c.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(zD.c, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(zD.c, v40, 2);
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
        if (zD.f == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = zD.f.get(v166);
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
            if (((int)(NativeSupport.raw(1561, v191))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 1561, v127);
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
            if (((int)(NativeSupport.raw(1563, v190))) != 0) {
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
                v130 = sub_46EF4360ED20(a1, 1563, v133);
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
                        if (((int)(NativeSupport.raw(1567, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x44007A002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 1567, v163);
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
            if (zD.class == 0) {
                // goto LABEL_193;
            }
            if (zD.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (zD.f == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, zD.class, zD.f);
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
        if (zD.e == 0) {
            // goto LABEL_214;
        }
        v166 = zD.e.putIfAbsent(v9);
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

    // native EA: 0x46ef430b00c0  ((IJJIJ)J)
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

    // native EA: 0x46ef430b01c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = zD.a(v73);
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

    // native EA: 0x46ef430b0df0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (zD.class == 0) {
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
        if (((int)(NativeSupport.raw(1569, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 1569, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(1570, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 1570, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(1572, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 1572, v86);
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

    // native EA: 0x46ef430b2060  ((JJ)I)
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
        if (zD.class == 0) {
            // goto LABEL_138;
        }
        if (zD.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (zD.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= zD.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (zD.h[0] != 0) {
            // goto LABEL_7;
        }
        if (zD.class == 0) {
            // goto LABEL_138;
        }
        if (zD.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (zD.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= zD.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((zD.g[0] != 0) && ((zD.g[0] instanceof String) != 0)) {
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
                    v62 = ((-32) + ((v5 >> 35) & 0x7F)) + ((((-32) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = zD.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (zD.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = zD.g[0].toCharArray();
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
                        if (zD.class == 0) {
                            break;
                        }
                        if (zD.h == 0) {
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
                        if (zD.h == 0) {
                            // goto LABEL_135;
                        }
                        zD.h[(int)v6] = v50;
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

    // native EA: 0x46ef430b2f20  (()V)
    // lift confidence: low
    private static void a() {
            long v30;
            long v32;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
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
            long v65;
            long v66;
            long v67;
            long v68;
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            Object[] v89 = new Object[4];
            Object[] v92 = new Object[3];
            Object[] v94 = new Object[4];
            Object[] v96 = new Object[5];
            Object[] v99 = new Object[4];
            Object[] v100 = new Object[4];
            Object[] v101 = new Object[8];
            Object[] v103 = new Object[8];
            Object[] v105 = new Object[13];

        if (((int)(NativeSupport.raw(1574, v75))) != 0) {
            if (zD.g == 0) {
                // goto LABEL_56;
            }
        } else {
            __rdtsc();
            v30 = NativeSupport.newString(&0x10002D006F0063);
            v75 = v30.intern();
            v32 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(env, 1574, v32);
            if (zD.g == 0) {
                // goto LABEL_56;
            }
        }
        zD.g[0] = v75;
        if (((int)(NativeSupport.raw(1575, v74))) != 0) {
        } else {
            __rdtsc();
            v34 = NativeSupport.newString(&0x1600670015000F);
            v74 = v34.intern();
            v36 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(env, 1575, v36);
        }
        zD.g[1] = v74;
        if (((int)(NativeSupport.raw(1577, v73))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v37 = NativeSupport.newString(stack);
            v73 = v37.intern();
            v39 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(env, 1577, v39);
        }
        zD.g[2] = v73;
        if (((int)(NativeSupport.raw(1578, v72))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(stack);
            v72 = v40.intern();
            v42 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(env, 1578, v42);
        }
        zD.g[3] = v72;
        zD.g[4] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(1580, v71))) != 0) {
            if (zD.h == 0) {
                // goto LABEL_56;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v43 = NativeSupport.newString(stack);
            v71 = v43.intern();
            v45 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(env, 1580, v45);
            if (zD.h == 0) {
                // goto LABEL_56;
            }
        }
        zD.h[4] = v71;
        zD.g[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(1581, v70))) != 0) {
            if (zD.h != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            v70 = v46.intern();
            v48 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 1581, v48);
            if (zD.h != 0) {
                // label LABEL_36:
                zD.h[5] = v70;
                if (((int)(NativeSupport.raw(1582, v69))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v69 = v49.intern();
                    v51 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 1582, v51);
                }
                zD.g[6] = v69;
                if (((int)(NativeSupport.raw(1583, v68))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v68 = v52.intern();
                    v54 = NewGlobalRef(v68);
                    v68 = sub_46EF4360ED20(env, 1583, v54);
                }
                zD.g[7] = v68;
                if (((int)(NativeSupport.raw(1584, v67))) != 0) {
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
                    v55 = NativeSupport.newString(stack);
                    v67 = v55.intern();
                    v57 = NewGlobalRef(v67);
                    v67 = sub_46EF4360ED20(env, 1584, v57);
                }
                zD.g[8] = v67;
                if (((int)(NativeSupport.raw(1585, v66))) != 0) {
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
                    v58 = NativeSupport.newString(stack);
                    v66 = v58.intern();
                    v60 = NewGlobalRef(v66);
                    v66 = sub_46EF4360ED20(env, 1585, v60);
                }
                zD.g[9] = v66;
                if (((int)(NativeSupport.raw(1586, v65))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(stack);
                    v65 = v61.intern();
                    v63 = NewGlobalRef(v65);
                    v65 = sub_46EF4360ED20(env, 1586, v63);
                }
                zD.g[10] = v65;
                return;
            }
        }
        // label LABEL_56:
    }

    // native EA: 0x46ef430b4390  ((JJ)Ljava/lang/Class;)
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

        v53 = zD.a(arg0);
        v54 = v53;
        if (zD.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= zD.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((zD.g[0] == 0) || (v15 = zD.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((zD.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (zD.class == 0) {
            // goto LABEL_41;
        }
        if (zD.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (zD.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, zD.class, zD.h);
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
        if (zD.class == 0) {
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
        if (zD.class == 0) {
            // goto LABEL_41;
        }
        if (zD.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, zD.class, zD.g);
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

    // native EA: 0x46ef430b4b70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef430b4ff0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (zD.class == 0) {
            // goto LABEL_4;
        }
        if (zD.a == 0) {
            // goto LABEL_4;
        }
        v30 = zD.a(arg0);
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
                if (zD.class == 0) {
                    // goto LABEL_4;
                }
                if (zD.b == 0) {
                    // goto LABEL_4;
                }
                v30 = zD.b(v30);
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

    // native EA: 0x46ef430b53d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (zD.class == 0) {
            // goto LABEL_4;
        }
        if (zD.a == 0) {
            // goto LABEL_4;
        }
        v150 = zD.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zD.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (zD.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= zD.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (zD.g[0] != 0) {
            v16 = zD.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (zD.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (zD.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < zD.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (zD.h[0] != 0) {
                        v150 = zD.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (zD.h[0] != 0) {
                            v150 = zD.h[0].substring(v151);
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
                            if (zD.class == 0) {
                                // goto LABEL_4;
                            }
                            if (zD.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = zD.b(v150);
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
                            if (zD.h[0] != 0) {
                                v150 = zD.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (zD.h[0] != 0) {
                                    v150 = zD.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (zD.h[0] != 0) {
                                        v150 = zD.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = zD.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (zD.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = zD.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (zD.g == 0) {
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
                                                if (zD.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                zD.g[(int)v151] = v124;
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
                                                        if (zD.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (zD.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = zD.b(v150);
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
                                            if (zD.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = zD.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(1587, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 1587, v94);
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
                                                if (((int)(NativeSupport.raw(1588, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 1588, v148);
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
                                            if (zD.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = zD.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = zD.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (zD.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (zD.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = zD.b(&0x18F0135741078);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = zD.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (zD.class == 0) {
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
        v108 = zD.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (zD.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = zD.g[0].getKey();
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

    // native EA: 0x46ef430b73b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef430b7b30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (zD.class == 0) {
            // goto LABEL_4;
        }
        if (zD.a == 0) {
            // goto LABEL_4;
        }
        v37 = zD.a(arg0);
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
                if (zD.class == 0) {
                    // goto LABEL_4;
                }
                if (zD.b == 0) {
                    // goto LABEL_4;
                }
                v37 = zD.b(v37);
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

    // native EA: 0x46ef430b7f90  ((JJ)Ljava/lang/reflect/Method;)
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

        if (zD.class == 0) {
            // goto LABEL_4;
        }
        if (zD.a == 0) {
            // goto LABEL_4;
        }
        v315 = zD.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zD.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (zD.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= zD.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((zD.g[0] == 0) || (v16 = zD.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = zD.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (zD.g[0] != 0) {
                v315 = zD.g[0].getKey();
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
        if (zD.class == 0) {
            // goto LABEL_4;
        }
        if (zD.b == 0) {
            // goto LABEL_4;
        }
        v315 = zD.b(v315);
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
                if (zD.class == 0) {
                    // goto LABEL_4;
                }
                if (zD.b == 0) {
                    // goto LABEL_4;
                }
                v315 = zD.b(v315);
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
        if (zD.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (zD.a == 0) {
                // goto LABEL_4;
            }
            v315 = zD.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (((int)(NativeSupport.raw(1589, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 1589, v105);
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
                v315 = zD.b(&0x18F0135741078);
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
                            if (zD.class == 0) {
                                // goto LABEL_4;
                            }
                            if (zD.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = zD.b(v315);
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
                        if (zD.g == 0) {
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
                        if (zD.g == 0) {
                            // goto LABEL_289;
                        }
                        zD.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(1590, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 1590, v172);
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
                        if (((int)(NativeSupport.raw(1591, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 1591, v197);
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
                        if (zD.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = zD.g[0].getName();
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
                        if (zD.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = zD.g[0].getName();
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
                                if (((int)(NativeSupport.raw(1592, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 1592, v223);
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
                        if (zD.class == 0) {
                            // goto LABEL_4;
                        }
                        if (zD.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = zD.b(&0x18F0135741078);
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
            if (zD.class == 0) {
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

    // native EA: 0x46ef430bb4b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 215) {
            if ((((int)v138) != 100) && (((int)v138) != 104)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 220) || (((int)v138) == 216)) {
            // label LABEL_11:
            if (zD.class == 0) {
                // goto LABEL_22;
            }
            if (zD.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (zD.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, zD.class, zD.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (zD.g == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, zD.class, zD.g);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (zD.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, zD.class, zD.a, arg4);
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
                        case 220:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 216:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 104:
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
        if (zD.class == 0) {
            // goto LABEL_22;
        }
        if (zD.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, zD.class, zD.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (zD.g == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, zD.class, zD.g);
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
        if (zD.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, zD.class, zD.a, arg4);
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
                                if (v138 == 73) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 115) {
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
        if (((int)(NativeSupport.raw(1593, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 1593, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(1594, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 1594, v110);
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
        if (((int)(NativeSupport.raw(1595, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 1595, v113);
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

    // native EA: 0x46ef430bd2d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = zD.a(arg0);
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

    // native EA: 0x46ef430bd950  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (zD.class == 0) {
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
        if (zD.class == 0) {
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
        if (((int)(NativeSupport.raw(1596, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 1596, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(1597, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 1597, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(1598, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 1598, v79);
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
            super.<init>(v86, zD.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef430beb00  (()V)
    // lift confidence: low
    private static void _1fc6325cdc62f9a1fcf4ae34d29351f8() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v35;
            long v39;
            long v40;
            long v44;
            long v52;
            long v54;
            long v61;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v85;
            long v87;
            long v92;
            long v93;
            long v97;
            long v99;
            long v100;
            long v102;
            long v104;
            long v106;
            long v112;
            long v120;
            long v127;
            long v130;
            long v132;
            long v136;
            long v137;
            long v139;
            int v141;
            long v151;
            long v157;
            long v165;
            long v168;
            long v171;
            long v174;
            long v180;
            int v181;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            int v197;
            long v204;
            long v209;
            long v210;
            long v212;
            long v216;
            long v217;
            long v218;
            long v220;
            long v224;
            long v228;
            int v229;
            int v230;
            long v235;
            long v246;
            long v251;
            long v253;
            long v254;
            long v256;
            int v261;
            long v265;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v287;
            long v288;
            long v296;
            long v299;
            long v302;
            long v305;
            long v311;
            int v312;
            long v313;
            long v315;
            long v317;
            long v319;
            long v321;
            long v323;
            long v325;
            long v327;
            int v335;
            int v339;
            int v340;
            long v349;
            long v355;
            long v357;
            long v364;
            long v372;
            long v382;
            long v384;
            long v390;
            long v392;
            long v396;
            long v400;
            long v404;
            long v416;
            long v419;
            byte v436;
            byte v437;
            byte v438;
            long v441;
            long v442;
            long v443;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
            long v451;
            long v452;
            int v453;
            long v468;
            long v488;
            int v489;
            long v491;
            int v492;
            Object[] v493 = new Object[2];
            Object[] v495 = new Object[4];
            Object[] v497 = new Object[4];
            Object[] v499 = new Object[13];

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
            // goto LABEL_406;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.vf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zD.class == 0) {
            // goto LABEL_4;
        }
        if (zD.a == 0) {
            // goto LABEL_4;
        }
        zD.a = odd.vf(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = zD.a ^ 0x6D96AC1BCB39;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (zD.g == 0) {
            // goto LABEL_4;
        }
        zD.g = new Object[(int)11];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (zD.h == 0) {
            // goto LABEL_4;
        }
        zD.h = new String[(int)11];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (zD.a == 0) {
            // goto LABEL_4;
        }
        zD.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(1599, v419))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v52 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v54 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v54[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v54[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v54[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v61 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v441 = v52.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v67 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v78 = new Object[3];
            v78[0] = v52;
            v78[1] = "I";
            v78[2] = v76;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v419 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v419 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v84 = NewGlobalRef(v419);
            v419 = sub_46EF4360ED20(env, 1599, v84);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 != 0) {
            // goto LABEL_39;
        }
        if (((int)(NativeSupport.raw(1600, v452))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v100 = NativeSupport.newString(&0x740068006E0063);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v452 = v100.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v102 = NewGlobalRef(v452);
            v85 = sub_46EF4360ED20(env, 1600, v102);
        }
        if (((int)(NativeSupport.raw(1601, v419))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v104 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v106 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v106[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v106[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v106[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v112 = MethodType.methodType();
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
            v104.findStatic();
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
            v120 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v120[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v127 = GetStaticObjectField(Long.class);
            v120[1] = v127;
            v120[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v130 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v132 = new Object[3];
            v132[0] = v104;
            v132[1] = "I";
            v132[2] = v130;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v419 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v419 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v136 = NewGlobalRef(v419);
            v419 = sub_46EF4360ED20(env, 1601, v136);
        }
        v87 = new Object[3];
        v87[0] = v85;
        v92 = Long.valueOf();
        v87[1] = v92;
        v93 = Long.valueOf();
        v87[2] = v93;
        InternalUtil.invokeSpread();
        // label LABEL_39:
        if (((int)(NativeSupport.raw(1602, v451))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v97 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v451 = v97.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v99 = NewGlobalRef(v451);
            v35 = sub_46EF4360ED20(env, 1602, v99);
        }
        v39 = Cipher.getInstance(v35);
        if (((int)(NativeSupport.raw(1603, v450))) != 0) {
        } else {
            __rdtsc();
            v137 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v450 = v137.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v139 = NewGlobalRef(v450);
            v40 = sub_46EF4360ED20(env, 1603, v139);
        }
        v44 = new byte[8];
        if (v44 != 0) {
            v441 = HIBYTE(zD.a);
            v443 = SHIBYTE(zD.a);
            v416 = (int)(SHIBYTE(zD.a));
            if ((((int)0) >= v44.length) || (((int)0) < 0)) {
                // label LABEL_348:
                // goto LABEL_407;
            }
            NativeSupport.setByteArrayRegion(v44, (int)0, 1, v416);
            while (1) {
                v416 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v44 == 0) {
                    break;
                }
                if ((((int)1) >= v44.length) || (((int)1) < 0)) {
                    // goto LABEL_348;
                }
                NativeSupport.setByteArrayRegion(v44, (int)1, 1, v416);
                if (0 >= 0xFF) {
                    v491 = Cipher.getInstance(v35);
                    v492 = SecretKeyFactory.getInstance(v40);
                    SecretKeyFactory.getInstance(v40) = v492;
                } else {
                    v141 = 0 + 1;
                }
                if (8 == 64) {
                    if (v44 == 0) {
                        break;
                    }
                    super.<init>(v44);
                    if ((SecretKeyFactory.getInstance(v40)) == 0) {
                        break;
                    }
                    v151 = new IvParameterSpec();
                    if (v151 != 0) {
                        if (v151 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v491 == 0) {
                            break;
                        }
                        v491.init(2, SecretKeyFactory.getInstance(v40).generateSecret(v44), v151);
                        v157 = new byte[8];
                        if (v157 != 0) {
                            if (((int)0) >= v157.length) {
                                // goto LABEL_348;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_348;
                            }
                            v438 = (int)(SHIBYTE(0x5C4019D39195BB06));
                            NativeSupport.setByteArrayRegion(v157, (int)0, 1, v438);
                            if (((int)1) >= v157.length) {
                                // goto LABEL_348;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_348;
                            }
                            v437 = (int)(SBYTE6(0x5C4019D39195BB06));
                            NativeSupport.setByteArrayRegion(v157, (int)1, 1, v437);
                            if (((int)2) >= v157.length) {
                                // goto LABEL_348;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_348;
                            }
                            v436 = (int)(SBYTE5(0x5C4019D39195BB06));
                            NativeSupport.setByteArrayRegion(v157, (int)2, 1, v436);
                            v165 = (int)(0x5C4019D39195BB06 >>> 32);
                            v165 = SBYTE4(0x5C4019D39195BB06);
                            if (((int)3) >= v157.length) {
                                // goto LABEL_348;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v157, (int)3, 1, v165);
                            v168 = 0x5C4019D39195BB06 >> 24;
                            v168 = SBYTE3(0x5C4019D39195BB06);
                            if (((int)4) >= v157.length) {
                                // goto LABEL_348;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v157, (int)4, 1, v168);
                            v171 = 0x5C4019D39195BB06 >> 16;
                            v171 = SBYTE2(0x5C4019D39195BB06);
                            if (((int)5) >= v157.length) {
                                // goto LABEL_348;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v157, (int)5, 1, v171);
                            v174 = 0x5C4019D39195BB06 >> 8;
                            v174 = SBYTE1(0x5C4019D39195BB06);
                            if (((int)6) >= v157.length) {
                                // goto LABEL_348;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v157, (int)6, 1, v174);
                            if ((((int)7) >= v157.length) || (((int)7) < 0)) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v157, (int)7, 1, &0x5C4019D39195BB06);
                            if (v39 == 0) {
                                break;
                            }
                            v180 = v39.doFinal(v157);
                            if ((v39.doFinal(v157)) == 0) {
                                break;
                            }
                            v181 = v39.doFinal(v157).length;
                            if (((int)0) >= v181) {
                                // goto LABEL_348;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_348;
                            }
                            v182 = GetPrimitiveArrayCritical(v180, 0);
                            ReleasePrimitiveArrayCritical(v180, v182, 2);
                            if (((int)1) >= v180.length) {
                                // goto LABEL_348;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_348;
                            }
                            v184 = GetPrimitiveArrayCritical(v180, 0);
                            ReleasePrimitiveArrayCritical(v180, v184, 2);
                            if (((int)2) >= v180.length) {
                                // goto LABEL_348;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_348;
                            }
                            v186 = GetPrimitiveArrayCritical(v180, 0);
                            ReleasePrimitiveArrayCritical(v180, v186, 2);
                            if (((int)3) >= v180.length) {
                                // goto LABEL_348;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_348;
                            }
                            v188 = GetPrimitiveArrayCritical(v180, 0);
                            ReleasePrimitiveArrayCritical(v180, v188, 2);
                            if (((int)4) >= v180.length) {
                                // goto LABEL_348;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_348;
                            }
                            v190 = GetPrimitiveArrayCritical(v180, 0);
                            ReleasePrimitiveArrayCritical(v180, v190, 2);
                            if (((int)5) >= v180.length) {
                                // goto LABEL_348;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_348;
                            }
                            v192 = GetPrimitiveArrayCritical(v180, 0);
                            ReleasePrimitiveArrayCritical(v180, v192, 2);
                            if (((int)6) >= v180.length) {
                                // goto LABEL_348;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_348;
                            }
                            v194 = GetPrimitiveArrayCritical(v180, 0);
                            ReleasePrimitiveArrayCritical(v180, v194, 2);
                            if ((((int)7) >= v180.length) || (((int)7) < 0)) {
                                // goto LABEL_348;
                            }
                            v196 = GetPrimitiveArrayCritical(v180, 0);
                            ReleasePrimitiveArrayCritical(v180, v196, 2);
                            if (v141 == 255) {
                            } else {
                                v197 = v141 + 1;
                            }
                            v442 = v197;
                            zD.b = 0x5C4019D39195BB06;
                            v204 = new HashMap();
                            if (v204 != 0) {
                                if (v204 == 0) {
                                    break;
                                }
                                super.<init>(13);
                                zD.f = v204;
                                if (((int)(NativeSupport.raw(1604, v449))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v210 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v449 = v210.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v212 = NewGlobalRef(v449);
                                    v209 = sub_46EF4360ED20(env, 1604, v212);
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
                                v216 = Cipher.getInstance(v209);
                                if (((int)(NativeSupport.raw(1605, v448))) != 0) {
                                } else {
                                    __rdtsc();
                                    v218 = NativeSupport.newString(&4522052);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v448 = v218.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v220 = NewGlobalRef(v448);
                                    v217 = sub_46EF4360ED20(env, 1605, v220);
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
                                v224 = new byte[8];
                                if (v224 == 0) {
                                    // goto LABEL_4;
                                }
                                v416 = __PAIR64__((int)(v441 >>> 32), v443);
                                if ((((int)0) >= v224.length) || (((int)0) < 0)) {
                                    // goto LABEL_348;
                                }
                                NativeSupport.setByteArrayRegion(v224, (int)0, 1, v416);
                                while (1) {
                                    v443 = 1;
                                    v235 = ((long)(v14 << 8)) >> 56;
                                    v416 = (int)(((int)(v235 >>> 32)) >>> 32);
                                    v416 = (byte)v235;
                                    if (v224 == 0) {
                                        // goto LABEL_406;
                                    }
                                    if ((((int)1) >= v224.length) || (((int)1) < 0)) {
                                        // goto LABEL_348;
                                    }
                                    NativeSupport.setByteArrayRegion(v224, (int)1, 1, v416);
                                    if (v442 >= 0xFF) {
                                        v488 = Cipher.getInstance(v209);
                                        v489 = SecretKeyFactory.getInstance(v217);
                                        SecretKeyFactory.getInstance(v217) = v489;
                                    } else {
                                        ++v230;
                                    }
                                    v229 = v443 + 1;
                                    v228 = 8 + 8;
                                    v441 = 0;
                                    if (v228 == 64) {
                                        if (v224 == 0) {
                                            // goto LABEL_406;
                                        }
                                        super.<init>(v224);
                                        if ((SecretKeyFactory.getInstance(v217)) == 0) {
                                            // goto LABEL_406;
                                        }
                                        v246 = new IvParameterSpec();
                                        if (v246 != 0) {
                                            if (v246 == 0) {
                                                // goto LABEL_406;
                                            }
                                            super.<init>(new byte[8]);
                                            if (v488 == 0) {
                                                // goto LABEL_406;
                                            }
                                            v488.init(2, SecretKeyFactory.getInstance(v217).generateSecret(v224), v246);
                                            v251 = new long[2];
                                            if (v251 != 0) {
                                                if (((int)(NativeSupport.raw(1606, v447))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v254 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v447 = v254.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v256 = NewGlobalRef(v447);
                                                    v253 = sub_46EF4360ED20(env, 1606, v256);
                                                }
                                                v453 = sub_46EF4360F510(env, v253);
                                                while (1) {
                                                    v441 = 0;
                                                    v443 = 8;
                                                    if (self.substring == 0) {
                                                        break;
                                                    }
                                                    if (v253 == 0) {
                                                        // goto LABEL_406;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (((int)(NativeSupport.raw(1608, v446))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v266 = NativeSupport.newString(stack);
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v446 = v266.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v268 = NewGlobalRef(v446);
                                                        v265 = sub_46EF4360ED20(env, 1608, v268);
                                                    }
                                                    if (self.getBytes == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if ((v253.substring(0, 8)) == 0) {
                                                        // goto LABEL_406;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v270 = v253.substring(0, 8).getBytes(v265);
                                                    if (v270 == 0) {
                                                        // goto LABEL_406;
                                                    }
                                                    if (((int)0) >= v270.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v272 = GetPrimitiveArrayCritical(v270, 0);
                                                    ReleasePrimitiveArrayCritical(v270, v272, 2);
                                                    if (((int)1) >= v270.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v274 = GetPrimitiveArrayCritical(v270, 0);
                                                    ReleasePrimitiveArrayCritical(v270, v274, 2);
                                                    if (((int)2) >= v270.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v276 = GetPrimitiveArrayCritical(v270, 0);
                                                    ReleasePrimitiveArrayCritical(v270, v276, 2);
                                                    if (((int)3) >= v270.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v278 = GetPrimitiveArrayCritical(v270, 0);
                                                    ReleasePrimitiveArrayCritical(v270, v278, 2);
                                                    if (((int)4) >= v270.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v280 = GetPrimitiveArrayCritical(v270, 0);
                                                    ReleasePrimitiveArrayCritical(v270, v280, 2);
                                                    if (((int)5) >= v270.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v282 = GetPrimitiveArrayCritical(v270, 0);
                                                    ReleasePrimitiveArrayCritical(v270, v282, 2);
                                                    if (((int)6) >= v270.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v284 = GetPrimitiveArrayCritical(v270, 0);
                                                    ReleasePrimitiveArrayCritical(v270, v284, 2);
                                                    if ((((int)7) >= v270.length) || (((int)7) < 0)) {
                                                        // goto LABEL_348;
                                                    }
                                                    v286 = GetPrimitiveArrayCritical(v270, 0);
                                                    ReleasePrimitiveArrayCritical(v270, v286, 2);
                                                    v287 = LOBYTE(*(v286 + ((int)7)));
                                                    v288 = new byte[8];
                                                    if (v288 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v416 = (int)(SHIBYTE(v287));
                                                    if (((int)0) >= v288.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v288, (int)0, 1, v416);
                                                    v416 = (int)(SBYTE6(v287));
                                                    if (((int)1) >= v288.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v288, (int)1, 1, v416);
                                                    v416 = (int)(SBYTE5(v287));
                                                    if (((int)2) >= v288.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v288, (int)2, 1, v416);
                                                    v296 = (int)(v287 >>> 32);
                                                    v296 = SBYTE4(v287);
                                                    if (((int)3) >= v288.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v288, (int)3, 1, v296);
                                                    v299 = v287 >> 24;
                                                    v299 = SBYTE3(v287);
                                                    if (((int)4) >= v288.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v288, (int)4, 1, v299);
                                                    v302 = v287 >> 16;
                                                    v302 = SBYTE2(v287);
                                                    if (((int)5) >= v288.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v288, (int)5, 1, v302);
                                                    v305 = v287 >> 8;
                                                    v305 = SBYTE1(v287);
                                                    if (((int)6) >= v288.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v288, (int)6, 1, v305);
                                                    v416 = (int)(((int)(v287 >>> 32)) >>> 32);
                                                    v416 = (byte)v287;
                                                    if ((((int)7) >= v288.length) || (((int)7) < 0)) {
                                                        // goto LABEL_348;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v288, (int)7, 1, v416);
                                                    if (Cipher.class == 0) {
                                                        break;
                                                    }
                                                    if (self.doFinal == 0) {
                                                        break;
                                                    }
                                                    if (v216 == 0) {
                                                        // goto LABEL_406;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    v311 = v216.doFinal(v288);
                                                    if ((v216.doFinal(v288)) == 0) {
                                                        // goto LABEL_406;
                                                    }
                                                    v312 = v216.doFinal(v288).length;
                                                    if (((int)0) >= v312) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v313 = GetPrimitiveArrayCritical(v311, 0);
                                                    ReleasePrimitiveArrayCritical(v311, v313, 2);
                                                    if (((int)1) >= v311.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v315 = GetPrimitiveArrayCritical(v311, 0);
                                                    ReleasePrimitiveArrayCritical(v311, v315, 2);
                                                    if (((int)2) >= v311.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v317 = GetPrimitiveArrayCritical(v311, 0);
                                                    ReleasePrimitiveArrayCritical(v311, v317, 2);
                                                    if (((int)3) >= v311.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v319 = GetPrimitiveArrayCritical(v311, 0);
                                                    ReleasePrimitiveArrayCritical(v311, v319, 2);
                                                    if (((int)4) >= v311.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v321 = GetPrimitiveArrayCritical(v311, 0);
                                                    ReleasePrimitiveArrayCritical(v311, v321, 2);
                                                    if (((int)5) >= v311.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v323 = GetPrimitiveArrayCritical(v311, 0);
                                                    ReleasePrimitiveArrayCritical(v311, v323, 2);
                                                    if (((int)6) >= v311.length) {
                                                        // goto LABEL_348;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_348;
                                                    }
                                                    v325 = GetPrimitiveArrayCritical(v311, 0);
                                                    ReleasePrimitiveArrayCritical(v311, v325, 2);
                                                    if ((((int)7) >= v311.length) || (((int)7) < 0)) {
                                                        // goto LABEL_348;
                                                    }
                                                    v327 = GetPrimitiveArrayCritical(v311, 0);
                                                    ReleasePrimitiveArrayCritical(v311, v327, 2);
                                                    if (v441 < 0xFF) {
                                                        v335 = v441 + 1;
        }
                                                    if (v251 == 0) {
                                                        // goto LABEL_406;
                                                    }
                                                    if ((((int)v441) >= v251.length) || (((int)v441) < 0)) {
                                                        // goto LABEL_348;
                                                    }
                                                    v468 = LOBYTE(*(v286 + ((int)7)));
                                                    SetLongArrayRegion(v251, (int)v441, 1, v468);
                                                    if (((int)v443) >= v453) {
                                                        zD.c = v251;
                                                        v349 = new ConcurrentHashMap();
                                                        if (v349 != 0) {
                                                            if (v349 == 0) {
                                                                // goto LABEL_406;
                                                            }
                                                            super.<init>();
                                                            zD.e = v349;
                                                            if (((int)(NativeSupport.raw(1611, v419))) == 0) {
                                                                if (Object.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (lookup == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v355 = Object.lookup();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                // goto LABEL_4;
                                                                if (Class.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v357 = new Class[3];
                                                                if (MethodHandles.Lookup.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v357[0] = MethodHandles.Lookup.class;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v357[1] = String.class;
                                                                if (MethodType.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v357[2] = MethodType.class;
                                                                if (MethodType.methodType == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v364 = MethodType.methodType();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (MethodHandles.Lookup.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.findStatic == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v355.findStatic();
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
                                                                v372 = new Class[2];
                                                                if (Integer.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (Integer.TYPE == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v372[0] = Integer.TYPE;
                                                                if (Long.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (Long.TYPE == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v372[1] = Long.TYPE;
                                                                if (MethodType.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v382 = MethodType.methodType();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (Object.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v384 = new Object[3];
                                                                v384[0] = v355;
                                                                v384[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                                                                v384[2] = v382;
                                                                if (InternalUtil.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v419 = InternalUtil.invokeMethodHandle();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (InternalUtil.spreadOf == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v419 = InternalUtil.spreadOf();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v390 = NewGlobalRef(v419);
                                                                v419 = sub_46EF4360ED20(env, 1611, v390);
                                                            }
                                                            v392 = new Object[2];
                                                            v396 = Integer.valueOf();
                                                            v392[0] = v396;
                                                            v400 = Long.valueOf();
                                                            v392[1] = v400;
                                                            v404 = InternalUtil.invokeSpread();
                                                            zD.K = v404.longValue();
                                                        }
                                                        // goto LABEL_4;
                                                    }
                                                    if (0 == 255) {
                                                    } else {
                                                        v339 = 0 + 1;
                                                    }
                                                    v340 = v443 + 8;
                                                    v261 = v441 + 1;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                }
                                            }
                                        }
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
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
