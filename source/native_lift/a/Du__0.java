package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Du
public class Du {

    private mO d; // La/mO;
    private mM r; // La/mM;
    private DO v; // La/DO;
    private static String D; // Ljava/lang/String;
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] c; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public Du(mM arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef381e9920  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture r() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v29;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v45;
            long v48;
            long v51;
            long v59;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v85;
            long v92;
            long v97;
            long v106;
            long v108;
            long v114;
            long v122;
            long v128;
            long v129;
            long v133;
            long v136;
            long v139;
            long v141;
            long v148;
            long v150;
            long v157;
            long v162;
            long v165;
            long v167;
            long v173;
            long v174;
            long v176;
            long v182;
            long v183;
            long v188;
            long v189;
            long v191;
            long v193;
            long v195;
            long v198;
            long v202;
            long v210;
            long v216;
            long v219;
            long v221;
            long v227;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            Object[] v239 = new Object[4];
            long v240;
            Object[] v241 = new Object[2];

        v8 = Du.a ^ 0xFDC0CA1294C;
        if (((int)(NativeSupport.raw(85055, v234))) == 0) {
            v48 = Object.lookup();
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            return null;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v48;
            v75[1] = "\u00f8";
            v75[2] = v73;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 85055, v81);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v235 = 2;
        if (CompletableFuture.class == 0) {
            // goto LABEL_24;
        }
        v22 = new CompletableFuture[(int)v235];
        if (v22 == 0) {
            // goto LABEL_24;
        }
        v237 = 0;
        if (Object.class == 0) {
            // goto LABEL_24;
        }
        // goto LABEL_24;
        if (Long.class == 0) {
            // goto LABEL_24;
        }
        if (Long.class == 0) {
            // goto LABEL_24;
        }
        v27 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_206;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v28 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] Du.a ^ 0x7208BAA5D8AB[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (Du.class == 0) {
            // goto LABEL_24;
        }
        if (self.X == 0) {
            // goto LABEL_24;
        }
        if (self == 0) {
            // goto LABEL_127;
        }
        v238 = self.X(Du.a ^ 0x7208BAA5D8AB);
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v22[(int)v237] = v238;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v237 = 1;
        if (Object.class == 0) {
            // goto LABEL_24;
        }
        // goto LABEL_24;
        if (self.Y == 0) {
            // goto LABEL_24;
        }
        if (self != 0) {
            v238 = self.Y(new Object[(int)0]);
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v22[(int)v237] = v238;
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (CompletableFuture.class == 0) {
                // goto LABEL_24;
            }
            if (CompletableFuture.class == 0) {
                // goto LABEL_24;
            }
            v27 = env;
            if (CompletableFuture.allOf == 0) {
                // goto LABEL_206;
            }
            v235 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.allOf, v22);
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (((int)(NativeSupport.raw(85061, v234))) != 0) {
                // label LABEL_112:
                v27 = env;
                if (Object.class == 0) {
                    // goto LABEL_206;
                }
                v122 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_24;
                }
                if (Long.class == 0) {
                    // goto LABEL_24;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_24;
                }
                v128 = Long.valueOf();
                v122[0] = v128;
                if (NativeSupport.hasException()) {
                    // goto LABEL_24;
                }
                v129 = Long.valueOf();
                v122[1] = v129;
                if (NativeSupport.hasException()) {
                    // goto LABEL_24;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_24;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_24;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_24;
                }
                v133 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_24;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_24;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_24;
                }
                v236 = (int)(v133.booleanValue());
                if (NativeSupport.hasException()) {
                    // goto LABEL_24;
                }
                if (((int)v236) != 0) {
                    return null;
                }
                if (((int)(NativeSupport.raw(85062, stack))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v189 = NativeSupport.newString(&0x7800380039004C);
                    if (String.class == 0) {
                        // goto LABEL_24;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_24;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_24;
                    }
                    v191 = NewGlobalRef(v189.intern());
                    v174 = sub_46EF4360ED20(a1, 85062, v191);
                }
                if (((int)(NativeSupport.raw(85063, v234))) != 0) {
                    // goto LABEL_162;
                }
                if (Object.class == 0) {
                    // goto LABEL_24;
                }
                if (lookup == 0) {
                    // goto LABEL_24;
                }
                v193 = Object.lookup();
                // goto LABEL_24;
                v27 = env;
                if (Class.class == 0) {
                    // goto LABEL_206;
                }
                v195 = NativeSupport.raw(a1, 3, Class.class, 0);
                v27 = env;
                // label LABEL_206:
                v29 = NativeSupport.raw(a1);
                // goto LABEL_25;
                NativeSupport.raw(a1, v195, 2, v198);
                if (methodType == 0) {
                    // goto LABEL_24;
                }
                v202 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_24;
                }
                // goto LABEL_24;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_24;
                }
                v150 = env;
                NativeSupport.raw(a1, aBxes);
                v240 = v193.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_24;
                }
                if (Void.class == 0) {
                    // goto LABEL_24;
                }
                v136 = env;
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v27 = env;
                if (Class.class == 0) {
                    // goto LABEL_206;
                }
                v210 = NativeSupport.raw(a1, 3, Class.class, 0);
                v27 = env;
                if (Object.class == 0) {
                    // goto LABEL_206;
                }
                NativeSupport.raw(a1, v210, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_24;
                }
                v136 = env;
                v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v210[1] = v216;
                v210[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_24;
                }
                v219 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_24;
                }
                v27 = env;
                v221 = NativeSupport.raw(a1, 3, Object.class, 0, v210, v202);
                v221[0] = v193;
                v221[1] = "\u00f8";
                v221[2] = v219;
                if (InternalUtil.class == 0) {
                    // goto LABEL_24;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_24;
                }
                v234 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_24;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_24;
                }
                v234 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_24;
                }
                v227 = NewGlobalRef(v234);
                v234 = sub_46EF4360ED20(a1, 85063, v227);
                // label LABEL_162:
                v27 = env;
                v176 = NativeSupport.raw(a1, 3, Object.class, 0);
                v176[0] = v174;
                v182 = Long.valueOf();
                v176[1] = v182;
                v183 = Long.valueOf();
                v176[2] = v183;
                InternalUtil.invokeSpread();
                v188 = env;
                if (NativeSupport.hasException()) {
                    v29 = NativeSupport.raw(a1);
                    // goto LABEL_25;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return null;
                }
                // label LABEL_24:
                v29 = NativeSupport.exceptionOccurred();
                // goto LABEL_25;
                // goto LABEL_206;
                // goto LABEL_206;
                // goto LABEL_207;
                // label LABEL_208:
                v29 = NativeSupport.raw(a1);
                // label LABEL_25:
                v32 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v29, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(85064, v234))) == 0) {
                            v83 = Object.lookup();
                            return null;
                            v85 = new Class[3];
                            v85[0] = MethodHandles.Lookup.class;
                            v85[1] = String.class;
                            v85[2] = MethodType.class;
                            v92 = MethodType.methodType();
                            return null;
                            v83.findStatic();
                            return null;
                            v97 = new Class[3];
                            v97[0] = Object.class;
                            v97[1] = Long.TYPE;
                            v97[2] = Long.TYPE;
                            v106 = MethodType.methodType();
                            v108 = new Object[3];
                            v108[0] = v83;
                            v108[1] = "\u00f8";
                            v108[2] = v106;
                            v234 = InternalUtil.invokeMethodHandle();
                            v234 = InternalUtil.spreadOf();
                            v114 = NewGlobalRef(v234);
                            v234 = sub_46EF4360ED20(a1, 85064, v114);
                        }
                        v34 = new Object[3];
                        v34[0] = v29;
                        v39 = Long.valueOf();
                        v34[1] = v39;
                        v40 = Long.valueOf();
                        v34[2] = v40;
                        v44 = InternalUtil.invokeSpread();
                        if (v44 == 0) {
                            return null;
                        }
                        v45 = env;
                        // label LABEL_67:
                        NativeSupport.raw(a1);
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v45 = env;
                // goto LABEL_67;
            }
            if (Object.class == 0) {
                // goto LABEL_24;
            }
            if (lookup == 0) {
                // goto LABEL_24;
            }
            v139 = Object.lookup();
            // goto LABEL_24;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_206;
            }
            v141 = NativeSupport.raw(a1, 3, Class.class, 0);
            v27 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_206;
            }
            NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
            v27 = env;
            if (String.class == 0) {
                // goto LABEL_206;
            }
            NativeSupport.raw(a1, v141, 1, String.class);
            v27 = env;
            if (MethodType.class == 0) {
                // goto LABEL_206;
            }
            NativeSupport.raw(a1, v141, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_24;
            }
            v148 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            // goto LABEL_24;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_24;
            }
            v150 = env;
            if (self.findStatic == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, aBxes);
            v139.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (Boolean.class == 0) {
                // goto LABEL_24;
            }
            v136 = env;
            v240 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_206;
            }
            v157 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_24;
            }
            v136 = env;
            v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v157[0] = v162;
            v157[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_24;
            }
            v165 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v27 = env;
            if (Object.class == 0) {
                // goto LABEL_206;
            }
            v167 = NativeSupport.raw(a1, 3, Object.class, 0, v157, v148);
            v167[0] = v139;
            v167[1] = "\u00f8";
            v167[2] = v165;
            if (InternalUtil.class == 0) {
                // goto LABEL_24;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_24;
            }
            v234 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_24;
            }
            v234 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v173 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 85061, v173);
            // goto LABEL_112;
        } else {
            // label LABEL_127:
            v136 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_24;
        }
        // label LABEL_207:
        v29 = NativeSupport.raw(a1);
        // goto LABEL_25;
    }

    // native EA: 0x46ef381ec5c0  (([Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    private CompletableFuture X(Object[] arg0) {
            byte v8;
            long v30;
            long v31;

        if (arg0 == 0) {
            // goto LABEL_29;
        }
        if (arg0.length <= 0) {
            // goto LABEL_32;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_32:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_29;
        }
        v31 = arg0[0].longValue();
        if (self == 0) {
        }
        if (self.r == 0) {
            // label LABEL_29:
            // goto LABEL_32;
        }
        v30 = self.r.I();
        v31 = ol.B(&Du.b);
        if (v30 != 0) {
            v30 = v30.exceptionally(v31);
            return null;
        }
        // goto LABEL_29;
    }

    // native EA: 0x46ef381ecb20  (([Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    private CompletableFuture Y(Object[] arg0) {
            long v7;
            long v12;
            long v17;
            long v21;
            long v37;
            long v39;
            long v40;
            long v42;
            long v45;
            long v48;
            long v56;
            long v59;
            long v63;
            long v69;
            long v70;
            long v72;
            long v75;
            long v76;
            long v77;
            long v78;
            long v81;

        if (self.r == 0) {
            // label LABEL_22:
            return null;
        }
        v7 = self.r.J();
        if (((int)(NativeSupport.raw(85065, v77))) == 0) {
            v17 = Object.lookup();
            v21 = new Class[1];
            v21[0] = Object.class;
            v81 = MethodType.methodType();
            v76 = new Class[1];
            v37 = env;
            NativeSupport.raw(a1, v76, 0);
            v70 = (int)(((int)(v76 >>> 32)) >>> 32);
            v39 = MethodType.methodType();
            v70 = 6;
            v40 = MethodHandleNatives.linkMethodHandleConstant();
            v42 = new Class[1];
            v42[0] = Throwable.class;
            v76 = MethodType.methodType();
            return null;
            v45 = new Class[6];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v45[3] = MethodType.class;
            v45[4] = MethodHandle.class;
            v45[5] = MethodType.class;
            v56 = MethodType.methodType();
            return null;
            v75 = v17.findStatic();
            return null;
            v72 = new Class[0];
            v59 = MethodType.methodType();
            v63 = new Object[6];
            v63[0] = v17;
            v63[1] = "apply";
            v63[2] = v59;
            v63[3] = v81;
            v63[4] = v40;
            v63[5] = v76;
            v77 = InternalUtil.invokeMethodHandle();
            v77 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(a1, 85065, v69);
        }
        new Object[0];
        v12 = InternalUtil.invokeSpread();
        if (v7 != 0) {
            v78 = v7.exceptionally(v12);
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef381ed880  (()V)
    // lift confidence: medium
    public void K() {
            long v12;
            long v17;
            long v21;
            long v37;
            long v39;
            long v40;
            long v42;
            long v45;
            long v48;
            long v56;
            long v59;
            long v63;
            long v69;
            long v70;
            long v72;
            long v76;
            long v77;
            long v78;
            long v79;
            long v82;

        if (self.r == 0) {
            // label LABEL_25:
            return;
        }
        v79 = self.r.c(Qo.K());
        if (((int)(NativeSupport.raw(85066, v78))) == 0) {
            v17 = Object.lookup();
            v21 = new Class[1];
            v21[0] = Object.class;
            v82 = MethodType.methodType();
            v77 = new Class[1];
            v37 = env;
            NativeSupport.raw(a1, v77, 0);
            v70 = (int)(((int)(v77 >>> 32)) >>> 32);
            v39 = MethodType.methodType();
            v70 = 6;
            v40 = MethodHandleNatives.linkMethodHandleConstant();
            v42 = new Class[1];
            v42[0] = Throwable.class;
            v77 = MethodType.methodType();
            return;
            v45 = new Class[6];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v45[3] = MethodType.class;
            v45[4] = MethodHandle.class;
            v45[5] = MethodType.class;
            v56 = MethodType.methodType();
            return;
            v76 = v17.findStatic();
            return;
            v72 = new Class[0];
            v59 = MethodType.methodType();
            v63 = new Object[6];
            v63[0] = v17;
            v63[1] = "apply";
            v63[2] = v59;
            v63[3] = v82;
            v63[4] = v40;
            v63[5] = v77;
            v78 = InternalUtil.invokeMethodHandle();
            v78 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(a1, 85066, v69);
        }
        new Object[0];
        v12 = InternalUtil.invokeSpread();
        if (v79 != 0) {
            v79 = v79.exceptionally(v12);
            return;
        }
        // goto LABEL_25;
    }

    // native EA: 0x46ef381ee630  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void D(Object[] arg0) {
            byte v8;
            long v19;
            long v23;
            long v28;
            long v29;
            long v33;
            long v44;
            long v46;
            long v53;
            long v57;
            long v65;
            long v67;
            long v73;
            long v75;
            long v80;
            long v81;
            long v85;
            int v88;
            long v104;
            long v106;
            long v109;
            long v114;
            long v128;
            long v130;
            long v136;
            long v143;
            long v144;
            long v145;
            long v147;
            long v150;
            long v155;

        if (arg0 == 0) {
            // goto LABEL_104;
        }
        if (arg0.length <= 0) {
            // label LABEL_105:
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_107:
            // label LABEL_108:
            // goto LABEL_110;
        }
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (self.longValue == 0) {
            // goto LABEL_110;
        }
        if (arg0[0] == 0) {
            // goto LABEL_104;
        }
        v145 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (arg0 == 0) {
            // label LABEL_104:
            // goto LABEL_108;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_105;
        }
        if (Dy.class == 0) {
            // goto LABEL_110;
        }
        if ((arg0[1] instanceof Dy) == 0) {
            // label LABEL_113:
            // goto LABEL_107;
        }
        if (Du.class == 0) {
            // goto LABEL_110;
        }
        if (Du.a == 0) {
            // goto LABEL_110;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v19 = Du.a ^ v145;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_110;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
        }
        if (self.d == 0) {
            // goto LABEL_110;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (mO.class == 0) {
            // goto LABEL_110;
        }
        if (self.S == 0) {
            // goto LABEL_110;
        }
        if (self.d == 0) {
            // goto LABEL_104;
        }
        self.d.S(arg0[1]);
        if (((int)(NativeSupport.raw(85067, v143))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            if (lookup == 0) {
                // goto LABEL_110;
            }
            v104 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (Class.class == 0) {
                // goto LABEL_110;
            }
            v106 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            v109 = env;
            NativeSupport.raw(a1, v106, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_110;
            }
            v106[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v106[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_110;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (Du.class == 0) {
                // goto LABEL_110;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            if (self.findStatic == 0) {
                // goto LABEL_110;
            }
            v147 = v104.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (Class.class == 0) {
                // goto LABEL_110;
            }
            v150 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_110;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_110;
            }
            v150[0] = Long.TYPE;
            v150[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v128 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            v130 = new Object[3];
            v130[0] = v104;
            v130[1] = "\u00f8";
            v130[2] = v128;
            if (InternalUtil.class == 0) {
                // goto LABEL_110;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_110;
            }
            v143 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_110;
            }
            v143 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v136 = NewGlobalRef(v143);
            v143 = sub_46EF4360ED20(a1, 85067, v136);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (arg0[1] != 0) {
            v145 = arg0[1].gB();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (List.class == 0) {
                // goto LABEL_110;
            }
            if (self.iterator == 0) {
                // goto LABEL_110;
            }
            if (v145 != 0) {
                v145 = v145.iterator();
                do {
                    v150 = 0;
                    if (self.hasNext == 0) {
                        break;
                    }
                    if (v145 == 0) {
                        // goto LABEL_104;
                    }
                    v144 = (int)(v145.hasNext());
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (((int)v144) == 0) {
                        break;
                    }
                    if (self.next == 0) {
                        break;
                    }
                    if (v145 == 0) {
                        // goto LABEL_104;
                    }
                    v144 = v145.next();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (DE.class == 0) {
                        break;
                    }
                    if ((v144 instanceof DE) == 0) {
                        // goto LABEL_113;
                    }
                    if (((int)(NativeSupport.raw(85068, v143))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_110;
                        }
                        if (lookup == 0) {
                            // goto LABEL_110;
                        }
                        v44 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        // goto LABEL_110;
                        if (Class.class == 0) {
                            // goto LABEL_110;
                        }
                        v46 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_110;
                        }
                        v46[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_110;
                        }
                        v46[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_110;
                        }
                        v46[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_110;
                        }
                        v53 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        // goto LABEL_110;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_110;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_110;
                        }
                        v155 = v44.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        // goto LABEL_110;
                        if (Class.class == 0) {
                            // goto LABEL_110;
                        }
                        v57 = new Class[2];
                        if (Long.class == 0) {
                            // goto LABEL_110;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_110;
                        }
                        v57[0] = Long.TYPE;
                        v57[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_110;
                        }
                        v65 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_110;
                        }
                        v67 = new Object[3];
                        v67[0] = v44;
                        v67[1] = "\u00f8";
                        v67[2] = v65;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_110;
                        }
                        v143 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_110;
                        }
                        v143 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_110;
                        }
                        v73 = NewGlobalRef(v143);
                        v143 = sub_46EF4360ED20(a1, 85068, v73);
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v75 = new Object[2];
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.valueOf == 0) {
                        break;
                    }
                    v80 = Long.valueOf();
                    v75[0] = v80;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v81 = Long.valueOf();
                    v75[1] = v81;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        break;
                    }
                    v85 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (DE.class == 0) {
                        break;
                    }
                    if (self.m == 0) {
                        break;
                    }
                    if (v144 == 0) {
                        // goto LABEL_104;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (C2.class == 0) {
                        break;
                    }
                    if (self.e == 0) {
                        break;
                    }
                    if (v85 == 0) {
                        // goto LABEL_104;
                    }
                    v145 = v85.e(v144.m());
                    if ((NativeSupport.hasException()) || (v33 != 0)) {
                        break;
                    }
                    if (((int)v150) >= 0xFF) {
                    } else {
                        v88 = v150 + 1;
                    }
                } while (Iterator.class != 0);
                // goto LABEL_110;
            }
        }
        // goto LABEL_104;
        // label LABEL_110:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef381f00b0  ((La/zH;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture I(zH arg0) {
            long v16;

        if (arg0 == 0) {
            // goto LABEL_19;
        }
        if (self.r != 0) {
            v16 = self.r.p(arg0.Z());
            v16 = ol.E(v16);
        } else {
            // label LABEL_19:
        }
            return v16 = ol.E(v16);
    }

    // native EA: 0x46ef381f03a0  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture U(int[] arg0) {
            long v19;

        if (self.r == 0) {
            // label LABEL_22:
            return null;
        }
        v19 = self.r.t(arg0);
        if (v19 != 0) {
            v19 = v19.exceptionally(ol.y(Boolean.valueOf(0)));
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef381f0740  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    public CompletableFuture t(String arg0) {
            long v10;

        if (self != 0) {
            v10 = self.x(Pb.T(arg0));
        }
            return v10 = self.x(Pb.T(arg0));
    }

    // native EA: 0x46ef381f08c0  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    public CompletableFuture x(int[] arg0) {
            long v15;

        if (self.r != 0) {
            v15 = self.r.T(arg0);
            v15 = ol.G(v15);
        }
            return v15 = ol.G(v15);
    }

    // native EA: 0x46ef381f0b30  (([ILa/zH;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture A(int[] arg0, zH arg1) {
            long v18;

        if (arg1 == 0) {
            // goto LABEL_19;
        }
        if (self.r != 0) {
            v18 = self.r.D(arg0, arg1.Z());
            v18 = ol.E(v18);
        } else {
            // label LABEL_19:
        }
            return v18 = ol.E(v18);
    }

    // native EA: 0x46ef381f0e30  ((La/DE;Ljava/util/List;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture F(DE arg0, List arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v28;
            long v30;
            long v32;
            long v33;
            long v39;
            long v40;
            long v44;
            long v46;
            long v49;
            long v57;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v81;
            long v85;
            long v86;
            long v103;
            long v110;
            long v112;
            long v117;
            long v118;
            long v123;
            long v125;
            long v129;
            long v130;
            long v134;
            long v139;
            long v140;
            long v144;
            long v145;
            long v148;
            long v150;
            long v157;
            long v162;
            long v171;
            long v173;
            long v179;
            long v182;
            long v184;
            long v188;
            long v192;
            long v194;
            long v201;
            long v206;
            long v215;
            long v217;
            long v224;
            long v226;
            long v232;
            long v237;
            long v242;
            long v243;
            long v245;
            long v248;

        v11 = Du.a ^ 0x229D373595B9;
        if (((int)(NativeSupport.raw(85069, v242))) == 0) {
            v46 = Object.lookup();
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v248 = v46.findStatic();
            return null;
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v46;
            v72[1] = "\u00f8";
            v72[2] = v70;
            v242 = InternalUtil.invokeMethodHandle();
            v242 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v242);
            v242 = sub_46EF4360ED20(a1, 85069, v78);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v28 = NativeSupport.exceptionOccurred();
        v30 = env;
        if (Pl.class == 0) {
            // goto LABEL_206;
        }
        if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
            // goto LABEL_207;
        }
        if (((int)(NativeSupport.raw(85070, v242))) != 0) {
            // label LABEL_22:
            v32 = env;
            v33 = NativeSupport.raw(a1, 3, Object.class, 0, v13);
            v33[0] = v28;
            if (Long.class == 0) {
                // goto LABEL_64;
            }
            if (Long.class == 0) {
                // goto LABEL_64;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_64;
            }
            v39 = Long.valueOf();
            v33[1] = v39;
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            v40 = Long.valueOf();
            v33[2] = v40;
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_64;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_64;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_64;
            }
            v44 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (v44 != 0) {
                Throw();
                // label LABEL_64:
                v81 = NativeSupport.exceptionOccurred();
                // goto LABEL_114;
            }
            v224 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_64;
            v81 = NativeSupport.raw(a1);
            // label LABEL_114:
            v30 = env;
            if ((NativeSupport.raw(a1, v81, Pl.class)) != 0) {
                // label LABEL_117:
                if (((int)(NativeSupport.raw(85071, v242))) != 0) {
                    // label LABEL_118:
                    v134 = new Object[3];
                    v134[0] = v81;
                    v139 = Long.valueOf();
                    v134[1] = v139;
                    v140 = Long.valueOf();
                    v134[2] = v140;
                    v144 = InternalUtil.invokeSpread();
                    if (v144 != 0) {
                        v145 = env;
                        // label LABEL_208:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_170:
                    return null;
                }
                v148 = Object.lookup();
                return null;
                v150 = new Class[3];
                v150[0] = MethodHandles.Lookup.class;
                v150[1] = String.class;
                v150[2] = MethodType.class;
                v157 = MethodType.methodType();
                return null;
                v148.findStatic();
                return null;
                v162 = new Class[3];
                v162[0] = Object.class;
                v162[1] = Long.TYPE;
                v162[2] = Long.TYPE;
                v171 = MethodType.methodType();
                v173 = new Object[3];
                v173[0] = v148;
                v173[1] = "\u00f8";
                v173[2] = v171;
                v242 = InternalUtil.invokeMethodHandle();
                v242 = InternalUtil.spreadOf();
                v179 = NewGlobalRef(v242);
                // label LABEL_157:
                v242 = sub_46EF4360ED20(a1, 85071, v179);
                // goto LABEL_118;
            }
            // label LABEL_207:
            v145 = env;
            // goto LABEL_208;
            // goto LABEL_206;
            // label LABEL_113:
            v81 = NativeSupport.raw(a1);
            // goto LABEL_114;
        }
        if (Object.class == 0) {
            // goto LABEL_64;
        }
        if (lookup == 0) {
            // goto LABEL_64;
        }
        v80 = Object.lookup();
        // goto LABEL_64;
        v32 = env;
        if (Class.class == 0) {
            // goto LABEL_113;
        }
        v103 = NativeSupport.raw(a1, 3, Class.class, 0);
        v32 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_113;
        }
        NativeSupport.raw(a1, v103, 0, MethodHandles.Lookup.class);
        v32 = env;
        if (String.class == 0) {
            // goto LABEL_113;
        }
        NativeSupport.raw(a1, v103, 1, String.class);
        v32 = env;
        if (MethodType.class == 0) {
            // goto LABEL_113;
        }
        NativeSupport.raw(a1, v103, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_64;
        }
        v110 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        // goto LABEL_64;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_64;
        }
        v112 = env;
        if (self.findStatic == 0) {
            v81 = NativeSupport.raw(a1);
            // goto LABEL_114;
        }
        v237 = NativeSupport.raw(a1, aBxes);
        v80.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_207;
        }
        v117 = env;
        v118 = NativeSupport.raw(a1, 3, Class.class, 0, v237, v110, MethodHandles.Lookup.class, v242);
        v117 = env;
        NativeSupport.raw(a1, v118, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        v123 = env;
        if (Long.TYPE == 0) {
            v130 = NativeSupport.raw(a1);
            // goto LABEL_224;
        }
        v125 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v118[1] = v125;
        v118[2] = Long.TYPE;
        // label LABEL_112:
        // label LABEL_224:
        if ((v130 instanceof Pl) == 0) {
            v145 = env;
            // goto LABEL_208;
        }
        // goto LABEL_117;
        v117 = env;
        v226 = NativeSupport.raw(a1, 3, Object.class, 0, v118);
        v226[0] = v80;
        v226[1] = "\u00f8";
        v226[2] = v129;
        v242 = InternalUtil.invokeMethodHandle();
        v242 = InternalUtil.spreadOf();
        v232 = NewGlobalRef(v242);
        v242 = sub_46EF4360ED20(a1, 85070, v232);
        // goto LABEL_22;
        // goto LABEL_112;
        v130 = NativeSupport.raw(a1);
        // goto LABEL_224;
        if (v23 == 0) {
            // goto LABEL_80;
            if (arg0 == 0) {
                // goto LABEL_170;
            }
            a4 = arg0.R();
        }
        if (a4 == 0) {
            v182 = new ArrayList();
            if (v182 == 0) {
                return null;
            }
            if (v182 == 0) {
                // goto LABEL_170;
            }
            super.<init>();
            // label LABEL_80:
            return null;
            v245 = 2;
            if (v182 != 0) {
                v182[0] = /*value unresolved*/ null;
                if (v11 != 0) {
                    v11[0] = /*value unresolved*/ null;
                    if (0x4A071D1D2ACBAD40 != 0) {
                        0x4A071D1D2ACBAD40[0] = /*value unresolved*/ null;
                        if (v130 != 0) {
                            v243 = v130.I(Du.O(0x4A071D1D2ACBAD40));
                            return null;
                        }
                    }
                }
            }
            // goto LABEL_170;
        }
        v85 = env;
        if (ArrayList.class == 0) {
            v184 = NativeSupport.raw(a1);
            // goto LABEL_175;
        }
        v86 = NativeSupport.raw(a1, ArrayList.class);
        if (v86 == 0) {
            // goto LABEL_174;
        }
        if (DE.class == 0) {
            // goto LABEL_174;
        }
        if (self.R == 0) {
            // goto LABEL_174;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_174;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_174;
        }
        if (self. >= init>) {
            // goto LABEL_174;
        }
        if (v86 != 0) {
            super.<init>(arg0.R());
            // goto LABEL_80;
            // goto LABEL_174;
        }
        v188 = env;
        if (NullPointerException.class == 0) {
            v184 = NativeSupport.raw(a1);
            // label LABEL_175:
            v30 = env;
            if ((NativeSupport.raw(a1, v184, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(85072, v242))) != 0) {
                    // goto LABEL_118;
                }
                v192 = Object.lookup();
                return null;
                v194 = new Class[3];
                v194[0] = MethodHandles.Lookup.class;
                v194[1] = String.class;
                v194[2] = MethodType.class;
                v201 = MethodType.methodType();
                return null;
                v192.findStatic();
                return null;
                v206 = new Class[3];
                v206[0] = Object.class;
                v206[1] = Long.TYPE;
                v206[2] = Long.TYPE;
                v215 = MethodType.methodType();
                v217 = new Object[3];
                v217[0] = v192;
                v217[1] = "\u00f8";
                v217[2] = v215;
                v242 = InternalUtil.invokeMethodHandle();
                v242 = InternalUtil.spreadOf();
                v179 = NewGlobalRef(v242);
                // goto LABEL_157;
            }
            // goto LABEL_207;
            // label LABEL_206:
            NativeSupport.raw(a1);
            // goto LABEL_207;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_174:
        v184 = NativeSupport.exceptionOccurred();
        // goto LABEL_175;
    }

    // native EA: 0x46ef381f3850  ((La/DE;Ljava/util/List;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture l(DE arg0, List arg1) {
            long v11;
            long v20;
            long v21;
            long v23;

        if (arg0 == 0) {
            // goto LABEL_21;
        }
        v21 = arg0.I();
        return null;
        v23 = 2;
        if (arg1 == 0) {
            // goto LABEL_21;
        }
        arg1[0] = /*value unresolved*/ null;
        v11 = arg0.m();
        if ((arg0.m()) == 0) {
            // goto LABEL_21;
        }
        v11[0] = /*value unresolved*/ null;
        arg0[0] = /*value unresolved*/ null;
        v20 = self.A(v21);
        // goto LABEL_21;
    }

    // native EA: 0x46ef381f3c10  (([Ljava/lang/Object;)La/zH;)
    // lift confidence: low
    private static zH O(Object[] arg0) {
            byte v7;
            long v11;
            byte v17;
            byte v54;
            long v61;
            long v62;

        if (arg0 == 0) {
            // goto LABEL_159;
        }
        if (arg0.length <= 0) {
            // goto LABEL_160;
        }
        v7 = arg0[0] instanceof DE;
        if (v7 == 0) {
            // goto LABEL_162;
        }
        v11 = new zH();
        if (v11 != 0) {
            if (v11 == 0) {
                // goto LABEL_159;
            }
            super.<init>();
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = arg0[0].m();
            if (v11 == 0) {
                // goto LABEL_159;
            }
            v61 = v11.K(v62);
            if ((1 >= arg0.length) || (1 < 0)) {
                // goto LABEL_160;
            }
            v17 = arg0[1] instanceof String;
            if (v17 == 0) {
                // label LABEL_161:
                // label LABEL_162:
                // label LABEL_163:
                return null;
            }
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.F(arg0[1]);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = arg0[0].n();
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.z(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = arg0[0].u();
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.B(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = arg0[0].Y();
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.f(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = arg0[0].F();
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.T(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = arg0[0].N();
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.X(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = (int)(arg0[0].o());
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.v(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = (int)(arg0[0].F());
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.z(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = (int)(arg0[0].j());
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.E(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = arg0[0].B();
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.L(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = (int)(arg0[0].n());
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.m(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = (int)(arg0[0].U());
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.H(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = arg0[0].h();
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.d(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = arg0[0].J();
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.I(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = arg0[0].i();
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.k(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = arg0[0].c();
            if (v61 == 0) {
                // goto LABEL_159;
            }
            v61 = v61.n(v62);
            if (arg0[0] == 0) {
                // goto LABEL_159;
            }
            v62 = arg0[0].m();
            if (v61 != 0) {
                v61 = v61.V(v62);
                if ((2 < arg0.length) && (2 >= 0)) {
                    v54 = arg0[2] instanceof List;
                    if (v54 != 0) {
                        if (v61 != 0) {
                            v61 = v61.q(arg0[2]);
                            return null;
                        }
                        // goto LABEL_159;
                    }
                    // goto LABEL_161;
                }
                // label LABEL_160:
                // goto LABEL_163;
            }
            // label LABEL_159:
            // goto LABEL_163;
        }
    }

    // native EA: 0x46ef381f5430  ((La/DE;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture M(DE arg0) {
            long v10;
            long v15;
            long v19;
            long v23;
            long v35;
            long v36;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v52;
            long v56;
            long v58;
            long v65;
            long v70;
            long v79;
            long v81;
            long v87;
            long v93;
            long v97;
            long v110;
            long v113;
            long v118;
            long v119;
            long v124;
            long v125;
            long v127;
            long v130;
            long v138;
            long v142;
            long v146;
            long v151;
            long v157;
            long v159;
            long v165;
            long v166;
            long v167;
            long v168;
            long v170;
            long v173;

        v10 = Du.a ^ 0x5318E784CC60;
        v167 = Du.a ^ 0x5318E784CC60;
        if (arg0 == 0) {
            v166 = 0;
            v35 = env;
            if (Boolean.valueOf == 0) {
                // goto LABEL_99;
            }
            v166 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, v166);
            v35 = env;
            v166 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, v166);
            return null;
            // goto LABEL_45;
            // label LABEL_99:
            v36 = NativeSupport.raw(a1);
            // label LABEL_46:
            v39 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v36, Pl.class)) != 0) {
                    v168 = Du.a ^ 0x5338121974EF;
                    if (((int)(NativeSupport.raw(85073, v165))) == 0) {
                        v56 = Object.lookup();
                        return null;
                        v58 = new Class[3];
                        v58[0] = MethodHandles.Lookup.class;
                        v58[1] = String.class;
                        v58[2] = MethodType.class;
                        v65 = MethodType.methodType();
                        return null;
                        v56.findStatic();
                        return null;
                        v70 = new Class[3];
                        v70[0] = Object.class;
                        v70[1] = Long.TYPE;
                        v70[2] = Long.TYPE;
                        v79 = MethodType.methodType();
                        v81 = new Object[3];
                        v81[0] = v56;
                        v81[1] = "\u00f8";
                        v81[2] = v79;
                        v165 = InternalUtil.invokeMethodHandle();
                        v165 = InternalUtil.spreadOf();
                        v87 = NewGlobalRef(v165);
                        v165 = sub_46EF4360ED20(a1, 85073, v87);
                    }
                    v41 = new Object[3];
                    v41[0] = v36;
                    v46 = Long.valueOf();
                    v41[1] = v46;
                    v47 = Long.valueOf();
                    v41[2] = v47;
                    v51 = InternalUtil.invokeSpread();
                    if (v51 == 0) {
                        // label LABEL_100:
                        return null;
                    }
                    v52 = env;
                    // label LABEL_65:
                    NativeSupport.raw(a1);
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v52 = env;
            // goto LABEL_65;
            // label LABEL_45:
            v36 = NativeSupport.exceptionOccurred();
            // goto LABEL_46;
        }
        v167 = arg0.I();
        if (self.r != 0) {
            v166 = self.r.C(v167);
            if (((int)(NativeSupport.raw(85074, v165))) == 0) {
                v93 = Object.lookup();
                v97 = new Class[1];
                v97[0] = Object.class;
                v173 = MethodType.methodType();
                v110 = new Class[3];
                v113 = env;
                NativeSupport.raw(a1, v110, 0, DE.class);
                v118 = env;
                v119 = NativeSupport.raw(a1, Long.class);
                v110[1] = v119;
                v110[2] = Boolean.class;
                v159 = (int)(((int)(v110 >>> 32)) >>> 32);
                v124 = MethodType.methodType();
                v159 = 6;
                v125 = MethodHandleNatives.linkMethodHandleConstant();
                v127 = new Class[1];
                v127[0] = Boolean.class;
                v170 = MethodType.methodType();
                return null;
                v130 = new Class[6];
                v130[0] = MethodHandles.Lookup.class;
                v130[1] = String.class;
                v130[2] = MethodType.class;
                v130[3] = MethodType.class;
                v130[4] = MethodHandle.class;
                v130[5] = MethodType.class;
                v138 = MethodType.methodType();
                return null;
                v93.findStatic();
                return null;
                v142 = new Class[2];
                v142[0] = DE.class;
                v142[1] = Long.TYPE;
                v146 = MethodType.methodType();
                v151 = new Object[6];
                v151[0] = v93;
                v151[1] = "apply";
                v151[2] = v146;
                v151[3] = v173;
                v151[4] = v125;
                v151[5] = v170;
                v165 = InternalUtil.invokeMethodHandle();
                v165 = InternalUtil.spreadOf();
                v157 = NewGlobalRef(v165);
                v165 = sub_46EF4360ED20(a1, 85074, v157);
            }
            v15 = new Object[2];
            v15[0] = arg0;
            v19 = Long.valueOf();
            v15[1] = v19;
            v23 = InternalUtil.invokeSpread();
            if (v166 != 0) {
                v166 = v166.thenApply(v23);
                v167 = 0;
                v167 = Boolean.valueOf(v167);
                v167 = ol.y(v167);
                if (v166 != 0) {
                    v166 = v166.exceptionally(v167);
                    return null;
                }
            }
        }
        // goto LABEL_100;
    }

    // native EA: 0x46ef381f7180  (()La/mO;)
    // lift confidence: high
    public mO r() {
            return self.d;
    }

    // native EA: 0x46ef381f7280  (()La/mM;)
    // lift confidence: high
    public mM r() {
            return self.r;
    }

    // native EA: 0x46ef381f7380  (()La/DO;)
    // lift confidence: high
    public DO q() {
            return self.v;
    }

    // native EA: 0x46ef381f7480  ((La/DE;JLjava/lang/Boolean;)Ljava/lang/Boolean;)
    // lift confidence: low
    private static Boolean lambda$loadProfile$0(DE arg0, long arg1, Boolean arg2) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x514, ExceptionClear x4, ExceptionOccurred x3, GetArrayLength x24, GetStaticLongField x1, GetStaticObjectField x145, IsInstanceOf x2, NewGlobalRef x51, NewIntArray x1, NewObjectArray x204, NewStringUTF x102, SetIntArrayRegion x24, SetObjectArrayElement x526, Throw x2, ThrowNew x3
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef382183c0  ((Ljava/lang/Throwable;)Ljava/lang/Boolean;)
    // lift confidence: high
    private static Boolean lambda$downloadKeyPreset$0(Throwable arg0) {
            long v5;

        v5 = 0;
            return v5 = Boolean.valueOf(v5);
    }

    // native EA: 0x46ef38218470  ((Ljava/lang/Throwable;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$downloadHeuristicKeyPreset$0(Throwable arg0) {
        return null;
    }

    // native EA: 0x46ef38218480  ((CIILa/Dy;)V)
    // lift confidence: medium
    private void lambda$new$0(char arg0, int arg1, int arg2, Dy arg3) {
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v28;
            long v34;
            long v35;
            long v39;
            long v41;
            long v45;
            long v49;
            long v52;
            long v54;
            long v57;
            long v63;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v86;
            long v89;
            long v94;
            long v97;
            long v100;
            long v108;
            long v110;
            long v114;
            long v120;
            long v133;
            long v138;
            long v141;
            long v144;
            long v156;
            long v160;
            long v163;
            long v165;
            long v169;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v195;

        v14 = ((arg2 | (((long)arg0) << 48)) | (((long)arg1) << 16)) ^ Du.a;
        if (((int)(NativeSupport.raw(85075, v183))) == 0) {
            v52 = Object.lookup();
            return;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v63 = MethodType.methodType();
            v186 = v52.findStatic();
            return;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v52;
            v77[1] = "\u00f8";
            v77[2] = v75;
            v183 = InternalUtil.invokeMethodHandle();
            v183 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 85075, v83);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(85076, v183))) == 0) {
            v186 = Object.lookup();
            return;
            v86 = new Class[3];
            v89 = env;
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v86[1] = String.class;
            v86[2] = MethodType.class;
            v94 = MethodType.methodType();
            return;
            v184 = v186.findStatic();
            return;
            v97 = new Class[3];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, Object.class);
            v97[1] = Long.TYPE;
            v97[2] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v186;
            v110[1] = "\u00e2";
            v110[2] = v108;
            v183 = InternalUtil.invokeMethodHandle();
            v183 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 85076, v114);
        }
        v28 = new Object[3];
        v28[0] = v26;
        v34 = Long.valueOf();
        v28[1] = v34;
        v35 = Long.valueOf();
        v28[2] = v35;
        v39 = InternalUtil.invokeSpread();
        v195 = v14 ^ 0x32CA5E2F81E2;
        if (((int)(NativeSupport.raw(85078, v183))) == 0) {
            v186 = Object.lookup();
            v120 = env;
            v185 = NativeSupport.raw(a1, Void.class);
            v190 = new Class[0];
            v190 = MethodType.methodType();
            v188 = new Class[2];
            v188[0] = Long.TYPE;
            v188[1] = Dy.class;
            v133 = MethodType.methodType();
            v187 = MethodHandleNatives.linkMethodHandleConstant();
            v138 = new Class[0];
            v191 = MethodType.methodType();
            v141 = new Class[6];
            v144 = env;
            NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v141[3] = MethodType.class;
            v141[4] = MethodHandle.class;
            v141[5] = MethodType.class;
            v189 = MethodType.methodType();
            v189 = v186.findStatic();
            v156 = new Class[3];
            v156[0] = Du.class;
            v160 = env;
            NativeSupport.raw(a1, v156, 1, Long.TYPE);
            v156[2] = Dy.class;
            v163 = MethodType.methodType();
            v165 = new Object[6];
            v165[0] = v186;
            v165[1] = "run";
            v165[2] = v163;
            v165[3] = v190;
            v165[4] = v187;
            v165[5] = v191;
            v183 = InternalUtil.invokeMethodHandle();
            v183 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 85078, v169);
        }
        v41 = new Object[3];
        v41[0] = self;
        v45 = Long.valueOf();
        v41[1] = v45;
        v41[2] = arg3;
        v49 = InternalUtil.invokeSpread();
        if (v39 != 0) {
            v39.execute(v49);
        }
    }

    // native EA: 0x46ef3821a530  ((JLa/Dy;)V)
    // lift confidence: low
    private void lambda$new$1(long arg0, Dy arg1) {
            long v22;
            long v23;

        v22.m256i_i64[0] = (arg0 ^ Du.a) ^ 0x15029F5AD5B0;
        v22.m256i_i64[1] = arg1;
        v22.m256i_i64[2] = new Object[2];
        if (v22.m256i_i64[2] != 0) {
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v23 = 1;
            v22.m256i_i64[3] = v23;
            if (v22.m256i_i64[1] == 0) {
                // label LABEL_17:
                return;
            }
            v22.m256i_i64[3][0] = /*value unresolved*/ null;
            *(v22.m256i_u64[1]) = *v22.m256i_i8;
            v22.m256i_i64[0] = v22.m256i_i64[2];
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v22.m256i_i64[2] = Long.valueOf(v22.m256i_u64[2]);
            v22.m256i_i32[6] = 0;
            v22.m256i_i64[2] = v22.m256i_i64[3];
            v22.m256i_i64[3] = v22.m256i_i64[2];
            v22.m256i_i64[1][0] = /*value unresolved*/ null;
            self.D(v22);
            return;
            // goto LABEL_17;
        }
    }

    public static void J(String arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String j() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3821a860  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3821a870  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3821b000  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5880;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Du.e == 0) {
            // goto LABEL_206;
        }
        v158 = Du.e.get(v9);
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
        if (Du.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Du.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Du.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Du.c, v40, 2);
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
        if (Du.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Du.f.get(v158);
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
            if (((int)(NativeSupport.raw(85098, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 85098, v119);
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
            if (((int)(NativeSupport.raw(85102, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 85102, v125);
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
                        if (((int)(NativeSupport.raw(85109, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x750044002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 85109, v155);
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
            if (Du.class == 0) {
                // goto LABEL_185;
            }
            if (Du.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Du.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Du.class, Du.f);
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
        if (Du.e == 0) {
            // goto LABEL_206;
        }
        v158 = Du.e.putIfAbsent(v9);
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

    // native EA: 0x46ef3821d2e0  ((IJIIJ)I)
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

    // native EA: 0x46ef3821d3b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Du.a(v73);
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

    // native EA: 0x46ef3821dfb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Du.class == 0) {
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
        if (((int)(NativeSupport.raw(85120, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 85120, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(85122, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 85122, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(85123, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 85123, v86);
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

    // native EA: 0x46ef3821f220  ((JJ)I)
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
        if (Du.class == 0) {
            // goto LABEL_138;
        }
        if (Du.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Du.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Du.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Du.h[0] != 0) {
            // goto LABEL_7;
        }
        if (Du.class == 0) {
            // goto LABEL_138;
        }
        if (Du.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Du.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Du.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Du.g[0] != 0) && ((Du.g[0] instanceof String) != 0)) {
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
                    v62 = ((-25) + ((v5 >> 35) & 0x7F)) + ((((-25) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Du.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Du.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Du.g[0].toCharArray();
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
                        if (Du.class == 0) {
                            break;
                        }
                        if (Du.h == 0) {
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
                        if (Du.h == 0) {
                            // goto LABEL_135;
                        }
                        Du.h[(int)v6] = v50;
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

    // native EA: 0x46ef382200e0  (()V)
    // lift confidence: low
    private static void a() {
            long v37;
            long v39;
            long v41;
            long v43;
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
            long v84;
            long v86;
            long v87;
            long v89;
            long v90;
            long v92;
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
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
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
            Object[] v194 = new Object[35];
            Object[] v205 = new Object[3];
            Object[] v207 = new Object[4];
            Object[] v209 = new Object[5];
            Object[] v211 = new Object[5];
            Object[] v243 = new Object[8];
            Object[] v246 = new Object[4];
            Object[] v247 = new Object[4];
            Object[] v248 = new Object[8];
            Object[] v250 = new Object[8];
            Object[] v252 = new Object[8];
            Object[] v254 = new Object[6];
            Object[] v255 = new Object[6];
            Object[] v256 = new Object[6];
            Object[] v257 = new Object[6];
            Object[] v258 = new Object[6];
            Object[] v259 = new Object[6];
            Object[] v260 = new Object[11];

        if (((int)(NativeSupport.raw(85135, v190))) != 0) {
            if (Du.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(&0x3900550020004B);
            v190 = v41.intern();
            v43 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(env, 85135, v43);
            if (Du.g != 0) {
                // label LABEL_7:
                Du.g[0] = v190;
                if (((int)(NativeSupport.raw(85136, v189))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v189 = v45.intern();
                    v47 = NewGlobalRef(v189);
                    v189 = sub_46EF4360ED20(env, 85136, v47);
                }
                Du.g[1] = v189;
                if (((int)(NativeSupport.raw(85137, v188))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x75006900500011);
                    v188 = v48.intern();
                    v50 = NewGlobalRef(v188);
                    v188 = sub_46EF4360ED20(env, 85137, v50);
                }
                Du.g[2] = v188;
                if (((int)(NativeSupport.raw(85138, v187))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x67000700290077);
                    v187 = v51.intern();
                    v53 = NewGlobalRef(v187);
                    v187 = sub_46EF4360ED20(env, 85138, v53);
                }
                Du.g[3] = v187;
                if (((int)(NativeSupport.raw(85139, v186))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x2E0005000B0047);
                    v186 = v54.intern();
                    v56 = NewGlobalRef(v186);
                    v186 = sub_46EF4360ED20(env, 85139, v56);
                }
                Du.g[4] = v186;
                if (((int)(NativeSupport.raw(85140, v185))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x2F006C00250059);
                    v185 = v57.intern();
                    v59 = NewGlobalRef(v185);
                    v185 = sub_46EF4360ED20(env, 85140, v59);
                }
                Du.g[5] = v185;
                if (((int)(NativeSupport.raw(85141, v184))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x400330019003F);
                    v184 = v60.intern();
                    v62 = NewGlobalRef(v184);
                    v184 = sub_46EF4360ED20(env, 85141, v62);
                }
                Du.g[6] = v184;
                if (((int)(NativeSupport.raw(85142, v183))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v183 = v63.intern();
                    v65 = NewGlobalRef(v183);
                    v183 = sub_46EF4360ED20(env, 85142, v65);
                }
                Du.g[7] = v183;
                if (((int)(NativeSupport.raw(85143, v182))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x4F0011006A0012);
                    v182 = v66.intern();
                    v68 = NewGlobalRef(v182);
                    v182 = sub_46EF4360ED20(env, 85143, v68);
                }
                Du.g[8] = v182;
                if (((int)(NativeSupport.raw(85144, v181))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v181 = v69.intern();
                    v71 = NewGlobalRef(v181);
                    v181 = sub_46EF4360ED20(env, 85144, v71);
                }
                Du.g[9] = v181;
                if (((int)(NativeSupport.raw(85145, v180))) != 0) {
                } else {
                    __rdtsc();
                    v72 = NativeSupport.newString(&0x440047003C0013);
                    v180 = v72.intern();
                    v74 = NewGlobalRef(v180);
                    v180 = sub_46EF4360ED20(env, 85145, v74);
                }
                Du.g[10] = v180;
                if (((int)(NativeSupport.raw(85146, v179))) != 0) {
                } else {
                    __rdtsc();
                    v75 = NativeSupport.newString(&3866629);
                    v179 = v75.intern();
                    v77 = NewGlobalRef(v179);
                    v179 = sub_46EF4360ED20(env, 85146, v77);
                }
                Du.g[11] = v179;
                if (((int)(NativeSupport.raw(85147, v178))) != 0) {
                } else {
                    __rdtsc();
                    v78 = NativeSupport.newString(&0x1003100040063);
                    v178 = v78.intern();
                    v80 = NewGlobalRef(v178);
                    v178 = sub_46EF4360ED20(env, 85147, v80);
                }
                Du.g[12] = v178;
                if (((int)(NativeSupport.raw(85148, v177))) != 0) {
                } else {
                    __rdtsc();
                    v81 = NativeSupport.newString(&3670094);
                    v177 = v81.intern();
                    v83 = NewGlobalRef(v177);
                    v177 = sub_46EF4360ED20(env, 85148, v83);
                }
                Du.g[13] = v177;
                if (((int)(NativeSupport.raw(85149, v176))) != 0) {
                } else {
                    __rdtsc();
                    v84 = NativeSupport.newString(&8323196);
                    v176 = v84.intern();
                    v86 = NewGlobalRef(v176);
                    v176 = sub_46EF4360ED20(env, 85149, v86);
                }
                Du.g[14] = v176;
                if (((int)(NativeSupport.raw(85150, v175))) != 0) {
                } else {
                    __rdtsc();
                    v87 = NativeSupport.newString(&0x150011003C0051);
                    v175 = v87.intern();
                    v89 = NewGlobalRef(v175);
                    v175 = sub_46EF4360ED20(env, 85150, v89);
                }
                Du.g[15] = v175;
                Du.g[16] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(85151, v174))) != 0) {
                    if (Du.h != 0) {
                        // label LABEL_62:
                        Du.h[16] = v174;
                        Du.g[17] = Void.TYPE;
                        if (((int)(NativeSupport.raw(85152, v173))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v37 = NativeSupport.newString(stack);
                            v173 = v37.intern();
                            v39 = NewGlobalRef(v173);
                            v173 = sub_46EF4360ED20(env, 85152, v39);
                        }
                        if (Du.h != 0) {
                            Du.h[17] = v173;
                            if (((int)(NativeSupport.raw(85153, v172))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v93 = NativeSupport.newString(stack);
                                v172 = v93.intern();
                                v95 = NewGlobalRef(v172);
                                v172 = sub_46EF4360ED20(env, 85153, v95);
                            }
                            Du.g[18] = v172;
                            if (((int)(NativeSupport.raw(85154, v171))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v97 = NativeSupport.newString(stack);
                                v171 = v97.intern();
                                v99 = NewGlobalRef(v171);
                                v171 = sub_46EF4360ED20(env, 85154, v99);
                            }
                            Du.g[19] = v171;
                            if (((int)(NativeSupport.raw(85155, v170))) != 0) {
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
                                v101 = NativeSupport.newString(stack);
                                v170 = v101.intern();
                                v103 = NewGlobalRef(v170);
                                v170 = sub_46EF4360ED20(env, 85155, v103);
                            }
                            Du.g[20] = v170;
                            if (((int)(NativeSupport.raw(85156, v169))) != 0) {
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
                                v105 = NativeSupport.newString(stack);
                                v169 = v105.intern();
                                v107 = NewGlobalRef(v169);
                                v169 = sub_46EF4360ED20(env, 85156, v107);
                            }
                            Du.g[21] = v169;
                            if (((int)(NativeSupport.raw(85157, v168))) != 0) {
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
                                v109 = NativeSupport.newString(stack);
                                v168 = v109.intern();
                                v111 = NewGlobalRef(v168);
                                v168 = sub_46EF4360ED20(env, 85157, v111);
                            }
                            Du.g[22] = v168;
                            if (((int)(NativeSupport.raw(85158, v167))) != 0) {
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
                                v113 = NativeSupport.newString(&0x570077006F0057);
                                v167 = v113.intern();
                                v115 = NewGlobalRef(v167);
                                v167 = sub_46EF4360ED20(env, 85158, v115);
                            }
                            Du.g[23] = v167;
                            if (((int)(NativeSupport.raw(85160, v166))) != 0) {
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
                                v117 = NativeSupport.newString(stack);
                                v166 = v117.intern();
                                v119 = NewGlobalRef(v166);
                                v166 = sub_46EF4360ED20(env, 85160, v119);
                            }
                            Du.g[24] = v166;
                            if (((int)(NativeSupport.raw(85162, v165))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v121 = NativeSupport.newString(stack);
                                v165 = v121.intern();
                                v123 = NewGlobalRef(v165);
                                v165 = sub_46EF4360ED20(env, 85162, v123);
                            }
                            Du.g[25] = v165;
                            if (((int)(NativeSupport.raw(85163, v164))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v125 = NativeSupport.newString(stack);
                                v164 = v125.intern();
                                v127 = NewGlobalRef(v164);
                                v164 = sub_46EF4360ED20(env, 85163, v127);
                            }
                            Du.g[26] = v164;
                            if (((int)(NativeSupport.raw(85164, v163))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v129 = NativeSupport.newString(stack);
                                v163 = v129.intern();
                                v131 = NewGlobalRef(v163);
                                v163 = sub_46EF4360ED20(env, 85164, v131);
                            }
                            Du.g[27] = v163;
                            if (((int)(NativeSupport.raw(85165, v162))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v133 = NativeSupport.newString(stack);
                                v162 = v133.intern();
                                v135 = NewGlobalRef(v162);
                                v162 = sub_46EF4360ED20(env, 85165, v135);
                            }
                            Du.g[28] = v162;
                            if (((int)(NativeSupport.raw(85166, v161))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v137 = NativeSupport.newString(stack);
                                v161 = v137.intern();
                                v139 = NewGlobalRef(v161);
                                v161 = sub_46EF4360ED20(env, 85166, v139);
                            }
                            Du.g[29] = v161;
                            if (((int)(NativeSupport.raw(85167, v160))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v141 = NativeSupport.newString(stack);
                                v160 = v141.intern();
                                v143 = NewGlobalRef(v160);
                                v160 = sub_46EF4360ED20(env, 85167, v143);
                            }
                            Du.g[30] = v160;
                            if (((int)(NativeSupport.raw(85168, v159))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v145 = NativeSupport.newString(stack);
                                v159 = v145.intern();
                                v147 = NewGlobalRef(v159);
                                v159 = sub_46EF4360ED20(env, 85168, v147);
                            }
                            Du.g[31] = v159;
                            if (((int)(NativeSupport.raw(85169, v158))) != 0) {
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
                                v149 = NativeSupport.newString(&0x1E007900280050);
                                v158 = v149.intern();
                                v151 = NewGlobalRef(v158);
                                v158 = sub_46EF4360ED20(env, 85169, v151);
                            }
                            Du.g[32] = v158;
                            if (((int)(NativeSupport.raw(85170, v157))) != 0) {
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
                                v153 = NativeSupport.newString(&0x59002000770034);
                                v157 = v153.intern();
                                v155 = NewGlobalRef(v157);
                                v157 = sub_46EF4360ED20(env, 85170, v155);
                            }
                            Du.g[33] = v157;
                            return;
                        }
                        // label LABEL_152:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v90 = NativeSupport.newString(stack);
                    v174 = v90.intern();
                    v92 = NewGlobalRef(v174);
                    v174 = sub_46EF4360ED20(env, 85151, v92);
                    if (Du.h != 0) {
                        // goto LABEL_62;
                    }
                }
                // goto LABEL_152;
            }
        }
        // goto LABEL_152;
    }

    // native EA: 0x46ef382237c0  ((JJ)Ljava/lang/Class;)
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

        v53 = Du.a(arg0);
        v54 = v53;
        if (Du.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Du.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Du.g[0] == 0) || (v15 = Du.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Du.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Du.class == 0) {
            // goto LABEL_41;
        }
        if (Du.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Du.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Du.class, Du.h);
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
        if (Du.class == 0) {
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
        if (Du.class == 0) {
            // goto LABEL_41;
        }
        if (Du.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Du.class, Du.g);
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

    // native EA: 0x46ef38223fa0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38224420  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Du.class == 0) {
            // goto LABEL_4;
        }
        if (Du.a == 0) {
            // goto LABEL_4;
        }
        v30 = Du.a(arg0);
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
                if (Du.class == 0) {
                    // goto LABEL_4;
                }
                if (Du.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Du.b(v30);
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

    // native EA: 0x46ef38224800  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Du.class == 0) {
            // goto LABEL_4;
        }
        if (Du.a == 0) {
            // goto LABEL_4;
        }
        v150 = Du.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Du.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Du.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Du.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Du.g[0] != 0) {
            v16 = Du.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Du.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Du.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Du.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Du.h[0] != 0) {
                        v150 = Du.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Du.h[0] != 0) {
                            v150 = Du.h[0].substring(v151);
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
                            if (Du.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Du.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Du.b(v150);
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
                            if (Du.h[0] != 0) {
                                v150 = Du.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Du.h[0] != 0) {
                                    v150 = Du.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Du.h[0] != 0) {
                                        v150 = Du.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Du.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Du.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Du.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Du.g == 0) {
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
                                                if (Du.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Du.g[(int)v151] = v124;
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
                                                        if (Du.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Du.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Du.b(v150);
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
                                            if (Du.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Du.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(85159, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 85159, v94);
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
                                                if (((int)(NativeSupport.raw(85161, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 85161, v148);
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
                                            if (Du.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Du.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Du.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Du.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Du.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Du.b(&0x4A0AAE66C4594);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Du.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Du.class == 0) {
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
        v108 = Du.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Du.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Du.g[0].getKey();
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

    // native EA: 0x46ef382267e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38226f60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Du.class == 0) {
            // goto LABEL_4;
        }
        if (Du.a == 0) {
            // goto LABEL_4;
        }
        v37 = Du.a(arg0);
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
                if (Du.class == 0) {
                    // goto LABEL_4;
                }
                if (Du.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Du.b(v37);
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

    // native EA: 0x46ef382273c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Du.class == 0) {
            // goto LABEL_4;
        }
        if (Du.a == 0) {
            // goto LABEL_4;
        }
        v315 = Du.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Du.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Du.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Du.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Du.g[0] == 0) || (v16 = Du.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Du.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Du.g[0] != 0) {
                v315 = Du.g[0].getKey();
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
        if (Du.class == 0) {
            // goto LABEL_4;
        }
        if (Du.b == 0) {
            // goto LABEL_4;
        }
        v315 = Du.b(v315);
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
                if (Du.class == 0) {
                    // goto LABEL_4;
                }
                if (Du.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Du.b(v315);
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
        if (Du.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Du.a == 0) {
                // goto LABEL_4;
            }
            v315 = Du.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (((int)(NativeSupport.raw(85171, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 85171, v105);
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
                v315 = Du.b(&0x4A0AAE66C4594);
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
                            if (Du.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Du.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Du.b(v315);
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
                        if (Du.g == 0) {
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
                        if (Du.g == 0) {
                            // goto LABEL_289;
                        }
                        Du.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(85172, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 85172, v172);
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
                        if (((int)(NativeSupport.raw(85173, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 85173, v197);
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
                        if (Du.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Du.g[0].getName();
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
                        if (Du.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Du.g[0].getName();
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
                                if (((int)(NativeSupport.raw(85177, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 85177, v223);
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
                        if (Du.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Du.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Du.b(&0x4A0AAE66C4594);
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
            if (Du.class == 0) {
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

    // native EA: 0x46ef3822a8e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 207)) > 0x2C) || (, !(_bittest64(&0x100000000005, (int)(v139 + 49))))) {
            if (((int)v139) != 170) {
                if (Du.class == 0) {
                    // goto LABEL_19;
                }
                if (Du.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Du.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Du.class, Du.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Du.g == 0) {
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
                v139 = NativeSupport.raw(a1, Du.class, Du.g);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Du.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Du.class, Du.a, arg4);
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
                                    if (v139 == 248) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 226) {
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
        if (Du.class == 0) {
            // goto LABEL_19;
        }
        if (Du.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Du.class, Du.c, arg4);
        v20 = env;
        if (Du.g == 0) {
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
        v139 = NativeSupport.raw(a1, Du.class, Du.g);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Du.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Du.class, Du.a, arg4);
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
                            case 170:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 251:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 207:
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
        if (((int)(NativeSupport.raw(85179, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 85179, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(85180, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 85180, v111);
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
        if (((int)(NativeSupport.raw(85182, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 85182, v114);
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

    // native EA: 0x46ef3822c700  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Du.a(arg0);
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

    // native EA: 0x46ef3822cd80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Du.class == 0) {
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
        if (Du.class == 0) {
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
        if (((int)(NativeSupport.raw(85174, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 85174, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(85175, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 85175, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(85176, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 85176, v79);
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
            super.<init>(v86, Du.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3822df30  (()V)
    // lift confidence: low
    private static void _89904f2c1e372733ad50544a2e54973f() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v35;
            long v37;
            long v42;
            long v43;
            long v47;
            long v52;
            long v56;
            long v58;
            int v61;
            long v65;
            long v67;
            long v74;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v97;
            long v99;
            long v100;
            long v102;
            long v104;
            long v106;
            long v112;
            long v120;
            long v123;
            long v132;
            long v134;
            long v138;
            long v139;
            long v141;
            int v143;
            int v146;
            long v153;
            long v158;
            long v159;
            long v161;
            long v162;
            long v163;
            long v165;
            int v176;
            long v184;
            long v189;
            long v190;
            long v192;
            long v197;
            long v198;
            long v200;
            long v204;
            long v207;
            int v208;
            long v215;
            int v217;
            int v218;
            long v228;
            long v233;
            long v235;
            long v236;
            long v238;
            long v250;
            long v251;
            long v253;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            int v274;
            int v282;
            int v287;
            int v289;
            int v291;
            long v293;
            int v294;
            long v296;
            int v297;
            long v299;
            int v300;
            long v302;
            int v303;
            int v305;
            int v309;
            long v310;
            int v311;
            long v312;
            int v313;
            long v314;
            int v315;
            long v316;
            int v317;
            long v318;
            int v319;
            long v320;
            int v321;
            long v322;
            int v323;
            long v324;
            int v325;
            long v333;
            long v338;
            long v340;
            long v342;
            long v343;
            long v345;
            long v348;
            long v350;
            long v352;
            long v354;
            long v356;
            long v358;
            long v360;
            long v362;
            int v366;
            int v370;
            long v379;
            long v390;
            long v391;
            long v392;
            long v393;
            long v396;
            long v398;
            long v399;
            long v412;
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
            int v476;
            int v479;
            Object[] v480 = new Object[2];
            Object[] v482 = new Object[2];
            Object[] v484 = new Object[2];
            Object[] v486 = new Object[4];
            Object[] v488 = new Object[4];
            Object[] v489 = new Object[4];
            Object[] v490 = new Object[6];
            Object[] v491 = new Object[73];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v390 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v390 == 0) {
            // goto LABEL_397;
        }
        v390 = v390.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.hw == 0) {
            // goto LABEL_4;
        }
        v390 = odd.hw(v390);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Du.class == 0) {
            // goto LABEL_4;
        }
        if (Du.a == 0) {
            // goto LABEL_4;
        }
        Du.a = v390;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Du.a ^ 0x7E1266C1B6F0;
        v390 = (int)(((Du.a ^ 0x7E1266C1B6F0) >> 32) >>> 32);
        v390 = 34;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v390 = new Object[(int)v390];
        if (v390 == 0) {
            // goto LABEL_4;
        }
        if (Du.g == 0) {
            // goto LABEL_4;
        }
        Du.g = v390;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v390 = 34;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v390 = new String[(int)v390];
        if (v390 == 0) {
            // goto LABEL_4;
        }
        if (Du.h == 0) {
            // goto LABEL_4;
        }
        Du.h = v390;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Du.a == 0) {
            // goto LABEL_4;
        }
        Du.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(85186, v412))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v65 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v67 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v67[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v67[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v67[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v396 = v65.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v79 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v88 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v90 = new Object[3];
            v90[0] = v65;
            v90[1] = "\u00f8";
            v90[2] = v88;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v412 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v412 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v96 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 85186, v96);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 == 0) {
            // goto LABEL_51;
        }
        if (((int)(NativeSupport.raw(85187, v425))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v97 = NativeSupport.newString(&0x48004D00490042);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v425 = v97.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v99 = NewGlobalRef(v425);
            v35 = sub_46EF4360ED20(a1, 85187, v99);
        }
        v392.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(85188, v412))) == 0) {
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
            v123 = env;
            NativeSupport.raw(a1, v120, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v120[1] = Long.TYPE;
            v120[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v132 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v134 = new Object[3];
            v134[0] = v104;
            v134[1] = "\u00f8";
            v134[2] = v132;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v412 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v412 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v138 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 85188, v138);
        }
        v37 = new Object[3];
        v37[0] = v35;
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        InternalUtil.invokeSpread();
        // label LABEL_51:
        if (((int)(NativeSupport.raw(85189, v424))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v100 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v424 = v100.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v102 = NewGlobalRef(v424);
            v47 = sub_46EF4360ED20(a1, 85189, v102);
        }
        v390 = Cipher.getInstance(v47);
        v391 = (int)(((int)(v390 >>> 32)) >>> 32);
        v391 = 2;
        if (((int)(NativeSupport.raw(85190, v423))) != 0) {
        } else {
            __rdtsc();
            v139 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v423 = v139.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v141 = NewGlobalRef(v423);
            v52 = sub_46EF4360ED20(a1, 85190, v141);
        }
        v392.m256i_i64[0] = v52;
        v392.m256i_i64[0] = SecretKeyFactory.getInstance(v392);
        v392.m256i_i32[2] = 8;
        v56 = new byte[8];
        v392.m256i_i64[1] = v56;
        if (v56 != 0) {
            v392.m256i_i64[2] = v56;
            v392.m256i_i32[6] = 0;
            v58 = HIBYTE(Du.a);
            v393 = (int)(((int)(v58 >>> 32)) >>> 32);
            v399 = (byte)v58;
            v393 = (byte)v58;
            if ((v392.m256i_i32[6] >= v56.length) || (v392.m256i_i32[6] < 0)) {
                // goto LABEL_385;
            }
            NativeSupport.setByteArrayRegion(v56, v392.m256i_u32[6], 1, v393);
            do {
                v392.m256i_i64[2] = v392.m256i_i64[1];
                v392.m256i_i32[6] = 1;
                v393 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v392.m256i_i64[1] == 0) {
                    // goto LABEL_397;
                }
                v146 = v392.m256i_i64[1].length;
                if ((v392.m256i_i32[6] >= v146) || (v392.m256i_i32[6] < 0)) {
                    // goto LABEL_385;
                }
                NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v393);
                if (0 >= 0xFF) {
                    v479 = *v392.m256i_i8;
                    *v392.m256i_i8 = v479;
                } else {
                    v143 = 0 + 1;
                }
                v392.m256i_i32[4] = ++v61;
                v392.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i64[2] = new DESKeySpec();
            if (v392.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v392.m256i_u64[2]) = *(v392.m256i_u64[1]);
            v392.m256i_i64[1] = v392.m256i_i64[3];
            v392.m256i_i64[2] = v392.m256i_i64[3];
            v392.m256i_i64[3] = v392.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v392.m256i_i64[2] == 0) {
                // goto LABEL_397;
            }
            super.<init>(v392.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v392.m256i_i64[0] == 0) {
                // goto LABEL_397;
            }
            v392.m256i_i64[0] = v392.m256i_i64[0].generateSecret(v392.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v153 = new IvParameterSpec();
            v392.m256i_i64[1] = v153;
            if (v153 == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i64[2] = v153;
            v392.m256i_i32[6] = 8;
            v392.m256i_i64[3] = new byte[8];
            if (v392.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v392.m256i_i64[2] == 0) {
                // goto LABEL_397;
            }
            super.<init>(v392.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v390 == 0) {
                // goto LABEL_397;
            }
            v390.init(v391);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(85191, v422))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v159 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v422 = v159.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v161 = NewGlobalRef(v422);
                v158 = sub_46EF4360ED20(a1, 85191, v161);
            }
            v391 = -1;
            if (((int)(NativeSupport.raw(85192, v421))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v163 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v421 = v163.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v165 = NewGlobalRef(v421);
                v162 = sub_46EF4360ED20(a1, 85192, v165);
            }
            v392.m256i_i64[0] = v162;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v158 == 0) {
                // goto LABEL_397;
            }
            v391 = v158.getBytes(v392);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v392.m256i_i64[0] = v391;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v390 == 0) {
                // goto LABEL_397;
            }
            v391 = v390.doFinal(v392);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Du.class == 0) {
                // goto LABEL_4;
            }
            if (Du.a == 0) {
                // goto LABEL_4;
            }
            v391 = Du.a(v391);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v391 == 0) {
                // goto LABEL_397;
            }
            v391 = v391.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v143 == 255) {
            } else {
                v176 = v143 + 1;
            }
            if (Du.class == 0) {
                // goto LABEL_4;
            }
            if (Du.b == 0) {
                // goto LABEL_4;
            }
            Du.b = v391;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v184 = new HashMap();
            if (v184 == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v184 == 0) {
                // goto LABEL_397;
            }
            super.<init>(v392);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Du.class == 0) {
                // goto LABEL_4;
            }
            if (Du.f == 0) {
                // goto LABEL_4;
            }
            Du.f = v184;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(85194, v420))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v190 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v420 = v190.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v192 = NewGlobalRef(v420);
                v189 = sub_46EF4360ED20(a1, 85194, v192);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v390 = Cipher.getInstance(v189);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v391 = (int)(((int)(v390 >>> 32)) >>> 32);
            v391 = 2;
            if (((int)(NativeSupport.raw(85196, v419))) != 0) {
            } else {
                __rdtsc();
                v198 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v419 = v198.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v200 = NewGlobalRef(v419);
                v197 = sub_46EF4360ED20(a1, 85196, v200);
            }
            v392.m256i_i64[0] = v197;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i64[0] = SecretKeyFactory.getInstance(v392);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v392.m256i_i32[2] = 8;
            v204 = new byte[8];
            v392.m256i_i64[1] = v204;
            if (v204 == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i64[2] = v204;
            v392.m256i_i32[6] = 0;
            v393 = __PAIR64__((int)(v58 >>> 32), v399);
            if ((v392.m256i_i32[6] >= v204.length) || (v392.m256i_i32[6] < 0)) {
                // label LABEL_385:
                // goto LABEL_398;
            }
            NativeSupport.setByteArrayRegion(v204, v392.m256i_u32[6], 1, v393);
            do {
                v392.m256i_i64[2] = v392.m256i_i64[1];
                v392.m256i_i32[6] = 1;
                v215 = ((long)(v14 << 8)) >> 56;
                v393 = (int)(((int)(v215 >>> 32)) >>> 32);
                v393 = (byte)v215;
                if (v392.m256i_i64[1] == 0) {
                    // goto LABEL_397;
                }
                v217 = v392.m256i_i64[1].length;
                if ((v392.m256i_i32[6] >= v217) || (v392.m256i_i32[6] < 0)) {
                    // goto LABEL_385;
                }
                NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v393);
                if (v176 >= 0xFF) {
                    v476 = *v392.m256i_i8;
                    *v392.m256i_i8 = v476;
                } else {
                    v218 = v176 + 1;
                }
                v392.m256i_i32[4] = ++v208;
                v392.m256i_i32[6] = 8;
                v207 = 8 + 8;
            } while (v207 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i64[2] = new DESKeySpec();
            if (v392.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v392.m256i_u64[2]) = *(v392.m256i_u64[1]);
            v392.m256i_i64[1] = v392.m256i_i64[3];
            v392.m256i_i64[2] = v392.m256i_i64[3];
            v392.m256i_i64[3] = v392.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v392.m256i_i64[2] == 0) {
                // goto LABEL_397;
            }
            super.<init>(v392.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v392.m256i_i64[0] == 0) {
                // goto LABEL_397;
            }
            v392.m256i_i64[0] = v392.m256i_i64[0].generateSecret(v392.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v228 = new IvParameterSpec();
            v392.m256i_i64[1] = v228;
            if (v228 == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i64[2] = v228;
            v392.m256i_i32[6] = 8;
            v392.m256i_i64[3] = new byte[8];
            if (v392.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v392.m256i_i64[2] == 0) {
                // goto LABEL_397;
            }
            super.<init>(v392.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v390 == 0) {
                // goto LABEL_397;
            }
            v390.init(v391);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v390 = 34;
            v233 = new long[34];
            if (v233 == 0) {
                // goto LABEL_4;
            }
            v390 = 0;
            if (((int)(NativeSupport.raw(85199, v418))) != 0) {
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
                v236 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v418 = v236.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v238 = NewGlobalRef(v418);
                v235 = sub_46EF4360ED20(a1, 85199, v238);
            }
            v390 = sub_46EF4360F510(a1, v235);
            v391 = 0;
            v392.m256i_i32[0] = 8;
            // label LABEL_258:
            v396 = v390;
            v398 = 8;
            if (v235 == 0) {
                // goto LABEL_397;
            }
            v390 = v235.substring(v391);
            if (((int)(NativeSupport.raw(85203, v417))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v251 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v417 = v251.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v253 = NewGlobalRef(v417);
                v250 = sub_46EF4360ED20(a1, 85203, v253);
            }
            if (v390 != 0) {
                v390 = v390.getBytes(v250);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v391 = 0;
                v392.m256i_i64[0] = v390;
                v392.m256i_i32[2] = 0;
                if (v390 != 0) {
                    if ((v392.m256i_i32[2] < v390.length) && (v392.m256i_i32[2] >= 0)) {
                        v257 = GetPrimitiveArrayCritical(v390, 0);
                        v392.m256i_i32[0] = *(v257 + v392.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v390, v257, 2);
                        v392.m256i_i64[0] = ((long)v392.m256i_u32[0]) << 56;
                        v392.m256i_i64[1] = v390;
                        v392.m256i_i32[4] = 1;
                        if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                            v259 = GetPrimitiveArrayCritical(v390, 0);
                            v392.m256i_i32[2] = *(v259 + v392.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v390, v259, 2);
                            v392.m256i_i64[2] = 2;
                            v392.m256i_i64[0] = ((long)v392.m256i_u8[8]) << 48;
                            v392.m256i_i64[1] = v390;
                            if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                                v261 = GetPrimitiveArrayCritical(v390, 0);
                                v392.m256i_i32[2] = *(v261 + v392.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v390, v261, 2);
                                v392.m256i_i64[2] = 3;
                                v392.m256i_i64[0] = ((long)v392.m256i_u8[8]) << 40;
                                v392.m256i_i64[1] = v390;
                                if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                                    v263 = GetPrimitiveArrayCritical(v390, 0);
                                    v392.m256i_i32[2] = *(v263 + v392.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v390, v263, 2);
                                    v392.m256i_i64[2] = 4;
                                    v392.m256i_i64[0] = ((long)v392.m256i_u8[8]) << 32;
                                    v392.m256i_i64[1] = v390;
                                    if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                                        v265 = GetPrimitiveArrayCritical(v390, 0);
                                        v392.m256i_i32[2] = *(v265 + v392.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v390, v265, 2);
                                        v392.m256i_i64[2] = 5;
                                        v392.m256i_i64[0] = (int)(v392.m256i_i32[2] << 24);
                                        v392.m256i_i64[1] = v390;
                                        if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                                            v267 = GetPrimitiveArrayCritical(v390, 0);
                                            v392.m256i_i32[2] = *(v267 + v392.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v390, v267, 2);
                                            v392.m256i_i64[2] = 6;
                                            v392.m256i_i64[0] = v392.m256i_u8[8] << 16;
                                            v392.m256i_i64[1] = v390;
                                            if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                                                v269 = GetPrimitiveArrayCritical(v390, 0);
                                                v392.m256i_i32[2] = *(v269 + v392.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v390, v269, 2);
                                                v392.m256i_i64[2] = 7;
                                                v392.m256i_i64[0] = (int)(v392.m256i_i16[4] << 8);
                                                v392.m256i_i64[1] = v390;
                                                if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                                                    v271 = GetPrimitiveArrayCritical(v390, 0);
                                                    v392.m256i_i32[2] = *(v271 + v392.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v390, v271, 2);
                                                    v392.m256i_i64[0] = v392.m256i_u8[8];
                                                    v392.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v392.m256i_u64[1]) = *v392.m256i_i8;
                                                    v392.m256i_i64[0] = v392.m256i_i64[2];
                                                    v392.m256i_i32[2] = 8;
                                                    v273 = new byte[8];
                                                    v392.m256i_i64[1] = v273;
                                                    if (v273 != 0) {
                                                        v274 = 0 + 1;
                                                        while (1) {
                                                            v399 = v398;
                                                            v396 = v396;
                                                            v392.m256i_i64[2] = v273;
                                                            v392.m256i_i32[6] = 0;
                                                            v393 = (int)(SHIBYTE(v392.m256i_i64[1]));
                                                            v287 = jni_558(a1);
                                                            if (v392.m256i_i32[6] >= v287) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v273, v392.m256i_u32[6], 1, v393);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 1;
                                                            v393 = (int)(SBYTE6(v392.m256i_i64[1]));
                                                            v289 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v289) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v393);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 2;
                                                            v393 = (int)(SBYTE5(v392.m256i_i64[1]));
                                                            v291 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v291) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v393);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 3;
                                                            v293 = (int)(v392.m256i_i64[1] >>> 32);
                                                            v293 = SBYTE4(v392.m256i_i64[1]);
                                                            v294 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v294) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v293);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 4;
                                                            v296 = v392.m256i_i64[1] >> 24;
                                                            v296 = SBYTE3(v392.m256i_i64[1]);
                                                            v297 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v297) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v296);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 5;
                                                            v299 = v392.m256i_i64[1] >> 16;
                                                            v299 = SBYTE2(v392.m256i_i64[1]);
                                                            v300 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v300) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v299);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 6;
                                                            v302 = v392.m256i_i64[1] >> 8;
                                                            v302 = SBYTE1(v392.m256i_i64[1]);
                                                            v303 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v303) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v302);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 7;
                                                            v393 = (int)(((int)(v392.m256i_i64[1] >>> 32)) >>> 32);
                                                            v393 = (byte)v392.m256i_i64[1];
                                                            v305 = v392.m256i_i64[1].length;
                                                            if ((v392.m256i_i32[6] >= v305) || (v392.m256i_i32[6] < 0)) {
                                                                // goto LABEL_385;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v393);
                                                            v392.m256i_i64[1] = v390;
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v392.m256i_i64[1] == 0) {
                                                                // goto LABEL_397;
                                                            }
                                                            v392.m256i_i64[1] = v392.m256i_i64[1].doFinal(v392.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v392.m256i_i32[4] = 0;
                                                            if (v392.m256i_i64[1] == 0) {
                                                                // goto LABEL_397;
                                                            }
                                                            v309 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[4] >= v309) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v310 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[2] = *(v310 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v310, 2);
                                                            v392.m256i_i64[1] = ((long)v392.m256i_u32[2]) << 56;
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 1;
                                                            v311 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v311) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v312 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v312 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v312, 2);
                                                            v392.m256i_i64[3] = 2;
                                                            v392.m256i_i64[1] = ((long)v392.m256i_u8[16]) << 48;
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v313 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v313) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v314 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v314 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v314, 2);
                                                            v392.m256i_i64[3] = 3;
                                                            v392.m256i_i64[1] = ((long)v392.m256i_u8[16]) << 40;
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v315 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v315) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v316 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v316 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v316, 2);
                                                            v392.m256i_i64[3] = 4;
                                                            v392.m256i_i64[1] = ((long)v392.m256i_u8[16]) << 32;
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v317 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v317) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v318 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v318 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v318, 2);
                                                            v392.m256i_i64[3] = 5;
                                                            v392.m256i_i64[1] = (int)(v392.m256i_i32[4] << 24);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v319 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v319) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v320 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v320 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v320, 2);
                                                            v392.m256i_i64[3] = 6;
                                                            v392.m256i_i64[1] = v392.m256i_u8[16] << 16;
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v321 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v321) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v322 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v322 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v322, 2);
                                                            v392.m256i_i64[3] = 7;
                                                            v392.m256i_i64[1] = (int)(v392.m256i_i16[8] << 8);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v323 = v392.m256i_i64[1].length;
                                                            if ((v392.m256i_i32[6] >= v323) || (v392.m256i_i32[6] < 0)) {
                                                                // goto LABEL_385;
                                                            }
                                                            v324 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v324 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v324, 2);
                                                            v392.m256i_i64[3] = 255;
                                                            v392.m256i_i64[1] = v392.m256i_u8[16];
                                                            *(v392.m256i_u64[1]) = *v392.m256i_i8;
                                                            v392.m256i_i64[0] = v392.m256i_i64[2];
                                                            if (v218 >= 0xFF) {
                                                            } else {
                                                                v325 = v218 + 1;
                                                            }
                                                            if (v392.m256i_i32[2] != 0) {
                                                                if (v233 == 0) {
                                                                    // goto LABEL_397;
                                                                }
                                                                if ((((int)v391) >= v233.length) || (((int)v391) < 0)) {
                                                                    // goto LABEL_385;
                                                                }
                                                                SetLongArrayRegion(v233, (int)v391, 1, v392.m256i_i64[0]);
                                                                v390 = v399;
                                                                v391 = v396;
                                                                if (((int)v399) < ((int)v396)) {
                                                                    if (v325 == 255) {
                                                                    } else {
                                                                        v366 = v325 + 1;
                                                                    }
                                                                    v391 = v399;
                                                                    v370 = v399 + 8;
                                                                    v392.m256i_i32[0] = v399 + 8;
                                                                    // goto LABEL_258;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(85204, v416))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v338 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v416 = v338.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v340 = NewGlobalRef(v416);
                                                                    v333 = sub_46EF4360ED20(a1, 85204, v340);
                                                                }
                                                                v390 = sub_46EF4360F510(a1, v333);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v390 == 0) {
                                                                    // goto LABEL_397;
                                                                }
                                                                if ((((int)v333) >= v390.length) || (((int)v333) < 0)) {
                                                                    // goto LABEL_385;
                                                                }
                                                                SetLongArrayRegion(v233, (int)v333, 1, v392.m256i_i64[0]);
                                                                v390 = v399;
                                                                v391 = v396;
                                                                if (((int)v399) >= ((int)v396)) {
                                                                    Du.c = v233;
                                                                    v379 = new ConcurrentHashMap();
                                                                    if (v379 != 0) {
                                                                        if (v379 == 0) {
                                                                            // goto LABEL_397;
                                                                        }
                                                                        super.<init>();
                                                                        Du.e = v379;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v325 == 255) {
                                                                    // goto LABEL_349;
                                                                }
                                                                ++v325;
                                                            }
                                                            // label LABEL_349:
                                                            v398 = 0;
                                                            v396 = v396;
                                                            v391 = v399;
                                                            v282 = v399 + 8;
                                                            v392.m256i_i32[0] = v282;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v235 == 0) {
                                                                // goto LABEL_397;
                                                            }
                                                            v390 = v235.substring(v391);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(85205, v415))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v343 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v415 = v343.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v345 = NewGlobalRef(v415);
                                                                v342 = sub_46EF4360ED20(a1, 85205, v345);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v390 == 0) {
                                                                // goto LABEL_397;
                                                            }
                                                            v390 = v390.getBytes(v342);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v391 = v274;
                                                            v392.m256i_i64[0] = v390;
                                                            v392.m256i_i32[2] = 0;
                                                            if (v390 == 0) {
                                                                // goto LABEL_397;
                                                            }
                                                            if (v392.m256i_i32[2] >= v390.length) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[2] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v348 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[0] = *(v348 + v392.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v390, v348, 2);
                                                            v392.m256i_i64[0] = ((long)v392.m256i_u32[0]) << 56;
                                                            v392.m256i_i64[1] = v390;
                                                            v392.m256i_i32[4] = 1;
                                                            if (v392.m256i_i32[4] >= v390.length) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v350 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v350 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v350, 2);
                                                            v392.m256i_i64[2] = 2;
                                                            v392.m256i_i64[0] = ((long)v392.m256i_u8[8]) << 48;
                                                            v392.m256i_i64[1] = v390;
                                                            if (v392.m256i_i32[4] >= v390.length) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v352 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v352 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v352, 2);
                                                            v392.m256i_i64[2] = 3;
                                                            v392.m256i_i64[0] = ((long)v392.m256i_u8[8]) << 40;
                                                            v392.m256i_i64[1] = v390;
                                                            if (v392.m256i_i32[4] >= v390.length) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v354 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v354 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v354, 2);
                                                            v392.m256i_i64[2] = 4;
                                                            v392.m256i_i64[0] = ((long)v392.m256i_u8[8]) << 32;
                                                            v392.m256i_i64[1] = v390;
                                                            if (v392.m256i_i32[4] >= v390.length) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v356 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v356 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v356, 2);
                                                            v392.m256i_i64[2] = 5;
                                                            v392.m256i_i64[0] = (int)(v392.m256i_i32[2] << 24);
                                                            v392.m256i_i64[1] = v390;
                                                            if (v392.m256i_i32[4] >= v390.length) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v358 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v358 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v358, 2);
                                                            v392.m256i_i64[2] = 6;
                                                            v392.m256i_i64[0] = v392.m256i_u8[8] << 16;
                                                            v392.m256i_i64[1] = v390;
                                                            if (v392.m256i_i32[4] >= v390.length) {
                                                                // goto LABEL_385;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_385;
                                                            }
                                                            v360 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v360 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v360, 2);
                                                            v392.m256i_i64[2] = 7;
                                                            v392.m256i_i64[0] = (int)(v392.m256i_i16[4] << 8);
                                                            v392.m256i_i64[1] = v390;
                                                            if ((v392.m256i_i32[4] >= v390.length) || (v392.m256i_i32[4] < 0)) {
                                                                // goto LABEL_385;
                                                            }
                                                            v362 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v362 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v362, 2);
                                                            *v392.m256i_i8 = v392.m256i_u8[8] | ((int)v392.m256i_u64[0]);
                                                            *(v392.m256i_u64[1]) = *v392.m256i_i8;
                                                            v392.m256i_i64[0] = v392.m256i_i64[2];
                                                            v392.m256i_i32[2] = 8;
                                                            v392.m256i_i64[1] = new byte[8];
                                                            v274 = v274 + 1;
                                                            if (v392.m256i_i64[1] == 0) {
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
                    // goto LABEL_385;
                }
            }
            // label LABEL_397:
            // label LABEL_398:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
